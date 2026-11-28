.class public final LO9/e;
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
    c = "com.apple.android.music.newtab.NewTabRemoteDataSource$fetchNewTabGroupResponse$1"
    f = "NewTabViewModel.kt"
    l = {
        0xa7,
        0xa9,
        0xaa
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field public b:I

.field public synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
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
    new-instance p0, LO9/e;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-direct {p0, v0, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LO9/e;->c:Ljava/lang/Object;

    .line 8
    .line 9
    return-object p0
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
    invoke-virtual {p0, p1, p2}, LO9/e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO9/e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO9/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LO9/e;->b:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_3

    .line 9
    .line 10
    if-eq v1, v4, :cond_2

    .line 11
    .line 12
    if-eq v1, v3, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto/16 :goto_3

    .line 20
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
    iget-object v1, p0, LO9/e;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 30
    .line 31
    iget-object v3, p0, LO9/e;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v3, LQj/h;

    .line 34
    .line 35
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    iget-object v1, p0, LO9/e;->c:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v1, LQj/h;

    .line 42
    .line 43
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, LO9/e;->c:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, LQj/h;

    .line 53
    .line 54
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 55
    .line 56
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 57
    .line 58
    .line 59
    sget-object v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;->EDITORIAL_GROUPING:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

    .line 60
    .line 61
    const-string v6, "music"

    .line 62
    .line 63
    invoke-virtual {v1, v5, v6}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withGroup(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 64
    .line 65
    .line 66
    sget-object v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 67
    .line 68
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    sget-object v6, Lbi/y;->a:Lbi/y;

    .line 77
    .line 78
    invoke-static {v6}, LX8/r;->a(Ljava/util/Map;)Ljava/util/HashMap;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    iput-object p1, p0, LO9/e;->c:Ljava/lang/Object;

    .line 83
    .line 84
    iput v4, p0, LO9/e;->b:I

    .line 85
    .line 86
    invoke-interface {v5, v1, v6, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->getGroupResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-ne v1, v0, :cond_4

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    move-object v7, v1

    .line 94
    move-object v1, p1

    .line 95
    move-object p1, v7

    .line 96
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 97
    .line 98
    iput-object v1, p0, LO9/e;->c:Ljava/lang/Object;

    .line 99
    .line 100
    iput-object p1, p0, LO9/e;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 101
    .line 102
    iput v3, p0, LO9/e;->b:I

    .line 103
    .line 104
    invoke-static {p1, p0}, LC9/E;->e(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lgi/c;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    if-ne v3, v0, :cond_5

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_5
    move-object v3, v1

    .line 112
    move-object v1, p1

    .line 113
    :goto_1
    const/4 p1, 0x0

    .line 114
    iput-object p1, p0, LO9/e;->c:Ljava/lang/Object;

    .line 115
    .line 116
    iput-object p1, p0, LO9/e;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 117
    .line 118
    iput v2, p0, LO9/e;->b:I

    .line 119
    .line 120
    invoke-interface {v3, v1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-ne p0, v0, :cond_6

    .line 125
    .line 126
    :goto_2
    return-object v0

    .line 127
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0
.end method
