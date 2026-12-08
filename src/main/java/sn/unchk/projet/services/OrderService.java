package sn.unchk.projet.services;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import sn.unchk.projet.DTO.CreateOrderDTO;
import sn.unchk.projet.entity.Order;
import sn.unchk.projet.repository.OrderRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ClientService clientService;

    public Order addOrder(CreateOrderDTO orderDTO) {
        Order order = new Order();
        order.setDate(orderDTO.date());
        order.setQuantity(orderDTO.quantity());
        order.setTotalPrice(orderDTO.totalPrice());
        order.setClient(clientService.getClient(orderDTO.clientId()));
        return orderRepository.save(order);
    }

    public List<Order> listOrders() {
        return orderRepository.findAll();
    }

    public Order getOrder(long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Commande introuvable"));
    }

    public Order updateOrder(long id, CreateOrderDTO orderDTO) {
        Order order = getOrder(id);
        order.setDate(orderDTO.date());
        order.setQuantity(orderDTO.quantity());
        order.setTotalPrice(orderDTO.totalPrice());
        order.setClient(clientService.getClient(orderDTO.clientId()));
        return orderRepository.save(order);
    }

    public void deleteOrder(long id) {
        Order order = getOrder(id);
        orderRepository.delete(order);
    }
}
