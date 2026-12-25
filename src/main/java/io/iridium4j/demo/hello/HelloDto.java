package io.iridium4j.demo.hello;

import io.iridium4j.serialization.Serializable;
import io.iridium4j.validation.annotation.Email;
import io.iridium4j.validation.annotation.EscapeHtml;
import io.iridium4j.validation.annotation.NotBlank;

/**
 * Example serializable request payload with validation annotations.
 *
 * @param test a non-blank value whose HTML is escaped
 * @param test2 an optional email address
 */
@Serializable
public record HelloDto(
    @EscapeHtml @NotBlank String test,
    @Email String test2) {
}
