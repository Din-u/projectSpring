package din.me.b01e1rest.mapper;

import din.me.b01e1rest.dto.UserAddDto;
import din.me.b01e1rest.dto.UserDto;
import din.me.b01e1rest.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    //1.Source type -> Parameter
    //2.Destination type or TargetType -> Return type

    User userAddDtoToUser(UserAddDto userAddDto);
    UserDto userToUserDto(User user);
}
