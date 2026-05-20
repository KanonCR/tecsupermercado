package com.supermercado.PruebaTecSupermercado.dto;

import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BranchDTO {
    //Los DTO sirven para transferir datos es decir mostrar datos en particular
    private Long id;
    private String name;
    private String address;
}
