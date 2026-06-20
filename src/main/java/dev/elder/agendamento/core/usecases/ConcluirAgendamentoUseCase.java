package dev.elder.agendamento.core.usecases;

import dev.elder.agendamento.core.entities.Agendamento;

public interface ConcluirAgendamentoUseCase {

    Agendamento execute(Long id);

}
