package alura.challenge.forumhub.repository;

import alura.challenge.forumhub.domain.topico.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TopicosRepository extends JpaRepository<Topico, Long> {
    boolean existsByTituloAndMensagem(String titulo, String mensagem);

    Page<Topico> findByAtivoTrue(Pageable paginacao);

    Optional<Object> findAllByAtivoTrue(Pageable paginacao);
}
