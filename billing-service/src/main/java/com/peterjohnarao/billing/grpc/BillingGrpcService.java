package com.peterjohnarao.billing.grpc;

import com.peterjohnarao.billing.proto.BillingRequest;
import com.peterjohnarao.billing.proto.BillingResponse;
import com.peterjohnarao.billing.proto.BillingServiceGrpc;
import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import org.springframework.grpc.server.service.GrpcService;

import java.util.UUID;

@Slf4j
@GrpcService
public class BillingGrpcService extends BillingServiceGrpc.BillingServiceImplBase {
    @Override
    public void createBillingAccount(BillingRequest request, StreamObserver<BillingResponse> observer) {
        log.info("createBillingAccount request={}", request);

        // dummy data
        var response = BillingResponse.newBuilder()
                .setBillingAccountId(UUID.randomUUID().toString())
                .setStatus("ACTIVE")
                .build();

        observer.onNext(response);
        observer.onCompleted();
    }
}

