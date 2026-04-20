package in.sp.mian.service;




import java.util.List;
import java.util.Optional;

import in.sp.mian.entity.Student;

 

public interface Myservice {
	
	
	//----for adding details using thid method ----------------------------------------1. @Postmapping("/user")
	
	
	public Student adddetails(Student student);
	
	
	
	
	//------------for geeting list of all data stored in data base using this method ----------2. @Getmapping("/user")
	
	
	public List<Student> getdetails();
	
	
	//-------for getting a specific data from data using id from this method -----------------3.  @Getmapping("/user/{id}") 
	
	
	
	public Optional<Student> getdetails(int id);
 
	
	
	//-this mrthod is used to edit specific data using ----4 @Putmapping("/user/{id}"); 
	
	public Student updateDetails(int id,Student student);
	
	
	//====this method is used to delete data using id ------5 @Deletemapping("/{id});
	
	public void deletedetails(int id); 

	 
	 
}
