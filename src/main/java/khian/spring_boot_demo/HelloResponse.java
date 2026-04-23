package khian.spring_boot_demo;

public class HelloResponse {

    private String message;
    private int status;

    public HelloResponse(String message, int status) {
        this.message = message;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }
}