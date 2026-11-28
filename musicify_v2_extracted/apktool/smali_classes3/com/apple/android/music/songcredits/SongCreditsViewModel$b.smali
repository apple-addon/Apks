.class public final Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/songcredits/SongCreditsViewModel;->loadSongCredits()V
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
    c = "com.apple.android.music.songcredits.SongCreditsViewModel$loadSongCredits$1$1"
    f = "SongCreditsViewModel.kt"
    l = {
        0x36,
        0x37
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/songcredits/SongCreditsViewModel;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/songcredits/SongCreditsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/songcredits/SongCreditsViewModel;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->c:Lcom/apple/android/music/songcredits/SongCreditsViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->d:Ljava/lang/String;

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
    new-instance p1, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->c:Lcom/apple/android/music/songcredits/SongCreditsViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->d:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;-><init>(Lcom/apple/android/music/songcredits/SongCreditsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->c:Lcom/apple/android/music/songcredits/SongCreditsViewModel;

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
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_2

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v2}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->access$getMediaApi(Lcom/apple/android/music/songcredits/SongCreditsViewModel;)Lw9/a;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-string v1, "include"

    .line 41
    .line 42
    const-string v5, "credits"

    .line 43
    .line 44
    invoke-static {v1, v5}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iput v4, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->b:I

    .line 49
    .line 50
    const-string v4, "songs"

    .line 51
    .line 52
    iget-object v5, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->d:Ljava/lang/String;

    .line 53
    .line 54
    invoke-interface {p1, p0, v4, v5, v1}, Lw9/a;->b0(Lgi/c;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-ne p1, v0, :cond_3

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 62
    .line 63
    iput-object p1, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 64
    .line 65
    iput v3, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;->b:I

    .line 66
    .line 67
    invoke-static {p1, p0}, LC9/E;->e(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lgi/c;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    if-ne p0, v0, :cond_4

    .line 72
    .line 73
    :goto_1
    return-object v0

    .line 74
    :cond_4
    move-object p0, p1

    .line 75
    :goto_2
    const/4 p1, 0x0

    .line 76
    if-eqz p0, :cond_5

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-eqz p0, :cond_5

    .line 83
    .line 84
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_5
    move-object p0, p1

    .line 92
    :goto_3
    invoke-static {v2}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->access$get_songCreditsLiveData(Lcom/apple/android/music/songcredits/SongCreditsViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v1, Lcom/apple/android/music/common/T0;

    .line 97
    .line 98
    sget-object v2, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 99
    .line 100
    invoke-direct {v1, v2, p0, p1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0
.end method
