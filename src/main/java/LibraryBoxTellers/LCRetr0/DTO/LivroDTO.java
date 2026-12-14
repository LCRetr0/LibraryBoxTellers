package LibraryBoxTellers.LCRetr0.DTO;

import LibraryBoxTellers.LCRetr0.Model.Livro; // Ajuste o pacote da sua entidade se necessário
import java.util.List;

public class LivroDTO {

        private String key;
        private String titulo;
        private String autor;
        private List<String> autores;
        private String editora;
        private String ano;
        private List<String> isbns;
        private List<String> assuntos;
        private String urlCapa;
        private Double mediaAvaliacao;

        // Construtor vazio
        public LivroDTO() {}

        // Construtor usado pela nova ChamadaDeApi (Open Library)
        public LivroDTO(String titulo, List<String> autores, Integer anoPublicacao) {
                this.titulo = titulo;
                this.autores = autores;
                this.autor = (autores != null && !autores.isEmpty())
                        ? autores.get(0)
                        : "Autor Desconhecido";
                this.ano = (anoPublicacao != null)
                        ? anoPublicacao.toString()
                        : null;
        }

        // Construtor completo (caso queira aproveitar todos os dados extraídos em mapearDocParaDTO)
        public LivroDTO(String key, String titulo, List<String> autores, Integer anoPublicacao,
                        List<String> isbns, List<String> assuntos, String urlCapa) {
                this(titulo, autores, anoPublicacao);
                this.key = key;
                this.isbns = isbns;
                this.assuntos = assuntos;
                this.urlCapa = urlCapa;
        }

        // Construtor a partir da entidade Livro (mantido para compatibilidade com o banco)
        public LivroDTO(Livro livro) {
                this.titulo = livro.getTitulo();
                this.autor = livro.getAutor();
                this.editora = livro.getEditora();
                this.ano = livro.getAnoPublicacao() != null ? livro.getAnoPublicacao().toString() : null;
        }

        // Getters e Setters
        public String getKey() { return key; }
        public void setKey(String key) { this.key = key; }

        public String getTitulo() { return titulo; }
        public void setTitulo(String titulo) { this.titulo = titulo; }

        public String getAutor() { return autor; }
        public void setAutor(String autor) { this.autor = autor; }

        public List<String> getAutores() { return autores; }
        public void setAutores(List<String> autores) { this.autores = autores; }

        public String getEditora() { return editora; }
        public void setEditora(String editora) { this.editora = editora; }

        public String getAno() { return ano; }
        public void setAno(String ano) { this.ano = ano; }

        public List<String> getIsbns() { return isbns; }
        public void setIsbns(List<String> isbns) { this.isbns = isbns; }

        public List<String> getAssuntos() { return assuntos; }
        public void setAssuntos(List<String> assuntos) { this.assuntos = assuntos; }

        public String getUrlCapa() { return urlCapa; }
        public void setUrlCapa(String urlCapa) { this.urlCapa = urlCapa; }

        public Double getMediaAvaliacao() { return mediaAvaliacao; }
        public void setMediaAvaliacao(Double mediaAvaliacao) { this.mediaAvaliacao = mediaAvaliacao; }

        public String getAutoresFormatados() {
                if (autores != null && !autores.isEmpty()) {
                        return String.join(", ", autores);
                }
                return autor != null ? autor : "Autor Desconhecido";
        }

        public String getPrimeiroIsbn() {
                if (isbns != null && !isbns.isEmpty()) {
                        return isbns.get(0);
                }
                return "Não informado";
        }

        public String getAssuntosFormatados() {
                if (assuntos != null && !assuntos.isEmpty()) {
                        return String.join(", ", assuntos.subList(0, Math.min(5, assuntos.size())));
                }
                return "Não informado";
        }

        public String getMediaFormatada() {
                if (mediaAvaliacao == null || mediaAvaliacao == 0.0) {
                        return "Sem notas";
                }
                return String.format("⭐ %.1f", mediaAvaliacao);
        }
}


//package LibraryBoxTellers.LCRetr0.DTO;
//
//import LibraryBoxTellers.LCRetr0.Model.Categoria;
//import LibraryBoxTellers.LCRetr0.Model.Livro;
//import com.fasterxml.jackson.annotation.JsonAlias;
//import com.fasterxml.jackson.annotation.JsonProperty;
//
//public record LivroDTO(
//        @JsonProperty("id")
//        @JsonAlias({"bookId", "codigo"})
//        Long id,
//
//        @JsonProperty("titulo")
//        @JsonAlias("title")
//        String titulo,
//
//        @JsonProperty("autor")
//        @JsonAlias("author")
//        String autor,
//
//        @JsonProperty("isbn")
//        @JsonAlias("codigoIsbn")
//        String isbn,
//
//        @JsonProperty("anoPublicacao")
//        @JsonAlias({"publicationYear", "year"})
//        Integer anoPublicacao,
//
//        @JsonProperty("editora")
//        @JsonAlias("publisher")
//        String editora,
//
//        @JsonProperty("sinopse")
//        @JsonAlias({"synopsis", "description", "descricao"})
//        String sinopse,
//
//        @JsonProperty("idioma")
//        @JsonAlias("language")
//        String idioma,
//
//        @JsonProperty("numeroPaginas")
//        @JsonAlias({"pages", "pageCount", "qtdPaginas"})
//        Integer numeroPaginas,
//
//        @JsonProperty("categorias")
//        @JsonAlias({"category", "categoria"})
//        Categoria categoria,
//
//        @JsonProperty("capaUrl")
//        @JsonAlias({"thumbnail", "coverUrl", "image", "capa"})
//        String capaUrl
//)
//{
//    public LivroDTO(Livro livro) {
//        this(
//                livro.getId(),
//                livro.getTitulo(),
//                livro.getAutor(),
//                livro.getIsbn(),
//                livro.getAnoPublicacao(),
//                livro.getEditora(),
//                livro.getSinopse(),
//                livro.getIdioma(),
//                livro.getNumeroPaginas(),
//                livro.getCategoria(),
//                livro.getCapaUrl()
//        );
//    }
//}/