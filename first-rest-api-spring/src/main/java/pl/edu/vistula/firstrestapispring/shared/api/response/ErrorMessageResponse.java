package pl.edu.vistula.firstrestapispring.shared.api.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorMessageResponse {

    private String message;
}
