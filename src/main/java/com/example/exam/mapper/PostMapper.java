package com.example.exam.mapper;
import com.example.exam.dto.PostDto;
import com.example.exam.entity.Post;
import org.mapstruct.*;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PostMapper {
    @Mapping(source = "user.id", target = "userId")
    PostDto toDto(Post post);

    @Mapping(source = "userId", target = "user.id")
    Post toEntity(PostDto dto);

    List<PostDto> toDtoList(List<Post> postList);

}

