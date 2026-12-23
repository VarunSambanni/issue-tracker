package com.varunsambanni.issuetracker.exception;

public class TagNotFoundException extends RuntimeException {
    public TagNotFoundException(Long id){
        super("Tag with id " + id + "was not found");
    }
}
