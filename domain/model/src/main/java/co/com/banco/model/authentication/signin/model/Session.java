package co.com.banco.model.authentication.signin.model;
import co.com.banco.model.authentication.signin.value.SessionID;
import co.com.banco.model.shared.common.value.Email;
import lombok.*;
//import lombok.NoArgsConstructor;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Session {

    private SessionID sessionId;
    private Email email;

}
