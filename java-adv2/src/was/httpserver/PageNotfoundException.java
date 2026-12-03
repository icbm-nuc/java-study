package was.httpserver;

public class PageNotfoundException extends RuntimeException {
    public PageNotfoundException(String message) {
        super(message);
    }
}
