.class public final Ljb/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljb/a$a;,
        Ljb/a$b;,
        Ljb/a$c;,
        Ljb/a$d;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public b:Ljb/a$c;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Ljb/a;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Ljb/a;->a:Ljava/lang/String;

    .line 11
    .line 12
    sget-object v0, Ljb/a$c;->Idle:Ljb/a$c;

    .line 13
    .line 14
    iput-object v0, p0, Ljb/a;->b:Ljb/a$c;

    .line 15
    .line 16
    const-string v0, ""

    .line 17
    .line 18
    iput-object v0, p0, Ljb/a;->c:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v0, p0, Ljb/a;->d:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(Lwb/h;Lgi/c;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    instance-of v1, v0, Ljb/b;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Ljb/b;

    .line 9
    .line 10
    iget v2, v1, Ljb/b;->x:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Ljb/b;->x:I

    .line 20
    .line 21
    move-object/from16 v2, p0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v1, Ljb/b;

    .line 25
    .line 26
    move-object/from16 v2, p0

    .line 27
    .line 28
    invoke-direct {v1, v2, v0}, Ljb/b;-><init>(Ljb/a;Lgi/c;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v0, v1, Ljb/b;->k:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v4, v1, Ljb/b;->x:I

    .line 36
    .line 37
    const/4 v5, 0x4

    .line 38
    const/4 v6, 0x3

    .line 39
    const/4 v7, 0x2

    .line 40
    const/4 v8, 0x0

    .line 41
    const-string v9, ""

    .line 42
    .line 43
    const/4 v10, 0x1

    .line 44
    if-eqz v4, :cond_5

    .line 45
    .line 46
    if-eq v4, v10, :cond_4

    .line 47
    .line 48
    if-eq v4, v7, :cond_3

    .line 49
    .line 50
    if-eq v4, v6, :cond_2

    .line 51
    .line 52
    if-ne v4, v5, :cond_1

    .line 53
    .line 54
    iget v2, v1, Ljb/b;->g:I

    .line 55
    .line 56
    iget-object v4, v1, Ljb/b;->e:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v4, Lkotlin/jvm/internal/B;

    .line 59
    .line 60
    iget-object v12, v1, Ljb/b;->d:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v12, Ljb/a$b;

    .line 63
    .line 64
    iget-object v13, v1, Ljb/b;->c:Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 65
    .line 66
    iget-object v14, v1, Ljb/b;->b:Lwb/h;

    .line 67
    .line 68
    iget-object v15, v1, Ljb/b;->a:Ljb/a;

    .line 69
    .line 70
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    move v6, v5

    .line 74
    move/from16 v18, v10

    .line 75
    .line 76
    goto/16 :goto_e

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
    iget v2, v1, Ljb/b;->j:I

    .line 87
    .line 88
    iget v4, v1, Ljb/b;->h:I

    .line 89
    .line 90
    iget v12, v1, Ljb/b;->g:I

    .line 91
    .line 92
    iget-object v13, v1, Ljb/b;->f:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;

    .line 93
    .line 94
    iget-object v14, v1, Ljb/b;->e:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v14, Ljb/a$b;

    .line 97
    .line 98
    iget-object v15, v1, Ljb/b;->d:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v15, Ljava/lang/String;

    .line 101
    .line 102
    iget-object v11, v1, Ljb/b;->c:Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 103
    .line 104
    iget-object v6, v1, Ljb/b;->b:Lwb/h;

    .line 105
    .line 106
    iget-object v5, v1, Ljb/b;->a:Ljb/a;

    .line 107
    .line 108
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    move/from16 v18, v10

    .line 112
    .line 113
    move-object v8, v14

    .line 114
    const/4 v7, 0x3

    .line 115
    move-object v14, v6

    .line 116
    const/4 v6, 0x4

    .line 117
    goto/16 :goto_13

    .line 118
    .line 119
    :cond_3
    iget v2, v1, Ljb/b;->j:I

    .line 120
    .line 121
    iget v4, v1, Ljb/b;->h:I

    .line 122
    .line 123
    iget v5, v1, Ljb/b;->g:I

    .line 124
    .line 125
    iget-object v6, v1, Ljb/b;->e:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v6, Ljb/a$b;

    .line 128
    .line 129
    iget-object v11, v1, Ljb/b;->d:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v11, Ljava/lang/String;

    .line 132
    .line 133
    iget-object v12, v1, Ljb/b;->c:Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 134
    .line 135
    iget-object v13, v1, Ljb/b;->b:Lwb/h;

    .line 136
    .line 137
    iget-object v14, v1, Ljb/b;->a:Ljb/a;

    .line 138
    .line 139
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lwb/t; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 140
    .line 141
    .line 142
    move v15, v4

    .line 143
    move v4, v2

    .line 144
    move v2, v5

    .line 145
    move v5, v15

    .line 146
    move-object v15, v14

    .line 147
    move-object v14, v13

    .line 148
    move-object v13, v12

    .line 149
    move-object v12, v6

    .line 150
    goto/16 :goto_5

    .line 151
    .line 152
    :catch_0
    move-exception v0

    .line 153
    goto/16 :goto_14

    .line 154
    .line 155
    :cond_4
    iget v2, v1, Ljb/b;->h:I

    .line 156
    .line 157
    iget v4, v1, Ljb/b;->g:I

    .line 158
    .line 159
    iget-object v5, v1, Ljb/b;->d:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v5, Ljava/lang/String;

    .line 162
    .line 163
    iget-object v6, v1, Ljb/b;->c:Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 164
    .line 165
    iget-object v11, v1, Ljb/b;->b:Lwb/h;

    .line 166
    .line 167
    iget-object v12, v1, Ljb/b;->a:Ljb/a;

    .line 168
    .line 169
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_5
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    new-instance v16, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 177
    .line 178
    const/16 v18, 0x0

    .line 179
    .line 180
    const/16 v19, 0x0

    .line 181
    .line 182
    const/16 v17, 0x0

    .line 183
    .line 184
    const/16 v20, 0x7

    .line 185
    .line 186
    const/16 v21, 0x0

    .line 187
    .line 188
    invoke-direct/range {v16 .. v21}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 189
    .line 190
    .line 191
    move-object/from16 v0, p1

    .line 192
    .line 193
    move-object v12, v8

    .line 194
    move-object v5, v9

    .line 195
    move v11, v10

    .line 196
    move-object/from16 v6, v16

    .line 197
    .line 198
    const/4 v4, 0x0

    .line 199
    :goto_1
    iget-object v13, v2, Ljb/a;->a:Ljava/lang/String;

    .line 200
    .line 201
    if-eqz v11, :cond_7

    .line 202
    .line 203
    iput-object v2, v1, Ljb/b;->a:Ljb/a;

    .line 204
    .line 205
    iput-object v0, v1, Ljb/b;->b:Lwb/h;

    .line 206
    .line 207
    iput-object v6, v1, Ljb/b;->c:Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 208
    .line 209
    iput-object v5, v1, Ljb/b;->d:Ljava/lang/Object;

    .line 210
    .line 211
    iput-object v8, v1, Ljb/b;->e:Ljava/lang/Object;

    .line 212
    .line 213
    iput-object v8, v1, Ljb/b;->f:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;

    .line 214
    .line 215
    iput v4, v1, Ljb/b;->g:I

    .line 216
    .line 217
    iput v10, v1, Ljb/b;->h:I

    .line 218
    .line 219
    iput v10, v1, Ljb/b;->x:I

    .line 220
    .line 221
    invoke-virtual {v2, v0, v1}, Ljb/a;->c(Lwb/h;Lgi/c;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v11

    .line 225
    if-ne v11, v3, :cond_6

    .line 226
    .line 227
    goto/16 :goto_12

    .line 228
    .line 229
    :cond_6
    move-object v12, v11

    .line 230
    move-object v11, v0

    .line 231
    move-object v0, v12

    .line 232
    move-object v12, v2

    .line 233
    move v2, v10

    .line 234
    :goto_2
    check-cast v0, Ljb/a$b;

    .line 235
    .line 236
    move-object v14, v12

    .line 237
    move-object v12, v0

    .line 238
    move-object v0, v11

    .line 239
    goto :goto_3

    .line 240
    :cond_7
    move-object v14, v2

    .line 241
    move v2, v10

    .line 242
    :goto_3
    if-eqz v12, :cond_26

    .line 243
    .line 244
    iget-boolean v11, v12, Ljb/a$b;->c:Z

    .line 245
    .line 246
    if-eqz v11, :cond_8

    .line 247
    .line 248
    new-instance v16, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 249
    .line 250
    sget-object v17, Lcom/apple/android/music/storeapi/model/Error;->AuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

    .line 251
    .line 252
    const/16 v18, 0x0

    .line 253
    .line 254
    const/16 v19, 0x0

    .line 255
    .line 256
    const/16 v20, 0x6

    .line 257
    .line 258
    const/16 v21, 0x0

    .line 259
    .line 260
    invoke-direct/range {v16 .. v21}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 261
    .line 262
    .line 263
    move-object v11, v5

    .line 264
    move/from16 v18, v10

    .line 265
    .line 266
    move-object v2, v14

    .line 267
    move-object/from16 v19, v16

    .line 268
    .line 269
    :goto_4
    const/4 v5, 0x0

    .line 270
    const/4 v6, 0x4

    .line 271
    const/4 v7, 0x3

    .line 272
    goto/16 :goto_16

    .line 273
    .line 274
    :cond_8
    iget-object v11, v12, Ljb/a$b;->a:Ljava/lang/String;

    .line 275
    .line 276
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 277
    .line 278
    .line 279
    move-result v13

    .line 280
    if-lez v13, :cond_24

    .line 281
    .line 282
    iget-object v13, v12, Ljb/a$b;->b:Ljava/lang/String;

    .line 283
    .line 284
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 285
    .line 286
    .line 287
    move-result v15

    .line 288
    if-lez v15, :cond_24

    .line 289
    .line 290
    iput-object v11, v14, Ljb/a;->c:Ljava/lang/String;

    .line 291
    .line 292
    invoke-static {v13, v5}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v11

    .line 296
    iput-object v11, v14, Ljb/a;->d:Ljava/lang/String;

    .line 297
    .line 298
    sget-object v13, Ljb/a$c;->Authenticating:Ljb/a$c;

    .line 299
    .line 300
    iput-object v13, v14, Ljb/a;->b:Ljb/a$c;

    .line 301
    .line 302
    :try_start_1
    sget-object v13, Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi;->Companion:Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi$Companion;

    .line 303
    .line 304
    iget-object v13, v14, Ljb/a;->c:Ljava/lang/String;

    .line 305
    .line 306
    iput-object v14, v1, Ljb/b;->a:Ljb/a;

    .line 307
    .line 308
    iput-object v0, v1, Ljb/b;->b:Lwb/h;

    .line 309
    .line 310
    iput-object v6, v1, Ljb/b;->c:Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 311
    .line 312
    iput-object v5, v1, Ljb/b;->d:Ljava/lang/Object;

    .line 313
    .line 314
    iput-object v12, v1, Ljb/b;->e:Ljava/lang/Object;

    .line 315
    .line 316
    iput-object v8, v1, Ljb/b;->f:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;

    .line 317
    .line 318
    iput v4, v1, Ljb/b;->g:I

    .line 319
    .line 320
    iput v10, v1, Ljb/b;->h:I

    .line 321
    .line 322
    iput v2, v1, Ljb/b;->j:I

    .line 323
    .line 324
    iput v7, v1, Ljb/b;->x:I

    .line 325
    .line 326
    invoke-static {v13, v11, v4, v1}, LHb/b;->a(Ljava/lang/String;Ljava/lang/String;ILgi/c;)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v11
    :try_end_1
    .catch Lwb/t; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 330
    if-ne v11, v3, :cond_9

    .line 331
    .line 332
    goto/16 :goto_12

    .line 333
    .line 334
    :cond_9
    move v13, v4

    .line 335
    move v4, v2

    .line 336
    move v2, v13

    .line 337
    move-object v13, v6

    .line 338
    move-object v15, v14

    .line 339
    move-object v14, v0

    .line 340
    move-object v0, v11

    .line 341
    move-object v11, v5

    .line 342
    move v5, v10

    .line 343
    :goto_5
    :try_start_2
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;
    :try_end_2
    .catch Lwb/t; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 344
    .line 345
    iget-object v6, v15, Ljb/a;->a:Ljava/lang/String;

    .line 346
    .line 347
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    const-string v6, "<this>"

    .line 351
    .line 352
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getFailureType()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v6

    .line 359
    const/16 v8, 0x2330

    .line 360
    .line 361
    move/from16 v18, v10

    .line 362
    .line 363
    const/16 v10, -0x80

    .line 364
    .line 365
    if-eqz v6, :cond_12

    .line 366
    .line 367
    invoke-static {v6}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    if-eqz v6, :cond_12

    .line 372
    .line 373
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 374
    .line 375
    .line 376
    move-result v6

    .line 377
    const/16 v7, -0x1388

    .line 378
    .line 379
    if-eq v6, v7, :cond_f

    .line 380
    .line 381
    if-eq v6, v10, :cond_e

    .line 382
    .line 383
    if-eqz v6, :cond_d

    .line 384
    .line 385
    const/16 v7, 0x1389

    .line 386
    .line 387
    if-eq v6, v7, :cond_c

    .line 388
    .line 389
    if-eq v6, v8, :cond_b

    .line 390
    .line 391
    const/16 v7, 0x2331

    .line 392
    .line 393
    if-eq v6, v7, :cond_a

    .line 394
    .line 395
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->Unknown:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 396
    .line 397
    goto :goto_7

    .line 398
    :cond_a
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NotITunesStoreAccount:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 399
    .line 400
    goto :goto_7

    .line 401
    :cond_b
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NotAgreedToTerms:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 402
    .line 403
    goto :goto_7

    .line 404
    :cond_c
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NotYetBeenUsedWithAppStore:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 405
    .line 406
    goto :goto_7

    .line 407
    :cond_d
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->Success:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 408
    .line 409
    goto :goto_7

    .line 410
    :cond_e
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->StoreFrontChanged:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 411
    .line 412
    goto :goto_7

    .line 413
    :cond_f
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getErrorCode()Ljava/lang/Integer;

    .line 414
    .line 415
    .line 416
    move-result-object v6

    .line 417
    if-nez v6, :cond_10

    .line 418
    .line 419
    goto :goto_6

    .line 420
    :cond_10
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 421
    .line 422
    .line 423
    move-result v6

    .line 424
    const/16 v7, -0x59a3

    .line 425
    .line 426
    if-ne v6, v7, :cond_11

    .line 427
    .line 428
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NeedsHSA2VerificationCode:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 429
    .line 430
    goto :goto_7

    .line 431
    :cond_11
    :goto_6
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->InvalidCredentials:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 432
    .line 433
    :goto_7
    if-nez v6, :cond_1b

    .line 434
    .line 435
    :cond_12
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getStatus()Ljava/lang/Integer;

    .line 436
    .line 437
    .line 438
    move-result-object v6

    .line 439
    if-nez v6, :cond_13

    .line 440
    .line 441
    goto :goto_8

    .line 442
    :cond_13
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 443
    .line 444
    .line 445
    move-result v7

    .line 446
    if-nez v7, :cond_14

    .line 447
    .line 448
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->Success:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 449
    .line 450
    goto :goto_c

    .line 451
    :cond_14
    :goto_8
    if-nez v6, :cond_15

    .line 452
    .line 453
    goto :goto_9

    .line 454
    :cond_15
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 455
    .line 456
    .line 457
    move-result v7

    .line 458
    if-ne v7, v10, :cond_16

    .line 459
    .line 460
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->StoreFrontChanged:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 461
    .line 462
    goto :goto_c

    .line 463
    :cond_16
    :goto_9
    if-nez v6, :cond_17

    .line 464
    .line 465
    goto :goto_a

    .line 466
    :cond_17
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 467
    .line 468
    .line 469
    move-result v7

    .line 470
    if-ne v7, v8, :cond_18

    .line 471
    .line 472
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NotAgreedToTerms:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 473
    .line 474
    goto :goto_c

    .line 475
    :cond_18
    :goto_a
    if-nez v6, :cond_19

    .line 476
    .line 477
    goto :goto_b

    .line 478
    :cond_19
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 479
    .line 480
    .line 481
    move-result v6

    .line 482
    const/16 v7, 0x2331

    .line 483
    .line 484
    if-ne v6, v7, :cond_1a

    .line 485
    .line 486
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NotITunesStoreAccount:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 487
    .line 488
    goto :goto_c

    .line 489
    :cond_1a
    :goto_b
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->Unknown:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 490
    .line 491
    :cond_1b
    :goto_c
    sget-object v7, Ljb/a$d;->b:[I

    .line 492
    .line 493
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 494
    .line 495
    .line 496
    move-result v6

    .line 497
    aget v6, v7, v6

    .line 498
    .line 499
    packed-switch v6, :pswitch_data_0

    .line 500
    .line 501
    .line 502
    new-instance v0, Lai/n;

    .line 503
    .line 504
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 505
    .line 506
    .line 507
    throw v0

    .line 508
    :pswitch_0
    new-instance v4, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 509
    .line 510
    sget-object v6, Lcom/apple/android/music/storeapi/model/Error;->NotYetBeenUsedWithAppStore:Lcom/apple/android/music/storeapi/model/Error;

    .line 511
    .line 512
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getCustomerMessage()Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v7

    .line 516
    if-nez v7, :cond_1c

    .line 517
    .line 518
    move-object v7, v9

    .line 519
    :cond_1c
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getErrorCode()Ljava/lang/Integer;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    invoke-direct {v4, v6, v7, v0}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 524
    .line 525
    .line 526
    :goto_d
    move-object/from16 v19, v4

    .line 527
    .line 528
    move v10, v5

    .line 529
    move-object v0, v14

    .line 530
    const/4 v5, 0x0

    .line 531
    const/4 v6, 0x4

    .line 532
    const/4 v7, 0x3

    .line 533
    move v4, v2

    .line 534
    move-object v2, v15

    .line 535
    goto/16 :goto_16

    .line 536
    .line 537
    :pswitch_1
    new-instance v4, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 538
    .line 539
    sget-object v6, Lcom/apple/android/music/storeapi/model/Error;->DefaultFailure:Lcom/apple/android/music/storeapi/model/Error;

    .line 540
    .line 541
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getCustomerMessage()Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v7

    .line 545
    if-nez v7, :cond_1d

    .line 546
    .line 547
    move-object v7, v9

    .line 548
    :cond_1d
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getErrorCode()Ljava/lang/Integer;

    .line 549
    .line 550
    .line 551
    move-result-object v0

    .line 552
    invoke-direct {v4, v6, v7, v0}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 553
    .line 554
    .line 555
    iget-object v0, v15, Ljb/a;->a:Ljava/lang/String;

    .line 556
    .line 557
    const-string v6, "Failed auth attempt"

    .line 558
    .line 559
    invoke-static {v0, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 560
    .line 561
    .line 562
    move-result v0

    .line 563
    invoke-static {v0}, LNj/K;->c(I)V

    .line 564
    .line 565
    .line 566
    goto :goto_d

    .line 567
    :pswitch_2
    new-instance v19, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 568
    .line 569
    sget-object v20, Lcom/apple/android/music/storeapi/model/Error;->Success:Lcom/apple/android/music/storeapi/model/Error;

    .line 570
    .line 571
    const/16 v21, 0x0

    .line 572
    .line 573
    const/16 v22, 0x0

    .line 574
    .line 575
    const/16 v23, 0x6

    .line 576
    .line 577
    const/16 v24, 0x0

    .line 578
    .line 579
    invoke-direct/range {v19 .. v24}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 580
    .line 581
    .line 582
    move v4, v2

    .line 583
    move v10, v5

    .line 584
    move-object v0, v14

    .line 585
    move-object v2, v15

    .line 586
    goto/16 :goto_4

    .line 587
    .line 588
    :pswitch_3
    new-instance v4, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 589
    .line 590
    sget-object v6, Lcom/apple/android/music/storeapi/model/Error;->NoITunesAccount:Lcom/apple/android/music/storeapi/model/Error;

    .line 591
    .line 592
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getCustomerMessage()Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v7

    .line 596
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getErrorCode()Ljava/lang/Integer;

    .line 597
    .line 598
    .line 599
    move-result-object v0

    .line 600
    invoke-direct {v4, v6, v7, v0}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 601
    .line 602
    .line 603
    goto :goto_d

    .line 604
    :pswitch_4
    new-instance v4, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 605
    .line 606
    sget-object v6, Lcom/apple/android/music/storeapi/model/Error;->NotAgreedToTerms:Lcom/apple/android/music/storeapi/model/Error;

    .line 607
    .line 608
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getCustomerMessage()Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object v7

    .line 612
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getErrorCode()Ljava/lang/Integer;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    invoke-direct {v4, v6, v7, v0}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 617
    .line 618
    .line 619
    goto :goto_d

    .line 620
    :pswitch_5
    new-instance v4, Lkotlin/jvm/internal/B;

    .line 621
    .line 622
    invoke-direct {v4}, Lkotlin/jvm/internal/B;-><init>()V

    .line 623
    .line 624
    .line 625
    new-instance v0, LI/x0;

    .line 626
    .line 627
    const/16 v5, 0x8

    .line 628
    .line 629
    invoke-direct {v0, v4, v5}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 630
    .line 631
    .line 632
    iput-object v15, v1, Ljb/b;->a:Ljb/a;

    .line 633
    .line 634
    iput-object v14, v1, Ljb/b;->b:Lwb/h;

    .line 635
    .line 636
    iput-object v13, v1, Ljb/b;->c:Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 637
    .line 638
    iput-object v12, v1, Ljb/b;->d:Ljava/lang/Object;

    .line 639
    .line 640
    iput-object v4, v1, Ljb/b;->e:Ljava/lang/Object;

    .line 641
    .line 642
    iput v2, v1, Ljb/b;->g:I

    .line 643
    .line 644
    const/4 v6, 0x4

    .line 645
    iput v6, v1, Ljb/b;->x:I

    .line 646
    .line 647
    invoke-virtual {v15, v0, v1}, Ljb/a;->d(LI/x0;Lgi/c;)Ljava/lang/Object;

    .line 648
    .line 649
    .line 650
    move-result-object v0

    .line 651
    if-ne v0, v3, :cond_1e

    .line 652
    .line 653
    goto :goto_12

    .line 654
    :cond_1e
    :goto_e
    check-cast v0, Ljava/lang/String;

    .line 655
    .line 656
    if-eqz v0, :cond_1f

    .line 657
    .line 658
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 659
    .line 660
    .line 661
    move-result v5

    .line 662
    if-lez v5, :cond_1f

    .line 663
    .line 664
    move/from16 v5, v18

    .line 665
    .line 666
    goto :goto_f

    .line 667
    :cond_1f
    const/4 v5, 0x0

    .line 668
    :goto_f
    if-eqz v5, :cond_20

    .line 669
    .line 670
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 671
    .line 672
    .line 673
    goto :goto_11

    .line 674
    :cond_20
    iget-boolean v0, v4, Lkotlin/jvm/internal/B;->a:Z

    .line 675
    .line 676
    if-eqz v0, :cond_21

    .line 677
    .line 678
    new-instance v19, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 679
    .line 680
    sget-object v20, Lcom/apple/android/music/storeapi/model/Error;->AuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

    .line 681
    .line 682
    const/16 v21, 0x0

    .line 683
    .line 684
    const/16 v22, 0x0

    .line 685
    .line 686
    const/16 v23, 0x6

    .line 687
    .line 688
    const/16 v24, 0x0

    .line 689
    .line 690
    invoke-direct/range {v19 .. v24}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 691
    .line 692
    .line 693
    move-object/from16 v13, v19

    .line 694
    .line 695
    goto :goto_10

    .line 696
    :cond_21
    new-instance v20, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 697
    .line 698
    sget-object v21, Lcom/apple/android/music/storeapi/model/Error;->NoHSA2Code:Lcom/apple/android/music/storeapi/model/Error;

    .line 699
    .line 700
    const-string v22, "The user did not enter an HSA2 code."

    .line 701
    .line 702
    const/16 v23, 0x0

    .line 703
    .line 704
    const/16 v24, 0x4

    .line 705
    .line 706
    const/16 v25, 0x0

    .line 707
    .line 708
    invoke-direct/range {v20 .. v25}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 709
    .line 710
    .line 711
    move-object/from16 v13, v20

    .line 712
    .line 713
    :goto_10
    move-object v0, v9

    .line 714
    :goto_11
    move-object v11, v0

    .line 715
    move v4, v2

    .line 716
    move-object/from16 v19, v13

    .line 717
    .line 718
    move-object v0, v14

    .line 719
    move-object v2, v15

    .line 720
    const/4 v7, 0x3

    .line 721
    const/4 v10, 0x0

    .line 722
    goto/16 :goto_16

    .line 723
    .line 724
    :pswitch_6
    const/4 v6, 0x4

    .line 725
    iput-object v15, v1, Ljb/b;->a:Ljb/a;

    .line 726
    .line 727
    iput-object v14, v1, Ljb/b;->b:Lwb/h;

    .line 728
    .line 729
    iput-object v13, v1, Ljb/b;->c:Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 730
    .line 731
    iput-object v11, v1, Ljb/b;->d:Ljava/lang/Object;

    .line 732
    .line 733
    iput-object v12, v1, Ljb/b;->e:Ljava/lang/Object;

    .line 734
    .line 735
    iput-object v0, v1, Ljb/b;->f:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;

    .line 736
    .line 737
    iput v2, v1, Ljb/b;->g:I

    .line 738
    .line 739
    iput v5, v1, Ljb/b;->h:I

    .line 740
    .line 741
    iput v4, v1, Ljb/b;->j:I

    .line 742
    .line 743
    const/4 v7, 0x3

    .line 744
    iput v7, v1, Ljb/b;->x:I

    .line 745
    .line 746
    invoke-virtual {v15, v0, v1}, Ljb/a;->e(Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;Lgi/c;)Ljava/lang/Object;

    .line 747
    .line 748
    .line 749
    move-result-object v8

    .line 750
    if-ne v8, v3, :cond_22

    .line 751
    .line 752
    :goto_12
    return-object v3

    .line 753
    :cond_22
    move-object/from16 v26, v13

    .line 754
    .line 755
    move-object v13, v0

    .line 756
    move-object v0, v8

    .line 757
    move-object v8, v12

    .line 758
    move v12, v2

    .line 759
    move v2, v4

    .line 760
    move v4, v5

    .line 761
    move-object v5, v15

    .line 762
    move-object v15, v11

    .line 763
    move-object/from16 v11, v26

    .line 764
    .line 765
    :goto_13
    check-cast v0, Ljava/lang/Boolean;

    .line 766
    .line 767
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 768
    .line 769
    .line 770
    move-result v0

    .line 771
    if-eqz v0, :cond_23

    .line 772
    .line 773
    new-instance v11, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 774
    .line 775
    sget-object v0, Lcom/apple/android/music/storeapi/model/Error;->AuthNoMoreRetries:Lcom/apple/android/music/storeapi/model/Error;

    .line 776
    .line 777
    const-string v2, "Should not retry after invalid password "

    .line 778
    .line 779
    invoke-static {v12, v2}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object v2

    .line 783
    invoke-virtual {v13}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getErrorCode()Ljava/lang/Integer;

    .line 784
    .line 785
    .line 786
    move-result-object v10

    .line 787
    invoke-direct {v11, v0, v2, v10}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 788
    .line 789
    .line 790
    const/4 v2, 0x0

    .line 791
    :cond_23
    iput-object v9, v5, Ljb/a;->c:Ljava/lang/String;

    .line 792
    .line 793
    iput-object v9, v5, Ljb/a;->d:Ljava/lang/String;

    .line 794
    .line 795
    move-object v0, v5

    .line 796
    move v5, v2

    .line 797
    move-object v2, v0

    .line 798
    move v10, v4

    .line 799
    move-object/from16 v19, v11

    .line 800
    .line 801
    move v4, v12

    .line 802
    move-object v0, v14

    .line 803
    move-object v11, v15

    .line 804
    move-object v12, v8

    .line 805
    goto :goto_16

    .line 806
    :catch_1
    move-exception v0

    .line 807
    move-object v14, v15

    .line 808
    goto :goto_14

    .line 809
    :catch_2
    move-object v14, v15

    .line 810
    goto :goto_15

    .line 811
    :goto_14
    iget-object v1, v14, Ljb/a;->a:Ljava/lang/String;

    .line 812
    .line 813
    sget-object v1, Ljb/a$c;->Idle:Ljb/a$c;

    .line 814
    .line 815
    iput-object v1, v14, Ljb/a;->b:Ljb/a$c;

    .line 816
    .line 817
    throw v0

    .line 818
    :catch_3
    :goto_15
    iget-object v0, v14, Ljb/a;->a:Ljava/lang/String;

    .line 819
    .line 820
    sget-object v0, Ljb/a$c;->Idle:Ljb/a$c;

    .line 821
    .line 822
    iput-object v0, v14, Ljb/a;->b:Ljb/a$c;

    .line 823
    .line 824
    new-instance v1, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 825
    .line 826
    sget-object v2, Lcom/apple/android/music/storeapi/model/Error;->AuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

    .line 827
    .line 828
    const/4 v3, 0x0

    .line 829
    const/4 v4, 0x0

    .line 830
    const/4 v5, 0x6

    .line 831
    const/4 v6, 0x0

    .line 832
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 833
    .line 834
    .line 835
    return-object v1

    .line 836
    :cond_24
    move/from16 v18, v10

    .line 837
    .line 838
    const/4 v6, 0x4

    .line 839
    const/4 v7, 0x3

    .line 840
    new-instance v19, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 841
    .line 842
    sget-object v20, Lcom/apple/android/music/storeapi/model/Error;->AuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

    .line 843
    .line 844
    const/16 v21, 0x0

    .line 845
    .line 846
    const/16 v22, 0x0

    .line 847
    .line 848
    const/16 v23, 0x6

    .line 849
    .line 850
    const/16 v24, 0x0

    .line 851
    .line 852
    invoke-direct/range {v19 .. v24}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 853
    .line 854
    .line 855
    move-object v11, v5

    .line 856
    move-object v2, v14

    .line 857
    move/from16 v10, v18

    .line 858
    .line 859
    const/4 v5, 0x0

    .line 860
    :goto_16
    add-int/lit8 v4, v4, 0x1

    .line 861
    .line 862
    if-nez v5, :cond_25

    .line 863
    .line 864
    iget-object v0, v2, Ljb/a;->a:Ljava/lang/String;

    .line 865
    .line 866
    return-object v19

    .line 867
    :cond_25
    move-object v5, v11

    .line 868
    move-object/from16 v6, v19

    .line 869
    .line 870
    const/4 v7, 0x2

    .line 871
    const/4 v8, 0x0

    .line 872
    move v11, v10

    .line 873
    move/from16 v10, v18

    .line 874
    .line 875
    goto/16 :goto_1

    .line 876
    .line 877
    :cond_26
    new-instance v0, Ljava/lang/RuntimeException;

    .line 878
    .line 879
    const-string v1, "Logic error"

    .line 880
    .line 881
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 882
    .line 883
    .line 884
    throw v0

    .line 885
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(ZLgi/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    instance-of v0, p2, Ljb/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Ljb/c;

    .line 7
    .line 8
    iget v1, v0, Ljb/c;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Ljb/c;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljb/c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Ljb/c;-><init>(Ljb/a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Ljb/c;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ljb/c;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Ljb/c;->a:Ljb/a;

    .line 40
    .line 41
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_4

    .line 45
    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    iget-object p0, v0, Ljb/c;->b:Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 55
    .line 56
    iget-object p1, v0, Ljb/c;->a:Ljb/a;

    .line 57
    .line 58
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    move-object v5, p0

    .line 62
    move-object p0, p1

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    new-instance v5, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 68
    .line 69
    sget-object v6, Lcom/apple/android/music/storeapi/model/Error;->NotImplemented:Lcom/apple/android/music/storeapi/model/Error;

    .line 70
    .line 71
    const/4 v7, 0x0

    .line 72
    const/4 v8, 0x0

    .line 73
    const/4 v9, 0x6

    .line 74
    const/4 v10, 0x0

    .line 75
    invoke-direct/range {v5 .. v10}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 76
    .line 77
    .line 78
    iget-object p2, p0, Ljb/a;->b:Ljb/a$c;

    .line 79
    .line 80
    sget-object v2, Ljb/a$c;->Authenticating:Ljb/a$c;

    .line 81
    .line 82
    if-ne p2, v2, :cond_4

    .line 83
    .line 84
    new-instance v6, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 85
    .line 86
    sget-object v7, Lcom/apple/android/music/storeapi/model/Error;->AuthInProgress:Lcom/apple/android/music/storeapi/model/Error;

    .line 87
    .line 88
    const/4 v8, 0x0

    .line 89
    const/4 v9, 0x0

    .line 90
    const/4 v10, 0x6

    .line 91
    const/4 v11, 0x0

    .line 92
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 93
    .line 94
    .line 95
    return-object v6

    .line 96
    :cond_4
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-virtual {p2}, Llb/a;->e()Lnb/a;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    sget-object v6, Lnb/a$a;->Authenticating:Lnb/a$a;

    .line 105
    .line 106
    invoke-virtual {p2, v6}, Lnb/a;->b(Lnb/a$a;)V

    .line 107
    .line 108
    .line 109
    iput-object v2, p0, Ljb/a;->b:Ljb/a$c;

    .line 110
    .line 111
    if-nez p1, :cond_6

    .line 112
    .line 113
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-interface {p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    if-nez p1, :cond_6

    .line 126
    .line 127
    iput-object p0, v0, Ljb/c;->a:Ljb/a;

    .line 128
    .line 129
    iput-object v5, v0, Ljb/c;->b:Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 130
    .line 131
    iput v4, v0, Ljb/c;->e:I

    .line 132
    .line 133
    invoke-virtual {p0, v0}, Ljb/a;->f(Lgi/c;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    if-ne p2, v1, :cond_5

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_5
    :goto_1
    check-cast p2, Ljb/a$a;

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_6
    sget-object p2, Ljb/a$a;->UseExisting:Ljb/a$a;

    .line 144
    .line 145
    :goto_2
    sget-object p1, Ljb/a$d;->a:[I

    .line 146
    .line 147
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 148
    .line 149
    .line 150
    move-result p2

    .line 151
    aget p1, p1, p2

    .line 152
    .line 153
    if-eq p1, v4, :cond_b

    .line 154
    .line 155
    if-eq p1, v3, :cond_a

    .line 156
    .line 157
    const/4 p2, 0x3

    .line 158
    if-eq p1, p2, :cond_8

    .line 159
    .line 160
    const/4 p2, 0x4

    .line 161
    if-ne p1, p2, :cond_7

    .line 162
    .line 163
    iget-object p1, p0, Ljb/a;->a:Ljava/lang/String;

    .line 164
    .line 165
    const-string p2, "Create/Login dialog failed."

    .line 166
    .line 167
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    invoke-static {p1}, LNj/K;->c(I)V

    .line 172
    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_7
    new-instance p0, Lai/n;

    .line 176
    .line 177
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 178
    .line 179
    .line 180
    throw p0

    .line 181
    :cond_8
    iput-object p0, v0, Ljb/c;->a:Ljb/a;

    .line 182
    .line 183
    const/4 p1, 0x0

    .line 184
    iput-object p1, v0, Ljb/c;->b:Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 185
    .line 186
    iput v3, v0, Ljb/c;->e:I

    .line 187
    .line 188
    invoke-virtual {p0, p1, v0}, Ljb/a;->a(Lwb/h;Lgi/c;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    if-ne p2, v1, :cond_9

    .line 193
    .line 194
    :goto_3
    return-object v1

    .line 195
    :cond_9
    :goto_4
    move-object v5, p2

    .line 196
    check-cast v5, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 197
    .line 198
    goto :goto_5

    .line 199
    :cond_a
    new-instance v6, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 200
    .line 201
    sget-object v7, Lcom/apple/android/music/storeapi/model/Error;->AuthCreateAccount:Lcom/apple/android/music/storeapi/model/Error;

    .line 202
    .line 203
    const/4 v8, 0x0

    .line 204
    const/4 v9, 0x0

    .line 205
    const/4 v10, 0x6

    .line 206
    const/4 v11, 0x0

    .line 207
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 208
    .line 209
    .line 210
    move-object v5, v6

    .line 211
    goto :goto_5

    .line 212
    :cond_b
    new-instance v0, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 213
    .line 214
    sget-object v1, Lcom/apple/android/music/storeapi/model/Error;->AuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

    .line 215
    .line 216
    const/4 v2, 0x0

    .line 217
    const/4 v3, 0x0

    .line 218
    const/4 v4, 0x6

    .line 219
    const/4 v5, 0x0

    .line 220
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/storeapi/model/ErrorCode;-><init>(Lcom/apple/android/music/storeapi/model/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 221
    .line 222
    .line 223
    move-object v5, v0

    .line 224
    :goto_5
    sget-object p1, Ljb/a$c;->Idle:Ljb/a$c;

    .line 225
    .line 226
    iput-object p1, p0, Ljb/a;->b:Ljb/a$c;

    .line 227
    .line 228
    return-object v5
.end method

.method public final c(Lwb/h;Lgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    instance-of v0, p2, Ljb/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Ljb/d;

    .line 7
    .line 8
    iget v1, v0, Ljb/d;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Ljb/d;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljb/d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Ljb/d;-><init>(Ljb/a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Ljb/d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ljb/d;->d:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, Ljb/d;->a:Ljb/a;

    .line 38
    .line 39
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto/16 :goto_5

    .line 43
    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    new-instance p2, Lyb/a;

    .line 59
    .line 60
    invoke-direct {p2}, Lyb/c;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Llb/a;->e()Lnb/a;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Lg7/b;

    .line 72
    .line 73
    iget-object v2, v2, Lg7/b;->b:Ljava/util/Map;

    .line 74
    .line 75
    if-eqz v2, :cond_3

    .line 76
    .line 77
    iput-object v2, p2, Lyb/c;->h:Ljava/util/Map;

    .line 78
    .line 79
    :cond_3
    sget-object v2, Lyb/c$b;->Authentication:Lyb/c$b;

    .line 80
    .line 81
    const-string v5, "kind"

    .line 82
    .line 83
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iput-object v2, p2, Lyb/c;->a:Lyb/c$b;

    .line 87
    .line 88
    const-string v2, ""

    .line 89
    .line 90
    if-eqz p1, :cond_4

    .line 91
    .line 92
    iget-object v5, p1, Lwb/h;->a:Lyb/c;

    .line 93
    .line 94
    if-eqz v5, :cond_4

    .line 95
    .line 96
    iget-object v5, v5, Lyb/c;->e:Ljava/lang/String;

    .line 97
    .line 98
    if-nez v5, :cond_5

    .line 99
    .line 100
    move-object v5, v2

    .line 101
    goto :goto_1

    .line 102
    :cond_4
    move-object v5, v3

    .line 103
    :cond_5
    :goto_1
    iput-object v5, p2, Lyb/c;->e:Ljava/lang/String;

    .line 104
    .line 105
    if-eqz p1, :cond_6

    .line 106
    .line 107
    iget-object v5, p1, Lwb/h;->a:Lyb/c;

    .line 108
    .line 109
    if-eqz v5, :cond_6

    .line 110
    .line 111
    iget-object v5, v5, Lyb/c;->f:Ljava/lang/String;

    .line 112
    .line 113
    if-nez v5, :cond_7

    .line 114
    .line 115
    move-object v5, v2

    .line 116
    goto :goto_2

    .line 117
    :cond_6
    const-string v5, "Apple ID Password"

    .line 118
    .line 119
    :cond_7
    :goto_2
    iput-object v5, p2, Lyb/c;->f:Ljava/lang/String;

    .line 120
    .line 121
    new-instance v5, Lyb/b;

    .line 122
    .line 123
    const/4 v6, 0x0

    .line 124
    if-eqz p1, :cond_8

    .line 125
    .line 126
    iget-object v7, p1, Lwb/h;->a:Lyb/c;

    .line 127
    .line 128
    if-eqz v7, :cond_8

    .line 129
    .line 130
    iget-object v7, v7, Lyb/c;->b:Ljava/util/ArrayList;

    .line 131
    .line 132
    if-eqz v7, :cond_8

    .line 133
    .line 134
    invoke-static {v6, v7}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    check-cast v7, Lyb/b;

    .line 139
    .line 140
    if-eqz v7, :cond_8

    .line 141
    .line 142
    iget-object v7, v7, Lyb/b;->a:Ljava/lang/String;

    .line 143
    .line 144
    if-nez v7, :cond_9

    .line 145
    .line 146
    move-object v7, v2

    .line 147
    goto :goto_3

    .line 148
    :cond_8
    const-string v7, "Cancel"

    .line 149
    .line 150
    :cond_9
    :goto_3
    sget-object v8, Lyb/b$b;->Cancel:Lyb/b$b;

    .line 151
    .line 152
    invoke-direct {v5, v7, v8, v6}, Lyb/b;-><init>(Ljava/lang/String;Lyb/b$b;I)V

    .line 153
    .line 154
    .line 155
    iget-object v7, p2, Lyb/c;->b:Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    new-instance v5, Lyb/b;

    .line 161
    .line 162
    if-eqz p1, :cond_b

    .line 163
    .line 164
    iget-object p1, p1, Lwb/h;->a:Lyb/c;

    .line 165
    .line 166
    if-eqz p1, :cond_b

    .line 167
    .line 168
    iget-object p1, p1, Lyb/c;->b:Ljava/util/ArrayList;

    .line 169
    .line 170
    if-eqz p1, :cond_b

    .line 171
    .line 172
    invoke-static {v4, p1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    check-cast p1, Lyb/b;

    .line 177
    .line 178
    if-eqz p1, :cond_b

    .line 179
    .line 180
    iget-object p1, p1, Lyb/b;->a:Ljava/lang/String;

    .line 181
    .line 182
    if-nez p1, :cond_a

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_a
    move-object v2, p1

    .line 186
    goto :goto_4

    .line 187
    :cond_b
    const-string v2, "Ok"

    .line 188
    .line 189
    :goto_4
    sget-object p1, Lyb/b$b;->Action:Lyb/b$b;

    .line 190
    .line 191
    invoke-direct {v5, v2, p1, v6}, Lyb/b;-><init>(Ljava/lang/String;Lyb/b$b;I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    :try_start_1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {p1}, Llb/a;->e()Lnb/a;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    iput-object p0, v0, Ljb/d;->a:Ljb/a;

    .line 206
    .line 207
    iput v4, v0, Ljb/d;->d:I

    .line 208
    .line 209
    invoke-virtual {p1, p2, v3, v0}, Lnb/a;->f(Lyb/a;Landroid/os/Bundle;Lgi/c;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    if-ne p2, v1, :cond_c

    .line 214
    .line 215
    return-object v1

    .line 216
    :cond_c
    :goto_5
    check-cast p2, Lyb/d;

    .line 217
    .line 218
    iget-object p0, p0, Ljb/a;->a:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 219
    .line 220
    goto :goto_6

    .line 221
    :catch_0
    iget-object p0, p0, Ljb/a;->a:Ljava/lang/String;

    .line 222
    .line 223
    new-instance p2, Lyb/d;

    .line 224
    .line 225
    invoke-direct {p2}, Lyb/d;-><init>()V

    .line 226
    .line 227
    .line 228
    iput-boolean v4, p2, Lyb/d;->c:Z

    .line 229
    .line 230
    :goto_6
    iget-boolean p0, p2, Lyb/d;->c:Z

    .line 231
    .line 232
    if-eqz p0, :cond_d

    .line 233
    .line 234
    goto :goto_d

    .line 235
    :cond_d
    iget-object p0, p2, Lyb/d;->a:Lyb/b;

    .line 236
    .line 237
    if-eqz p0, :cond_e

    .line 238
    .line 239
    iget-object p1, p0, Lyb/b;->d:Lyb/b$b;

    .line 240
    .line 241
    goto :goto_7

    .line 242
    :cond_e
    move-object p1, v3

    .line 243
    :goto_7
    sget-object v0, Lyb/b$b;->Cancel:Lyb/b$b;

    .line 244
    .line 245
    if-ne p1, v0, :cond_f

    .line 246
    .line 247
    goto :goto_d

    .line 248
    :cond_f
    if-eqz p0, :cond_10

    .line 249
    .line 250
    iget-object p0, p0, Lyb/b;->d:Lyb/b$b;

    .line 251
    .line 252
    goto :goto_8

    .line 253
    :cond_10
    move-object p0, v3

    .line 254
    :goto_8
    sget-object p1, Lyb/b$b;->Action:Lyb/b$b;

    .line 255
    .line 256
    if-ne p0, p1, :cond_15

    .line 257
    .line 258
    iget-object p0, p2, Lyb/d;->b:Ljava/util/LinkedHashMap;

    .line 259
    .line 260
    const-string p1, "password"

    .line 261
    .line 262
    invoke-virtual {p0, p1, v3}, Ljava/util/LinkedHashMap;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    instance-of p2, p1, Ljava/lang/String;

    .line 267
    .line 268
    if-eqz p2, :cond_11

    .line 269
    .line 270
    check-cast p1, Ljava/lang/String;

    .line 271
    .line 272
    goto :goto_9

    .line 273
    :cond_11
    move-object p1, v3

    .line 274
    :goto_9
    const-string p2, "username"

    .line 275
    .line 276
    invoke-virtual {p0, p2, v3}, Ljava/util/LinkedHashMap;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object p0

    .line 280
    instance-of p2, p0, Ljava/lang/String;

    .line 281
    .line 282
    if-eqz p2, :cond_12

    .line 283
    .line 284
    check-cast p0, Ljava/lang/String;

    .line 285
    .line 286
    goto :goto_a

    .line 287
    :cond_12
    move-object p0, v3

    .line 288
    :goto_a
    if-eqz p0, :cond_14

    .line 289
    .line 290
    if-nez p1, :cond_13

    .line 291
    .line 292
    goto :goto_b

    .line 293
    :cond_13
    new-instance p2, Ljb/a$b;

    .line 294
    .line 295
    const/16 v0, 0xc

    .line 296
    .line 297
    invoke-direct {p2, p0, p1, v0}, Ljb/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 298
    .line 299
    .line 300
    goto :goto_c

    .line 301
    :cond_14
    :goto_b
    new-instance p2, Ljb/a$b;

    .line 302
    .line 303
    const/16 p0, 0xf

    .line 304
    .line 305
    invoke-direct {p2, v3, v3, p0}, Ljb/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 306
    .line 307
    .line 308
    :goto_c
    return-object p2

    .line 309
    :cond_15
    :goto_d
    new-instance p0, Ljb/a$b;

    .line 310
    .line 311
    const/16 p1, 0xb

    .line 312
    .line 313
    invoke-direct {p0, v3, v3, p1}, Ljb/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 314
    .line 315
    .line 316
    return-object p0
.end method

.method public final d(LI/x0;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, Ljb/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Ljb/e;

    .line 7
    .line 8
    iget v1, v0, Ljb/e;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Ljb/e;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljb/e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Ljb/e;-><init>(Ljb/a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Ljb/e;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ljb/e;->e:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p1, v0, Ljb/e;->b:Loi/a;

    .line 38
    .line 39
    iget-object p0, v0, Ljb/e;->a:Ljb/a;

    .line 40
    .line 41
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    new-instance p2, Lyb/a;

    .line 57
    .line 58
    invoke-direct {p2}, Lyb/c;-><init>()V

    .line 59
    .line 60
    .line 61
    sget-object v2, Lyb/c$b;->HSA2Code:Lyb/c$b;

    .line 62
    .line 63
    const-string v5, "kind"

    .line 64
    .line 65
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iput-object v2, p2, Lyb/c;->a:Lyb/c$b;

    .line 69
    .line 70
    const-string v2, "Enter Code"

    .line 71
    .line 72
    iput-object v2, p2, Lyb/c;->e:Ljava/lang/String;

    .line 73
    .line 74
    const-string v2, "Code"

    .line 75
    .line 76
    iput-object v2, p2, Lyb/c;->f:Ljava/lang/String;

    .line 77
    .line 78
    new-instance v2, Lyb/b;

    .line 79
    .line 80
    sget-object v5, Lyb/b$b;->Cancel:Lyb/b$b;

    .line 81
    .line 82
    const/4 v6, 0x0

    .line 83
    const-string v7, "Cancel"

    .line 84
    .line 85
    invoke-direct {v2, v7, v5, v6}, Lyb/b;-><init>(Ljava/lang/String;Lyb/b$b;I)V

    .line 86
    .line 87
    .line 88
    iget-object v5, p2, Lyb/c;->b:Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    new-instance v2, Lyb/b;

    .line 94
    .line 95
    const-string v6, "Ok"

    .line 96
    .line 97
    sget-object v7, Lyb/b$b;->Action:Lyb/b$b;

    .line 98
    .line 99
    invoke-direct {v2, v6, v7, v4}, Lyb/b;-><init>(Ljava/lang/String;Lyb/b$b;I)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    new-instance v2, Lyb/e;

    .line 106
    .line 107
    sget-object v5, Lyb/e$a;->Default:Lyb/e$a;

    .line 108
    .line 109
    const/16 v6, 0x8

    .line 110
    .line 111
    invoke-direct {v2, v5, v6}, Lyb/e;-><init>(Lyb/e$a;I)V

    .line 112
    .line 113
    .line 114
    iget-object v5, p2, Lyb/c;->c:Ljava/util/ArrayList;

    .line 115
    .line 116
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-virtual {v2}, Llb/a;->e()Lnb/a;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    iput-object p0, v0, Ljb/e;->a:Ljb/a;

    .line 128
    .line 129
    iput-object p1, v0, Ljb/e;->b:Loi/a;

    .line 130
    .line 131
    iput v4, v0, Ljb/e;->e:I

    .line 132
    .line 133
    invoke-virtual {v2, p2, v3, v0}, Lnb/a;->f(Lyb/a;Landroid/os/Bundle;Lgi/c;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    if-ne p2, v1, :cond_3

    .line 138
    .line 139
    return-object v1

    .line 140
    :cond_3
    :goto_1
    check-cast p2, Lyb/d;

    .line 141
    .line 142
    iget-object p0, p0, Ljb/a;->a:Ljava/lang/String;

    .line 143
    .line 144
    iget-boolean p0, p2, Lyb/d;->c:Z

    .line 145
    .line 146
    if-eqz p0, :cond_4

    .line 147
    .line 148
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    return-object v3

    .line 152
    :cond_4
    iget-object p0, p2, Lyb/d;->a:Lyb/b;

    .line 153
    .line 154
    if-eqz p0, :cond_5

    .line 155
    .line 156
    iget-object p1, p0, Lyb/b;->d:Lyb/b$b;

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_5
    move-object p1, v3

    .line 160
    :goto_2
    sget-object v0, Lyb/b$b;->Cancel:Lyb/b$b;

    .line 161
    .line 162
    if-ne p1, v0, :cond_6

    .line 163
    .line 164
    goto :goto_4

    .line 165
    :cond_6
    if-eqz p0, :cond_7

    .line 166
    .line 167
    iget-object p0, p0, Lyb/b;->d:Lyb/b$b;

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_7
    move-object p0, v3

    .line 171
    :goto_3
    sget-object p1, Lyb/b$b;->Action:Lyb/b$b;

    .line 172
    .line 173
    if-ne p0, p1, :cond_8

    .line 174
    .line 175
    iget-object p0, p2, Lyb/d;->b:Ljava/util/LinkedHashMap;

    .line 176
    .line 177
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    const-string p1, "code"

    .line 181
    .line 182
    invoke-virtual {p0, p1, v3}, Ljava/util/LinkedHashMap;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    instance-of p1, p0, Ljava/lang/String;

    .line 187
    .line 188
    if-eqz p1, :cond_8

    .line 189
    .line 190
    check-cast p0, Ljava/lang/String;

    .line 191
    .line 192
    return-object p0

    .line 193
    :cond_8
    :goto_4
    return-object v3
.end method

.method public final e(Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, Ljb/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Ljb/f;

    .line 7
    .line 8
    iget v1, v0, Ljb/f;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Ljb/f;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljb/f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Ljb/f;-><init>(Ljb/a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Ljb/f;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ljb/f;->d:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, Ljb/f;->a:Ljb/a;

    .line 38
    .line 39
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getCustomerMessage()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    if-eqz p2, :cond_8

    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-nez p2, :cond_3

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p2}, Llb/a;->e()Lnb/a;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    new-instance v2, Lyb/c;

    .line 76
    .line 77
    invoke-direct {v2}, Lyb/c;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->getCustomerMessage()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iput-object p1, v2, Lyb/c;->f:Ljava/lang/String;

    .line 85
    .line 86
    new-instance p1, Lyb/b;

    .line 87
    .line 88
    const-string v5, "AUTHENTICATE_RETRY_BUTTON_CANCEL"

    .line 89
    .line 90
    invoke-virtual {p2, v5}, Lnb/a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    sget-object v6, Lyb/b$b;->Cancel:Lyb/b$b;

    .line 95
    .line 96
    invoke-direct {p1, v5, v6, v3}, Lyb/b;-><init>(Ljava/lang/String;Lyb/b$b;I)V

    .line 97
    .line 98
    .line 99
    iget-object v5, v2, Lyb/c;->b:Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-virtual {v5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    new-instance p1, Lyb/b;

    .line 105
    .line 106
    const-string v6, "AUTHENTICATE_RETRY_BUTTON_RETRY"

    .line 107
    .line 108
    invoke-virtual {p2, v6}, Lnb/a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    sget-object v7, Lyb/b$b;->Action:Lyb/b$b;

    .line 113
    .line 114
    invoke-direct {p1, v6, v7, v3}, Lyb/b;-><init>(Ljava/lang/String;Lyb/b$b;I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    iput-object p0, v0, Ljb/f;->a:Ljb/a;

    .line 121
    .line 122
    iput v4, v0, Ljb/f;->d:I

    .line 123
    .line 124
    invoke-virtual {p2, v2, v0}, Lnb/a;->g(Lyb/c;Lgi/c;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    if-ne p2, v1, :cond_4

    .line 129
    .line 130
    return-object v1

    .line 131
    :cond_4
    :goto_1
    check-cast p2, Lyb/d;

    .line 132
    .line 133
    iget-object p0, p0, Ljb/a;->a:Ljava/lang/String;

    .line 134
    .line 135
    iget-boolean p0, p2, Lyb/d;->c:Z

    .line 136
    .line 137
    if-eqz p0, :cond_5

    .line 138
    .line 139
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 140
    .line 141
    return-object p0

    .line 142
    :cond_5
    iget-object p0, p2, Lyb/d;->a:Lyb/b;

    .line 143
    .line 144
    if-nez p0, :cond_6

    .line 145
    .line 146
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 147
    .line 148
    return-object p0

    .line 149
    :cond_6
    sget-object p1, Lyb/b$b;->Cancel:Lyb/b$b;

    .line 150
    .line 151
    iget-object p0, p0, Lyb/b;->d:Lyb/b$b;

    .line 152
    .line 153
    if-ne p0, p1, :cond_7

    .line 154
    .line 155
    move v3, v4

    .line 156
    :cond_7
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    return-object p0

    .line 161
    :cond_8
    :goto_2
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 162
    .line 163
    return-object p0
.end method

.method public final f(Lgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p1, Ljb/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Ljb/g;

    .line 7
    .line 8
    iget v1, v0, Ljb/g;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Ljb/g;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljb/g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Ljb/g;-><init>(Ljb/a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Ljb/g;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Ljb/g;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Llb/a;->e()Lnb/a;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const-string v1, "EMPTY_ACCOUNT_BUTTON_USE_EXISTING"

    .line 60
    .line 61
    invoke-virtual {p0, v1}, Lnb/a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const-string v3, "EMPTY_ACCOUNT_BUTTON_CREATE_ACCOUNT"

    .line 66
    .line 67
    invoke-virtual {p0, v3}, Lnb/a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    const-string v4, "EMPTY_ACCOUNT_BUTTON_CANCEL"

    .line 72
    .line 73
    invoke-virtual {p0, v4}, Lnb/a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    const-string v5, "EMPTY_ACCOUNT_TITLE"

    .line 78
    .line 79
    invoke-virtual {p0, v5}, Lnb/a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    new-instance v6, Lyb/c;

    .line 84
    .line 85
    invoke-direct {v6}, Lyb/c;-><init>()V

    .line 86
    .line 87
    .line 88
    sget-object v7, Lyb/c$c;->Vertical:Lyb/c$c;

    .line 89
    .line 90
    const-string v8, "style"

    .line 91
    .line 92
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iput-object v7, v6, Lyb/c;->i:Lyb/c$c;

    .line 96
    .line 97
    new-instance v7, Lyb/b;

    .line 98
    .line 99
    sget-object v8, Lyb/b$b;->Action:Lyb/b$b;

    .line 100
    .line 101
    sget-object v9, Ljb/a$a;->UseExisting:Ljb/a$a;

    .line 102
    .line 103
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 104
    .line 105
    .line 106
    move-result v9

    .line 107
    invoke-direct {v7, v1, v8, v9}, Lyb/b;-><init>(Ljava/lang/String;Lyb/b$b;I)V

    .line 108
    .line 109
    .line 110
    iget-object v1, v6, Lyb/c;->b:Ljava/util/ArrayList;

    .line 111
    .line 112
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    new-instance v7, Lyb/b;

    .line 116
    .line 117
    sget-object v9, Ljb/a$a;->CreateAccount:Ljb/a$a;

    .line 118
    .line 119
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 120
    .line 121
    .line 122
    move-result v9

    .line 123
    invoke-direct {v7, v3, v8, v9}, Lyb/b;-><init>(Ljava/lang/String;Lyb/b$b;I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    new-instance v3, Lyb/b;

    .line 130
    .line 131
    sget-object v7, Lyb/b$b;->Cancel:Lyb/b$b;

    .line 132
    .line 133
    sget-object v8, Ljb/a$a;->Cancelled:Ljb/a$a;

    .line 134
    .line 135
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 136
    .line 137
    .line 138
    move-result v8

    .line 139
    invoke-direct {v3, v4, v7, v8}, Lyb/b;-><init>(Ljava/lang/String;Lyb/b$b;I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    iput-object v5, v6, Lyb/c;->f:Ljava/lang/String;

    .line 146
    .line 147
    iput v2, v0, Ljb/g;->c:I

    .line 148
    .line 149
    invoke-virtual {p0, v6, v0}, Lnb/a;->g(Lyb/c;Lgi/c;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    if-ne p0, p1, :cond_3

    .line 154
    .line 155
    return-object p1

    .line 156
    :cond_3
    :goto_1
    check-cast p0, Lyb/d;

    .line 157
    .line 158
    iget-boolean p1, p0, Lyb/d;->c:Z

    .line 159
    .line 160
    if-eqz p1, :cond_4

    .line 161
    .line 162
    sget-object p0, Ljb/a$a;->Cancelled:Ljb/a$a;

    .line 163
    .line 164
    return-object p0

    .line 165
    :cond_4
    iget-object p0, p0, Lyb/d;->a:Lyb/b;

    .line 166
    .line 167
    if-eqz p0, :cond_5

    .line 168
    .line 169
    invoke-static {}, Ljb/a$a;->a()Lhi/a;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    iget p0, p0, Lyb/b;->c:I

    .line 174
    .line 175
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    return-object p0

    .line 180
    :cond_5
    sget-object p0, Ljb/a$a;->Failed:Ljb/a$a;

    .line 181
    .line 182
    return-object p0
.end method
