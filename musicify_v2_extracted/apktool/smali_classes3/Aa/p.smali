.class public final LAa/p;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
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
    c = "com.apple.android.music.room2.PathRoomRemoteDataSource$fetchRoomResponseFlow$1"
    f = "PathRoomViewModel.kt"
    l = {
        0x94,
        0x98,
        0x9c,
        0x97
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LQj/h;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LAa/p;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LAa/p;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LAa/p;->e:Ljava/util/Map;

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
    new-instance v0, LAa/p;

    .line 2
    .line 3
    iget-object v1, p0, LAa/p;->d:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, LAa/p;->e:Ljava/util/Map;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, LAa/p;-><init>(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LAa/p;->c:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LAa/p;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LAa/p;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LAa/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LAa/p;->b:I

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    const/4 v6, 0x0

    .line 10
    if-eqz v1, :cond_4

    .line 11
    .line 12
    if-eq v1, v5, :cond_3

    .line 13
    .line 14
    if-eq v1, v4, :cond_2

    .line 15
    .line 16
    if-eq v1, v3, :cond_1

    .line 17
    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    iget-object v1, p0, LAa/p;->a:LQj/h;

    .line 30
    .line 31
    iget-object v3, p0, LAa/p;->c:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    iget-object v1, p0, LAa/p;->c:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, LQj/h;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    :goto_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_4

    .line 49
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, LAa/p;->c:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, LQj/h;

    .line 55
    .line 56
    iget-object v1, p0, LAa/p;->d:Ljava/lang/String;

    .line 57
    .line 58
    if-nez v1, :cond_5

    .line 59
    .line 60
    iput v5, p0, LAa/p;->b:I

    .line 61
    .line 62
    invoke-interface {p1, v6, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-ne p0, v0, :cond_8

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_5
    sget-object v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 70
    .line 71
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    iput-object p1, p0, LAa/p;->c:Ljava/lang/Object;

    .line 76
    .line 77
    iput v4, p0, LAa/p;->b:I

    .line 78
    .line 79
    iget-object v4, p0, LAa/p;->e:Ljava/util/Map;

    .line 80
    .line 81
    invoke-interface {v5, p0, v1, v4}, Lw9/a;->T(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    if-ne v1, v0, :cond_6

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_6
    move-object v7, v1

    .line 89
    move-object v1, p1

    .line 90
    move-object p1, v7

    .line 91
    :goto_1
    move-object v4, p1

    .line 92
    check-cast v4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 93
    .line 94
    iput-object p1, p0, LAa/p;->c:Ljava/lang/Object;

    .line 95
    .line 96
    iput-object v1, p0, LAa/p;->a:LQj/h;

    .line 97
    .line 98
    iput v3, p0, LAa/p;->b:I

    .line 99
    .line 100
    invoke-static {v4, p0}, LC9/E;->e(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lgi/c;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    if-ne v3, v0, :cond_7

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_7
    move-object v3, p1

    .line 108
    :goto_2
    iput-object v6, p0, LAa/p;->c:Ljava/lang/Object;

    .line 109
    .line 110
    iput-object v6, p0, LAa/p;->a:LQj/h;

    .line 111
    .line 112
    iput v2, p0, LAa/p;->b:I

    .line 113
    .line 114
    invoke-interface {v1, v3, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    if-ne p0, v0, :cond_8

    .line 119
    .line 120
    :goto_3
    return-object v0

    .line 121
    :cond_8
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    return-object p0
.end method
