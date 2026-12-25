package io.iridium4j.demo.hello;

import io.iridium4j.config.ConfigurationProperties;

/**
 * Configuration properties bound from the {@code greeting} namespace.
 *
 * @param prefix the prefix prepended to every greeting
 */
@ConfigurationProperties("greeting")
public record GreetingConfig(String prefix) {
}
