package tn.esprit.gestion_foyer.Entities;

import jakarta.persistence.Entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import java.util.Set;
import java.io.Serializable;
@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Bloc implements Serializable {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long idBloc;
   private String nomBloc;
   private Long capaciteBloc;

   @ManyToOne(fetch = FetchType.EAGER)
   private Foyer foyer;

   @JsonIgnore
   @OneToMany(mappedBy = "bloc", fetch = FetchType.EAGER, cascade = jakarta.persistence.CascadeType.ALL)
   private Set<Chambre> chambres;

}
