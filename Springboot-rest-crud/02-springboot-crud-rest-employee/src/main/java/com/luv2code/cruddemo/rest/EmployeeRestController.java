package com.luv2code.cruddemo.rest;

import com.luv2code.cruddemo.dao.EmployeeDAO;
import com.luv2code.cruddemo.entity.Employee;
import com.luv2code.cruddemo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

private EmployeeService employeeService;
private JsonMapper jsonMapper;
// constructor injection
@Autowired
public EmployeeRestController(EmployeeService theEmployeeService, JsonMapper theJsonMapper){
    employeeService = theEmployeeService;
    jsonMapper = theJsonMapper;
}

//Expose "/employees" and return a list of employees
@GetMapping("/employees")
    public List<Employee> findAll(){
    return employeeService.findAll();
}
@GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable int employeeId){
    Employee theEmployee = employeeService.findbyId(employeeId);
    if(theEmployee == null){
        throw new RuntimeException("Employee id not found-"+ employeeId);

    }
    return theEmployee;

}
    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee theEmployee){
    theEmployee.setId(null);
    Employee dbEmployee = employeeService.save(theEmployee);
    return dbEmployee;
    }

    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee theEmployee){
    Employee dbEmployee = employeeService.save(theEmployee);
    return dbEmployee;
    }

    @PatchMapping("/employees/{employeeId}")
    public Employee patchEmployee(@PathVariable int employeeId, @RequestBody Map<String, Object> patchPayload) {
        Employee tempEmployee = employeeService.findbyId(employeeId);

//        throw exception if null
        if (tempEmployee == null) {
            throw new RuntimeException("Employee id not found" + employeeId);

        }
//        throw exception if reqestbody contains"id" key
        if (patchPayload.containsKey("id")) {
            throw new RuntimeException("Employee id not allowed in request body - " + employeeId);
        }
        Employee patchedEmployee = jsonMapper.updateValue(tempEmployee, patchPayload);

        Employee dbEmployee = employeeService.save(patchedEmployee);
        return dbEmployee;

    }
//delete endpoint
    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId){
    Employee tempEmployee = employeeService.findbyId(employeeId);
//             throw exception if null;
        if(tempEmployee == null){
            throw new RuntimeException("Employee id not found"+employeeId);
        }
        employeeService.deletebyId(employeeId);
        return "Deleted employee "+ employeeId;
    }
}
