package br.com.alura.controller;

import br.com.alura.domain.Agencia;
import br.com.alura.service.http.AgenciaService;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import org.jboss.resteasy.reactive.RestResponse;

@Path("/agencias")
public class AgenciaController {

    private final AgenciaService agenciaService;

    AgenciaController(AgenciaService agenciaService) {
        this.agenciaService = agenciaService;
    }

    @POST
    @Transactional
    public RestResponse<Void> cadastrar(Agencia agencia, @Context UriInfo uriInfo) {
        agenciaService.cadastrar(agencia);
        return RestResponse.created(uriInfo.getAbsolutePathBuilder().path(String.valueOf(agencia.getId())).build());
    }

    @GET
    @Path("{id}")
    public RestResponse<Agencia> buscarPorId(Long id) {
        return RestResponse.ok(agenciaService.buscarPorId(id));
    }

    @PUT
    @Path("{id}")
    @Transactional
    public RestResponse<Void> alterar(Long id, Agencia agencia) {
        agenciaService.alterar(id, agencia);
        return RestResponse.noContent();
    }

    @DELETE
    @Path("{id}")
    @Transactional
    public RestResponse<Void> deletar(Long id) {
        agenciaService.deletar(id);
        return RestResponse.noContent();
    }
}
