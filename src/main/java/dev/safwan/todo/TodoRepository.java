package dev.safwan.todo;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, UUID> {
    Page<Todo> findByOwnerId(UUID ownerId, Pageable pageable);
    Optional<Todo> findByIdAndOwnerId(UUID todoId, UUID ownerId);
}
