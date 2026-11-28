.class public Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;
.super Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0008\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0004J\u000f\u0010\u0008\u001a\u00020\u0005H\u0017\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR\u001a\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0010R$\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00118V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;",
        "<init>",
        "()V",
        "",
        "startAnimating",
        "stopAnimating",
        "Render",
        "(Lz0/n;I)V",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;",
        "activityIndicatorView",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;",
        "Lz0/t0;",
        "",
        "doAnimate",
        "Lz0/t0;",
        "",
        "_message",
        "value",
        "getMessage",
        "()Ljava/lang/String;",
        "setMessage",
        "(Ljava/lang/String;)V",
        "message",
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
.field private final _message:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final activityIndicatorView:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

.field private final doAnimate:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v2, 0x0

    .line 2
    const/4 v3, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v4, 0x7

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;ILkotlin/jvm/internal/g;)V

    .line 8
    .line 9
    .line 10
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->activityIndicatorView:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    .line 16
    .line 17
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 18
    .line 19
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iput-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->doAnimate:Lz0/t0;

    .line 24
    .line 25
    const-string p0, ""

    .line 26
    .line 27
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iput-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->_message:Lz0/t0;

    .line 32
    .line 33
    return-void
.end method

.method public static final synthetic access$getActivityIndicatorView$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->activityIndicatorView:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getDoAnimate$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;)Lz0/t0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->doAnimate:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_message$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;)Lz0/t0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->_message:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public Render(Lz0/n;I)V
    .locals 9

    .line 1
    const v0, 0x1c06950d

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView$Render$1;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView$Render$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;)V

    .line 10
    .line 11
    .line 12
    const v1, -0x1a11b248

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

.method public getMessage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->_message:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public setMessage(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->_message:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public startAnimating()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->doAnimate:Lz0/t0;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->activityIndicatorView:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;->startAnimating()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public stopAnimating()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->doAnimate:Lz0/t0;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->activityIndicatorView:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;->stopAnimating()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
