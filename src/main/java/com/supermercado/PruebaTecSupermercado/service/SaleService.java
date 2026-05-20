package com.supermercado.PruebaTecSupermercado.service;

import com.supermercado.PruebaTecSupermercado.dto.SaleDetailDTO;
import com.supermercado.PruebaTecSupermercado.dto.SaleDTO;

import com.supermercado.PruebaTecSupermercado.exception.NotFoundException;
import com.supermercado.PruebaTecSupermercado.mapper.Mapper;
import com.supermercado.PruebaTecSupermercado.model.SaleDetail;
import com.supermercado.PruebaTecSupermercado.model.Product;
import com.supermercado.PruebaTecSupermercado.model.Branch;
import com.supermercado.PruebaTecSupermercado.model.Sale;
import com.supermercado.PruebaTecSupermercado.repository.ProductRepository;
import com.supermercado.PruebaTecSupermercado.repository.BranchRepository;
import com.supermercado.PruebaTecSupermercado.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SaleService implements ISaleService {

    @Autowired
    private SaleRepository saleRepo;
    @Autowired
    private ProductRepository productRepo;
    @Autowired
    private BranchRepository branchRepo;

    @Override
    public List<SaleDTO> obtainSales() {
        List<Sale> sales = saleRepo.findAll();
        List<SaleDTO> salesDto = new ArrayList<>();

        SaleDTO dto;
        for (Sale v : sales) {
            dto = Mapper.toDTO(v);
            salesDto.add (dto);
        }

        return salesDto;
    }

    @Override
    public SaleDTO createSale(SaleDTO saleDto) {

        //Validaciones
        if (saleDto == null) throw new RuntimeException("SaleDTO es null");
        if (saleDto.getIdBranch() == null) throw new RuntimeException("Debe indicar la sucursal");
        if (saleDto.getDetail() == null || saleDto.getDetail().isEmpty())
            throw new RuntimeException("Debe incluir al menos un producto");

        //Buscar la sucursal
        Branch suc = branchRepo.findById(saleDto.getIdBranch()).orElse(null);
        if (suc == null) {
            throw new NotFoundException("Sucursal no encontrada");
        }

        //Crear la venta
        Sale sale = new Sale();
        sale.setDate(saleDto.getDate());
        sale.setStatus(saleDto.getStatus());
        sale.setBranch(suc);
        sale.setTotal(saleDto.getTotal());

        // La lista de detalles
        // --> Acá están los productos
        List<SaleDetail> details = new ArrayList<>();
        Double totalCalculated = 0.0;

        for (SaleDetailDTO detDTO : saleDto.getDetail()) {
            // Buscar producto por id (el detDTO usa id como id de producto)
            Product p = productRepo.findByName(detDTO.getProductName()).orElse(null);
            if (p == null)
            {throw new RuntimeException("Producto no encontrado: " + detDTO.getProductName());}

            //Crear detalle
            SaleDetail saleDetail = new SaleDetail();
            saleDetail.setProduct(p);
            saleDetail.setPrice(detDTO.getPrice());
            saleDetail.setProductQuantity(detDTO.getProductQuantity());
            saleDetail.setSale(sale);

            details.add(saleDetail);
            totalCalculated = totalCalculated+(detDTO.getPrice()*detDTO.getProductQuantity());

        }
        //Setea la lista de detalle Venta
        sale.setDetail(details);

        //guarda en la BD
        sale = saleRepo.save(sale);

        //Mapeo de salida
        SaleDTO exitSale = Mapper.toDTO(sale);

        return exitSale;
    }

    @Override
    public SaleDTO updateSale(Long id, SaleDTO saleDto) {

        //busca si la venta existe para actualizarla
        Sale v = saleRepo.findById(id).orElse(null);
        if (v == null) throw new RuntimeException("Venta no encontrada");

        if (saleDto.getDate()!=null) {
            v.setDate(saleDto.getDate());
        }
        if(saleDto.getStatus()!=null) {
            v.setStatus(saleDto.getStatus());
        }

        if (saleDto.getTotal()!=null) {
            v.setTotal(saleDto.getTotal());
        }

        if (saleDto.getIdBranch()!=null) {
            Branch suc = branchRepo.findById(saleDto.getIdBranch()).orElse(null);
            if (suc == null) throw new NotFoundException("Sucursal no encontrada");
            v.setBranch(suc);
        }
        saleRepo.save(v);

        SaleDTO exitSale = Mapper.toDTO(v);

        return exitSale;
    }

    @Override
    public void removeSale(Long id) {

        Sale v = saleRepo.findById(id).orElse(null);
        if (v == null) throw new RuntimeException("Venta no encontrada");
        saleRepo.delete(v);

    }
}
