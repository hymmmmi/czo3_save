package org.mbc.czo.function.member.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QMember is a Querydsl query type for Member
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMember extends EntityPathBase<Member> {

    private static final long serialVersionUID = -1041190266L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QMember member = new QMember("member1");

    public final StringPath maddress = createString("maddress");

    public final StringPath mdetailAddress = createString("mdetailAddress");

    public final StringPath memail = createString("memail");

    public final StringPath mid = createString("mid");

    public final BooleanPath misActivate = createBoolean("misActivate");

    public final BooleanPath misSocialActivate = createBoolean("misSocialActivate");

    public final NumberPath<Long> mmileage = createNumber("mmileage", Long.class);

    public final StringPath mname = createString("mname");

    public final StringPath mpassword = createString("mpassword");

    public final StringPath mphoneNumber = createString("mphoneNumber");

    public final StringPath mpostcode = createString("mpostcode");

    public final SetPath<org.mbc.czo.function.member.constant.Role, EnumPath<org.mbc.czo.function.member.constant.Role>> mroleSet = this.<org.mbc.czo.function.member.constant.Role, EnumPath<org.mbc.czo.function.member.constant.Role>>createSet("mroleSet", org.mbc.czo.function.member.constant.Role.class, EnumPath.class, PathInits.DIRECT2);

    public final org.mbc.czo.function.image.domain.QMemberProfileImage profileImage;

    public QMember(String variable) {
        this(Member.class, forVariable(variable), INITS);
    }

    public QMember(Path<? extends Member> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QMember(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QMember(PathMetadata metadata, PathInits inits) {
        this(Member.class, metadata, inits);
    }

    public QMember(Class<? extends Member> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.profileImage = inits.isInitialized("profileImage") ? new org.mbc.czo.function.image.domain.QMemberProfileImage(forProperty("profileImage"), inits.get("profileImage")) : null;
    }

}

