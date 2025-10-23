package com.dictionary.dao.interfaces;
import com.dictionary.dto.WordDTO;
import java.util.List;

public interface IWordDAO {
    boolean addWord(WordDTO word);
    boolean deleteWord(int id);
    WordDTO getWord(int id);
    List<WordDTO> getAllWords();
}
