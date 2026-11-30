package br.com.bbsm.clienterepeticao2.application.api;

import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class ClienteResponse {

    private UUID idCliente;
}
