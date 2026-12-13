package dev.safwan.todo;

import jakarta.validation.constraints.Size;

public record UpdateTodoRequest(@Size(max = 200) String title, @Size(max = 5000) String content, Boolean done) {

}

