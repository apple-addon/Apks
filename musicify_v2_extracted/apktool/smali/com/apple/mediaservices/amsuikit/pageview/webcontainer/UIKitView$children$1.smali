.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->children()LFj/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "LFj/k<",
        "-",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$children$1"
    f = "UIKitView.kt"
    l = {
        0x135,
        0x137
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LFj/k;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "",
        "<anonymous>",
        "(LFj/k;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->L$0:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(LFj/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFj/k<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LFj/k;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->invoke(LFj/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->L$1:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Ljava/util/Iterator;

    .line 28
    .line 29
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->L$0:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v4, LFj/k;

    .line 32
    .line 33
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, LFj/k;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 45
    .line 46
    invoke-static {v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->access$get_subviews$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)LM0/q;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, LM0/q;->listIterator()Ljava/util/ListIterator;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    move-object v4, p1

    .line 55
    :cond_3
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 66
    .line 67
    iput-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->L$0:Ljava/lang/Object;

    .line 68
    .line 69
    iput-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->L$1:Ljava/lang/Object;

    .line 70
    .line 71
    iput v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->label:I

    .line 72
    .line 73
    invoke-virtual {v4, p1, p0}, LFj/k;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lfi/a;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-ne p1, v0, :cond_3

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_4
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 81
    .line 82
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->access$get_presentedView$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Lz0/t0;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;

    .line 91
    .line 92
    if-eqz p1, :cond_5

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;->getView()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    const/4 v1, 0x0

    .line 99
    iput-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->L$0:Ljava/lang/Object;

    .line 100
    .line 101
    iput-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->L$1:Ljava/lang/Object;

    .line 102
    .line 103
    iput v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;->label:I

    .line 104
    .line 105
    invoke-virtual {v4, p1, p0}, LFj/k;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lfi/a;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    if-ne p0, v0, :cond_5

    .line 110
    .line 111
    :goto_1
    return-object v0

    .line 112
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    return-object p0
.end method
