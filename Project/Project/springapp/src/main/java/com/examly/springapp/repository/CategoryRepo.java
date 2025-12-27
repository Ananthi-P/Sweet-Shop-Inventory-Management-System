// package com.examly.springapp.repository;

// import org.springframework.stereotype.Repository;
// import org.springframework.data.jpa.repository.JpaRepository;
// import com.examly.springapp.model.Category;

// @Repository
// public interface CategoryRepo extends JpaRepository<Category, Long> {
// }

package com.examly.springapp.repository;

import com.examly.springapp.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Integer> {
}

