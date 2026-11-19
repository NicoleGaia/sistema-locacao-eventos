package exception;

//Exceção de regra de negócio
public class EntidadeNaoEncontradaException extends Exception{
    public EntidadeNaoEncontradaException(String mensagem){
        super(mensagem);
    }
}
