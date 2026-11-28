.class public final Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$Factory;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u000eB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J1\u0010\u000c\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\t0\u0006j\u0002`\u000b2\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "androidContext",
        "Lkotlin/Function2;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;",
        "makeFactory",
        "(Landroid/content/Context;)Loi/p;",
        "Factory",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final makeFactory(Landroid/content/Context;)Loi/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Loi/p<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
            ">;>;"
        }
    .end annotation

    .line 1
    const-string p0, "androidContext"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$makeFactory$1;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$Factory;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$Factory;-><init>(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$makeFactory$1;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method
