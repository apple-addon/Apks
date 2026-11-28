.class public final Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "GroupSessionIdentityShareMessageProtobuf"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;
    }
.end annotation


# static fields
.field private static final DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

.field public static final IDENTITY_FIELD_NUMBER:I = 0x1

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final serialVersionUID:J


# instance fields
.field private bitField0_:I

.field private identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

.field private memoizedIsInitialized:B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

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
    iput-byte v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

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
    iput-byte p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 7
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;-><init>()V

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    sget-object v0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 10
    new-instance v0, Lcom/google/protobuf/M0$a;

    invoke-direct {v0}, Lcom/google/protobuf/M0$a;-><init>()V

    const/4 v1, 0x0

    :cond_0
    :goto_0
    if-nez v1, :cond_5

    .line 11
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    const/16 v4, 0xa

    if-eq v2, v4, :cond_2

    .line 12
    invoke-virtual {p0, p1, v0, p2, v2}, Lcom/google/protobuf/I;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/M0$a;Lcom/google/protobuf/x;I)Z

    move-result v2

    if-nez v2, :cond_0

    :cond_1
    move v1, v3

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

    .line 13
    :cond_2
    iget v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->bitField0_:I

    and-int/2addr v2, v3

    if-eqz v2, :cond_3

    .line 14
    iget-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    invoke-virtual {v2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object v2

    goto :goto_1

    :cond_3
    const/4 v2, 0x0

    .line 15
    :goto_1
    sget-object v4, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-virtual {p1, v4, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v4

    check-cast v4, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    iput-object v4, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    if-eqz v2, :cond_4

    .line 16
    invoke-virtual {v2, v4}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    .line 17
    invoke-virtual {v2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 18
    :cond_4
    iget v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->bitField0_:I

    or-int/2addr v2, v3

    iput v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 19
    :goto_2
    :try_start_1
    new-instance p2, Lcom/google/protobuf/L;

    invoke-direct {p2, p1}, Lcom/google/protobuf/L;-><init>(Ljava/io/IOException;)V

    .line 20
    iput-object p0, p2, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 21
    throw p2

    .line 22
    :goto_3
    iput-object p0, p1, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 23
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    :goto_4
    invoke-virtual {v0}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    move-result-object p2

    iput-object p2, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 25
    invoke-virtual {p0}, Lcom/google/protobuf/I;->makeExtensionsImmutable()V

    .line 26
    throw p1

    .line 27
    :cond_5
    invoke-virtual {v0}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    move-result-object p1

    iput-object p1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 28
    invoke-virtual {p0}, Lcom/google/protobuf/I;->makeExtensionsImmutable()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;-><init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic access$1500()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$1600(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;)Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;->e()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static newBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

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
    instance-of v1, p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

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
    check-cast p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->hasIdentity()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->hasIdentity()Z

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->hasIdentity()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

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
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 50
    .line 51
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-nez p0, :cond_4

    .line 58
    .line 59
    return v3

    .line 60
    :cond_4
    return v0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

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
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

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

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSerializedSize()I
    .locals 2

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
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v1, v0}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    :goto_0
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, v0

    .line 30
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 31
    .line 32
    return v1
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasIdentity()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->hasIdentity()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    const/16 v1, 0x25

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    const/16 v3, 0x35

    .line 26
    .line 27
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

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
    mul-int/lit8 v0, v0, 0x1d

    .line 41
    .line 42
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    add-int/2addr v1, v0

    .line 49
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 50
    .line 51
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;->f()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-class v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    .line 6
    .line 7
    const-class v1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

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
    iget-byte v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->memoizedIsInitialized:B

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
    iput-byte v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->newBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->newBuilderForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->newBuilderForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public writeTo(Lcom/google/protobuf/k;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareMessageProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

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
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
