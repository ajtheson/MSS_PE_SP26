package fu.he194152.restaurant.service;

import fu.he194152.restaurant.common.ApiResponse;
import fu.he194152.restaurant.dto.RestaurantDTO;

public interface RestaurantService {
    ApiResponse createRestaurant(RestaurantDTO restaurantDTO);
    ApiResponse updateRestaurant(Long restaurantId, RestaurantDTO restaurantDTO);
    ApiResponse getRestaurantDetail(Long restaurantId);
    ApiResponse deactivateRestaurant(Long restaurantId);
    ApiResponse getRestaurantList(int page, int size, String name, String ownerName);
}
