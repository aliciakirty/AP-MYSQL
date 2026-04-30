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
@RequestMapping(path="/category")
public class CategoryController {

  @Autowired
  private CategoryRepository categoryRepository;

  @GetMapping(path="/add")
  public @ResponseBody String addCategory(@RequestParam String name,
                                          @RequestParam String description) {
    Category c = new Category();
    c.setName(name);
    c.setDescription(description);
    categoryRepository.save(c);
    return "Category saved";
  }

  @GetMapping("/all")
  public @ResponseBody Iterable<Category> getAll() {
    return categoryRepository.findAll();
  }

  // READ BY ID
  @GetMapping("/{id}")
  public @ResponseBody Category getCategoryById(@PathVariable Integer id) {
    return categoryRepository.findById(id).orElse(null);
  }

  @GetMapping("/update/{id}")
  public @ResponseBody String updateCategory(@PathVariable Integer id, @RequestParam String name,
                                          @RequestParam String description) {
      return categoryRepository.findById(id).map(category -> {
            category.setName(name);
            category.setDescription(description);

            categoryRepository.save(category);
            return "Category berhasil diupdate!";
        }).orElse("Category tidak ditemukan");
    }
  

  // DELETE
  @DeleteMapping("/delete/{id}")
  public @ResponseBody String deleteCategory(@RequestParam Integer id) {
    categoryRepository.deleteById(id);
    return "Category berhasil dihapus";
  }
}