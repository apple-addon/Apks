.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->TrackLifecycle(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "com/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1",
        "Lz0/Q;",
        "",
        "dispose",
        "()V",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $animated$inlined:Z

.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1;->$animated$inlined:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->getEvents$AMSUIKit_release()Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-boolean v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1;->$animated$inlined:Z

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;->viewWillDisappear(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->getEvents$AMSUIKit_release()Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-boolean p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1;->$animated$inlined:Z

    .line 19
    .line 20
    invoke-interface {v0, p0}, Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;->viewDidDisappear(Z)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
