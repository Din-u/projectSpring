package din.me.b01e1rest.controller;

import din.me.b01e1rest.dto.UserAddDto;
import din.me.b01e1rest.dto.UserDto;
import din.me.b01e1rest.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public UserDto addNew(@Valid @RequestBody UserAddDto userAddDto) {
        return userService.addNew(userAddDto);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById( @PathVariable UUID id) {
        userService.deleteById(id);
    }


    @GetMapping("/{id}")
    public UserDto getById(@PathVariable UUID id) {
        return userService.getById(id);
    }

    private final UserService userService;
    @GetMapping

    public List<UserDto> getAll(){
        return userService.getAll();
    }

}
