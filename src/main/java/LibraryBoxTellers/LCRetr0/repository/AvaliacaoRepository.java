package LibraryBoxTellers.LCRetr0.repository;

import LibraryBoxTellers.LCRetr0.DTO.LivroDTO;
import LibraryBoxTellers.LCRetr0.Model.Avaliacao;
import LibraryBoxTellers.LCRetr0.Model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.Collection;
import java.util.List;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Long> {

    // Busca as 5 avaliações mais recentes para exibir no modal de detalhes
    List<Avaliacao> findTop5ByLivroKeyOrderByDataAvaliacaoDesc(String livroKey);

    // Calcula a média de notas do livro
    @Query("SELECT COALESCE(AVG(a.nota), 0.0) FROM Avaliacao a WHERE a.livroKey = :livroKey")
    Double calcularMediaPorLivroKey(@Param("livroKey") String livroKey);





}