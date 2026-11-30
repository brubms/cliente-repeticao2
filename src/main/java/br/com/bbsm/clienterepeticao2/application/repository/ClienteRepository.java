package br.com.bbsm.clienterepeticao2.application.repository;

import br.com.bbsm.clienterepeticao2.domain.Cliente;
import lombok.extern.log4j.Log4j2;


public interface ClienteRepository {

    Cliente salva(Cliente cliente);
}
