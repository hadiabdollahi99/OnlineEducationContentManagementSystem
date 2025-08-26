package repository;

import model.Content;
import model.Course;

import java.util.List;

public interface CourseRepository extends BaseRepository<Long, Course>{

    List<Course> findByTitle(String title);

    Course updateDurationAndAuthor(Long id, Integer duration, String author);

}


