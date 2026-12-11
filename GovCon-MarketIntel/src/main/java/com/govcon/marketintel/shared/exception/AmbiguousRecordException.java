package com.govcon.marketintel.shared.exception;

/** Thrown when a business key that should be unique matches more than one row. */
public class AmbiguousRecordException extends RuntimeException {
    public AmbiguousRecordException(String label, String keyName, String keyValue) {
        super("More than one " + label + " found for " + keyName + ": " + keyValue);
    }
}
