package fu.he194152.restaurant.controller;

import fu.he194152.restaurant.common.ApiResponse;
import fu.he194152.restaurant.dto.RestaurantDTO;
import fu.he194152.restaurant.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @PostMapping
    public ResponseEntity<ApiResponse> createRestaurant(@RequestBody RestaurantDTO restaurantDTO) {
        ApiResponse response = restaurantService.createRestaurant(restaurantDTO);
        if (response.getStatus() == 1) {
            return new ResponseEntity<>(response, HttpStatus.CREATED); // 201 Created
        } else if (response.getStatus() == 2 || response.getStatus() == 3) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST); // 400 Bad Request
        }
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR); // 500
    }

    @PutMapping("/{restaurantId}")
    public ResponseEntity<ApiResponse> updateRestaurant(@PathVariable Long restaurantId, @RequestBody RestaurantDTO restaurantDTO) {
        ApiResponse response = restaurantService.updateRestaurant(restaurantId, restaurantDTO);
        if (response.getStatus() == 1) {
            return new ResponseEntity<>(response, HttpStatus.OK); // 200 OK
        } else if (response.getStatus() == 2 || response.getStatus() == 4) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST); // 400
        }
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR); // 500
    }

    @GetMapping("/{restaurantId}")
    public ResponseEntity<ApiResponse> getRestaurantDetail(@PathVariable Long restaurantId) {
        ApiResponse response = restaurantService.getRestaurantDetail(restaurantId);
        if (response.getStatus() == 1) {
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else if (response.getStatus() == 4) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @DeleteMapping("/{restaurantId}")
    public ResponseEntity<ApiResponse> deactivateRestaurant(@PathVariable Long restaurantId) {
        ApiResponse response = restaurantService.deactivateRestaurant(restaurantId);
        if (response.getStatus() == 1) {
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else if (response.getStatus() == 4) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getRestaurantList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String ownerName) {
        ApiResponse response = restaurantService.getRestaurantList(page, size, name, ownerName);
        if (response.getStatus() == 1) {
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else if (response.getStatus() == 2) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
