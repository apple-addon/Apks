.class public Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;
.super Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0011\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0017\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R\u001f\u0010\u000c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00158\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;",
        "view",
        "<init>",
        "(LNj/G;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;)V",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "removeSnapshot",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "imageView",
        "",
        "updateSnapshot",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V",
        "Render",
        "(Lz0/n;I)V",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Lz0/t0;",
        "Lz0/t0;",
        "getImageView",
        "()Lz0/t0;",
        "Companion",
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;


# instance fields
.field private final imageView:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;",
            ">;"
        }
    .end annotation
.end field

.field private final scope:LNj/G;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;->$stable:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(LNj/G;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;)V
    .locals 7

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v5, 0x7

    .line 10
    const/4 v6, 0x0

    .line 11
    move-object v1, p0

    .line 12
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;ILkotlin/jvm/internal/g;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;->scope:LNj/G;

    .line 16
    .line 17
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iput-object p0, v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;->imageView:Lz0/t0;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public Render(Lz0/n;I)V
    .locals 9

    .line 1
    const v0, -0x4be6c961

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Render$1;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Render$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;)V

    .line 10
    .line 11
    .line 12
    const v1, -0x6e487476

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-static {v1, v2, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    shl-int/lit8 p2, p2, 0x6

    .line 21
    .line 22
    and-int/lit16 p2, p2, 0x380

    .line 23
    .line 24
    or-int/lit8 v7, p2, 0x30

    .line 25
    .line 26
    const/4 v8, 0x1

    .line 27
    const/4 v4, 0x0

    .line 28
    move-object v3, p0

    .line 29
    move-object v6, p1

    .line 30
    invoke-virtual/range {v3 .. v8}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderFrame(LO0/i;Loi/p;Lz0/n;II)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v6}, Lz0/n;->J()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final getImageView()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;->imageView:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public removeSnapshot()Lcom/apple/mediaservices/amskit/webcontainers/IView;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;->imageView:Lz0/t0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method public updateSnapshot(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V
    .locals 3

    .line 1
    const-string v0, "imageView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;->scope:LNj/G;

    .line 11
    .line 12
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$updateSnapshot$2;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$updateSnapshot$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;Lcom/apple/mediaservices/amskit/webcontainers/IView;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x3

    .line 19
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 24
    .line 25
    const-string p1, "only UIKitImageView can be used with a snapshot view"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0
.end method
