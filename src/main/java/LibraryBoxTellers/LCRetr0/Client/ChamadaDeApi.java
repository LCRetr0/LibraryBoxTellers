package LibraryBoxTellers.LCRetr0.Client;

import LibraryBoxTellers.LCRetr0.DTO.LivroDTO;
import LibraryBoxTellers.LCRetr0.Service.ConsumoApi;
import LibraryBoxTellers.LCRetr0.repository.AvaliacaoRepository;
import LibraryBoxTellers.LCRetr0.Model.Avaliacao;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service
public class ChamadaDeApi {

    private static final Logger logger = Logger.getLogger(ChamadaDeApi.class.getName());
    private static final String OPEN_LIBRARY_URL = "https://openlibrary.org/search.json";
    private static final String FIELDS = "key,title,author_name,first_publish_year,isbn,cover_i,subject";

    private final ObjectMapper mapper = new ObjectMapper();
    private final ConsumoApi consumoApi;
    private final AvaliacaoRepository avaliacaoRepository;
    public ChamadaDeApi(ConsumoApi consumoApi, AvaliacaoRepository avaliacaoRepository) {
        this.consumoApi = consumoApi;
        this.avaliacaoRepository = avaliacaoRepository;
    }

    public List<LivroDTO> buscarLivrosDaApiExterna(String termo) {
        try {
            String termoCodificado = URLEncoder.encode(termo.trim(), StandardCharsets.UTF_8);
            String url = OPEN_LIBRARY_URL + "?q=" + termoCodificado + "&fields=" + FIELDS;

            logger.log(Level.INFO, "Buscando no Open Library: {0}", url);

            String json = consumoApi.obterDados(url);
            JsonNode rootNode = mapper.readTree(json);
            JsonNode docsNode = rootNode.path("docs");

            List<LivroDTO> livros = new ArrayList<>();
            if (docsNode.isArray()) {
                for (JsonNode doc : docsNode) {
                    LivroDTO livro = mapearDocParaDTO(doc);
                    livros.add(livro);
                }
            }
            for (LivroDTO livro : livros) {
                if (livro.getKey() != null) {
                    Double media = avaliacaoRepository.calcularMediaPorLivroKey(livro.getKey());
                    livro.setMediaAvaliacao(media);
                }
            }

            logger.log(Level.INFO, "Total de livros encontrados no Open Library: {0}", livros.size());
            return livros;

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Erro ao chamar a API do Open Library: " + e.getMessage(), e);
            return List.of();
        }
    }

    private LivroDTO mapearDocParaDTO(JsonNode doc) {
        String key = doc.path("key").asText(null);
        String titulo = doc.path("title").asText("Título não informado");

        Integer anoPublicacao = doc.path("first_publish_year").isInt()
                ? doc.path("first_publish_year").asInt()
                : null;

        List<String> autores = extrairListaStrings(doc.path("author_name"));
        List<String> isbns = extrairListaStrings(doc.path("isbn"));
        List<String> assuntos = extrairListaStrings(doc.path("subject"));

        Integer coverId = doc.path("cover_i").isInt()
                ? doc.path("cover_i").asInt()
                : null;

        String urlCapa = (coverId != null)
                ? "https://covers.openlibrary.org/b/id/" + coverId + "-M.jpg"
                : null;
        return new LivroDTO(key, titulo, autores, anoPublicacao, isbns, assuntos, urlCapa);
    }

    private List<String> extrairListaStrings(JsonNode arrayNode) {
        List<String> valores = new ArrayList<>();
        if (arrayNode.isArray()) {
            for (JsonNode item : arrayNode) {
                if (!item.isNull() && !item.asText().isBlank()) {
                    valores.add(item.asText());
                }
            }
        }
        return valores;
    }
}



//    public ChamadaDeApi(LivroRepository repositorio) {
//        this.repositorio = repositorio;
//
//        this.restClient = RestClient.builder().baseUrl("https://www.googleapis.com/books/v1/").build();
//    }

//    public List<LivroDTO> buscarLivrosDaApiExterna(String termo) {
//        try {
//            logger.log(Level.INFO,"Inicializando sistema de chamada de api");
//
//            LivroDTO[] livrosApi = this.restClient.get()
//                    .uri("/volumes?q=" + termo)
//                    .retrieve()
//                    .body(LivroDTO[].class);
//            logger.log(Level.INFO, "Livros buscados com sucesso da API externa!");
//            return livrosApi != null ? Arrays.asList(livrosApi) : List.of();
//
//        } catch (Exception e) {
//            logger.log(Level.SEVERE, "Erro ao chamar a API: " + e.getMessage(), e);
//            return List.of();
//        }
//    }
//}