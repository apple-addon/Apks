.class public final Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/DataBuffer$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0006B\u0011\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0008J\u001a\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0001\u0010\t\u001a\u00020\u0004H\u0082 \u00a2\u0006\u0004\u0008\u000b\u0010\u0006J\"\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0001\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082 \u00a2\u0006\u0004\u0008\u000b\u0010\u0010J\u0010\u0010\u000b\u001a\u00020\nH\u0082 \u00a2\u0006\u0004\u0008\u000b\u0010\u0003J\u0010\u0010\r\u001a\u00020\u0011H\u0083 \u00a2\u0006\u0004\u0008\r\u0010\u0012J\u0010\u0010\u000f\u001a\u00020\u000eH\u0082 \u00a2\u0006\u0004\u0008\u000f\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J-\u0010\u001c\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00028\u00000\u0019H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "",
        "value",
        "(Ljava/lang/String;)V",
        "",
        "([B)V",
        "str",
        "",
        "allocate",
        "Ljava/nio/ByteBuffer;",
        "data",
        "",
        "size",
        "(Ljava/nio/ByteBuffer;I)V",
        "Lorg/bytedeco/javacpp/BytePointer;",
        "()Lorg/bytedeco/javacpp/BytePointer;",
        "()I",
        "intoString",
        "()Ljava/lang/String;",
        "getData",
        "()[B",
        "T",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;",
        "cb",
        "asDataBufferView",
        "(Loi/l;)Ljava/lang/Object;",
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
        "DataBuffer"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Data Storage/Any.hpp",
        "AMSKit/Android/library/src/main/cpp/StringUtils.hpp"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/DataBuffer$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/DataBuffer$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->Companion:Lcom/apple/mediaservices/amskit/bindings/DataBuffer$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->allocate()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->allocate(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>([B)V
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 6
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v0

    const-string v1, "wrap(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    array-length p1, p1

    invoke-direct {p0, v0, p1}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->allocate(Ljava/nio/ByteBuffer;I)V

    return-void
.end method

.method public static final synthetic access$dataBufferToString(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->dataBufferToString(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final native allocate()V
.end method

.method private final native allocate(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method private final native allocate(Ljava/nio/ByteBuffer;I)V
    .param p1    # Ljava/nio/ByteBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const char*"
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

.method private static final native dataBufferToString(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Ljava/lang/String;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method private final native size()I
.end method


# virtual methods
.method public final asDataBufferView(Loi/l;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "cb"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;-><init>(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 21
    :catchall_1
    move-exception p1

    .line 22
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public final getData()[B
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v0, v0, [B

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->data()Lorg/bytedeco/javacpp/BytePointer;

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

.method public final intoString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->Companion:Lcom/apple/mediaservices/amskit/bindings/DataBuffer$Companion;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer$Companion;->access$dataBufferToString(Lcom/apple/mediaservices/amskit/bindings/DataBuffer$Companion;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
