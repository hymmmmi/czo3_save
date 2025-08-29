package org.mbc.czo.function.boardAdmin.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QBoardAdmin is a Querydsl query type for BoardAdmin
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBoardAdmin extends EntityPathBase<BoardAdmin> {

    private static final long serialVersionUID = -148920668L;

    public static final QBoardAdmin boardAdmin = new QBoardAdmin("boardAdmin");

    public final org.mbc.czo.function.common.entity.QBaseAdminEntity _super = new org.mbc.czo.function.common.entity.QBaseAdminEntity(this);

    public final NumberPath<Long> bno = createNumber("bno", Long.class);

    public final StringPath content = createString("content");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> modDate = _super.modDate;

    public final BooleanPath notice = createBoolean("notice");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> regDate = _super.regDate;

    public final StringPath title = createString("title");

    public final NumberPath<Integer> viewCount = createNumber("viewCount", Integer.class);

    public final StringPath writer = createString("writer");

    public QBoardAdmin(String variable) {
        super(BoardAdmin.class, forVariable(variable));
    }

    public QBoardAdmin(Path<? extends BoardAdmin> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBoardAdmin(PathMetadata metadata) {
        super(BoardAdmin.class, metadata);
    }

}

