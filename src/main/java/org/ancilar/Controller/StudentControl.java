package org.ancilar.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.ancilar.Entity.Course;
import org.ancilar.Entity.Student;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentControl {

	Map<String, Student> sm=new HashMap<>();
	
	Map<String, Course> cm=new HashMap<>();
	
	Map<String, Set<String>> enroll=new HashMap<>();
	
	@PostMapping("/student")
	public boolean createStudent(@RequestBody Student student)
	{
		sm.put(student.getId(), student);
		return true;
	}
	
	@PostMapping("/course")
	public boolean createCourse(@RequestBody Course course)
	{
		course.setEnrolledCount(0);
		cm.put(course.getId(), course);
		return true;
	}
	
	@PostMapping("/enroll/{sid}/{cid}")
	public String enroll(@PathVariable String sid,@PathVariable String cid)
	{
		Course course=cm.get(cid);
		if(course.getEnrolledCount()>=course.getCapacity())
		{
			return "Course full";
		}
		enroll.computeIfAbsent(sid, k-> new HashSet<>()).add(cid);
		course.setCapacity(course.getEnrolledCount()+1);
		return "Student enrolled";
	}
	
	@GetMapping("students/:sid/courses")
	public List<?> getStudentCourse(@PathVariable String sid)
	{
	   List<Course> result=enroll.get(sid).stream().map(cm::get).toList();
	   return result;
	   
	}
	
	@GetMapping("courses/:id/students")
	public List<?> getCourseStudents(@PathVariable String cid)
	{
	   List<Student> result=enroll.entrySet().stream().filter(e->e.getValue().contains(cid)).map(
			       e-> sm.get(e.getKey())).toList();
	   return result; 
	}
	
	@DeleteMapping("unenroll")
	public String unEnrollStudent(@RequestParam String sid,@RequestParam String cid)
	{
		enroll.get(sid).remove(cid);
		
		Course course=cm.get(cid);
		course.setEnrolledCount(course.getEnrolledCount()-1);
		
		return "Student Unenrolled";
	}
}
