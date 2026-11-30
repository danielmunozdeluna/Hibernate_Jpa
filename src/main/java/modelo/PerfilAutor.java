package modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "PerfilAutor")
@Getter
@Setter
@NoArgsConstructor
public class PerfilAutor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_perfil;

    @Column(name = "biografia", length = 45)
    private String biografia;

    @OneToOne
    @JoinColumn(
            name = "f_id_autor",
            referencedColumnName = "id_autor",
            nullable = false,
            unique = true,
            foreignKey = @ForeignKey(name = "FK_perfil_autor")
    )
    private Autor autor;

    public PerfilAutor(String biografia) {
        this.biografia = biografia;
    }

    @Override
    public String toString() {
        return "PerfilAutor{id=" + id_perfil + ", biografia='" + biografia + "'}";
    }
}