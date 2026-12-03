package siga;

public class Emprestado implements EstadoEmprestimo {

    @Override
    public String getNome() {
        return "EMPRESTADO";
    }

    @Override
    public void restituir(Emprestimo emprestimo) {
        emprestimo.mudarPara(new Encerrado());
    }
}