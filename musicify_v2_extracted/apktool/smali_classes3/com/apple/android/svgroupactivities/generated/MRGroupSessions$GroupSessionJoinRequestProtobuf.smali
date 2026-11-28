.class public final Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "GroupSessionJoinRequestProtobuf"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;
    }
.end annotation


# static fields
.field private static final DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

.field public static final IDENTIFIER_FIELD_NUMBER:I = 0x3

.field public static final IDENTITY_FIELD_NUMBER:I = 0x1

.field public static final OOBKEYS_FIELD_NUMBER:I = 0x2

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final serialVersionUID:J


# instance fields
.field private bitField0_:I

.field private volatile identifier_:Ljava/lang/Object;

.field private identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

.field private memoizedIsInitialized:B

.field private oobKeys_:Lcom/google/protobuf/Q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 5
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput-byte v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->memoizedIsInitialized:B

    .line 7
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    .line 8
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identifier_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/I$b<",
            "*>;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    const/4 p1, -0x1

    .line 4
    iput-byte p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    const/4 v0, 0x2

    .line 9
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;-><init>()V

    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    sget-object v1, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 12
    new-instance v1, Lcom/google/protobuf/M0$a;

    invoke-direct {v1}, Lcom/google/protobuf/M0$a;-><init>()V

    const/4 v2, 0x0

    move v3, v2

    :cond_0
    :goto_0
    if-nez v2, :cond_9

    .line 13
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v4

    const/4 v5, 0x1

    if-eqz v4, :cond_1

    const/16 v6, 0xa

    if-eq v4, v6, :cond_5

    const/16 v6, 0x12

    if-eq v4, v6, :cond_3

    const/16 v6, 0x1a

    if-eq v4, v6, :cond_2

    .line 14
    invoke-virtual {p0, p1, v1, p2, v4}, Lcom/google/protobuf/I;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/M0$a;Lcom/google/protobuf/x;I)Z

    move-result v4

    if-nez v4, :cond_0

    :cond_1
    move v2, v5

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_3

    .line 15
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    .line 16
    iget v5, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->bitField0_:I

    or-int/2addr v5, v0

    iput v5, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->bitField0_:I

    .line 17
    iput-object v4, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identifier_:Ljava/lang/Object;

    goto :goto_0

    .line 18
    :cond_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    and-int/lit8 v5, v3, 0x2

    if-nez v5, :cond_4

    .line 19
    new-instance v5, Lcom/google/protobuf/P;

    invoke-direct {v5}, Lcom/google/protobuf/P;-><init>()V

    iput-object v5, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    move v3, v0

    .line 20
    :cond_4
    iget-object v5, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    invoke-interface {v5, v4}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto :goto_0

    .line 21
    :cond_5
    iget v4, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->bitField0_:I

    and-int/2addr v4, v5

    if-eqz v4, :cond_6

    .line 22
    iget-object v4, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    invoke-virtual {v4}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object v4

    goto :goto_1

    :cond_6
    const/4 v4, 0x0

    .line 23
    :goto_1
    sget-object v6, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-virtual {p1, v6, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v6

    check-cast v6, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    iput-object v6, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    if-eqz v4, :cond_7

    .line 24
    invoke-virtual {v4, v6}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    .line 25
    invoke-virtual {v4}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    move-result-object v4

    iput-object v4, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 26
    :cond_7
    iget v4, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->bitField0_:I

    or-int/2addr v4, v5

    iput v4, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 27
    :goto_2
    :try_start_1
    new-instance p2, Lcom/google/protobuf/L;

    invoke-direct {p2, p1}, Lcom/google/protobuf/L;-><init>(Ljava/io/IOException;)V

    .line 28
    iput-object p0, p2, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 29
    throw p2

    .line 30
    :goto_3
    iput-object p0, p1, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 31
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_4
    and-int/lit8 p2, v3, 0x2

    if-eqz p2, :cond_8

    .line 32
    iget-object p2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    invoke-interface {p2}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    .line 33
    :cond_8
    invoke-virtual {v1}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    move-result-object p2

    iput-object p2, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 34
    invoke-virtual {p0}, Lcom/google/protobuf/I;->makeExtensionsImmutable()V

    .line 35
    throw p1

    :cond_9
    and-int/lit8 p1, v3, 0x2

    if-eqz p1, :cond_a

    .line 36
    iget-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    invoke-interface {p1}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    .line 37
    :cond_a
    invoke-virtual {v1}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    move-result-object p1

    iput-object p1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 38
    invoke-virtual {p0}, Lcom/google/protobuf/I;->makeExtensionsImmutable()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;-><init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2100()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$2200(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;)Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;)Lcom/google/protobuf/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic d(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic f(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;Lcom/google/protobuf/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;->k()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static newBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    invoke-super {p0, p1}, Lcom/google/protobuf/a;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_1
    check-cast p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->hasIdentity()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->hasIdentity()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x0

    .line 25
    if-eq v1, v2, :cond_2

    .line 26
    .line 27
    return v3

    .line 28
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->hasIdentity()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_3

    .line 47
    .line 48
    return v3

    .line 49
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getOobKeysList()Lcom/google/protobuf/w0;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getOobKeysList()Lcom/google/protobuf/w0;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_4

    .line 62
    .line 63
    return v3

    .line 64
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->hasIdentifier()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->hasIdentifier()Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-eq v1, v2, :cond_5

    .line 73
    .line 74
    return v3

    .line 75
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->hasIdentifier()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_6

    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getIdentifier()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getIdentifier()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-nez v1, :cond_6

    .line 94
    .line 95
    return v3

    .line 96
    :cond_6
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 97
    .line 98
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-nez p0, :cond_7

    .line 105
    .line 106
    return v3

    .line 107
    :cond_7
    return v0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identifier_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getIdentityOrBuilder()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getOobKeys(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public getOobKeysBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/google/protobuf/Q;->t(I)Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getOobKeysCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getOobKeysList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    return-object p0
.end method

.method public bridge synthetic getOobKeysList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getOobKeysList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSerializedSize()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v1, v0}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move v0, v2

    .line 24
    :goto_0
    move v1, v2

    .line 25
    :goto_1
    iget-object v3, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    .line 26
    .line 27
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-ge v2, v3, :cond_2

    .line 32
    .line 33
    iget-object v3, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    .line 34
    .line 35
    invoke-interface {v3, v2}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-static {v3}, Lcom/google/protobuf/I;->computeStringSizeNoTag(Ljava/lang/Object;)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    add-int/2addr v1, v3

    .line 44
    add-int/lit8 v2, v2, 0x1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    add-int/2addr v0, v1

    .line 48
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getOobKeysList()Lcom/google/protobuf/w0;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    add-int/2addr v1, v0

    .line 57
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->bitField0_:I

    .line 58
    .line 59
    and-int/lit8 v0, v0, 0x2

    .line 60
    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    const/4 v0, 0x3

    .line 64
    iget-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identifier_:Ljava/lang/Object;

    .line 65
    .line 66
    invoke-static {v0, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    add-int/2addr v1, v0

    .line 71
    :cond_3
    iget-object v0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    add-int/2addr v0, v1

    .line 78
    iput v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 79
    .line 80
    return v0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIdentity()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    add-int/lit16 v0, v0, 0x30b

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->hasIdentity()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/16 v2, 0x35

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x25

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getOobKeysCount()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-lez v1, :cond_2

    .line 45
    .line 46
    const/16 v1, 0x25

    .line 47
    .line 48
    const/4 v3, 0x2

    .line 49
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getOobKeysList()Lcom/google/protobuf/w0;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->hasIdentifier()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    const/16 v1, 0x25

    .line 69
    .line 70
    const/4 v3, 0x3

    .line 71
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getIdentifier()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    add-int/2addr v0, v1

    .line 84
    :cond_3
    mul-int/lit8 v0, v0, 0x1d

    .line 85
    .line 86
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    add-int/2addr v1, v0

    .line 93
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 94
    .line 95
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;->l()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-class v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    .line 6
    .line 7
    const-class v1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 2

    .line 1
    iget-byte v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->memoizedIsInitialized:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    iput-byte v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->newBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->newBuilderForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->newBuilderForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public writeTo(Lcom/google/protobuf/k;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x2

    .line 22
    if-ge v0, v1, :cond_1

    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->oobKeys_:Lcom/google/protobuf/Q;

    .line 25
    .line 26
    invoke-interface {v1, v0}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {p1, v2, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->bitField0_:I

    .line 37
    .line 38
    and-int/2addr v0, v2

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;->identifier_:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method
