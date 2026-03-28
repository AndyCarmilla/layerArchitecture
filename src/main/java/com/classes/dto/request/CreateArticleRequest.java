package com.classes.dto.request;

import jakarta.validation.constraints.*;

public record CreateArticleRequest(

        @NotBlank(message = "Title is required") 
        @Size(min=5,max=200, message =  "Title length is larger or shorter than admited size")
        String title,

        @NotBlank(message = "Body is required")
        String body,

        @NotNull(message = "An author is required")
        Long authorId) {
}
