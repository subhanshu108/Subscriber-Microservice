package com.subhanshu.demo.Service;


import com.subhanshu.demo.DTO.Bill;
import com.subhanshu.demo.Entity.Subscriber;
import com.subhanshu.demo.Repository.PlanRepository;
import com.subhanshu.demo.Repository.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class SubscriberService {

    private  final SubscriberRepository subscriberRepository;
    private final PlanRepository planRepository ;
    @Autowired
    public SubscriberService(SubscriberRepository subscriberRepository,  PlanRepository planRepository) {
        this.subscriberRepository = subscriberRepository;
        this.planRepository = planRepository;
    }

    public List<Subscriber> getAllSubscribers(){
        return subscriberRepository.findAll();
    }


    public Subscriber addSubscriber(Subscriber subscriber) {
        return subscriberRepository.save(subscriber);
    }

    public Optional<Subscriber> changePlan(Long id, Long planId) {
        Subscriber subscriber = subscriberRepository.findById(id)
                .orElseThrow(() ->new RuntimeException("Subscriber not found"));
        subscriber.setPlan(planRepository.findById(planId).get());
        subscriberRepository.save(subscriber);
        return Optional.of(subscriber);
    }
    public Bill calculateBill(Subscriber subscriber) {
        double baseCharge = subscriber.getPlan().getMonthlyCost();
        Random random = new Random();
        int extraGB = random.nextInt(10);
        int extraMinutes =  random.nextInt(60);
        int extraSMS = random.nextInt(100);

        double dataCharge = extraGB * 2.0;
        double callCharge = extraMinutes * 0.10;
        double smsCharge = extraSMS * 0.05;
        double total = baseCharge + callCharge + smsCharge + dataCharge;
        return new Bill(baseCharge, dataCharge, callCharge, smsCharge, total);
    }
}
