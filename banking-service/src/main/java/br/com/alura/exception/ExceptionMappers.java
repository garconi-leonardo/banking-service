package br.com.alura.exception;

import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.RestResponse;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

import java.util.Map;

public class ExceptionMappers {

    @ServerExceptionMapper
    public RestResponse<Map<String, String>> agenciaInvalida(AgenciaNaoAtivaOuNaoEncontradaException ex) {
        return RestResponse.status(Response.Status.BAD_REQUEST, Map.of("mensagem", ex.getMessage()));
    }
}
