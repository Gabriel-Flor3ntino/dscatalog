package com.odevjava.dscatalog.service.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    private static final long serialVersionUId = 1L;

    public ResourceNotFoundException(String msg) {
        super(msg);
    }


}
