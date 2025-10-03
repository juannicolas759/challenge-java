package co.com.banco.api.authentication.signin.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SignInResponse {

    @JsonProperty("session_id")
    private String sessionId;
}
