
package com.employee.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.employee.EmployeeManagementApplication;
import com.employee.Service.Departmentservice;
import com.employee.Service.EmployeeService;
import com.employee.entity.Employee;

@Controller
public class EmployeeController {

	@Autowired
	EmployeeService s;
	
	
	@Autowired
	Departmentservice ds;

	@GetMapping("/")
	public String openForm(Model model) {
	    model.addAttribute("employee", new Employee()); // Add this line
	    model.addAttribute("depnames",ds.viewalldep());
	    return "employee";
	}



	@GetMapping("/view")
	public String viewAllEmployees(Model model) {
		List<Employee> list = s.getallemployee();

		// Convert photos to Base64 strings
		for (Employee e : list) {
			if (e.getPhoto() != null) {
				String base64Photo = java.util.Base64.getEncoder().encodeToString(e.getPhoto());
				e.setPhotofilename(base64Photo); // temporarily store Base64 in photofilename
			}
		}

		model.addAttribute("employees", list);
		
		return "view"; // view.html
	}

	@PostMapping("/employee")
	public String addEmployee(
	        @RequestParam(value = "id", required = false) Long id,  
	        @RequestParam("employeeId") String employeeId,
	        @RequestParam("firstName") String firstName, 
	        @RequestParam("lastName") String lastName,
	        @RequestParam("email") String email, 
	        @RequestParam("gender") String gender,
	        @RequestParam("department") String department, 
	        @RequestParam("jobTitle") String jobTitle,
	        @RequestParam("startDate") String startDate, 
	        @RequestParam("dateOfBirth") String dob,
	        @RequestParam("address") String address, 
	        @RequestParam("city") String city,
	        @RequestParam("state") String state, 
	        @RequestParam("photo") MultipartFile photo) throws Exception {

	    Employee e = null;
	    boolean isUpdate = false;

	    // Try fetching existing employee
	    if (id != null) {
	        try {
	            e = s.getbyid(id);  // fetch from DB
	            isUpdate = true;    // exists → will update
	        } catch (org.springframework.dao.EmptyResultDataAccessException ex) {
	            e = new Employee(); // doesn't exist → new employee
	        }
	    } else {
	        e = new Employee();     // no ID → new employee
	    }

	    // Set fields
	    e.setEmployeeId(employeeId);
	    e.setFirstName(firstName);
	    e.setLastName(lastName);
	    e.setEmail(email);
	    e.setGender(gender);
	    e.setDepartment(department);
	    e.setJobTitle(jobTitle);
	    e.setStartDate(startDate);
	    e.setDateOfBirth(dob);
	    e.setAddress(address);
	    e.setCity(city);
	    e.setState(state);

	    if (!photo.isEmpty()) {
	        e.setPhotofilename(photo.getOriginalFilename());
	        e.setPhoto(photo.getBytes());
	    }

	    // Save or update based on existence
	    if (isUpdate) {
	        s.updateemployee(e);
	    } else {
	        s.addemployee(e);
	    }

	    return "redirect:/view"; // redirect reloads the list
	}

	

	public Employee getbyid(Long id) {


		
		
		
		
		return s.getbyid(id);

	}

	@GetMapping("/update/{id}")
	public String updatebyid(@PathVariable Long id, Model model) {

		Employee e = s.getbyid(id);
		model.addAttribute("employee", e);
		return "employee";

	}
	
	@GetMapping("/delete/{id}")
	public String deleteemployee(@PathVariable Long id) {
	    s.deleteemployee(id);
	    return "redirect:/view";
	}

	
	@GetMapping("/productanddep")
	public String getdepartmentandproducts(Model model) {
         
		
	List<Map<String, Object>> ls = s.getdepartmentandproducts();
	model.addAttribute("emdp",ls);
	        
		return "depandemp";
		 
	
}    } 


