package dev.sorokin.productservice.api;


import dev.sorokin.productservice.domain.db.ProductEntity;
import dev.sorokin.productservice.domain.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ProductDtoMapper mapper;


    @PostMapping
    public ResponseEntity<ProductDto> create(
            @RequestBody ProductCreateRequest request
    ) {
        log.info("Creating product with cacheMode={}", "none-cache");
        ProductEntity product = productService.create(request);

        ProductDto dto = mapper.toProductDto(product);


        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getById(
            @PathVariable Long id
    ){
        log.info("Getting product: {} with cacheMode={}", id, "none-cache");

        ProductEntity product = productService.getById(id);
        ProductDto dto = mapper.toProductDto(product);

        return ResponseEntity.ok(dto);
    }


    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> update(
        @PathVariable Long id,
        @RequestBody ProductUpdateRequest request
    )  {
        log.info("Updating product {} with cacheMode={}", id, "none-cache");

        ProductEntity product = productService.update(id, request);
        ProductDto dto = mapper.toProductDto(product);


        return ResponseEntity.ok(dto);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        log.info("Deleting product {} with cacheMode={}", id, "none-cache");

       productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
