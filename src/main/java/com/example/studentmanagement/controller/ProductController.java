package com.example.studentmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/product")
public class ProductController {

    @GetMapping({"/detail", "/detail/{id}"})
    @ResponseBody
    public String detail(@PathVariable(required = false) String id) {
        try {
            int productId = Integer.parseInt(id);
            if (productId <= 0) {
                return "Loi: Product ID khong hop le.";
            }

            return "Product ID = " + productId;
        } catch (NumberFormatException exception) {
            return "Loi: Product ID khong hop le.";
        }
    }

    @GetMapping("/category")
    @ResponseBody
    public String category(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) {
            return "Loi: Category khong hop le.";
        }

        return "Category = " + name;
    }
}
