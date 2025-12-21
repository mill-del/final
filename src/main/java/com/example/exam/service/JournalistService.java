package com.example.exam.service;
import com.example.exam.dto.PostDto;
import com.example.exam.mapper.PostMapper;
import com.example.exam.entity.Post;
import com.example.exam.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JournalistService {

    private final JournalistRepository journalistRepository;
    private final JournalistMapper journalistMapper;

    public List<JournalistDto> getAll() {
        return journalistMapper.toDtoList(JournalistRepository.findAll());
    }
    public JournalistDto getById(Long id) {
        Journalist journalist = JournalistRepository.findById(id).orElse(null);
        if (journalist == null) return null;
        return journalistMapper.toDto(journalist);
    }
    public JournalistDto addJournalist(JournalistDto journalistDto) {
        Journalist journalist = journalistMapper.toEntity(journalistDto);
        Journalist saved = journalistRepository.save(journalist);
        return journalistMapper.toDto(saved);
    }

    public JournalistDto updateJournalist(Long id, JournalistDto journalistDto) {
        Journalist journalist = journalistRepository.findById(id).orElse(null);
        if (journalist == null) return null;
        Journalist update = journalistMapper.toEntity(journalistDto);
        journalist.setTitle(update.getTitle());
        journalist.setContent(update.getContent());
        return journalistMapper.toDto(postRepository.save(post));
    }

    public Boolean deletePost(Long id) {
        journalistRepository.deleteById(id);
        Post post = journalistRepository.findById(id).orElse(null);
        return post == null;
    }
}

