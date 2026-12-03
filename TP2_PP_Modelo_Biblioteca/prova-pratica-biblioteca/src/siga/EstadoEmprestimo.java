package siga;

public interface EstadoEmprestimo {

    String getNome();

    default void emprestar(Emprestimo emprestimo) {
        throw new IllegalStateException(
                "Nao e possivel emprestar em " + getNome() + ".");
    }

    default void restituir(Emprestimo emprestimo) {
        throw new IllegalStateException(
                "Nao e possivel restituir em " + getNome() + ".");
    }

    default void anular(Emprestimo emprestimo) {
        throw new IllegalStateException(
                "Nao e possivel anular em " + getNome() + ".");
    }
} 

