package com.btg.pactual.infra.persistence;

import com.btg.pactual.domain.models.Order;
import com.btg.pactual.domain.models.pagination.PageRequest;
import com.btg.pactual.domain.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.bson.Document;
import org.bson.types.Decimal128;
import org.springframework.data.domain.Page;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

import static org.springframework.data.mongodb.core.aggregation.Aggregation.*;

@Component
@RequiredArgsConstructor
public class OrderRepositoryImpl implements OrderRepository {
    private final MongoOrderRepository mongoOrderRepository;
    private final MongoTemplate mongoTemplate;

    @Override
    public Order save(Order event) {
        return mongoOrderRepository.save(event);
    }

    @Override
    public Page<Order> findAllByCustomerId(Long customerId, PageRequest pageRequest) {
        return mongoOrderRepository.findAllByCustomerId(
                customerId,
                org.springframework.data.domain.PageRequest.of(pageRequest.page(), pageRequest.size())
        );
    }

    @Override
    public BigDecimal findTotalByCustomerId(Long customerId) {
        var aggregation = newAggregation(
                match(Criteria.where("customerId").is(customerId)),
                group().sum("total").as("total")
        );

        var result = mongoTemplate.aggregate(aggregation, "tb_orders", Document.class);
        var doc = result.getUniqueMappedResult();

        if (doc == null) return BigDecimal.ZERO;

        Object total = doc.get("total");
        if (total instanceof Decimal128 d) return d.bigDecimalValue();

        return BigDecimal.ZERO;
    }
}
