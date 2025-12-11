package org.example.springbootmultithread.async.resource;


import org.example.springbootmultithread.async.dto.Order;
import org.example.springbootmultithread.async.service.AsyncOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AsyncOrderController {
    @Autowired
    private AsyncOrderService service;

    @PostMapping("/order")
    public ResponseEntity<Order> processOrder(@RequestBody Order order) throws InterruptedException {
        service.processOrder(order); // synchronous
        // asynchronous
        service.notifyUser(order);
        service.assignVendor(order);
        service.packaging(order);
        service.assignDeliveryPartner(order);
        service.assignTrailerAndDispatch(order);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/asyncorder")
    public ResponseEntity<Order> asyncprocessOrder(@RequestBody Order order) throws InterruptedException {
        service.processOrder(order); // synchronous
        // asynchronous
        service.asyncnotifyUser(order);
        service.asyncassignVendor(order);
        service.asyncpackaging(order);
        service.asyncassignDeliveryPartner(order);
        service.asyncassignTrailerAndDispatch(order);
        return ResponseEntity.ok(order);
    }

    @RequestMapping("/syncorder/status")
    public ResponseEntity<String> getStatus() {
        return ResponseEntity.ok("Async Order Processing");
    }
}
