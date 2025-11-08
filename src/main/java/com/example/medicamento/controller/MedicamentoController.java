package com.example.medicamento.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.medicamento.*;
import com.example.medicamento.service.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/medicamentos")
public class MedicamentoController {

	    @Autowired
	    private MedicamentoService medicamentoService;

	    
	    @GetMapping
	    public List<Medicamento> mostrar() {
	        return medicamentoService.mostrarMedicamento();
	    }

	    
	    @PostMapping
	    public List<Medicamento> agregar(@RequestBody Medicamento medicamento) {
	         medicamentoService.agregarMedicamento(medicamento);
	         return medicamentoService.mostrarMedicamento();
	    }
}
