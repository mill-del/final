package com.example.exam;
import com.example.exam.dto.UserDto;
import com.example.exam.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import java.util.Random;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    void getAllTest() {
        List<UserDto> userDtos = userService.getAll();
        Assertions.assertNotNull(userDtos);
        Assertions.assertNotEquals(0, userDtos.size());

        for (UserDto userDto : userDtos) {
            Assertions.assertNotNull(userDto);
            Assertions.assertNotNull(userDto.getId());
            Assertions.assertNotNull(userDto.getUsername());
            Assertions.assertNotNull(userDto.getEmail());
        }
    }

    @Test
    void getByIdTest() {
        List<UserDto> allUsers = userService.getAll();
        if (allUsers.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allUsers.size());
        Long someId = allUsers.get(randomIndex).getId();

        UserDto userDto = userService.getById(someId);
        Assertions.assertNotNull(userDto);
        Assertions.assertEquals(someId, userDto.getId());
        Assertions.assertNotNull(userDto.getUsername());
        Assertions.assertNotNull(userDto.getEmail());

        UserDto nonExistent = userService.getById(-1L);
        Assertions.assertNull(nonExistent);
    }

    @Test
    void addUserTest() {
        UserDto userDto = new UserDto();
        userDto.setUsername("Example");
        userDto.setEmail("example@email.com");

        UserDto createdUser = userService.addUser(userDto);

        Assertions.assertNotNull(createdUser);
        Assertions.assertNotNull(createdUser.getId());
        Assertions.assertEquals(userDto.getUsername(), createdUser.getUsername());
        Assertions.assertEquals(userDto.getEmail(), createdUser.getEmail());

        UserDto getUser = userService.getById(createdUser.getId());
        Assertions.assertNotNull(getUser);
        Assertions.assertEquals(createdUser.getId(), getUser.getId());
        Assertions.assertEquals(createdUser.getUsername(), getUser.getUsername());
        Assertions.assertEquals(createdUser.getEmail(), getUser.getEmail());
    }

    @Test
    void updateUserTest() {
        List<UserDto> allUsers = userService.getAll();
        if (allUsers.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allUsers.size());
        Long someId = allUsers.get(randomIndex).getId();

        UserDto userDto = new UserDto();
        userDto.setUsername("Test");
        userDto.setEmail("Test@email.com");

        UserDto updatedUser = userService.updateUser(someId, userDto);
        Assertions.assertNotNull(updatedUser);
        Assertions.assertEquals(someId, updatedUser.getId());
        Assertions.assertEquals(userDto.getUsername(), updatedUser.getUsername());
        Assertions.assertEquals(userDto.getEmail(), updatedUser.getEmail());

        UserDto checkUser = userService.getById(someId);
        Assertions.assertNotNull(checkUser);
        Assertions.assertEquals(updatedUser.getId(), checkUser.getId());
        Assertions.assertEquals(updatedUser.getUsername(), checkUser.getUsername());
        Assertions.assertEquals(updatedUser.getEmail(), checkUser.getEmail());
    }

    @Test
    void deleteUserTest() {
        List<UserDto> allUsers = userService.getAll();
        if (allUsers.isEmpty()) return;
        Random random = new Random();
        int randomIndex = random.nextInt(allUsers.size());
        Long someId = allUsers.get(randomIndex).getId();

        Assertions.assertTrue(userService.deleteUser(someId));
        UserDto userDto = userService.getById(someId);
        Assertions.assertNull(userDto);
    }
}


