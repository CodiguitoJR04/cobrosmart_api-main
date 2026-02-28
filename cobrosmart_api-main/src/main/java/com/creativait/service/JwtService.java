package com.creativait.service;

import com.creativait.model.Usuario;

public interface JwtService {
    public String generaToken(final Usuario usuario);
    public String generaRefreshToken(final Usuario usuario);
}
