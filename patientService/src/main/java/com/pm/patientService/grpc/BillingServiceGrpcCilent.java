package com.pm.patientService.grpc;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class BillingServiceGrpcCilent {
    private final BillingServiceGrpc.BillingServiceBlockingStub billingServiceBlockingStub;

    public BillingServiceGrpcCilent(
            @Value("${billing.service.address:localhost}") String serverAddress,
             @Value("${billing.service.grpc.port:9001}") int serverPort
    ){
        log.info("connecting at billingService  at {}:{}",serverAddress,serverPort);
        ManagedChannel managedChannel = ManagedChannelBuilder.forAddress(serverAddress,serverPort)
                .usePlaintext().build();
        billingServiceBlockingStub = BillingServiceGrpc.newBlockingStub(managedChannel);
    }

    public BillingResponse createdBillingAccount(String patientId,String email,String name){
        BillingRequest request =  BillingRequest
                .newBuilder()
                .setPatientId(patientId)
                .setEmail(email)
                .setName(name)
                .build();
        BillingResponse response = billingServiceBlockingStub
                .createBillingAccount(request);
        log.info("Received response from grpc");
        return  response;
    }

}
