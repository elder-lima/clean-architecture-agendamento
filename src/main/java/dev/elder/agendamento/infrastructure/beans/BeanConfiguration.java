package dev.elder.agendamento.infrastructure.beans;

import dev.elder.agendamento.core.gateway.AgendamentoGateway;
import dev.elder.agendamento.core.usecases.*;
import dev.elder.agendamento.infrastructure.gateway.AgendamentoRepositoryGateway;
import dev.elder.agendamento.infrastructure.mapper.AgendamentoEntityMapper;
import dev.elder.agendamento.infrastructure.persistence.AgendamentoRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public CriarAgendamentoUseCase criarAgendamentoUseCase(AgendamentoGateway agendamentoGateway) {
        return new CriarAgendamentoUseCaseImpl(agendamentoGateway);
    }

    @Bean
    public BuscarAgendamentoPorIdUseCase buscarAgendamentoPorIdUseCase(AgendamentoGateway agendamentoGateway) {
        return new BuscarAgendamentoPorIdUserCaseImpl(agendamentoGateway);
    }

    @Bean
    public AtualizarAgendamentoUseCase atualizarAgendamentoUseCase(AgendamentoGateway agendamentoGateway) {
        return new AtualizarAgendamentoUseCaseImpl(agendamentoGateway);
    }

    @Bean
    public CancelarAgendamentoUseCase cancelarAgendamentoUseCase(AgendamentoGateway agendamentoGateway) {
        return new CancelarAgendamentoUseCaseImpl(agendamentoGateway);
    }

    @Bean
    public ConcluirAgendamentoUseCase concluirAgendamentoUseCase(AgendamentoGateway agendamentoGateway) {
        return new ConcluirAgendamentoUseCaseImpl(agendamentoGateway);
    }

    @Bean
    public AgendamentoGateway agendamentoGateway(AgendamentoRepository agendamentoRepository, AgendamentoEntityMapper agendamentoEntityMapper) {
        return new AgendamentoRepositoryGateway(agendamentoRepository, agendamentoEntityMapper);
    }

}
