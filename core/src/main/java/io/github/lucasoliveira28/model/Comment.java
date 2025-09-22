package io.github.lucasoliveira28.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Comment {

    @JsonProperty("post")
    Post post;
    @JsonProperty("comment")
    String comment;

}
