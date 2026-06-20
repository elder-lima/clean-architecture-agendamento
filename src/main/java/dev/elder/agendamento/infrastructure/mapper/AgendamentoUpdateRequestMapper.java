package dev.elder.agendamento.infrastructure.mapper;

import dev.elder.agendamento.core.entities.Agendamento;
import dev.elder.agendamento.core.enums.StatusAgendamento;
import dev.elder.agendamento.infrastructure.dto.AgendamentoUpdateRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AgendamentoUpdateRequestMapper {

    public AgendamentoUpdateRequest toDto(Agendamento agendamento) {
        return new AgendamentoUpdateRequest(
                agendamento.titulo(),
                agendamento.descricao(),
                agendamento.dataInicio(),
                agendamento.dataFim()
        );
    }

    public Agendamento merge(Agendamento agendamentoExistente, AgendamentoUpdateRequest request) {
        return new Agendamento(
                agendamentoExistente.id(),
                request.titulo() != null ? request.titulo() : agendamentoExistente.titulo(),
                request.descricao() != null ? request.descricao() : agendamentoExistente.descricao(),
                request.dataInicio() != null ? request.dataInicio() : agendamentoExistente.dataInicio(),
                request.dataFim() != null ? request.dataFim() : agendamentoExistente.dataFim(),
                agendamentoExistente.status(),
                agendamentoExistente.usuario(),
                agendamentoExistente.criadoEm(),
                LocalDateTime.now()
        );
    }

    public Agendamento toEntity(AgendamentoUpdateRequest agendamentoUpdateRequest) {
        return new Agendamento(
                null,
                agendamentoUpdateRequest.titulo(),
                agendamentoUpdateRequest.descricao(),
                agendamentoUpdateRequest.dataInicio(),
                agendamentoUpdateRequest.dataFim(),
                StatusAgendamento.AGENDADO,
                null,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

}
