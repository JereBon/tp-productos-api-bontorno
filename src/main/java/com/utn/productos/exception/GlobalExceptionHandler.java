package com.utn.productos.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manejador de excepciones global para la API.
 * Captura las excepciones lanzadas por los controladores
 * y las formatea en una respuesta JSON consistente.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja ProductoNotFoundException. Se dispara cuando no se encuentra un producto.
     *
     * @param ex      La excepción lanzada.
     * @param request El request actual.
     * @return Una ResponseEntity con el error 404 NOT FOUND.
     */
    @ExceptionHandler(ProductoNotFoundException.class)
    public ResponseEntity<ErrorResponse> manejarProductoNoEncontrado(
            ProductoNotFoundException ex,
            WebRequest request) {

        ErrorResponse error = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                "Recurso no encontrado",
                ex.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    /**
     * Maneja StockInsuficienteException. Se dispara al violar una regla de negocio sobre el stock.
     *
     * @param ex      La excepción lanzada.
     * @param request El request actual.
     * @return Una ResponseEntity con el error 409 CONFLICT.
     */
    @ExceptionHandler(StockInsuficienteException.class)
    public ResponseEntity<ErrorResponse> manejarStockInsuficiente(
            StockInsuficienteException ex,
            WebRequest request) {

        ErrorResponse error = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                "Error de negocio",
                ex.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );

        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    /**
     * Maneja MethodArgumentNotValidException. Se dispara por fallos en la validación de DTOs con @Valid.
     *
     * @param ex      La excepción con los errores de validación.
     * @param request El request actual.
     * @return Una ResponseEntity con el error 400 BAD REQUEST y los detalles de los campos inválidos.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> manejarErroresValidacion(
            MethodArgumentNotValidException ex,
            WebRequest request) {

        List<Map<String, String>> errores = new ArrayList<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            Map<String, String> errorMap = new HashMap<>();
            errorMap.put("campo", ((FieldError) error).getField());
            errorMap.put("mensaje", error.getDefaultMessage());
            errores.add(errorMap);
        });

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("timestamp", java.time.LocalDateTime.now());
        respuesta.put("status", HttpStatus.BAD_REQUEST.value());
        respuesta.put("error", "Datos de entrada inválidos");
        respuesta.put("detalle", "Uno o más campos no son válidos.");
        respuesta.put("camposInvalidos", errores);
        respuesta.put("path", request.getDescription(false).replace("uri=", ""));

        return new ResponseEntity<>(respuesta, HttpStatus.BAD_REQUEST);
    }

    /**
     * Manejador para excepciones genéricas no capturadas por otros handlers.
     *
     * @param ex      La excepción lanzada.
     * @param request El request actual.
     * @return Una ResponseEntity con el error 500 INTERNAL SERVER ERROR.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> manejarExcepcionGeneral(
            Exception ex,
            WebRequest request) {

        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Error inesperado",
                "Se ha producido un error inesperado en el servidor. Inténtelo de nuevo más tarde.",
                request.getDescription(false).replace("uri=", "")
        );

        // Es buena práctica loggear el error para debug
        System.err.println("Error no manejado: " + ex.getMessage());
        ex.printStackTrace();

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
