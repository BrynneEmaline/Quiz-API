package Exceptions;

import lombok.AllArgsConstructor;

import java.io.Serial;

@AllArgsConstructor
public class BadRequestException extends RuntimeException{

    @Serial
    private static final long serialVersionUID = -7235188424638216603L;

    public BadRequestException(String message) {
        super(message);
    }
}
