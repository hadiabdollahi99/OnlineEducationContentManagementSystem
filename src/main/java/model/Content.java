package model;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Content extends BaseEntity<Long>{
    private String title;
    private String author;
    private Integer duration;

    @Embedded
    private Category category;

    @Enumerated(EnumType.STRING)
    private ContentStatus status;


    public Content() {}

    public Content(String title, String author, Integer duration, Category category, ContentStatus status) {
        this.title = title;
        this.author = author;
        this.duration = duration;
        this.category = category;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public ContentStatus getStatus() {
        return status;
    }

    public void setStatus(ContentStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Content{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", duration=" + duration +
                ", category=" + category +
                ", status=" + status +
                '}';
    }
}
