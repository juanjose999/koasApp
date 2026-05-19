package com.koasApp.services;

import com.koasApp.dto.PriceEntryResponseDto;
import com.koasApp.exceptions.GenericException;
import com.koasApp.mappers.PriceEntryMapper;
import com.koasApp.model.PriceBooks;
import com.koasApp.model.PriceEntry;
import com.koasApp.model.Product;
import com.koasApp.repositories.PriceEntryRepository;
import com.koasApp.dto.PriceEntryRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PriceEntryService {

    private final PriceEntryRepository priceEntryRepository;
    private final PriceBookService priceBookService;
    private final ProductService productService;

    private Product findProductById(Long idProduct) {
        Optional<Product> product = productService.findById(idProduct);
        return product.orElseThrow(()-> new GenericException("Producto not found",404));
    }

    private PriceBooks findPriceBookById(Long idPriceEntry) {
        Optional<PriceBooks> priceEntry = priceBookService.findPriceBookById(idPriceEntry);
        return priceEntry.orElseThrow(()-> new GenericException("Price entry not found",404));
    }

    private PriceEntry findPriceEntryById(Long idPriceEntry) {
        Optional<PriceEntry> priceEntry = priceEntryRepository.findById(idPriceEntry);
        return priceEntry.orElseThrow(()-> new GenericException("Price entry not found",404));
    }


    public PriceEntryResponseDto save(PriceEntryRequestDto priceEntryRequestDto) {

        Product product = findProductById(priceEntryRequestDto.idProduct());
        PriceBooks priceBook = findPriceBookById(priceEntryRequestDto.idPriceBook());

        PriceEntry priceEntry = priceEntryRepository.save(
                PriceEntryMapper.requestToEntity(
                        priceEntryRequestDto, product, priceBook
                )
        );

        return PriceEntryMapper.entityToResponseDto(priceEntry);
    }

    public List<PriceEntryResponseDto> findAll() {
        return priceEntryRepository.findAll().stream()
                .map(PriceEntryMapper::entityToResponseDto)
                .toList();
    }

    public PriceEntryResponseDto findById(Long id) {
        return PriceEntryMapper.entityToResponseDto(
                priceEntryRepository.findById(id).orElseThrow(() -> new GenericException("Price not found", 404))
        );
    }

    public PriceEntry update(PriceEntryRequestDto priceEntryRequestDto, Long id) {
        PriceEntry priceEntry = findPriceEntryById(id);

        Product product = findProductById(priceEntryRequestDto.idProduct());
        PriceBooks priceBook = findPriceBookById(priceEntryRequestDto.idPriceBook());

        if(priceEntry.getPrice() != priceEntryRequestDto.price()){
            priceEntry.setPrice(priceEntryRequestDto.price());
        }
        if(priceEntry.getProduct() != product){
            priceEntry.setProduct(product);
        }
        if(priceEntry.getPriceBook() != priceBook){
            priceEntry.setPriceBook(priceBook);
        }

        return priceEntryRepository.save(priceEntry);
    }


    public Boolean delete(Long id) {
        Optional<PriceEntry> priceEntryOptional = priceEntryRepository.findById(id);
        if(priceEntryOptional.isEmpty()) {
            return false;
        }
        priceEntryRepository.delete(priceEntryOptional.get());
        return true;
    }


}
