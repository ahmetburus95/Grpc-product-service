package com.example.product.client;

import com.example.product.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/**
 * TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 * Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 * server-streaming consumption and graceful channel shutdown.
 */
public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        // TODO: Create ManagedChannel. +
        // TODO: Create generated blocking/asynchronous stub(s). +
        // TODO: Test GetProduct and GetAvailableProducts.
        // TODO: Test NOT_FOUND and withDeadlineAfter(2, TimeUnit.SECONDS). +
        // TODO: Consume StreamProducts and display products as they arrive.
        // TODO: Shut down the channel in a finally block. +
        ManagedChannel channel = ManagedChannelBuilder.forAddress(HOST, PORT).usePlaintext().build();
        ProductServiceGrpc.ProductServiceBlockingStub stub = ProductServiceGrpc.newBlockingStub(channel);
        try {
            for (int id = 1; id < 3; id++) {
                System.out.println(stub.getProduct(ProductRequest.newBuilder().setProductId(id).build()));
            }

            ProductListResponse availableResponse = stub.getAvailableProducts(ProductListRequest.newBuilder().build());
            System.out.println("Available products count: " + availableResponse.getProCount());
            for (Product p : availableResponse.getProList()) {
                System.out.println(" - " + p.getProductId() + ": " + p.getName() + " (" + p.getCategory() + ")");
            }

            try {
                stub.withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getProduct(ProductRequest.newBuilder().setProductId(9999).build());
            } catch (StatusRuntimeException e) {
                System.out.println("Expected error caught -> Code: " + e.getStatus().getCode()
                        + ", Description: " + e.getStatus().getDescription());
            }

            Iterator<Product> productStream = stub.streamProducts(ProductListRequest.newBuilder().build());
            while (productStream.hasNext()) {
                Product streamedProduct = productStream.next();
                System.out.println("Streamed item received: " + streamedProduct.getName()
                        + " (" + streamedProduct.getPrice() + ")");
            }
        } finally {
            channel.shutdown().awaitTermination(2, TimeUnit.SECONDS);
        }
    }
}

