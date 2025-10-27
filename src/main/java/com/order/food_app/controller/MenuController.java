package com.order.food_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.order.food_app.dto.MenuItemDto;
import com.order.food_app.service.MenuService;

import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    MenuService menuService;

    @GetMapping
    @PreAuthorize("hasAuthority('view-menu') or hasAuthority('create-menu')")
    public List<MenuItemDto> getMenu() {
        return menuService.getAllMenuItems();
    }

    @PostMapping("/create")
    @PreAuthorize("hasAuthority('create-menu')")
    public List<MenuItemDto> createMenu(@RequestBody List<MenuItemDto> items) {
        return menuService.addMenuItem(items);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('create-menu')")
    public ResponseEntity<MenuItemDto> updateMenu(@PathVariable Integer id, @RequestBody MenuItemDto item) {
        MenuItemDto updated = menuService.updateMenuItem(id, item);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('create-menu')")
    public ResponseEntity<Void> deleteMenu(@PathVariable Integer id) {
        menuService.deleteMenuItem(id);
        return ResponseEntity.noContent().build();
    }
}