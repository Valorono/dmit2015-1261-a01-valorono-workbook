package dmit2015.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoItemDto {

    private Long id;

    @NotBlank(message = "Name value cannot be blank.")
    private String payeeName;



    private boolean complete;

    private Integer version;

}
