package com.example.p1;

import java.util.List;
import java.util.Optional;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.firstrestservice.DAO.MarksDAO;
import com.example.firstrestservice.DAO.StudentDAO;
import com.example.firstrestservice.entity.MarksEntity;
import com.example.firstrestservice.entity.StudentEntity;
//documentation remark used by swagger
/** 
 * @author v.oviashri
 * @apiNote developed to work hands in the classroom
 * @apiNote this is a controller to add the student details
 */
@Component("c1Controller")
@RestController

@RequestMapping("/c1")
@CrossOrigin
public class Mcontroller {
	private static final Logger log = Logger.getLogger(Mcontroller.class);
	/**
	 * The below are inversion of controll dependency injection for student and marks
	 * Here we have used @autowired to pass the dependencies , if necessary we can also use constructors
	 */
	@Autowired
	StudentDAO dao;
	@Autowired
	MarksDAO markdao;//it is a interface
	/**
	 * @param there is no argument for the end point
	 * @return a String value to check the api basic
	 */
	@GetMapping("/m")
	public ResponseEntity<String> f1()
	{
		log.info("Inside F1");
		return new ResponseEntity<String>("welcome to Spring rest services",HttpStatus.OK);
	}
	@GetMapping("/student")
	public List<StudentEntity> f2()
	{ 
		return dao.findAll();
	}
	/**
	 * 
	 * @param id this is student id to be passed to get the individual student detail
	 * @return
	 */
	@GetMapping("/student/{id}")//@path variable
	public Optional<StudentEntity> f3(@PathVariable int id)
	{ 
		 try {
			 Optional<StudentEntity> ob = dao.findById(id);
			 if(ob.isEmpty())
			 {
				 throw new Exception("Id not found");
			 }
			return ob;
		} catch (Exception e) {
			// TODO: handle exception
			return Optional.empty();
		}

	}
	/**
	 * the first name of the student is stored in fname
	 * @param fname 
	 * @return
	 */
	@GetMapping("/student1/{fname}")//@path variable
	public ResponseEntity<StudentEntity> f4(@PathVariable String fname)
	{ 
		try {
			StudentEntity ob = dao.findByFirstname(fname);
			 if(ob == null)
			 {
				 throw new Exception("Name not found");
			 }
			 return new ResponseEntity<StudentEntity>(ob,HttpStatus.OK);
		}
		catch(Exception e)
		{
			return ResponseEntity.notFound().build();
		}
		
	}
	
	
	@GetMapping("/student1/{fname}/{lname}")//@path variable
	public ResponseEntity<StudentEntity> f5(@PathVariable String fname,@PathVariable String lname)
	{ 
		try {
			StudentEntity ob = dao.findByFirstnameAndLastname(fname,lname);
			
			 if(ob == null)
			 {
				 throw new Exception("name not found");
			 }
			 return new ResponseEntity<StudentEntity>(ob,HttpStatus.OK);
		}
		catch(Exception e)
		{
			return ResponseEntity.notFound().build();
		}
		
	}
	@PostMapping("/addstudent")
	public ResponseEntity<String> f6(@RequestBody StudentEntity ob)
	{ 
		try {
			dao.save(ob);
			return new ResponseEntity<String>("Record added",HttpStatus.OK);
		}
		catch(Exception e)
		{
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	@DeleteMapping("/deletestudent/{id}")
	public ResponseEntity<String> f7(@PathVariable int id)
	{ 
		try {
			if(!dao.existsById(id))
			{
				return new ResponseEntity<String>("Id not found",HttpStatus.NOT_FOUND);
			}
			dao.deleteById(id);
			return new ResponseEntity<String>("Record Deleted",HttpStatus.OK);
		}
		catch(Exception e)
		{
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}  
	@PutMapping("/updatestudent")
	public ResponseEntity<String> f8(@RequestBody StudentEntity ob)
	{ 
		try {
			if(!dao.existsById(ob.getStudentid()))
			{
				return new ResponseEntity<String>("Id not found",HttpStatus.NOT_FOUND);
			}
			dao.save(ob);
			return new ResponseEntity<String>("Record Updated",HttpStatus.OK);
		}
		catch(Exception e)
		{
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	@GetMapping("/bypattern/{str}")
	public List<StudentEntity> f9(@PathVariable String str)
	{
		return dao.findPattern(str+"%");
	}
	@GetMapping("/getstudentcase")
	public List<String> f10()
	{
		return dao.getallname();
	}
	@PostMapping("/mark")
	public ResponseEntity<String> f12(@RequestBody MarksEntity ob)
	{ 
		try {
			markdao.save(ob);
			return new ResponseEntity<String>("Record added",HttpStatus.OK);
		}
		catch(Exception e)
		{
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	@GetMapping("/mark/{id}")
	public List<String[]> f11(@PathVariable int id)
	{
		return markdao.getFirstTestMarks(id);
	}
	
}
