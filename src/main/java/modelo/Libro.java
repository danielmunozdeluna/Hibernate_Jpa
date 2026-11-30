package modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Libro")
@Getter
@Setter
@NoArgsConstructor
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_libro;

    @Column(name = "titulo", nullable = false, length = 45)
    private String titulo;

    @Column(name = "anio_publicacion")
    private Integer anio_publicacion;

    @Column(name = "num_paginas", nullable = false)
    private Integer num_paginas;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "f_id_autor", foreignKey = @ForeignKey(name = "FK_libro_autor"))
    private Autor autor;

    @ManyToMany
    @JoinTable(
            name = "Categoria_Libro",
            joinColumns = @JoinColumn(name = "id_libro", foreignKey = @ForeignKey(name = "FK_id_libro")),
            inverseJoinColumns = @JoinColumn(name = "id_categoria", foreignKey = @ForeignKey(name = "FK_id_categoria"))
    )
    private List<Categoria> categorias = new ArrayList<>();

    public Libro(Integer num_paginas, Autor autor, String titulo, Integer anio_publicacion) {
        this.num_paginas = num_paginas;
        this.autor = autor;
        this.titulo = titulo;
        this.anio_publicacion = anio_publicacion;
    }

    @Override
    public String toString() {
        return "ID: " + id_libro + " | TITULO: " + titulo + " | PAGINAS: " + num_paginas + " | AÑO: " + anio_publicacion;
    }
}