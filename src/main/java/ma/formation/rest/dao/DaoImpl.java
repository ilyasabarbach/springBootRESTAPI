package ma.formation.rest.dao;

import ma.formation.rest.service.model.Article;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class DaoImpl implements IDao{

    private List<Article> database = new ArrayList<Article>(
            Arrays.asList(
                    new Article(1L, "PC PORTABLE HP 17", 15000d, 10d),
                    new Article(2L, "ECRAN", 1500d, 10d),
                    new Article(3L, "CAMERA LG", 3000d, 10d),
                    new Article(4L, "SOURIS", 200d, 10d)
            )
    );

    @Override
    public Article findById(Long id) {
        return database.stream()
                .filter(article -> article.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Article> findAll() {
        return database;
    }

    @Override
    public void save(Article article) {
        Article articleExistant = findById(article.getId());

        if (articleExistant != null) {
            // Si oui, le supprimer d'abord
            database.remove(articleExistant);
        }
            database.add(article);
    }

    @Override
    public void deleteById(Long id) {
        database.remove(
                database.stream()
                        .filter(article -> article.getId().equals(id))
                        .findFirst()
                        .orElse(null)
        );

    }


}
