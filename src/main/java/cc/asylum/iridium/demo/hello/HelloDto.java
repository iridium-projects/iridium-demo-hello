package cc.asylum.iridium.demo.hello;

import cc.asylum.iridium.serialization.Serializable;
import cc.asylum.iridium.validation.annotation.Email;
import cc.asylum.iridium.validation.annotation.EscapeHtml;
import cc.asylum.iridium.validation.annotation.NotBlank;

@Serializable
public record HelloDto(
    @EscapeHtml @NotBlank String test,
    @Email String test2) {
}
