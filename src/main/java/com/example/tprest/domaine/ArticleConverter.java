package com.example.tprest.domaine;

import com.example.tprest.service.model.Article;
import java.util.ArrayList;
import java.util.List;

public class ArticleConverter {

    public static Article toBO(ArticleDto dto) {
        if (dto == null) return null;
        Article bo = new Article();
        bo.setId(dto.getId());
        bo.setDescription(dto.getDescription());
        bo.setPrice(dto.getPrice());
        bo.setQuantity(dto.getQuantity());
        return bo;
    }

    public static ArticleDto toDTO(Article bo) {
        if (bo == null) return null;
        ArticleDto dto = new ArticleDto();
        dto.setId(bo.getId());
        dto.setDescription(bo.getDescription());
        dto.setPrice(bo.getPrice());
        dto.setQuantity(bo.getQuantity());
        return dto;
    }

    public static List<Article> toBOs(List<ArticleDto> dtoList) {
        List<Article> boList = new ArrayList<>();
        dtoList.forEach(a -> boList.add(toBO(a)));
        return boList;
    }

    public static List<ArticleDto> toDTOs(List<Article> boList) {
        List<ArticleDto> dtoList = new ArrayList<>();
        boList.forEach(a -> dtoList.add(toDTO(a)));
        return dtoList;
    }
}
