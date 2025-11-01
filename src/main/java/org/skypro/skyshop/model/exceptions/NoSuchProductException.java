package org.skypro.skyshop.model.exceptions;

public class NoSuchProductException extends RuntimeException {

    public NoSuchProductException() {
        super();
    }

    public NoSuchProductException(String s) {
        super(s);
    }
}
