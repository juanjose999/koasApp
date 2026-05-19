package com.koasApp.exceptions;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;

@Setter
@Getter
public class GenericException extends RuntimeException{

    private Integer status;

    public GenericException(String message, Integer status) {
        super(message);
        this.status = status;
    }

}
