package Chanthy.spring.banking.dto;

public record UserRequest(
        String fullName,
        String email,
        String password,
        String phoneNumber

) {
}
