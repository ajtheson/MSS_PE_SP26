package fu.he194152.food.dto;

public class FoodResponseDTO {
    private Long foodId;
    private String name;
    private Integer price;
    private String ingredients;
    private RestaurantDTO restaurant;
    private String status;

    public FoodResponseDTO() {}

    public Long getFoodId() { return foodId; }
    public void setFoodId(Long foodId) { this.foodId = foodId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }
    public String getIngredients() { return ingredients; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }
    public RestaurantDTO getRestaurant() { return restaurant; }
    public void setRestaurant(RestaurantDTO restaurant) { this.restaurant = restaurant; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
