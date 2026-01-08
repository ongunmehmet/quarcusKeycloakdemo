package dto;

public class CredentialDto {
    public String type = "password";
    public String value;
    public boolean temporary = false;

    public CredentialDto(String value) {
        this.value = value;
    }
}