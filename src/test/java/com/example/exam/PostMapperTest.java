package com.example.exam;

import com.example.exam.dto.PostDto;
import com.example.exam.entity.Journalist;
import com.example.exam.entity.Post;
import com.example.exam.mapper.PostMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class PostMapperTest {

    @Autowired
    private PostMapper postMapper;

    @Test
    void convertEntityToDtoTest() {

        Journalist journalist = new Journalist(1L, "malika", "Adeeva");
        Post post = new Post(1L, "Test Title", "Test Content", journalist);

        PostDto dto = postMapper.toDto(post);
        Assertions.assertNotNull(dto);

        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getTitle());
        Assertions.assertNotNull(dto.getContent());
        Assertions.assertNotNull(dto.getJournalistId());

        Assertions.assertEquals(post.getId(), dto.getId());
        Assertions.assertEquals(post.getTitle(), dto.getTitle());
        Assertions.assertEquals(post.getContent(), dto.getContent());
        Assertions.assertEquals(post.getJournalist().getId(), dto.getJournalistId());
    }

    @Test
    void convertDtoToEntityTest() {

        PostDto dto = new PostDto(1L, "Test Title", "Test Content", 1L);

        Post entity = postMapper.toEntity(dto);

        Assertions.assertNotNull(entity);

        Assertions.assertNotNull(entity.getId());
        Assertions.assertNotNull(entity.getTitle());
        Assertions.assertNotNull(entity.getContent());
        Assertions.assertNotNull(entity.getJournalist());

        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getTitle(), entity.getTitle());
        Assertions.assertEquals(dto.getContent(), entity.getContent());
        Assertions.assertEquals(dto.getJournalistId(), entity.getJournalist().getId());
    }

    @Test
    void convertListEntityToListDtoTest() {

        Journalist journalist = new Journalist(1L, "Zhaniya", "Abuova");

        List<Post> entityList = new ArrayList<>();
        entityList.add(new Post(1L, "Title1", "Content1", journalist));
        entityList.add(new Post(2L, "Title2", "Content2", journalist));
        entityList.add(new Post(3L, "Title3", "Content3", journalist));

        List<PostDto> dtoList = postMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertNotEquals(0, dtoList.size());
        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {
            Post entity = entityList.get(i);
            PostDto dto = postMapper.toDto(entity);

            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getTitle());
            Assertions.assertNotNull(dto.getContent());
            Assertions.assertNotNull(dto.getJournalistId());

            Assertions.assertEquals(entity.getId(), dto.getId());
            Assertions.assertEquals(entity.getTitle(), dto.getTitle());
            Assertions.assertEquals(entity.getContent(), dto.getContent());
            Assertions.assertEquals(entity.getJournalist().getId(), dto.getJournalistId());
        }
    }

}

