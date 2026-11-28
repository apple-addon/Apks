.class public final Lcom/apple/android/music/radio2/RadioViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio2/RadioViewModel;->fetchRadioRecentlyPlayed()V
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
    c = "com.apple.android.music.radio2.RadioViewModel$fetchRadioRecentlyPlayed$1"
    f = "RadioViewModel.kt"
    l = {
        0xda
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/radio2/RadioViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/radio2/RadioViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/radio2/RadioViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/radio2/RadioViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel$c;->c:Lcom/apple/android/music/radio2/RadioViewModel;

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
    new-instance v0, Lcom/apple/android/music/radio2/RadioViewModel$c;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel$c;->c:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/radio2/RadioViewModel$c;-><init>(Lcom/apple/android/music/radio2/RadioViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/radio2/RadioViewModel$c;->b:Ljava/lang/Object;

    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/radio2/RadioViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/radio2/RadioViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio2/RadioViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/radio2/RadioViewModel$c;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/radio2/RadioViewModel$c;->c:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel$c;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, LNj/G;

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel$c;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, LNj/G;

    .line 34
    .line 35
    invoke-static {v2}, Lcom/apple/android/music/radio2/RadioViewModel;->access$getMMediaApi(Lcom/apple/android/music/radio2/RadioViewModel;)Lw9/a;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel$c;->b:Ljava/lang/Object;

    .line 40
    .line 41
    iput v3, p0, Lcom/apple/android/music/radio2/RadioViewModel$c;->a:I

    .line 42
    .line 43
    sget-object p1, Lbi/y;->a:Lbi/y;

    .line 44
    .line 45
    invoke-interface {v1, p1, p0}, Lw9/a;->d(Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne p1, v0, :cond_2

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 53
    .line 54
    const/4 p0, 0x0

    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    invoke-static {v2}, Lcom/apple/android/music/radio2/RadioViewModel;->access$getMInternalRecentsLiveResult(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-instance v1, Lcom/apple/android/music/common/T0;

    .line 68
    .line 69
    sget-object v2, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 70
    .line 71
    invoke-direct {v1, v2, v0, p0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_3
    new-instance v0, Ljava/lang/Exception;

    .line 79
    .line 80
    if-eqz p1, :cond_4

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    goto :goto_1

    .line 87
    :cond_4
    move-object p1, p0

    .line 88
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    const-string v3, "Null response for Radio recently played stations. Server response: "

    .line 91
    .line 92
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-static {}, Lcom/apple/android/music/radio2/RadioViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    invoke-static {v2}, Lcom/apple/android/music/radio2/RadioViewModel;->access$getMInternalRecentsLiveResult(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    new-instance v1, Lcom/apple/android/music/common/T0;

    .line 116
    .line 117
    sget-object v2, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 118
    .line 119
    invoke-direct {v1, v2, p0, v0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 126
    .line 127
    return-object p0
.end method
