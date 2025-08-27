package com.example.plantshopapplicant.controller.admin;

import com.example.plantshopapplicant.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/orders")
public class AdminOrderController {
    @Autowired
    OrderService orderService;

    @GetMapping
    public String listOrders(Model model) {
        model.addAttribute("orders", orderService.findAll());
        return "admin/order-list";
    }

    @GetMapping("/{id}")
    public String orderDetail(@PathVariable int id, Model model) {
        model.addAttribute("order", orderService.findById(id));
        return "admin/order-detail";
    }
}
