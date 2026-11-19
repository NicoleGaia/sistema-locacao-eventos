package exception;

//Exceção de regra de negócio
public class EquipamentoDuplicadoException extends Exception{
    public EquipamentoDuplicadoException(String mensagem){
        super(mensagem);
    }
}
