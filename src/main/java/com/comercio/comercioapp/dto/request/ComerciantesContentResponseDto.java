package com.comercio.comercioapp.dto.request;

import com.comercio.comercioapp.dto.response.ComercianteResponseDto;

import java.util.List;

public class ComerciantesContentResponseDto {
    private List<ComercianteResponseDto> comerciantes;
    private Long totalElements;
    private Integer totalPages;
    private Integer number;
    private Integer size;

    public ComerciantesContentResponseDto() {
    }

    public List<ComercianteResponseDto> getComerciantes() {
        return comerciantes;
    }

    public void setComerciantes(List<ComercianteResponseDto> comerciantes) {
        this.comerciantes = comerciantes;
    }

    public Long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(Long totalElements) {
        this.totalElements = totalElements;
    }

    public Integer getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }
}
