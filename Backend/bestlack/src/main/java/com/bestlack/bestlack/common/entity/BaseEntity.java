package com.bestlack.bestlack.common.entity;


import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {

    @Id
    @UuidGenerator
    @GeneratedValue
    @Column(name="id", nullable = false, updatable = false)
    private UUID id;

    @CreatedDate
    @Column(name="created_id", nullable = false, updatable = false)
    private Instant createdAt;

    @CreatedBy
    @Column(name="created_by", updatable = false)
    private UUID createdBy;

    @LastModifiedDate
    @Column(name="updated_by")
    private Instant updatedAt;

    @LastModifiedBy
    @Column(name="updated_by")
    private UUID updatedBy;

    @Column(name="deleted_by")
    private Instant deletedAt;

    @Version
    @Column(name="version", nullable = false)
    private Long version;
}
