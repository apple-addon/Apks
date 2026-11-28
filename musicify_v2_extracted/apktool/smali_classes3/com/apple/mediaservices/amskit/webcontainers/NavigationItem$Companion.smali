.class public final Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0008\u0010\u0004\u001a\u00020\u0005H\u0007\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$Companion;",
        "",
        "<init>",
        "()V",
        "make",
        "Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem;",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final make()Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem;
    .locals 2

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/NavigationItem;->make()Lcom/apple/mediaservices/amskit/bindings/NavigationItem;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "make(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/webcontainers/NavigationItem;-><init>(Lcom/apple/mediaservices/amskit/bindings/NavigationItem;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method
