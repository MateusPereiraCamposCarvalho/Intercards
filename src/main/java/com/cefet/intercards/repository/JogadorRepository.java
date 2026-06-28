package com.cefet.intercards.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cefet.intercards.entity.Jogador;

public interface JogadorRepository extends JpaRepository<Jogador, Long>{
	
	boolean existsByNumeroAndEquipeId(Integer numero, Long equipeId);

	boolean existsByNumeroAndEquipeIdAndIdNot(Integer numero, Long equipeId, Long id);

	long countByEquipeId(Long equipeId);
}
