package fu.he194152.restaurant.service;

import fu.he194152.restaurant.common.ApiResponse;

public interface CategoryService {
    ApiResponse getCategoriesList(int page, int size);
}
