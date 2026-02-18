package com.myapp.repo.service;

import com.myapp.entity.Category;
import java.util.List;

public interface CategoryService {

    Integer createCategory(Category category);

    List<Category> getAllCategory();
}
