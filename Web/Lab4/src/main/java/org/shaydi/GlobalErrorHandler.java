package org.shaydi;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@ControllerAdvice
public class GlobalErrorHandler {
    private static final String STUDENT = "Shalabodov Yaroslav Dmitrievich, Р3210, Variant 432423";

    @ModelAttribute("student")
    public String student() {
        return STUDENT;
    }

    @ExceptionHandler({NoHandlerFoundException.class, NoResourceFoundException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(Model model) {
        model.addAttribute("student", student());
        model.addAttribute("status", 404);
        model.addAttribute("title", "Not Found");
        model.addAttribute("message", "This page does not exist.");
        return "error";
    }

    @ExceptionHandler({HttpRequestMethodNotSupportedException.class})
    @ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
    public String handleWrongMethod(HttpRequestMethodNotSupportedException exception, Model model) {
        model.addAttribute("student", student());
        model.addAttribute("status", 405);
        model.addAttribute("title", "Method Not Allowed");
        model.addAttribute("message", "Method " + exception.getMethod() + " is not supported here." );
        return "error";
    }
}
