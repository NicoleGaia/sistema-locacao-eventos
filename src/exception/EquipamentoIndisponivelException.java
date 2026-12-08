package exception;

//Exceção de regra de negócio
//Qnd equipamento está indisponível
public class EquipamentoIndisponivelException extends Exception{
    public EquipamentoIndisponivelException(String mensagem){
        super(mensagem);
    }
}
