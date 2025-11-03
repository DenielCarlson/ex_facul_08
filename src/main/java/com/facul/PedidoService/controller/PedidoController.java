package com.facul.PedidoService.controller;

import com.facul.PedidoService.model.Pedido;
import com.facul.PedidoService.service.PedidoService;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/pedidos")
public class PedidoController {


    private final PedidoService service;


    public PedidoController(PedidoService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<Pedido> criar(@RequestBody Pedido pedido) {
        MDC.put("usuario", pedido.getUsuario());
        Pedido criado = service.criarPedido(pedido);
        MDC.clear();
        return ResponseEntity.ok(criado);
    }


    @GetMapping
    public ResponseEntity<List<Pedido>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}