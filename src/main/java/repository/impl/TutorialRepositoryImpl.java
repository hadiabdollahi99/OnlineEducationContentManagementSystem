package repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import model.Course;
import model.Tutorial;
import repository.CourseRepository;
import repository.TutorialRepository;
import util.EntityManagerProvider;

import java.util.List;

public class TutorialRepositoryImpl extends BaseRepositoryImpl<Long, Tutorial> implements TutorialRepository {


    @Override
    public Class<Tutorial> getEntityClass() {
        return Tutorial.class;
    }

    @Override
    public List<Tutorial> findByTitle(String title) {
        EntityManager entityManager = EntityManagerProvider.getEntityManager();
        return entityManager.createQuery(
                        "select t from Tutorial t where t.title = :title", Tutorial.class)
                .setParameter("title", title)
                .getResultList();
    }

    @Override
    public Tutorial updateDurationAndAuthor(Long id, Integer duration, String author) {
        EntityManager em = EntityManagerProvider.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Tutorial tutorial = em.find(Tutorial.class, id);

            if (tutorial == null) {
                return null;
            } else {
                if (duration != null) tutorial.setDuration(duration);
                if (author != null) tutorial.setAuthor(author);
            }
            transaction.commit();
            return tutorial;

        } catch (Exception e) {
            transaction.rollback();
            throw new PersistenceException("Update failed " + e.getMessage());

        } finally {
            em.close();
        }
    }

}
