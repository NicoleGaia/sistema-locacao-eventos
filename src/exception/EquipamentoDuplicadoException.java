package exception;

//Exceção de regra de negócio
//Quando já se tem aquele id.
public class EquipamentoDuplicadoException extends Exception{
    public EquipamentoDuplicadoException(String mensagem){
        super(mensagem);
    }
}
