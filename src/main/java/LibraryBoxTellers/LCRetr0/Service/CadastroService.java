package LibraryBoxTellers.LCRetr0.Service;


import LibraryBoxTellers.LCRetr0.Model.Usuario;
import LibraryBoxTellers.LCRetr0.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CadastroService {
    @Autowired
    private UsuarioRepository Usuario;


    public CadastroService(UsuarioRepository Usuario){
        this.Usuario = Usuario;
    }

    @Transactional
    public void cadastrar(Usuario registro) {
        String emailNormalizado = registro.getEmail() == null
                ? ""
                : registro.getEmail().trim().toLowerCase();

        String loginNormalizado = registro.getLogin() == null
                ? ""
                : registro.getLogin().trim();

        if (Usuario.existsByEmail(emailNormalizado)) {
            throw new IllegalArgumentException("Este e-mail já está cadastrado.");
        }

        if (Usuario.existsByLogin(loginNormalizado)) {
            throw new IllegalArgumentException("Este login já está em uso.");
        }

        registro.setEmail(emailNormalizado);
        registro.setLogin(loginNormalizado);
        registro.setRole("USER");

        // Quando integrar o Spring Security:
        // registro.setPassword(passwordEncoder.encode(registro.getPassword()));

        Usuario.save(registro);
    }

}
