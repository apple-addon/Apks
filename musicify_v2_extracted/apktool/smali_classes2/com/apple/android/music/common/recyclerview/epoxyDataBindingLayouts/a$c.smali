.class public final Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->e(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;)V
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
    c = "com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsets$invalidateItemDecorationsOnAdapterChange$2"
    f = "EpoxyAppInsets.kt"
    l = {
        0x1b2
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic c:Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;

.field public final synthetic d:Landroidx/lifecycle/C;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;Landroidx/lifecycle/C;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;",
            "Landroidx/lifecycle/C;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->c:Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->d:Landroidx/lifecycle/C;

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
    new-instance p1, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->c:Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->d:Landroidx/lifecycle/C;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;Landroidx/lifecycle/C;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iput v2, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->a:I

    .line 28
    .line 29
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    new-instance p1, LNj/l;

    .line 39
    .line 40
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-direct {p1, v2, v1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, LNj/l;->s()V

    .line 48
    .line 49
    .line 50
    new-instance v1, Lcom/apple/android/music/common/views/e;

    .line 51
    .line 52
    invoke-direct {v1, v3, p1}, Lcom/apple/android/music/common/views/e;-><init>(Landroidx/recyclerview/widget/RecyclerView;LNj/l;)V

    .line 53
    .line 54
    .line 55
    new-instance v2, Lcom/apple/android/music/common/views/d;

    .line 56
    .line 57
    invoke-direct {v2, v3, v1}, Lcom/apple/android/music/common/views/d;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/common/views/e;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v2}, LNj/l;->u(Loi/l;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, v1}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroidx/recyclerview/widget/RecyclerView$p;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, LNj/l;->r()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v0, :cond_3

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    :goto_0
    if-ne p1, v0, :cond_4

    .line 76
    .line 77
    return-object v0

    .line 78
    :cond_4
    :goto_1
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_5

    .line 83
    .line 84
    iget-object v0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->c:Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->t(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 87
    .line 88
    .line 89
    new-instance v1, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;

    .line 90
    .line 91
    invoke-direct {v1, p1, v0, v3, v3}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 92
    .line 93
    .line 94
    iget-object p0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->d:Landroidx/lifecycle/C;

    .line 95
    .line 96
    invoke-interface {p0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1, v1}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 101
    .line 102
    .line 103
    new-instance p1, LSa/q;

    .line 104
    .line 105
    const/4 v0, 0x2

    .line 106
    invoke-direct {p1, v1, v0, p0}, LSa/q;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    const v0, 0x7f0a0a96

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    instance-of v0, v3, Lc8/i;

    .line 116
    .line 117
    if-eqz v0, :cond_5

    .line 118
    .line 119
    move-object v0, v3

    .line 120
    check-cast v0, Lc8/i;

    .line 121
    .line 122
    new-instance v1, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$a;

    .line 123
    .line 124
    invoke-direct {v1, p1, v3, p0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$a;-><init>(LSa/q;Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v0, v1}, Lc8/i;->setAdapterChangedListener(Lc8/d;)V

    .line 128
    .line 129
    .line 130
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object p0
.end method
