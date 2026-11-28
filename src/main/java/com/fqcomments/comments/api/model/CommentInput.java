package com.fqcomments.comments.api.model;

import lombok.Builder;

@Builder
public record CommentInput(
        String text,
        String author
) {
}
