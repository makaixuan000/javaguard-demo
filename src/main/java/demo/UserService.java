package demo;

public class UserService {
    public String getUserName(String name) {
        if(null !=name)
        return name.toUpperCase();
    }

    public int divide(int a, int b) {
        return a / b;
    }
}
