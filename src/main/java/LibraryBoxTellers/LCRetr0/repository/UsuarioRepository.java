package LibraryBoxTellers.LCRetr0.repository;

import LibraryBoxTellers.LCRetr0.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

// gera o SQL automatico
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByEmail(String email);
    boolean existsByLogin(String login);
}
