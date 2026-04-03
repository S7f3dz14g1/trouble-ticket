package com.szwedo.trouble_ticket.exception;

import com.szwedo.trouble_ticket.dto.TroubleTicketError;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
class TroubleTicketExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<TroubleTicketError> handleValidationExceptions(MethodArgumentNotValidException ex, HttpServletRequest request) {

        String messages = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .collect(Collectors.joining("; "));

        log.warn("Validation error. requestId={}, method={}, uri={}, errors={}",
                request.getRequestId(), request.getMethod(), request.getRequestURI(), messages);
        TroubleTicketError error = new TroubleTicketError(request.getRequestId(), "ValidationError", messages);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(TroubleTicketNotFoundException.class)
    ResponseEntity<TroubleTicketError> handleNotFound(TroubleTicketNotFoundException ex, HttpServletRequest request) {

        log.warn("Trouble ticket not found. requestId={}, method={}, uri={}, message={}",
                request.getRequestId(), request.getMethod(), request.getRequestURI(), ex.getMessage());
        TroubleTicketError error = new TroubleTicketError(request.getRequestId(), "TroubleTicketNotFound", ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    ResponseEntity<TroubleTicketError> handleBadRequest(IllegalArgumentException ex, HttpServletRequest request) {

        log.warn("Bad request error. requestId={}, method={}, uri={}, message={}",
                request.getRequestId(), request.getMethod(), request.getRequestURI(), ex.getMessage());

        TroubleTicketError error = new TroubleTicketError(request.getRequestId(), "BadRequest", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<TroubleTicketError> handleOtherExceptions(Exception ex, HttpServletRequest request) {

        log.warn("Malformed or missing request body. requestId={}, method={}, uri={}",
                request.getRequestId(), request.getMethod(), request.getRequestURI(), ex);

        TroubleTicketError error = new TroubleTicketError(request.getRequestId(), "InternalError", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    ResponseEntity<TroubleTicketError> handleEmptyBody(HttpMessageNotReadableException ex, HttpServletRequest request) {

        log.error("Unexpected error occurred. requestId={}, method={}, uri={}",
                request.getRequestId(), request.getMethod(), request.getRequestURI(), ex);

        TroubleTicketError error = new TroubleTicketError(request.getRequestId(), "BadRequest", "Request body is missing or invalid");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
