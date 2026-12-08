package sn.unchk.projet.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CreateProductDTO(
        @NotBlank(message = "Le nom est obligatoire") String name,
        @Positive(message = "Le prix doit être supérieur à 0") int price) {
}
