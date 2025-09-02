package com.hospital.hospital_backend.controller;

import com.hospital.hospital_backend.entity.Bed;
import com.hospital.hospital_backend.repository.BedRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/beds")
public class BedController {

    private final BedRepository bedRepository;

    public BedController(BedRepository bedRepository) {
        this.bedRepository = bedRepository;
    }

    @GetMapping
    public List<Bed> getAllBeds() {
        return bedRepository.findAll();
    }

    @GetMapping("/{id}")
    public Bed getBedById(@PathVariable Long id) {
        return bedRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Bed createBed(@RequestBody Bed bed) {
        return bedRepository.save(bed);
    }

    @PutMapping("/{id}")
    public Bed updateBed(@PathVariable Long id, @RequestBody Bed updatedBed) {
        return bedRepository.findById(id)
                .map(bed -> {
                    bed.setBedNumber(updatedBed.getBedNumber());
                    bed.setOccupied(updatedBed.isOccupied());
                    return bedRepository.save(bed);
                })
                .orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deleteBed(@PathVariable Long id) {
        bedRepository.deleteById(id);
        return "Bed with ID " + id + " deleted.";
    }
}
