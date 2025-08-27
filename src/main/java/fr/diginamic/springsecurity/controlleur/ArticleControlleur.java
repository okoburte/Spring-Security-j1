package fr.diginamic.springsecurity.controlleur;

import fr.diginamic.springsecurity.bo.Article;
import fr.diginamic.springsecurity.repositories.ArticleRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/article")
public class ArticleControlleur {
    private ArticleRepository articleRepository;

    public ArticleControlleur(ArticleRepository articleRepository){
        this.articleRepository = articleRepository;
    }

    @GetMapping(path = "/all")
    public Iterable<Article> getAllArticles(){
        return articleRepository.findAll();
    }

    @PostMapping(path = "/new")
    public String registerArticle(@ModelAttribute Article article, Authentication authentication) throws Exception{
        String username = authentication.getName();
        articleRepository.save(new Article(article.getTitle(), article.getContent(), username));
        return username + " added an article";
    }
}
