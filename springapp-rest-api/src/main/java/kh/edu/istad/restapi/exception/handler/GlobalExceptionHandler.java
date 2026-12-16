package kh.edu.istad.restapi.exception.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetail handleValidation(MethodArgumentNotValidException ex) {
        // create arrayList to store error object
        List<Map<String, Object>> errorList = new ArrayList<>();
        ex.getFieldErrors().forEach(error ->{
            Map<String, Object> errorObject = new HashMap<>();
            errorObject.put("field", error.getField());
            errorObject.put("reason", error.getDefaultMessage());
            errorList.add(errorObject);
        });
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                ex.getStatusCode(),
                "Request content is invalid"
        );
        problemDetail.setProperties(Map.of("error", errorList));
        return problemDetail;
    }

    @ExceptionHandler(ResponseStatusException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ProblemDetail> handle(ResponseStatusException ex) {
        // Create object of Problem detail
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                ex.getStatusCode(),
                ex.getReason()
        );

        return ResponseEntity
                .status(ex.getStatusCode())
                .body(problemDetail);
    }
}
