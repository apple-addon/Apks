.class public abstract Ltb/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ltb/c$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:Ljava/util/ArrayList;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lxb/d$b;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ltb/g;

.field public f:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Ltb/c;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Ltb/c;->a:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v0, 0x5

    .line 19
    iput v0, p0, Ltb/c;->b:I

    .line 20
    .line 21
    new-instance v0, Lub/b;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    new-array v1, v1, [Lub/f;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    aput-object v0, v1, v2

    .line 31
    .line 32
    invoke-static {v1}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Ltb/c;->c:Ljava/util/ArrayList;

    .line 37
    .line 38
    sget-object v0, Lxb/h;->a:Ljava/util/List;

    .line 39
    .line 40
    iput-object v0, p0, Ltb/c;->d:Ljava/util/List;

    .line 41
    .line 42
    sget-object v0, Lbi/z;->a:Lbi/z;

    .line 43
    .line 44
    iput-object v0, p0, Ltb/c;->f:Ljava/util/Set;

    .line 45
    .line 46
    return-void
.end method

.method public static a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltb/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ltb/f<",
            "+",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Ltb/c$b;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Ltb/c$b;

    .line 11
    .line 12
    iget v3, v2, Ltb/c$b;->j:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Ltb/c$b;->j:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Ltb/c$b;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Ltb/c$b;-><init>(Ltb/c;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Ltb/c$b;->g:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Ltb/c$b;->j:I

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v9, 0x4

    .line 38
    const/4 v10, 0x3

    .line 39
    const/4 v11, 0x2

    .line 40
    const/4 v12, 0x1

    .line 41
    if-eqz v4, :cond_5

    .line 42
    .line 43
    if-eq v4, v12, :cond_4

    .line 44
    .line 45
    if-eq v4, v11, :cond_3

    .line 46
    .line 47
    if-eq v4, v10, :cond_2

    .line 48
    .line 49
    if-ne v4, v9, :cond_1

    .line 50
    .line 51
    iget v0, v2, Ltb/c$b;->f:I

    .line 52
    .line 53
    iget-object v4, v2, Ltb/c$b;->e:Ljava/util/ArrayList;

    .line 54
    .line 55
    iget-object v13, v2, Ltb/c$b;->d:Lkotlin/jvm/internal/B;

    .line 56
    .line 57
    iget-object v14, v2, Ltb/c$b;->c:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v14, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 60
    .line 61
    iget-object v15, v2, Ltb/c$b;->b:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v15, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 64
    .line 65
    const-wide/16 v16, 0x0

    .line 66
    .line 67
    iget-object v7, v2, Ltb/c$b;->a:Ltb/c;

    .line 68
    .line 69
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-object v6, v4

    .line 73
    move/from16 v25, v12

    .line 74
    .line 75
    :goto_1
    move-object v4, v7

    .line 76
    goto/16 :goto_16

    .line 77
    .line 78
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 79
    .line 80
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 81
    .line 82
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v0

    .line 86
    :cond_2
    const-wide/16 v16, 0x0

    .line 87
    .line 88
    iget v0, v2, Ltb/c$b;->f:I

    .line 89
    .line 90
    iget-object v4, v2, Ltb/c$b;->b:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v4, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 93
    .line 94
    iget-object v7, v2, Ltb/c$b;->a:Ltb/c;

    .line 95
    .line 96
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :goto_2
    move/from16 v21, v0

    .line 100
    .line 101
    goto/16 :goto_a

    .line 102
    .line 103
    :cond_3
    const-wide/16 v16, 0x0

    .line 104
    .line 105
    iget v0, v2, Ltb/c$b;->f:I

    .line 106
    .line 107
    iget-object v4, v2, Ltb/c$b;->c:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v4, Ljava/util/Iterator;

    .line 110
    .line 111
    iget-object v7, v2, Ltb/c$b;->b:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v7, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 114
    .line 115
    iget-object v8, v2, Ltb/c$b;->a:Ltb/c;

    .line 116
    .line 117
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    move-object v1, v7

    .line 121
    goto/16 :goto_9

    .line 122
    .line 123
    :cond_4
    const-wide/16 v16, 0x0

    .line 124
    .line 125
    iget-object v0, v2, Ltb/c$b;->b:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 128
    .line 129
    iget-object v4, v2, Ltb/c$b;->a:Ltb/c;

    .line 130
    .line 131
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_5
    const-wide/16 v16, 0x0

    .line 136
    .line 137
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    new-instance v1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 141
    .line 142
    invoke-direct {v1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;-><init>()V

    .line 143
    .line 144
    .line 145
    iput-object v0, v2, Ltb/c$b;->a:Ltb/c;

    .line 146
    .line 147
    iput-object v1, v2, Ltb/c$b;->b:Ljava/lang/Object;

    .line 148
    .line 149
    iput v12, v2, Ltb/c$b;->j:I

    .line 150
    .line 151
    move-object v4, v0

    .line 152
    check-cast v4, Ltb/b;

    .line 153
    .line 154
    invoke-virtual {v4, v1, v2}, Ltb/b;->d(Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;Lgi/c;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    if-ne v0, v3, :cond_6

    .line 159
    .line 160
    goto/16 :goto_15

    .line 161
    .line 162
    :cond_6
    move-object v0, v1

    .line 163
    :goto_3
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->build()Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    iget-object v1, v4, Ltb/c;->a:Ljava/lang/String;

    .line 168
    .line 169
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    if-eqz v1, :cond_7

    .line 174
    .line 175
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    :cond_7
    move v1, v6

    .line 179
    :goto_4
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 184
    .line 185
    .line 186
    invoke-static {}, Llb/a;->j()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v8

    .line 190
    const-string v13, "User-Agent"

    .line 191
    .line 192
    invoke-virtual {v7, v13, v8}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 196
    .line 197
    .line 198
    move-result-object v7

    .line 199
    invoke-virtual {v7}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 200
    .line 201
    .line 202
    move-result-object v7

    .line 203
    invoke-interface {v7}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 204
    .line 205
    .line 206
    move-result-wide v7

    .line 207
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 208
    .line 209
    .line 210
    move-result-object v13

    .line 211
    cmp-long v7, v7, v16

    .line 212
    .line 213
    if-eqz v7, :cond_8

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_8
    move-object v13, v5

    .line 217
    :goto_5
    if-eqz v13, :cond_9

    .line 218
    .line 219
    invoke-virtual {v13}, Ljava/lang/Number;->longValue()J

    .line 220
    .line 221
    .line 222
    move-result-wide v7

    .line 223
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 224
    .line 225
    .line 226
    move-result-object v13

    .line 227
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    const-string v8, "X-Dsid"

    .line 232
    .line 233
    invoke-virtual {v13, v8, v7}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    :cond_9
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 237
    .line 238
    .line 239
    move-result-object v7

    .line 240
    const-string v8, "Accept"

    .line 241
    .line 242
    const-string v13, "*/*"

    .line 243
    .line 244
    invoke-virtual {v7, v8, v13}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 248
    .line 249
    .line 250
    move-result-object v7

    .line 251
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 252
    .line 253
    .line 254
    move-result-object v8

    .line 255
    invoke-virtual {v8}, Llb/a;->g()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v8

    .line 259
    const-string v13, "_"

    .line 260
    .line 261
    invoke-static {v8, v13, v6}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 262
    .line 263
    .line 264
    move-result v14

    .line 265
    if-eqz v14, :cond_c

    .line 266
    .line 267
    const-string v14, "-"

    .line 268
    .line 269
    invoke-static {v8, v13, v14}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v8

    .line 273
    const-string v13, "zh-CN"

    .line 274
    .line 275
    invoke-virtual {v8, v13}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 276
    .line 277
    .line 278
    move-result v13

    .line 279
    if-eqz v13, :cond_a

    .line 280
    .line 281
    const-string v8, "zh-Hans"

    .line 282
    .line 283
    goto :goto_6

    .line 284
    :cond_a
    const-string v13, "zh-TW"

    .line 285
    .line 286
    invoke-virtual {v8, v13}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 287
    .line 288
    .line 289
    move-result v13

    .line 290
    if-nez v13, :cond_b

    .line 291
    .line 292
    const-string v13, "zh-HK"

    .line 293
    .line 294
    invoke-virtual {v8, v13}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 295
    .line 296
    .line 297
    move-result v13

    .line 298
    if-eqz v13, :cond_c

    .line 299
    .line 300
    :cond_b
    const-string v8, "zh-Hant"

    .line 301
    .line 302
    :cond_c
    :goto_6
    const-string v13, "Accept-Language"

    .line 303
    .line 304
    invoke-virtual {v7, v13, v8}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 308
    .line 309
    .line 310
    move-result-object v7

    .line 311
    invoke-virtual {v7}, Llb/b;->k()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v7

    .line 315
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 316
    .line 317
    .line 318
    move-result v7

    .line 319
    if-lez v7, :cond_d

    .line 320
    .line 321
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 322
    .line 323
    .line 324
    move-result-object v7

    .line 325
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 326
    .line 327
    .line 328
    move-result-object v8

    .line 329
    invoke-virtual {v8}, Llb/b;->k()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v8

    .line 333
    const-string v13, "X-Apple-Store-Front"

    .line 334
    .line 335
    invoke-virtual {v7, v13, v8}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 336
    .line 337
    .line 338
    :cond_d
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 339
    .line 340
    .line 341
    move-result-object v7

    .line 342
    invoke-virtual {v7}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 343
    .line 344
    .line 345
    move-result-object v18

    .line 346
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 347
    .line 348
    .line 349
    move-result-object v7

    .line 350
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v19

    .line 354
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 355
    .line 356
    .line 357
    move-result-object v7

    .line 358
    invoke-virtual {v7}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 359
    .line 360
    .line 361
    move-result-object v7

    .line 362
    invoke-interface {v7}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 363
    .line 364
    .line 365
    move-result-wide v20

    .line 366
    const/16 v22, 0x0

    .line 367
    .line 368
    const/16 v23, 0x4

    .line 369
    .line 370
    const/16 v24, 0x0

    .line 371
    .line 372
    invoke-static/range {v18 .. v24}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface$DefaultImpls;->getCookieForHttpHeader$default(Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;Ljava/lang/String;JLoi/p;ILjava/lang/Object;)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v7

    .line 376
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 377
    .line 378
    .line 379
    move-result v8

    .line 380
    if-lez v8, :cond_e

    .line 381
    .line 382
    goto :goto_7

    .line 383
    :cond_e
    move-object v7, v5

    .line 384
    :goto_7
    const-string v8, "Cookie"

    .line 385
    .line 386
    if-eqz v7, :cond_f

    .line 387
    .line 388
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 389
    .line 390
    .line 391
    move-result-object v13

    .line 392
    invoke-virtual {v13, v8, v7}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    :cond_f
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 396
    .line 397
    .line 398
    move-result-object v7

    .line 399
    invoke-virtual {v7}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 400
    .line 401
    .line 402
    move-result-object v7

    .line 403
    invoke-interface {v7}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 404
    .line 405
    .line 406
    move-result-object v7

    .line 407
    if-eqz v7, :cond_10

    .line 408
    .line 409
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 410
    .line 411
    .line 412
    move-result-object v13

    .line 413
    invoke-virtual {v13}, Llb/b;->f()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;

    .line 414
    .line 415
    .line 416
    move-result-object v13

    .line 417
    invoke-virtual {v7, v13}, Lcom/apple/android/music/storeapi/model/Account;->getxToken(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v7

    .line 421
    if-nez v7, :cond_11

    .line 422
    .line 423
    :cond_10
    const-string v7, ""

    .line 424
    .line 425
    :cond_11
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 426
    .line 427
    .line 428
    move-result v13

    .line 429
    if-lez v13, :cond_12

    .line 430
    .line 431
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 432
    .line 433
    .line 434
    move-result-object v13

    .line 435
    const-string v14, "X-Token"

    .line 436
    .line 437
    invoke-virtual {v13, v14, v7}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 438
    .line 439
    .line 440
    :cond_12
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 441
    .line 442
    .line 443
    move-result-object v7

    .line 444
    invoke-virtual {v7, v8}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    iget-object v7, v4, Ltb/c;->f:Ljava/util/Set;

    .line 448
    .line 449
    move-object/from16 v18, v7

    .line 450
    .line 451
    check-cast v18, Ljava/lang/Iterable;

    .line 452
    .line 453
    const/16 v21, 0x0

    .line 454
    .line 455
    const/16 v22, 0x0

    .line 456
    .line 457
    const-string v19, ", "

    .line 458
    .line 459
    const/16 v20, 0x0

    .line 460
    .line 461
    const/16 v23, 0x3e

    .line 462
    .line 463
    invoke-static/range {v18 .. v23}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    iget-object v7, v4, Ltb/c;->f:Ljava/util/Set;

    .line 467
    .line 468
    check-cast v7, Ljava/lang/Iterable;

    .line 469
    .line 470
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 471
    .line 472
    .line 473
    move-result-object v7

    .line 474
    :goto_8
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 475
    .line 476
    .line 477
    move-result v8

    .line 478
    if-eqz v8, :cond_13

    .line 479
    .line 480
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v8

    .line 484
    check-cast v8, Ljava/lang/String;

    .line 485
    .line 486
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 487
    .line 488
    .line 489
    move-result-object v13

    .line 490
    invoke-virtual {v13, v8}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->remove(Ljava/lang/String;)V

    .line 491
    .line 492
    .line 493
    goto :goto_8

    .line 494
    :cond_13
    iget-object v7, v4, Ltb/c;->c:Ljava/util/ArrayList;

    .line 495
    .line 496
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 497
    .line 498
    .line 499
    move-result-object v7

    .line 500
    move v8, v1

    .line 501
    move-object v1, v0

    .line 502
    move v0, v8

    .line 503
    move-object v8, v4

    .line 504
    move-object v4, v7

    .line 505
    :cond_14
    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 506
    .line 507
    .line 508
    move-result v7

    .line 509
    if-eqz v7, :cond_15

    .line 510
    .line 511
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object v7

    .line 515
    check-cast v7, Lub/f;

    .line 516
    .line 517
    iput-object v8, v2, Ltb/c$b;->a:Ltb/c;

    .line 518
    .line 519
    iput-object v1, v2, Ltb/c$b;->b:Ljava/lang/Object;

    .line 520
    .line 521
    iput-object v4, v2, Ltb/c$b;->c:Ljava/lang/Object;

    .line 522
    .line 523
    iput-object v5, v2, Ltb/c$b;->d:Lkotlin/jvm/internal/B;

    .line 524
    .line 525
    iput-object v5, v2, Ltb/c$b;->e:Ljava/util/ArrayList;

    .line 526
    .line 527
    iput v0, v2, Ltb/c$b;->f:I

    .line 528
    .line 529
    iput v11, v2, Ltb/c$b;->j:I

    .line 530
    .line 531
    invoke-interface {v7, v1, v2}, Lub/f;->a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object v7

    .line 535
    if-ne v7, v3, :cond_14

    .line 536
    .line 537
    goto/16 :goto_15

    .line 538
    .line 539
    :cond_15
    sget-object v4, Lsb/d;->a:Lsb/d$b;

    .line 540
    .line 541
    invoke-static {}, Lsb/d$a;->a()Lsb/c;

    .line 542
    .line 543
    .line 544
    move-result-object v4

    .line 545
    iput-object v8, v2, Ltb/c$b;->a:Ltb/c;

    .line 546
    .line 547
    iput-object v1, v2, Ltb/c$b;->b:Ljava/lang/Object;

    .line 548
    .line 549
    iput-object v5, v2, Ltb/c$b;->c:Ljava/lang/Object;

    .line 550
    .line 551
    iput-object v5, v2, Ltb/c$b;->d:Lkotlin/jvm/internal/B;

    .line 552
    .line 553
    iput-object v5, v2, Ltb/c$b;->e:Ljava/util/ArrayList;

    .line 554
    .line 555
    iput v0, v2, Ltb/c$b;->f:I

    .line 556
    .line 557
    iput v10, v2, Ltb/c$b;->j:I

    .line 558
    .line 559
    invoke-interface {v4, v1, v2}, Lsb/c;->a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lgi/c;)Ljava/lang/Object;

    .line 560
    .line 561
    .line 562
    move-result-object v4

    .line 563
    if-ne v4, v3, :cond_16

    .line 564
    .line 565
    goto/16 :goto_15

    .line 566
    .line 567
    :cond_16
    move-object v7, v4

    .line 568
    move-object v4, v1

    .line 569
    move-object v1, v7

    .line 570
    move-object v7, v8

    .line 571
    goto/16 :goto_2

    .line 572
    .line 573
    :goto_a
    check-cast v1, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 574
    .line 575
    new-instance v13, Lkotlin/jvm/internal/B;

    .line 576
    .line 577
    invoke-direct {v13}, Lkotlin/jvm/internal/B;-><init>()V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getStatusCode()I

    .line 581
    .line 582
    .line 583
    move-result v0

    .line 584
    const/16 v8, 0x12e

    .line 585
    .line 586
    if-eq v0, v8, :cond_18

    .line 587
    .line 588
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getStatusCode()I

    .line 589
    .line 590
    .line 591
    move-result v0

    .line 592
    const/16 v8, 0x133

    .line 593
    .line 594
    if-ne v0, v8, :cond_17

    .line 595
    .line 596
    goto :goto_b

    .line 597
    :cond_17
    move v0, v6

    .line 598
    goto :goto_c

    .line 599
    :cond_18
    :goto_b
    move v0, v12

    .line 600
    :goto_c
    iput-boolean v0, v13, Lkotlin/jvm/internal/B;->a:Z

    .line 601
    .line 602
    if-eqz v0, :cond_1b

    .line 603
    .line 604
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 605
    .line 606
    .line 607
    move-result-object v0

    .line 608
    const-string v8, "location"

    .line 609
    .line 610
    invoke-virtual {v0, v8}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    if-eqz v0, :cond_1a

    .line 615
    .line 616
    :try_start_0
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 617
    .line 618
    .line 619
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 620
    goto :goto_d

    .line 621
    :catch_0
    move-object v0, v5

    .line 622
    :goto_d
    if-eqz v0, :cond_19

    .line 623
    .line 624
    iget-object v8, v7, Ltb/c;->a:Ljava/lang/String;

    .line 625
    .line 626
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 627
    .line 628
    .line 629
    move-result-object v8

    .line 630
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 634
    .line 635
    .line 636
    invoke-virtual {v4, v0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->setUri(Landroid/net/Uri;)V

    .line 637
    .line 638
    .line 639
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 640
    .line 641
    .line 642
    move-result-object v0

    .line 643
    const-string v8, "host"

    .line 644
    .line 645
    invoke-virtual {v0, v8}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->remove(Ljava/lang/String;)V

    .line 646
    .line 647
    .line 648
    goto :goto_e

    .line 649
    :cond_19
    iget-object v0, v7, Ltb/c;->a:Ljava/lang/String;

    .line 650
    .line 651
    iput-boolean v6, v13, Lkotlin/jvm/internal/B;->a:Z

    .line 652
    .line 653
    goto :goto_e

    .line 654
    :cond_1a
    iget-object v0, v7, Ltb/c;->a:Ljava/lang/String;

    .line 655
    .line 656
    iput-boolean v6, v13, Lkotlin/jvm/internal/B;->a:Z

    .line 657
    .line 658
    :cond_1b
    :goto_e
    sget-object v0, Lxb/h;->a:Ljava/util/List;

    .line 659
    .line 660
    iget-object v0, v7, Ltb/c;->d:Ljava/util/List;

    .line 661
    .line 662
    invoke-static {v0, v1}, Lxb/h;->a(Ljava/util/List;Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/ArrayList;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    sget-object v8, Lxb/d$c;->DeviceLinkCreateAccount:Lxb/d$c;

    .line 667
    .line 668
    invoke-static {v0, v8}, Lxb/i;->a(Ljava/util/ArrayList;Lxb/d$c;)Lxb/d;

    .line 669
    .line 670
    .line 671
    move-result-object v8

    .line 672
    check-cast v8, Lwb/j;

    .line 673
    .line 674
    if-eqz v8, :cond_1c

    .line 675
    .line 676
    iget-wide v14, v8, Lwb/j;->a:J

    .line 677
    .line 678
    goto :goto_10

    .line 679
    :cond_1c
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 680
    .line 681
    .line 682
    move-result-object v8

    .line 683
    invoke-virtual {v8}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 684
    .line 685
    .line 686
    move-result-object v8

    .line 687
    invoke-interface {v8}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 688
    .line 689
    .line 690
    move-result-object v8

    .line 691
    if-eqz v8, :cond_1d

    .line 692
    .line 693
    invoke-virtual {v8}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 694
    .line 695
    .line 696
    move-result-wide v14

    .line 697
    goto :goto_10

    .line 698
    :cond_1d
    sget-object v8, Lxb/d$c;->CreateAccount:Lxb/d$c;

    .line 699
    .line 700
    invoke-static {v0, v8}, Lxb/i;->a(Ljava/util/ArrayList;Lxb/d$c;)Lxb/d;

    .line 701
    .line 702
    .line 703
    move-result-object v8

    .line 704
    check-cast v8, Lwb/a;

    .line 705
    .line 706
    if-eqz v8, :cond_1e

    .line 707
    .line 708
    iget-object v8, v8, Lwb/a;->c:Ljava/lang/Long;

    .line 709
    .line 710
    goto :goto_f

    .line 711
    :cond_1e
    move-object v8, v5

    .line 712
    :goto_f
    if-eqz v8, :cond_1f

    .line 713
    .line 714
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 715
    .line 716
    .line 717
    move-result-wide v14

    .line 718
    goto :goto_10

    .line 719
    :cond_1f
    move-wide/from16 v14, v16

    .line 720
    .line 721
    :goto_10
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 722
    .line 723
    .line 724
    move-result-object v8

    .line 725
    invoke-virtual {v8}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->getHeaders$StoreApi_musicRelease()Ljava/util/List;

    .line 726
    .line 727
    .line 728
    move-result-object v8

    .line 729
    check-cast v8, Ljava/lang/Iterable;

    .line 730
    .line 731
    new-instance v6, Ljava/util/ArrayList;

    .line 732
    .line 733
    const/16 v10, 0xa

    .line 734
    .line 735
    invoke-static {v8, v10}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 736
    .line 737
    .line 738
    move-result v10

    .line 739
    invoke-direct {v6, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 740
    .line 741
    .line 742
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 743
    .line 744
    .line 745
    move-result-object v8

    .line 746
    :goto_11
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 747
    .line 748
    .line 749
    move-result v10

    .line 750
    if-eqz v10, :cond_20

    .line 751
    .line 752
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 753
    .line 754
    .line 755
    move-result-object v10

    .line 756
    check-cast v10, Lkotlin/Pair;

    .line 757
    .line 758
    new-instance v11, Lkotlin/Pair;

    .line 759
    .line 760
    move/from16 v25, v12

    .line 761
    .line 762
    invoke-virtual {v10}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 763
    .line 764
    .line 765
    move-result-object v12

    .line 766
    invoke-virtual {v10}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 767
    .line 768
    .line 769
    move-result-object v10

    .line 770
    invoke-direct {v11, v12, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 771
    .line 772
    .line 773
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 774
    .line 775
    .line 776
    move/from16 v12, v25

    .line 777
    .line 778
    const/4 v11, 0x2

    .line 779
    goto :goto_11

    .line 780
    :cond_20
    move/from16 v25, v12

    .line 781
    .line 782
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 783
    .line 784
    .line 785
    move-result-object v8

    .line 786
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 787
    .line 788
    .line 789
    move-result-object v8

    .line 790
    new-instance v10, Ljk/t$a;

    .line 791
    .line 792
    invoke-direct {v10}, Ljk/t$a;-><init>()V

    .line 793
    .line 794
    .line 795
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 796
    .line 797
    .line 798
    move-result-object v6

    .line 799
    :goto_12
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 800
    .line 801
    .line 802
    move-result v11

    .line 803
    if-eqz v11, :cond_21

    .line 804
    .line 805
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 806
    .line 807
    .line 808
    move-result-object v11

    .line 809
    check-cast v11, Lkotlin/Pair;

    .line 810
    .line 811
    invoke-virtual {v11}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 812
    .line 813
    .line 814
    move-result-object v12

    .line 815
    check-cast v12, Ljava/lang/String;

    .line 816
    .line 817
    invoke-virtual {v11}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 818
    .line 819
    .line 820
    move-result-object v11

    .line 821
    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 822
    .line 823
    .line 824
    move-result-object v11

    .line 825
    invoke-virtual {v10, v12, v11}, Ljk/t$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 826
    .line 827
    .line 828
    goto :goto_12

    .line 829
    :cond_21
    invoke-virtual {v10}, Ljk/t$a;->e()Ljk/t;

    .line 830
    .line 831
    .line 832
    move-result-object v6

    .line 833
    :try_start_1
    new-instance v10, Ljk/u$a;

    .line 834
    .line 835
    invoke-direct {v10}, Ljk/u$a;-><init>()V

    .line 836
    .line 837
    .line 838
    invoke-virtual {v10, v5, v8}, Ljk/u$a;->d(Ljk/u;Ljava/lang/String;)V

    .line 839
    .line 840
    .line 841
    invoke-virtual {v10}, Ljk/u$a;->b()Ljk/u;

    .line 842
    .line 843
    .line 844
    move-result-object v8
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 845
    goto :goto_13

    .line 846
    :catch_1
    move-object v8, v5

    .line 847
    :goto_13
    sget-object v10, Ljk/l;->j:Ljava/util/regex/Pattern;

    .line 848
    .line 849
    invoke-static {v8, v6}, Ljk/l$b;->c(Ljk/u;Ljk/t;)Ljava/util/List;

    .line 850
    .line 851
    .line 852
    move-result-object v6

    .line 853
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 854
    .line 855
    .line 856
    move-result-object v8

    .line 857
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 858
    .line 859
    .line 860
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 861
    .line 862
    .line 863
    check-cast v6, Ljava/lang/Iterable;

    .line 864
    .line 865
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 866
    .line 867
    .line 868
    move-result-object v6

    .line 869
    :goto_14
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 870
    .line 871
    .line 872
    move-result v8

    .line 873
    if-eqz v8, :cond_22

    .line 874
    .line 875
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 876
    .line 877
    .line 878
    move-result-object v8

    .line 879
    check-cast v8, Ljk/l;

    .line 880
    .line 881
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 882
    .line 883
    .line 884
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 885
    .line 886
    .line 887
    move-result-object v10

    .line 888
    invoke-virtual {v10}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 889
    .line 890
    .line 891
    move-result-object v10

    .line 892
    invoke-virtual {v8}, Ljk/l;->toString()Ljava/lang/String;

    .line 893
    .line 894
    .line 895
    move-result-object v8

    .line 896
    invoke-interface {v10, v8, v14, v15}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->setCookieFromHeaderValue(Ljava/lang/String;J)V

    .line 897
    .line 898
    .line 899
    goto :goto_14

    .line 900
    :cond_22
    new-instance v18, Lxb/a;

    .line 901
    .line 902
    iget-object v6, v7, Ltb/c;->e:Ltb/g;

    .line 903
    .line 904
    const/16 v23, 0x0

    .line 905
    .line 906
    move-object/from16 v20, v1

    .line 907
    .line 908
    move-object/from16 v19, v4

    .line 909
    .line 910
    move-object/from16 v22, v6

    .line 911
    .line 912
    invoke-direct/range {v18 .. v23}, Lxb/a;-><init>(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;ILtb/g;Lcom/apple/android/music/commerce/fragments/J;)V

    .line 913
    .line 914
    .line 915
    move-object/from16 v4, v18

    .line 916
    .line 917
    move-object/from16 v15, v19

    .line 918
    .line 919
    move-object/from16 v14, v20

    .line 920
    .line 921
    move/from16 v1, v21

    .line 922
    .line 923
    new-instance v6, Lxb/g;

    .line 924
    .line 925
    invoke-direct {v6}, Lxb/g;-><init>()V

    .line 926
    .line 927
    .line 928
    iput-object v7, v2, Ltb/c$b;->a:Ltb/c;

    .line 929
    .line 930
    iput-object v15, v2, Ltb/c$b;->b:Ljava/lang/Object;

    .line 931
    .line 932
    iput-object v14, v2, Ltb/c$b;->c:Ljava/lang/Object;

    .line 933
    .line 934
    iput-object v13, v2, Ltb/c$b;->d:Lkotlin/jvm/internal/B;

    .line 935
    .line 936
    iput-object v0, v2, Ltb/c$b;->e:Ljava/util/ArrayList;

    .line 937
    .line 938
    iput v1, v2, Ltb/c$b;->f:I

    .line 939
    .line 940
    iput v9, v2, Ltb/c$b;->j:I

    .line 941
    .line 942
    invoke-virtual {v6, v0, v4, v2}, Lxb/g;->a(Ljava/util/ArrayList;Lxb/a;Lgi/c;)Ljava/lang/Enum;

    .line 943
    .line 944
    .line 945
    move-result-object v4

    .line 946
    if-ne v4, v3, :cond_23

    .line 947
    .line 948
    :goto_15
    return-object v3

    .line 949
    :cond_23
    move-object v6, v0

    .line 950
    move v0, v1

    .line 951
    move-object v1, v4

    .line 952
    goto/16 :goto_1

    .line 953
    .line 954
    :goto_16
    check-cast v1, Lxb/d$a;

    .line 955
    .line 956
    add-int/lit8 v0, v0, 0x1

    .line 957
    .line 958
    invoke-virtual {v4, v15, v14, v6}, Ltb/c;->c(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;Ljava/util/List;)Z

    .line 959
    .line 960
    .line 961
    move-result v6

    .line 962
    iget-boolean v7, v13, Lkotlin/jvm/internal/B;->a:Z

    .line 963
    .line 964
    if-nez v7, :cond_25

    .line 965
    .line 966
    sget-object v7, Lxb/d$a;->ReExecute:Lxb/d$a;

    .line 967
    .line 968
    if-eq v1, v7, :cond_25

    .line 969
    .line 970
    if-eqz v6, :cond_24

    .line 971
    .line 972
    goto :goto_17

    .line 973
    :cond_24
    const/4 v6, 0x0

    .line 974
    goto :goto_18

    .line 975
    :cond_25
    :goto_17
    move/from16 v6, v25

    .line 976
    .line 977
    :goto_18
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 978
    .line 979
    .line 980
    if-eqz v6, :cond_26

    .line 981
    .line 982
    invoke-virtual {v15}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 983
    .line 984
    .line 985
    move-result-object v1

    .line 986
    const-string v7, "X-APPLE-ANISETTE-RETRY"

    .line 987
    .line 988
    const-string v8, "true"

    .line 989
    .line 990
    invoke-virtual {v1, v7, v8}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 991
    .line 992
    .line 993
    iget-object v1, v4, Ltb/c;->c:Ljava/util/ArrayList;

    .line 994
    .line 995
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 996
    .line 997
    .line 998
    move-result-object v1

    .line 999
    :goto_19
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1000
    .line 1001
    .line 1002
    move-result v7

    .line 1003
    if-eqz v7, :cond_26

    .line 1004
    .line 1005
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v7

    .line 1009
    check-cast v7, Lub/f;

    .line 1010
    .line 1011
    invoke-interface {v7, v15}, Lub/f;->b(Lcom/apple/android/music/storeapi/modelprivate/Request;)V

    .line 1012
    .line 1013
    .line 1014
    goto :goto_19

    .line 1015
    :cond_26
    if-eqz v6, :cond_28

    .line 1016
    .line 1017
    iget v1, v4, Ltb/c;->b:I

    .line 1018
    .line 1019
    if-lt v0, v1, :cond_27

    .line 1020
    .line 1021
    goto :goto_1a

    .line 1022
    :cond_27
    move v1, v0

    .line 1023
    move-object v0, v15

    .line 1024
    move/from16 v12, v25

    .line 1025
    .line 1026
    const/4 v6, 0x0

    .line 1027
    const/4 v10, 0x3

    .line 1028
    const/4 v11, 0x2

    .line 1029
    goto/16 :goto_4

    .line 1030
    .line 1031
    :cond_28
    :goto_1a
    new-instance v0, Ltb/f;

    .line 1032
    .line 1033
    invoke-direct {v0, v15, v14}, Ltb/f;-><init>(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;)V

    .line 1034
    .line 1035
    .line 1036
    return-object v0
.end method


# virtual methods
.method public final b(LNj/T0;)Ltb/f;
    .locals 2

    .line 1
    const-string v0, "dispatcher"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ltb/d;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Ltb/d;-><init>(Ltb/c;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p1, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Ltb/f;

    .line 17
    .line 18
    return-object p0
.end method

.method public c(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;Ljava/util/List;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/modelprivate/Request;",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            "Ljava/util/List<",
            "+",
            "Lxb/d;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string p0, "request"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "response"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "protocolActions"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return p0
.end method
