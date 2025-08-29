package org.mbc.czo.function.image.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QMemberProfileImage is a Querydsl query type for MemberProfileImage
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMemberProfileImage extends EntityPathBase<MemberProfileImage> {

    private static final long serialVersionUID = -1262759379L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QMemberProfileImage memberProfileImage = new QMemberProfileImage("memberProfileImage");

    public final QBaseImage _super = new QBaseImage(this);

    //inherited
    public final NumberPath<Long> id = _super.id;

    public final org.mbc.czo.function.member.domain.QMember member;

    //inherited
    public final StringPath originalFileName = _super.originalFileName;

    //inherited
    public final StringPath storedFileName = _super.storedFileName;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> uploadDate = _super.uploadDate;

    //inherited
    public final StringPath uploadPath = _super.uploadPath;

    public QMemberProfileImage(String variable) {
        this(MemberProfileImage.class, forVariable(variable), INITS);
    }

    public QMemberProfileImage(Path<? extends MemberProfileImage> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QMemberProfileImage(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QMemberProfileImage(PathMetadata metadata, PathInits inits) {
        this(MemberProfileImage.class, metadata, inits);
    }

    public QMemberProfileImage(Class<? extends MemberProfileImage> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.member = inits.isInitialized("member") ? new org.mbc.czo.function.member.domain.QMember(forProperty("member"), inits.get("member")) : null;
    }

}

