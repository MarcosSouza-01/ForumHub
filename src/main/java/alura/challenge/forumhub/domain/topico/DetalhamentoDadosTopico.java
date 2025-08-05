package alura.challenge.forumhub.domain.topico;

import alura.challenge.forumhub.domain.curso.DadosCurso;
import alura.challenge.forumhub.domain.usuario.DadosUsuario;

import java.time.LocalDateTime;

public record DetalhamentoDadosTopico(Long id,
                                      String titulo,
                                      String mensagem,
                                      LocalDateTime dataCriacao,
                                      SituacaoTopico situcacao,
                                      DadosUsuario autor,
                                      DadosCurso curso) {
    public DetalhamentoDadosTopico(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getDataCriacao(),
                topico.getSituacaoTopico(),
                new DadosUsuario(topico.getAutor()),
                new DadosCurso(topico.getCurso())
        );
    }

}
