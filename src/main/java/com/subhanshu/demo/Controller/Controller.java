package com.subhanshu.demo.Controller;


import com.subhanshu.demo.DTO.Bill;
import com.subhanshu.demo.DTO.SubscriberRequest;
import com.subhanshu.demo.Entity.Plan;
import com.subhanshu.demo.Entity.Subscriber;
import com.subhanshu.demo.Repository.PlanRepository;
import com.subhanshu.demo.Repository.SubscriberRepository;
import com.subhanshu.demo.Service.SubscriberService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@Slf4j
@RestController
@RequestMapping("/api/v1")
public class Controller {

    private final SubscriberService subscriberService;
    private final SubscriberRepository subscriberRepository;
    private final PlanRepository planRepository;
    @Autowired
    public Controller(SubscriberService subscriberService,  SubscriberRepository subscriberRepository, PlanRepository planRepository ) {
        this.subscriberService = subscriberService;
        this.subscriberRepository = subscriberRepository;
        this.planRepository = planRepository;
    }

    @GetMapping("/subscribers")
    public List<Subscriber> subscribers() {
        return subscriberService.getAllSubscribers();
    }
    @PostMapping("/subscriber")
    public Optional<Subscriber> subscribers(@RequestBody @Valid SubscriberRequest subscriberRequest) {
        Plan plan = planRepository.findById(subscriberRequest.getPlanId())
                .orElseThrow(()-> new RuntimeException("Plan not found"));
        log.info("Plan Name: {}", plan.getName());

        Subscriber subscriber = new Subscriber();
        subscriber.setName(subscriberRequest.getName());
        subscriber.setEmail(subscriberRequest.getEmail());
        subscriber.setPlan(plan);
        return Optional.ofNullable(subscriberService.addSubscriber(subscriber));
    }

    @GetMapping("/subscriber/{id}")
    public Optional<Subscriber> subscriber(@PathVariable Long id) {
        return subscriberRepository.findById(id);
    }
    @PutMapping("/subscriber/{id}/plan/{planId}")
    public Optional<Subscriber> subscriberPlan(@PathVariable Long id,  @PathVariable Long planId) {
        return subscriberService.changePlan(id,planId);
    }

    @GetMapping("/subscriber/generateBill/{id}")
    public Optional<Bill> subscriberGenerateBill(@PathVariable Long id) {
        Subscriber subscriber = subscriberRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Subscriber not found"));
        return Optional.ofNullable(subscriberService.calculateBill(subscriber));
    }
}
