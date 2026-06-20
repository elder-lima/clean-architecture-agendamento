package dev.elder.agendamento.core.usecases;

import dev.elder.agendamento.core.entities.Agendamento;

public interface BuscarAgendamentoPorIdUseCase {

    Agendamento execute(Long id);

}
