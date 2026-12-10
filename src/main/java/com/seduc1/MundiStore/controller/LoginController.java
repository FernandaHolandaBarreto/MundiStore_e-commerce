package com.seduc1.MundiStore.controller;

import com.seduc1.MundiStore.entities.Login;
import com.seduc1.MundiStore.entities.MundiStore;
import com.seduc1.MundiStore.repositories.LoginRepository;
import com.seduc1.MundiStore.repositories.MundiStoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/login")
public class LoginController {

    @Autowired
    private LoginRepository repository;

    @GetMapping
    public List<Login> mostrar() {
        return repository.findAll();
    }

    @PostMapping
    public Login criar(@RequestBody Login login) {
        return repository.save(login);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable int id) {
        repository.deleteById(id);
        return "Deletado com sucesso!";
    }

}
