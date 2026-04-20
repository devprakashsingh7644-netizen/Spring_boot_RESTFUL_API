package in.sp.mian.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.mian.Repository.MyRepository;
import in.sp.mian.entity.Student;
 
@Service
public class Myserviceimpl implements Myservice{
	
	
	
	@Autowired
	private MyRepository myRepository;

	@Override
	public Student adddetails(Student student) {
		// TODO Auto-generated method stub
		return myRepository.save(student);
	}

	// this method is for get list of students -------------------------------------
	@Override
	public List<Student> getdetails() {
		// TODO Auto-generated method stub
		return myRepository.findAll();
	}

	
	
	
	@Override
	public Optional<Student> getdetails(int id) {
		// TODO Auto-generated method stub
		return myRepository.findById(id);
	}

	
	
	
	
	
	
	@Override
	public Student updateDetails(int id, Student newstudent) {
		
	Student studentdata =	myRepository.findById(id).orElse(null);
	
	
	if(studentdata != null) {
		
		myRepository.save(newstudent); 
	}
		
		
		// TODO Auto-generated method stub
		return null;
	}

	
	
	
	
	
	
	
	@Override
	public void deletedetails(int id) {
		// TODO Auto-generated method stub
		 myRepository.deleteById(id);
	}
	
	
	 



	 



	 



	
	
	
	
	}
