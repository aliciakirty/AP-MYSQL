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
@RequestMapping(path="/customer")
public class CustomerController {

  @Autowired
  private CustomerRepository customerRepository;

  @GetMapping(path="/add")
  public @ResponseBody String addCustomer(@RequestParam String name,
                                          @RequestParam String phone,
                                          @RequestParam String email) {
    Customer c = new Customer();
    c.setName(name);
    c.setPhone(phone);
    c.setEmail(email);
    customerRepository.save(c);
    return "Customer saved";
  }

  @GetMapping("/all")
  public @ResponseBody Iterable<Customer> getAll() {
    return customerRepository.findAll();
  }
  
  // READ BY ID
  @GetMapping("/{id}")
  public @ResponseBody Customer getCustomerById(@PathVariable Integer id) {
    return customerRepository.findById(id).orElse(null);
  }

  @GetMapping("/update/{id}")
  public @ResponseBody String updateCustomer(@PathVariable Integer id, @RequestParam String name,
                                          @RequestParam String phone,
                                          @RequestParam String email) {
      return customerRepository.findById(id).map(customer -> {
            customer.setName(name);
            customer.setPhone(phone);
            customer.setEmail(email);

            customerRepository.save(customer);
            return "Customer berhasil diupdate!";
        }).orElse("Customer tidak ditemukan");
    }
  

  // DELETE
  @DeleteMapping("/delete/{id}")
  public @ResponseBody String deleteCustomer(@RequestParam Integer id) {
    customerRepository.deleteById(id);
    return "Customer berhasil dihapus";
  }
}