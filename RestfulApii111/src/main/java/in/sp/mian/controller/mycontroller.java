package in.sp.mian.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.sp.mian.entity.Student;
import in.sp.mian.service.Myservice;

 
 
@RestController
public class mycontroller {
	
	@Autowired
	private Myservice myservice;
	// this method for adding details --------------------------------- 
	
	@PostMapping("/student")
  public Student adddetails(@RequestBody Student student) {
		
		
		
		return myservice.adddetails(student);
		
	}
	  
	
	
	
	
	
	
  
	@GetMapping("/student")
	public List<Student> getdetails(){
		
		
		return myservice.getdetails();
	}
  
	
	
	
	
	
	
	
	@GetMapping("/student/{id}")
	public ResponseEntity<Student> finddetailsbyid(@PathVariable int id) {
		
		
   Student student    =		myservice.getdetails(id).orElse(null);
	
   if(student != null) {
	   
	   return ResponseEntity.ok().body(student);
   }
   else {
	   return ResponseEntity.notFound().build();
	
}
	}
   
   
	
	
	
	
	
   
   @PutMapping("/user/{id}")
   public ResponseEntity<Student> updatedetetails(@PathVariable int id, @RequestBody Student student2 ){
	   
	Student updatedstudent =     myservice.updateDetails(id, student2); 
	 
	
	if(updatedstudent != null) {
		
		return ResponseEntity.ok(updatedstudent);
	}
	else {
		return ResponseEntity.notFound().build();
	}
   }
	  
   
   
   
   
   
   
   
   
   
   
   @DeleteMapping("/student/{id}")
   public ResponseEntity<Void> deletedata(@PathVariable int id) {
	   
	   myservice.deletedetails(id);
	   return ResponseEntity.noContent().build();
	   
	   
   }
	
	
	}
	
  
  
  
  
 
  
  
 
	 
	
	
	
	

	
	
	
	

