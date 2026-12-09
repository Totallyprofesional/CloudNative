package com.example.bdget.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bdget.model.ResumenCompra;
import com.example.bdget.service.ConsumidorService;

@RestController
public class ConsumidorController {

    @Autowired
    private ConsumidorService consumer;

    // Endpoint lista resumenes de compra
    @GetMapping("/resumenes")
    public List<ResumenCompra> listarResumenes() {
        return consumer.listarResumenes();
    }
}
