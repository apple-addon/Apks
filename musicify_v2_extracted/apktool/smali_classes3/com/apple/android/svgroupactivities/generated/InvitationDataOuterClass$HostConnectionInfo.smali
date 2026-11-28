.class public final Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfoOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "HostConnectionInfo"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    }
.end annotation


# static fields
.field private static final DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

.field public static final HANDLE_FIELD_NUMBER:I = 0x2

.field private static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;",
            ">;"
        }
    .end annotation
.end field

.field public static final PUBLICKEY_FIELD_NUMBER:I = 0x1

.field private static final serialVersionUID:J


# instance fields
.field private volatile handle_:Ljava/lang/Object;

.field private memoizedIsInitialized:B

.field private publicKey_:Lcom/google/protobuf/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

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
    iput-byte v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->memoizedIsInitialized:B

    .line 7
    sget-object v0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->publicKey_:Lcom/google/protobuf/h;

    .line 8
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->handle_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;-><init>(Lcom/google/protobuf/I$b;)V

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
    iput-byte p1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->memoizedIsInitialized:B

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 9
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;-><init>()V

    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    sget-object v0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 12
    new-instance v0, Lcom/google/protobuf/M0$a;

    invoke-direct {v0}, Lcom/google/protobuf/M0$a;-><init>()V

    const/4 v1, 0x0

    :cond_0
    :goto_0
    if-nez v1, :cond_4

    .line 13
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    const/16 v4, 0xa

    if-eq v2, v4, :cond_3

    const/16 v4, 0x12

    if-eq v2, v4, :cond_2

    .line 14
    invoke-virtual {p0, p1, v0, p2, v2}, Lcom/google/protobuf/I;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/M0$a;Lcom/google/protobuf/x;I)Z

    move-result v2

    if-nez v2, :cond_0

    :cond_1
    move v1, v3

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    .line 15
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->E()Ljava/lang/String;

    move-result-object v2

    .line 16
    iput-object v2, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->handle_:Ljava/lang/Object;

    goto :goto_0

    .line 17
    :cond_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->publicKey_:Lcom/google/protobuf/h;
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 18
    :goto_1
    :try_start_1
    new-instance p2, Lcom/google/protobuf/L;

    invoke-direct {p2, p1}, Lcom/google/protobuf/L;-><init>(Ljava/io/IOException;)V

    .line 19
    iput-object p0, p2, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 20
    throw p2

    .line 21
    :goto_2
    iput-object p0, p1, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 22
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    :goto_3
    invoke-virtual {v0}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    move-result-object p2

    iput-object p2, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 24
    invoke-virtual {p0}, Lcom/google/protobuf/I;->makeExtensionsImmutable()V

    .line 25
    throw p1

    .line 26
    :cond_4
    invoke-virtual {v0}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    move-result-object p1

    iput-object p1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 27
    invoke-virtual {p0}, Lcom/google/protobuf/I;->makeExtensionsImmutable()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;-><init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->handle_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$000()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$100(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;)Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/google/protobuf/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/google/protobuf/b;->checkByteStringIsUtf8(Lcom/google/protobuf/h;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic b(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->handle_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic c(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->publicKey_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic d()Lcom/google/protobuf/s0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->a()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static newBuilder()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->toBuilder()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->toBuilder()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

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
    instance-of v1, p1, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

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
    check-cast p1, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getPublicKey()Lcom/google/protobuf/h;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getPublicKey()Lcom/google/protobuf/h;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x0

    .line 29
    if-nez v1, :cond_2

    .line 30
    .line 31
    return v2

    .line 32
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getHandle()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getHandle()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_3

    .line 45
    .line 46
    return v2

    .line 47
    :cond_3
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 48
    .line 49
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_4

    .line 56
    .line 57
    return v2

    .line 58
    :cond_4
    return v0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    move-result-object p0

    return-object p0
.end method

.method public getHandle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->handle_:Ljava/lang/Object;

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
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->handle_:Ljava/lang/Object;

    .line 22
    .line 23
    return-object v0
.end method

.method public getHandleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->handle_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->handle_:Ljava/lang/Object;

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

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPublicKey()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->publicKey_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSerializedSize()I
    .locals 3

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
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->publicKey_:Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/google/protobuf/h;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->publicKey_:Lcom/google/protobuf/h;

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    :goto_0
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->handle_:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-static {v1}, Lcom/google/protobuf/I;->isStringEmpty(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_2

    .line 31
    .line 32
    const/4 v1, 0x2

    .line 33
    iget-object v2, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->handle_:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-static {v1, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_2
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    add-int/2addr v1, v0

    .line 47
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 48
    .line 49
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

.method public hashCode()I
    .locals 2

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
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getDescriptor()Lcom/google/protobuf/q$b;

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
    mul-int/lit8 v0, v0, 0x25

    .line 17
    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    mul-int/lit8 v0, v0, 0x35

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getPublicKey()Lcom/google/protobuf/h;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    add-int/2addr v1, v0

    .line 31
    mul-int/lit8 v1, v1, 0x25

    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x2

    .line 34
    .line 35
    mul-int/lit8 v1, v1, 0x35

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getHandle()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    add-int/2addr v0, v1

    .line 46
    mul-int/lit8 v0, v0, 0x1d

    .line 47
    .line 48
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 49
    .line 50
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    add-int/2addr v1, v0

    .line 55
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 56
    .line 57
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->b()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-class v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    .line 6
    .line 7
    const-class v1, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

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
    iget-byte v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->memoizedIsInitialized:B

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
    iput-byte v1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->newBuilder()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->newBuilderForType()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->newBuilderForType()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->toBuilder()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->toBuilder()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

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
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->publicKey_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/h;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->publicKey_:Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->handle_:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/google/protobuf/I;->isStringEmpty(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->handle_:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
