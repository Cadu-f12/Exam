package com.prova.mapper;

import com.prova.dto.response.CategoryName;
import com.prova.dto.response.CategoryResponse;
import com.prova.dto.response.OrderResponse;
import com.prova.entity.Category;
import com.prova.entity.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public OrderResponse toResponse(Order order, Category category) {
         CategoryName categoryName = new CategoryName(
                 category.getId(),
                 category.getName()
         );
         return new OrderResponse(
                 order.getId(),
                 order.getTitle(),
                 order.getDescription(),
                 order.getLocal(),
                 order.getPriority(),
                 order.getStatus(),
                 order.getDateTime(),
                 categoryName
         );
    }
}
