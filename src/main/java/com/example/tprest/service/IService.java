package com.example.tprest.service;

import com.example.tprest.domaine.ArticleDto;

import java.util.List;
public interface IService {
    ArticleDto getById(Long id);
    List<ArticleDto> getAll();
    void create(ArticleDto article);
    void update(Long id, ArticleDto article);
    void deleteById(Long id);
}