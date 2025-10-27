package com.order.food_app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.order.food_app.model.MenuItem;
import com.order.food_app.repository.MenuRepository;
import com.order.food_app.dto.MenuItemDto;
import com.order.food_app.mapper.MenuItemMapper;
import com.order.food_app.exception.MenuItemAlreadyExistsException;
import com.order.food_app.exception.MenuItemNotFoundException;
import com.order.food_app.exception.InvalidMenuItemUpdateException;

@Service
public class MenuService {

    @Autowired
    MenuRepository menuRepository;

    public List<MenuItemDto> getAllMenuItems() {
        List<MenuItem> entities = menuRepository.findAll();
        return MenuItemMapper.toDtoList(entities);
    }

    public List<MenuItemDto> addMenuItem(List<MenuItemDto> menuItems) {
        for (MenuItemDto dto : menuItems) {
            boolean exists = menuRepository.findAll().stream()
                .anyMatch(item -> item.getFoodItem().equalsIgnoreCase(dto.foodItem));
            if (exists) {
                throw new MenuItemAlreadyExistsException("Food item '" + dto.foodItem + "' already exists in the menu");
            }
        }
        List<MenuItem> entities = MenuItemMapper.toEntityList(menuItems);
        
        List<MenuItem> saved = menuRepository.saveAll(entities);
        return MenuItemMapper.toDtoList(saved);
    }

    public MenuItemDto updateMenuItem(Integer id, MenuItemDto menuItemDto) {
        Optional<MenuItem> optionalMenuItem = menuRepository.findById(id);
        if (optionalMenuItem.isPresent()) {
            if (menuItemDto.foodItem == null && menuItemDto.price == null) {
                throw new InvalidMenuItemUpdateException("At least one field (foodItem or price) must be provided for update.");
            }
            MenuItem menuItem = optionalMenuItem.get();
            if (menuItemDto.foodItem != null) {
                menuItem.setFoodItem(menuItemDto.foodItem);
            }
            if (menuItemDto.price != null) {
                menuItem.setPrice(menuItemDto.price);
            }
            MenuItem updated = menuRepository.save(menuItem);
            return MenuItemMapper.toDto(updated);
        } else {
            throw new MenuItemNotFoundException("Menu item not found with id: " + id);
        }
    }

    public void deleteMenuItem(Integer id) {
        if (!menuRepository.existsById(id)) {
            throw new MenuItemNotFoundException("Menu item not found with id: " + id);
        }
        menuRepository.deleteById(id);
    }
}
