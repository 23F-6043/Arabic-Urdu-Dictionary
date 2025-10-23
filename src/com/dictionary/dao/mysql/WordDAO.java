package com.dictionary.dao.mysql;
import java.sql.*;
import java.util.*;
import com.dictionary.db.DBConnection;
import com.dictionary.dto.WordDTO;
import com.dictionary.dao.interfaces.IWordDAO;

public class WordDAO implements IWordDAO {
    private Connection connection = DBConnection.getConnection();

    public boolean addWord(WordDTO word) {
        try {
            PreparedStatement stmt = connection.prepareStatement("INSERT INTO words (word, meaning) VALUES (?, ?)");
            stmt.setString(1, word.getWord());
            stmt.setString(2, word.getMeaning());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteWord(int id) {
        try {
            PreparedStatement stmt = connection.prepareStatement("DELETE FROM words WHERE id=?");
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public WordDTO getWord(int id) {
        try {
            PreparedStatement stmt = connection.prepareStatement("SELECT * FROM words WHERE id=?");
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new WordDTO(rs.getInt("id"), rs.getString("word"), rs.getString("meaning"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<WordDTO> getAllWords() {
        List<WordDTO> words = new ArrayList<>();
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM words");
            while (rs.next()) {
                words.add(new WordDTO(rs.getInt("id"), rs.getString("word"), rs.getString("meaning")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return words;
    }
}
