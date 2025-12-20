package com.example.exam.mapper;

import com.example.exam.dto.UserDto;
import com.example.exam.entity.User;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(UserDto userDTO);
    List<UserDto> toDtoList(List<User> userList);
}
