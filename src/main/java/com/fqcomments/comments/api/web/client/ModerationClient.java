package com.fqcomments.comments.api.web.client;

import com.fqcomments.comments.api.model.CommentInput;


public interface ModerationClient {

    CommentInput validateComment(CommentInput comment);
}
