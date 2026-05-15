package com.example.taskh20.service;

import com.example.taskh20.dto.request.DesktopComputerRequest;
import com.example.taskh20.dto.request.HardDriveRequest;
import com.example.taskh20.dto.request.LaptopRequest;
import com.example.taskh20.dto.request.MonitorRequest;
import com.example.taskh20.dto.response.BaseProductResponse;
import com.example.taskh20.dto.response.DesktopComputerResponse;
import com.example.taskh20.dto.response.HardDriveResponse;
import com.example.taskh20.dto.response.LaptopResponse;
import com.example.taskh20.dto.response.MonitorResponse;
import com.example.taskh20.entity.BaseProduct;
import com.example.taskh20.entity.DesktopComputer;
import com.example.taskh20.entity.HardDrive;
import com.example.taskh20.entity.Laptop;
import com.example.taskh20.entity.Monitor;
import com.example.taskh20.mapper.ProductMapper;
import com.example.taskh20.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public DesktopComputerResponse createDesktop(DesktopComputerRequest request) {
        DesktopComputer desktop = productMapper.toEntity(request);
        DesktopComputer saved = productRepository.save(desktop);
        return productMapper.toResponse(saved);
    }

    public LaptopResponse createLaptop(LaptopRequest request) {
        Laptop laptop = productMapper.toEntity(request);
        Laptop saved = productRepository.save(laptop);
        return productMapper.toResponse(saved);
    }

    public MonitorResponse createMonitor(MonitorRequest request) {
        Monitor monitor = productMapper.toEntity(request);
        Monitor saved = productRepository.save(monitor);
        return productMapper.toResponse(saved);
    }

    public HardDriveResponse createHardDrive(HardDriveRequest request) {
        HardDrive hardDrive = productMapper.toEntity(request);
        HardDrive saved = productRepository.save(hardDrive);
        return productMapper.toResponse(saved);
    }

    public DesktopComputerResponse updateDesktop(Long id, DesktopComputerRequest request) {
        DesktopComputer desktop = getDesktopEntityById(id);
        productMapper.updateFromDto(request, desktop);
        return productMapper.toResponse(productRepository.save(desktop));
    }

    public LaptopResponse updateLaptop(Long id, LaptopRequest request) {
        Laptop laptop = getLaptopEntityById(id);
        productMapper.updateFromDto(request, laptop);
        return productMapper.toResponse(productRepository.save(laptop));
    }

    public MonitorResponse updateMonitor(Long id, MonitorRequest request) {
        Monitor monitor = getMonitorEntityById(id);
        productMapper.updateFromDto(request, monitor);
        return productMapper.toResponse(productRepository.save(monitor));
    }

    public HardDriveResponse updateHardDrive(Long id, HardDriveRequest request) {
        HardDrive hardDrive = getHardDriveEntityById(id);
        productMapper.updateFromDto(request, hardDrive);
        return productMapper.toResponse(productRepository.save(hardDrive));
    }

    public List<DesktopComputerResponse> getAllDesktops() {
        return productRepository.findAll().stream()
                .filter(DesktopComputer.class::isInstance)
                .map(DesktopComputer.class::cast)
                .map(productMapper::toResponse)
                .toList();
    }

    public List<LaptopResponse> getAllLaptops() {
        return productRepository.findAll().stream()
                .filter(Laptop.class::isInstance)
                .map(Laptop.class::cast)
                .map(productMapper::toResponse)
                .toList();
    }

    public List<MonitorResponse> getAllMonitors() {
        return productRepository.findAll().stream()
                .filter(Monitor.class::isInstance)
                .map(Monitor.class::cast)
                .map(productMapper::toResponse)
                .toList();
    }

    public List<HardDriveResponse> getAllHardDrives() {
        return productRepository.findAll().stream()
                .filter(HardDrive.class::isInstance)
                .map(HardDrive.class::cast)
                .map(productMapper::toResponse)
                .toList();
    }

    public BaseProductResponse getById(Long id) {
        BaseProduct product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found: " + id));

        if (product instanceof DesktopComputer desktop) {
            return productMapper.toResponse(desktop);
        }
        if (product instanceof Laptop laptop) {
            return productMapper.toResponse(laptop);
        }
        if (product instanceof Monitor monitor) {
            return productMapper.toResponse(monitor);
        }
        if (product instanceof HardDrive hardDrive) {
            return productMapper.toResponse(hardDrive);
        }

        throw new IllegalStateException("Unknown product type");
    }

    private DesktopComputer getDesktopEntityById(Long id) {
        BaseProduct product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Desktop not found: " + id));
        if (!(product instanceof DesktopComputer desktop)) {
            throw new IllegalArgumentException("Product with id " + id + " is not DesktopComputer");
        }
        return desktop;
    }

    private Laptop getLaptopEntityById(Long id) {
        BaseProduct product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Laptop not found: " + id));
        if (!(product instanceof Laptop laptop)) {
            throw new IllegalArgumentException("Product with id " + id + " is not Laptop");
        }
        return laptop;
    }

    private Monitor getMonitorEntityById(Long id) {
        BaseProduct product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Monitor not found: " + id));
        if (!(product instanceof Monitor monitor)) {
            throw new IllegalArgumentException("Product with id " + id + " is not Monitor");
        }
        return monitor;
    }

    private HardDrive getHardDriveEntityById(Long id) {
        BaseProduct product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("HardDrive not found: " + id));
        if (!(product instanceof HardDrive hardDrive)) {
            throw new IllegalArgumentException("Product with id " + id + " is not HardDrive");
        }
        return hardDrive;
    }
}