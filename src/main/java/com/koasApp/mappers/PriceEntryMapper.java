package com.koasApp.mappers;

import com.koasApp.dto.PriceEntryRequestDto;
import com.koasApp.dto.PriceEntryResponseDto;
import com.koasApp.model.PriceBooks;
import com.koasApp.model.PriceEntry;
import com.koasApp.model.Product;

public class PriceEntryMapper {

    //requestDto to entity
    public static PriceEntry requestToEntity(PriceEntryRequestDto priceEntryRequestDto,
                                        Product product, PriceBooks priceBooks) {
        return PriceEntry.builder()
                .price(priceEntryRequestDto.price())
                .product(product)
                .priceBook(priceBooks)
                .build();
    }

    public static PriceEntryResponseDto entityToResponseDto(PriceEntry priceEntry) {
        return new PriceEntryResponseDto(priceEntry.getPrice(), priceEntry.getProduct().getId(), priceEntry.getPriceBook().getId());
    }

}
