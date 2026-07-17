package fu.he194152.restaurant.service.impl;

import fu.he194152.restaurant.common.ApiResponse;
import fu.he194152.restaurant.dto.PageDTO;
import fu.he194152.restaurant.dto.RestaurantDTO;
import fu.he194152.restaurant.entity.Category;
import fu.he194152.restaurant.entity.Restaurant;
import fu.he194152.restaurant.repository.CategoryRepository;
import fu.he194152.restaurant.repository.RestaurantRepository;
import fu.he194152.restaurant.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    private RestaurantDTO mapToDTO(Restaurant restaurant) {
        RestaurantDTO dto = new RestaurantDTO();
        dto.setRestaurantId(restaurant.getRestaurantId());
        dto.setName(restaurant.getName());
        dto.setOwner(restaurant.getOwnerName());
        dto.setPriceFrom(restaurant.getPriceFrom());
        dto.setPriceTo(restaurant.getPriceTo());
        dto.setPhone(restaurant.getPhone());
        dto.setAddress(restaurant.getAddress());
        dto.setOpenDate(restaurant.getOpenDate());
        dto.setStatus(restaurant.getStatus());
        if (restaurant.getCategory() != null) {
            dto.setCategoryId(restaurant.getCategory().getCategoryId());
        }
        return dto;
    }

    @Override
    public ApiResponse createRestaurant(RestaurantDTO dto) {
        try {
            if (dto.getName() == null || dto.getAddress() == null || dto.getOwner() == null || dto.getPhone() == null || dto.getCategoryId() == null) {
                return new ApiResponse(2, "Data validation failed", null);
            }
            if (restaurantRepository.existsByName(dto.getName())) {
                return new ApiResponse(3, "Name is duplicated", null);
            }
            Optional<Category> categoryOpt = categoryRepository.findById(dto.getCategoryId());
            if (categoryOpt.isEmpty()) {
                return new ApiResponse(2, "Data validation failed: Category not found", null);
            }

            Restaurant r = new Restaurant();
            r.setName(dto.getName());
            r.setOwnerName(dto.getOwner());
            r.setAddress(dto.getAddress());
            r.setPhone(dto.getPhone());
            r.setPriceFrom(dto.getPriceFrom());
            r.setPriceTo(dto.getPriceTo());
            r.setOpenDate(dto.getOpenDate());
            r.setStatus(dto.getStatus() != null ? dto.getStatus() : "ACTIVE");
            r.setCategory(categoryOpt.get());

            Restaurant saved = restaurantRepository.save(r);
            return new ApiResponse(1, "Restaurant created successfully", mapToDTO(saved));
        } catch (Exception e) {
            return new ApiResponse(0, "Internal server error", null);
        }
    }

    @Override
    public ApiResponse updateRestaurant(Long restaurantId, RestaurantDTO dto) {
        try {
            Optional<Restaurant> rOpt = restaurantRepository.findById(restaurantId);
            if (rOpt.isEmpty()) {
                return new ApiResponse(4, "Restaurant Id is not found", null);
            }
            Restaurant r = rOpt.get();

            if (dto.getName() != null) r.setName(dto.getName());
            if (dto.getOwner() != null) r.setOwnerName(dto.getOwner());
            if (dto.getAddress() != null) r.setAddress(dto.getAddress());
            if (dto.getPhone() != null) r.setPhone(dto.getPhone());
            if (dto.getPriceFrom() != null) r.setPriceFrom(dto.getPriceFrom());
            if (dto.getPriceTo() != null) r.setPriceTo(dto.getPriceTo());
            if (dto.getOpenDate() != null) r.setOpenDate(dto.getOpenDate());
            if (dto.getStatus() != null) r.setStatus(dto.getStatus());
            if (dto.getCategoryId() != null) {
                Optional<Category> cOpt = categoryRepository.findById(dto.getCategoryId());
                if (cOpt.isPresent()) {
                    r.setCategory(cOpt.get());
                } else {
                    return new ApiResponse(2, "Data validation failed: Category not found", null);
                }
            }

            Restaurant updated = restaurantRepository.save(r);
            return new ApiResponse(1, "Restaurant updated successfully", mapToDTO(updated));
        } catch (Exception e) {
            return new ApiResponse(0, "Internal server error", null);
        }
    }

    @Override
    public ApiResponse getRestaurantDetail(Long restaurantId) {
        try {
            Optional<Restaurant> rOpt = restaurantRepository.findById(restaurantId);
            if (rOpt.isEmpty()) {
                return new ApiResponse(4, "Restaurant is not found", null);
            }
            return new ApiResponse(1, "Success", mapToDTO(rOpt.get()));
        } catch (Exception e) {
            return new ApiResponse(0, "Internal server error", null);
        }
    }

    @Override
    public ApiResponse deactivateRestaurant(Long restaurantId) {
        try {
            Optional<Restaurant> rOpt = restaurantRepository.findById(restaurantId);
            if (rOpt.isEmpty()) {
                return new ApiResponse(4, "Restaurant is not found", null);
            }
            Restaurant r = rOpt.get();
            r.setStatus("INACTIVE");
            restaurantRepository.save(r);
            return new ApiResponse(1, "Restaurant is deactivated successfully", null);
        } catch (Exception e) {
            return new ApiResponse(0, "Internal server error", null);
        }
    }

    @Override
    public ApiResponse getRestaurantList(int page, int size, String name, String ownerName) {
        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<Restaurant> restaurantPage = restaurantRepository.findByNameAndOwnerNameContainingIgnoreCase(name, ownerName, pageable);
            
            List<RestaurantDTO> dtos = restaurantPage.getContent().stream()
                    .map(this::mapToDTO)
                    .collect(Collectors.toList());

            PageDTO pageDTO = new PageDTO(
                    restaurantPage.getSize(),
                    restaurantPage.getNumber(),
                    restaurantPage.getTotalPages(),
                    restaurantPage.getTotalElements(),
                    restaurantPage.isFirst(),
                    restaurantPage.isLast(),
                    dtos
            );
            return new ApiResponse(1, "Success", pageDTO);
        } catch (Exception e) {
            return new ApiResponse(0, "Internal server error", null);
        }
    }
}
