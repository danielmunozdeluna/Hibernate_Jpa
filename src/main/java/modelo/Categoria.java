package modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Categoria")
@Getter
@Setter
@NoArgsConstructor
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_categoria;

    @Column(name = "tipo", nullable = false, unique = true, length = 45)
    private String tipo;

    @ManyToMany(mappedBy = "categorias")
    private List<Libro> libros = new ArrayList<>();

    public Categoria(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Categoria{id=" + id_categoria + ", tipo='" + tipo + "'}";
    }
}