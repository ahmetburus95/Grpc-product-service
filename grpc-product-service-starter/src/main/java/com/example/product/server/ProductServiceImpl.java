package com.example.product.server;

import com.example.product.*;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import java.util.List;
import java.util.Optional;

import com.example.product.repository.ProductRepository;

/**
 * TODO: After defining product.proto and generating sources, extend the
 * generated ProductServiceGrpc.ProductServiceImplBase class.
 *
 * Implement the three RPC methods required by the lab handout:
 * - GetProduct: unary response; use NOT_FOUND for an unknown ID.
 * - GetAvailableProducts: return one response containing available products.
 * - StreamProducts: send available products individually to the observer.
 */
public class ProductServiceImpl extends ProductServiceGrpc.ProductServiceImplBase{

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    // TODO: Extend the generated service base class and override RPC methods.
    @Override
    public void getProduct(ProductRequest request, StreamObserver<Product> responseObserver){
        try {
            int productId = request.getProductId();
            Optional<Product> product = repository.findById(productId);
            if(product.isPresent()){
                responseObserver.onNext(product.get());
                responseObserver.onCompleted();
            }else{
                responseObserver.onError(
                        Status.NOT_FOUND.withDescription("Product not found with ID: " + productId)
                                .asRuntimeException());
            }
        }
        catch (Exception e) {
            responseObserver.onError(
                    Status.INTERNAL
                            .withDescription("Failed to retrieve product: " + e.getMessage())
                            .withCause(e)
                            .asRuntimeException());
        }
    }

    @Override
    public void getAvailableProducts(ProductListRequest request, StreamObserver<ProductListResponse> responseObserver){
        try {
            List<Product> availableProducts = repository.findAvailable();

            ProductListResponse response = ProductListResponse.newBuilder()
                    .addAllPro(availableProducts)
                    .build();
            responseObserver.onNext(response);
            responseObserver.onCompleted();

        }catch (Exception e) {
            Status.INTERNAL
                    .withDescription("Failed to retrieve available products: " + e.getMessage())
                    .withCause(e)
                    .asRuntimeException();
        }
    }

    @Override
    public void streamProducts(ProductRequest request, StreamObserver<Product> responseObserver){
        try {
            List<Product> availableProducts = repository.findAvailable();
            for (Product product : availableProducts) {
                responseObserver.onNext(product);
            }
            responseObserver.onCompleted();
        }catch (Exception e) {
            responseObserver.onError(
                    Status.INTERNAL
                            .withDescription("Failed to stream products: " + e.getMessage())
                            .withCause(e)
                            .asRuntimeException());
        }
    }
}
