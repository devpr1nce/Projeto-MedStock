package model.exceptions;

// Herdando de RuntimeException, o compilador não te obriga a tratar com try-catch em todo lugar,
// deixando o código mais limpo para regras de negócio.
public class EstoqueException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public EstoqueException(String msg) {
        super(msg);
    }
}