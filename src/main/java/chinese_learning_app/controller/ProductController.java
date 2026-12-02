package chinese_learning_app.controller;

import chinese_learning_app.common.BasePagingResponse;
import chinese_learning_app.common.BaseResponse;
import chinese_learning_app.dto.product.ProductDetail;
import chinese_learning_app.exception.BizException;
import chinese_learning_app.request.product.CreateRequest;
import chinese_learning_app.request.product.FilterRequest;
import chinese_learning_app.service.ProductService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@Tag(name = "Sản phẩm", description = "Quản lý sản phẩm")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/index")
    public BasePagingResponse<ProductDetail> index(@Valid @RequestBody FilterRequest filterRequest, @PageableDefault(page = 0, size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return new BasePagingResponse<>(this.productService.index(filterRequest, pageable));
    }

    @PostMapping("/store")
    public BaseResponse<ProductDetail> store(@Valid @RequestBody CreateRequest createRequest) throws BizException {
        return BaseResponse.success(this.productService.store(createRequest));
    }

    @PutMapping("/update/{productId}")
    public BaseResponse<ProductDetail> updateDepartment(@PathVariable Long productId, @Valid @RequestBody CreateRequest updateRequest) throws BizException {
        return BaseResponse.success(this.productService.update(productId, updateRequest));
    }

    @GetMapping("/{productId}")
    public BaseResponse<ProductDetail> detail(@PathVariable Long productId) throws BizException {
        return BaseResponse.success(productService.detail(productId));
    }

    @DeleteMapping("/{productId}")
    public BaseResponse<String> delete(@PathVariable Long productId) throws BizException {
        this.productService.delete(productId);
        return BaseResponse.success("OK");
    }
}
