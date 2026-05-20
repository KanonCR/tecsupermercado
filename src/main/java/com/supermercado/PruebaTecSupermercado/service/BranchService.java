package com.supermercado.PruebaTecSupermercado.service;

import com.supermercado.PruebaTecSupermercado.dto.BranchDTO;
import com.supermercado.PruebaTecSupermercado.exception.NotFoundException;
import com.supermercado.PruebaTecSupermercado.mapper.Mapper;
import com.supermercado.PruebaTecSupermercado.model.Branch;
import com.supermercado.PruebaTecSupermercado.repository.BranchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranchService implements IBranchService {

    @Autowired //inyección de dependencias
    private BranchRepository branchRepository;

    @Override
    public List<BranchDTO> obtainBranches() {
        return branchRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    @Override
    public BranchDTO createBranch(BranchDTO branchDto) {
        Branch branch = Branch.builder()
                .name(branchDto.getName())
                .address(branchDto.getAddress())
                .build();

        return Mapper.toDTO(branchRepository.save(branch));
    }

    @Override
    public BranchDTO updateBranch(Long id, BranchDTO branchDto) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));

        branch.setName(branchDto.getName());
        branch.setAddress(branchDto.getAddress());

        return Mapper.toDTO(branchRepository.save(branch));
    }

    @Override
    public void removeBranch(Long id) {

        if (!branchRepository.existsById(id))
            throw new NotFoundException("Sucursal no encontrada");

        branchRepository.deleteById(id);

    }
}
