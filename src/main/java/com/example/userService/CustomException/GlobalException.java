package com.example.userService.CustomException;

import com.example.userService.DTO.ErrorDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDTO> notfound(UserNotFoundException ex)
    {

        ErrorDTO errorDTO=new ErrorDTO("UserNotSaved","ERR_USER_NOT_SAVED");
        return new ResponseEntity<>(errorDTO, HttpStatus.BAD_REQUEST);

    }
}
