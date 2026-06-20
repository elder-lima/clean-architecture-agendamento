package dev.elder.agendamento.infrastructure.presentation;

import dev.elder.agendamento.core.entities.Agendamento;
import dev.elder.agendamento.core.usecases.*;
import dev.elder.agendamento.infrastructure.dto.AgendamentoCreateRequest;
import dev.elder.agendamento.infrastructure.dto.AgendamentoResponse;
import dev.elder.agendamento.infrastructure.dto.AgendamentoUpdateRequest;
import dev.elder.agendamento.infrastructure.mapper.AgendamentoCreateMapper;

import dev.elder.agendamento.infrastructure.mapper.AgendamentoResponseMapper;
import dev.elder.agendamento.infrastructure.mapper.AgendamentoUpdateRequestMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/agendamentos")
public class AgendamentoController {

    private final AtualizarAgendamentoUseCase atualizarAgendamentoUseCase;
    private final CriarAgendamentoUseCase criarAgendamentoUseCase;
    private final BuscarAgendamentoPorIdUseCase buscarAgendamentoPorIdUseCase;
    private final CancelarAgendamentoUseCase cancelarAgendamentoUseCase;
    private final ConcluirAgendamentoUseCase concluirAgendamentoUseCase;
    private final AgendamentoCreateMapper agendamentoCreateMapper;
    private final AgendamentoResponseMapper agendamentoResponseMapper;
    private final AgendamentoUpdateRequestMapper agendamentoUpdateRequestMapper;

    public AgendamentoController(AtualizarAgendamentoUseCase atualizarAgendamentoUseCase, CriarAgendamentoUseCase criarAgendamentoUseCase, BuscarAgendamentoPorIdUseCase buscarAgendamentoPorIdUseCase, CancelarAgendamentoUseCase cancelarAgendamentoUseCase, ConcluirAgendamentoUseCase concluirAgendamentoUseCase, AgendamentoCreateMapper agendamentoCreateMapper, AgendamentoResponseMapper agendamentoResponseMapper, AgendamentoUpdateRequestMapper agendamentoUpdateRequestMapper) {
        this.atualizarAgendamentoUseCase = atualizarAgendamentoUseCase;
        this.criarAgendamentoUseCase = criarAgendamentoUseCase;
        this.buscarAgendamentoPorIdUseCase = buscarAgendamentoPorIdUseCase;
        this.cancelarAgendamentoUseCase = cancelarAgendamentoUseCase;
        this.concluirAgendamentoUseCase = concluirAgendamentoUseCase;
        this.agendamentoCreateMapper = agendamentoCreateMapper;
        this.agendamentoResponseMapper = agendamentoResponseMapper;
        this.agendamentoUpdateRequestMapper = agendamentoUpdateRequestMapper;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> criarAgendamento(@RequestBody AgendamentoCreateRequest request) {
        Agendamento criado = criarAgendamentoUseCase.execute(agendamentoCreateMapper.toEntity(request));

        Map<String, Object> response = new HashMap<>();
        response.put("mensagem", "Agendamento Criado com sucesso.");
        response.put("agendamento", agendamentoResponseMapper.toDto(criado));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AgendamentoResponse> buscarAgendamentoPorId(@PathVariable("id") Long id) {
        return ResponseEntity.ok(agendamentoResponseMapper.toDto(buscarAgendamentoPorIdUseCase.execute(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> atualizarAgendamento(@PathVariable("id") Long id, @RequestBody AgendamentoUpdateRequest request) {
        Agendamento existente = buscarAgendamentoPorIdUseCase.execute(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }

        Agendamento atualizado = atualizarAgendamentoUseCase.execute(agendamentoUpdateRequestMapper.merge(existente, request));

        Map<String, Object> response = new HashMap<>();
        response.put("mensagem", "Agendamento Atualizado com Sucesso.");
        response.put("agendamento", agendamentoResponseMapper.toDto(atualizado));
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/cancelar")
    public ResponseEntity<Map<String, Object>> cancelarAgendamento(@PathVariable Long id) {

        Agendamento agendamento = buscarAgendamentoPorIdUseCase.execute(id);
        if (agendamento == null) {
            return ResponseEntity.notFound().build();
        }

        Agendamento cancelado = cancelarAgendamentoUseCase.execute(id);
        Map<String, Object> response = new HashMap<>();

        response.put("mensagem", "Agendamento Cancelado com sucesso.");
        response.put("agendamento", agendamentoResponseMapper.toDto(cancelado));
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/concluir")
    public ResponseEntity<Map<String, Object>> concluirAgendamento(@PathVariable Long id) {
        Agendamento agendamento = buscarAgendamentoPorIdUseCase.execute(id);
        if (agendamento == null) {
            return ResponseEntity.notFound().build();
        }

        Agendamento concluido = concluirAgendamentoUseCase.execute(id);

        Map<String, Object> response = new HashMap<>();
        response.put("mensagem", "Agendamento Concluído com sucesso");
        response.put("agendamento", agendamentoResponseMapper.toDto(concluido));

        return ResponseEntity.ok(response);
    }

}
