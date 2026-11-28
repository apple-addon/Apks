.class public final Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation$Companion;",
        "",
        "<init>",
        "()V",
        "fromByte",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;",
        "byte",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromByte(B)Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewAnimation;->none:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewAnimation;

    .line 2
    .line 3
    iget-byte p0, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewAnimation;->value:B

    .line 4
    .line 5
    if-ne p1, p0, :cond_0

    .line 6
    .line 7
    sget-object p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;->None:Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewAnimation;->pop:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewAnimation;

    .line 11
    .line 12
    iget-byte p0, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewAnimation;->value:B

    .line 13
    .line 14
    if-ne p1, p0, :cond_1

    .line 15
    .line 16
    sget-object p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;->Pop:Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewAnimation;->push:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewAnimation;

    .line 20
    .line 21
    iget-byte p0, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewAnimation;->value:B

    .line 22
    .line 23
    if-ne p1, p0, :cond_2

    .line 24
    .line 25
    sget-object p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;->Push:Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string p1, "animation enum type not found"

    .line 31
    .line 32
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0
.end method
