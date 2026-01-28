package br.com.alexandrecamposcastro.inventory.repository;

import br.com.alexandrecamposcastro.inventory.model.HardwareEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HardwareRepository extends JpaRepository<HardwareEntity, Long> {
}