package dev.elder.agendamento.infrastructure.mapper;

import dev.elder.agendamento.core.entities.Agendamento;
import dev.elder.agendamento.core.enums.StatusAgendamento;
import dev.elder.agendamento.infrastructure.dto.AgendamentoCreateRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AgendamentoCreateMapper {

    public AgendamentoCreateRequest toDto(Agendamento agendamento) {
        return new AgendamentoCreateRequest(
                agendamento.titulo(),
                agendamento.descricao(),
                agendamento.dataInicio(),
                agendamento.dataFim(),
                agendamento.usuario()
        );
    }

    public Agendamento toEntity(AgendamentoCreateRequest dto) {
        return new Agendamento(
                null,
                dto.titulo(),
                dto.descricao(),
                dto.dataInicio(),
                dto.dataFim(),
                StatusAgendamento.AGENDADO,
                dto.usuario(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }



}
