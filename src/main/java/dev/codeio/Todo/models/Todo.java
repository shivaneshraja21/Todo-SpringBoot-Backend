package dev.codeio.Todo.models;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
public class Todo {
    @Id
    @SequenceGenerator(
            name = "todo_seq",
            sequenceName = "todo_seq",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "todo_seq"
    )
    Long id;
    @NotNull
    @NotBlank
    @Schema(name = "title", example = "Complete Spring Boot")
    String title;
    @NotNull
    @NotBlank
    String description;
    Boolean isCompleted;
}
