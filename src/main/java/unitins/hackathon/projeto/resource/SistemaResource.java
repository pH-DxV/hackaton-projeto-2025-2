package unitins.hackathon.projeto.resource;

import java.util.List;

import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import unitins.hackathon.projeto.dto.sistema.SistemaDTORequest;
import unitins.hackathon.projeto.dto.sistema.SistemaDTOResponse;
import unitins.hackathon.projeto.service.SistemaService;

@Path("/sistemas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("USUARIO") // Perfeito, mantém a segurança
public class SistemaResource {

    @Inject
    SistemaService sistemaService;

    // --- A CORREÇÃO ESTÁ AQUI ---
    // 3. Injete o SecurityIdentity em vez do SecurityContext
    @Inject 
    SecurityIdentity securityIdentity;

    // 4. O método auxiliar agora usa a Identidade
    private String getEmailUsuarioLogado() {
        // O método é .getPrincipal().getName()
        return securityIdentity.getPrincipal().getName();
    }
    // --- FIM DA CORREÇÃO ---

    @POST
    @Path("/cadastrar")
    public Response cadastrar(@Valid SistemaDTORequest dto) {
        String email = getEmailUsuarioLogado();
        SistemaDTOResponse resposta = sistemaService.cadastrar(dto, email);
        return Response.status(Response.Status.CREATED).entity(resposta).build();
    }

    @GET
    @Path("/meus-sistemas")
    public Response listarMeusSistemas() {
        String email = getEmailUsuarioLogado();
        List<SistemaDTOResponse> lista = sistemaService.listarPorUsuario(email);
        return Response.ok(lista).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarSistemaPorId(@PathParam("id") Long idSistema) {
        String email = getEmailUsuarioLogado();
        SistemaDTOResponse sistema = sistemaService.buscarPorId(idSistema, email);
        return Response.ok(sistema).build();
    }
}