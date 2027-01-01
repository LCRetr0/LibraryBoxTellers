package LibraryBoxTellers.LCRetr0.Controllers;

import LibraryBoxTellers.LCRetr0.DTO.LivroDTO;
import LibraryBoxTellers.LCRetr0.Model.Avaliacao;
import LibraryBoxTellers.LCRetr0.repository.AvaliacaoRepository;
import LibraryBoxTellers.LCRetr0.Service.LivroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.List;


import java.util.List;

@Controller
public class LivroController {

    private LivroService livroService;
    private final AvaliacaoRepository avaliacaoRepository;

    public LivroController(LivroService livroService, AvaliacaoRepository avaliacaoRepository) {
        this.livroService = livroService;
        this.avaliacaoRepository = avaliacaoRepository;
    }

    @GetMapping("/")
    public String paginaInicial(Model model) {
        model.addAttribute("livros", livroService.obterTodosOsLivros());
        return "index";
    }

    @GetMapping("/externo")
    public String listarLivrosExternos(@RequestParam(defaultValue = "java") String termo, Model model) {
        List<LivroDTO> livrosExternos = livroService.obterLivrosDaApiComTermo(termo);
        System.out.println(">>> QUANTIDADE DE LIVROS ENCONTRADOS: " + livrosExternos.size());

        model.addAttribute("livros", livrosExternos);
        return "index";
    }

@PostMapping("/avaliacoes")
@ResponseBody
public ResponseEntity<Avaliacao> salvarAvaliacao(@RequestBody Avaliacao novaAvaliacao) {
    System.out.println(">>> RECEBIDO NO CONTROLLER: key=" + novaAvaliacao.getLivroKey()
            + " | usuario=" + novaAvaliacao.getNomeUsuario()
            + " | nota=" + novaAvaliacao.getNota());
    Avaliacao salva = avaliacaoRepository.save(novaAvaliacao);
    return ResponseEntity.ok(salva);
}

@GetMapping("/avaliacoes")
@ResponseBody
public List<Avaliacao> listarAvaliacoes(@RequestParam String key) {
    return avaliacaoRepository.findTop5ByLivroKeyOrderByDataAvaliacaoDesc(key);
}

}
