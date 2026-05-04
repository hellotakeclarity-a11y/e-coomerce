package com.shopsphere.app.controller;

import com.shopsphere.app.dto.ProductDTO;
import com.shopsphere.app.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Null;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final List<ProductDTO> products = new ArrayList<>();
    private Long idCounter = 1L;

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAll() {
        return ResponseEntity.ok(products);
    }
   @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getById(@PathVariable Long id) {
       ProductDTO product = products.stream()
               .filter(p -> p.getId().equals(id))
               .findFirst()
               .orElse(null);
       if (product == null) {
           return ResponseEntity.notFound().build();
       }

       return ResponseEntity.ok(product);
   }
 @PostMapping
   public ResponseEntity<ProductDTO> create(@Valid @RequestBody ProductDTO dto) {
     dto.setId(idCounter++);
     products.add((dto));

     return ResponseEntity.status(201).body(dto);

    }
    @PutMapping("/{id}")
    public  ResponseEntity<ProductDTO>  Update(@PathVariable Long id,@Valid @RequestBody ProductDTO dto)
    {
      Optional<ProductDTO> existing= products.stream().filter(p->p.getId().equals(id)).findFirst();

      if (existing.isEmpty())
      {
          return ResponseEntity.notFound().build();
      }
      ProductDTO product=existing.get();
      product.setName(dto.getName());
      product.setPrice(dto.getPrice());
      product.setCategory(dto.getCategory());
      product.setStock(dto.getStock());

      return ResponseEntity.ok(product);
    }
    @DeleteMapping
    public ResponseEntity<Void> delete(@PathVariable Long id)
    {
         boolean removed=  products.removeIf(p->p.getId().equals(id));

         if(!removed)
         {
           return   ResponseEntity.notFound().build();
         }
         return ResponseEntity.noContent().build();
    }






}

