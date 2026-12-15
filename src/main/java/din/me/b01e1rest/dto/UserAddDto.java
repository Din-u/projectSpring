package din.me.b01e1rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record UserAddDto(
        @NotBlank
        @Size(min = 5, max = 20)
        String username,
        @NotBlank
        @Size(min = 5, max = 12)
        String password,
        @NotBlank
        @Size(min = 5, max = 24)
        String fullname
) {
}
