package repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import model.Content;
import repository.ContentRepository;
import util.EntityManagerProvider;

import java.util.List;

public class ContentRepositoryImpl extends BaseRepositoryImpl<Long, Content> implements ContentRepository {

    @Override
    public Class<Content> getEntityClass() {
        return Content.class;
    }

    @Override
    public List<Content> findByTitle(String title) {
        EntityManager entityManager = EntityManagerProvider.getEntityManager();
        return entityManager.createQuery(
                        "select c from Content c where c.title = :title", Content.class)
                .setParameter("title", title)
                .getResultList();
    }

    @Override
    public Content updateDurationAndAuthor(Long id, Integer duration, String author) {
        EntityManager em = EntityManagerProvider.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Content content = em.find(Content.class, id);

            if (content == null) {
                return null;
            } else {
                if (duration != null) content.setDuration(duration);
                if (author != null) content.setAuthor(author);
            }
            transaction.commit();
            return content;

        } catch (Exception e) {
            transaction.rollback();
            throw new PersistenceException("Update failed " + e.getMessage());

        } finally {
            em.close();
        }
    }


}

