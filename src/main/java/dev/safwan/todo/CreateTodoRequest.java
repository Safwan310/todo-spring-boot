package dev.safwan.todo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTodoRequest(@NotBlank @Size(max = 200) String title, @Size(max = 5000) String content) {
}
