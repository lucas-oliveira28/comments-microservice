package io.github.lucasoliveira28.mapper;

import io.github.lucasoliveira28.dto.CommentResponseDTO;
import io.github.lucasoliveira28.model.response.CommentDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CommentResponseMapper {

    CommentResponseDTO toCommentResponseDTO(CommentDTO commentDTO);

}
