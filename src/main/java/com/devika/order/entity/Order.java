package com.devika.order.entity;

import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import com.devika.order.dto.FoodItemDto;
import com.devika.order.dto.RestaurantDto;
import com.devika.order.dto.UserDto;

@Document("order")
public class Order {

	public Order(Integer orderId, List<FoodItemDto> foodItemsList, UserDto userDto, RestaurantDto restaurantDto) {
		super();
		this.orderId = orderId;
		this.foodItemsList = foodItemsList;
		this.userDto = userDto;
		this.restaurantDto = restaurantDto;
	}

	private Integer orderId;
	private List<FoodItemDto> foodItemsList;
	private UserDto userDto;
	private RestaurantDto restaurantDto;

	public Integer getOrderId() {
		return orderId;
	}

	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	public List<FoodItemDto> getFoodItemsList() {
		return foodItemsList;
	}

	public void setFoodItemsList(List<FoodItemDto> foodItemsList) {
		this.foodItemsList = foodItemsList;
	}

	public UserDto getUserDto() {
		return userDto;
	}

	public void setUserDto(UserDto userDto) {
		this.userDto = userDto;
	}

	public RestaurantDto getRestaurantDto() {
		return restaurantDto;
	}

	public void setRestaurantDto(RestaurantDto restaurantDto) {
		this.restaurantDto = restaurantDto;
	}

}
