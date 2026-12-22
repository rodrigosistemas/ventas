package com.supermercado.sistema_ventas.service.auth;

import com.supermercado.sistema_ventas.config.jwt.JwtService;
import com.supermercado.sistema_ventas.dto.request.LoginRequestDTO;
import com.supermercado.sistema_ventas.dto.request.RegisterRequestDTO;
import com.supermercado.sistema_ventas.dto.response.LoginResponseDTO;
import com.supermercado.sistema_ventas.dto.response.RegisterResponseDTO;
import com.supermercado.sistema_ventas.enums.Rol;
import com.supermercado.sistema_ventas.model.entities.Usuario;
import com.supermercado.sistema_ventas.model.repository.IUsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {

    // 1. Orquesta el proceso de autenticación
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final IUsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public RegisterResponseDTO register(RegisterRequestDTO request) {
        if (usuarioRepository.existsByNombreUsuario(request.getNombreUsuario())) {
            throw new IllegalArgumentException("El nombre de usuario ya existe");
        }

        Usuario usuario = new Usuario();
        usuario.setNombreUsuario(request.getNombreUsuario());
        usuario.setContrasena(passwordEncoder.encode(request.getContrasena()));
        usuario.setRol(Rol.USER); // el rol lo fija el servidor, nunca el cliente
        usuarioRepository.save(usuario);

        return new RegisterResponseDTO(jwtService.generateAccessToken(usuario.getUsername()));
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {
        // Lanza BadCredentialsException si el usuario o la contraseña fallan
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getNombreUsuario(), request.getContrasena()));

        return new LoginResponseDTO(jwtService.generateAccessToken(request.getNombreUsuario()));
    }

}
