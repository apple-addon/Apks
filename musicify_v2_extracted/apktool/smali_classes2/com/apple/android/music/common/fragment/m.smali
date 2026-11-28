.class public final Lcom/apple/android/music/common/fragment/m;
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
    c = "com.apple.android.music.common.fragment.MusicContentFragment$PlayerListener$handleStateChange$2"
    f = "MusicContentFragment.kt"
    l = {
        0x6f9,
        0x784
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

.field public final synthetic c:Lcom/apple/android/music/common/fragment/MusicContentFragment$c;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lcom/apple/android/music/common/fragment/MusicContentFragment$c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/fragment/MusicContentFragment;",
            "Lcom/apple/android/music/common/fragment/MusicContentFragment$c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/fragment/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/m;->b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/m;->c:Lcom/apple/android/music/common/fragment/MusicContentFragment$c;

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
    new-instance p1, Lcom/apple/android/music/common/fragment/m;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/m;->b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/m;->c:Lcom/apple/android/music/common/fragment/MusicContentFragment$c;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/common/fragment/m;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lcom/apple/android/music/common/fragment/MusicContentFragment$c;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/fragment/m;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/fragment/m;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/fragment/m;->a:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iput v3, p0, Lcom/apple/android/music/common/fragment/m;->a:I

    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/m;->b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 35
    .line 36
    invoke-static {p1, p0}, Lcom/apple/android/music/common/views/G;->i(Landroidx/fragment/app/o;Lgi/i;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-ne p1, v0, :cond_3

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_3
    :goto_0
    check-cast p1, Landroidx/lifecycle/C;

    .line 44
    .line 45
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    sget-object v4, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 50
    .line 51
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 52
    .line 53
    sget-object p1, LUj/q;->a:LOj/e;

    .line 54
    .line 55
    invoke-virtual {p1}, LOj/e;->z0()LOj/e;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-interface {p0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v6, p1}, LNj/C;->o0(Lei/e;)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/m;->c:Lcom/apple/android/music/common/fragment/MusicContentFragment$c;

    .line 68
    .line 69
    if-nez v5, :cond_5

    .line 70
    .line 71
    invoke-virtual {v3}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    sget-object v7, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 76
    .line 77
    if-eq v1, v7, :cond_4

    .line 78
    .line 79
    invoke-virtual {v3}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v1, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-ltz v1, :cond_5

    .line 88
    .line 89
    invoke-static {p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->i(Lcom/apple/android/music/common/fragment/MusicContentFragment$c;)V

    .line 90
    .line 91
    .line 92
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    new-instance p0, Landroidx/lifecycle/y;

    .line 96
    .line 97
    const/4 p1, 0x0

    .line 98
    invoke-direct {p0, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p0

    .line 102
    :cond_5
    new-instance v7, Lcom/apple/android/music/common/fragment/m$a;

    .line 103
    .line 104
    invoke-direct {v7, p1}, Lcom/apple/android/music/common/fragment/m$a;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment$c;)V

    .line 105
    .line 106
    .line 107
    iput v2, p0, Lcom/apple/android/music/common/fragment/m;->a:I

    .line 108
    .line 109
    move-object v8, p0

    .line 110
    invoke-static/range {v3 .. v8}, Landroidx/lifecycle/k0;->a(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;ZLOj/e;Loi/a;Lgi/i;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    if-ne p0, v0, :cond_6

    .line 115
    .line 116
    :goto_1
    return-object v0

    .line 117
    :cond_6
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0
.end method
