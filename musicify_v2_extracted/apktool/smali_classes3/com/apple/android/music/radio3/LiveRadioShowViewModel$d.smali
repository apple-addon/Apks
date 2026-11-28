.class public final Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio3/LiveRadioShowViewModel;-><init>(Ljava/lang/String;)V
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
        "Lcom/apple/android/music/radio3/e;",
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
    c = "com.apple.android.music.radio3.LiveRadioShowViewModel$scheduleUiStateFlow$2$1"
    f = "LiveRadioShowViewModel.kt"
    l = {
        0x28,
        0x2d,
        0x41,
        0x50
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/radio3/e;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/radio3/LiveRadioShowViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/radio3/LiveRadioShowViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->e:Lcom/apple/android/music/radio3/LiveRadioShowViewModel;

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
    new-instance v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->d:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->e:Lcom/apple/android/music/radio3/LiveRadioShowViewModel;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, p2}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;-><init>(Lcom/apple/android/music/radio3/LiveRadioShowViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->c:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->b:I

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->e:Lcom/apple/android/music/radio3/LiveRadioShowViewModel;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x4

    .line 11
    const/4 v6, 0x3

    .line 12
    const/4 v7, 0x2

    .line 13
    const/4 v8, 0x0

    .line 14
    if-eqz v2, :cond_4

    .line 15
    .line 16
    if-eq v2, v4, :cond_3

    .line 17
    .line 18
    if-eq v2, v7, :cond_2

    .line 19
    .line 20
    if-eq v2, v6, :cond_1

    .line 21
    .line 22
    if-ne v2, v5, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :cond_1
    iget-object v2, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->a:Lcom/apple/android/music/radio3/e;

    .line 34
    .line 35
    iget-object v4, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->c:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v4, LQj/h;

    .line 38
    .line 39
    :try_start_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 40
    .line 41
    .line 42
    goto/16 :goto_c

    .line 43
    .line 44
    :cond_2
    iget-object v2, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->c:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, LQj/h;

    .line 47
    .line 48
    :try_start_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 49
    .line 50
    .line 51
    move-object/from16 v7, p1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :catch_0
    move-object v4, v2

    .line 55
    goto/16 :goto_e

    .line 56
    .line 57
    :cond_3
    :goto_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_10

    .line 61
    .line 62
    :cond_4
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object v2, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->c:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v2, LQj/h;

    .line 68
    .line 69
    iget-object v9, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->d:Ljava/lang/String;

    .line 70
    .line 71
    if-nez v9, :cond_5

    .line 72
    .line 73
    new-instance v3, Lcom/apple/android/music/radio3/e$a;

    .line 74
    .line 75
    invoke-direct {v3, v8}, Lcom/apple/android/music/radio3/e$a;-><init>(Ljava/util/List;)V

    .line 76
    .line 77
    .line 78
    iput v4, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->b:I

    .line 79
    .line 80
    invoke-interface {v2, v3, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    if-ne v0, v1, :cond_17

    .line 85
    .line 86
    goto/16 :goto_f

    .line 87
    .line 88
    :cond_5
    :try_start_2
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    const-string v11, "stations"

    .line 93
    .line 94
    invoke-static {v3, v8, v4, v8}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->queryParams$default(Lcom/apple/android/music/radio3/LiveRadioShowViewModel;Ljava/util/Map;ILjava/lang/Object;)Ljava/util/Map;

    .line 95
    .line 96
    .line 97
    move-result-object v12

    .line 98
    iput-object v2, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->c:Ljava/lang/Object;

    .line 99
    .line 100
    iput v7, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->b:I

    .line 101
    .line 102
    check-cast v10, Lw9/Q;

    .line 103
    .line 104
    invoke-virtual {v10, v0, v11, v9, v12}, Lw9/Q;->b0(Lgi/c;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    if-ne v7, v1, :cond_6

    .line 109
    .line 110
    goto/16 :goto_f

    .line 111
    .line 112
    :cond_6
    :goto_1
    check-cast v7, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 113
    .line 114
    if-eqz v7, :cond_12

    .line 115
    .line 116
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    if-eqz v9, :cond_7

    .line 121
    .line 122
    array-length v9, v9

    .line 123
    if-nez v9, :cond_12

    .line 124
    .line 125
    :cond_7
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    if-eqz v7, :cond_8

    .line 130
    .line 131
    invoke-static {v7}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_8
    move-object v7, v8

    .line 139
    :goto_2
    const/4 v9, 0x0

    .line 140
    if-eqz v7, :cond_d

    .line 141
    .line 142
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 143
    .line 144
    .line 145
    move-result-object v10

    .line 146
    if-eqz v10, :cond_d

    .line 147
    .line 148
    const-string v11, "events"

    .line 149
    .line 150
    invoke-interface {v10, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v10

    .line 154
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 155
    .line 156
    if-eqz v10, :cond_d

    .line 157
    .line 158
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 159
    .line 160
    .line 161
    move-result-object v10

    .line 162
    if-eqz v10, :cond_d

    .line 163
    .line 164
    new-instance v11, Ljava/util/ArrayList;

    .line 165
    .line 166
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 167
    .line 168
    .line 169
    array-length v12, v10

    .line 170
    move v13, v9

    .line 171
    :goto_3
    if-ge v13, v12, :cond_c

    .line 172
    .line 173
    aget-object v14, v10, v13

    .line 174
    .line 175
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 176
    .line 177
    .line 178
    move-result-object v15

    .line 179
    if-eqz v15, :cond_a

    .line 180
    .line 181
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEndTime()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v15

    .line 185
    if-eqz v15, :cond_a

    .line 186
    .line 187
    invoke-static {v15}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 188
    .line 189
    .line 190
    move-result-object v15

    .line 191
    if-nez v15, :cond_9

    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_9
    invoke-static {}, Ljava/time/Instant;->now()Ljava/time/Instant;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    invoke-virtual {v4, v15}, Ljava/time/Instant;->isBefore(Ljava/time/Instant;)Z

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    goto :goto_5

    .line 203
    :cond_a
    :goto_4
    move v4, v9

    .line 204
    :goto_5
    if-eqz v4, :cond_b

    .line 205
    .line 206
    invoke-virtual {v11, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    :cond_b
    add-int/lit8 v13, v13, 0x1

    .line 210
    .line 211
    const/4 v4, 0x1

    .line 212
    goto :goto_3

    .line 213
    :cond_c
    new-array v4, v9, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 214
    .line 215
    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    check-cast v4, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 220
    .line 221
    goto :goto_6

    .line 222
    :cond_d
    move-object v4, v8

    .line 223
    :goto_6
    if-eqz v4, :cond_10

    .line 224
    .line 225
    array-length v10, v4

    .line 226
    if-nez v10, :cond_e

    .line 227
    .line 228
    const/4 v10, 0x1

    .line 229
    goto :goto_7

    .line 230
    :cond_e
    move v10, v9

    .line 231
    :goto_7
    if-eqz v10, :cond_f

    .line 232
    .line 233
    goto :goto_8

    .line 234
    :cond_f
    move/from16 v16, v9

    .line 235
    .line 236
    goto :goto_9

    .line 237
    :cond_10
    :goto_8
    const/16 v16, 0x1

    .line 238
    .line 239
    :goto_9
    if-eqz v16, :cond_11

    .line 240
    .line 241
    new-instance v4, Lcom/apple/android/music/radio3/e$a;

    .line 242
    .line 243
    invoke-direct {v4, v8}, Lcom/apple/android/music/radio3/e$a;-><init>(Ljava/util/List;)V

    .line 244
    .line 245
    .line 246
    goto :goto_b

    .line 247
    :cond_11
    new-instance v9, Lcom/apple/android/music/radio3/e$c;

    .line 248
    .line 249
    invoke-static {v4}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    invoke-direct {v9, v7, v4}, Lcom/apple/android/music/radio3/e$c;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;)V

    .line 254
    .line 255
    .line 256
    move-object v4, v9

    .line 257
    goto :goto_b

    .line 258
    :cond_12
    new-instance v4, Lcom/apple/android/music/radio3/e$a;

    .line 259
    .line 260
    if-eqz v7, :cond_13

    .line 261
    .line 262
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 263
    .line 264
    .line 265
    move-result-object v7

    .line 266
    if-eqz v7, :cond_13

    .line 267
    .line 268
    invoke-static {v7}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    goto :goto_a

    .line 273
    :cond_13
    move-object v7, v8

    .line 274
    :goto_a
    invoke-direct {v4, v7}, Lcom/apple/android/music/radio3/e$a;-><init>(Ljava/util/List;)V

    .line 275
    .line 276
    .line 277
    :goto_b
    iput-object v2, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->c:Ljava/lang/Object;

    .line 278
    .line 279
    iput-object v4, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->a:Lcom/apple/android/music/radio3/e;

    .line 280
    .line 281
    iput v6, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->b:I

    .line 282
    .line 283
    invoke-interface {v2, v4, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v6
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 287
    if-ne v6, v1, :cond_14

    .line 288
    .line 289
    goto :goto_f

    .line 290
    :cond_14
    move-object/from16 v17, v4

    .line 291
    .line 292
    move-object v4, v2

    .line 293
    move-object/from16 v2, v17

    .line 294
    .line 295
    :goto_c
    :try_start_3
    instance-of v6, v2, Lcom/apple/android/music/radio3/e$c;

    .line 296
    .line 297
    if-eqz v6, :cond_17

    .line 298
    .line 299
    check-cast v2, Lcom/apple/android/music/radio3/e$c;

    .line 300
    .line 301
    iget-object v2, v2, Lcom/apple/android/music/radio3/e$c;->b:Ljava/util/List;

    .line 302
    .line 303
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 308
    .line 309
    if-eqz v2, :cond_16

    .line 310
    .line 311
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    if-eqz v2, :cond_16

    .line 316
    .line 317
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEndTime()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v2
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 321
    if-nez v2, :cond_15

    .line 322
    .line 323
    goto :goto_d

    .line 324
    :cond_15
    :try_start_4
    invoke-static {}, Ljava/time/Instant;->now()Ljava/time/Instant;

    .line 325
    .line 326
    .line 327
    move-result-object v6

    .line 328
    invoke-static {v2}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    invoke-static {v6, v2}, Ljava/time/Duration;->between(Ljava/time/temporal/Temporal;Ljava/time/temporal/Temporal;)Ljava/time/Duration;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    invoke-virtual {v2}, Ljava/time/Duration;->toMillis()J

    .line 337
    .line 338
    .line 339
    move-result-wide v6
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 340
    const-wide/16 v9, 0x0

    .line 341
    .line 342
    cmp-long v2, v6, v9

    .line 343
    .line 344
    if-lez v2, :cond_17

    .line 345
    .line 346
    :try_start_5
    invoke-static {v3, v6, v7}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->access$scheduleRefresh(Lcom/apple/android/music/radio3/LiveRadioShowViewModel;J)V

    .line 347
    .line 348
    .line 349
    goto :goto_10

    .line 350
    :catch_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 351
    .line 352
    return-object v0

    .line 353
    :cond_16
    :goto_d
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    .line 354
    .line 355
    return-object v0

    .line 356
    :catch_2
    :goto_e
    new-instance v2, Lcom/apple/android/music/radio3/e$a;

    .line 357
    .line 358
    invoke-direct {v2, v8}, Lcom/apple/android/music/radio3/e$a;-><init>(Ljava/util/List;)V

    .line 359
    .line 360
    .line 361
    iput-object v8, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->c:Ljava/lang/Object;

    .line 362
    .line 363
    iput-object v8, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->a:Lcom/apple/android/music/radio3/e;

    .line 364
    .line 365
    iput v5, v0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$d;->b:I

    .line 366
    .line 367
    invoke-interface {v4, v2, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    if-ne v0, v1, :cond_17

    .line 372
    .line 373
    :goto_f
    return-object v1

    .line 374
    :cond_17
    :goto_10
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 375
    .line 376
    return-object v0
.end method
