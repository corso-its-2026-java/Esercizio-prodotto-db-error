package com.its.prodottodberror.service;

import com.its.prodottodberror.dto.ProdottoDTO;

import java.util.List;

public interface ProdottoService {
    List<ProdottoDTO> getAll();

    ProdottoDTO insertById(ProdottoDTO prodotto);

    ProdottoDTO findById(Long id);

    ProdottoDTO deleteById(Long id);
}
