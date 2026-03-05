package org.example.apiexam.error;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class BocataNotFoundException extends RuntimeException {
    public BocataNotFoundException(Long id) {
        super("No s'ha trobat el bocata amb id " + id);
    }
}
