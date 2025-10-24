package ma.formation.rest.dao;

import ma.formation.rest.service.model.Article;

import java.util.List;

public interface IDao {
    Article findById(Long id); // [2]

    List<Article> findAll(); // [3]

    void save(Article article); // [4]

    void deleteById(Long id); // [5]
}
