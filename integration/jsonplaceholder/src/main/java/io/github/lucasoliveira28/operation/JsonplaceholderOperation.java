package io.github.lucasoliveira28.operation;


import io.github.lucasoliveira28.api.JsonplaceholderApi;
import io.github.lucasoliveira28.mapper.JsonplaceholderMapper;
import io.github.lucasoliveira28.model.Post;
import io.github.lucasoliveira28.port.integration.JsonplaceholderIntegration;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JsonplaceholderOperation implements JsonplaceholderIntegration {

    private final JsonplaceholderApi api;
    private final JsonplaceholderMapper mapper;

    @Override
    public Post getPostById(Long id) {
        var post = api.getPostById(id);
        return mapper.toPost(post);
    }
}
