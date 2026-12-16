package com.sample.multiagent.router;

import com.sample.multiagent.Agents.OrdersAgent;
import com.sample.multiagent.Agents.ProductsAgent;
import com.sample.multiagent.Agents.ReturnsAgent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/router")
public class RouterController {

    private final TriageAgent triageAgent;
    private final OrdersAgent orderAgent;
    private final ReturnsAgent returnsAgent;
    private final ProductsAgent productsAgent;

    private final Logger log  = LoggerFactory.getLogger(RouterController.class);

    public RouterController(TriageAgent triageAgent, OrdersAgent orderAgent, ReturnsAgent returnsAgent, ProductsAgent products) {
        this.triageAgent = triageAgent;
        this.orderAgent = orderAgent;
        this.returnsAgent = returnsAgent;
        this.productsAgent = products;
    }

    @GetMapping("/ask")
    public RouterResponse ask(@RequestParam String message){
            Triage job = triageAgent.answer(message);

            String reason = job.Reason();

       String  response =  switch (job.category()) {
           case ORDERS -> orderAgent.answer(message);
           case RETURNS -> returnsAgent.answer(message);
           case PRODUCTS -> productsAgent.answer(message);
           case UNKNOWN ->  reason;
              };

       return new RouterResponse(job.category(),reason,response);
    }

}
