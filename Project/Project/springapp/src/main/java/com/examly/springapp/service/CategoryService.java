package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;

@Service
public interface CategoryService {
    Category add(Category category);
    List<Category> getAll();
    Category getById(int id);
    Category update(int id,Category category);
    String delete(int id);
    Page<Category> paginate(Pageable pageable);
}
