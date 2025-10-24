package ma.formation.rest.service;

import ma.formation.rest.domaine.ArticleDTO;

import java.util.List;

public interface IService {
    ArticleDTO getById(Long id); // [1]

    List<ArticleDTO> getAll(); // [2]

    void create(ArticleDTO article); // [3]

    void update(Long id, ArticleDTO article); // [4]

    void deleteById(Long id); // [5]
}
