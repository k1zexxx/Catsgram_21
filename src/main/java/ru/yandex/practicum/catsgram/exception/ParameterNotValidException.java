package ru.yandex.practicum.catsgram.exception;

import lombok.Getter;

@Getter
public class ParameterNotValidException extends IllegalArgumentException{
    final private String parametr;
    final private String reason;

    public ParameterNotValidException(String parametr, String reason) {
        this.parametr = parametr;
        this.reason = reason;
    }


}
