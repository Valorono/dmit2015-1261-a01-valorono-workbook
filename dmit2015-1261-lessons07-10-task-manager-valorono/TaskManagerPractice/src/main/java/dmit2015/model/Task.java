package dmit2015.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.datafaker.Faker;

import java.util.UUID;

@Data
@NoArgsConstructor
public class Task {

    public String id;

    @NotBlank(message = "Description is required")
    @Size(min = 3, message = "Description must contain {min} or more characters")
    public String description;

    @NotNull(message = "Priority is required")
    public TaskPriority priority;
    public boolean done;

    public static Task of(Faker faker) {
        Task newTask = new Task();
        newTask.setId(UUID.randomUUID().toString());
        return newTask;
    }


}
