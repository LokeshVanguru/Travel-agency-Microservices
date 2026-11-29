package com.cognizant.packages.exception;

public class DuplicatePackageException extends RuntimeException {

    public DuplicatePackageException(String message) {
        super(message);
    }
}