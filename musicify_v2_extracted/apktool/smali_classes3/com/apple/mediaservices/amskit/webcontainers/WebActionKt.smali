.class public final Lcom/apple/mediaservices/amskit/webcontainers/WebActionKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a3\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
        "jsObject",
        "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;",
        "context",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;",
        "nativeWrapper",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;)Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;",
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
.method public static final nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;)Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;
    .locals 7

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsObject"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "context"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "scope"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "amsKit"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;

    .line 27
    .line 28
    move-object v6, p0

    .line 29
    move-object v2, p1

    .line 30
    move-object v3, p2

    .line 31
    move-object v4, p3

    .line 32
    move-object v5, p4

    .line 33
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method
