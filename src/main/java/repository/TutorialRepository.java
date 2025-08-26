package repository;

import model.Course;
import model.Tutorial;

import java.util.List;

public interface TutorialRepository extends BaseRepository<Long, Tutorial>{

    List<Tutorial> findByTitle(String title);

    Tutorial updateDurationAndAuthor(Long id, Integer duration, String author);
}
