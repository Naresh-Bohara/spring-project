package com.bwa.springbootproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.bwa.springbootproject.model.Department;
import com.bwa.springbootproject.service.DepartmentService;
import com.bwa.springbootproject.util.DepartmentExcelView;
import com.bwa.springbootproject.util.DepartmentPdfView;

@Controller
public class DepartmentConntroller {
	
	@Autowired
	private DepartmentService deptService;
	
	@GetMapping("/department")
	public String getDepartment() {
		return "DepartmentForm";
	}
	
	@PostMapping("/department")
	public String postDepartment(@ModelAttribute Department dept) {
		deptService.addDept(dept);
		return "DepartmentForm";
	}
	
	@GetMapping("/department/list")
	public String getDepartments(Model model) {
		model.addAttribute("dList", deptService.getAllDepts());
		return "DepartmentList";
	}
	
	@GetMapping("/dept/delete")
	public String deleteDept(@RequestParam("id") int id) {
		deptService.deleteDept(id);
		return "redirect:/departmentList";
	}
	
	@GetMapping("/dept/edit")
	public String editDept(@RequestParam("id") int id, Model model) {
		model.addAttribute("deptObject", deptService.getDeptById(id));
		return "EditDepartment";
	}
	
	@PostMapping("/dept/update")
	public String updateDept(@ModelAttribute Department dep) {
		deptService.updateDept(dep);
		return "redirect:/departmentList";
	}
	
	@GetMapping("/dept/excel")
	public ModelAndView getExcel() {
		ModelAndView mv = new ModelAndView();
		mv.addObject("dList", deptService.getAllDepts());
		mv.setView(new DepartmentExcelView());
		return mv;
	}
	
	@GetMapping("/dept/pdf")
	public ModelAndView getPdf() {
		ModelAndView mv = new ModelAndView();
		mv.addObject("dList", deptService.getAllDepts());
		mv.setView(new DepartmentPdfView());
		return mv;
	}
}
