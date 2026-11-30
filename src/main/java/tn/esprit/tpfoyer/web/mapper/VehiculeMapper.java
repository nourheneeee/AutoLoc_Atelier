package tn.esprit.tpfoyer.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.tpfoyer.domain.Equipement;
import tn.esprit.tpfoyer.domain.Vehicule;
import tn.esprit.tpfoyer.dto.VehiculeRequestDTO;
import tn.esprit.tpfoyer.dto.VehiculeResponseDTO;
import tn.esprit.tpfoyer.dto.VehiculeResumeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(source = "agence.nom", target = "agenceNom")
    @Mapping(source = "equipements", target = "equipements")
    VehiculeResponseDTO toDto(Vehicule vehicule);

    VehiculeResumeDTO toResumeDto(Vehicule vehicule);

    List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO dto);

    default String toLibelle(Equipement equipement) {
        return equipement.getLibelle();
    }
}