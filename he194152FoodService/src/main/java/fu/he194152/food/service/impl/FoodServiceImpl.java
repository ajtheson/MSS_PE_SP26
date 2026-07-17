package fu.he194152.food.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import fu.he194152.food.common.ApiResponse;
import fu.he194152.food.dto.*;
import fu.he194152.food.entity.Food;
import fu.he194152.food.feign.RestaurantClient;
import fu.he194152.food.repository.FoodRepository;
import fu.he194152.food.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private RestaurantClient restaurantClient;

    private FoodDTO mapToFoodDTO(Food food) {
        FoodDTO dto = new FoodDTO();
        dto.setFoodId(food.getFoodId());
        dto.setName(food.getName());
        dto.setPrice(food.getPrice());
        dto.setIngredients(food.getIngredients());
        dto.setRestaurantId(food.getRestaurantId());
        dto.setStatus(food.getStatus());
        return dto;
    }

    private FoodResponseDTO mapToFoodResponseDTO(Food food) {
        FoodResponseDTO dto = new FoodResponseDTO();
        dto.setFoodId(food.getFoodId());
        dto.setName(food.getName());
        dto.setPrice(food.getPrice());
        dto.setIngredients(food.getIngredients());
        dto.setStatus(food.getStatus());
        
        try {
            ApiResponse rResp = restaurantClient.getRestaurantDetail(food.getRestaurantId());
            if (rResp.getStatus() == 1 && rResp.getData() != null) {
                ObjectMapper mapper = new ObjectMapper();
                RestaurantDTO rDto = mapper.convertValue(rResp.getData(), RestaurantDTO.class);
                dto.setRestaurant(rDto);
            }
        } catch (Exception e) {
            // Ignore Feign exception, restaurant will be null
        }
        return dto;
    }

    @Override
    public ApiResponse createFood(FoodDTO dto) {
        try {
            if (dto.getName() == null || dto.getPrice() == null || dto.getIngredients() == null || dto.getRestaurantId() == null) {
                return new ApiResponse(2, "Data validation failed", null);
            }
            
            try {
                ApiResponse rResp = restaurantClient.getRestaurantDetail(dto.getRestaurantId());
                if (rResp.getStatus() != 1) {
                    return new ApiResponse(4, "Department ID is not found", null); // Using message from the requirements document
                }
            } catch (Exception e) {
                return new ApiResponse(4, "Department ID is not found", null);
            }

            Food f = new Food();
            f.setName(dto.getName());
            f.setPrice(dto.getPrice());
            f.setIngredients(dto.getIngredients());
            f.setRestaurantId(dto.getRestaurantId());
            f.setStatus(dto.getStatus() != null ? dto.getStatus() : "ACTIVE");
            Food saved = foodRepository.save(f);
            
            return new ApiResponse(1, "Food created successfully", mapToFoodDTO(saved));
        } catch (Exception e) {
            return new ApiResponse(0, "Internal server error", null);
        }
    }

    @Override
    public ApiResponse updateFood(Long foodId, FoodDTO dto) {
        try {
            Optional<Food> fOpt = foodRepository.findById(foodId);
            if (fOpt.isEmpty()) {
                return new ApiResponse(4, "Food Id is not found", null);
            }
            Food f = fOpt.get();
            if (dto.getName() != null) f.setName(dto.getName());
            if (dto.getPrice() != null) f.setPrice(dto.getPrice());
            if (dto.getIngredients() != null) f.setIngredients(dto.getIngredients());
            if (dto.getStatus() != null) f.setStatus(dto.getStatus());
            if (dto.getRestaurantId() != null) {
                f.setRestaurantId(dto.getRestaurantId());
            }
            
            Food updated = foodRepository.save(f);
            return new ApiResponse(1, "Food updated successfully", mapToFoodDTO(updated));
        } catch (Exception e) {
            return new ApiResponse(0, "Internal server error", null);
        }
    }

    @Override
    public ApiResponse getFoodDetail(Long foodId) {
        try {
            Optional<Food> fOpt = foodRepository.findById(foodId);
            if (fOpt.isEmpty()) {
                return new ApiResponse(4, "Department is not found", null); // Using message from requirements
            }
            return new ApiResponse(1, "Success", mapToFoodResponseDTO(fOpt.get()));
        } catch (Exception e) {
            return new ApiResponse(0, "Internal server error", null);
        }
    }

    @Override
    public ApiResponse deactivateFood(Long foodId) {
        try {
            Optional<Food> fOpt = foodRepository.findById(foodId);
            if (fOpt.isEmpty()) {
                return new ApiResponse(4, "Food is not found", null);
            }
            Food f = fOpt.get();
            f.setStatus("INACTIVE");
            foodRepository.save(f);
            return new ApiResponse(1, "Food is deactivated successfully", null);
        } catch (Exception e) {
            return new ApiResponse(0, "Internal server error", null);
        }
    }

    @Override
    public ApiResponse getFoodList(int page, int size, String name, String ingredients) {
        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<Food> foodPage = foodRepository.findByNameAndIngredientsContainingIgnoreCase(name, ingredients, pageable);
            
            List<FoodResponseDTO> dtos = foodPage.getContent().stream()
                    .map(this::mapToFoodResponseDTO)
                    .collect(Collectors.toList());

            PageDTO pageDTO = new PageDTO(
                    foodPage.getSize(),
                    foodPage.getNumber(),
                    foodPage.getTotalPages(),
                    foodPage.getTotalElements(),
                    foodPage.isFirst(),
                    foodPage.isLast(),
                    dtos
            );
            return new ApiResponse(1, "Success", pageDTO);
        } catch (Exception e) {
            return new ApiResponse(0, "Internal server error", null);
        }
    }
}
