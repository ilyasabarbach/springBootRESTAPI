package ma.formation.rest.integration;

import ma.formation.rest.domaine.ArticleDTO;
import ma.formation.rest.service.IService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@AutoConfigureMockMvc
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT) // [1]
class ArticleControllerTest {

    @Autowired
    private IService service; // [2] Le VRAI service est injecté

    @Autowired
    private TestRestTemplate restTemplate; // [3] Le client HTTP pour les tests

    @LocalServerPort
    private int port; // [4] Le port aléatoire sur lequel le serveur tourne

    @Test
    void testGetById() throws Exception {

        // 1. Arrange (Préparation)
        // On définit l'article qu'on s'attend à recevoir (l'article avec ID=1
        // est dans la base de données simulée de DaoImpl)
        ArticleDTO article = new ArticleDTO(1L, "PC PORTABLE HP 17", 15000d, 10d);
        Long id = 1L;

        // On prépare les en-têtes de notre requête HTTP
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        HttpEntity<ArticleDTO> entity = new HttpEntity<>(headers);

        // On construit l'URL complète du serveur
        String url = "http://localhost:" + port + "/api/articles/id/" + article.getId();

        // 2. Act (Action)
        // On envoie une VRAIE requête HTTP GET à notre application
        ResponseEntity<ArticleDTO> result = this.restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                ArticleDTO.class // On s'attend à recevoir un ArticleDTO en retour
        );

        // 3. Assert (Vérification)
        // On utilise AssertJ pour vérifier que la réponse est correcte
        assertThat(result).isNotNull();

        // On récupère le corps de la réponse (le JSON converti en DTO)
        ArticleDTO dto = result.getBody();

        // On vérifie que chaque champ est correct
        assertThat(dto.getId()).isEqualTo(article.getId());
        assertThat(dto.getDescription()).isEqualTo(article.getDescription());
        assertThat(dto.getPrice()).isEqualTo(article.getPrice());
        assertThat(dto.getQuantity()).isEqualTo(article.getQuantity());
    }
}