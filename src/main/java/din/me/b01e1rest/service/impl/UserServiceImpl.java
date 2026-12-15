package din.me.b01e1rest.service.impl;

import din.me.b01e1rest.dto.UserAddDto;
import din.me.b01e1rest.dto.UserDto;
import din.me.b01e1rest.mapper.UserMapper;
import din.me.b01e1rest.model.User;
import din.me.b01e1rest.repository.UserRepository;
import din.me.b01e1rest.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public void deleteById(UUID id) {
//        if (userRepository.existsById(id)) {
//            throw
//        }

    }

    @Override
    public UserDto getById(UUID id) {
    return userRepository.findById(id)
            .map(userMapper::userToUserDto)
            .orElse(null);
    }

    @Override
    public UserDto addNew(UserAddDto userAddDto) {
        User user = userMapper.userAddDtoToUser(userAddDto);
        user.setId(UUID.randomUUID());
        User savedUser = userRepository.save(user);
        return new UserDto(savedUser.getId() , savedUser.getFullname());
    }

    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::userToUserDto)
                .toList();
    }
}
