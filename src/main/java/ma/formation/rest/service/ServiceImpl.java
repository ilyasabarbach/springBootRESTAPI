package ma.formation.rest.service;

import lombok.AllArgsConstructor;
import ma.formation.rest.dao.IDao;
import ma.formation.rest.domaine.ArticleConverter;
import ma.formation.rest.domaine.ArticleDTO;
import ma.formation.rest.service.exception.BusinessException;
import ma.formation.rest.service.model.Article;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class ServiceImpl implements IService{
    private IDao dao;
    @Override
    public ArticleDTO getById(Long id) {
        Article articleFound = dao.findById(id);
        if(articleFound == null ){
            throw new BusinessException(String.format("no article with id= %s exist", id));
        }

        return  ArticleConverter.toDTO(articleFound);
    }

    @Override
    public List<ArticleDTO> getAll() {
        return ArticleConverter.toDTOs(dao.findAll());
    }

    @Override
    public void create(ArticleDTO article) {
        if(article.getId()!= null){
            Article articleFound =  dao.findById(article.getId());
            if(articleFound != null){
                throw new BusinessException(String.format("Article with the same Id=%s exist in database", article.getId()));
            }
        }
        dao.save(ArticleConverter.toBO(article));
    }


    @Override
    public void update(Long id, ArticleDTO article) {
        if(id == null){
            throw new BusinessException(String.format("id must not be null", id));
        }
        Article articleFound = dao.findById(id);
        if(articleFound == null){
            throw new BusinessException(String.format("Article with Id=%s doesn't exist in database", id));
        }

        article.setId(id);
        dao.save(ArticleConverter.toBO(article));

    }

    @Override
    public void deleteById(Long id) {
        if(id == null){
            throw new BusinessException(String.format("id must not be null", id));
        }
        Article articleFound = dao.findById(id);
        if(articleFound == null){
            throw new BusinessException(String.format("Article with Id=%s doesn't exist in database", id));
        }
        dao.deleteById(id);

    }
}
