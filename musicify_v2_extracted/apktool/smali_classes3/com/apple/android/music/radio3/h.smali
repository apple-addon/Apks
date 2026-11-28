.class public final Lcom/apple/android/music/radio3/h;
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
    c = "com.apple.android.music.radio3.RadioViewModel$RadioRemoteDataSource$fetchRadioGroupResponse$1"
    f = "RadioViewModel.kt"
    l = {
        0xfe,
        0xff,
        0x104
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/radio3/RadioViewModel$b;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/radio3/RadioViewModel$b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/radio3/RadioViewModel$b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/radio3/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio3/h;->c:Lcom/apple/android/music/radio3/RadioViewModel$b;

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
    new-instance v0, Lcom/apple/android/music/radio3/h;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/radio3/h;->c:Lcom/apple/android/music/radio3/RadioViewModel$b;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/radio3/h;-><init>(Lcom/apple/android/music/radio3/RadioViewModel$b;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/radio3/h;->b:Ljava/lang/Object;

    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/radio3/h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/radio3/h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio3/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/radio3/h;->a:I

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
    goto :goto_2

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
    iget-object v1, p0, Lcom/apple/android/music/radio3/h;->b:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, LQj/h;

    .line 31
    .line 32
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/radio3/h;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, LQj/h;

    .line 39
    .line 40
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/apple/android/music/radio3/h;->b:Ljava/lang/Object;

    .line 48
    .line 49
    move-object v1, p1

    .line 50
    check-cast v1, LQj/h;

    .line 51
    .line 52
    :try_start_2
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 53
    .line 54
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 55
    .line 56
    .line 57
    sget-object v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;->EDITORIAL_GROUPING:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

    .line 58
    .line 59
    const-string v6, "radio"

    .line 60
    .line 61
    invoke-virtual {p1, v5, v6}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withGroup(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 62
    .line 63
    .line 64
    sget-object v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 65
    .line 66
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iget-object v6, p0, Lcom/apple/android/music/radio3/h;->c:Lcom/apple/android/music/radio3/RadioViewModel$b;

    .line 75
    .line 76
    invoke-static {v6}, Lcom/apple/android/music/radio3/RadioViewModel$b;->a(Lcom/apple/android/music/radio3/RadioViewModel$b;)Ljava/util/HashMap;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    iput-object v1, p0, Lcom/apple/android/music/radio3/h;->b:Ljava/lang/Object;

    .line 81
    .line 82
    iput v4, p0, Lcom/apple/android/music/radio3/h;->a:I

    .line 83
    .line 84
    invoke-interface {v5, p1, v6, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->getGroupResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-ne p1, v0, :cond_4

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 92
    .line 93
    iput-object v1, p0, Lcom/apple/android/music/radio3/h;->b:Ljava/lang/Object;

    .line 94
    .line 95
    iput v3, p0, Lcom/apple/android/music/radio3/h;->a:I

    .line 96
    .line 97
    invoke-interface {v1, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 101
    if-ne p0, v0, :cond_5

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :catch_0
    const/4 p1, 0x0

    .line 105
    iput-object p1, p0, Lcom/apple/android/music/radio3/h;->b:Ljava/lang/Object;

    .line 106
    .line 107
    iput v2, p0, Lcom/apple/android/music/radio3/h;->a:I

    .line 108
    .line 109
    invoke-interface {v1, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    if-ne p0, v0, :cond_5

    .line 114
    .line 115
    :goto_1
    return-object v0

    .line 116
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0

    .line 119
    :catch_1
    move-exception p0

    .line 120
    throw p0
.end method
