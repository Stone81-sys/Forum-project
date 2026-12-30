package org.example.forumproject.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Springdoc-openapi（OpenAPI 3）配置
 */
@Configuration
public class SpringDocConfig {
    @Bean
    public OpenAPI forumOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Bit论坛系统API")
                .description("Bit论坛系统前后端分离API测试")
                .contact(new Contact()
                        .name("Bit Tech")
                        .url("https://edu.bitejiuyeke.com")
                        .email("1598896550@qq.com"))
                .version("1.0"));
    }
}
