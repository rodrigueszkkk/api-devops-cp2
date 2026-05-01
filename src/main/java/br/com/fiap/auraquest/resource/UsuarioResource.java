package br.com.fiap.auraquest.resource;

import br.com.fiap.auraquest.dao.UsuarioDao;
import br.com.fiap.auraquest.dto.UsuarioCadastroDto;
import br.com.fiap.auraquest.dto.UsuarioLoginDto;
import br.com.fiap.auraquest.dto.UsuarioResponseDto;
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
@Path("/usuarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioResource {

    @Inject
    UsuarioDao usuarioDao;

    @Inject
    ModelMapper modelMapper;
    @POST
    public Response cadastrar(@Valid UsuarioCadastroDto usuarioDto) {
        Usuario usuario = modelMapper.map(usuarioDto, Usuario.class);

        Usuario usuarioSalvo = usuarioDao.cadastrar(usuario);

        UsuarioResponseDto responseDto = modelMapper.map(usuarioSalvo, UsuarioResponseDto.class);

        URI uri = UriBuilder.fromPath("/usuarios/{id}")
                .build(responseDto.getId());
        return Response.created(uri).entity(responseDto).build();
    }

    @POST
    @Path("/login")
    public Response login(@Valid UsuarioLoginDto loginDto) {
        Usuario usuario = usuarioDao.pesquisarPorEmail(loginDto.getEmail());
        UsuarioResponseDto responseDto = modelMapper.map(usuario, UsuarioResponseDto.class);

        return Response.ok(responseDto).build();
    }


    @GET
    public Response listarTodos() {
        List<Usuario> usuarios = usuarioDao.listar();

        List<UsuarioResponseDto> dtos = usuarios.stream()
                .map(usuario -> modelMapper.map(usuario, UsuarioResponseDto.class))
                .collect(Collectors.toList());

        return Response.ok(dtos).build();
    }

    @GET
    @Path("/{id}")
    public Response pesquisarPorId(@PathParam("id") long id) {
        Usuario usuario = usuarioDao.pesquisarPorId(id);
        UsuarioResponseDto responseDto = modelMapper.map(usuario, UsuarioResponseDto.class);
        return Response.ok(responseDto).build();
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") long id, @Valid UsuarioCadastroDto usuarioDto) {
        Usuario usuarioExistente = usuarioDao.pesquisarPorId(id);

        modelMapper.map(usuarioDto, usuarioExistente);

        Usuario usuarioAtualizado = usuarioDao.atualizar(usuarioExistente);

        UsuarioResponseDto responseDto = modelMapper.map(usuarioAtualizado, UsuarioResponseDto.class);
        return Response.ok(responseDto).build();
    }

    @DELETE
    @Path("/{id}")
    public Response remover(@PathParam("id") long id) {
        usuarioDao.remover(id);
        return Response.noContent().build();
    }
}