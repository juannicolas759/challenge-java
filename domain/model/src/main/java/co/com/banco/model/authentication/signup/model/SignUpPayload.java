package co.com.banco.model.authentication.signup.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SignUpPayload {

    private String email;
    private String password;
    private String name;

}
