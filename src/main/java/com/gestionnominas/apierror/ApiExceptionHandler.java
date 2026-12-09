package com.gestionnominas.apierror;

import com.gestionnominas.controller.EmpleadoRestController;
import com.gestionnominas.excepciones.DatosNoCorrectosException;
import com.gestionnominas.excepciones.EmpleadoConflictException;
import com.gestionnominas.excepciones.EmpleadoNotFoundException;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice(assignableTypes = EmpleadoRestController.class)
public class ApiExceptionHandler {

    @ExceptionHandler(EmpleadoNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(EmpleadoNotFoundException ex) {
        ApiErrorResponse error = new ApiErrorResponse("EMP-404", ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EmpleadoConflictException.class)
    public ResponseEntity<ApiErrorResponse> handleConflict(EmpleadoConflictException ex) {
        ApiErrorResponse error = new ApiErrorResponse("EMP-409", ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
        String detalle = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .collect(Collectors.joining(" | "));
        ApiErrorResponse error = new ApiErrorResponse("EMP-400", detalle);
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({DatosNoCorrectosException.class, IllegalArgumentException.class})
    public ResponseEntity<ApiErrorResponse> handleBadRequest(Exception ex) {
        ApiErrorResponse error = new ApiErrorResponse("EMP-400", ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String detalle = "El parámetro '" + ex.getName() + "' tiene un valor no válido.";
        ApiErrorResponse error = new ApiErrorResponse("EMP-400", detalle);
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErrorResponse> handleUnreadableMessage(HttpMessageNotReadableException ex) {
        Throwable cause = ex.getMostSpecificCause();
        String detalle = (cause != null && cause.getMessage() != null)
                ? cause.getMessage()
                : "El cuerpo JSON de la petición no es válido.";
        ApiErrorResponse error = new ApiErrorResponse("EMP-400", detalle);
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
