package din.me.b01e1rest.dto;

import java.util.UUID;

public record UserDto(
        UUID id,
        String fullname
) {
}
