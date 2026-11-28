.class public final Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/Chrono;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Seconds"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\u0008H\u0082 J\u0013\u0010\u0007\u001a\u00020\u00082\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\t\u001a\u00020\u0005H\u0086 \u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "seconds",
        "",
        "(J)V",
        "allocate",
        "",
        "count",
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
        "std::chrono::seconds"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;->allocate()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;->allocate(J)V

    return-void
.end method

.method private final native allocate()V
.end method

.method private final native allocate(J)V
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method


# virtual methods
.method public final native count()J
.end method
