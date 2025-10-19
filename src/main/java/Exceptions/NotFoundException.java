package Exceptions;

import lombok.AllArgsConstructor;
import org.aspectj.weaver.ast.Not;

import java.io.Serial;

@AllArgsConstructor
public class NotFoundException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = -5326990354026741968L;

    public NotFoundException(String message) {
        super(message);
    }
}
