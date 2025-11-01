package br.edu.ifs.milhas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import br.edu.ifs.milhas.entity.Program;
import br.edu.ifs.milhas.repository.ProgramRepository;
import java.util.List;

@RestController
@RequestMapping("/api/programs")
public class ProgramController {

    @Autowired
    private ProgramRepository programRepository;

    @GetMapping
    public List<Program> all() {
        return programRepository.findAll();
    }

    @PostMapping
    public Program create(@RequestBody Program p) {
        return programRepository.save(p);
    }
}
