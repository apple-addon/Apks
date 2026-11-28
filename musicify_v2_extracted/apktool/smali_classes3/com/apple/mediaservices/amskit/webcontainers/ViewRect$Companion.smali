.class public final Lcom/apple/mediaservices/amskit/webcontainers/ViewRect$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect$Companion;",
        "",
        "<init>",
        "()V",
        "empty",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRect$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final empty()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;
    .locals 4

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;

    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, v1, v2}, Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;-><init>(DD)V

    .line 8
    .line 9
    .line 10
    new-instance v3, Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;

    .line 11
    .line 12
    invoke-direct {v3, v1, v2, v1, v2}, Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;-><init>(DD)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, v0, v3}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method
