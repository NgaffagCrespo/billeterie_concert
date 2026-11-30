package com.tubuntu.ndolabale.handler;

import com.tubuntu.ndolabale.dtos.errors.ErrorResponseDto;
import com.tubuntu.ndolabale.exceptions.CategoryAlreadyExistException;
import com.tubuntu.ndolabale.exceptions.CategoryNotFoundException;
import com.tubuntu.ndolabale.exceptions.EmptyTicketUpdateRequestException;
import com.tubuntu.ndolabale.exceptions.InvalidDescriptionException;
import com.tubuntu.ndolabale.exceptions.InvalidStockException;
import com.tubuntu.ndolabale.exceptions.InvalidUnitPriceException;
import com.tubuntu.ndolabale.exceptions.RequiredFieldException;
import com.tubuntu.ndolabale.exceptions.TicketNotFoundException;
import com.tubuntu.ndolabale.exceptions.TicketNotUpdatedException;
import com.tubuntu.ndolabale.exceptions.UnitPriceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle Not Found Exceptions
    @ExceptionHandler({
            TicketNotFoundException.class,
            CategoryNotFoundException.class,
            UnitPriceNotFoundException.class
    })
    public ResponseEntity<ErrorResponseDto> handleNotFoundException(
            RuntimeException ex,
            HttpServletRequest request
    ) {
        ErrorResponseDto error = new ErrorResponseDto(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                LocalDateTime.now(),
                request.getRequestURI()
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // Handle Already Exist Exceptions
    @ExceptionHandler({
            CategoryAlreadyExistException.class
    })
    public ResponseEntity<ErrorResponseDto> handleAlreadyExistException(
            RuntimeException ex,
            HttpServletRequest request
    ) {
        ErrorResponseDto error = new ErrorResponseDto(
                HttpStatus.CONFLICT.value(),
                ex.getMessage(),
                LocalDateTime.now(),
                request.getRequestURI()
        );
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    // Handle Bad Request Exceptions
    @ExceptionHandler({
            RequiredFieldException.class,
            InvalidDescriptionException.class,
            InvalidUnitPriceException.class,
            InvalidStockException.class,
            EmptyTicketUpdateRequestException.class
    })
    public ResponseEntity<ErrorResponseDto> handleBadRequestException(
            RuntimeException ex,
            HttpServletRequest request
    ) {
        ErrorResponseDto error = new ErrorResponseDto(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                LocalDateTime.now(),
                request.getRequestURI()
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    //Handle Database Errors
    @ExceptionHandler({
            DataAccessException.class,
            TicketNotUpdatedException.class
    })
    public ResponseEntity<ErrorResponseDto> handleDatabaseError(
            RuntimeException ex,
            HttpServletRequest request
    ) {
        ErrorResponseDto error = new ErrorResponseDto(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "An unexpected error occurred: "+ ex.getMessage(),
                LocalDateTime.now(),
                request.getRequestURI()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Handle all other exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGenericException(
            Exception ex,
            HttpServletRequest request
    ) {
        ErrorResponseDto error = new ErrorResponseDto(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "An unexpected error occurred: " + ex.getMessage(),
                LocalDateTime.now(),
                request.getRequestURI()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
