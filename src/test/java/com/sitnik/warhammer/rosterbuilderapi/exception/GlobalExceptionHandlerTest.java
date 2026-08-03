package com.sitnik.warhammer.rosterbuilderapi.exception;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void shouldReturn409AndErrorMessageForEntityNotFound() {
        EntityNotFoundException exception = new EntityNotFoundException("User not found");
        ResponseEntity<Map<String, String>> response = handler.handleNotFound(exception);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals("User not found", response.getBody().get("error"));
    }

    @Test
    void shouldReturn409AndErrorMessageForEntityExists() {
        EntityExistsException exception = new EntityExistsException("User already exists");
        ResponseEntity<Map<String, String>> response = handler.handleExists(exception);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals("User already exists", response.getBody().get("error"));
    }

    @Test
    void shouldReturn400AndFieldErrorsForValidation() {
        var bindingResult = new BeanPropertyBindingResult(new Object(), "testObject");
        bindingResult.addError(new FieldError("testObject", "email", "Email is required"));
        bindingResult.addError(new FieldError("testObject", "name", "Name must not be blank"));

        var exception = new MethodArgumentNotValidException(null, bindingResult);
        ResponseEntity<Map<String, String>> response = handler.handleValidation(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Email is required", response.getBody().get("email"));
        assertEquals("Name must not be blank", response.getBody().get("name"));
    }

    @Test
    void shouldReturnNonNullResponseForAllHandlers() {
        EntityNotFoundException notFound = new EntityNotFoundException("Not found");
        EntityExistsException exists = new EntityExistsException("Exists");
        var bindingResult = new BeanPropertyBindingResult(new Object(), "test");
        bindingResult.addError(new ObjectError("test", "error"));
        var validation = new MethodArgumentNotValidException(null, bindingResult);

        assertNotNull(handler.handleNotFound(notFound));
        assertNotNull(handler.handleExists(exists));
        assertNotNull(handler.handleValidation(validation));
    }
}