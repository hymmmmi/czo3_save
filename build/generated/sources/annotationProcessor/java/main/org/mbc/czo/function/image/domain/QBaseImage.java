package org.mbc.czo.function.image.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QBaseImage is a Querydsl query type for BaseImage
 */
@Generated("com.querydsl.codegen.DefaultSupertypeSerializer")
public class QBaseImage extends EntityPathBase<BaseImage> {

    private static final long serialVersionUID = 710702761L;

    public static final QBaseImage baseImage = new QBaseImage("baseImage");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath originalFileName = createString("originalFileName");

    public final StringPath storedFileName = createString("storedFileName");

    public final DateTimePath<java.time.LocalDateTime> uploadDate = createDateTime("uploadDate", java.time.LocalDateTime.class);

    public final StringPath uploadPath = createString("uploadPath");

    public QBaseImage(String variable) {
        super(BaseImage.class, forVariable(variable));
    }

    public QBaseImage(Path<? extends BaseImage> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBaseImage(PathMetadata metadata) {
        super(BaseImage.class, metadata);
    }

}

