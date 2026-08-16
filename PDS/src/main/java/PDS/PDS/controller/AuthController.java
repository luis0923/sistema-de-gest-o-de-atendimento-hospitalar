package PDS.PDS.controller;


import PDS.PDS.Domain.user.User;
import PDS.PDS.dto.LoginRequestDTO;
import PDS.PDS.dto.LoginResponseDTO;
import PDS.PDS.dto.RegisterRequestDTO;
import PDS.PDS.infra.security.TokenService;
import PDS.PDS.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController
{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody LoginRequestDTO body)
    {
        User user = this.userRepository.findByCpf(body.cpf()).orElseThrow(() -> new RuntimeException("Deu merda"));
        if(passwordEncoder.matches(body.password(), user.getPassword() ))
        {
            String token = this.tokenService.generateToken(user);
            return ResponseEntity.ok(new LoginResponseDTO(token));
        }
        else
        {
            System.out.println("Senha: " + body.password() + " " + user.getPassword());
            return ResponseEntity.status(401).build();
        }
    }
    @PostMapping("/register")
    public ResponseEntity register(@RequestBody RegisterRequestDTO body)
    {
        if(this.userRepository.findByCpf(body.cpf()).isPresent())
        {
            return ResponseEntity.status(409).build();
        }
        //Criar um objeto json para salvar no User

        User newUser = new User
        (
            body.cpf(),
            passwordEncoder.encode(body.password()),
            body.name(),
            body.dateOfBirth()
        );
        this.userRepository.save(newUser);

        return ResponseEntity.status(201).build();
    }



}
