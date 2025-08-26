package service;

import model.Content;
import model.Course;

import java.util.List;

public interface CourseService extends BaseService<Long, Course> {

    List<Course> findByTitle(String title);

    Course updateDurationAndAuthor(Long id, Integer duration, String author);
}
