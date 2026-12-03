package siga;

public class Reservado implements EstadoEmprestimo {

    @Override
    public String getNome() {
        return "RESERVADO";
    }

    @Override
    public void emprestar(Emprestimo emprestimo) {
        emprestimo.mudarPara(new Emprestado());
    }

    @Override
    public void anular(Emprestimo emprestimo) {
        emprestimo.mudarPara(new Encerrado());
    }
}