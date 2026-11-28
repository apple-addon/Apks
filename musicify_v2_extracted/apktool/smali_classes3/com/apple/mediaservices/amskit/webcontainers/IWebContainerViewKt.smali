.class public final Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerViewKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidWebContainerView;",
        "nativeWrapper",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/AndroidWebContainerView;",
        "Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;",
        "unwrap",
        "(Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;)Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;",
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
.method public static final nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/AndroidWebContainerView;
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
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebContainerViewAdaptor;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebContainerViewAdaptor;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;LNj/G;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static final unwrap(Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;)Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;->Companion:Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;->getInternalView(Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;)Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
