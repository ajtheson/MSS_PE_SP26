package fu.he194152.food.feign;

import fu.he194152.food.common.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "restaurant-service", url = "http://localhost:8081")
public interface RestaurantClient {

    @GetMapping("/api/restaurants/{restaurantId}")
    ApiResponse getRestaurantDetail(@PathVariable("restaurantId") Long restaurantId);
}
