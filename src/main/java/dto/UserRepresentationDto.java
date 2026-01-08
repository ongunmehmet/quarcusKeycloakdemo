package dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
public class UserRepresentationDto {

    public String username;
    public String email;
    public boolean enabled;
    public boolean emailVerified;
    public List<CredentialDto> credentials;
}
