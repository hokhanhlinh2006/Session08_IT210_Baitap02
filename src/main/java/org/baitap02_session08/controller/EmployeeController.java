package org.baitap02_session08.controller;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.baitap02_session08.dto.EmployeeDto;

@Controller
@RequestMapping("/hr")
public class EmployeeController {

    @GetMapping("/add-employee")
    public String showForm(Model model) {
        model.addAttribute("employee", new EmployeeDto());
        return "employee-form";
    }

    @PostMapping("/add-employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employee,
            BindingResult bindingResult,   // ⚠️ PHẢI đứng ngay sau @Valid
            Model model) {

        if (bindingResult.hasErrors()) {
            return "employee-form";
        }

        System.out.println("Age: " + employee.getAge());
        System.out.println("Email: " + employee.getEmail());

        return "redirect:/hr/success";
    }

    @GetMapping("/success")
    @ResponseBody
    public String success() {
        return "Thêm nhân viên thành công!";
    }
}