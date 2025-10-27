package com.order.food_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.order.food_app.model.MenuItem;

@Repository
public interface MenuRepository extends JpaRepository<MenuItem, Integer> {
    // This interface will automatically provide CRUD operations for MenuItem entities
    // No additional methods are needed unless custom queries are required

}
