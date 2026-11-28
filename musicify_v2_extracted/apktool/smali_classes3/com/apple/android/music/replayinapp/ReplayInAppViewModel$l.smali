.class public final Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;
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
        "Lcom/apple/android/music/replayinapp/r;",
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
    c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$tabBarUiStateFlow$1$1"
    f = "ReplayInAppViewModel.kt"
    l = {
        0x77,
        0x7b,
        0x7f,
        0x85,
        0x89,
        0x9d,
        0xa4
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/util/ArrayList;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic e:Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->e:Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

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
    new-instance v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->e:Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->c:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 5
    .line 6
    iget v3, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->b:I

    .line 7
    .line 8
    iget-object v4, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->e:Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 9
    .line 10
    iget-object v5, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    const/4 v6, 0x0

    .line 13
    packed-switch v3, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw v0

    .line 24
    :pswitch_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    goto/16 :goto_18

    .line 28
    .line 29
    :pswitch_1
    iget-object v1, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->a:Ljava/util/ArrayList;

    .line 30
    .line 31
    iget-object v3, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v3, LQj/h;

    .line 34
    .line 35
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_13

    .line 39
    .line 40
    :pswitch_2
    iget-object v3, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->c:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v3, LQj/h;

    .line 43
    .line 44
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    move-object/from16 v5, p1

    .line 48
    .line 49
    goto/16 :goto_6

    .line 50
    .line 51
    :pswitch_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :pswitch_4
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_3

    .line 60
    :pswitch_5
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :pswitch_6
    iget-object v3, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->c:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v3, LQj/h;

    .line 67
    .line 68
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :pswitch_7
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object v3, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->c:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v3, LQj/h;

    .line 78
    .line 79
    sget-object v7, Lcom/apple/android/music/replayinapp/r$b;->a:Lcom/apple/android/music/replayinapp/r$b;

    .line 80
    .line 81
    iput-object v3, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->c:Ljava/lang/Object;

    .line 82
    .line 83
    iput v1, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->b:I

    .line 84
    .line 85
    invoke-interface {v3, v7, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    if-ne v7, v2, :cond_0

    .line 90
    .line 91
    goto/16 :goto_17

    .line 92
    .line 93
    :cond_0
    :goto_0
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    if-eqz v7, :cond_1

    .line 98
    .line 99
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPeriod()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    goto :goto_1

    .line 104
    :cond_1
    move-object v7, v6

    .line 105
    :goto_1
    const-string v8, "all-time"

    .line 106
    .line 107
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    if-eqz v7, :cond_5

    .line 112
    .line 113
    new-instance v1, Lcom/apple/android/music/replayinapp/r$c;

    .line 114
    .line 115
    sget-object v7, Lbi/x;->a:Lbi/x;

    .line 116
    .line 117
    invoke-direct {v1, v7}, Lcom/apple/android/music/replayinapp/r$c;-><init>(Ljava/util/List;)V

    .line 118
    .line 119
    .line 120
    iput-object v6, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->c:Ljava/lang/Object;

    .line 121
    .line 122
    const/4 v6, 0x2

    .line 123
    iput v6, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->b:I

    .line 124
    .line 125
    invoke-interface {v3, v1, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    if-ne v1, v2, :cond_2

    .line 130
    .line 131
    goto/16 :goto_17

    .line 132
    .line 133
    :cond_2
    :goto_2
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    if-nez v1, :cond_3

    .line 138
    .line 139
    const-string v1, ""

    .line 140
    .line 141
    :cond_3
    invoke-static {v4}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$get_selectedTabStateFlow$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)LQj/j0;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-static {v4}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$getFirstYearOfListening$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)I

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    new-instance v5, Lwa/a;

    .line 150
    .line 151
    invoke-direct {v5, v1, v1, v4}, Lwa/a;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 152
    .line 153
    .line 154
    const/4 v1, 0x3

    .line 155
    iput v1, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->b:I

    .line 156
    .line 157
    invoke-interface {v3, v5, v0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    if-ne v0, v2, :cond_4

    .line 162
    .line 163
    goto/16 :goto_17

    .line 164
    .line 165
    :cond_4
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    return-object v0

    .line 168
    :cond_5
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    if-eqz v5, :cond_6

    .line 173
    .line 174
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getYear()Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    goto :goto_4

    .line 179
    :cond_6
    move-object v5, v6

    .line 180
    :goto_4
    if-nez v5, :cond_8

    .line 181
    .line 182
    new-instance v1, Lcom/apple/android/music/replayinapp/r$a;

    .line 183
    .line 184
    invoke-direct {v1, v6}, Lcom/apple/android/music/replayinapp/r$a;-><init>(Ljava/util/List;)V

    .line 185
    .line 186
    .line 187
    iput-object v6, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->c:Ljava/lang/Object;

    .line 188
    .line 189
    const/4 v4, 0x4

    .line 190
    iput v4, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->b:I

    .line 191
    .line 192
    invoke-interface {v3, v1, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    if-ne v0, v2, :cond_7

    .line 197
    .line 198
    goto/16 :goto_17

    .line 199
    .line 200
    :cond_7
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 201
    .line 202
    return-object v0

    .line 203
    :cond_8
    invoke-static {v4}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$getDataSource$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)Lwa/U;

    .line 204
    .line 205
    .line 206
    move-result-object v7

    .line 207
    invoke-virtual {v5}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    iput-object v3, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->c:Ljava/lang/Object;

    .line 212
    .line 213
    const/4 v8, 0x5

    .line 214
    iput v8, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->b:I

    .line 215
    .line 216
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 217
    .line 218
    .line 219
    sget-object v7, LNj/Y;->a:LXj/c;

    .line 220
    .line 221
    sget-object v7, LXj/b;->b:LXj/b;

    .line 222
    .line 223
    new-instance v8, Lwa/S;

    .line 224
    .line 225
    invoke-direct {v8, v5, v6}, Lwa/S;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 226
    .line 227
    .line 228
    invoke-static {v7, v8, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    if-ne v5, v2, :cond_9

    .line 233
    .line 234
    goto/16 :goto_17

    .line 235
    .line 236
    :cond_9
    :goto_6
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 237
    .line 238
    if-eqz v5, :cond_1c

    .line 239
    .line 240
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 241
    .line 242
    .line 243
    move-result-object v7

    .line 244
    if-eqz v7, :cond_a

    .line 245
    .line 246
    array-length v7, v7

    .line 247
    if-nez v7, :cond_1c

    .line 248
    .line 249
    :cond_a
    invoke-virtual {v4}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getSelectedYearStateFlow()LQj/x0;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    invoke-interface {v7}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v7

    .line 257
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 258
    .line 259
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 260
    .line 261
    .line 262
    move-result-object v8

    .line 263
    if-nez v8, :cond_c

    .line 264
    .line 265
    :cond_b
    :goto_7
    move-object v1, v6

    .line 266
    goto/16 :goto_10

    .line 267
    .line 268
    :cond_c
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 269
    .line 270
    .line 271
    move-result-object v9

    .line 272
    if-eqz v9, :cond_b

    .line 273
    .line 274
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getLatestYear()Ljava/lang/Integer;

    .line 275
    .line 276
    .line 277
    move-result-object v9

    .line 278
    if-eqz v9, :cond_b

    .line 279
    .line 280
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 281
    .line 282
    .line 283
    move-result v9

    .line 284
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 285
    .line 286
    .line 287
    move-result-object v5

    .line 288
    if-eqz v5, :cond_b

    .line 289
    .line 290
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->isEndOfYear()Ljava/lang/Boolean;

    .line 291
    .line 292
    .line 293
    move-result-object v5

    .line 294
    if-eqz v5, :cond_b

    .line 295
    .line 296
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 297
    .line 298
    .line 299
    move-result v5

    .line 300
    if-eqz v7, :cond_b

    .line 301
    .line 302
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 303
    .line 304
    .line 305
    move-result-object v10

    .line 306
    if-eqz v10, :cond_b

    .line 307
    .line 308
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getYear()Ljava/lang/Integer;

    .line 309
    .line 310
    .line 311
    move-result-object v10

    .line 312
    if-eqz v10, :cond_b

    .line 313
    .line 314
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 315
    .line 316
    .line 317
    move-result v12

    .line 318
    const/4 v10, 0x0

    .line 319
    if-ne v12, v9, :cond_d

    .line 320
    .line 321
    move v14, v1

    .line 322
    goto :goto_8

    .line 323
    :cond_d
    move v14, v10

    .line 324
    :goto_8
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v13

    .line 328
    if-nez v13, :cond_e

    .line 329
    .line 330
    goto :goto_7

    .line 331
    :cond_e
    new-instance v7, Ljava/util/ArrayList;

    .line 332
    .line 333
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 334
    .line 335
    .line 336
    if-nez v5, :cond_f

    .line 337
    .line 338
    if-ge v12, v9, :cond_10

    .line 339
    .line 340
    :cond_f
    move/from16 v16, v14

    .line 341
    .line 342
    goto :goto_9

    .line 343
    :cond_10
    move/from16 v16, v14

    .line 344
    .line 345
    goto :goto_a

    .line 346
    :goto_9
    invoke-static {v12}, Lcom/apple/android/music/utils/i;->p(I)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v14

    .line 350
    new-instance v11, Lwa/Q0;

    .line 351
    .line 352
    move-object v15, v14

    .line 353
    invoke-direct/range {v11 .. v16}, Lwa/Q0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    :goto_a
    array-length v5, v8

    .line 360
    :goto_b
    if-ge v10, v5, :cond_14

    .line 361
    .line 362
    aget-object v9, v8, v10

    .line 363
    .line 364
    move v13, v12

    .line 365
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v12

    .line 369
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 370
    .line 371
    .line 372
    move-result-object v11

    .line 373
    if-eqz v11, :cond_11

    .line 374
    .line 375
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getMonth()Ljava/lang/Integer;

    .line 376
    .line 377
    .line 378
    move-result-object v11

    .line 379
    :goto_c
    move/from16 v14, v16

    .line 380
    .line 381
    goto :goto_d

    .line 382
    :cond_11
    move-object v11, v6

    .line 383
    goto :goto_c

    .line 384
    :goto_d
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v16

    .line 388
    if-eqz v12, :cond_13

    .line 389
    .line 390
    if-eqz v11, :cond_13

    .line 391
    .line 392
    if-eqz v16, :cond_13

    .line 393
    .line 394
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 395
    .line 396
    .line 397
    move-result-object v9

    .line 398
    if-eqz v9, :cond_12

    .line 399
    .line 400
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDescription()Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 401
    .line 402
    .line 403
    move-result-object v9

    .line 404
    if-eqz v9, :cond_12

    .line 405
    .line 406
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Description;->getStandard()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v9

    .line 410
    move-object/from16 v18, v9

    .line 411
    .line 412
    goto :goto_e

    .line 413
    :cond_12
    move-object/from16 v18, v6

    .line 414
    .line 415
    :goto_e
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 416
    .line 417
    .line 418
    move-result v9

    .line 419
    sget-object v15, Ljava/time/format/TextStyle;->SHORT_STANDALONE:Ljava/time/format/TextStyle;

    .line 420
    .line 421
    invoke-static {v9, v15}, Lcom/apple/android/music/utils/i;->n(ILjava/time/format/TextStyle;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v15

    .line 425
    move-object v9, v11

    .line 426
    new-instance v11, Lwa/m;

    .line 427
    .line 428
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 429
    .line 430
    .line 431
    move-result v17

    .line 432
    invoke-direct/range {v11 .. v18}, Lwa/m;-><init>(Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 433
    .line 434
    .line 435
    move v12, v13

    .line 436
    move/from16 v16, v14

    .line 437
    .line 438
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    goto :goto_f

    .line 442
    :cond_13
    move v12, v13

    .line 443
    move/from16 v16, v14

    .line 444
    .line 445
    :goto_f
    add-int/2addr v10, v1

    .line 446
    goto :goto_b

    .line 447
    :cond_14
    move-object v1, v7

    .line 448
    :goto_10
    if-eqz v1, :cond_1b

    .line 449
    .line 450
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 451
    .line 452
    .line 453
    move-result v5

    .line 454
    if-eqz v5, :cond_15

    .line 455
    .line 456
    goto :goto_14

    .line 457
    :cond_15
    invoke-static {v1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 458
    .line 459
    .line 460
    move-result-object v5

    .line 461
    instance-of v5, v5, Lwa/Q0;

    .line 462
    .line 463
    if-eqz v5, :cond_16

    .line 464
    .line 465
    invoke-static {v1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v5

    .line 469
    check-cast v5, Lwa/B0;

    .line 470
    .line 471
    goto :goto_12

    .line 472
    :cond_16
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 473
    .line 474
    .line 475
    move-result v5

    .line 476
    invoke-interface {v1, v5}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 477
    .line 478
    .line 479
    move-result-object v5

    .line 480
    :cond_17
    invoke-interface {v5}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 481
    .line 482
    .line 483
    move-result v7

    .line 484
    if-eqz v7, :cond_18

    .line 485
    .line 486
    invoke-interface {v5}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v7

    .line 490
    move-object v8, v7

    .line 491
    check-cast v8, Lwa/B0;

    .line 492
    .line 493
    instance-of v9, v8, Lwa/m;

    .line 494
    .line 495
    if-eqz v9, :cond_17

    .line 496
    .line 497
    check-cast v8, Lwa/m;

    .line 498
    .line 499
    iget-object v8, v8, Lwa/m;->g:Ljava/lang/String;

    .line 500
    .line 501
    if-nez v8, :cond_17

    .line 502
    .line 503
    goto :goto_11

    .line 504
    :cond_18
    move-object v7, v6

    .line 505
    :goto_11
    move-object v5, v7

    .line 506
    check-cast v5, Lwa/B0;

    .line 507
    .line 508
    if-nez v5, :cond_19

    .line 509
    .line 510
    invoke-static {v1}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v5

    .line 514
    check-cast v5, Lwa/B0;

    .line 515
    .line 516
    :cond_19
    :goto_12
    invoke-static {v4}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->access$get_selectedTabStateFlow$p(Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;)LQj/j0;

    .line 517
    .line 518
    .line 519
    move-result-object v4

    .line 520
    iput-object v3, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->c:Ljava/lang/Object;

    .line 521
    .line 522
    iput-object v1, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->a:Ljava/util/ArrayList;

    .line 523
    .line 524
    const/4 v7, 0x6

    .line 525
    iput v7, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->b:I

    .line 526
    .line 527
    invoke-interface {v4, v5, v0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v4

    .line 531
    if-ne v4, v2, :cond_1a

    .line 532
    .line 533
    goto :goto_17

    .line 534
    :cond_1a
    :goto_13
    new-instance v4, Lcom/apple/android/music/replayinapp/r$c;

    .line 535
    .line 536
    invoke-direct {v4, v1}, Lcom/apple/android/music/replayinapp/r$c;-><init>(Ljava/util/List;)V

    .line 537
    .line 538
    .line 539
    goto :goto_16

    .line 540
    :cond_1b
    :goto_14
    new-instance v4, Lcom/apple/android/music/replayinapp/r$a;

    .line 541
    .line 542
    invoke-direct {v4, v6}, Lcom/apple/android/music/replayinapp/r$a;-><init>(Ljava/util/List;)V

    .line 543
    .line 544
    .line 545
    goto :goto_16

    .line 546
    :cond_1c
    new-instance v4, Lcom/apple/android/music/replayinapp/r$a;

    .line 547
    .line 548
    if-eqz v5, :cond_1d

    .line 549
    .line 550
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 551
    .line 552
    .line 553
    move-result-object v1

    .line 554
    if-eqz v1, :cond_1d

    .line 555
    .line 556
    invoke-static {v1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 557
    .line 558
    .line 559
    move-result-object v1

    .line 560
    goto :goto_15

    .line 561
    :cond_1d
    move-object v1, v6

    .line 562
    :goto_15
    invoke-direct {v4, v1}, Lcom/apple/android/music/replayinapp/r$a;-><init>(Ljava/util/List;)V

    .line 563
    .line 564
    .line 565
    :goto_16
    iput-object v6, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->c:Ljava/lang/Object;

    .line 566
    .line 567
    iput-object v6, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->a:Ljava/util/ArrayList;

    .line 568
    .line 569
    const/4 v1, 0x7

    .line 570
    iput v1, v0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$l;->b:I

    .line 571
    .line 572
    invoke-interface {v3, v4, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 573
    .line 574
    .line 575
    move-result-object v0

    .line 576
    if-ne v0, v2, :cond_1e

    .line 577
    .line 578
    :goto_17
    return-object v2

    .line 579
    :cond_1e
    :goto_18
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 580
    .line 581
    return-object v0

    .line 582
    nop

    .line 583
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
