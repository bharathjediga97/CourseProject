package com.springrest.springrest.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springrest.springrest.dao.CourseDao;
import com.springrest.springrest.entities.Courses;



@Service 
public  class CourseServiceImpl implements CourseService {
	
	private CourseDao courseDao;
	
//	List<Courses>list;
	public CourseServiceImpl(CourseDao courseDao) {
//		list=new ArrayList<>();
//		list.add(new Courses(145,"Java Core Course","this course contains basics of java"));
//		list.add(new Courses(4343,"spring boot course","creating rest api using spring boot"));
		this.courseDao=courseDao;
	
	}

	@Override
	public List<Courses> getCourses() {
				return courseDao.findAll();
	}

		@Override
	public Courses getCourses(long courseId) {
//		Courses c=null;
		
//		for(Courses course:list) {
//			if(course.getId()==courseId)
//				{
//					c=course;
//					break;
//				}
//		}
		return courseDao.findById(courseId)
				.orElseThrow(() -> new RuntimeException("Course not found"));
	}

	@Override
	public Courses addCourses(Courses course) {
//		list.add(course);
		courseDao.save(course);
		return course;
	}

	@Override
	public Courses updateCourses(Courses course) {
		
//		list.forEach(b->{
//			if(b.getId()==course.getId()) {
//				b.setTitle(course.getTitle());
//				b.setDescription(course.getDescription());
//			}
//		});
		courseDao.save(course);
		return course;
	}

//	@Override
//	public void deleteCourses(Long courseId) {
//	    list.removeIf(b-> b.getId() == courseId);
//	}

	}
	

//	@Override
//	public Courses getCourse(long courseId) {
//		Courses c=null;
//		for(Courses course:list)
//		{
//			if(course.getId()==courseId)
//			{
//				c=course;
//				break;
//			}
//		}
//		
//		return c;
//	}



