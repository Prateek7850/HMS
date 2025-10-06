package com.hms.profileMs.utility;
import java.time.LocalDateTime;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.hms.profileMs.exception.HmsException;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class ExceptionControllerAdvice {
	
	    @Autowired
	    public Environment env;
    	     
	       
	       @ExceptionHandler(HmsException.class)
	       public ResponseEntity<ErrorInfo> hmsExceptionHandler(com.hms.profileMs.exception.HmsException e){
	    	   ErrorInfo error = new ErrorInfo(env.getProperty(e.getMessage()),HttpStatus.INTERNAL_SERVER_ERROR.value(),LocalDateTime.now());
	    	   return new ResponseEntity<ErrorInfo>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	       }
	       
	       @ExceptionHandler({MethodArgumentNotValidException.class, ConstraintViolationException.class})
	      public ResponseEntity<ErrorInfo> methodExceptionHandler(Exception e){
              String errorMsg;
              System.out.println("jainy 1");
              if(e instanceof MethodArgumentNotValidException manv) {
            	  System.out.println("jainy 2");
            	  errorMsg = manv.getBindingResult().getAllErrors().stream().map(ObjectError::getDefaultMessage).collect(Collectors.joining(","));
              }else {
            	  ConstraintViolationException cve = (ConstraintViolationException) e;
            	  
            	  errorMsg = cve.getConstraintViolations().stream().map(ConstraintViolation::getMessage).collect(Collectors.joining(","));
              }
              ErrorInfo error = new ErrorInfo(errorMsg,HttpStatus.BAD_REQUEST.value(),LocalDateTime.now());
	    	   return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	       }
	     
	       @ExceptionHandler(Exception.class)
	       public ResponseEntity<String> handle(Exception ex) {
	           ex.printStackTrace(); // ✅ Log the full stacktrace
	           return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Rejected: " + ex.getMessage());
	       }
	       
}
