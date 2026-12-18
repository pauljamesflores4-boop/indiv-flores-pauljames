package com.joysistvi.s20.discussion;

import java.sql.*;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/recording_studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {
        viewAllAlbums();
        viewAllSongs();
        viewArchivedAlbums();
        viewArchivedSongs();

        // Examples: replace IDs with values from your own database.
        // searchAlbums("Ben");
        // searchSongs("Harana");
        // archiveAlbum(6);
        // restoreAlbum(6);
        // archiveSong(21);
        // restoreSong(21);
        // createAlbum("Test Album", 2026, 1);
        // updateAlbum(6, "Updated Album", 2026, 1);
        // createSong("Test Song", "Pop", "3:45", 6);
        // updateSong(21, "Updated Song", "Pop", "3:50", 6);
        // deleteSong(21);
        // deleteAlbum(6);

    }

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);

    }

    static void viewAllArtists() {
        String query = "SELECT * FROM artists WHERE is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)
        ) {
            System.out.println("\n----- Artists -----");
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");

                System.out.printf("%-4s %-20s%n", id, name);
            }
        } catch (SQLException e) {
            System.out.println("Read Artists: " + e.getMessage());

        }

    }

    static void viewAllArchivedArtists() {
        String query = "SELECT * FROM artists WHERE is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)
        ) {
            System.out.println("\n----- Artists -----");
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");

                System.out.printf("%-4s %-20s%n", id, name);
            }
        } catch (SQLException e) {
            System.out.println("Read Artists: " + e.getMessage());

        }

    }

    static void createArtist(String name) {
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setString(1, name);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nArtist " + name + " added successfully!");
                viewAllArtists();
            } else {
                System.out.println("\nNo artists was inserted.");
            }

        } catch (Exception e) {
            System.out.println("Create Artist Error: " + e.getMessage());
        }
    }

    static void updateArtist(int artistId, String newArtistName) {
        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, newArtistName);
            prep.setInt(2, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist updated successfully!");
                viewAllArtists();
            } else {
                System.out.println("\nNo artists was updated. Check the artist ID.");
            }

        } catch (Exception e) {
            System.out.println("Update Artist Error: " + e.getMessage());
        }
    }

    static void deleteArtist(int artistId) {
        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist deleted permanently.");
                viewAllArtists();
            } else {
                System.out.println("\nNo artists was deleted. Check the artist ID.");
            }

        } catch (Exception e) {
            System.out.println("Create Artist Error: " + e.getMessage());
        }
    }

    static void archiveArtist(int artistId) {
        String query = "UPDATE artists SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist archived successfully.");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was archived. Check the artist ID.");
            }

        } catch (SQLException e) {
            System.out.println("Archive Artist Error: " + e.getMessage());
        }

    }

    static void restoreArtist(int artistId) {
        String query = "UPDATE artists SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist restored successfully.");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist restored. Check the artist ID.");
            }

        } catch (SQLException e) {
            System.out.println("Restore Artist Error: " + e.getMessage());
        }
    }

    static void searchArtist(String artistNameKeyword) {

        String query = "SELECT * FROM artists WHERE name LIKE ? AND is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setString(1, "%" + artistNameKeyword + "%");

            try (ResultSet res = prep.executeQuery();) {
                System.out.println("\n----- Artist Search Result -----"); // Table Header
                System.out.printf("%-4s %-20s%n", "ID", "Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    int id = res.getInt("id");
                    String name = res.getString("name");

                    System.out.printf("%-4d %-20s%n", id, name);
                }

                if (!hasRows) {
                    System.out.println("No matching active artists found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Artist Error: " + e.getMessage());
        }
    }

    // ACTIVITY - ALBUM

    static void viewAllAlbums() {

        String query = "SELECT albums.id, albums.name, albums.year, artists`.name " +
                "FROM artists " +
                "JOIN albums " +
                "ON artists.id = albums.artist_id";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query);
        ) {
            System.out.println("\n----- Albums -----");
            System.out.printf("%-4s %-20s %-10s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");
                int year = res.getInt("year");
                String artistName = res.getString("name");
                // Print each row aligned with the header widths above.
                System.out.printf("%-4d %-20s %-10d %-20s%n", id, name, year, artistName);
            }
        } catch (SQLException e) {
            System.out.println("Read Albums: " + e.getMessage());
        }
    }

    static void viewAlbums() {
        String query = "SELECT * FROM albums WHERE is_archived = 0";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                System.out.println(rs.getInt("id"));
                System.out.println(rs.getString("name"));
                System.out.println(rs.getInt("year"));
            }

        } catch (SQLException e) {
            System.out.println("Error viewing albums: " + e.getMessage());
        }
    }

    static void addAlbum(String name, int year, int artistId) {

        String query = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);

            int rows = prep.executeUpdate();

            if (rows > 0) {
                System.out.println("Album added successfully!");
                viewAlbums();
            } else {
                System.out.println("Failed to add album.");
            }

        } catch (SQLException e) {
            System.out.println("Error adding album: " + e.getMessage());
        }
    }

    static void createAlbum(String name, int year, int artistId) {

        String query = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);

            int rows = prep.executeUpdate();

            if (rows > 0) {
                System.out.println("Album created successfully!");
                viewAlbums();
            } else {
                System.out.println("Failed to create album.");
            }

        } catch (SQLException e) {
            System.out.println("Error creating album: " + e.getMessage());
        }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {

        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);
            prep.setInt(4, id);

            int rows = prep.executeUpdate();

            if (rows > 0) {
                System.out.println("Album updated successfully!");
                viewAlbums();
            } else {
                System.out.println("Album ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error updating album: " + e.getMessage());
        }
    }

    static void deleteAlbum(int id) {

        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rows = prep.executeUpdate();

            if (rows > 0) {
                System.out.println("Album deleted successfully!");
                viewAlbums();
            } else {
                System.out.println("Album ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting album: " + e.getMessage());
            System.out.println("Check if songs are still referencing this album.");
        }
    }

    static void searchAlbums(String keyword) {

        String query = "SELECT albums.*, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.name LIKE ? AND albums.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet rs = prep.executeQuery()) {

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Album: " + rs.getString("name"));
                    System.out.println("Year: " + rs.getInt("year"));
                    System.out.println("Artist: " + rs.getString("artist_name"));
                    System.out.println("-------------------------");
                }

                if (!found) {
                    System.out.println("No matching albums found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching albums: " + e.getMessage());
        }
    }

    static void viewArchivedAlbums() {

        String query = "SELECT * FROM albums WHERE is_archived = 1";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Album Name: " + rs.getString("name"));
                System.out.println("Year: " + rs.getInt("year"));
                System.out.println("Artist ID: " + rs.getInt("artist_id"));
                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No archived albums found.");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing archived albums: " + e.getMessage());
        }
    }

    static void viewAllArchivedAlbums() {

        String query = "SELECT * FROM albums WHERE is_archived = 1";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Album Name: " + rs.getString("name"));
                System.out.println("Year: " + rs.getInt("year"));
                System.out.println("Artist ID: " + rs.getInt("artist_id"));
                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No archived albums found.");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing archived albums: " + e.getMessage());
        }
    }

    static void archiveAlbum(int id) {

        String query = "UPDATE albums SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rows = prep.executeUpdate();

            if (rows > 0) {
                System.out.println("Album archived successfully!");
                viewAlbums();
            } else {
                System.out.println("Album ID not found or already archived.");
            }

        } catch (SQLException e) {
            System.out.println("Error archiving album: " + e.getMessage());
        }
    }

    static void restoreAlbum(int id) {

        String query = "UPDATE albums SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rows = prep.executeUpdate();

            if (rows > 0) {
                System.out.println("Album restored successfully!");
                viewAlbums();
            } else {
                System.out.println("Album ID not found or already active.");
            }

        } catch (SQLException e) {
            System.out.println("Error restoring album: " + e.getMessage());
        }
    }

    // SONG

    static void viewAllSongs() {

        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 0";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            boolean found = false;

            System.out.printf("%-5s %-25s %-15s %-15s %-20s%n",
                    "ID", "TITLE", "GENRE", "LENGTH", "ALBUM");

            System.out.println("--------------------------------------------------------------------------");

            while (rs.next()) {
                found = true;

                System.out.printf("%-5d %-25s %-15s %-15s %-20s%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("length"),
                        rs.getString("album_name"));
            }

            if (!found) {
                System.out.println("No active songs found.");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing songs: " + e.getMessage());
        }
    }

    static void createSong(String title, String genre, String length, int albumId) {

        String query = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);

            int rows = prep.executeUpdate();

            if (rows > 0) {
                System.out.println("Song created successfully!");
                viewAllSongs();
            } else {
                System.out.println("Failed to create song.");
            }

        } catch (SQLException e) {
            System.out.println("Error creating song: " + e.getMessage());
        }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {

        String query = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);
            prep.setInt(5, id);

            int rows = prep.executeUpdate();

            if (rows > 0) {
                System.out.println("Song updated successfully!");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found or no changes were made.");
            }

        } catch (SQLException e) {
            System.out.println("Error updating song: " + e.getMessage());
        }
    }

    static void deleteSong(int id) {

        String query = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rows = prep.executeUpdate();

            if (rows > 0) {
                System.out.println("Song deleted successfully!");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting song: " + e.getMessage());
        }
    }

    static void searchSongs(String keyword) {

        String query = "SELECT songs.*, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.title LIKE ? AND songs.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet rs = prep.executeQuery()) {

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Title: " + rs.getString("title"));
                    System.out.println("Genre: " + rs.getString("genre"));
                    System.out.println("Length: " + rs.getString("length"));
                    System.out.println("Album: " + rs.getString("album_name"));
                    System.out.println("----------------------------");
                }

                if (!found) {
                    System.out.println("No matching songs found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching songs: " + e.getMessage());
        }
    }

    static void viewArchivedSongs() {

        String query = "SELECT songs.*, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Genre: " + rs.getString("genre"));
                System.out.println("Length: " + rs.getString("length"));
                System.out.println("Album: " + rs.getString("album_name"));
                System.out.println("----------------------------");
            }

            if (!found) {
                System.out.println("No archived songs found.");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing archived songs: " + e.getMessage());
        }
    }

    static void viewAllArchivedSongs() {

        String query = "SELECT songs.*, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Genre: " + rs.getString("genre"));
                System.out.println("Length: " + rs.getString("length"));
                System.out.println("Album: " + rs.getString("album_name"));
                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No archived songs found.");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing archived songs: " + e.getMessage());
        }
    }

    static void archiveSong(int id) {

        String query = "UPDATE songs SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rows = prep.executeUpdate();

            if (rows > 0) {
                System.out.println("Song archived successfully!");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found or already archived.");
            }

        } catch (SQLException e) {
            System.out.println("Error archiving song: " + e.getMessage());
        }
    }

    static void restoreSong(int id) {

        String query = "UPDATE songs SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rows = prep.executeUpdate();

            if (rows > 0) {
                System.out.println("Song restored successfully!");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found or already active.");
            }

        } catch (SQLException e) {
            System.out.println("Error restoring song: " + e.getMessage());
        }
    }
}

