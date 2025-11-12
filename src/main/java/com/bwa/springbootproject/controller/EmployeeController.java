package com.bwa.springbootproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;

import com.bwa.springbootproject.model.Employee;
import com.bwa.springbootproject.service.DepartmentService;
import com.bwa.springbootproject.service.EmployeeService;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService empService;

    @Autowired
    private DepartmentService deptService;

    // Add Employee form
    @GetMapping("/add")
    public String getEmployeeForm(Model model) {
        model.addAttribute("dList", deptService.getAllDepts());
        return "EmployeeForm";
    }

    @PostMapping("/add")
    public String postEmployee(@ModelAttribute Employee emp) {
        empService.addEmp(emp);
        return "redirect:add";
    }

    // Employee list
    @GetMapping("/list")
    public String getEmployeeList(Model model) {
        model.addAttribute("eList", empService.getAllEmps());
        return "EmployeeList";
    }
    
 // View Employee Details
    @GetMapping("/view")
    public String viewEmployee(@RequestParam("id") long id, Model model) {
        model.addAttribute("empObject", empService.getEmpById(id));
        return "ViewEmployee";
    }


    // Edit Employee
    @GetMapping("/edit")
    public String editEmployee(@RequestParam("id") long id, Model model) {
        model.addAttribute("empObject", empService.getEmpById(id));
        model.addAttribute("dList", deptService.getAllDepts());
        return "EditEmployee";
    }

    @PostMapping("/update")
    public String updateEmployee(@ModelAttribute Employee emp) {
        empService.updateEmp(emp);
        return "redirect:/employee/list";
    }

    // Delete Employee
    @GetMapping("/delete")
    public String deleteEmployee(@RequestParam("id") long id) {
        empService.deleteEmp(id);
        return "redirect:/employee/list";
    }
}
