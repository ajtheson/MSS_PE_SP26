package fu.he194152.food.service;

import fu.he194152.food.common.ApiResponse;
import fu.he194152.food.dto.FoodDTO;

public interface FoodService {
    ApiResponse createFood(FoodDTO dto);
    ApiResponse updateFood(Long foodId, FoodDTO dto);
    ApiResponse getFoodDetail(Long foodId);
    ApiResponse deactivateFood(Long foodId);
    ApiResponse getFoodList(int page, int size, String name, String ingredients);
}
