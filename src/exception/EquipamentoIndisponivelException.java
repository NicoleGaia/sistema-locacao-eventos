package exception;

//Exceção de regra de negócio
public class EquipamentoIndisponivelException extends Exception{
    public EquipamentoIndisponivelException(String mensagem){
        super(mensagem);
    }
}
