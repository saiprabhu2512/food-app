package com.order.food_app.mapper;

import com.order.food_app.dto.MenuItemDto;
import com.order.food_app.model.MenuItem;
import java.util.List;
import java.util.stream.Collectors;

public class MenuItemMapper {
    public static MenuItemDto toDto(MenuItem entity) {
        MenuItemDto dto = new MenuItemDto();
        dto.foodItem = entity.getFoodItem();
        dto.price = entity.getPrice();
        return dto;
    }

    public static MenuItem toEntity(MenuItemDto dto) {
        MenuItem entity = new MenuItem();
        entity.setFoodItem(dto.foodItem);
        entity.setPrice(dto.price);
        return entity;
    }

    public static List<MenuItemDto> toDtoList(List<MenuItem> entities) {
        return entities.stream().map(MenuItemMapper::toDto).collect(Collectors.toList());
    }

    public static List<MenuItem> toEntityList(List<MenuItemDto> dtos) {
        return dtos.stream().map(MenuItemMapper::toEntity).collect(Collectors.toList());
    }
}
