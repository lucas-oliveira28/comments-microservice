package io.github.lucasoliveira28.controller;

import io.github.lucasoliveira28.dto.CommentRequestDTO;
import io.github.lucasoliveira28.dto.CommentResponseDTO;
import io.github.lucasoliveira28.mapper.CommentResponseMapper;
import io.github.lucasoliveira28.port.command.GetCommentCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentResponseMapper mapper;
    private final GetCommentCommand command;

    @PostMapping("/new")
    public ResponseEntity<CommentResponseDTO> getComment(@RequestBody CommentRequestDTO commentRequestDTO) {
        var commentDTO = command.getComment(commentRequestDTO.getPostId(), commentRequestDTO.getComment());
        var commentResponseDTO = mapper.toCommentResponseDTO(commentDTO);
        return ResponseEntity.ok(commentResponseDTO);
    }


}
