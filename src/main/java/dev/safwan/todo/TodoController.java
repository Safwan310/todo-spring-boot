package dev.safwan.todo;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.Sort;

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
    public Page<TodoResponse> list(@PageableDefault(sort = "createdAt", direction = Sort.Direction.DESC)Pageable pageable, @AuthenticationPrincipal Jwt jwt){
        UUID ownerId = UUID.fromString(jwt.getSubject());
        Page<Todo> listPage = todoRepository.findByOwnerId(ownerId,pageable);
        return listPage.map(TodoResponse::from);
    }

    @GetMapping("/{id}")
    public TodoResponse getATodoRecord(@PathVariable("id") UUID todoId, @AuthenticationPrincipal Jwt jwt){
        UUID currentUserId = UUID.fromString(jwt.getSubject());
        Todo todoRecord = todoRepository.findByIdAndOwnerId(todoId,currentUserId).orElseThrow(() -> new TodoNotFoundException("Resource Not Found"));
        return TodoResponse.from(todoRecord);
    }

    @PatchMapping("/{id}") @Transactional 
    public TodoResponse updateATodoRecord(@PathVariable("id") UUID todoId,@Valid @RequestBody UpdateTodoRequest req, @AuthenticationPrincipal Jwt jwt){
        UUID currentUserId = UUID.fromString(jwt.getSubject());
        Todo todoRecord = todoRepository.findByIdAndOwnerId(todoId,currentUserId).orElseThrow(() -> new TodoNotFoundException("Resource Not Found"));
        if(req.content() != null){
            todoRecord.setContent(req.content());
        }
        if(req.done() != null){
            todoRecord.setDone(req.done());
        }
        if(req.title() != null){
            todoRecord.setTitle(req.title());
        }
        todoRepository.flush();//to set proper value for updatedAt
        return TodoResponse.from(todoRecord);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteATodoRecord(@PathVariable("id") UUID todoId, @AuthenticationPrincipal Jwt jwt){
        UUID currentUserId = UUID.fromString(jwt.getSubject());
        Todo todoRecord = todoRepository.findByIdAndOwnerId(todoId,currentUserId).orElseThrow(() -> new TodoNotFoundException("Resource Not Found"));
        todoRepository.delete(todoRecord);
    }
}
