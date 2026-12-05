package com.bharatbank.accounts.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
@ToString
@EntityListeners(AuditingEntityListener.class)
public class BaseEntity {

    /*As the columns- created_at, created_by, updated_at and updated_by are present in both
    * account and customers table, hence instead of writing them in separate entities, we can
    * mention them in a base class.*/

    /*The @MappedSuperclass annotation tells JPA -This class holds common database fields
    that should be inherited by child classes,but this parent class itself is not an entity
    and does not get its own table.*/

    /*insertable and updatable attributes of @Column control whether Hibernate includes a particular column
     in generated INSERT and UPDATE queries.
     insertable = false: Excludes the column from INSERT queries.
     updatable = false: Excludes the column from UPDATE queries.*/

    /*When Spring Boot configures Hibernate, it sets a naming strategy for Hibernate. The strategy is
    * to map the fields named in a camel case fashion to the database columns named in snake case fashion.
    * This means that Hibernate will map a field named with createdAt to a DB column created_at */

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @CreatedBy
    @Column(updatable = false)
    private String createdBy;

    @LastModifiedDate
    @Column(insertable = false)
    private LocalDateTime updatedAt;

    @LastModifiedBy
    @Column(insertable = false)
    private String updatedBy;
}
