package org.skypro.skyshop.model.article;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public class Article implements Searchable {
    private final String title;
    private final String content;
    private final UUID id;


    public Article(String title, String content, UUID id) {
        this.title = title;
        this.content = content;
        this.id=id;
    }


    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    @JsonIgnore
    public String getSearchTerm() {
        return title + " " + content;
    }

    @JsonIgnore
    public String getContentType() {
        return "ARTICLE";
    }

    @Override
    public String getName() {
        return title;
    }


    @Override
    public String toString() {
        return title + "\n" + content;

    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Article article = (Article) obj;
        return Objects.equals(title, article.title); // Сравниваем только по названию статьи
    }

    @Override
    public int hashCode() {
        return Objects.hash(title); // Генерация хэш-кода основана только на названии статьи
    }
}