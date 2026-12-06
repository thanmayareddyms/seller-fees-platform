package com.sellerfees.api;
import com.sellerfees.api.Requests.*; import com.sellerfees.model.*; import com.sellerfees.service.PlatformService; import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*; import org.springframework.http.HttpStatus; import java.util.List;
@RestController @RequestMapping("/api")
public class PlatformController {
 private final PlatformService service; public PlatformController(PlatformService service){this.service=service;}
 @PostMapping("/sellers") @ResponseStatus(HttpStatus.CREATED) public Seller createSeller(@Valid @RequestBody CreateSeller r){return service.createSeller(r);}
 @GetMapping("/sellers") public List<Seller> sellers(){return service.sellers();}
 @PostMapping("/fee-rules") @ResponseStatus(HttpStatus.CREATED) public FeeRule createRule(@Valid @RequestBody CreateFeeRule r){return service.createRule(r);}
 @GetMapping("/fee-rules") public List<FeeRule> rules(){return service.rules();}
 @PostMapping("/orders") @ResponseStatus(HttpStatus.CREATED) public CustomerOrder createOrder(@Valid @RequestBody CreateOrder r){return service.createOrder(r);}
 @GetMapping("/orders") public List<CustomerOrder> orders(){return service.orders();}
 @GetMapping("/orders/{id}") public CustomerOrder order(@PathVariable Long id){return service.order(id);}
}
