package com.bugbusters.controller;
import com.bugbusters.model.Employee;
import com.bugbusters.repository.EmployeeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeRepository repo;
    public EmployeeController(EmployeeRepository repo) { this.repo = repo; }
    @GetMapping
    public String list(Model model) {
        model.addAttribute("employees", repo.findAll());
        return "employees/list";
    }
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employees/form";
    }
    @PostMapping
    public String save(@ModelAttribute Employee employee) {
        repo.save(employee);
        return "redirect:/employees";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("employee", repo.findById(id).orElseThrow());
        return "employees/form";
    }
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/employees";
    }
}