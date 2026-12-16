package kh.edu.istad.ecommerce.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "orders")
public class Order {

    @Id
    private UUID id;

    @ManyToOne
    private User user;

    @Column(nullable = false)
    private Float discount; // Percentage %
    @Column(nullable = false)
    private BigDecimal grandTotalPrice;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @Column(nullable = false, length = 100)
    private String orderAddress; // TK, Phnom Penh
    @Column(nullable = false)
    private Instant orderedAt;
    private Instant updatedAt;

    @OneToMany(mappedBy = "order")
    private List<OrderLine> orderLines;

}