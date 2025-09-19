package com.example.pratica4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class RecompensaServiceTest {

    @Test
    void testeCenario1_DeveReceberRecompensa() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setTopicosCriados(5); 
        alunoAtivo.setComentariosFeitos(10); 

        RecompensaService.concederRecompensaMensal(alunoAtivo);

        assertEquals(1, alunoAtivo.getCursosExtrasRecebidos(), "Aluno deveria ter recebido a recompensa após atingir as metas.");
    }

    @Test
    void testeCenario2_NaoDeveReceberRecompensa() {
        Aluno alunoQuaseAtivo = new Aluno();
        alunoQuaseAtivo.setTopicosCriados(4); 
        alunoQuaseAtivo.setComentariosFeitos(15); 

        RecompensaService.concederRecompensaMensal(alunoQuaseAtivo);
        
        assertEquals(0, alunoQuaseAtivo.getCursosExtrasRecebidos(), "Aluno que cumpriu apenas uma meta não deveria receber recompensa.");
    }

    @Test
    void testeCenario3_NaoDeveReceberRecompensa() {
        Aluno alunoInativo = new Aluno();
        alunoInativo.setTopicosCriados(0);
        alunoInativo.setComentariosFeitos(0); 

        RecompensaService.concederRecompensaMensal(alunoInativo);

        assertEquals(0, alunoInativo.getCursosExtrasRecebidos(), "Aluno inativo não deveria ter seu número de cursos alterado.");
    }

    @Test
    void testeCenario4_NaoDeveReceberRecompensa_TopicosOkComentariosNao() {
        //Atingiu a meta de tópicos, mas não a de comentários.
        Aluno alunoEsforcado = new Aluno();
        alunoEsforcado.setTopicosCriados(10); // >= 5 (true) 
        alunoEsforcado.setComentariosFeitos(4);  // < 5 (false) 

        RecompensaService.concederRecompensaMensal(alunoEsforcado);

        // A condição (true && false) resulta em false, então não deve receber recompensa.
        assertEquals(0, alunoEsforcado.getCursosExtrasRecebidos(), "Aluno que cumpriu apenas a meta de tópicos não deveria receber recompensa.");
    }
}