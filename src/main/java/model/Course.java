package model;

import jakarta.persistence.Entity;

@Entity
public class Course extends Content{
    private String level;
    private double price;

    public Course() {}

    public Course(String title, String author, Integer duration,
                  Category category, ContentStatus status,
                  String level, double price) {
        super(title, author, duration, category, status);
        this.level = level;
        this.price = price;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Course{" +
                super.toString().replace("Content{", "") +
                "level='" + level + '\'' +
                ", price=" + price +
                '}';
    }
}
