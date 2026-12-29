package com.devsuperior.worker.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_worker")

public class Worker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private WorkerLevel level;
    private Double baseSalary;

    @ManyToOne //Muitos para um
    @JoinColumn(name = "department_id") //: vai na classe do lado "muitos", e é a tabela dela que ganha a chave estrangeira.
    private Department department;

    //Um para muitos
    @OneToMany(mappedBy = "worker", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HourContract> contracts = new ArrayList<>();
    /*
    ANOTAÇÕES:
    mappedBy = "worker": "a ligação está no atributo worker do HourContract".
    cascade = CascadeType.ALL: salvou ou apagou o trabalhador, os contratos vão junto.
    orphanRemoval = true: tirou o contrato da lista, ele é apagado do banco.
     */

    public Worker() {
    }

    public Worker(String name, WorkerLevel level, Double baseSalary, Department department) {
        this.name = name;
        this.level = level;
        this.baseSalary = baseSalary;
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public WorkerLevel getLevel() {
        return level;
    }

    public void setLevel(WorkerLevel level) {
        this.level = level;
    }

    public Double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<HourContract> getContracts() {
        return contracts;
    }

    public void addContract(HourContract contract) {
        contracts.add(contract);
        contract.setWorker(this); //Contrato aponta para o trabalhor
    }

    public void removeContract(HourContract contract) {
        contracts.remove(contract);
        contract.setWorker(null); //Contrato nao aponta para ninguem
    }

    public double income(int year, int month) {
        double sum = baseSalary;

        for (HourContract c : contracts) {
            if (c.getDate().getYear() == year && c.getDate().getMonthValue() == month) {
                sum += c.totalValue();
            }
        }
        return sum;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Worker worker = (Worker) object;
        return Objects.equals(id, worker.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
