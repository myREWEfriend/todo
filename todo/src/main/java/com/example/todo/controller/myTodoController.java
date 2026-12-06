package com.example.todo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class myTodoController {

    @RequestMapping( "/home")
    public String main() {
        return "index.html";
    }

    @RequestMapping("/another")
    public String home() {
        return "myTodo.html";
    }

}
