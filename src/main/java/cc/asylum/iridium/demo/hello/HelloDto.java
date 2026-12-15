package cc.asylum.iridium.demo.hello;

import cc.asylum.iridium.serialization.Serializable;
import cc.asylum.iridium.validation.annotation.Email;
import cc.asylum.iridium.validation.annotation.EscapeHtml;
import cc.asylum.iridium.validation.annotation.NotBlank;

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
