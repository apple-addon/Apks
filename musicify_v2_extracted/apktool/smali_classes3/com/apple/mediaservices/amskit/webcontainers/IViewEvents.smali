.class public interface abstract Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents$None;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008f\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0008\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0008\u0010\t\u001a\u00020\u0003H\u0016\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u000b\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;",
        "",
        "viewWillAppear",
        "",
        "animated",
        "",
        "viewDidAppear",
        "viewWillDisappear",
        "viewDidDisappear",
        "viewSafeAreaInsetsDidChange",
        "None",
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


# static fields
.field public static final None:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents$None;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents$None;->$$INSTANCE:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents$None;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;->None:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents$None;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public viewDidAppear(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public viewDidDisappear(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public viewSafeAreaInsetsDidChange()V
    .locals 0

    .line 1
    return-void
.end method

.method public viewWillAppear(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public viewWillDisappear(Z)V
    .locals 0

    .line 1
    return-void
.end method
