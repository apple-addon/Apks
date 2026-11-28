.class public final Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;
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
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/replayinapp/s;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$3$2"
    f = "ReplayInAppViewModel.kt"
    l = {
        0x57
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;->c:Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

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
    new-instance v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;->c:Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Ljava/util/List;

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto/16 :goto_8

    .line 18
    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    if-eqz p1, :cond_11

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    array-length v3, v3

    .line 44
    if-nez v3, :cond_11

    .line 45
    .line 46
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    if-eqz v3, :cond_3

    .line 51
    .line 52
    invoke-static {v3}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    move-object v3, v1

    .line 58
    :goto_0
    move-object v4, v3

    .line 59
    check-cast v4, Ljava/util/Collection;

    .line 60
    .line 61
    if-eqz v4, :cond_10

    .line 62
    .line 63
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_4

    .line 68
    .line 69
    goto/16 :goto_9

    .line 70
    .line 71
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_5

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getLatestYear()Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    goto :goto_1

    .line 82
    :cond_5
    move-object p1, v1

    .line 83
    :goto_1
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    invoke-interface {v3, v4}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    :cond_6
    invoke-interface {v4}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    if-eqz v5, :cond_8

    .line 96
    .line 97
    invoke-interface {v4}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    move-object v6, v5

    .line 102
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 103
    .line 104
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    if-eqz v6, :cond_7

    .line 109
    .line 110
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getYear()Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    goto :goto_2

    .line 115
    :cond_7
    move-object v6, v1

    .line 116
    :goto_2
    if-eqz v6, :cond_6

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_8
    move-object v5, v1

    .line 120
    :goto_3
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 121
    .line 122
    if-eqz v5, :cond_9

    .line 123
    .line 124
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    if-eqz v4, :cond_9

    .line 129
    .line 130
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getYear()Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    if-eqz v4, :cond_9

    .line 135
    .line 136
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    goto :goto_4

    .line 141
    :cond_9
    const/16 v4, 0x7df

    .line 142
    .line 143
    :goto_4
    iget-object v5, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;->c:Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 144
    .line 145
    invoke-static {v5, v4}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$setFirstYearOfListening$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;I)V

    .line 146
    .line 147
    .line 148
    invoke-static {v5}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$get_selectedYearStateFlow$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)LQj/j0;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    move-object v6, v3

    .line 153
    check-cast v6, Ljava/lang/Iterable;

    .line 154
    .line 155
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    :cond_a
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 160
    .line 161
    .line 162
    move-result v7

    .line 163
    if-eqz v7, :cond_e

    .line 164
    .line 165
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    move-object v8, v7

    .line 170
    check-cast v8, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 171
    .line 172
    invoke-static {v5}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$getPreselectedYear$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v9

    .line 176
    const-string v10, "all-time-insights"

    .line 177
    .line 178
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v9

    .line 182
    if-eqz v9, :cond_c

    .line 183
    .line 184
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    if-eqz v8, :cond_b

    .line 189
    .line 190
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPeriod()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    goto :goto_5

    .line 195
    :cond_b
    move-object v8, v1

    .line 196
    :goto_5
    const-string v9, "all-time"

    .line 197
    .line 198
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v8

    .line 202
    goto :goto_7

    .line 203
    :cond_c
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 204
    .line 205
    .line 206
    move-result-object v8

    .line 207
    if-eqz v8, :cond_d

    .line 208
    .line 209
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getYear()Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object v8

    .line 213
    goto :goto_6

    .line 214
    :cond_d
    move-object v8, v1

    .line 215
    :goto_6
    invoke-static {v8, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v8

    .line 219
    :goto_7
    if-eqz v8, :cond_a

    .line 220
    .line 221
    move-object v1, v7

    .line 222
    :cond_e
    iput-object v3, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;->b:Ljava/lang/Object;

    .line 223
    .line 224
    iput v2, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$p;->a:I

    .line 225
    .line 226
    invoke-interface {v4, v1, p0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    if-ne p0, v0, :cond_f

    .line 231
    .line 232
    return-object v0

    .line 233
    :cond_f
    move-object p0, v3

    .line 234
    :goto_8
    new-instance p1, Lcom/apple/android/music/replayinapp/s$d;

    .line 235
    .line 236
    invoke-direct {p1, p0}, Lcom/apple/android/music/replayinapp/s$d;-><init>(Ljava/util/List;)V

    .line 237
    .line 238
    .line 239
    return-object p1

    .line 240
    :cond_10
    :goto_9
    new-instance p0, Lcom/apple/android/music/replayinapp/s$a;

    .line 241
    .line 242
    invoke-direct {p0, v1}, Lcom/apple/android/music/replayinapp/s$a;-><init>(Ljava/util/List;)V

    .line 243
    .line 244
    .line 245
    return-object p0

    .line 246
    :cond_11
    new-instance p0, Lcom/apple/android/music/replayinapp/s$a;

    .line 247
    .line 248
    if-eqz p1, :cond_12

    .line 249
    .line 250
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    if-eqz p1, :cond_12

    .line 255
    .line 256
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    :cond_12
    invoke-direct {p0, v1}, Lcom/apple/android/music/replayinapp/s$a;-><init>(Ljava/util/List;)V

    .line 261
    .line 262
    .line 263
    return-object p0
.end method
