package org.parkinglot.parkinglot2.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
public class CarPhoto {

    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Filename is required")
    @Column(nullable = false)
    private String filename;

    @NotBlank(message = "File type is required")
    @Column(nullable = false)
    private String fileType;

    @NotNull(message = "File content is required")
    @NotEmpty(message = "File cannot be empty")
    @Column(nullable = false)
    private byte[] fileContent;

    @NotNull
    @OneToOne(optional = false)
    private Car car;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public byte[] getFileContent() {
        return fileContent;
    }

    public void setFileContent(byte[] fileContent) {
        this.fileContent = fileContent;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }
}