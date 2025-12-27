
package com.examly.springapp.controller;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;



import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    private CategoryService catSer;
    @PostMapping
    public ResponseEntity<Category> add(@RequestBody Category category) {
        Category obj = catSer.add(category);
        if (obj == null) {
            return new ResponseEntity<Category>(obj,HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(obj, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Category>> getAll() {
        List<Category> list = catSer.getAll();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getById(@PathVariable int id) {
        return ResponseEntity.ok(catSer.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> update(@PathVariable int id, @RequestBody Category c) {
        Category existing = catSer.update(id,c);
        existing.setCategoryName(c.getCategoryName());
        return ResponseEntity.ok(catSer.update(id,existing ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        return ResponseEntity.noContent().build();
    }

    // Pagination (Day 9)
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Category>> paginate(
            @PathVariable int page,
            @PathVariable int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("categoryId"));
        return ResponseEntity.ok(catSer.paginate(pageable));
    }

}

