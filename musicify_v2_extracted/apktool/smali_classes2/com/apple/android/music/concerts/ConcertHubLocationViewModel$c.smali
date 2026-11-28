.class public final Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->initUIStatesFromSharedPreferences()V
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
    c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$initUIStatesFromSharedPreferences$1"
    f = "ConcertHubLocationViewModel.kt"
    l = {
        0xac,
        0xad,
        0xaf,
        0xb0
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;->b:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;->b:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;->b:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 6
    .line 7
    const/4 v3, 0x4

    .line 8
    const/4 v4, 0x3

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x1

    .line 11
    if-eqz v1, :cond_4

    .line 12
    .line 13
    if-eq v1, v6, :cond_3

    .line 14
    .line 15
    if-eq v1, v5, :cond_2

    .line 16
    .line 17
    if-eq v1, v4, :cond_1

    .line 18
    .line 19
    if-ne v1, v3, :cond_0

    .line 20
    .line 21
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_4

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    sget-object p1, Lj8/J;->a:Lj8/J;

    .line 49
    .line 50
    iput v6, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;->a:I

    .line 51
    .line 52
    invoke-virtual {p1, p0}, Lj8/J;->h(Lgi/c;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_5

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_5
    :goto_0
    check-cast p1, Lj8/C;

    .line 60
    .line 61
    invoke-static {v2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->access$get_selectedLocationStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LQj/j0;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iput v5, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;->a:I

    .line 66
    .line 67
    invoke-interface {v1, p1, p0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v0, :cond_6

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_6
    :goto_1
    sget-object p1, Lj8/J;->a:Lj8/J;

    .line 75
    .line 76
    iput v4, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;->a:I

    .line 77
    .line 78
    invoke-virtual {p1, p0}, Lj8/J;->g(Lgi/c;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-ne p1, v0, :cond_7

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_7
    :goto_2
    check-cast p1, Ljava/util/List;

    .line 86
    .line 87
    invoke-static {v2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->access$get_recentLocationsStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LQj/j0;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {p1}, LC4/f;->m(Ljava/util/List;)LSb/B3;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iput v3, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;->a:I

    .line 96
    .line 97
    invoke-interface {v1, p1, p0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    if-ne p0, v0, :cond_8

    .line 102
    .line 103
    :goto_3
    return-object v0

    .line 104
    :cond_8
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0
.end method
