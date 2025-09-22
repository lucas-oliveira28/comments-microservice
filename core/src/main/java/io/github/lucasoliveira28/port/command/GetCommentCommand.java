package io.github.lucasoliveira28.port.command;

import io.github.lucasoliveira28.model.response.CommentDTO;

public interface GetCommentCommand {

    CommentDTO getComment(Long postId, String comment);

}
