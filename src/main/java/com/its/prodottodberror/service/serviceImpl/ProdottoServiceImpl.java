package com.its.prodottodberror.service.serviceImpl;

import com.its.prodottodberror.dto.ProdottoDTO;
import com.its.prodottodberror.entity.Prodotto;
import com.its.prodottodberror.repository.ProdottoRepository;
import com.its.prodottodberror.service.ProdottoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProdottoServiceImpl implements ProdottoService {
    @Autowired
    private ProdottoRepository prodottoRepository;
    @Override
    public List<ProdottoDTO> getAll() {

        List<Prodotto> prodotti = prodottoRepository.findAll();
        List<ProdottoDTO> result = new ArrayList<>();

        if (prodotti == null || prodotti.isEmpty()) {
            return result;
        }

        for (Prodotto prodotto : prodotti) {
            ProdottoDTO dto = new ProdottoDTO();
            dto.setId(prodotto.getId());
            dto.setNome(prodotto.getNome());
            dto.setPrezzo(prodotto.getPrezzo());

            result.add(dto);
        }

        return result;
    }
    @Override
    public ProdottoDTO findById(Long id) {
        Optional<Prodotto> prodottoOptional = prodottoRepository.findById(id);

        if (prodottoOptional.isPresent()) {
            Prodotto prodotto = prodottoOptional.get();

            ProdottoDTO dto = new ProdottoDTO();
            dto.setId(prodotto.getId());
            dto.setNome(prodotto.getNome());
            dto.setPrezzo(prodotto.getPrezzo());
            return dto;
        }
        return null;
    }



    @Override
    public ProdottoDTO insertById(ProdottoDTO dto) {

        Prodotto prodotto = new Prodotto();
        prodotto.setNome(dto.getNome());
        prodotto.setPrezzo(dto.getPrezzo());

        Prodotto salvato = prodottoRepository.save(prodotto);

        ProdottoDTO risultato = new ProdottoDTO();
        risultato.setId(salvato.getId());
        risultato.setNome(salvato.getNome());
        risultato.setPrezzo(salvato.getPrezzo());

        return risultato;
    }

    @Override
    public ProdottoDTO deleteById(Long id) {

        Optional<Prodotto> prodottoOpt = prodottoRepository.findById(id);

        if (prodottoOpt.isPresent()) {

            Prodotto prodotto = prodottoOpt.get();

            ProdottoDTO dto = new ProdottoDTO();
            dto.setId(prodotto.getId());
            dto.setNome(prodotto.getNome());
            dto.setPrezzo(prodotto.getPrezzo());

            prodottoRepository.deleteById(id);

            return dto;
        }

        return null;
    }



}
