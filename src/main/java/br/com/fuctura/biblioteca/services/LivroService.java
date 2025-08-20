package br.com.fuctura.biblioteca.services;

import br.com.fuctura.biblioteca.exceptions.ObjectNotFoundException;
import br.com.fuctura.biblioteca.models.Categoria;
import br.com.fuctura.biblioteca.models.Livro;
import br.com.fuctura.biblioteca.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private CategoriaService categoriaService;

    public Livro findById(Integer id){
        Optional<Livro> livro = livroRepository.findById(id);
        if(livro.isPresent()){
            return livro.get();
        }
        throw new ObjectNotFoundException("Livro não encontrada com o id: " + id);
    }

    public List<Livro> findAll(Integer id_cat) {
        categoriaService.findById(id_cat);
        List<Livro> list = livroRepository.findByCategoriaId(id_cat);
        return list;
    }

    public Livro save(Integer idCat, Livro livro) {
        livro.setId(null); //Garantir que o livro seja nulo para criar un novo livro
        //Verifica se a categoria existe
        Categoria cat = categoriaService.findById(idCat);
        //Associa a categoria ao livro
        livro.setCategoria(cat);
        //Salva o livro
        return livroRepository.save(livro);
    }

    public Livro update(Integer id_cat,  Livro livro) {
        Livro existingLivro = findById(livro.getId());

        Categoria cat = categoriaService.findById(id_cat);

        existingLivro.setTitulo(livro.getTitulo());
        existingLivro.setAutor(livro.getAutor());
        existingLivro.setCategoria(cat);
        existingLivro.setTexto(livro.getTexto());
        existingLivro.setTamanho(livro.getTamanho());

        return livroRepository.save(existingLivro);
    }


    public void delete(Integer id) {
        findById(id);
        livroRepository.deleteById(id);
    }
}
