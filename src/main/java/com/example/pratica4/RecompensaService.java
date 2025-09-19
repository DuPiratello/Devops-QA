// RecompensaService.java - DEPOIS
package com.example.pratica4;

public final class RecompensaService {

    private static final int META_TOPICOS_MENSAIS = 5;
    private static final int META_COMENTARIOS_MENSAIS = 5;

    private RecompensaService() {
        throw new IllegalStateException("Classe utilitária");
    }

    public static void concederRecompensaMensal(Aluno aluno) {
        if (alunoAtingiuMetas(aluno)) {
            aluno.receberCursoExtra();
        }
    }

    private static boolean alunoAtingiuMetas(Aluno aluno) {
        boolean atingiuMetaTopicos = aluno.getTopicosCriados() >= META_TOPICOS_MENSAIS;
        boolean atingiuMetaComentarios = aluno.getComentariosFeitos() >= META_COMENTARIOS_MENSAIS;
        return atingiuMetaTopicos && atingiuMetaComentarios;
    }
}