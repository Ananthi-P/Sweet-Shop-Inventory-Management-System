package com.examly.springapp.service;
import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService{

    @Autowired
    private CategoryRepo repo;

    @Override
    public Category add(Category category) {
        repo.save(category);
        return category;
    }

    @Override
    public List<Category> getAll() {
        return repo.findAll();
    }

    @Override
    public Category getById(int id) {
            return repo.findById(id).orElse(null);
    }

    @Override
    public Category update(int id, Category category) {
        Category existing=repo.findById(id).orElse(null);
        if(existing==null){
            return null;
        }
        existing.setCategoryName(category.getCategoryName());
        return repo.save(existing);
    }

    @Override
public String delete(int id) {
    if (repo.existsById(id)) {
        repo.deleteById(id);
        return "Successful";
    }
    return "Not Success";
}

    @Override
    public Page<Category> paginate(Pageable pageable) {
        return repo.findAll(pageable);
    }
    
}