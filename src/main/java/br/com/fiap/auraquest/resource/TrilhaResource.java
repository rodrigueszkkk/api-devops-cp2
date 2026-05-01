package br.com.fiap.auraquest.resource;

import br.com.fiap.auraquest.dao.TrilhaDao;
import br.com.fiap.auraquest.dto.TrilhaResponseDto;
import br.com.fiap.auraquest.model.Trilha;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
@Path("/trilhas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TrilhaResource {

    @Inject
    TrilhaDao trilhaDao;

    @Inject
    ModelMapper modelMapper;

    @GET // GET /trilhas: Usado para "Recomendações de Trilhas"
    public Response listarTodas() {
        List<Trilha> trilhas = trilhaDao.listar();
        List<TrilhaResponseDto> dtos = trilhas.stream()
                .map(trilha -> modelMapper.map(trilha, TrilhaResponseDto.class))
                .collect(Collectors.toList());
        return Response.ok(dtos).build();
    }

    @GET
    @Path("/{id}")
    public Response pesquisarPorId(@PathParam("id") long id) {
        Trilha trilha = trilhaDao.pesquisarPorId(id);
        TrilhaResponseDto responseDto = modelMapper.map(trilha, TrilhaResponseDto.class);
        return Response.ok(responseDto).build();
    }

    @GET
    @Path("/recomendadas/{idUsuario}")
    public Response listarRecomendadas(@PathParam("idUsuario") long idUsuario) {

        List<Trilha> trilhas = trilhaDao.listarRecomendadasPorUsuario(idUsuario);

        List<TrilhaResponseDto> dtos = trilhas.stream()
                .map(trilha -> modelMapper.map(trilha, TrilhaResponseDto.class))
                .collect(Collectors.toList());

        return Response.ok(dtos).build();
    }
}