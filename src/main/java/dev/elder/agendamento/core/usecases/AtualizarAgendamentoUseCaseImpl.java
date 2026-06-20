package dev.elder.agendamento.core.usecases;

import dev.elder.agendamento.core.entities.Agendamento;
import dev.elder.agendamento.core.gateway.AgendamentoGateway;

import java.time.LocalDateTime;

public class AtualizarAgendamentoUseCaseImpl implements AtualizarAgendamentoUseCase{

    private final AgendamentoGateway agendamentoGateway;

    public AtualizarAgendamentoUseCaseImpl(AgendamentoGateway agendamentoGateway) {
        this.agendamentoGateway = agendamentoGateway;
    }

    @Override
    public Agendamento execute(Agendamento agendamento) {

        var existente = agendamentoGateway.buscarAgendamentoPorId(agendamento.id());

        if (existente == null) {
            throw new IllegalArgumentException("Agendamento não Encontrado. Id:"+agendamento.id());
        }

        return agendamentoGateway.atualizarAgendamento(
                new Agendamento(
                        existente.id(),
                        agendamento.titulo(),
                        agendamento.descricao(),
                        agendamento.dataInicio(),
                        agendamento.dataFim(),
                        existente.status(),
                        existente.usuario(),
                        existente.criadoEm(),
                        LocalDateTime.now()
                )
        );
    }
}
