package din.me.b01e1rest.service;

import din.me.b01e1rest.dto.UserAddDto;
import din.me.b01e1rest.dto.UserDto;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UserDto addNew(UserAddDto userAddDto);
    UserDto getById(UUID id);
    void deleteById(UUID id);
    List<UserDto> getAll();
}
