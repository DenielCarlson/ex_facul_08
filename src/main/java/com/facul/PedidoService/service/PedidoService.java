package com.facul.PedidoService.service;


import com.facul.PedidoService.model.Pedido;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class PedidoService {


    private final MeterRegistry registry;
    private final Counter pedidosCriadosCounter;
    private final Timer processamentoTimer;
    private final AtomicLong idGenerator = new AtomicLong(1);


    private final List<Pedido> memoria = new ArrayList<>();


    public PedidoService(MeterRegistry registry) {
        this.registry = registry;
        this.pedidosCriadosCounter = registry.counter("pedidos_criados_total");
        this.processamentoTimer = registry.timer("pedidos_processamento_duration");
    }


    public Pedido criarPedido(Pedido p) {
        return processamentoTimer.record(() -> {
            long id = idGenerator.getAndIncrement();
            p.setId(id);
            p.setCriadoEm(java.time.Instant.now());
            memoria.add(p);
            pedidosCriadosCounter.increment();
            registry.summary("pedidos_valor").record(p.getValor().doubleValue());
            return p;
        });
    }


    public List<Pedido> listar() {
        return memoria;
    }
}