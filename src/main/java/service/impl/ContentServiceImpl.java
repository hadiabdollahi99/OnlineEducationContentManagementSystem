package service.impl;

import model.Content;
import model.Course;
import model.Tutorial;
import repository.ContentRepository;
import service.ContentService;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ContentServiceImpl extends BaseServiceImpl<Long, Content, ContentRepository> implements ContentService {
    protected ContentRepository contentRepository;

    public ContentServiceImpl (ContentRepository contentRepository) {
        super(contentRepository);
        this.contentRepository = contentRepository;
    }

    @Override
    public List<Content> findByTitle(String title) {
        return contentRepository.findByTitle(title);
    }

    @Override
    public Content updateDurationAndAuthor(Long id, Integer duration, String author) {
        if (id != null){
            return contentRepository.updateDurationAndAuthor(id,duration,author);
        }
        return null;
    }

    @Override
    public void printFreeTutorials() {

        contentRepository.findAll().stream()
                .filter(content -> content instanceof Tutorial)
                .map(content -> (Tutorial) content)
                .filter(Tutorial::getIsFree)
                .forEach(tutorial -> System.out.println("Free Tutorial: " + tutorial.getTitle()));
    }

    @Override
    public List<Content> getExpensiveCourses() {

        return contentRepository.findAll().stream()
                .filter(content -> content instanceof Course)
                .map(content -> (Course) content)
                .filter(course -> course.getPrice() > 100.0)
                .collect(Collectors.toList());
    }

    @Override
    public int calculateTotalDuration() {

        return contentRepository.findAll().stream()
                .mapToInt(Content::getDuration)
                .sum();
    }

    @Override
    public Map<String, Long> countContentByAuthor() {
        return contentRepository.findAll().stream()
                .collect(Collectors.groupingBy(
                        Content::getAuthor,
                        Collectors.counting()
                ));
    }
}
















