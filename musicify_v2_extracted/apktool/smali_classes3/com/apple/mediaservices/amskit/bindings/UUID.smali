.class public final Lcom/apple/mediaservices/amskit/bindings/UUID;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u0008\u0001\u0018\u00002\u00020\u0001B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\u0011\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0087 \u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/UUID;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "uuid",
        "Ljava/util/UUID;",
        "<init>",
        "(Ljava/util/UUID;)V",
        "allocate",
        "",
        "toString",
        "",
        "encloseInBraces",
        "",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "UUID/Java/JNIUUID.hpp"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/util/UUID;)V
    .locals 1

    .line 1
    const-string v0, "uuid"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/UUID;->allocate(Ljava/util/UUID;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private final native allocate(Ljava/util/UUID;)V
    .param p1    # Ljava/util/UUID;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        .end annotation
    .end param
.end method


# virtual methods
.method public final native toString(Z)Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method
