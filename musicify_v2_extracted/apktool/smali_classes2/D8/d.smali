.class public final LD8/d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "com.apple.android.music.download.v3.lyrics.LyricsDownloader$downloadLyrics$1"
    f = "LyricsDownloader.kt"
    l = {
        0x43,
        0x49,
        0x4f,
        0x58,
        0x5b,
        0x5d,
        0x65,
        0x69
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:I

.field public final synthetic d:LD8/b;

.field public final synthetic e:LD8/c;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public constructor <init>(LD8/b;LD8/c;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD8/b;",
            "LD8/c;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LD8/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LD8/d;->d:LD8/b;

    .line 2
    .line 3
    iput-object p2, p0, LD8/d;->e:LD8/c;

    .line 4
    .line 5
    iput-object p3, p0, LD8/d;->f:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance p1, LD8/d;

    .line 2
    .line 3
    iget-object v0, p0, LD8/d;->e:LD8/c;

    .line 4
    .line 5
    iget-object v1, p0, LD8/d;->f:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, LD8/d;->d:LD8/b;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, LD8/d;-><init>(LD8/b;LD8/c;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LD8/d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LD8/d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LD8/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LD8/d;->c:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, LD8/d;->e:LD8/c;

    .line 7
    .line 8
    packed-switch v1, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 14
    .line 15
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0

    .line 19
    :pswitch_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_e

    .line 23
    .line 24
    :pswitch_1
    iget-object v1, p0, LD8/d;->a:Ljava/lang/String;

    .line 25
    .line 26
    :goto_0
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    goto/16 :goto_e

    .line 30
    .line 31
    :catch_0
    move-exception p1

    .line 32
    goto/16 :goto_c

    .line 33
    .line 34
    :pswitch_2
    iget-object v1, p0, LD8/d;->a:Ljava/lang/String;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :pswitch_3
    iget-object v1, p0, LD8/d;->a:Ljava/lang/String;

    .line 38
    .line 39
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 40
    .line 41
    .line 42
    goto/16 :goto_9

    .line 43
    .line 44
    :pswitch_4
    iget-object v1, p0, LD8/d;->b:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v4, p0, LD8/d;->a:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object p1, v4

    .line 52
    goto/16 :goto_8

    .line 53
    .line 54
    :pswitch_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_4

    .line 58
    .line 59
    :pswitch_6
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_6

    .line 63
    .line 64
    :pswitch_7
    iget-object v1, p0, LD8/d;->a:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_2

    .line 70
    .line 71
    :pswitch_8
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, LD8/d;->d:LD8/b;

    .line 75
    .line 76
    iget-object v1, p1, LD8/b;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 77
    .line 78
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsScripts()Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    const/4 v7, 0x0

    .line 95
    if-eqz v6, :cond_1

    .line 96
    .line 97
    check-cast v6, Ljava/lang/Iterable;

    .line 98
    .line 99
    new-instance v8, Ljava/util/ArrayList;

    .line 100
    .line 101
    const/16 v9, 0xa

    .line 102
    .line 103
    invoke-static {v6, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 104
    .line 105
    .line 106
    move-result v9

    .line 107
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 108
    .line 109
    .line 110
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    if-eqz v9, :cond_0

    .line 119
    .line 120
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v9

    .line 124
    check-cast v9, Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v5}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v10

    .line 130
    new-instance v11, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string v10, "-"

    .line 139
    .line 140
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_0
    new-array v5, v7, [Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    check-cast v5, [Ljava/lang/String;

    .line 161
    .line 162
    if-nez v5, :cond_2

    .line 163
    .line 164
    :cond_1
    new-array v5, v7, [Ljava/lang/String;

    .line 165
    .line 166
    :cond_2
    iget-object p1, p1, LD8/b;->b:Ljava/lang/String;

    .line 167
    .line 168
    if-nez p1, :cond_8

    .line 169
    .line 170
    invoke-virtual {v1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsLanguage()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    filled-new-array {v6}, [Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    iput-object v1, p0, LD8/d;->a:Ljava/lang/String;

    .line 183
    .line 184
    const/4 v7, 0x1

    .line 185
    iput v7, p0, LD8/d;->c:I

    .line 186
    .line 187
    check-cast v4, Lw9/Q;

    .line 188
    .line 189
    invoke-virtual {v4, p1, v6, v5, p0}, Lw9/Q;->D0(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    if-ne p1, v0, :cond_3

    .line 194
    .line 195
    goto/16 :goto_d

    .line 196
    .line 197
    :cond_3
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 198
    .line 199
    if-eqz p1, :cond_9

    .line 200
    .line 201
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    if-eqz v4, :cond_4

    .line 206
    .line 207
    goto :goto_5

    .line 208
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    if-eqz p1, :cond_5

    .line 213
    .line 214
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 219
    .line 220
    goto :goto_3

    .line 221
    :cond_5
    move-object p1, v2

    .line 222
    :goto_3
    if-nez p1, :cond_7

    .line 223
    .line 224
    iget-object p1, v3, LD8/c;->b:LQj/o0;

    .line 225
    .line 226
    new-instance v3, LD8/c$a;

    .line 227
    .line 228
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    sget-object v4, LD8/c$b;->FAILED:LD8/c$b;

    .line 232
    .line 233
    invoke-direct {v3, v1, v4, v2}, LD8/c$a;-><init>(Ljava/lang/String;LD8/c$b;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    iput-object v2, p0, LD8/d;->a:Ljava/lang/String;

    .line 237
    .line 238
    const/4 v1, 0x3

    .line 239
    iput v1, p0, LD8/d;->c:I

    .line 240
    .line 241
    invoke-virtual {p1, v3, p0}, LQj/o0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    if-ne p0, v0, :cond_6

    .line 246
    .line 247
    goto/16 :goto_d

    .line 248
    .line 249
    :cond_6
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 250
    .line 251
    return-object p0

    .line 252
    :cond_7
    invoke-static {p1}, Lx9/a2;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    :cond_8
    move-object v12, v1

    .line 257
    move-object v1, p1

    .line 258
    move-object p1, v12

    .line 259
    goto :goto_7

    .line 260
    :cond_9
    :goto_5
    iget-object p1, v3, LD8/c;->b:LQj/o0;

    .line 261
    .line 262
    new-instance v3, LD8/c$a;

    .line 263
    .line 264
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    sget-object v4, LD8/c$b;->FAILED:LD8/c$b;

    .line 268
    .line 269
    invoke-direct {v3, v1, v4, v2}, LD8/c$a;-><init>(Ljava/lang/String;LD8/c$b;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    iput-object v2, p0, LD8/d;->a:Ljava/lang/String;

    .line 273
    .line 274
    const/4 v1, 0x2

    .line 275
    iput v1, p0, LD8/d;->c:I

    .line 276
    .line 277
    invoke-virtual {p1, v3, p0}, LQj/o0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    if-ne p0, v0, :cond_a

    .line 282
    .line 283
    goto/16 :goto_d

    .line 284
    .line 285
    :cond_a
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 286
    .line 287
    return-object p0

    .line 288
    :goto_7
    iput-object p1, p0, LD8/d;->a:Ljava/lang/String;

    .line 289
    .line 290
    iput-object v1, p0, LD8/d;->b:Ljava/lang/String;

    .line 291
    .line 292
    const/4 v4, 0x4

    .line 293
    iput v4, p0, LD8/d;->c:I

    .line 294
    .line 295
    invoke-static {p0}, Lk8/V;->f(Lgi/c;)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v4

    .line 299
    if-ne v4, v0, :cond_b

    .line 300
    .line 301
    goto/16 :goto_d

    .line 302
    .line 303
    :cond_b
    :goto_8
    :try_start_2
    iget-object v4, p0, LD8/d;->f:Ljava/lang/String;

    .line 304
    .line 305
    invoke-static {v1, v4}, Lx8/a;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    iput-object p1, p0, LD8/d;->a:Ljava/lang/String;

    .line 313
    .line 314
    iput-object v2, p0, LD8/d;->b:Ljava/lang/String;

    .line 315
    .line 316
    const/4 v4, 0x5

    .line 317
    iput v4, p0, LD8/d;->c:I

    .line 318
    .line 319
    invoke-static {v3, v1, p1, p0}, LD8/c;->a(LD8/c;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 323
    if-ne v1, v0, :cond_c

    .line 324
    .line 325
    goto :goto_d

    .line 326
    :cond_c
    move-object v12, v1

    .line 327
    move-object v1, p1

    .line 328
    move-object p1, v12

    .line 329
    :goto_9
    :try_start_3
    check-cast p1, Ljava/lang/String;

    .line 330
    .line 331
    if-eqz p1, :cond_e

    .line 332
    .line 333
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 334
    .line 335
    .line 336
    move-result v4

    .line 337
    if-nez v4, :cond_d

    .line 338
    .line 339
    goto :goto_a

    .line 340
    :cond_d
    iget-object v4, v3, LD8/c;->b:LQj/o0;

    .line 341
    .line 342
    new-instance v5, LD8/c$a;

    .line 343
    .line 344
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    sget-object v6, LD8/c$b;->SUCCESS:LD8/c$b;

    .line 348
    .line 349
    invoke-direct {v5, v1, v6, p1}, LD8/c$a;-><init>(Ljava/lang/String;LD8/c$b;Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    iput-object v1, p0, LD8/d;->a:Ljava/lang/String;

    .line 353
    .line 354
    const/4 p1, 0x6

    .line 355
    iput p1, p0, LD8/d;->c:I

    .line 356
    .line 357
    invoke-virtual {v4, v5, p0}, LQj/o0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object p0

    .line 361
    if-ne p0, v0, :cond_f

    .line 362
    .line 363
    goto :goto_d

    .line 364
    :cond_e
    :goto_a
    iget-object p1, v3, LD8/c;->b:LQj/o0;

    .line 365
    .line 366
    new-instance v4, LD8/c$a;

    .line 367
    .line 368
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 369
    .line 370
    .line 371
    sget-object v5, LD8/c$b;->FAILED:LD8/c$b;

    .line 372
    .line 373
    invoke-direct {v4, v1, v5, v2}, LD8/c$a;-><init>(Ljava/lang/String;LD8/c$b;Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    iput-object v1, p0, LD8/d;->a:Ljava/lang/String;

    .line 377
    .line 378
    const/4 v5, 0x7

    .line 379
    iput v5, p0, LD8/d;->c:I

    .line 380
    .line 381
    invoke-virtual {p1, v4, p0}, LQj/o0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object p0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 385
    if-ne p0, v0, :cond_f

    .line 386
    .line 387
    goto :goto_d

    .line 388
    :goto_b
    move-object v12, v1

    .line 389
    move-object v1, p1

    .line 390
    move-object p1, v12

    .line 391
    goto :goto_c

    .line 392
    :catch_1
    move-exception v1

    .line 393
    goto :goto_b

    .line 394
    :goto_c
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    iget-object p1, v3, LD8/c;->b:LQj/o0;

    .line 398
    .line 399
    new-instance v3, LD8/c$a;

    .line 400
    .line 401
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 402
    .line 403
    .line 404
    sget-object v4, LD8/c$b;->FAILED:LD8/c$b;

    .line 405
    .line 406
    invoke-direct {v3, v1, v4, v2}, LD8/c$a;-><init>(Ljava/lang/String;LD8/c$b;Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    iput-object v2, p0, LD8/d;->a:Ljava/lang/String;

    .line 410
    .line 411
    iput-object v2, p0, LD8/d;->b:Ljava/lang/String;

    .line 412
    .line 413
    const/16 v1, 0x8

    .line 414
    .line 415
    iput v1, p0, LD8/d;->c:I

    .line 416
    .line 417
    invoke-virtual {p1, v3, p0}, LQj/o0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object p0

    .line 421
    if-ne p0, v0, :cond_f

    .line 422
    .line 423
    :goto_d
    return-object v0

    .line 424
    :cond_f
    :goto_e
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 425
    .line 426
    return-object p0

    .line 427
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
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
