package service;

import model.Content;

import java.util.List;
import java.util.Map;

public interface ContentService extends BaseService<Long, Content>{

    List<Content> findByTitle(String title);

    Content updateDurationAndAuthor(Long id, Integer duration, String author);

    void printFreeTutorials();

    List<Content> getExpensiveCourses();

    int calculateTotalDuration();

    Map<String, Long> countContentByAuthor();


}







