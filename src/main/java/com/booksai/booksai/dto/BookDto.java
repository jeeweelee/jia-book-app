package com.booksai.booksai.dto;

import java.util.List;

public class BookDto {
    private String title;
    private List<String> authors;
    private String description;
    private String thumbnail;

    public BookDto() {}

    public BookDto(String title, List<String> authors, String description, String thumbnail) {
        this.title = title;
        this.authors = authors;
        this.description = description;
        this.thumbnail = thumbnail;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public List<String> getAuthors() { return authors; }
    public void setAuthors(List<String> authors) { this.authors = authors; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getThumbnail() { return thumbnail; }
    public void setThumbnail(String thumbnail) { this.thumbnail = thumbnail; }
}
