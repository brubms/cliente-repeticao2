package br.com.bbsm.clienterepeticao2.infra;

import br.com.bbsm.clienterepeticao2.application.api.ClienteResponse;
import br.com.bbsm.clienterepeticao2.domain.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClienteSpringDataJpaRepository extends JpaRepository<Cliente, UUID> {
}
