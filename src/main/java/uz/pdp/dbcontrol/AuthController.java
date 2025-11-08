package uz.pdp.dbcontrol;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    public ResponseEntity<?> login(String username, String password) {
//        return null
        return null;
    }
}
