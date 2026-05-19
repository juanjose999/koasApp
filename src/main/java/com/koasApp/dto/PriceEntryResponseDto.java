package com.koasApp.dto;

public record PriceEntryResponseDto(
        Double price, Long idProduct, Long idPriceBook
) {
}
