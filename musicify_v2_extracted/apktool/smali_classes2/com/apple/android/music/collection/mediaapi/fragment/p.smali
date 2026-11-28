.class public final Lcom/apple/android/music/collection/mediaapi/fragment/p;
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
    c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$scrollToHighlightedTrack$1$1$1"
    f = "AlbumFragment.kt"
    l = {
        0x462,
        0x46b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

.field public final synthetic d:J


# direct methods
.method public constructor <init>(JLcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->c:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 2
    .line 3
    iput-wide p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->d:J

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 4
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
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/p;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->c:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->d:J

    .line 6
    .line 7
    invoke-direct {v0, v2, v3, v1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/p;-><init>(JLcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/p;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->c:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v5, :cond_1

    .line 13
    .line 14
    if-ne v1, v4, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, LNj/G;

    .line 19
    .line 20
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_4

    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto :goto_3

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

    .line 34
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, LNj/G;

    .line 37
    .line 38
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_1

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->b:Ljava/lang/Object;

    .line 46
    .line 47
    move-object v1, p1

    .line 48
    check-cast v1, LNj/G;

    .line 49
    .line 50
    :try_start_2
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/p$a;

    .line 51
    .line 52
    invoke-direct {p1, v2, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/p$a;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lkotlin/coroutines/Continuation;)V

    .line 53
    .line 54
    .line 55
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->b:Ljava/lang/Object;

    .line 56
    .line 57
    iput v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->a:I

    .line 58
    .line 59
    const-wide/16 v5, 0x7d0

    .line 60
    .line 61
    invoke-static {v5, v6, p1, p0}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-ne p1, v0, :cond_3

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Number;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I
    :try_end_2
    .catch LNj/Q0; {:try_start_2 .. :try_end_2} :catch_1

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :catch_1
    sget p1, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->a0:I

    .line 75
    .line 76
    :goto_1
    :try_start_3
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;

    .line 77
    .line 78
    iget-wide v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->d:J

    .line 79
    .line 80
    invoke-direct {p1, v5, v6, v2, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;-><init>(JLcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lkotlin/coroutines/Continuation;)V

    .line 81
    .line 82
    .line 83
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->b:Ljava/lang/Object;

    .line 84
    .line 85
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p;->a:I

    .line 86
    .line 87
    const-wide/16 v2, 0x2710

    .line 88
    .line 89
    invoke-static {v2, v3, p1, p0}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p0
    :try_end_3
    .catch LNj/Q0; {:try_start_3 .. :try_end_3} :catch_2

    .line 93
    if-ne p0, v0, :cond_4

    .line 94
    .line 95
    :goto_2
    return-object v0

    .line 96
    :catch_2
    move-exception p1

    .line 97
    move-object p0, v1

    .line 98
    :goto_3
    const-string v0, "scrollToHighlightedTrack(): Attempting to scroll to the position of the highlighted track did not complete within the timeout (10000 ms)"

    .line 99
    .line 100
    invoke-static {p0, v0, p1}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    :cond_4
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0
.end method
