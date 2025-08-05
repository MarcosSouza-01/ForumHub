package alura.challenge.forumhub.domain.topico;

import java.time.LocalDateTime;

public record ListagemDadosTopico(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        SituacaoTopico situacaoTopico,
        String nome,
        String curso) {

    public ListagemDadosTopico(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getDataCriacao(),
                topico.getSituacaoTopico(),
                topico.getAutor().getNome(),
                topico.getCurso().getNome()
        );
    }
}
