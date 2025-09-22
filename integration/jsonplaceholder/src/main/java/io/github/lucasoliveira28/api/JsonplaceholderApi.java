package io.github.lucasoliveira28.api;

import io.github.lucasoliveira28.dto.PostDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "jsonplaceholder", url = "http://jsonplaceholder.typicode.com")
public interface JsonplaceholderApi {

    @GetMapping("/posts/{postId}")
    PostDTO getPostById(@PathVariable("postId") Long postId);

}
