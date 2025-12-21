package com.example.exam.mapper;
import com.example.exam.dto.PostDto;
import com.example.exam.entity.Post;
import org.mapstruct.*;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PostMapper {
    PostDto toDto(Post post);
    Post toEntity(PostDto dto);
    List<PostDto> toDtoList(List<Post> postList);

}

