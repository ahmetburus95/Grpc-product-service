package com.example.product.server;

import com.example.product.repository.ProductRepository;
import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/** TODO: Create and start the gRPC server on port 9090. */
public class ProductServer {

    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        // TODO: Create ProductRepository and ProductServiceImpl.
        // TODO: Build the server, register the service and start it.
        // TODO: Keep the server running and add a shutdown hook.
        ProductRepository productRepository = new ProductRepository();
        ProductServiceImpl productService = new ProductServiceImpl(productRepository);

        Server server = ServerBuilder.forPort(PORT).addService(productService).build().start();

        Runtime.getRuntime().addShutdownHook(new Thread(server::shutdownNow));
        server.awaitTermination();
    }
}
