package com.example.tprest.service;

import com.example.tprest.dao.IDao;
import com.example.tprest.domaine.ArticleConverter;
import com.example.tprest.domaine.ArticleDto;
import com.example.tprest.service.exception.BusinessException;
import com.example.tprest.service.model.Article;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceImpl implements IService {

    private final IDao dao;  // final pour s'assurer que Spring l'injecte

    // Injection via constructeur
    public ServiceImpl(IDao dao) {
        this.dao = dao;
    }

    @Override
    public ArticleDto getById(Long id) {
        Article articleFound = dao.findById(id);
        if (articleFound == null) {
            throw new BusinessException(String.format("no article with id= %s exist", id));
        }
        return ArticleConverter.toDTO(articleFound);
    }

    @Override
    public List<ArticleDto> getAll() {
        return ArticleConverter.toDTOs(dao.findAll());
    }

    @Override
    public void create(ArticleDto article) {
        if (article.getId() == null) {
            dao.save(ArticleConverter.toBO(article));
            return;
        }
        Article articleFound = dao.findAll().stream()
                .filter(a -> article.getId().equals(a.getId()))
                .findFirst().orElse(null);
        if (articleFound != null)
            throw new BusinessException(String.format("Article with the same Id=%s exist in database", article.getId()));

        dao.save(ArticleConverter.toBO(article));
    }

    @Override
    public void update(Long id, ArticleDto article) {
        if (id == null)
            throw new BusinessException(String.format("Article id=%s should not be null", id));
        dao.findAll().stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new BusinessException(String.format("No article with the id=%s exist in database", id)));

        article.setId(id);
        dao.save(ArticleConverter.toBO(article));
    }

    @Override
    public void deleteById(Long id) {
        Article articleFound = dao.findById(id);
        if (articleFound == null) {
            throw new BusinessException(String.format("no article with id= %s exist", id));
        }
        dao.deleteById(id);
    }
}
