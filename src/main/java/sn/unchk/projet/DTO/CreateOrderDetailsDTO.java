package sn.unchk.projet.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateOrderDetailsDTO(
        @Positive(message = "Le prix doit être supérieur à 0") int price,
        @Positive(message = "La quantité doit être supérieure à 0") int quantity,
        @NotNull(message = "La commande est obligatoire") Long orderId,
        @NotNull(message = "Le produit est obligatoire") Long productId) {
}
