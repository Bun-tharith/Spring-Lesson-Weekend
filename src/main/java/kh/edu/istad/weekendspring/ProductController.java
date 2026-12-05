package kh.edu.istad.weekendspring;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    @GetMapping
    public void selectAllProduct(){
        log.info("Select all Products");
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<?> createNewProduct(
            @RequestBody
            ProductRequest productRequest
    ){
        log.info("Create New Products with Data: {}" , productRequest);
        if(productRequest.price() > 10000){
            return new ResponseEntity<>("Price cannot greater than 10000" , HttpStatus.INTERNAL_SERVER_ERROR);
        }else  if (productRequest.price() <= 0 ){
            return new ResponseEntity<>("Price cannot smaller than 0 or 0",  HttpStatus.BAD_REQUEST);
        }else {
            return new ResponseEntity<>("You created new Products " , HttpStatus.CREATED);
        }
    }

    @PutMapping("/{id}")
    public void putProductByid(@PathVariable Integer id){
        log.info("Update Product by id: {}" , id);
    }
    @PatchMapping("/{id}")
    public void updateProductByid(@PathVariable Integer id){
        log.info("Update partially Product by id: {}" , id);
    }

    @DeleteMapping("/{id}")
    public void DeleteProductById(@PathVariable Integer id){
        log.info("Delete Product by id: {}" , id);
    }
}
