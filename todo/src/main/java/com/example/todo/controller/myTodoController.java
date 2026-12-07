package com.example.todo.controller;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class myTodoController {

    @Autowired
    private TodoRepository todoRepository;

    //Todo add
    @PostMapping("/add")
    public Todo addTodo(@RequestParam String task){
        Todo todo = new Todo();
        todo.setTask(task);
        todo.setCompleted(false);
        todoRepository.save(todo);
        return todo;
    }

    //Todo get
    @GetMapping("/todos")
    public List<Todo> getTodo(){
        return todoRepository.findAll();//JSON 형식으로 반환
    }

    //Todo delete
    @DeleteMapping("/delete/{id}")
    public void deleteTodo(@PathVariable Long id){
        todoRepository.deleteById(id);
    }

    @PutMapping("/update/{id}")
    public Todo updateTodo(@PathVariable Long id, @RequestParam(required = false) Boolean completed) {
        Todo todo = todoRepository.findById(id).orElseThrow();
        if (completed != null) {
            todo.setCompleted(completed);
        }
        todoRepository.save(todo);
        return todo;
    }
}
