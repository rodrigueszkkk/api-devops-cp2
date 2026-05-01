package br.com.fiap.auraquest.resource;

import br.com.fiap.auraquest.dao.QuestionarioDao;
import br.com.fiap.auraquest.dto.PerguntaResponseDto;
import br.com.fiap.auraquest.dto.RespostaCadastroDto;
import br.com.fiap.auraquest.model.Pergunta;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
@Path("/questionario")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class QuestionarioResource {

    @Inject
    QuestionarioDao questionarioDao;

    @Inject
    ModelMapper modelMapper;

    @GET
    public Response carregarPerguntas() {
        List<Pergunta> perguntas = questionarioDao.listarPerguntasComOpcoes();

        List<PerguntaResponseDto> dtos = perguntas.stream()
                .map(pergunta -> modelMapper.map(pergunta, PerguntaResponseDto.class))
                .collect(Collectors.toList());

        return Response.ok(dtos).build();
    }

    @POST
    @Path("/respostas")
    public Response salvarRespostas(@Valid RespostaCadastroDto respostaDto) {

        questionarioDao.salvarRespostas(
                respostaDto.getIdUsuario(),
                respostaDto.getIdsOpcoes()
        );
        return Response.status(Response.Status.CREATED).build();
    }
}