package block9.HomeworkBlok9;

public class Result<T> {

    private T value;
    private String message;

    public Result(T value, String message) {
        this.value = value;
        this.message = message;
    }

    public T getValue() {
        return value;
    }

    public String getMessage() {
        return message;
    }

    public static <T> Result<T> ok(T value) {
        return new Result<>(value, "OK");
    }
}
