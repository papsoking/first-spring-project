package sn.unchk.projet.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateClientDTO(
        @NotBlank(message = "Le prénom est obligatoire") String firstName,
        String lastName,
        @NotBlank(message = "L'email est obligatoire") @Email(message = "Email invalide") String email) {
}
