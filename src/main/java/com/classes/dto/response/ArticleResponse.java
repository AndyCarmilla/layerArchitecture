package com.classes.dto.response;

import java.time.LocalDateTime;

public record ArticleResponse(

    Long id,
    String title,
    String body,
    String authorName,
    LocalDateTime createdAt
) {}
