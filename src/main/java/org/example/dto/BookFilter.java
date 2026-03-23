package org.example.dto;

public record BookFilter (String bookName,
                          Long authorId,
                          int limit,
                          int offset){
}
