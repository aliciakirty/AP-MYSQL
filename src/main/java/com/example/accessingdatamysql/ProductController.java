package com.example.accessingdatamysql;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(path="/product")
public class ProductController {

  @Autowired
  private ProductRepository productRepository;

  // CREATE
  @GetMapping(path="/add")
  public @ResponseBody String addProduct(@RequestParam String name,
                                         @RequestParam Double price,
                                         @RequestParam Integer stock) {
    Product p = new Product();
    p.setName(name);
    p.setPrice(price);
    p.setStock(stock);

    productRepository.save(p);
    return "Product berhasil disimpan";
  }

  // READ ALL
  @GetMapping("/all")
  public @ResponseBody Iterable<Product> getAllProducts() {
    return productRepository.findAll();
  }

  // READ BY ID
  @GetMapping("/{id}")
  public @ResponseBody Product getProductById(@PathVariable Integer id) {
    return productRepository.findById(id).orElse(null);
  }

  @GetMapping("/update/{id}")
  public @ResponseBody String updateProduct(@PathVariable Integer id, @RequestParam String name,
                                            @RequestParam Double price,
                                            @RequestParam Integer stock) {
      return productRepository.findById(id).map(product -> {
            product.setName(name);
            product.setPrice(price);
            product.setStock(stock);

            productRepository.save(product);
            return "Product berhasil diupdate!";
        }).orElse("Product tidak ditemukan");
    }
  

  // DELETE
  @DeleteMapping("/delete/{id}")
  public @ResponseBody String deleteProduct(@RequestParam Integer id) {
    productRepository.deleteById(id);
    return "Product berhasil dihapus";
  }
}