package com.example.userService.CustomException;

public class UserNotFoundException extends RuntimeException{
    public String ErrorCode;
    public UserNotFoundException(String msg,String ErrorCode)
    {
        super(msg);
        this.ErrorCode=ErrorCode;
    }

    public String getErrorCode() {
        return ErrorCode;
    }
}
