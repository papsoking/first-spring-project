package sn.unchk.projet.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import sn.unchk.projet.DTO.CreateOrderDTO;
import sn.unchk.projet.entity.Order;
import sn.unchk.projet.services.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/v1.0/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order createOrder(@RequestBody @Valid CreateOrderDTO dto) {
        return orderService.addOrder(dto);
    }

    @GetMapping("/{id}")
    public Order findById(@PathVariable long id) {
        return orderService.getOrder(id);
    }

    @GetMapping
    public List<Order> findAll() {
        return orderService.listOrders();
    }

    @PutMapping("/{id}")
    public Order updateOrder(@PathVariable long id, @RequestBody @Valid CreateOrderDTO dto) {
        return orderService.updateOrder(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrder(@PathVariable long id) {
        orderService.deleteOrder(id);
    }
}
