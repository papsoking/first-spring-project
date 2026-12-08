package sn.unchk.projet.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import sn.unchk.projet.DTO.CreateOrderDetailsDTO;
import sn.unchk.projet.entity.OrderDetails;
import sn.unchk.projet.services.OrderDetailsService;

import java.util.List;

@RestController
@RequestMapping("/api/v1.0/order-details")
@RequiredArgsConstructor
public class OrderDetailsController {

    private final OrderDetailsService orderDetailsService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderDetails createOrderDetails(@RequestBody @Valid CreateOrderDetailsDTO dto) {
        return orderDetailsService.addOrderDetails(dto);
    }

    @GetMapping("/{id}")
    public OrderDetails findById(@PathVariable long id) {
        return orderDetailsService.getOrderDetails(id);
    }

    @GetMapping
    public List<OrderDetails> findAll() {
        return orderDetailsService.listOrderDetails();
    }

    @PutMapping("/{id}")
    public OrderDetails updateOrderDetails(@PathVariable long id, @RequestBody @Valid CreateOrderDetailsDTO dto) {
        return orderDetailsService.updateOrderDetails(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrderDetails(@PathVariable long id) {
        orderDetailsService.deleteOrderDetails(id);
    }
}
