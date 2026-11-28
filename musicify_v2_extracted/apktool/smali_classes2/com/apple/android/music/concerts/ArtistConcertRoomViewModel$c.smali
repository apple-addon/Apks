.class public final Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;-><init>(Ljava/lang/String;Lj8/u;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/concerts/c;",
        ">;",
        "Lkotlin/Unit;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$special$$inlined$flatMapLatest$1"
    f = "ArtistConcertRoomViewModel.kt"
    l = {
        0xc0,
        0xbd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:LQj/h;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lj8/u;

.field public final synthetic e:Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;Lj8/u;Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->d:Lj8/u;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->e:Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;

    .line 4
    .line 5
    const/4 p2, 0x3

    .line 6
    invoke-direct {p0, p2, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->d:Lj8/u;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->e:Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;

    .line 10
    .line 11
    invoke-direct {v0, p3, v1, p0}, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;-><init>(Lkotlin/coroutines/Continuation;Lj8/u;Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, v0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->b:LQj/h;

    .line 15
    .line 16
    iput-object p2, v0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->c:Ljava/lang/Object;

    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-eq v1, v3, :cond_1

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_3

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->b:LQj/h;

    .line 27
    .line 28
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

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
    iget-object v1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->b:LQj/h;

    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->c:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, Lkotlin/Unit;

    .line 40
    .line 41
    :try_start_1
    iput-object v1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->b:LQj/h;

    .line 42
    .line 43
    iput v3, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->a:I

    .line 44
    .line 45
    invoke-static {p0}, Lja/r;->a(Lgi/c;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne p1, v0, :cond_3

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    :goto_0
    check-cast p1, Lj8/B;

    .line 53
    .line 54
    invoke-static {p1}, Lj8/J;->f(Lj8/B;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    iget-object v3, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->e:Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;

    .line 59
    .line 60
    invoke-static {v3}, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->access$getArtistId$p(Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    new-instance v6, Lj8/n;

    .line 65
    .line 66
    invoke-direct {v6, v5, p1, v4}, Lj8/n;-><init>(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 67
    .line 68
    .line 69
    new-instance p1, LQj/m0;

    .line 70
    .line 71
    invoke-direct {p1, v6}, LQj/m0;-><init>(Loi/p;)V

    .line 72
    .line 73
    .line 74
    sget-object v5, LNj/Y;->a:LXj/c;

    .line 75
    .line 76
    sget-object v5, LXj/b;->b:LXj/b;

    .line 77
    .line 78
    invoke-static {p1, v5}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    new-instance v5, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$e;

    .line 83
    .line 84
    invoke-direct {v5, v3, v4}, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$e;-><init>(Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 85
    .line 86
    .line 87
    invoke-static {p1, v5}, Lcom/apple/android/music/library3/Q0;->C(LQj/g;Loi/p;)LRj/k;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    new-instance v3, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$f;

    .line 92
    .line 93
    const/4 v5, 0x3

    .line 94
    invoke-direct {v3, v5, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 95
    .line 96
    .line 97
    new-instance v5, LQj/z;

    .line 98
    .line 99
    invoke-direct {v5, p1, v3}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :catch_0
    move-exception p0

    .line 104
    goto :goto_4

    .line 105
    :catchall_0
    new-instance p1, Lcom/apple/android/music/concerts/c$a;

    .line 106
    .line 107
    invoke-direct {p1, v4}, Lcom/apple/android/music/concerts/c$a;-><init>(Ljava/util/List;)V

    .line 108
    .line 109
    .line 110
    new-instance v5, LQj/j;

    .line 111
    .line 112
    invoke-direct {v5, p1}, LQj/j;-><init>(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :goto_1
    iput-object v4, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->b:LQj/h;

    .line 116
    .line 117
    iput v2, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$c;->a:I

    .line 118
    .line 119
    invoke-static {v1, v5, p0}, Lcom/apple/android/music/library3/Q0;->q(LQj/h;LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    if-ne p0, v0, :cond_4

    .line 124
    .line 125
    :goto_2
    return-object v0

    .line 126
    :cond_4
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0

    .line 129
    :goto_4
    throw p0
.end method
