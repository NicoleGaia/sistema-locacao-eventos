package exception;

//Exceção de regra de negócio
//Exceção verificada para Cliente, equipamento, locação, etc não encontadros
public class EntidadeNaoEncontradaException extends Exception{
    public EntidadeNaoEncontradaException(String mensagem){
        super(mensagem);
    }
}
