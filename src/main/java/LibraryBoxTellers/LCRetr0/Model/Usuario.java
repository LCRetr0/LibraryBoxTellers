package LibraryBoxTellers.LCRetr0.Model;

import jakarta.persistence.*;

// Criando uma entidade para armmazenar o usuario no banco de dados
@Entity
@Table(name = "usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true, nullable = false)
    private String login;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role = "USER";

}
