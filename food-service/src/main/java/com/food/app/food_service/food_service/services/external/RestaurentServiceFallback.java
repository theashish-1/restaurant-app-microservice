package com.food.app.food_service.food_service.services.external;

import org.springframework.stereotype.Component;

import com.food.app.food_service.food_service.client.RestaurentClient;
import com.food.app.food_service.food_service.client.dto.RestaurentDto;

@Component
public class RestaurentServiceFallback implements RestaurentClient {
    
    @Override
    public RestaurentDto getRestaurantById(Long id) {
        RestaurentDto fallback = new RestaurentDto();
        fallback.setId(id);
        fallback.setName("Restaurant details unavailable");
        return fallback;
    }

}
