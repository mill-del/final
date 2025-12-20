package com.example.exam;
import com.example.exam.dto.UserDto;
import com.example.exam.entity.User;
import com.example.exam.mapper.UserMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.ArrayList;
import java.util.List;


@SpringBootTest
public class UserMapperTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    void convertEntityToDtoTest() {

        User user = new User(1L, "malika", "mail@example.com");

        UserDto dto = userMapper.toDto(user);
        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getUsername());
        Assertions.assertNotNull(dto.getEmail());

    }

    @Test
    void convertDtoToEntityTest() {

        UserDto dto = new UserDto(1L, "malika", "malika@gmail.com");
        User entity = userMapper.toEntity(dto);

        Assertions.assertNotNull(entity);
        Assertions.assertNotNull(entity.getId());
        Assertions.assertNotNull(entity.getUsername());
        Assertions.assertNotNull(entity.getEmail());
        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getUsername(), entity.getUsername());
        Assertions.assertEquals(dto.getEmail(), entity.getEmail());
    }

    @Test
    void convertListEntityToListDtoTest() {
        List<User> entityList = new ArrayList<>();
        entityList.add(new User(1L, "malika", "malika@gmail.com"));
        entityList.add(new User(2L, "Test", "test@gmail.com"));
        entityList.add(new User(3L, "Testova", "testova@gmail.com"));

        List<UserDto> dtoList = userMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertNotEquals(0, dtoList.size());
        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {
            User entity = entityList.get(i);
            UserDto dto = userMapper.toDto(entity);

            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getUsername());
            Assertions.assertNotNull(dto.getEmail());

            Assertions.assertEquals(entity.getId(), dto.getId());
            Assertions.assertEquals(entity.getUsername(), dto.getUsername());
            Assertions.assertEquals(entity.getEmail(), dto.getEmail());

        }
    }
}



