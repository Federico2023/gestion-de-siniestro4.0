package com.backend_turnos.backend_turnos.controllers;

import com.backend_turnos.backend_turnos.model.dtos.SiniestroDTO;
import com.backend_turnos.backend_turnos.services.interfaces.ClaimService;

import java.util.List;

@RestController
@RequestMapping("/api/siniestros")
@RequiredArgsConstructor
public class ClaimController {

    // no se usa mas anotacion autowired --> se inyecta por constructor
    // @RequiredAllArgs
    private final ClaimService claimService;

    @GetMapping
    // 2 cosas: 1) voy a traer todos los siniestros de una persona encargada de
    // gestionar esos siniestros
    // 2) Cuantos de esos siniestros voy a traer (limit)
    public List<SiniestroDTO> all() { return this.claimService.listar(); }

    @GetMapping("/{codigo}")
    public SiniestroDTO get(@PathVariable Long codigo) {
        return service.obtener(codigo);
    }

    @PostMapping
    public SiniestroDTO create(@RequestBody SiniestroDTO dto) {
        return service.crear(dto);
    }

    @PutMapping("/{codigo}")
    public SiniestroDTO update(@PathVariable Long codigo, @RequestBody SiniestroDTO dto) {
        return service.actualizar(codigo, dto);
    }

    @DeleteMapping("/{codigo}")
    public void delete(@PathVariable Long codigo) {
        service.eliminar(codigo);
    }

    @GetMapping("/estado/{estado}")
    // el username de la persona (o gestor)que se logueo al sistema
    public List<SiniestroDTO> byEstado(@PathVariable EstadoEnum estado) {

        //byState
        return this.claimService.getByState(estado);
    }


}