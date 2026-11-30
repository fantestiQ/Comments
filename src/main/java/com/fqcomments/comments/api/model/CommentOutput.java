package com.fqcomments.comments.api.model;


import com.fqcomments.comments.domain.model.Comment;

import java.time.OffsetDateTime;
import java.util.UUID;

public record CommentOutput(
        UUID id,
        String text,
        String author,
        OffsetDateTime createdAt
) {
    public static CommentOutput create(Comment comment){
        return new CommentOutput(comment.getId(), comment.getText(), comment.getAuthor(), comment.getCreatedAt());
    }
}
