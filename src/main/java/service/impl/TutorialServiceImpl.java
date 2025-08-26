package service.impl;

import model.Course;
import model.Tutorial;
import repository.CourseRepository;
import repository.TutorialRepository;
import service.CourseService;
import service.TutorialService;

import java.util.List;

public class TutorialServiceImpl extends BaseServiceImpl<Long, Tutorial, TutorialRepository> implements TutorialService {

    protected TutorialRepository tutorialRepository;

    public TutorialServiceImpl (TutorialRepository tutorialRepository) {
        super(tutorialRepository);
        this.tutorialRepository = tutorialRepository;
    }

    @Override
    public List<Tutorial> findByTitle(String title) {
        return tutorialRepository.findByTitle(title);
    }

    @Override
    public Tutorial updateDurationAndAuthor(Long id, Integer duration, String author) {
        if (id != null){
            return tutorialRepository.updateDurationAndAuthor(id,duration,author);
        }
        return null;
    }
}

