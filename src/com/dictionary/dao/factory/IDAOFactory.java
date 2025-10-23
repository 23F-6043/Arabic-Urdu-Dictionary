package com.dictionary.dao.factory;
import com.dictionary.dao.interfaces.*;

public interface IDAOFactory {
    IWordDAO createWordDAO();
    IRootDAO createRootDAO();
    IPatternDAO createPatternDAO();
}
