package unitins.hackathon.projeto.resource;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import unitins.hackathon.projeto.dto.autenticacao.AutenticacaoDTORequest;
import unitins.hackathon.projeto.dto.autenticacao.AutenticacaoDTOResponse;
import unitins.hackathon.projeto.dto.autenticacao.CadastroDTORequest;
import unitins.hackathon.projeto.service.UsuarioService;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AutenticacaoResource {

    @Inject
    UsuarioService usuarioService; 

    @POST
    @Path("/cadastrar")
    public Response cadastrar(@Valid CadastroDTORequest dto) {
        usuarioService.cadastrar(dto); 
        return Response.status(Response.Status.CREATED).build();
    }

    @POST
    @Path("/autenticar")
    public Response autenticar(@Valid AutenticacaoDTORequest dto) {
        AutenticacaoDTOResponse resposta = usuarioService.autenticar(dto); 
        return Response.ok(resposta).build();
    }
}