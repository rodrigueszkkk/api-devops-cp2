package br.com.fiap.auraquest.resource;

import br.com.fiap.auraquest.dao.DiarioDao;
import br.com.fiap.auraquest.dto.DiarioCadastroDto;
import br.com.fiap.auraquest.dto.DiarioResponseDto;
import br.com.fiap.auraquest.model.DiarioBemEstar;
import br.com.fiap.auraquest.model.Usuario;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;
import org.modelmapper.ModelMapper;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
@Path("/diarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DiarioResource {

    @Inject
    DiarioDao diarioDao;

    @Inject
    ModelMapper modelMapper;

    @POST
    public Response cadastrarDiario(@Valid DiarioCadastroDto diarioDto) {

        if (diarioDao.usuarioJaPostouHoje(diarioDto.getIdUsuario())) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("{\"error\": \"Diário já preenchido hoje.\"}")
                    .build();
        }

        DiarioBemEstar diario = new DiarioBemEstar();

        Usuario usuarioStub = new Usuario();
        usuarioStub.setId(diarioDto.getIdUsuario());

        diario.setUsuario(usuarioStub);
        diario.setSentimento(diarioDto.getSentimento());
        diario.setFeedback(diarioDto.getFeedback());

        DiarioBemEstar diarioSalvo = diarioDao.cadastrar(diario);
        DiarioResponseDto responseDto = modelMapper.map(diarioSalvo, DiarioResponseDto.class);

        URI uri = UriBuilder.fromPath("/diarios/{id}").build(responseDto.getId());
        return Response.created(uri).entity(responseDto).build();
    }

    @GET
    @Path("/usuario/{idUsuario}")
    public Response listarDiariosPorUsuario(@PathParam("idUsuario") long idUsuario) {
        List<DiarioBemEstar> diarios = diarioDao.listarPorUsuario(idUsuario);

        List<DiarioResponseDto> dtos = diarios.stream()
                .map(diario -> modelMapper.map(diario, DiarioResponseDto.class))
                .collect(Collectors.toList());

        return Response.ok(dtos).build();
    }
}