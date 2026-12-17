package com.sample.multiagent.supervisor;

import com.sample.multiagent.Agents.OrdersAgent;
import com.sample.multiagent.Agents.ProductsAgent;
import com.sample.multiagent.Agents.ReturnsAgent;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class SpecialistTools {

    private final OrdersAgent ordersAgent;
    private final ProductsAgent  productsAgent;
    private final ReturnsAgent  returnsAgent;

    public SpecialistTools(OrdersAgent ordersAgent,ProductsAgent productsAgent,ReturnsAgent returnsAgent) {
        this.ordersAgent = ordersAgent;
        this.productsAgent = productsAgent;
        this.returnsAgent = returnsAgent;
    }

    @Tool(description = "Ask the order Specialist  about status, tracking, Shipping and delivery")
    public String askOrderAgent(@ToolParam(description = "The question including any order id") String question){
            return ordersAgent.answer(question);
    }

    @Tool(description = "Ask the Return Specialist  about whether item can be return, replace, cancellation and refunt")
    public String askReturnAgent(@ToolParam(description = "The question including any order id") String question){
        return returnsAgent.answer(question);
    }

    @Tool(description = "Ask the Product Specialist  about Item, stock")
    public String askProductAgent(@ToolParam(description = "The get an Product name ") String question){
        return productsAgent.answer(question);
    }
}
