package fu.he194152.food.controller;

import fu.he194152.food.common.ApiResponse;
import fu.he194152.food.dto.FoodDTO;
import fu.he194152.food.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/foods")
public class FoodController {

    @Autowired
    private FoodService foodService;

    @PostMapping
    public ResponseEntity<ApiResponse> createFood(@RequestBody FoodDTO foodDTO) {
        ApiResponse response = foodService.createFood(foodDTO);
        if (response.getStatus() == 1) {
            return new ResponseEntity<>(response, HttpStatus.CREATED); // 201
        } else if (response.getStatus() == 2 || response.getStatus() == 4) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST); // 400
        }
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR); // 500
    }

    @PutMapping("/{foodId}")
    public ResponseEntity<ApiResponse> updateFood(@PathVariable Long foodId, @RequestBody FoodDTO foodDTO) {
        ApiResponse response = foodService.updateFood(foodId, foodDTO);
        if (response.getStatus() == 1) {
            return new ResponseEntity<>(response, HttpStatus.OK); // 200
        } else if (response.getStatus() == 2 || response.getStatus() == 4) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST); // 400
        }
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR); // 500
    }

    @GetMapping("/{foodId}")
    public ResponseEntity<ApiResponse> getFoodDetail(@PathVariable Long foodId) {
        ApiResponse response = foodService.getFoodDetail(foodId);
        if (response.getStatus() == 1) {
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else if (response.getStatus() == 4) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @DeleteMapping("/{foodId}")
    public ResponseEntity<ApiResponse> deactivateFood(@PathVariable Long foodId) {
        ApiResponse response = foodService.deactivateFood(foodId);
        if (response.getStatus() == 1) {
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else if (response.getStatus() == 4) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getFoodList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String ingredients) {
        ApiResponse response = foodService.getFoodList(page, size, name, ingredients);
        if (response.getStatus() == 1) {
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else if (response.getStatus() == 2) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
