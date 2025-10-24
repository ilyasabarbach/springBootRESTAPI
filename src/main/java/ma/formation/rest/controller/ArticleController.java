package ma.formation.rest.controller;


import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import ma.formation.rest.domaine.ArticleDTO;
import ma.formation.rest.service.IService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.print.attribute.standard.Media;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/articles")
@AllArgsConstructor
public class ArticleController {
    private IService service;

    @GetMapping(value = "/all",produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public List<ArticleDTO> getAll(){
        return service.getAll();
    }
    @GetMapping(value="/id/{id}")
    public ResponseEntity<Object> getArticleById(@PathVariable(value="id") Long id){
        ArticleDTO articleFound = service.getById(id);
        return new ResponseEntity<>(articleFound, HttpStatus.OK);
    }

    @PostMapping(value = "/create")
    public ResponseEntity<Object> createArticle(@Valid @RequestBody ArticleDTO articleDTO){
        service.create(articleDTO);
        return new ResponseEntity<>("Article is created successfully",HttpStatus.CREATED);
    }
    @PutMapping(value = "/update/{id}")
    public ResponseEntity<Object> updateArticle(@PathVariable(value="id") Long id, @Valid @RequestBody ArticleDTO articleDTO){
        service.update(id,articleDTO);
        return new ResponseEntity<>("Article is modified successfully",HttpStatus.OK);
    }
    @DeleteMapping(value="/delete/{id}")
    public ResponseEntity<Object> deleteArticle(@PathVariable(value="id") Long id){
        service.deleteById(id);
        return new ResponseEntity<>("Article was deleted successfully",HttpStatus.OK);
    }

}
