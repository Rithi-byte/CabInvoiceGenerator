package com.bridgelabz.cabinvoice;

/*
 * Thrown when an invoice cannot be generated, for example for an unknown user.
 */
public class InvoiceServiceException extends RuntimeException {

    public InvoiceServiceException(String message) {
        super(message);
    }
}