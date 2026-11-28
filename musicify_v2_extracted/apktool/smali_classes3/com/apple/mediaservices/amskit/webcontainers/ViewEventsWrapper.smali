.class final Lcom/apple/mediaservices/amskit/webcontainers/ViewEventsWrapper;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0010\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000c\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0008\u0010\u000f\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewEventsWrapper;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)V",
        "getInternal",
        "()Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;",
        "viewWillAppear",
        "",
        "animated",
        "",
        "viewDidAppear",
        "viewWillDisappear",
        "viewDidDisappear",
        "viewSafeAreaInsetsDidChange",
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


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewEventsWrapper;->internal:Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getInternal()Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewEventsWrapper;->internal:Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;

    .line 2
    .line 3
    return-object p0
.end method

.method public viewDidAppear(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewEventsWrapper;->internal:Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;->viewDidAppear(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public viewDidDisappear(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewEventsWrapper;->internal:Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;->viewDidDisappear(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public viewSafeAreaInsetsDidChange()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewEventsWrapper;->internal:Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;->viewSafeAreaInsetsDidChange()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public viewWillAppear(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewEventsWrapper;->internal:Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;->viewWillAppear(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public viewWillDisappear(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewEventsWrapper;->internal:Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;->viewWillDisappear(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
