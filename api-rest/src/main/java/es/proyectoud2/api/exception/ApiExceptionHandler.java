package es.proyectoud2.api.exception;

import es.proyectoud2.api.service.RecursoNoEncontradoException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;

@RestControllerAdvice
public class ApiExceptionHandler {
    private Map<String,Object> cuerpo(HttpStatus status,String mensaje){
        Map<String,Object> body=new LinkedHashMap<>();
        body.put("fecha",LocalDateTime.now()); body.put("estado",status.value());
        body.put("error",status.getReasonPhrase()); body.put("mensaje",mensaje);
        return body;
    }
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<Map<String,Object>> noEncontrado(RecursoNoEncontradoException ex){return ResponseEntity.status(HttpStatus.NOT_FOUND).body(cuerpo(HttpStatus.NOT_FOUND,ex.getMessage()));}
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,Object>> solicitudIncorrecta(IllegalArgumentException ex){return ResponseEntity.badRequest().body(cuerpo(HttpStatus.BAD_REQUEST,ex.getMessage()));}
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> validacion(MethodArgumentNotValidException ex){
        String mensaje=ex.getBindingResult().getFieldErrors().stream().map(e->e.getField()+": "+e.getDefaultMessage()).findFirst().orElse("Datos no válidos");
        return ResponseEntity.badRequest().body(cuerpo(HttpStatus.BAD_REQUEST,mensaje));
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String,Object>> integridad(DataIntegrityViolationException ex){return ResponseEntity.status(HttpStatus.CONFLICT).body(cuerpo(HttpStatus.CONFLICT,"La operación incumple una restricción de la base de datos (duplicados o registros relacionados)."));}
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String,Object>> formato(HttpMessageNotReadableException ex){return ResponseEntity.badRequest().body(cuerpo(HttpStatus.BAD_REQUEST,"El JSON enviado no tiene un formato válido."));}
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> general(Exception ex){return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(cuerpo(HttpStatus.INTERNAL_SERVER_ERROR,"Se ha producido un error interno."));}
}