package repository;

import model.Content;

import java.util.List;

public interface ContentRepository extends BaseRepository<Long, Content> {
    List<Content> findByTitle(String title);

    Content updateDurationAndAuthor(Long id, Integer duration, String author);
}
