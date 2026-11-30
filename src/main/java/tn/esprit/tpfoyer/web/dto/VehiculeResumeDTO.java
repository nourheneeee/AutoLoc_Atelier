package tn.esprit.tpfoyer.dto;

public record VehiculeResumeDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele
) { }