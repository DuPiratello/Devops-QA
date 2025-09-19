package com.example.pratica4;

public class Aluno {
    private int topicosCriados = 0;
    private int comentariosFeitos = 0;
    private int cursosExtrasRecebidos = 0; // Valor inicial

    // Getters e Setters...
    public int getTopicosCriados() { return topicosCriados; }
    public void setTopicosCriados(int topicosCriados) { this.topicosCriados = topicosCriados; }
    public int getComentariosFeitos() { return comentariosFeitos; }
    public void setComentariosFeitos(int comentariosFeitos) { this.comentariosFeitos = comentariosFeitos; }
    public int getCursosExtrasRecebidos() { return cursosExtrasRecebidos; }
    public void receberCursoExtra() { this.cursosExtrasRecebidos++; }
}