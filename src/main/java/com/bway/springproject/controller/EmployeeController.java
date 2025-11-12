package com.bway.springproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bway.springproject.model.Employee;
import com.bway.springproject.service.DepartmentService;
import com.bway.springproject.service.EmployeeService;

import jakarta.servlet.http.HttpSession;

@Controller
public class EmployeeController {
	
	@Autowired
	private EmployeeService empService;
	
	@Autowired
	private DepartmentService deptService;

	@GetMapping("/employee")
	public String getEmployee(Model model, HttpSession session) {
		
		if(session.getAttribute("activeuser")==null) {
			return "LoginForm";
		}
		
		model.addAttribute("dList",deptService.getAllDepts());
		return "EmployeeForm";
	}
	
	@PostMapping("/employee")
	public String postEmployee(@ModelAttribute Employee emp) {
		
		empService.addEmp(emp);
		return "redirect:/employee";
	}
	
	@GetMapping("/employeeList")
	public String getEmployees(Model model, HttpSession session) {
		
		if(session.getAttribute("activeuser")==null) {
			return "LoginForm";
		}
		
		model.addAttribute("eList", empService.getAllEmpls() );
		return "EmployeeList";
	}
	
	@GetMapping("/emp/delete")
	public String deleteEmp(@RequestParam("id") long id) {
		
		empService.deleteEmp(id);
		return "redirect:/employeeList";
	}
	
	@GetMapping("/emp/edit")
	public String editEmp(@RequestParam("id") long id, Model model) {
		
		model.addAttribute("empObject",empService.getEmpById(id));
		return "EmployeeEditForm";
	}
	
	@PostMapping("/emp/update")
	public String updateEmp(@ModelAttribute Employee emp ) {
		
		empService.updateEmp(emp);
		return "redirect:/employeeList";
	}
	
	@GetMapping("/emp/view")
	public String viewEmp(@RequestParam("id") long id, Model model) {
		
		model.addAttribute("empObject",empService.getEmpById(id));
		return "EmployeeView";
	}
}


