package org.example.exception;

import java.sql.SQLException;

public class DaoException extends RuntimeException{
    public DaoException(Exception e) {
        super(e);
    }
}
