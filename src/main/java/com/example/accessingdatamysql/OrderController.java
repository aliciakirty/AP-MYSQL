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
@RequestMapping(path="/order")
public class OrderController {

  @Autowired
  private OrderRepository orderRepository;

  @GetMapping(path="/add")
  public @ResponseBody String addOrder(@RequestParam String orderCode,
                                       @RequestParam Integer orderPiece,
                                       @RequestParam Double totalPrice) {
    Order o = new Order();
    o.setOrderCode(orderCode);
    o.setOrderPiece(orderPiece);
    o.setTotalPrice(totalPrice);

    orderRepository.save(o);
    return "Order saved";
  }

  @GetMapping("/all")
  public @ResponseBody Iterable<Order> getAllOrders() {
    return orderRepository.findAll();
  }

  // READ BY ID
  @GetMapping("/{id}")
  public @ResponseBody Order getOrderById(@PathVariable Integer id) {
    return orderRepository.findById(id).orElse(null);
  }

  @GetMapping("/update/{id}")
  public @ResponseBody String updateOrder(@PathVariable Integer id, @RequestParam String orderCode,
                                       @RequestParam Integer orderPiece,
                                       @RequestParam Double totalPrice) {
      return orderRepository.findById(id).map(order -> {
            order.setOrderCode(orderCode);
            order.setOrderPiece(orderPiece);
            order.setTotalPrice(totalPrice);

            orderRepository.save(order);
            return "Orderan berhasil diupdate!";
        }).orElse("Orderan tidak ditemukan");
    }
  

  // DELETE
  @DeleteMapping("/delete/{id}")
  public @ResponseBody String deleteOrder(@RequestParam Integer id) {
    orderRepository.deleteById(id);
    return "Orderan berhasil dihapus";
  }
}