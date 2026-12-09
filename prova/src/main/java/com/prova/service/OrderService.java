package com.prova.service;

import com.prova.dto.request.OrderRequest;
import com.prova.dto.request.OrderUpdateRequest;
import com.prova.dto.response.OrderResponse;
import com.prova.entity.Category;
import com.prova.entity.Order;
import com.prova.entity.Status;
import com.prova.exception.CategoryNotFound;
import com.prova.exception.OrderNotFound;
import com.prova.mapper.OrderMapper;
import com.prova.repository.CategoryRepository;
import com.prova.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private OrderRepository orderRepository;
    private CategoryRepository categoryRepository;
    private OrderMapper mapper;

    public OrderService(OrderRepository orderRepository, CategoryRepository categoryRepository, OrderMapper mapper) {
        this.orderRepository = orderRepository;
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    public OrderResponse createOrder(OrderRequest request) {
        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new CategoryNotFound("Chamado nao encontrado"));
        Order order = new Order(
                null,
                request.title(),
                request.description(),
                request.local(),
                request.priority(),
                Status.ABERTO,
                LocalDateTime.now(),
                category
        );

        order = orderRepository.save(order);

        return mapper.toResponse(order, category);
    }

    public List<OrderResponse> listOrders() {
        List<Order> orders = orderRepository.findAll();
        List<OrderResponse> orderResponses = new ArrayList<>();

        for (Order order : orders) {
            orderResponses.add(
                mapper.toResponse(order, order.getCategory())
            );
        }

        return orderResponses;
    }

    public OrderResponse getOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFound("Chamado nao encontrado"));

        return mapper.toResponse(order, order.getCategory());
    }

    public OrderResponse updateOrder(Long id, OrderUpdateRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFound("Chamado nao encontrado"));
        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new CategoryNotFound("Categoria nao encontrado"));

        Order newOrder = new Order(
                order.getId(),
                request.title(),
                request.description(),
                request.local(),
                request.priority(),
                request.status(),
                order.getDateTime(),
                category
        );

        order = orderRepository.save(newOrder);

        return mapper.toResponse(
                order,
                newOrder.getCategory()
        );
    }

    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFound("Chamado nao encontrado"));

        orderRepository.delete(order);
    }
}
