package io.github.lucasoliveira28;

import io.github.lucasoliveira28.api.JsonplaceholderApi;
import io.github.lucasoliveira28.mapper.JsonplaceholderMapper;
import io.github.lucasoliveira28.operation.JsonplaceholderOperation;
import io.github.lucasoliveira28.port.integration.JsonplaceholderIntegration;
import io.github.lucasoliveira28.usecase.CommentFlow;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "io.github.lucasoliveira28")
public class AppConfiguration {

    @Bean
    CommentFlow commentFlow(JsonplaceholderIntegration integration) {
        return new CommentFlow(integration);
    }

    @Bean
    JsonplaceholderOperation jsonplaceholderOperation(JsonplaceholderApi api, JsonplaceholderMapper mapper) {
        return new JsonplaceholderOperation(api, mapper);
    }

}
