package entities;

import java.time.Instant;
import java.time.LocalDateTime;

public class Book extends BaseEntity{
    private String title;
    private String author;
    private String isbn;
    private String countPage;
    private String publication_years;
    private Category category;

    public Book(int id, LocalDateTime createAt, LocalDateTime updateAt, String title, String author, String isbn, String countPage, String publication_years, Category category) {
        super(id, createAt, updateAt);
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.countPage = countPage;
        this.publication_years = publication_years;
        this.category = category;
    }

    public Book() {
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCountPage() {
        return countPage;
    }

    public void setCountPage(String countPage) {
        this.countPage = countPage;
    }

    public String getPublication_years() {
        return publication_years;
    }

    public void setPublication_years(String publication_years) {
        this.publication_years = publication_years;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
