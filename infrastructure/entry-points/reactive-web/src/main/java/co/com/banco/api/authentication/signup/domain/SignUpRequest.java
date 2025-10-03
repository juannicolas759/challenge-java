package co.com.banco.api.authentication.signup.domain;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SignUpRequest {

    @NotNull(message = "Email is required")
    @NotBlank(message = "Email cannot be blank")
    private String email;
    @NotNull(message = "Password is required")
    @NotBlank(message = "Password cannot be blank")
    private String password;
    private String name;

}
