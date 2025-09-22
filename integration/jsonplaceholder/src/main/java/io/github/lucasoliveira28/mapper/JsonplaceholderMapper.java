package io.github.lucasoliveira28.mapper;

import io.github.lucasoliveira28.dto.PostDTO;
import io.github.lucasoliveira28.model.Post;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface JsonplaceholderMapper {

    Post toPost(PostDTO postDTO);

}
