package sn.unchk.projet.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record CreateOrderDTO(
        @NotNull(message = "La date est obligatoire") LocalDate date,
        @Positive(message = "La quantité doit être supérieure à 0") int quantity,
        @Positive(message = "Le prix total doit être supérieur à 0") int totalPrice,
        @NotNull(message = "Le client est obligatoire") Long clientId) {
}
