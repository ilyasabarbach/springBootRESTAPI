package ma.formation.rest.domaine;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data // [1]
@NoArgsConstructor // [2]
@AllArgsConstructor // [3]
@Builder // [4]
public class ArticleDTO implements Serializable { // [5]

    private Long id;

    @Size(min = 1, max = 30, message = "description size must be between 1 and 30") // [6]
    private String description;

    private Double price;

    @Min(value = 1, message = "The quantity value must be greeter than 1") // [7]
    private Double quantity;
}