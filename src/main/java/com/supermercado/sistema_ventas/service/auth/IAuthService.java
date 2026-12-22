package com.supermercado.sistema_ventas.service.auth;

import com.supermercado.sistema_ventas.dto.request.LoginRequestDTO;
import com.supermercado.sistema_ventas.dto.request.RegisterRequestDTO;
import com.supermercado.sistema_ventas.dto.response.LoginResponseDTO;
import com.supermercado.sistema_ventas.dto.response.RegisterResponseDTO;

public interface IAuthService {

    RegisterResponseDTO register(RegisterRequestDTO request);

    LoginResponseDTO login(LoginRequestDTO request);

}
