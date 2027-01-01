package LibraryBoxTellers.LCRetr0.Controllers;


import LibraryBoxTellers.LCRetr0.Model.Usuario;
import LibraryBoxTellers.LCRetr0.Service.CadastroService;
import LibraryBoxTellers.LCRetr0.repository.UsuarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CadastroController {

    private CadastroService cadastro;
    private UsuarioRepository usuario;


    public CadastroController(CadastroService cadastro, UsuarioRepository usuario){
        this.cadastro = cadastro;
        this.usuario = usuario;
    }

    @PostMapping("/Cadastrar")
    public String CadastroUsuario(Usuario registro, RedirectAttributes redirectAttributes){
        try {
            if (usuario.existsByEmail(registro.getEmail())) {
                redirectAttributes.addFlashAttribute("erro", "Este e-mail já está cadastrado.");
                return "redirect:/cadastro";
            }

            usuario.save(registro);
            redirectAttributes.addFlashAttribute("sucesso", "Cadastro realizado com sucesso!");
            return "redirect:/login";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao realizar cadastro. Tente novamente.");
            return "redirect:/cadastro";
        }

    }
}
