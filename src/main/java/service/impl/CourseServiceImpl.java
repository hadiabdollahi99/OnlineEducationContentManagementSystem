package service.impl;

import model.Content;
import model.Course;
import repository.ContentRepository;
import repository.CourseRepository;
import service.CourseService;

import java.util.List;

public class CourseServiceImpl extends BaseServiceImpl<Long, Course, CourseRepository> implements CourseService {

    protected CourseRepository courseRepository;

    public CourseServiceImpl (CourseRepository courseRepository) {
        super(courseRepository);
        this.courseRepository = courseRepository;
    }


    @Override
    public List<Course> findByTitle(String title) {
        return courseRepository.findByTitle(title);
    }

    @Override
    public Course updateDurationAndAuthor(Long id, Integer duration, String author) {
        if (id != null){
            return courseRepository.updateDurationAndAuthor(id,duration,author);
        }
        return null;
    }
}
