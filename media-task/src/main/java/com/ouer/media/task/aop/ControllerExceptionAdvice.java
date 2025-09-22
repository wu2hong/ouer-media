package com.ouer.media.task.aop;

import com.ouer.media.task.model.ResultBean;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

@RestControllerAdvice
public class ControllerExceptionAdvice {

    private static final Logger logger = LoggerFactory.getLogger(ControllerExceptionAdvice.class);

    @Autowired
    HttpServletRequest httpServletRequest;

    private void logErrorRequest(Exception ex) {
        logger.error("error_request:url={},msg={}", httpServletRequest.getRequestURI(), ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResultBean<?> handlerMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        logErrorRequest(ex);
        BindingResult bindingResult = ex.getBindingResult();
        StringBuilder sb = new StringBuilder("failed_valid:");
        for (FieldError fieldError : bindingResult.getFieldErrors()) {
            sb.append(fieldError.getField()).append(":").append(fieldError.getDefaultMessage()).append(";");
        }
        return ResultBean.failed(sb.toString(), ResultBean.FAIL_VALID);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResultBean<?> handlerRuntimeException(RuntimeException ex) {
        logErrorRequest(ex);
        return ResultBean.failed(ex.getMessage());
    }

    @ExceptionHandler(HttpClientErrorException.class)
    public ResultBean<?> handlerHttpClientErrorException(HttpClientErrorException ex) {
        logErrorRequest(ex);
        return ResultBean.failed(ex.getMessage());
    }

}
