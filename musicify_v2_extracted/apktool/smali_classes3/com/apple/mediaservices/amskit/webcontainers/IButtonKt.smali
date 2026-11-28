.class public final Lcom/apple/mediaservices/amskit/webcontainers/IButtonKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u000c\u0010\u0003\u001a\u00020\u0002*\u00020\u0004H\u0000\u00a8\u0006\u0005"
    }
    d2 = {
        "nativeWrapper",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidButton;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IButton;",
        "unwrap",
        "Lcom/apple/mediaservices/amskit/bindings/IButton;",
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
.method public static final nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IButton;)Lcom/apple/mediaservices/amskit/bindings/AndroidButton;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/IButtonWrapper;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/webcontainers/IButtonWrapper;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/IButton;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final unwrap(Lcom/apple/mediaservices/amskit/bindings/IButton;)Lcom/apple/mediaservices/amskit/webcontainers/IButton;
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
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;->getInternalView(Lcom/apple/mediaservices/amskit/bindings/IView;)Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "null cannot be cast to non-null type com.apple.mediaservices.amskit.webcontainers.IButton"

    .line 13
    .line 14
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/IButton;

    .line 18
    .line 19
    return-object p0
.end method
