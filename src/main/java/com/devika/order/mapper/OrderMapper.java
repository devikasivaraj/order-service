package com.devika.order.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.devika.order.dto.OrderResponseDto;
import com.devika.order.entity.Order;

@Mapper
public interface OrderMapper {

	OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);

	Order mapOrderResponseDtoToOrder(OrderResponseDto orderResponseDto);

	OrderResponseDto mapOrderToOrderResponseDto(Order order);

}
