package org.example.springbootmultithread.async.resource;

import org.example.springbootmultithread.async.dto.Order;
import org.example.springbootmultithread.async.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DataController {

    @Autowired
    private DataService service;

    @GetMapping("/data/sync")
    public ResponseEntity<String> getDataInSync() {
        return ResponseEntity.ok(service.CombinedDatasync());
    }

    @GetMapping("/data/async")
    public ResponseEntity<String> getDataInAsync() {
        return ResponseEntity.ok(service.CombinedDataAsync());
    }
}
