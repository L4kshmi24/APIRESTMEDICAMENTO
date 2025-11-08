package com.example.medicamento.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.medicamento.*;

@Service
public class MedicamentoService {
	private List<Medicamento> medicamentos = new ArrayList<>();
    public List<Medicamento> mostrarMedicamento() {
        return medicamentos;
    }
    public Medicamento agregarMedicamento(Medicamento p) {
        medicamentos.add(p);
        return p;		    
    }

}
