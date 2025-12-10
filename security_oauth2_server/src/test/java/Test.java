import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * @author: sunj
 * @create: 2025-12-09
 **/
public class Test {
    public static void main(String[] args) {
        BCryptPasswordEncoder bp = new BCryptPasswordEncoder();
        System.out.println(bp.encode("123"));
    }
}
