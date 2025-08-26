package service;

import model.Content;
import model.Tutorial;

import java.util.List;

public interface TutorialService extends BaseService<Long, Tutorial>{

    List<Tutorial> findByTitle(String title);

    Tutorial updateDurationAndAuthor(Long id, Integer duration, String author);
}
