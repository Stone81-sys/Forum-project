package org.example.forumproject.exception;

import org.example.forumproject.common.AppResult;

/*自定义异常*/
public class ApplicationException extends RuntimeException{
    public AppResult errorResult;

    public AppResult getErrorResult() {
        return errorResult;
    }

    public ApplicationException(AppResult errorResult) {
        super(errorResult.getMessage());
        this.errorResult=errorResult;
    }

    public ApplicationException(String message) {
        super(message);
    }

    public ApplicationException(String message, Throwable cause) {
        super(message, cause);
    }

    public ApplicationException(Throwable cause) {
        super(cause);
    }
}
