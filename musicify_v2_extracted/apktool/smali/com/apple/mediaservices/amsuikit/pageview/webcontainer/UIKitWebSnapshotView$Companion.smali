.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;",
        "",
        "<init>",
        "()V",
        "findUIKitImageView",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;",
        "uiKitView",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final findUIKitImageView(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion$findUIKitImageView$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion$findUIKitImageView$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion$findUIKitImageView$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion$findUIKitImageView$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion$findUIKitImageView$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion$findUIKitImageView$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion$findUIKitImageView$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion$findUIKitImageView$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    filled-new-array {p1}, [Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p0}, Lbi/n;->L([Ljava/lang/Object;)LFj/i;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->getSubviews()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Ljava/lang/Iterable;

    .line 64
    .line 65
    invoke-static {p1}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-static {p0, p1}, LFj/t;->J(LFj/i;LFj/i;)LFj/f;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    new-instance p1, LFj/f$a;

    .line 74
    .line 75
    invoke-direct {p1, p0}, LFj/f$a;-><init>(LFj/f;)V

    .line 76
    .line 77
    .line 78
    :cond_3
    invoke-virtual {p1}, LFj/f$a;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    if-eqz p0, :cond_6

    .line 83
    .line 84
    invoke-virtual {p1}, LFj/f$a;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 89
    .line 90
    instance-of v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    .line 91
    .line 92
    if-eqz v1, :cond_5

    .line 93
    .line 94
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    .line 95
    .line 96
    iput v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion$findUIKitImageView$1;->label:I

    .line 97
    .line 98
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;->takeSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-ne p0, p2, :cond_4

    .line 103
    .line 104
    return-object p2

    .line 105
    :cond_4
    :goto_1
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 106
    .line 107
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    const-string p1, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView"

    .line 112
    .line 113
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;

    .line 117
    .line 118
    return-object p0

    .line 119
    :cond_5
    instance-of v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;

    .line 120
    .line 121
    if-eqz v1, :cond_3

    .line 122
    .line 123
    return-object p0

    .line 124
    :cond_6
    const/4 p0, 0x0

    .line 125
    return-object p0
.end method
