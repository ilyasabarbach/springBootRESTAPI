package ma.formation.rest.unitaire;

import ma.formation.rest.controller.ArticleController;
import ma.formation.rest.domaine.ArticleDTO;
import ma.formation.rest.service.IService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(ArticleController.class)
@AutoConfigureMockMvc
class ArticleControllerTest {

    @Autowired
    private MockMvc mvc; // [1] L'objet pour simuler les requêtes HTTP

    @MockBean
    private IService service; // [2] Le FAUX service (mock)

    @Test // [3] Déclare que c'est une méthode de test
    void testGetAll() throws Exception {

        // 1. Arrange (Préparation)
        // On crée une fausse liste d'articles
        List<ArticleDTO> articles = new ArrayList<>(
                Arrays.asList(
                        new ArticleDTO(1L, "PC PORTABLE HP 17", 15000d, 10d),
                        new ArticleDTO(2L, "ECRAN", 1500d, 10d),
                        new ArticleDTO(3L, "CAMERA LG", 3000d, 10d),
                        new ArticleDTO(4L, "SOURIS", 200d, 10d)
                )
        );

        // On dit au FAUX service : "Quand on t'appellera avec la méthode getAll(),
        // ALORS retourne la fausse liste 'articles'"
        when(service.getAll()).thenReturn(articles); // [4]

        // 2. Act (Action)
        // On simule une vraie requête HTTP GET vers "/api/articles/all"
        mvc.perform(get("/api/articles/all")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))

                // 3. Assert (Vérification)
                // On vérifie que le statut HTTP est 200 OK
                .andExpect(status().isOk())

                // On vérifie le contenu du JSON de la réponse
                // "$[0].id" veut dire : "le champ 'id' du premier objet (index 0) du tableau JSON"
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[1].description").value("ECRAN"))
                .andExpect(jsonPath("$[2].price").value(3000d))
                .andExpect(jsonPath("$[3].quantity").value(10d));
    }
}