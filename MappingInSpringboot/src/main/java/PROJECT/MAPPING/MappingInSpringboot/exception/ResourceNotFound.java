package PROJECT.MAPPING.MappingInSpringboot.exception;

public class ResourceNotFound extends RuntimeException{
    public ResourceNotFound(String message){
        super(message);
    }
}
