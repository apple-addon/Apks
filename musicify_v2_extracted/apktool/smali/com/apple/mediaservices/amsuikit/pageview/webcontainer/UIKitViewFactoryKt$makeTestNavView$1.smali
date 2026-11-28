.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1;
.super Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt;->makeTestNavView(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0017\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "com/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "",
        "Render",
        "(Lz0/n;I)V",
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


# instance fields
.field final synthetic $pageInfo:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;

.field final synthetic $viewStack:Ljava/util/Stack;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Stack<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;",
            "Ljava/util/Stack<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1;->$pageInfo:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1;->$viewStack:Ljava/util/Stack;

    .line 4
    .line 5
    const/4 v4, 0x7

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    move-object v0, p0

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;ILkotlin/jvm/internal/g;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public Render(Lz0/n;I)V
    .locals 9

    .line 1
    const v0, 0x6a840cd3

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    sget-object v0, Lz0/V;->a:Lz0/S;

    .line 16
    .line 17
    invoke-interface {p1}, Lz0/n;->p()Lei/e;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lz0/e1;

    .line 22
    .line 23
    invoke-direct {v1, v0}, Lz0/e1;-><init>(Lei/e;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    move-object v0, v1

    .line 30
    :cond_0
    check-cast v0, LNj/G;

    .line 31
    .line 32
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1;

    .line 33
    .line 34
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1;->$pageInfo:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1;->$viewStack:Ljava/util/Stack;

    .line 37
    .line 38
    invoke-direct {v1, p0, v2, v3, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;LNj/G;)V

    .line 39
    .line 40
    .line 41
    const v0, 0x62ab5588

    .line 42
    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    invoke-static {v0, v2, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    shl-int/lit8 p2, p2, 0x6

    .line 50
    .line 51
    and-int/lit16 p2, p2, 0x380

    .line 52
    .line 53
    or-int/lit8 v7, p2, 0x30

    .line 54
    .line 55
    const/4 v8, 0x1

    .line 56
    const/4 v4, 0x0

    .line 57
    move-object v3, p0

    .line 58
    move-object v6, p1

    .line 59
    invoke-virtual/range {v3 .. v8}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderFrame(LO0/i;Loi/p;Lz0/n;II)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v6}, Lz0/n;->J()V

    .line 63
    .line 64
    .line 65
    return-void
.end method
