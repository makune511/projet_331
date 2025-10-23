package com.chat.app.Exception;

public class EntityAlreadyExistException extends  RuntimeException {
    public EntityAlreadyExistException() {
    }

    public EntityAlreadyExistException(String message) {
        super(message);
    }
}
