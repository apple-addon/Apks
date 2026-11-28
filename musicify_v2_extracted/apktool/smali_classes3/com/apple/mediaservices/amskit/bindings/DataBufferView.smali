.class public final Lcom/apple/mediaservices/amskit/bindings/DataBufferView;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/DataBufferView$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0019\u0008\u0013\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0004\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u000c2\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\u001d\u0010\u000b\u001a\u00020\u000c2\u0008\u0008\u0001\u0010\r\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\tH\u0082 J\t\u0010\r\u001a\u00020\u0007H\u0083 J\t\u0010\u0008\u001a\u00020\tH\u0086 J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0008\u0010\u0010\u001a\u00020\u0011H\u0007\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "dataBuffer",
        "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)V",
        "value",
        "Lorg/bytedeco/javacpp/BytePointer;",
        "size",
        "",
        "(Lorg/bytedeco/javacpp/BytePointer;I)V",
        "allocate",
        "",
        "data",
        "getData",
        "",
        "getDataAsByteBuffer",
        "Ljava/nio/ByteBuffer;",
        "Companion",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "DataBufferView"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Data Storage/Any.hpp"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/DataBufferView$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/DataBufferView$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->Companion:Lcom/apple/mediaservices/amskit/bindings/DataBufferView$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)V
    .locals 1

    const-string v0, "dataBuffer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 3
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->allocate(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)V

    return-void
.end method

.method private constructor <init>(Lorg/bytedeco/javacpp/BytePointer;I)V
    .locals 0
    .annotation build Lcom/apple/mediaservices/amskit/bindings/DangerousSharedMemoryApi;
    .end annotation

    .line 4
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->allocate(Lorg/bytedeco/javacpp/BytePointer;I)V

    return-void
.end method

.method public synthetic constructor <init>(Lorg/bytedeco/javacpp/BytePointer;ILkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;-><init>(Lorg/bytedeco/javacpp/BytePointer;I)V

    return-void
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
.end method

.method private final native allocate(Lorg/bytedeco/javacpp/BytePointer;I)V
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const char*"
            }
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::size_t"
            }
        .end annotation
    .end param
.end method

.method private final native data()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "signed char *"
        }
    .end annotation
.end method


# virtual methods
.method public final getData()[B
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v0, v0, [B

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->data()Lorg/bytedeco/javacpp/BytePointer;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :try_start_0
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/BytePointer;->get([B)Lorg/bytedeco/javacpp/BytePointer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 20
    :catchall_1
    move-exception v1

    .line 21
    invoke-static {p0, v0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    throw v1
.end method

.method public final getDataAsByteBuffer()Ljava/nio/ByteBuffer;
    .locals 3
    .annotation build Lcom/apple/mediaservices/amskit/bindings/DangerousSharedMemoryApi;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->data()Lorg/bytedeco/javacpp/BytePointer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->size()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    int-to-long v1, p0

    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/bytedeco/javacpp/BytePointer;->capacity(J)Lorg/bytedeco/javacpp/BytePointer;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0, v1, v2}, Lorg/bytedeco/javacpp/BytePointer;->limit(J)Lorg/bytedeco/javacpp/BytePointer;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->asByteBuffer()Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    .line 21
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 23
    .line 24
    .line 25
    const-string v0, "use(...)"

    .line 26
    .line 27
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-object p0

    .line 31
    :catchall_0
    move-exception p0

    .line 32
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 33
    :catchall_1
    move-exception v1

    .line 34
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    throw v1
.end method

.method public final native size()I
.end method
