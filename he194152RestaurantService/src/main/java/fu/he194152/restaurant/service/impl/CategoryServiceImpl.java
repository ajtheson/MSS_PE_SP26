package fu.he194152.restaurant.service.impl;

import fu.he194152.restaurant.common.ApiResponse;
import fu.he194152.restaurant.dto.CategoryDTO;
import fu.he194152.restaurant.dto.PageDTO;
import fu.he194152.restaurant.entity.Category;
import fu.he194152.restaurant.repository.CategoryRepository;
import fu.he194152.restaurant.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public ApiResponse getCategoriesList(int page, int size) {
        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<Category> categoryPage = categoryRepository.findAll(pageable);
            
            List<CategoryDTO> categoryDTOs = categoryPage.getContent().stream()
                    .map(category -> new CategoryDTO(category.getCategoryId(), category.getName()))
                    .collect(Collectors.toList());
                    
            PageDTO pageDTO = new PageDTO(
                    categoryPage.getSize(),
                    categoryPage.getNumber(),
                    categoryPage.getTotalPages(),
                    categoryPage.getTotalElements(),
                    categoryPage.isFirst(),
                    categoryPage.isLast(),
                    categoryDTOs
            );
            
            return new ApiResponse(1, "Success", pageDTO);
        } catch (Exception e) {
            return new ApiResponse(0, "Internal server error", null);
        }
    }
}
