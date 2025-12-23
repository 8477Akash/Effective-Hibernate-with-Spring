package com.akash.statetransition;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
class StateTransitionApplicationTests {

    private static final Logger logger = LoggerFactory.getLogger(StateTransitionApplicationTests.class);

    @Autowired
    private ProductService productService;

    @Test
    void testUpdateMerging(){
        productService.create(1, 10);
        logger.info("Decrementing Stock Value");
        productService.decrementStock(1);
        logger.info("Loading product again");
        Product productAgain = productService.find(1);
        logger.info("Update Value {}",productAgain.getStock());
    }

    @Test
    void testInsertMerging(){
     productService.create(2,9);
    }

}
