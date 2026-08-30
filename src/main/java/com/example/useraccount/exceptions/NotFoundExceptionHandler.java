package com.example.useraccount.exceptions;

public class NotFoundExceptionHandler extends RuntimeException
{
    public NotFoundExceptionHandler(String message)
    {
        super(message);
    }
}
