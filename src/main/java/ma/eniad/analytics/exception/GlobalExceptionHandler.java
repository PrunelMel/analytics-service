package ma.eniad.analytics.exception;

import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> notFound(ResourceNotFoundException e, HttpServletRequest r) {
        return build(HttpStatus.NOT_FOUND, "NOT_FOUND", e.getMessage(), r);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiError> badRequest(MissingServletRequestParameterException e, HttpServletRequest r) {
        return build(HttpStatus.BAD_REQUEST, "BAD_REQUEST", e.getMessage(), r);
    }

    @ExceptionHandler(UnsupportedOperationException.class)
    public ResponseEntity<ApiError> notImplemented(UnsupportedOperationException e, HttpServletRequest r) {
        return build(HttpStatus.NOT_IMPLEMENTED, "NOT_IMPLEMENTED", e.getMessage(), r);
    }

    private ResponseEntity<ApiError> build(HttpStatus s, String code, String msg, HttpServletRequest r) {
        return ResponseEntity.status(s).body(new ApiError(Instant.now(), s.value(), code, msg, r.getRequestURI()));
    }
}
