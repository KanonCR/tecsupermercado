package com.supermercado.PruebaTecSupermercado.service;

import com.supermercado.PruebaTecSupermercado.dto.BranchDTO;

import java.util.List;

public interface IBranchService {

   List<BranchDTO> obtainBranches();
   BranchDTO createBranch(BranchDTO branchDto);
   BranchDTO updateBranch(Long id, BranchDTO branchDto);
   void removeBranch(Long id);


}//
