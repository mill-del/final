package com.example.exam;

import com.example.exam.dto.PostDto;
import com.example.exam.service.PostService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import java.util.Random;

@SpringBootTest
public class PostServiceTest {

    @Autowired
    private PostService postService;

    @Test
    void getAllTest() {
        List<PostDto> postDtos = postService.getAll();
        Assertions.assertNotNull(postDtos);
        Assertions.assertNotEquals(0, postDtos.size());

        for (PostDto postDto : postDtos) {
            Assertions.assertNotNull(postDto);
            Assertions.assertNotNull(postDto.getId());
            Assertions.assertNotNull(postDto.getTitle());
            Assertions.assertNotNull(postDto.getContent());
            Assertions.assertNotNull(postDto.getJournalistId());
        }
    }

    @Test
    void getByIdTest() {
        List<PostDto> allPosts = postService.getAll();
        if (allPosts.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allPosts.size());
        Long someId = allPosts.get(randomIndex).getId();

        PostDto postDto = postService.getById(someId);
        Assertions.assertNotNull(postDto);
        Assertions.assertEquals(someId, postDto.getId());
        Assertions.assertNotNull(postDto.getTitle());
        Assertions.assertNotNull(postDto.getContent());
        Assertions.assertNotNull(postDto.getJournalistId());

        PostDto nonExistent = postService.getById(-1L);
        Assertions.assertNull(nonExistent);
    }

    @Test
    void addPostTest() {
        PostDto postDto = new PostDto();
        postDto.setTitle("Test Post");
        postDto.setContent("Content for test post");
        postDto.setJournalistId(1L);

        PostDto createdPost = postService.addPost(postDto);

        Assertions.assertNotNull(createdPost);
        Assertions.assertNotNull(createdPost.getId());
        Assertions.assertEquals(postDto.getTitle(), createdPost.getTitle());
        Assertions.assertEquals(postDto.getContent(), createdPost.getContent());
        Assertions.assertEquals(postDto.getJournalistId(), createdPost.getJournalistId());

        PostDto getPost = postService.getById(createdPost.getId());
        Assertions.assertNotNull(getPost);
        Assertions.assertEquals(createdPost.getId(), getPost.getId());
        Assertions.assertEquals(createdPost.getTitle(), getPost.getTitle());
        Assertions.assertEquals(createdPost.getContent(), getPost.getContent());
        Assertions.assertEquals(createdPost.getJournalistId(), getPost.getJournalistId());
    }

    @Test
    void updatePostTest() {
        List<PostDto> allPosts = postService.getAll();
        if (allPosts.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allPosts.size());
        Long someId = allPosts.get(randomIndex).getId();

        PostDto postDto = new PostDto();
        postDto.setTitle("Updated Title");
        postDto.setContent("Updated Content");
        postDto.setJournalistId(1L);

        PostDto updatedPost = postService.updatePost(someId, postDto);
        Assertions.assertNotNull(updatedPost);
        Assertions.assertEquals(someId, updatedPost.getId());
        Assertions.assertEquals(postDto.getTitle(), updatedPost.getTitle());
        Assertions.assertEquals(postDto.getContent(), updatedPost.getContent());
        Assertions.assertEquals(postDto.getJournalistId(), updatedPost.getJournalistId());

        PostDto checkPost = postService.getById(someId);
        Assertions.assertNotNull(checkPost);
        Assertions.assertEquals(updatedPost.getId(), checkPost.getId());
        Assertions.assertEquals(updatedPost.getTitle(), checkPost.getTitle());
        Assertions.assertEquals(updatedPost.getContent(), checkPost.getContent());
        Assertions.assertEquals(updatedPost.getJournalistId(), checkPost.getJournalistId());
    }

    @Test
    void deletePostTest() {
        List<PostDto> allPosts = postService.getAll();
        if (allPosts.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allPosts.size());
        Long someId = allPosts.get(randomIndex).getId();

        Assertions.assertTrue(postService.deletePost(someId));

        PostDto postDto = postService.getById(someId);
        Assertions.assertNull(postDto);
    }
}
