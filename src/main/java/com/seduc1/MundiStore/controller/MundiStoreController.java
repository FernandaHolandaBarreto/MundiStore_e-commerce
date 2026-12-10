package com.seduc1.MundiStore.controller;

import com.seduc1.MundiStore.entities.MundiStore;
import com.seduc1.MundiStore.repositories.MundiStoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/mundistore")
public class MundiStoreController {

    @Autowired
    private MundiStoreRepository repository;

    @GetMapping
    public List<MundiStore> mostrar() {
        return repository.findAll();
    }

    @PostMapping
    public MundiStore criar(@RequestBody MundiStore mundistore) {
        return repository.save(mundistore);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable int id) {
        repository.deleteById(id);
        return "Deletado com sucesso!";
    }


}
