package dev.elder.agendamento.core.usecases;

import dev.elder.agendamento.core.entities.Agendamento;
import dev.elder.agendamento.core.gateway.AgendamentoGateway;

public class ConcluirAgendamentoUseCaseImpl implements ConcluirAgendamentoUseCase {

    private final AgendamentoGateway agendamentoGateway;

    public ConcluirAgendamentoUseCaseImpl(AgendamentoGateway agendamentoGateway) {
        this.agendamentoGateway = agendamentoGateway;
    }

    @Override
    public Agendamento execute(Long id) {

        var agendamento = agendamentoGateway.buscarAgendamentoPorId(id);
        if (agendamento == null) {
            throw new IllegalArgumentException("Agendamento não Encontrado. Id: "+id);
        }

        return agendamentoGateway.concluirAgendamento(id);
    }
}
