.class public final Lcom/apple/android/music/common/fragment/l;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "com.apple.android.music.common.fragment.MusicContentFragment$PlayerListener$handleStateChange$1"
    f = "MusicContentFragment.kt"
    l = {
        0x6ee,
        0x784
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/fragment/MusicContentFragment;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/fragment/l;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/l;->b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/common/fragment/l;->c:Z

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance p1, Lcom/apple/android/music/common/fragment/l;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/l;->b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/common/fragment/l;->c:Z

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/common/fragment/l;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;ZLkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/fragment/l;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/fragment/l;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/fragment/l;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/common/fragment/l;->b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v4, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto/16 :goto_3

    .line 19
    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iput v4, p0, Lcom/apple/android/music/common/fragment/l;->a:I

    .line 36
    .line 37
    invoke-static {v2, p0}, Lcom/apple/android/music/common/views/G;->i(Landroidx/fragment/app/o;Lgi/i;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-ne p1, v0, :cond_3

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    :goto_0
    check-cast p1, Landroidx/lifecycle/C;

    .line 45
    .line 46
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    sget-object v6, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 51
    .line 52
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 53
    .line 54
    sget-object p1, LUj/q;->a:LOj/e;

    .line 55
    .line 56
    invoke-virtual {p1}, LOj/e;->z0()LOj/e;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    invoke-interface {p0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v8, p1}, LNj/C;->o0(Lei/e;)Z

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    iget-boolean p1, p0, Lcom/apple/android/music/common/fragment/l;->c:Z

    .line 69
    .line 70
    if-nez v7, :cond_6

    .line 71
    .line 72
    invoke-virtual {v5}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    sget-object v9, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 77
    .line 78
    if-eq v1, v9, :cond_5

    .line 79
    .line 80
    invoke-virtual {v5}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1, v6}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-ltz v1, :cond_6

    .line 89
    .line 90
    invoke-static {}, LA/b;->g()Z

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    if-eqz p0, :cond_4

    .line 95
    .line 96
    if-eqz p1, :cond_4

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    const/4 v4, 0x0

    .line 100
    :goto_1
    invoke-static {v2, v4}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->j1(Lcom/apple/android/music/common/fragment/MusicContentFragment;Z)V

    .line 101
    .line 102
    .line 103
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_5
    new-instance p0, Landroidx/lifecycle/y;

    .line 107
    .line 108
    const/4 p1, 0x0

    .line 109
    invoke-direct {p0, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw p0

    .line 113
    :cond_6
    new-instance v9, Lcom/apple/android/music/common/fragment/l$a;

    .line 114
    .line 115
    invoke-direct {v9, v2, p1}, Lcom/apple/android/music/common/fragment/l$a;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Z)V

    .line 116
    .line 117
    .line 118
    iput v3, p0, Lcom/apple/android/music/common/fragment/l;->a:I

    .line 119
    .line 120
    move-object v10, p0

    .line 121
    invoke-static/range {v5 .. v10}, Landroidx/lifecycle/k0;->a(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;ZLOj/e;Loi/a;Lgi/i;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    if-ne p0, v0, :cond_7

    .line 126
    .line 127
    :goto_2
    return-object v0

    .line 128
    :cond_7
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0
.end method
