package com.fidelity.mts.exception;

import com.fidelity.mts.dto.ErrorResponse;
import com.fidelity.mts.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(Exception e) {
        return new ResponseEntity<>(new ErrorResponse("ACC-404", e.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AccountNotActiveException.class)
    public ResponseEntity<ErrorResponse> handleNotActive(Exception e) {
        return new ResponseEntity<>(new ErrorResponse("ACC-403", e.getMessage()), HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<ErrorResponse> handleInsufficientBalance(Exception e) {
        return new ResponseEntity<>(new ErrorResponse("TRX-400", e.getMessage()), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DuplicateTransferException.class)
    public ResponseEntity<ErrorResponse> handleDuplicate(Exception e) {
        return new ResponseEntity<>(new ErrorResponse("TRX-409", e.getMessage()), HttpStatus.CONFLICT);
    }
}