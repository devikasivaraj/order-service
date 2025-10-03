package com.devika.order.dto;

import java.util.List;

public class OrderRequestDto {

	private List<FoodItemDto> foodItemsList;
	private Integer userID;
	private RestaurantDto restaurantDto;

	public List<FoodItemDto> getFoodItemsList() {
		return foodItemsList;
	}

	public void setFoodItemsList(List<FoodItemDto> foodItemsList) {
		this.foodItemsList = foodItemsList;
	}

	public Integer getUserID() {
		return userID;
	}

	public void setUserID(Integer userID) {
		this.userID = userID;
	}

	public RestaurantDto getRestaurantDto() {
		return restaurantDto;
	}

	public void setRestaurantDto(RestaurantDto restaurantDto) {
		this.restaurantDto = restaurantDto;
	}

	public OrderRequestDto(List<FoodItemDto> foodItemsList, Integer userID, RestaurantDto restaurantDto) {
		super();
		this.foodItemsList = foodItemsList;
		this.userID = userID;
		this.restaurantDto = restaurantDto;
	}

	public OrderRequestDto() {
		super();
	}

}
