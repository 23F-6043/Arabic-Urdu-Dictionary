package com.dictionary.dao.facade;
import com.dictionary.dao.interfaces.*;
import com.dictionary.dto.*;

import java.util.List;

public class DALFacade implements IDALFacade {
    private IWordDAO wordDAO;
    private IRootDAO rootDAO;
    private IPatternDAO patternDAO;

    public DALFacade(IWordDAO wordDAO, IRootDAO rootDAO, IPatternDAO patternDAO) {
        this.wordDAO = wordDAO;
        this.rootDAO = rootDAO;
        this.patternDAO = patternDAO;
    }

    // Word methods
    public boolean addWord(WordDTO word) { return wordDAO.addWord(word); }
    public boolean deleteWord(int id) { return wordDAO.deleteWord(id); }
    public WordDTO getWord(int id) { return wordDAO.getWord(id); }
    public List<WordDTO> getAllWords() { return wordDAO.getAllWords(); }

    // Root methods
    public boolean addRoot(RootDTO root) { return rootDAO.addRoot(root); }
    public boolean deleteRoot(int id) { return rootDAO.deleteRoot(id); }
    public RootDTO getRoot(int id) { return rootDAO.getRoot(id); }
    public List<RootDTO> getAllRoots() { return rootDAO.getAllRoots(); }

    // Pattern methods
    public boolean addPattern(PatternDTO pattern) { return patternDAO.addPattern(pattern); }
    public boolean deletePattern(int id) { return patternDAO.deletePattern(id); }
    public PatternDTO getPattern(int id) { return patternDAO.getPattern(id); }
    public List<PatternDTO> getAllPatterns() { return patternDAO.getAllPatterns(); }
}
