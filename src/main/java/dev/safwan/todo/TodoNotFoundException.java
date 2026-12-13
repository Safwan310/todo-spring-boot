package dev.safwan.todo;

public class TodoNotFoundException extends RuntimeException{
    TodoNotFoundException(String message){
        super(message);
    }
}