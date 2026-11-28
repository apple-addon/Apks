.class public final Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->clearRecentLocations()V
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
    c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$clearRecentLocations$1"
    f = "ConcertHubLocationViewModel.kt"
    l = {
        0x122,
        0xa3,
        0xa4
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LZj/a;

.field public b:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

.field public c:I

.field public final synthetic d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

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
    new-instance p1, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->c:I

    .line 4
    .line 5
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    const/4 v6, 0x0

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v5, :cond_2

    .line 14
    .line 15
    if-eq v1, v4, :cond_1

    .line 16
    .line 17
    if-ne v1, v3, :cond_0

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->a:LZj/a;

    .line 20
    .line 21
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_3

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto/16 :goto_5

    .line 27
    .line 28
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->b:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 37
    .line 38
    iget-object v4, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->a:LZj/a;

    .line 39
    .line 40
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 41
    .line 42
    .line 43
    move-object p1, v1

    .line 44
    move-object v1, v4

    .line 45
    goto :goto_1

    .line 46
    :catchall_1
    move-exception p1

    .line 47
    move-object p0, v4

    .line 48
    goto :goto_5

    .line 49
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->b:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 50
    .line 51
    iget-object v5, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->a:LZj/a;

    .line 52
    .line 53
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    move-object p1, v1

    .line 57
    move-object v1, v5

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 63
    .line 64
    invoke-static {p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->access$getRecentLocationsMutex$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LZj/a;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iput-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->a:LZj/a;

    .line 69
    .line 70
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->b:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 71
    .line 72
    iput v5, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->c:I

    .line 73
    .line 74
    invoke-interface {v1, p0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    if-ne v5, v0, :cond_4

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    :goto_0
    :try_start_2
    sget-object v5, Lja/r;->a:Lja/r;

    .line 82
    .line 83
    iput-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->a:LZj/a;

    .line 84
    .line 85
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->b:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 86
    .line 87
    iput v4, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->c:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 88
    .line 89
    :try_start_3
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    invoke-static {v2, p0}, Lja/r;->i(Ljava/util/List;Lgi/i;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 96
    if-ne v4, v0, :cond_5

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_5
    :goto_1
    :try_start_4
    invoke-static {p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->access$get_recentLocationsStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LQj/j0;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {v2}, LC4/f;->m(Ljava/util/List;)LSb/B3;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    iput-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->a:LZj/a;

    .line 108
    .line 109
    iput-object v6, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->b:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 110
    .line 111
    iput v3, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;->c:I

    .line 112
    .line 113
    invoke-interface {p1, v2, p0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 117
    if-ne p0, v0, :cond_6

    .line 118
    .line 119
    :goto_2
    return-object v0

    .line 120
    :cond_6
    move-object p0, v1

    .line 121
    :goto_3
    :try_start_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 122
    .line 123
    invoke-interface {p0, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0

    .line 129
    :catchall_2
    move-exception p1

    .line 130
    :goto_4
    move-object p0, v1

    .line 131
    goto :goto_5

    .line 132
    :catchall_3
    move-exception p0

    .line 133
    move-object p1, p0

    .line 134
    goto :goto_4

    .line 135
    :goto_5
    invoke-interface {p0, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    throw p1
.end method
