package io.github.lucasoliveira28.usecase;


import io.github.lucasoliveira28.model.Post;
import io.github.lucasoliveira28.model.response.CommentDTO;
import io.github.lucasoliveira28.port.command.GetCommentCommand;
import io.github.lucasoliveira28.port.integration.JsonplaceholderIntegration;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CommentFlow implements GetCommentCommand {

    private final JsonplaceholderIntegration integration;

    @Override
    public CommentDTO getComment(Long postId, String comment) {
        var post = integration.getPostById(postId);
        return buildCommentDTO(post, comment);
    }

    private CommentDTO buildCommentDTO(Post post, String comment){
        return CommentDTO.builder()
                .post(post)
                .comment(comment)
                .build();
    }
}
