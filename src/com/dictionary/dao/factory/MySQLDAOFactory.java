package com.dictionary.dao.factory;
import com.dictionary.dao.interfaces.IPatternDAO;
import com.dictionary.dao.interfaces.IRootDAO;
import com.dictionary.dao.interfaces.IWordDAO;
import com.dictionary.dao.mysql.*;

public class MySQLDAOFactory implements IDAOFactory {
    public IWordDAO createWordDAO() { return new WordDAO(); }
    public IRootDAO createRootDAO() { return new RootDAO(); }
    public IPatternDAO createPatternDAO() { return new PatternDAO(); }
}
