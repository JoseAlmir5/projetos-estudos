package com.devsuperior.worker.repositories;

import com.devsuperior.worker.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

//Padrao de mercado, para criar componentes responsaveis por: Salvar, Consultar, Atualizar e Deletar dados
public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
