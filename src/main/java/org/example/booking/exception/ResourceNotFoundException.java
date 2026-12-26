package org.example.booking.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(Class<?> resourceType, Object id) {
        super(String.format("%s not found with id: %s", resourceType.getSimpleName(), id));
    }
}
