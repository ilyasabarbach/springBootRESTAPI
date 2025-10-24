package ma.formation.rest.controller;

import ma.formation.rest.service.exception.BusinessException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import ma.formation.rest.domaine.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice // [1]
public class ExceptionHandlerController extends ResponseEntityExceptionHandler { // [2]

    // Méthode pour gérer les erreurs de validation (@Valid)
    @Override // [3]
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers,
            HttpStatusCode status, WebRequest request) {

        List<String> details = new ArrayList<>();
        // On boucle sur toutes les erreurs de validation trouvées
        for (ObjectError error : ex.getBindingResult().getAllErrors()) {
            details.add(error.getDefaultMessage()); // [4]
        }

        ErrorResponse error = new ErrorResponse("Validation Failed", details);
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST); // [5]
    }

    // Méthode pour gérer nos erreurs "métier" personnalisées
    @ExceptionHandler(value = BusinessException.class) // [6]
    public final ResponseEntity<Object> handleBusinessException(
            BusinessException ex, WebRequest request) {

        List<String> details = new ArrayList<>();
        details.add(ex.getLocalizedMessage()); // [7]

        ErrorResponse error = new ErrorResponse("Functional errors", details);
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST); // [5]
    }

    // Méthode pour gérer TOUTES les autres erreurs (erreurs techniques)
    @ExceptionHandler(Exception.class) // [8]
    public final ResponseEntity<Object> handleOtherExceptions(
            Exception ex, WebRequest request) {

        List<String> details = new ArrayList<>();
        details.add(ex.getMessage());

        ErrorResponse error = new ErrorResponse("Technical error, please consult your administrator", details);
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR); // [9]
    }
}