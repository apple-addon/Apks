.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWindow;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IWindow;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWindow;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;",
        "<init>",
        "()V",
        "windowScene",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;",
        "getWindowScene",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final windowScene:Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWindowScene;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWindowScene;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWindow;->windowScene:Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getWindowScene()Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWindow;->windowScene:Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;

    .line 2
    .line 3
    return-object p0
.end method
