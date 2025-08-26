package repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import model.Content;
import model.Course;
import repository.ContentRepository;
import repository.CourseRepository;
import util.EntityManagerProvider;

import java.util.List;

public class CourseRepositoryImpl extends BaseRepositoryImpl<Long, Course> implements CourseRepository {

    @Override
    public Class<Course> getEntityClass() {
        return Course.class;
    }

    @Override
    public List<Course> findByTitle(String title) {
        EntityManager entityManager = EntityManagerProvider.getEntityManager();
        return entityManager.createQuery(
                        "select c from Course c where c.title = :title", Course.class)
                .setParameter("title", title)
                .getResultList();
    }

    @Override
    public Course updateDurationAndAuthor(Long id, Integer duration, String author) {
        EntityManager em = EntityManagerProvider.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Course course = em.find(Course.class, id);

            if (course == null) {
                return null;
            } else {
                if (duration != null) course.setDuration(duration);
                if (author != null) course.setAuthor(author);
            }
            transaction.commit();
            return course;

        } catch (Exception e) {
            transaction.rollback();
            throw new PersistenceException("Update failed " + e.getMessage());

        } finally {
            em.close();
        }
    }

}
