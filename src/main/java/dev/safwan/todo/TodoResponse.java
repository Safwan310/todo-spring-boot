package dev.safwan.todo;

import java.time.Instant;
import java.util.UUID;

public record TodoResponse(
        UUID id,
        String title,
        String content,
        boolean done,
        Instant createdAt,
        Instant updatedAt) {

    static TodoResponse from(Todo t) {
        return new TodoResponse(t.getId(), t.getTitle(), t.getContent(),
                t.isDone(), t.getCreatedAt(), t.getUpdatedAt());
    }
}