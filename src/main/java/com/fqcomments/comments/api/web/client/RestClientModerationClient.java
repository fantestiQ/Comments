package com.fqcomments.comments.api.web.client;

import com.fqcomments.comments.api.model.CommentInput;
import com.fqcomments.comments.domain.model.Comment;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class RestClientModerationClient implements ModerationClient {

    private final RestClient client;

    public RestClientModerationClient(RestClientFactory factory) {
        this.client = factory.moderationRestClient();
    }

    @Override
    public CommentInput validateComment(CommentInput comment) {
        return client.post()
                .uri("/api/moderation")
                .retrieve()
                .body(CommentInput.class);
    }
}
