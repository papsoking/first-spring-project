package sn.unchk.projet.services;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import sn.unchk.projet.DTO.CreateOrderDetailsDTO;
import sn.unchk.projet.entity.OrderDetails;
import sn.unchk.projet.repository.OrderDetailsRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderDetailsService {

    private final OrderDetailsRepository orderDetailsRepository;
    private final OrderService orderService;
    private final ProductService productService;

    public OrderDetails addOrderDetails(CreateOrderDetailsDTO dto) {
        OrderDetails orderDetails = new OrderDetails();
        orderDetails.setPrice(dto.price());
        orderDetails.setQuantity(dto.quantity());
        orderDetails.setOrder(orderService.getOrder(dto.orderId()));
        orderDetails.setProduct(productService.getProduct(dto.productId()));
        return orderDetailsRepository.save(orderDetails);
    }

    public List<OrderDetails> listOrderDetails() {
        return orderDetailsRepository.findAll();
    }

    public OrderDetails getOrderDetails(long id) {
        return orderDetailsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Détail de commande introuvable"));
    }

    public OrderDetails updateOrderDetails(long id, CreateOrderDetailsDTO dto) {
        OrderDetails orderDetails = getOrderDetails(id);
        orderDetails.setPrice(dto.price());
        orderDetails.setQuantity(dto.quantity());
        orderDetails.setOrder(orderService.getOrder(dto.orderId()));
        orderDetails.setProduct(productService.getProduct(dto.productId()));
        return orderDetailsRepository.save(orderDetails);
    }

    public void deleteOrderDetails(long id) {
        OrderDetails orderDetails = getOrderDetails(id);
        orderDetailsRepository.delete(orderDetails);
    }
}
