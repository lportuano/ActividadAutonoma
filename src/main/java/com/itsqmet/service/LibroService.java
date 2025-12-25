package com.itsqmet.service;

import com.itsqmet.entity.Libro;
import com.itsqmet.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    //Leer
    public List<Libro> mostrarLibro(){
        return libroRepository.findAll();
    }

    //buscar por ID
    public Optional<Libro> buscarLibroById(Long id){
        return libroRepository.findById(id);
    }

    //Buscar por titulo
    public List<Libro> buscarLibroPorTitulo(String buscarLibro){
        if(buscarLibro == null || buscarLibro.isEmpty()){
            return libroRepository.findAll();
        }else{
            return libroRepository.findByTituloContainingIgnoreCase(buscarLibro);
        }
    }

    //Guardar Producto
    public Libro guardarLibro (Libro libro){
        libroRepository.save(libro);
        return libro;
    }

    //Actualizar Producto
    public Libro actualizarLibro(Long id, Libro libro){
        Libro libroExistente = buscarLibroById(id)
                .orElseThrow(()->new RuntimeException("Libro no existe"));
        libroExistente.setTitulo(libro.getTitulo());
        libroExistente.setDescripcion(libro.getDescripcion());
        libroExistente.setIsbn(libro.getIsbn());
        libroExistente.setStock(libro.getStock());
        return libroRepository.save(libroExistente);
    }

    //Eliminar Producto
    public void eliminarLibro(Long id){
        Libro libro = buscarLibroById(id)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Libro no existe"
                ));
        libroRepository.delete(libro);
    }
}
