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
@RequestMapping(path="/supplier")
public class SupplierController {
  @Autowired
  private SupplierRepository supplierRepository;

    // CREATE SUPPLIER
    @GetMapping(path="/add")
    public @ResponseBody String addSupplier(@RequestParam String name, @RequestParam String address, @RequestParam String phone) {

        Supplier supplier = new Supplier();
        supplier.setName(name);
        supplier.setAddress(address);
        supplier.setPhone(phone);

        supplierRepository.save(supplier);
        return "Supplier saved";
    }

    // GET ALL SUPPLIERS
    @GetMapping(path="/all")
    public @ResponseBody Iterable<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    // GET SUPPLIER BY ID 
    @GetMapping("/{id}")
    public @ResponseBody Supplier getSupplierById(@PathVariable Integer id) {
        return supplierRepository.findById(id).orElse(null);
    }

    // UPDATE SUPPLIER 
    @GetMapping("/update/{id}")
    public @ResponseBody String updateSupplier(@PathVariable Integer id,
                                 @RequestParam String name,
                                 @RequestParam String address,
                                 @RequestParam String phone) {

        return supplierRepository.findById(id).map(supplier -> {
            supplier.setName(name);
            supplier.setAddress(address);
            supplier.setPhone(phone);

            supplierRepository.save(supplier);
            return "Supplier berhasil diupdate!";
        }).orElse("Supplier tidak ditemukan");
    }

    // DELETE SUPPLIER (tambahan biar lengkap)
    @DeleteMapping("/delete/{id}")
public @ResponseBody String deleteSupplier(@PathVariable Integer id) {

    if (supplierRepository.existsById(id)) {
        supplierRepository.deleteById(id);
        return "Supplier deleted";
    }

    return "Supplier tidak ditemukan";
}
}