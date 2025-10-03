package co.com.banco.model.authentication.signin.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SignInPayload {

        private String email;
        private String password;
}
