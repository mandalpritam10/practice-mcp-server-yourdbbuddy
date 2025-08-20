package com.mcpfordbbuddy.mcpfordbbuddy;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import javax.validation.metadata.ReturnValueDescriptor;
import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    public static final Logger log= LoggerFactory.getLogger(CourseService.class);
    private List<Course>courses=new ArrayList<>();

    @PostConstruct
    public void init(){
        courses.addAll(List.of(
                new Course("mcp server tutorial", "https://www.youtube.com/watch?v=w5YVHG1j3Co"),
                new Course("spring ai document", "https://docs.spring.io/spring-ai")
        ));
    }
    @Tool(name = "get_all_the_courses", description = "give me all the courses")
    public List<Course> getCourses(){
        return courses;
    }
    @Tool(name = "get_a_course", description = "give me the course as per the title")
    public Course getCourse(String title){
        return courses.stream().filter(course ->course.title().equals(title)).findFirst().orElse(null);
    }
}
