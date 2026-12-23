package com.varunsambanni.issuetracker.exception;

public class DuplicateTagException extends RuntimeException{
    public DuplicateTagException(String name) {
        super("Tag with name '" + name +"' already exists");
    }
}
