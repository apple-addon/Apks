.class public final Lcom/apple/android/music/radio2/RadioViewModel$i;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio2/RadioViewModel;->loadRadioGroupings()Landroidx/lifecycle/H;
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
    c = "com.apple.android.music.radio2.RadioViewModel$loadRadioGroupings$1"
    f = "RadioViewModel.kt"
    l = {
        0xba
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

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
            "Lcom/apple/android/music/radio2/RadioViewModel$i;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel$i;->c:Lcom/apple/android/music/radio2/RadioViewModel;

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
    new-instance p1, Lcom/apple/android/music/radio2/RadioViewModel$i;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel$i;->c:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/radio2/RadioViewModel$i;-><init>(Lcom/apple/android/music/radio2/RadioViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/radio2/RadioViewModel$i;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/radio2/RadioViewModel$i;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio2/RadioViewModel$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/radio2/RadioViewModel$i;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/radio2/RadioViewModel$i;->c:Lcom/apple/android/music/radio2/RadioViewModel;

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
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioViewModel$i;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    move-object v7, p0

    .line 18
    goto/16 :goto_1

    .line 19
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
    invoke-static {v2}, Lcom/apple/android/music/radio2/RadioViewModel;->access$getMStateInterpreter(Lcom/apple/android/music/radio2/RadioViewModel;)Lcom/apple/android/music/common/Q0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    sget-object p1, LQb/a;->a:LQb/a;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {}, LQb/a;->h()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    const-string p1, "subscriber"

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const-string p1, "nonsubscriber"

    .line 53
    .line 54
    :goto_0
    invoke-static {}, Lcom/apple/android/music/radio2/RadioViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    invoke-static {v2}, Lcom/apple/android/music/radio2/RadioViewModel;->access$getMStateInterpreter(Lcom/apple/android/music/radio2/RadioViewModel;)Lcom/apple/android/music/common/Q0;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {}, LQb/a;->h()Z

    .line 65
    .line 66
    .line 67
    invoke-static {v2}, Lcom/apple/android/music/radio2/RadioViewModel;->access$getMMediaApi(Lcom/apple/android/music/radio2/RadioViewModel;)Lw9/a;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    new-instance v4, Lkotlin/Pair;

    .line 72
    .line 73
    const-string v5, "name"

    .line 74
    .line 75
    const-string v6, "radio"

    .line 76
    .line 77
    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    new-instance v5, Lkotlin/Pair;

    .line 81
    .line 82
    const-string v6, "platform"

    .line 83
    .line 84
    const-string v7, "android"

    .line 85
    .line 86
    invoke-direct {v5, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    new-instance v6, Lkotlin/Pair;

    .line 90
    .line 91
    const-string v7, "tabs"

    .line 92
    .line 93
    invoke-direct {v6, v7, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    new-instance v7, Lkotlin/Pair;

    .line 97
    .line 98
    const-string v8, "extend[stations]"

    .line 99
    .line 100
    const-string v9, "editorialArtwork"

    .line 101
    .line 102
    invoke-direct {v7, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    new-instance v8, Lkotlin/Pair;

    .line 106
    .line 107
    const-string v9, "include[stations]"

    .line 108
    .line 109
    const-string v10, "events"

    .line 110
    .line 111
    invoke-direct {v8, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    new-instance v9, Lkotlin/Pair;

    .line 115
    .line 116
    const-string v10, "art[station-events:url]"

    .line 117
    .line 118
    const-string v11, "c"

    .line 119
    .line 120
    invoke-direct {v9, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    filled-new-array/range {v4 .. v9}, [Lkotlin/Pair;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-static {v4}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioViewModel$i;->a:Ljava/lang/String;

    .line 132
    .line 133
    iput v3, p0, Lcom/apple/android/music/radio2/RadioViewModel$i;->b:I

    .line 134
    .line 135
    invoke-interface {v1, v4, p0}, Lw9/a;->i0(Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    if-ne p0, v0, :cond_3

    .line 140
    .line 141
    return-object v0

    .line 142
    :cond_3
    move-object v7, p1

    .line 143
    move-object p1, p0

    .line 144
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 145
    .line 146
    sget-object p0, Lcom/apple/android/music/groupings/a;->a:Lcom/apple/android/music/groupings/a$a;

    .line 147
    .line 148
    if-eqz p1, :cond_4

    .line 149
    .line 150
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    if-eqz p1, :cond_4

    .line 155
    .line 156
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 161
    .line 162
    :goto_2
    move-object v3, p1

    .line 163
    goto :goto_3

    .line 164
    :cond_4
    const/4 p1, 0x0

    .line 165
    goto :goto_2

    .line 166
    :goto_3
    new-instance v4, Lcom/apple/android/music/radio2/z;

    .line 167
    .line 168
    invoke-direct {v4}, Lcom/apple/android/music/radio2/z;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-static {v2}, Lcom/apple/android/music/radio2/RadioViewModel;->access$getMInternalGroupingsLiveResult(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    invoke-static {v2}, Lcom/apple/android/music/radio2/RadioViewModel;->access$getMInternalPageIdResult$p(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    const-string v8, "Radio"

    .line 183
    .line 184
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/groupings/a$a;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;LX8/n0;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Ljava/lang/String;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 188
    .line 189
    return-object p0
.end method
