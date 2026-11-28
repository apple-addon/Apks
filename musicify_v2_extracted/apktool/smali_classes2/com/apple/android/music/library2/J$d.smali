.class public final Lcom/apple/android/music/library2/J$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library2/J;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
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
    c = "com.apple.android.music.library2.LibraryTopNavigationFragment$showLibraryLoadingError$1"
    f = "LibraryTopNavigationFragment.kt"
    l = {
        0x644
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/library2/J;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/s0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/J;Lcom/apple/android/music/collection/mediaapi/fragment/s0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/J$d;->b:Lcom/apple/android/music/library2/J;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library2/J$d;->c:Lcom/apple/android/music/collection/mediaapi/fragment/s0;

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
    new-instance p1, Lcom/apple/android/music/library2/J$d;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library2/J$d;->c:Lcom/apple/android/music/collection/mediaapi/fragment/s0;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library2/J$d;->b:Lcom/apple/android/music/library2/J;

    .line 6
    .line 7
    invoke-direct {p1, p0, v0, p2}, Lcom/apple/android/music/library2/J$d;-><init>(Lcom/apple/android/music/library2/J;Lcom/apple/android/music/collection/mediaapi/fragment/s0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library2/J$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/library2/J$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/J$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/library2/J$d;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/library2/J$d;->b:Lcom/apple/android/music/library2/J;

    .line 26
    .line 27
    invoke-interface {p1}, Lcom/apple/android/music/library2/J;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    sget-object v4, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 36
    .line 37
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 38
    .line 39
    sget-object p1, LUj/q;->a:LOj/e;

    .line 40
    .line 41
    invoke-virtual {p1}, LOj/e;->z0()LOj/e;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    invoke-interface {p0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v6, p1}, LNj/C;->o0(Lei/e;)Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    iget-object p1, p0, Lcom/apple/android/music/library2/J$d;->c:Lcom/apple/android/music/collection/mediaapi/fragment/s0;

    .line 54
    .line 55
    if-nez v5, :cond_3

    .line 56
    .line 57
    invoke-virtual {v3}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    sget-object v7, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 62
    .line 63
    if-eq v1, v7, :cond_2

    .line 64
    .line 65
    invoke-virtual {v3}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-ltz v1, :cond_3

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->invoke()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    new-instance p0, Landroidx/lifecycle/y;

    .line 82
    .line 83
    const/4 p1, 0x0

    .line 84
    invoke-direct {p0, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p0

    .line 88
    :cond_3
    new-instance v7, Lcom/apple/android/music/library2/J$d$a;

    .line 89
    .line 90
    invoke-direct {v7, p1}, Lcom/apple/android/music/library2/J$d$a;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/s0;)V

    .line 91
    .line 92
    .line 93
    iput v2, p0, Lcom/apple/android/music/library2/J$d;->a:I

    .line 94
    .line 95
    move-object v8, p0

    .line 96
    invoke-static/range {v3 .. v8}, Landroidx/lifecycle/k0;->a(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;ZLOj/e;Loi/a;Lgi/i;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-ne p0, v0, :cond_4

    .line 101
    .line 102
    return-object v0

    .line 103
    :cond_4
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0
.end method
