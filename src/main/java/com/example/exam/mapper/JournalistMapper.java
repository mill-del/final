package com.example.exam.mapper;

import com.example.exam.dto.JournalistDto;
import com.example.exam.entity.Journalist;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface JournalistMapper {
    JournalistDto toDto(Journalist journalist);
    Journalist toEntity(JournalistDto dto);
    List<JournalistDto> toDtoList(List<Journalist> journalist);
}


