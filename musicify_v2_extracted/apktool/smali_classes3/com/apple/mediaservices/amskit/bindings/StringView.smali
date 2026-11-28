.class public final Lcom/apple/mediaservices/amskit/bindings/StringView;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\u0008\u0013\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001b\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\n\u001a\u00020\u0003H\u0083 J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0006\u0010\u000b\u001a\u00020\u000cR\u0011\u0010\r\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/StringView;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "value",
        "Lorg/bytedeco/javacpp/BytePointer;",
        "size",
        "",
        "<init>",
        "(Lorg/bytedeco/javacpp/BytePointer;I)V",
        "allocate",
        "",
        "data",
        "getData",
        "",
        "string",
        "",
        "getString",
        "()Ljava/lang/String;",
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
        "string_view"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "std"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "string_view"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StringView;->Companion:Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lorg/bytedeco/javacpp/BytePointer;I)V
    .locals 0
    .annotation build Lcom/apple/mediaservices/amskit/bindings/DangerousSharedMemoryApi;
    .end annotation

    .line 2
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/StringView;->allocate(Lorg/bytedeco/javacpp/BytePointer;I)V

    return-void
.end method

.method public synthetic constructor <init>(Lorg/bytedeco/javacpp/BytePointer;ILkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/StringView;-><init>(Lorg/bytedeco/javacpp/BytePointer;I)V

    return-void
.end method

.method private final native allocate(Lorg/bytedeco/javacpp/BytePointer;I)V
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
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

.method private final native size()I
.end method


# virtual methods
.method public final getData()[B
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v0, v0, [B

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->data()Lorg/bytedeco/javacpp/BytePointer;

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

.method public final getString()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getData()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LGj/w;->w([B)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
