package com.example.taskh20.controller;

import com.example.taskh20.dto.request.DesktopComputerRequest;
import com.example.taskh20.dto.request.HardDriveRequest;
import com.example.taskh20.dto.request.LaptopRequest;
import com.example.taskh20.dto.request.MonitorRequest;
import com.example.taskh20.dto.response.BaseProductResponse;
import com.example.taskh20.dto.response.DesktopComputerResponse;
import com.example.taskh20.dto.response.HardDriveResponse;
import com.example.taskh20.dto.response.LaptopResponse;
import com.example.taskh20.dto.response.MonitorResponse;
import com.example.taskh20.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/desktop")
    public ResponseEntity<DesktopComputerResponse> createDesktop(@RequestBody DesktopComputerRequest request) {
        return ResponseEntity.ok(productService.createDesktop(request));
    }

    @PostMapping("/laptop")
    public ResponseEntity<LaptopResponse> createLaptop(@RequestBody LaptopRequest request) {
        return ResponseEntity.ok(productService.createLaptop(request));
    }

    @PostMapping("/monitor")
    public ResponseEntity<MonitorResponse> createMonitor(@RequestBody MonitorRequest request) {
        return ResponseEntity.ok(productService.createMonitor(request));
    }

    @PostMapping("/hard-drive")
    public ResponseEntity<HardDriveResponse> createHardDrive(@RequestBody HardDriveRequest request) {
        return ResponseEntity.ok(productService.createHardDrive(request));
    }

    @PutMapping("/desktop/{id}")
    public ResponseEntity<DesktopComputerResponse> updateDesktop(
            @PathVariable Long id,
            @RequestBody DesktopComputerRequest request) {
        return ResponseEntity.ok(productService.updateDesktop(id, request));
    }

    @PutMapping("/laptop/{id}")
    public ResponseEntity<LaptopResponse> updateLaptop(
            @PathVariable Long id,
            @RequestBody LaptopRequest request) {
        return ResponseEntity.ok(productService.updateLaptop(id, request));
    }

    @PutMapping("/monitor/{id}")
    public ResponseEntity<MonitorResponse> updateMonitor(
            @PathVariable Long id,
            @RequestBody MonitorRequest request) {
        return ResponseEntity.ok(productService.updateMonitor(id, request));
    }

    @PutMapping("/hard-drive/{id}")
    public ResponseEntity<HardDriveResponse> updateHardDrive(
            @PathVariable Long id,
            @RequestBody HardDriveRequest request) {
        return ResponseEntity.ok(productService.updateHardDrive(id, request));
    }

    @GetMapping("/desktop")
    public ResponseEntity<List<DesktopComputerResponse>> getAllDesktops() {
        return ResponseEntity.ok(productService.getAllDesktops());
    }

    @GetMapping("/laptop")
    public ResponseEntity<List<LaptopResponse>> getAllLaptops() {
        return ResponseEntity.ok(productService.getAllLaptops());
    }

    @GetMapping("/monitor")
    public ResponseEntity<List<MonitorResponse>> getAllMonitors() {
        return ResponseEntity.ok(productService.getAllMonitors());
    }

    @GetMapping("/hard-drive")
    public ResponseEntity<List<HardDriveResponse>> getAllHardDrives() {
        return ResponseEntity.ok(productService.getAllHardDrives());
    }

    @GetMapping("/{id}")
    public ResponseEntity<? extends BaseProductResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getById(id));
    }
}