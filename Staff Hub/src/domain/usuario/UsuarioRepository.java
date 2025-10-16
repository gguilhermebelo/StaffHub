package domain.usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // Métodos customizados opcionais:
    Usuario findByCpf(String cpf);
    Usuario findByEmail(String email);
}
