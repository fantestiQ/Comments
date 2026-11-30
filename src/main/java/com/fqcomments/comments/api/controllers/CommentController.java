package com.fqcomments.comments.api.controllers;

import com.fqcomments.comments.api.model.CommentInput;
import com.fqcomments.comments.api.model.CommentOutput;
import com.fqcomments.comments.api.web.client.ModerationClient;
import com.fqcomments.comments.domain.model.Comment;
import com.fqcomments.comments.domain.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentRepository repository;

    private final ModerationClient client;

    @PostMapping
    public ResponseEntity<CommentOutput> create(@RequestBody CommentInput input){
      CommentInput valid = client.validateComment(input);

      if (Objects.isNull(valid)){
          throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT);
      }
        Comment comment = Comment.builder()
                .text(valid.text())
                .author(valid.author())
                .createdAt(OffsetDateTime.now(ZoneId.systemDefault()))
                .build();

        CommentOutput output = CommentOutput.create(repository.saveAndFlush(comment));

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest().path("{id}")
                .buildAndExpand(output.id())
                .toUri();

        return ResponseEntity.created(uri).body(output);

    }
}
