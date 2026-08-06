package Model.Excepitions;

public class DomainExcepition extends RuntimeException {
     private static final long serialVersionUID = 1L;

    public DomainExcepition(String message) {
        super(message);
    }


}
