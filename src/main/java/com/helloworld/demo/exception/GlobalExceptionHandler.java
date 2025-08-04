package com.helloworld.demo.exception;




import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.helloworld.demo.pojo.ErrorResponse;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResouceNotFoundException.class)
     public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResouceNotFoundException ex){
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(),"Resource not found") ;
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);

    }

}
