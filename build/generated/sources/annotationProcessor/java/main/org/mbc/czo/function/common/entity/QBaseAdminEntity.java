package org.mbc.czo.function.common.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QBaseAdminEntity is a Querydsl query type for BaseAdminEntity
 */
@Generated("com.querydsl.codegen.DefaultSupertypeSerializer")
public class QBaseAdminEntity extends EntityPathBase<BaseAdminEntity> {

    private static final long serialVersionUID = -1943443261L;

    public static final QBaseAdminEntity baseAdminEntity = new QBaseAdminEntity("baseAdminEntity");

    public final DateTimePath<java.time.LocalDateTime> modDate = createDateTime("modDate", java.time.LocalDateTime.class);

    public final DateTimePath<java.time.LocalDateTime> regDate = createDateTime("regDate", java.time.LocalDateTime.class);

    public QBaseAdminEntity(String variable) {
        super(BaseAdminEntity.class, forVariable(variable));
    }

    public QBaseAdminEntity(Path<? extends BaseAdminEntity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBaseAdminEntity(PathMetadata metadata) {
        super(BaseAdminEntity.class, metadata);
    }

}

