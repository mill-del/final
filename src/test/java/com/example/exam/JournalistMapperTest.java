package com.example.exam;

import com.example.exam.dto.JournalistDto;
import com.example.exam.entity.Journalist;
import com.example.exam.mapper.JournalistMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.ArrayList;
import java.util.List;


@SpringBootTest
public class JournalistMapperTest {

    @Autowired
    private JournalistMapper journalistMapper;

    @Test
    void convertEntityToDtoTest() {

        Journalist journalist = new Journalist(1L, "malika", "mail@example.com");

        JournalistDto dto = journalistMapper.toDto(journalist);
        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getFirstName());
        Assertions.assertNotNull(dto.getLastName());

    }

    @Test
    void convertDtoToEntityTest() {

        JournalistDto dto = new JournalistDto(1L, "malika", "malika@gmail.com");
        Journalist entity = journalistMapper.toEntity(dto);

        Assertions.assertNotNull(entity);
        Assertions.assertNotNull(entity.getId());
        Assertions.assertNotNull(entity.getFirstName());
        Assertions.assertNotNull(entity.getLastName());
        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getFirstName(), entity.getFirstName());
        Assertions.assertEquals(dto.getLastName(), entity.getLastName());
    }

    @Test
    void convertListEntityToListDtoTest() {
        List<Journalist> entityList = new ArrayList<>();
        entityList.add(new Journalist(1L, "malika", "malika@gmail.com"));
        entityList.add(new Journalist(2L, "Test", "test@gmail.com"));
        entityList.add(new Journalist(3L, "Testova", "testova@gmail.com"));

        List<JournalistDto> dtoList = journalistMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertNotEquals(0, dtoList.size());
        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {
            Journalist entity = entityList.get(i);
            JournalistDto dto = journalistMapper.toDto(entity);

            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getFirstName());
            Assertions.assertNotNull(dto.getLastName());

            Assertions.assertEquals(entity.getId(), dto.getId());
            Assertions.assertEquals(entity.getFirstName(), dto.getFirstName());
            Assertions.assertEquals(entity.getLastName(), dto.getLastName());

        }
    }
}

