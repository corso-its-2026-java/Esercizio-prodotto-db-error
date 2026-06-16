package com.its.prodottodberror.controller;


import com.its.prodottodberror.dto.ProdottoDTO;
import com.its.prodottodberror.service.ProdottoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prodotti")
public class ProdottoController {

    @Autowired
    private ProdottoService prodottoService;

    @GetMapping("/get-all")
    public List<ProdottoDTO> getAll() {
    return prodottoService.getAll();}
    @GetMapping("/find/{id}")
    public ProdottoDTO findById(@PathVariable Long id)
    {
        return prodottoService.findById(id);
    }
    @PostMapping("/insert")
    public ProdottoDTO insertById(@RequestBody ProdottoDTO prodotto) {
        return prodottoService.insertById(prodotto);
    }
    @DeleteMapping("/delete/{id}")
    public ProdottoDTO deleteById(@PathVariable Long id) {
        return prodottoService.deleteById(id);
    }


}
