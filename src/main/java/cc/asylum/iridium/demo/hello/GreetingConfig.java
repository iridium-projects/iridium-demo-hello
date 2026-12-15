package cc.asylum.iridium.demo.hello;

import cc.asylum.iridium.config.ConfigurationProperties;

/**
 * Configuration properties bound from the {@code greeting} namespace.
 *
 * @param prefix the prefix prepended to every greeting
 */
@ConfigurationProperties("greeting")
public record GreetingConfig(String prefix) {
}
