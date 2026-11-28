.class public final Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;-><init>(Ljava/lang/String;Lwa/U;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/replayinapp/b;",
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
    c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$mainContentUiState$3$1"
    f = "ReplayInAppViewModel.kt"
    l = {
        0xbc,
        0xc1,
        0xc4,
        0xd1
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lwa/B0;

.field public final synthetic d:Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;Lwa/B0;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->c:Lwa/B0;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->d:Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->c:Lwa/B0;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->d:Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 6
    .line 7
    invoke-direct {v0, p0, p2, v1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;Lwa/B0;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->d:Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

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
    const/4 v7, 0x0

    .line 12
    iget-object v8, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->c:Lwa/B0;

    .line 13
    .line 14
    if-eqz v1, :cond_4

    .line 15
    .line 16
    if-eq v1, v6, :cond_3

    .line 17
    .line 18
    if-eq v1, v5, :cond_2

    .line 19
    .line 20
    if-eq v1, v4, :cond_1

    .line 21
    .line 22
    if-ne v1, v3, :cond_0

    .line 23
    .line 24
    goto :goto_0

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
    iget-object v1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v1, LQj/h;

    .line 36
    .line 37
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->b:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, LQj/h;

    .line 44
    .line 45
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    :goto_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_8

    .line 53
    .line 54
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->b:Ljava/lang/Object;

    .line 58
    .line 59
    move-object v1, p1

    .line 60
    check-cast v1, LQj/h;

    .line 61
    .line 62
    instance-of p1, v8, Lwa/m;

    .line 63
    .line 64
    if-eqz p1, :cond_5

    .line 65
    .line 66
    move-object p1, v8

    .line 67
    check-cast p1, Lwa/m;

    .line 68
    .line 69
    iget-object p1, p1, Lwa/m;->g:Ljava/lang/String;

    .line 70
    .line 71
    if-eqz p1, :cond_5

    .line 72
    .line 73
    new-instance v3, Lcom/apple/android/music/replayinapp/b$a;

    .line 74
    .line 75
    invoke-direct {v3, p1}, Lcom/apple/android/music/replayinapp/b$a;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v2, v3}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$setPreviousMainUiState$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lcom/apple/android/music/replayinapp/b;)V

    .line 79
    .line 80
    .line 81
    iput v6, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->a:I

    .line 82
    .line 83
    invoke-interface {v1, v3, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    if-ne p0, v0, :cond_e

    .line 88
    .line 89
    goto/16 :goto_7

    .line 90
    .line 91
    :cond_5
    invoke-static {v2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$getPreviousMainUiState$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)Lcom/apple/android/music/replayinapp/b;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    instance-of p1, p1, Lcom/apple/android/music/replayinapp/b$d;

    .line 96
    .line 97
    if-eqz p1, :cond_6

    .line 98
    .line 99
    invoke-static {v2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$getPreviousTab$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)Lwa/B0;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {v2, p1, v8}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$shouldShowLoading(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lwa/B0;Lwa/B0;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_7

    .line 108
    .line 109
    :cond_6
    sget-object p1, Lcom/apple/android/music/replayinapp/b$c;->a:Lcom/apple/android/music/replayinapp/b$c;

    .line 110
    .line 111
    iput-object v1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->b:Ljava/lang/Object;

    .line 112
    .line 113
    iput v5, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->a:I

    .line 114
    .line 115
    invoke-interface {v1, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-ne p1, v0, :cond_7

    .line 120
    .line 121
    goto/16 :goto_7

    .line 122
    .line 123
    :cond_7
    :goto_1
    invoke-static {v2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$getDataSource$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)Lwa/U;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iput-object v1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->b:Ljava/lang/Object;

    .line 128
    .line 129
    iput v4, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->a:I

    .line 130
    .line 131
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 135
    .line 136
    sget-object p1, LXj/b;->b:LXj/b;

    .line 137
    .line 138
    new-instance v4, Lwa/Q;

    .line 139
    .line 140
    invoke-direct {v4, v8, v7}, Lwa/Q;-><init>(Lwa/B0;Lkotlin/coroutines/Continuation;)V

    .line 141
    .line 142
    .line 143
    invoke-static {p1, v4, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    if-ne p1, v0, :cond_8

    .line 148
    .line 149
    goto :goto_7

    .line 150
    :cond_8
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 151
    .line 152
    if-eqz p1, :cond_c

    .line 153
    .line 154
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    if-eqz v4, :cond_9

    .line 159
    .line 160
    array-length v4, v4

    .line 161
    if-nez v4, :cond_c

    .line 162
    .line 163
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    if-eqz p1, :cond_a

    .line 168
    .line 169
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_a
    move-object p1, v7

    .line 177
    :goto_3
    if-nez p1, :cond_b

    .line 178
    .line 179
    new-instance p1, Lcom/apple/android/music/replayinapp/b$b;

    .line 180
    .line 181
    invoke-direct {p1, v7}, Lcom/apple/android/music/replayinapp/b$b;-><init>(Ljava/util/List;)V

    .line 182
    .line 183
    .line 184
    goto :goto_6

    .line 185
    :cond_b
    new-instance v4, Lcom/apple/android/music/replayinapp/b$d;

    .line 186
    .line 187
    invoke-static {v2, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$prepareMainContentData(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-direct {v4, v8, p1}, Lcom/apple/android/music/replayinapp/b$d;-><init>(Lwa/B0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 192
    .line 193
    .line 194
    :goto_4
    move-object p1, v4

    .line 195
    goto :goto_6

    .line 196
    :cond_c
    new-instance v4, Lcom/apple/android/music/replayinapp/b$b;

    .line 197
    .line 198
    if-eqz p1, :cond_d

    .line 199
    .line 200
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    if-eqz p1, :cond_d

    .line 205
    .line 206
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    goto :goto_5

    .line 211
    :cond_d
    move-object p1, v7

    .line 212
    :goto_5
    invoke-direct {v4, p1}, Lcom/apple/android/music/replayinapp/b$b;-><init>(Ljava/util/List;)V

    .line 213
    .line 214
    .line 215
    goto :goto_4

    .line 216
    :goto_6
    invoke-static {v2, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$setPreviousMainUiState$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lcom/apple/android/music/replayinapp/b;)V

    .line 217
    .line 218
    .line 219
    iput-object v7, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->b:Ljava/lang/Object;

    .line 220
    .line 221
    iput v3, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$d;->a:I

    .line 222
    .line 223
    invoke-interface {v1, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    if-ne p0, v0, :cond_e

    .line 228
    .line 229
    :goto_7
    return-object v0

    .line 230
    :cond_e
    :goto_8
    invoke-static {v2, v8}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$setPreviousTab$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lwa/B0;)V

    .line 231
    .line 232
    .line 233
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 234
    .line 235
    return-object p0
.end method
