package model;

import jakarta.persistence.Entity;

@Entity
public class Tutorial extends Content{
    private String topic;
    private boolean isFree;

    public Tutorial() {}

    public Tutorial(String title, String author, Integer duration,
                    Category category, ContentStatus status,
                    String topic, boolean isFree) {
        super(title, author, duration, category, status);
        this.topic = topic;
        this.isFree = isFree;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public boolean getIsFree() {
        return isFree;
    }

    public void setFree(boolean free) {
        isFree = free;
    }

    @Override
    public String toString() {
        return "Tutorial{" +
                super.toString().replace("Content{", "") +
                "topic='" + topic + '\'' +
                ", isFree=" + isFree +
                '}';
    }
}
