package io.github.rdnaptrans2018.api;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.config.WebFluxConfigurer;

@Configuration
public class WebFluxConfig implements WebFluxConfigurer {
  // ProblemModule is now auto-configured in problem-spring-webflux 0.29.1
}
