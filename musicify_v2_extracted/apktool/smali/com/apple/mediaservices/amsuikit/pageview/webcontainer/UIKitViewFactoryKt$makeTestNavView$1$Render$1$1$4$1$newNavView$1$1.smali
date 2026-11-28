.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1;->invoke(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1"
    f = "UIKitViewFactory.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $pageInfo:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;

.field final synthetic $this_apply:Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

.field final synthetic $view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->$this_apply:Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->$view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->$pageInfo:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->$this_apply:Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->$view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->$pageInfo:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->$this_apply:Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->$view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1;->$pageInfo:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;->push()Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p1, v0, p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;->swapTo(Lcom/apple/mediaservices/amskit/webcontainers/IView;Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0
.end method
