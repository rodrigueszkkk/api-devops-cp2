package br.com.fiap.auraquest.resource;

import br.com.fiap.auraquest.dao.MissaoDao;
import br.com.fiap.auraquest.dto.MissaoCadastroDto;
import br.com.fiap.auraquest.dto.MissaoProgressoDto;
import br.com.fiap.auraquest.dto.MissaoResponseDto;
import br.com.fiap.auraquest.model.Missao;
import br.com.fiap.auraquest.model.Trilha;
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
@Path("/missoes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MissaoResource {

    @Inject
    MissaoDao missaoDao;

    @Inject
    ModelMapper modelMapper;

    @POST
    public Response iniciarMissao(@Valid MissaoCadastroDto missaoDto) {
        Missao missao = new Missao();


        Usuario usuarioStub = new Usuario();
        usuarioStub.setId(missaoDto.getIdUsuario());
        missao.setUsuario(usuarioStub);

        Trilha trilhaStub = new Trilha();
        trilhaStub.setId(missaoDto.getIdTrilha());
        missao.setTrilha(trilhaStub);

        Missao missaoIniciada = missaoDao.cadastrar(missao);

        MissaoResponseDto responseDto = modelMapper.map(missaoIniciada, MissaoResponseDto.class);

        URI uri = UriBuilder.fromPath("/missoes/{id}").build(responseDto.getId());
        return Response.created(uri).entity(responseDto).build();
    }

    @GET
    @Path("/usuario/{idUsuario}")
    public Response listarMissoesPorUsuario(@PathParam("idUsuario") long idUsuario) {
        List<Missao> missoes = missaoDao.listarPorUsuario(idUsuario);

        List<MissaoResponseDto> dtos = missoes.stream()
                .map(missao -> modelMapper.map(missao, MissaoResponseDto.class))
                .collect(Collectors.toList());

        return Response.ok(dtos).build();
    }


    @PUT
    @Path("/{id}/progresso")
    public Response atualizarProgresso(
            @PathParam("id") long idMissao,
            @Valid MissaoProgressoDto progressoDto) {

        Missao missaoAtualizada = missaoDao.atualizarProgresso(
                idMissao,
                progressoDto.getProgresso()
        );
        return Response.ok(progressoDto).build();
    }
}