package com.dushyant.electronicStore.ElectronicStore.controller;

import com.dushyant.electronicStore.ElectronicStore.dtos.*;
import com.dushyant.electronicStore.ElectronicStore.services.FileService;
import com.dushyant.electronicStore.ElectronicStore.services.ProductService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private FileService fileService;


    @Value("${product.image.path}")
    private String imageUploadPath;

    private Logger logger = LoggerFactory.getLogger(ProductController.class);


    //create
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto){
        ProductDto productDto1 = productService.create(productDto);
        return new ResponseEntity<>(productDto1, HttpStatus.CREATED);
    }

    //update
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{productId}")
    public ResponseEntity<ProductDto> updateProduct(
            @PathVariable("productId") String productId,
            @RequestBody ProductDto productDto){
        ProductDto updatedProductDto = productService.update(productDto, productId);
        return new ResponseEntity<>(updatedProductDto, HttpStatus.OK);
    }

    //delete
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{productId}")
    public ResponseEntity<ApiResponseMessage> deleteUser(@PathVariable String productId) throws IOException {
        productService.delete(productId);
        ApiResponseMessage message = ApiResponseMessage.builder()
                .message("Product is deleted Successfully !!")
                .success(true)
                .status(HttpStatus.OK)
                .build();
        return new ResponseEntity<>(message, HttpStatus.OK);

    }


    //get single
    @GetMapping("/{productId}")
    public ResponseEntity<ProductDto> getUser(@PathVariable String productId){
        return new ResponseEntity<>(productService.get(productId), HttpStatus.OK);
    }

    //get All
    @GetMapping
    public ResponseEntity<PageableResponse<ProductDto>> getAllProduct(
            @RequestParam(value = "pageNumber", defaultValue = "0", required = false) int pageNumber,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "title", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir

    ){
        return new ResponseEntity<>(productService.getAll(pageNumber, pageSize, sortBy, sortDir), HttpStatus.OK);
    }

    //get All Live
    @GetMapping("/live")
    public ResponseEntity<PageableResponse<ProductDto>> getAllProductLive(
            @RequestParam(value = "pageNumber", defaultValue = "0", required = false) int pageNumber,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "title", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir

    ){
        return new ResponseEntity<>(productService.getAllLive(pageNumber, pageSize, sortBy, sortDir), HttpStatus.OK);
    }

    //search all
    @GetMapping("/search/{keywords}")
    public ResponseEntity<PageableResponse<ProductDto>> searchProduct(@PathVariable("keywords") String keyword,
    @RequestParam(value = "pageNumber", defaultValue = "0", required = false) int pageNumber,
    @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
    @RequestParam(value = "sortBy", defaultValue = "title", required = false) String sortBy,
    @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir

    ){
        return new ResponseEntity<>(productService.searchByTitle(keyword, pageNumber, pageSize, sortBy, sortDir), HttpStatus.OK);
    }

    //Upload Image
    @PreAuthorize("hasRole('ADMIN')")
    @SneakyThrows
    @PostMapping("/image/{productId}")
    public ResponseEntity<ImageResponse> uploadProductImage(
            @RequestParam("coverImage") MultipartFile image,
            @PathVariable String productId
    ) throws IOException {
        String imageName = fileService.uploadFile(image, imageUploadPath);

        ProductDto product = productService.get(productId);
        product.setProductImageName(imageName);
        ProductDto productDto = productService.update(product, productId);

        ImageResponse imageResponse = ImageResponse.builder().imageName(imageName)
                .message("Product image is successfully uploaded !!")
                .success(true)
                .status(HttpStatus.CREATED).build();

        return new ResponseEntity<>(imageResponse, HttpStatus.CREATED);
    }

    //server Image
    @GetMapping("/image/{productId}")
    public void serveProductImage(@PathVariable String productId, HttpServletResponse response) throws IOException {

        ProductDto productDto = productService.get(productId);
        logger.info("Product image name: {} ", productDto.getProductImageName());
        InputStream resource =  fileService.getResource(imageUploadPath, productDto.getProductImageName());
        response.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(resource, response.getOutputStream());

    }





}
