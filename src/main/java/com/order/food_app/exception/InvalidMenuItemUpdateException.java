package com.order.food_app.exception;

public class InvalidMenuItemUpdateException extends RuntimeException {
    public InvalidMenuItemUpdateException(String message) {
        super(message);
    }
}
