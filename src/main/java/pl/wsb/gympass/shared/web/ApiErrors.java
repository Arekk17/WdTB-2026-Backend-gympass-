package pl.wsb.gympass.shared.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.gympass.shared.application.BusinessRuleException;
import pl.wsb.gympass.shared.application.NotFoundException;

import java.util.Map;
import java.util.TreeMap;

/**
 * Wspólna obsługa błędów dla wszystkich kontrolerów: wyjątki z serwisów → odpowiedź HTTP
 * w formacie ProblemDetail (RFC 9457) z polami status, title, detail.
 */
@RestControllerAdvice
public class ApiErrors {

    // brak elementu (np. GET /api/member-passes/999) → 404
    @ExceptionHandler(NotFoundException.class)
    public ProblemDetail notFound(NotFoundException e) {
        return problem(HttpStatus.NOT_FOUND, "Nie znaleziono", e.getMessage());
    }

    // złamana reguła biznesowa (np. usunięcie klubowicza z karnetami) → 409
    @ExceptionHandler(BusinessRuleException.class)
    public ProblemDetail businessRule(BusinessRuleException e) {
        return problem(HttpStatus.CONFLICT, "Konflikt z regułą biznesową", e.getMessage());
    }

    // błędne dane z @Valid @RequestBody → 400 z listą pól i komunikatów
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail invalid(MethodArgumentNotValidException e) {
        Map<String, String> fields = new TreeMap<>();
        e.getBindingResult().getFieldErrors().forEach(f -> fields.putIfAbsent(f.getField(), f.getDefaultMessage()));
        ProblemDetail problem = problem(HttpStatus.BAD_REQUEST, "Błędne dane", "Popraw pola: " + fields.keySet());
        problem.setProperty("errors", fields);
        return problem;
    }

    private static ProblemDetail problem(HttpStatus status, String title, String detail) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setTitle(title);
        return problem;
    }
}
