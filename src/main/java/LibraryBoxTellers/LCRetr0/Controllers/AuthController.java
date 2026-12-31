package LibraryBoxTellers.LCRetr0.Controllers;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class AuthController {

        @GetMapping("/login")
        public String login() {
            return "Login.html";
        }

    @GetMapping("/cadastro")
    public String cadastro() {
        return "Cadastro.html";
    }
}
