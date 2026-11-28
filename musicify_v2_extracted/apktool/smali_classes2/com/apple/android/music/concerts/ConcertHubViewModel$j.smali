.class public final Lcom/apple/android/music/concerts/ConcertHubViewModel$j;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertHubViewModel;-><init>(Lj8/u;)V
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
        "Lcom/apple/android/music/concerts/y;",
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
    c = "com.apple.android.music.concerts.ConcertHubViewModel$shelvesUiStateFlow$3$1"
    f = "ConcertHubViewModel.kt"
    l = {
        0x6b,
        0x6c,
        0x71,
        0x7e,
        0xa1
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/util/Set;

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lai/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lai/u<",
            "Lj8/C;",
            "Lj8/x;",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic g:Lcom/apple/android/music/concerts/ConcertHubViewModel;


# direct methods
.method public constructor <init>(Lai/u;Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/u<",
            "Lj8/C;",
            "Lj8/x;",
            "+",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;>;",
            "Lcom/apple/android/music/concerts/ConcertHubViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/concerts/ConcertHubViewModel$j;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->f:Lai/u;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->g:Lcom/apple/android/music/concerts/ConcertHubViewModel;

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
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->f:Lai/u;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->g:Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;-><init>(Lai/u;Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->e:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v3, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->d:I

    .line 7
    .line 8
    iget-object v4, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->g:Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 9
    .line 10
    const/4 v5, 0x5

    .line 11
    const/4 v6, 0x4

    .line 12
    const/4 v7, 0x3

    .line 13
    const/4 v8, 0x2

    .line 14
    const/4 v9, 0x0

    .line 15
    if-eqz v3, :cond_5

    .line 16
    .line 17
    if-eq v3, v1, :cond_4

    .line 18
    .line 19
    if-eq v3, v8, :cond_3

    .line 20
    .line 21
    if-eq v3, v7, :cond_2

    .line 22
    .line 23
    if-eq v3, v6, :cond_1

    .line 24
    .line 25
    if-ne v3, v5, :cond_0

    .line 26
    .line 27
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_d

    .line 31
    .line 32
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0

    .line 40
    :cond_1
    iget-object v3, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->b:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v3, Ljava/util/Set;

    .line 43
    .line 44
    iget-object v6, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->a:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v6, Lj8/x;

    .line 47
    .line 48
    iget-object v7, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->e:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v7, LQj/h;

    .line 51
    .line 52
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    move-object v10, v7

    .line 56
    move-object v7, v6

    .line 57
    move-object/from16 v6, p1

    .line 58
    .line 59
    goto/16 :goto_5

    .line 60
    .line 61
    :cond_2
    iget-object v3, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->c:Ljava/util/Set;

    .line 62
    .line 63
    check-cast v3, Ljava/util/Set;

    .line 64
    .line 65
    iget-object v7, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->b:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v7, Lj8/x;

    .line 68
    .line 69
    iget-object v8, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->a:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v8, Lj8/C;

    .line 72
    .line 73
    iget-object v10, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->e:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v10, LQj/h;

    .line 76
    .line 77
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    iget-object v1, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->e:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v1, LQj/h;

    .line 88
    .line 89
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    move-object v3, v1

    .line 93
    move-object/from16 v1, p1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_5
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object v3, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->e:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v3, LQj/h;

    .line 102
    .line 103
    iget-object v10, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->f:Lai/u;

    .line 104
    .line 105
    iget-object v11, v10, Lai/u;->a:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v11, Lj8/C;

    .line 108
    .line 109
    iget-object v12, v10, Lai/u;->b:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v12, Lj8/x;

    .line 112
    .line 113
    iget-object v10, v10, Lai/u;->c:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v10, Ljava/util/Set;

    .line 116
    .line 117
    if-nez v11, :cond_8

    .line 118
    .line 119
    iput-object v3, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->e:Ljava/lang/Object;

    .line 120
    .line 121
    iput v1, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->d:I

    .line 122
    .line 123
    invoke-static {v0}, Lja/r;->a(Lgi/c;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    if-ne v1, v2, :cond_6

    .line 128
    .line 129
    goto/16 :goto_c

    .line 130
    .line 131
    :cond_6
    :goto_0
    if-nez v1, :cond_7

    .line 132
    .line 133
    sget-object v1, Lcom/apple/android/music/concerts/y$e;->a:Lcom/apple/android/music/concerts/y$e;

    .line 134
    .line 135
    iput-object v9, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->e:Ljava/lang/Object;

    .line 136
    .line 137
    iput v8, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->d:I

    .line 138
    .line 139
    invoke-interface {v3, v1, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    if-ne v0, v2, :cond_7

    .line 144
    .line 145
    goto/16 :goto_c

    .line 146
    .line 147
    :cond_7
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    .line 149
    return-object v0

    .line 150
    :cond_8
    sget-object v8, Lcom/apple/android/music/concerts/y$d;->a:Lcom/apple/android/music/concerts/y$d;

    .line 151
    .line 152
    iput-object v3, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->e:Ljava/lang/Object;

    .line 153
    .line 154
    iput-object v11, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->a:Ljava/lang/Object;

    .line 155
    .line 156
    iput-object v12, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->b:Ljava/lang/Object;

    .line 157
    .line 158
    move-object v13, v10

    .line 159
    check-cast v13, Ljava/util/Set;

    .line 160
    .line 161
    iput-object v13, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->c:Ljava/util/Set;

    .line 162
    .line 163
    iput v7, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->d:I

    .line 164
    .line 165
    invoke-interface {v3, v8, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    if-ne v7, v2, :cond_9

    .line 170
    .line 171
    goto/16 :goto_c

    .line 172
    .line 173
    :cond_9
    move-object v7, v10

    .line 174
    move-object v10, v3

    .line 175
    move-object v3, v7

    .line 176
    move-object v8, v11

    .line 177
    move-object v7, v12

    .line 178
    :goto_2
    invoke-static {}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    const-string v14, "concerts-next-week"

    .line 185
    .line 186
    const-string v15, "popular-concerts"

    .line 187
    .line 188
    const-string v11, "popular-concerts"

    .line 189
    .line 190
    const-string v12, "favorite-artists-concerts"

    .line 191
    .line 192
    const-string v13, "concerts-this-week"

    .line 193
    .line 194
    const-string v16, "all-upcoming-concerts"

    .line 195
    .line 196
    const-string v17, "more-upcoming-concerts"

    .line 197
    .line 198
    filled-new-array/range {v11 .. v17}, [Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v11

    .line 202
    invoke-static {v11}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 203
    .line 204
    .line 205
    move-result-object v16

    .line 206
    invoke-static {v4}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->access$getDataSource$p(Lcom/apple/android/music/concerts/ConcertHubViewModel;)Lj8/u;

    .line 207
    .line 208
    .line 209
    move-result-object v11

    .line 210
    if-eqz v7, :cond_a

    .line 211
    .line 212
    iget-object v12, v7, Lj8/x;->d:Lkotlin/Pair;

    .line 213
    .line 214
    move-object v14, v12

    .line 215
    goto :goto_3

    .line 216
    :cond_a
    move-object v14, v9

    .line 217
    :goto_3
    move-object v12, v3

    .line 218
    check-cast v12, Ljava/lang/Iterable;

    .line 219
    .line 220
    new-instance v13, Ljava/util/ArrayList;

    .line 221
    .line 222
    const/16 v15, 0xa

    .line 223
    .line 224
    invoke-static {v12, v15}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 225
    .line 226
    .line 227
    move-result v15

    .line 228
    invoke-direct {v13, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 229
    .line 230
    .line 231
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 232
    .line 233
    .line 234
    move-result-object v12

    .line 235
    :goto_4
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 236
    .line 237
    .line 238
    move-result v15

    .line 239
    if-eqz v15, :cond_b

    .line 240
    .line 241
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v15

    .line 245
    check-cast v15, Lj8/A;

    .line 246
    .line 247
    iget-object v15, v15, Lj8/A;->a:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    goto :goto_4

    .line 253
    :cond_b
    invoke-static {v13}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 254
    .line 255
    .line 256
    move-result-object v15

    .line 257
    iget-object v13, v8, Lj8/C;->b:Ljava/lang/String;

    .line 258
    .line 259
    sget-object v8, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 260
    .line 261
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 262
    .line 263
    .line 264
    move-result-object v8

    .line 265
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 266
    .line 267
    .line 268
    move-result-object v8

    .line 269
    const v12, 0x7f0b0006

    .line 270
    .line 271
    .line 272
    invoke-virtual {v8, v12}, Landroid/content/res/Resources;->getInteger(I)I

    .line 273
    .line 274
    .line 275
    move-result v17

    .line 276
    iput-object v10, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->e:Ljava/lang/Object;

    .line 277
    .line 278
    iput-object v7, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->a:Ljava/lang/Object;

    .line 279
    .line 280
    iput-object v3, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->b:Ljava/lang/Object;

    .line 281
    .line 282
    iput-object v9, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->c:Ljava/util/Set;

    .line 283
    .line 284
    iput v6, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->d:I

    .line 285
    .line 286
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 290
    .line 291
    sget-object v6, LXj/b;->b:LXj/b;

    .line 292
    .line 293
    new-instance v12, Lj8/q;

    .line 294
    .line 295
    const/16 v18, 0x0

    .line 296
    .line 297
    invoke-direct/range {v12 .. v18}, Lj8/q;-><init>(Ljava/lang/String;Lkotlin/Pair;Ljava/util/Set;Ljava/util/Set;ILkotlin/coroutines/Continuation;)V

    .line 298
    .line 299
    .line 300
    invoke-static {v6, v12, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v6

    .line 304
    if-ne v6, v2, :cond_c

    .line 305
    .line 306
    goto/16 :goto_c

    .line 307
    .line 308
    :cond_c
    :goto_5
    check-cast v6, Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;

    .line 309
    .line 310
    if-eqz v6, :cond_17

    .line 311
    .line 312
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 313
    .line 314
    .line 315
    move-result-object v8

    .line 316
    if-eqz v8, :cond_d

    .line 317
    .line 318
    array-length v8, v8

    .line 319
    if-nez v8, :cond_17

    .line 320
    .line 321
    :cond_d
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;

    .line 322
    .line 323
    .line 324
    move-result-object v8

    .line 325
    if-eqz v8, :cond_e

    .line 326
    .line 327
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 328
    .line 329
    .line 330
    move-result-object v8

    .line 331
    if-eqz v8, :cond_e

    .line 332
    .line 333
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getContainers()Lcom/apple/android/music/mediaapi/models/internals/Containers;

    .line 334
    .line 335
    .line 336
    move-result-object v8

    .line 337
    if-eqz v8, :cond_e

    .line 338
    .line 339
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Containers;->getOrder()[Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v8

    .line 343
    goto :goto_6

    .line 344
    :cond_e
    move-object v8, v9

    .line 345
    :goto_6
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;

    .line 346
    .line 347
    .line 348
    move-result-object v6

    .line 349
    if-eqz v6, :cond_f

    .line 350
    .line 351
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;->getContainers()Ljava/util/Map;

    .line 352
    .line 353
    .line 354
    move-result-object v6

    .line 355
    goto :goto_7

    .line 356
    :cond_f
    move-object v6, v9

    .line 357
    :goto_7
    if-eqz v8, :cond_15

    .line 358
    .line 359
    array-length v11, v8

    .line 360
    if-nez v11, :cond_10

    .line 361
    .line 362
    goto :goto_9

    .line 363
    :cond_10
    if-eqz v6, :cond_15

    .line 364
    .line 365
    invoke-interface {v6}, Ljava/util/Map;->isEmpty()Z

    .line 366
    .line 367
    .line 368
    move-result v11

    .line 369
    if-eqz v11, :cond_11

    .line 370
    .line 371
    goto :goto_9

    .line 372
    :cond_11
    invoke-static {v4, v8, v6}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->access$hasConcerts(Lcom/apple/android/music/concerts/ConcertHubViewModel;[Ljava/lang/String;Ljava/util/Map;)Z

    .line 373
    .line 374
    .line 375
    move-result v4

    .line 376
    if-nez v4, :cond_12

    .line 377
    .line 378
    goto :goto_9

    .line 379
    :cond_12
    new-instance v3, Ljava/util/ArrayList;

    .line 380
    .line 381
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 382
    .line 383
    .line 384
    array-length v4, v8

    .line 385
    const/4 v7, 0x0

    .line 386
    :goto_8
    if-ge v7, v4, :cond_14

    .line 387
    .line 388
    aget-object v11, v8, v7

    .line 389
    .line 390
    invoke-interface {v6, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v12

    .line 394
    check-cast v12, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 395
    .line 396
    if-eqz v12, :cond_13

    .line 397
    .line 398
    new-instance v13, Lkotlin/Pair;

    .line 399
    .line 400
    invoke-direct {v13, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    :cond_13
    add-int/2addr v7, v1

    .line 407
    goto :goto_8

    .line 408
    :cond_14
    new-instance v1, Lcom/apple/android/music/concerts/y$f;

    .line 409
    .line 410
    invoke-virtual {v6}, Ljava/lang/Object;->hashCode()I

    .line 411
    .line 412
    .line 413
    move-result v4

    .line 414
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v4

    .line 418
    invoke-direct {v1, v4, v3}, Lcom/apple/android/music/concerts/y$f;-><init>(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 419
    .line 420
    .line 421
    goto :goto_b

    .line 422
    :cond_15
    :goto_9
    if-nez v7, :cond_16

    .line 423
    .line 424
    invoke-interface {v3}, Ljava/util/Set;->isEmpty()Z

    .line 425
    .line 426
    .line 427
    move-result v1

    .line 428
    if-eqz v1, :cond_16

    .line 429
    .line 430
    sget-object v1, Lcom/apple/android/music/concerts/y$b;->a:Lcom/apple/android/music/concerts/y$b;

    .line 431
    .line 432
    goto :goto_b

    .line 433
    :cond_16
    sget-object v1, Lcom/apple/android/music/concerts/y$a;->a:Lcom/apple/android/music/concerts/y$a;

    .line 434
    .line 435
    goto :goto_b

    .line 436
    :cond_17
    new-instance v1, Lcom/apple/android/music/concerts/y$c;

    .line 437
    .line 438
    if-eqz v6, :cond_18

    .line 439
    .line 440
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 441
    .line 442
    .line 443
    move-result-object v3

    .line 444
    if-eqz v3, :cond_18

    .line 445
    .line 446
    invoke-static {v3}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 447
    .line 448
    .line 449
    move-result-object v3

    .line 450
    goto :goto_a

    .line 451
    :cond_18
    move-object v3, v9

    .line 452
    :goto_a
    invoke-direct {v1, v3}, Lcom/apple/android/music/concerts/y$c;-><init>(Ljava/util/List;)V

    .line 453
    .line 454
    .line 455
    :goto_b
    iput-object v9, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->e:Ljava/lang/Object;

    .line 456
    .line 457
    iput-object v9, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->a:Ljava/lang/Object;

    .line 458
    .line 459
    iput-object v9, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->b:Ljava/lang/Object;

    .line 460
    .line 461
    iput v5, v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$j;->d:I

    .line 462
    .line 463
    invoke-interface {v10, v1, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    if-ne v0, v2, :cond_19

    .line 468
    .line 469
    :goto_c
    return-object v2

    .line 470
    :cond_19
    :goto_d
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 471
    .line 472
    return-object v0
.end method
