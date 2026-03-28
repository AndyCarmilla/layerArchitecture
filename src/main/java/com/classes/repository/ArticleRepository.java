package com.classes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.classes.entity.Article;

public interface ArticleRepository extends JpaRepository <Article, Long>{

    

}
