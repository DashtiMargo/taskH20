package com.example.taskh20.mapper;

import com.example.taskh20.dto.request.DesktopComputerRequest;
import com.example.taskh20.dto.request.HardDriveRequest;
import com.example.taskh20.dto.request.LaptopRequest;
import com.example.taskh20.dto.request.MonitorRequest;
import com.example.taskh20.dto.response.*;
import com.example.taskh20.entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    DesktopComputerResponse toResponse(DesktopComputer desktopComputer);
    DesktopComputer toEntity(DesktopComputerRequest request);
    DesktopComputer updateFromDto(DesktopComputerRequest request, @MappingTarget DesktopComputer desktopComputer);

    LaptopResponse toResponse(Laptop laptop);
    Laptop toEntity(LaptopRequest request);
    Laptop updateFromDto(LaptopRequest request, @MappingTarget Laptop laptop);

    MonitorResponse toResponse(Monitor monitor);
    Monitor toEntity(MonitorRequest request);
    Monitor updateFromDto(MonitorRequest request, @MappingTarget Monitor monitor);

    HardDriveResponse toResponse(HardDrive hardDrive);
    HardDrive toEntity(HardDriveRequest request);
    HardDrive updateFromDto(HardDriveRequest request, @MappingTarget HardDrive hardDrive);
}