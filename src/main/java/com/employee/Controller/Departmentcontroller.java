package com.employee.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.employee.Dao.Departmentdao;
import com.employee.Service.Departmentservice;
import com.employee.entity.Department;
import com.employee.entity.Employee;

@Controller
public class Departmentcontroller {

	@Autowired
	Departmentservice s;

	@GetMapping("/dept")
	public String depatrmentform(Model model) {

		List<Department> ds = s.viewalldep();

		model.addAttribute("depts", ds);

		return "department";
	}
	
	@GetMapping("/viewdept")
	public String viewdept(Model model) {

	    List<Department> list = s.viewalldep();
	    model.addAttribute("depts", list);

	    return "viewdept";  // viewdept.html
	}
	

	@PostMapping("/posts")
	public String adddepartment(
			@RequestParam(value ="id", required = false) Long id,  
			 @RequestParam("section") String section,
			 @RequestParam("depid") String depid,
			 @RequestParam("name") String name) {
		
		
		Department d = null;
		    boolean isUpdate = false;

		    // Try fetching existing employee
		    if (id != null) {
		        try {
		            d = s.getbyid(id);  // fetch from DB
		            isUpdate = true;    // exists → will update
		        } catch (org.springframework.dao.EmptyResultDataAccessException ex) {
		            d = new Department(); // doesn't exist → new employee
		        }
		    } else {
		        d = new Department();     // no ID → new employee
		    }
		    d.setSection(section);
		    d.setDepid(depid);
		    d.setName(name);
              		    
		    
		    if (isUpdate) {
             s.updatedep(d);
		    
		    } else {
		        s.adddepartment(d);
		    }
		    
  
		    return "redirect:/viewdept";
	}

	@GetMapping("/deletedep/{id}")

	public String deletedep(@PathVariable long id) {

		s.deletedep(id);

	    return "redirect:/viewdept";

	}

	public Department getbyid(long id) {

		return s.getbyid(id);

	}

	@GetMapping("/updatedep/{id}")
	public String loadupdate(@PathVariable long id, Model model) {

		Department d = s.getbyid(id); // fetch the department

		model.addAttribute("depid", d); // send data to form
		model.addAttribute("depts", s.viewalldep()); // send table list again

		return "department"; // ✔ return SAME PAGE
	}

}