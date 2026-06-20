package dev.elder.agendamento.infrastructure.gateway;

import dev.elder.agendamento.core.entities.Agendamento;
import dev.elder.agendamento.core.enums.StatusAgendamento;
import dev.elder.agendamento.core.gateway.AgendamentoGateway;
import dev.elder.agendamento.infrastructure.mapper.AgendamentoEntityMapper;
import dev.elder.agendamento.infrastructure.persistence.AgendamentoEntity;
import dev.elder.agendamento.infrastructure.persistence.AgendamentoRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AgendamentoRepositoryGateway implements AgendamentoGateway {

    private final AgendamentoRepository repository;
    private final AgendamentoEntityMapper entityMapper;

    public AgendamentoRepositoryGateway(AgendamentoRepository repository, AgendamentoEntityMapper entityMapper) {
        this.repository = repository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Agendamento criarAgendamento(Agendamento agendamento) {

        validarIntervalo(agendamento.dataInicio(), agendamento.dataFim());

        AgendamentoEntity agendamentoEntity = repository.save(entityMapper.toEntity(agendamento));

        return entityMapper.toDomain(agendamentoEntity);
    }

    @Override
    public Agendamento buscarAgendamentoPorId(Long id) {
        return repository.findById(id).map(agendamento -> entityMapper.toDomain(agendamento)).orElse(null);
    }

    @Override
    public Agendamento atualizarAgendamento(Agendamento agendamento) {
        return entityMapper.toDomain(repository.save(entityMapper.toEntity(agendamento)));
    }

    @Override
    public Agendamento cancelarAgendamento(Long id) {
        var agendamentoExistente = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Agendamento não Encontrado."));
        agendamentoExistente.setStatus(StatusAgendamento.CANCELADO);
        agendamentoExistente.setAtualizadoEm(LocalDateTime.now());
        return entityMapper.toDomain(repository.save(agendamentoExistente));
    }

    @Override
    public Agendamento concluirAgendamento(Long id) {

        var agendamentoExistente = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Agendamento não Encontrado"));

        agendamentoExistente.setStatus(StatusAgendamento.CONCLUIDO);
        agendamentoExistente.setAtualizadoEm(LocalDateTime.now());

        return entityMapper.toDomain(repository.save(agendamentoExistente));
    }

    private void validarIntervalo(LocalDateTime inicio, LocalDateTime fim) {
        if (inicio == null || fim == null || !inicio.isBefore(fim) || inicio.isEqual(fim)) {
            throw new IllegalArgumentException("Intervalo Inválido");
        }
    }

}
