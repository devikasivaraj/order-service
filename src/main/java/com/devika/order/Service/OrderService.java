package com.devika.order.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.devika.order.dto.OrderRequestDto;
import com.devika.order.dto.OrderResponseDto;
import com.devika.order.dto.UserDto;
import com.devika.order.entity.Order;
import com.devika.order.mapper.OrderMapper;
import com.devika.order.repository.OrderRepository;

@Service
public class OrderService {

	@Autowired
	OrderRepository orderRepository;

	@Autowired
	SequenceGenerator sequenceGenerator;

	@Autowired
	RestTemplate restTemplate;

	public OrderResponseDto saveOrder(OrderRequestDto orderRequestDto) {
		Integer newOrderID = sequenceGenerator.generateNextOrderId();

		UserDto userDto = null;
//				fetchUserDetailsFromUserId(orderRequestDto.getUserID());
		Order orderToBeSaved = new Order(newOrderID, orderRequestDto.getFoodItemsList(), userDto,
				orderRequestDto.getRestaurantDto());

		orderRepository.save(orderToBeSaved);
		return OrderMapper.INSTANCE.mapOrderToOrderResponseDto(orderToBeSaved);
	}

//	private UserDto fetchUserDetailsFromUserId(Integer userId) {
//		return restTemplate.getForObject("http://USER-SERVICE/user/fetchUserById/" + userId, UserDto.class);
//	}
}