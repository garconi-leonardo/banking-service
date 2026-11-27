package br.com.alura.service.http;

import br.com.alura.domain.Agencia;
import br.com.alura.exception.AgenciaNaoAtivaOuNaoEncontradaException;
import br.com.alura.repository.AgenciaRepository;
import io.micrometer.core.instrument.MeterRegistry;
import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.NotFoundException;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class AgenciaService {

    private final AgenciaRepository agenciaRepository;
    private final MeterRegistry meterRegistry;
    private final SituacaoCadastralHttpService situacaoCadastralHttpService;

    AgenciaService(AgenciaRepository agenciaRepository,
                   MeterRegistry meterRegistry,
                   @RestClient SituacaoCadastralHttpService situacaoCadastralHttpService) {
        this.agenciaRepository = agenciaRepository;
        this.meterRegistry = meterRegistry;
        this.situacaoCadastralHttpService = situacaoCadastralHttpService;
    }

    public void cadastrar(Agencia agencia) {
        AgenciaHttp agenciaHttp = situacaoCadastralHttpService.buscarPorCnpj(agencia.getCnpj());

        if (agenciaHttp == null || agenciaHttp.getSituacaoCadastral() != SituacaoCadastral.ATIVO) {
            meterRegistry.counter("agencia_nao_adicionada_count").increment();
            Log.infof("Agência com CNPJ %s não foi cadastrada", agencia.getCnpj());
            throw new AgenciaNaoAtivaOuNaoEncontradaException(agencia.getCnpj());
        }

        agenciaRepository.persist(agencia);
        meterRegistry.counter("agencia_adicionada_count").increment();
        Log.infof("Agência com CNPJ %s cadastrada", agencia.getCnpj());
    }

    public Agencia buscarPorId(Long id) {
        return agenciaRepository.findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Agência " + id + " não encontrada"));
    }

    public void deletar(Long id) {
        if (!agenciaRepository.deleteById(id)) {
            throw new NotFoundException("Agência " + id + " não encontrada");
        }
        Log.infof("Agência %d removida", id);
    }

    public void alterar(Long id, Agencia dados) {
        Agencia agencia = buscarPorId(id);
        agencia.setNome(dados.getNome());
        agencia.setRazaoSocial(dados.getRazaoSocial());
        agencia.setCnpj(dados.getCnpj());
        Log.infof("Agência %d alterada", id);
    }
}
