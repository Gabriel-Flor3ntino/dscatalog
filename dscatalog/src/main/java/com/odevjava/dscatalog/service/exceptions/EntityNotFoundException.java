package com.odevjava.dscatalog.service.exceptions;

public class EntityNotFoundException extends RuntimeException {
    private static final long serialVersionUId = 1L;

    public EntityNotFoundException(String msg) {
        super(msg);
    }


}
