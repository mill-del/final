package com.example.exam.service;

import com.example.exam.dto.JournalistDto;
import com.example.exam.entity.Journalist;
import com.example.exam.mapper.JournalistMapper;
import com.example.exam.repository.JournalistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class JournalistService {
    private final JournalistMapper journalistMapper;
    private final JournalistRepository journalistRepository;

    public List<JournalistDto> getAll() {
        return journalistMapper.toDtoList(journalistRepository.findAll());
    }


    public JournalistDto getById(Long id) {
        return journalistMapper.toDto(journalistRepository.findById(id).orElse(null));
    }

    public JournalistDto addJournalist(JournalistDto journalistDto) {
        return journalistMapper.toDto(journalistRepository.save(journalistMapper.toEntity(journalistDto)));
    }

    public JournalistDto updateJournalist(Long id, JournalistDto journalistDto) {
        Journalist dto = journalistMapper.toEntity(journalistDto);
        Journalist ent = journalistRepository.findById(id).orElse(null);
        ent.setFirstName(dto.getFirstName());
        ent.setLastName(dto.getLastName());
        return journalistMapper.toDto(journalistRepository.save(ent));
    }

    public Boolean deleteJournalist(Long id) {
        if (!journalistRepository.existsById(id)) {
            return false;  // записи не существовало
        }
        journalistRepository.deleteById(id);
        return true;
    }
}
