package com.chat.app.Exception;

public class InternalServorError extends RuntimeException {
    public InternalServorError() {
    }

    public InternalServorError(String message) {
        super(message);
    }
}
