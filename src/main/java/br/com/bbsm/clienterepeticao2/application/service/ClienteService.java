package br.com.bbsm.clienterepeticao2.application.service;

import br.com.bbsm.clienterepeticao2.application.api.ClienteRequest;
import br.com.bbsm.clienterepeticao2.application.api.ClienteResponse;

public interface ClienteService {
    ClienteResponse cadastraNovoCliente(ClienteRequest clienteRequest);
}
