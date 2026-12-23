package com.varunsambanni.issuetracker.service;

import com.varunsambanni.issuetracker.dto.CreateTagRequest;
import com.varunsambanni.issuetracker.dto.TagResponse;
import com.varunsambanni.issuetracker.entity.Tag;
import com.varunsambanni.issuetracker.exception.DuplicateTagException;
import com.varunsambanni.issuetracker.exception.TagNotFoundException;
import com.varunsambanni.issuetracker.repository.TagRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class TagService {
    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository){
        this.tagRepository = tagRepository;
    }

    public List<TagResponse> getAllTags(){
        return tagRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public TagResponse createTag(CreateTagRequest request){
        String name = request.name().trim();
        tagRepository.findByNameIgnoreCase(name)
                .ifPresent(existingTag -> {
                    throw new DuplicateTagException((name));
                });
        Tag savedTag = tagRepository.save(new Tag(name)) ;
        return toResponse(savedTag);
    }

    @Transactional
    public void deleteTag(Long tagId){
        Tag tag = tagRepository.findById(tagId)
                .orElseThrow(
                        () -> new TagNotFoundException(tagId)
                );
        tagRepository.delete(tag);
    }

    private TagResponse toResponse(Tag tag){
        return new TagResponse(tag.getId(), tag.getName()) ;
    }


}
