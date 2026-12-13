package dev.safwan.todo;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController @RequestMapping("/api/todos")
public class TodoController {
    TodoRepository todoRepository;
    TodoController(TodoRepository todoRepository){
        this.todoRepository = todoRepository;
    }
    @PostMapping
    public TodoResponse create(@Valid @RequestBody CreateTodoRequest req, @AuthenticationPrincipal Jwt jwt){
        UUID ownerId = UUID.fromString(jwt.getSubject());
        Todo responseTodoObject = todoRepository.save(new Todo(ownerId, req.title(), req.content(), false));
        return TodoResponse.from(responseTodoObject);
    }

    @GetMapping 
    public Page<TodoResponse> list(Pageable pageable, @AuthenticationPrincipal Jwt jwt){
        UUID ownerId = UUID.fromString(jwt.getSubject());
        Page<Todo> listPage = todoRepository.findByOwnerId(ownerId,pageable);
        return listPage.map(TodoResponse::from);
    }
}
