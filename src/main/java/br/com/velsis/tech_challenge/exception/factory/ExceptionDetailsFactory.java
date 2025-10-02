package br.com.velsis.tech_challenge.exception.factory;

import br.com.velsis.tech_challenge.controllers.dtos.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.context.request.WebRequest;

public class ExceptionDetailsFactory {

    private ExceptionDetailsFactory() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static ErrorResponseDTO createProblem(String type, HttpStatus status, String detail, WebRequest request) {
        return new ErrorResponseDTO(
                type,
                status.getReasonPhrase(),
                status.value(),
                detail,
                request.getDescription(false).replace("uri=", "")
        );
    }
}
