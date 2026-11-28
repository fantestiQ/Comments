package com.fqcomments.comments.api.web.client;

import com.fqcomments.comments.api.model.CommentInput;

import java.util.Optional;


public interface ModerationClient {

    CommentInput validateComment(CommentInput comment);
}
