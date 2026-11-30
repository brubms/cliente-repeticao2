package br.com.bbsm.clienterepeticao2.infra;

import br.com.bbsm.clienterepeticao2.application.api.ClienteRequest;
import br.com.bbsm.clienterepeticao2.application.repository.ClienteRepository;
import br.com.bbsm.clienterepeticao2.domain.Cliente;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
@Log4j2
public class ClienteInfraRepository  implements ClienteRepository {

    private final ClienteSpringDataJpaRepository jpaRepository;
    public Cliente salva(Cliente cliente) {
        log.info("[incia] ClienteInfraRepository - salva ");
        Cliente salvaCliente = jpaRepository.save(cliente);
        log.info("[finaliza] ClienteInfraRepository - salva ");
        return salvaCliente;
    }
}
