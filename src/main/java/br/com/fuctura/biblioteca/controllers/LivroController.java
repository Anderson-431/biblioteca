package br.com.fuctura.biblioteca.controllers;

import br.com.fuctura.biblioteca.dtos.LivroDto;
import br.com.fuctura.biblioteca.models.Livro;
import br.com.fuctura.biblioteca.services.LivroService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/livro")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @Autowired
    private ModelMapper modelMapper;

    @GetMapping("/{id}")
    public ResponseEntity<LivroDto> findById(@PathVariable Integer id){
        Livro livro = livroService.findById(id);
        return ResponseEntity.ok().body(modelMapper.map(livro, LivroDto.class));
    }
    @GetMapping
    public ResponseEntity<List<LivroDto>> findAll(@RequestParam(value = "categotia", defaultValue = "0") Integer id_cat){
        List<Livro> list = livroService.findAll(id_cat);
        return ResponseEntity.ok().body(list.stream().map(obj -> modelMapper.map(obj, LivroDto.class)).collect(Collectors.toList()));
    }

    @PostMapping
    public ResponseEntity<LivroDto> save(@RequestParam(value = "categotia", defaultValue = "0") Integer id_cat,
                                         @RequestBody LivroDto livroDto){
        Livro livro = livroService.save(id_cat, modelMapper.map(livroDto, Livro.class));
        return ResponseEntity.ok().body(modelMapper.map(livro, LivroDto.class));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivroDto> update(@PathVariable Integer id, @RequestBody LivroDto livroDto,
                                           @RequestParam(value = "categoria", defaultValue = "0")Integer id_cat){
        livroDto.setId(id);
        Livro livro = livroService.update(id_cat, modelMapper.map(livroDto, Livro.class));
        return ResponseEntity.ok().body(modelMapper.map(livro, LivroDto.class));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id){
        livroService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
