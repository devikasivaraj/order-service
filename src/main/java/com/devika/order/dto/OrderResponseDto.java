package com.devika.order.dto;

import java.util.List;

public class OrderResponseDto {

	private int orderId;
	private List<FoodItemDto> foodItemsList;
	private UserDto userDto;
	private RestaurantDto restaurantDto;

	public OrderResponseDto(int orderId, List<FoodItemDto> foodItemsList, UserDto userDto,
			RestaurantDto restaurantDto) {
		super();
		this.orderId = orderId;
		this.foodItemsList = foodItemsList;
		this.userDto = userDto;
		this.restaurantDto = restaurantDto;
	}

	public OrderResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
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
