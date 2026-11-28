.class public final Lcom/apple/mediaservices/amskit/webcontainers/IWebHandlerKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/bindings/IWebHandler;",
        "nativeWrapper",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/IWebHandler;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/IWebHandler;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scope"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;

    .line 12
    .line 13
    invoke-direct {v0, p1, p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;-><init>(LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
