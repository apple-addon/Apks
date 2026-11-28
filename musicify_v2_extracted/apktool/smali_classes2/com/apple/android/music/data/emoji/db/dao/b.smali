.class public final synthetic Lcom/apple/android/music/data/emoji/db/dao/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/data/emoji/db/dao/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/data/emoji/db/dao/b;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/data/emoji/db/dao/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/apple/android/music/data/emoji/db/dao/b;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget v0, v0, Lcom/apple/android/music/data/emoji/db/dao/b;->a:I

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    move-object/from16 v3, p1

    .line 13
    .line 14
    check-cast v3, LX0/c;

    .line 15
    .line 16
    check-cast v2, Lw0/F0;

    .line 17
    .line 18
    sget-object v0, Lw0/h1;->a:LS/T0;

    .line 19
    .line 20
    sget v0, Lw0/U0;->a:F

    .line 21
    .line 22
    invoke-interface {v3, v0}, LO1/c;->A1(F)F

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-interface {v3, v0}, LO1/c;->A1(F)F

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    sget v5, Ly0/n;->i:F

    .line 31
    .line 32
    invoke-interface {v3, v5}, LO1/c;->A1(F)F

    .line 33
    .line 34
    .line 35
    move-result v13

    .line 36
    sub-float v5, v0, v13

    .line 37
    .line 38
    const/4 v6, 0x2

    .line 39
    int-to-float v6, v6

    .line 40
    div-float/2addr v5, v6

    .line 41
    invoke-interface {v3}, LX0/e;->c()J

    .line 42
    .line 43
    .line 44
    move-result-wide v7

    .line 45
    const/16 v14, 0x20

    .line 46
    .line 47
    shr-long/2addr v7, v14

    .line 48
    long-to-int v7, v7

    .line 49
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    const/4 v8, 0x7

    .line 54
    int-to-float v8, v8

    .line 55
    mul-float v9, v8, v4

    .line 56
    .line 57
    sub-float/2addr v7, v9

    .line 58
    div-float/2addr v7, v8

    .line 59
    check-cast v1, Lw0/a4;

    .line 60
    .line 61
    iget-wide v8, v1, Lw0/a4;->a:J

    .line 62
    .line 63
    shr-long v10, v8, v14

    .line 64
    .line 65
    long-to-int v10, v10

    .line 66
    const-wide v15, 0xffffffffL

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    and-long/2addr v8, v15

    .line 72
    long-to-int v8, v8

    .line 73
    iget-wide v11, v1, Lw0/a4;->b:J

    .line 74
    .line 75
    move/from16 p0, v14

    .line 76
    .line 77
    move-wide/from16 v17, v15

    .line 78
    .line 79
    shr-long v14, v11, p0

    .line 80
    .line 81
    long-to-int v9, v14

    .line 82
    and-long v11, v11, v17

    .line 83
    .line 84
    long-to-int v14, v11

    .line 85
    int-to-float v10, v10

    .line 86
    add-float v11, v4, v7

    .line 87
    .line 88
    mul-float/2addr v10, v11

    .line 89
    iget-boolean v12, v1, Lw0/a4;->c:Z

    .line 90
    .line 91
    const/4 v15, 0x0

    .line 92
    if-eqz v12, :cond_0

    .line 93
    .line 94
    div-float v12, v4, v6

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    move v12, v15

    .line 98
    :goto_0
    add-float/2addr v10, v12

    .line 99
    div-float/2addr v7, v6

    .line 100
    add-float/2addr v10, v7

    .line 101
    int-to-float v12, v8

    .line 102
    mul-float/2addr v12, v0

    .line 103
    add-float v16, v12, v5

    .line 104
    .line 105
    int-to-float v9, v9

    .line 106
    mul-float/2addr v9, v11

    .line 107
    iget-boolean v1, v1, Lw0/a4;->d:Z

    .line 108
    .line 109
    if-eqz v1, :cond_1

    .line 110
    .line 111
    div-float/2addr v4, v6

    .line 112
    :cond_1
    add-float/2addr v9, v4

    .line 113
    add-float/2addr v9, v7

    .line 114
    int-to-float v1, v14

    .line 115
    mul-float/2addr v1, v0

    .line 116
    add-float/2addr v1, v5

    .line 117
    invoke-interface {v3}, LX0/e;->getLayoutDirection()LO1/n;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    sget-object v5, LO1/n;->Rtl:LO1/n;

    .line 122
    .line 123
    const/16 v19, 0x1

    .line 124
    .line 125
    if-ne v4, v5, :cond_2

    .line 126
    .line 127
    move/from16 v20, v19

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_2
    const/4 v4, 0x0

    .line 131
    move/from16 v20, v4

    .line 132
    .line 133
    :goto_1
    if-eqz v20, :cond_3

    .line 134
    .line 135
    invoke-interface {v3}, LX0/e;->c()J

    .line 136
    .line 137
    .line 138
    move-result-wide v4

    .line 139
    shr-long v4, v4, p0

    .line 140
    .line 141
    long-to-int v4, v4

    .line 142
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    sub-float v10, v4, v10

    .line 147
    .line 148
    invoke-interface {v3}, LX0/e;->c()J

    .line 149
    .line 150
    .line 151
    move-result-wide v4

    .line 152
    shr-long v4, v4, p0

    .line 153
    .line 154
    long-to-int v4, v4

    .line 155
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    sub-float v9, v4, v9

    .line 160
    .line 161
    :cond_3
    move/from16 v21, v9

    .line 162
    .line 163
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 164
    .line 165
    .line 166
    move-result v4

    .line 167
    int-to-long v4, v4

    .line 168
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 169
    .line 170
    .line 171
    move-result v6

    .line 172
    int-to-long v6, v6

    .line 173
    shl-long v4, v4, p0

    .line 174
    .line 175
    and-long v6, v6, v17

    .line 176
    .line 177
    or-long/2addr v6, v4

    .line 178
    if-ne v8, v14, :cond_4

    .line 179
    .line 180
    sub-float v4, v21, v10

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_4
    if-eqz v20, :cond_5

    .line 184
    .line 185
    neg-float v4, v10

    .line 186
    goto :goto_2

    .line 187
    :cond_5
    invoke-interface {v3}, LX0/e;->c()J

    .line 188
    .line 189
    .line 190
    move-result-wide v4

    .line 191
    shr-long v4, v4, p0

    .line 192
    .line 193
    long-to-int v4, v4

    .line 194
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    sub-float/2addr v4, v10

    .line 199
    :goto_2
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    int-to-long v4, v4

    .line 204
    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 205
    .line 206
    .line 207
    move-result v9

    .line 208
    int-to-long v9, v9

    .line 209
    shl-long v4, v4, p0

    .line 210
    .line 211
    and-long v9, v9, v17

    .line 212
    .line 213
    or-long/2addr v4, v9

    .line 214
    const/16 v12, 0x78

    .line 215
    .line 216
    iget-wide v10, v2, Lw0/F0;->v:J

    .line 217
    .line 218
    move v2, v8

    .line 219
    move-wide v8, v4

    .line 220
    move-wide v4, v10

    .line 221
    const/4 v11, 0x0

    .line 222
    const/4 v10, 0x0

    .line 223
    invoke-static/range {v3 .. v12}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 224
    .line 225
    .line 226
    if-eq v2, v14, :cond_9

    .line 227
    .line 228
    sub-int/2addr v14, v2

    .line 229
    add-int/lit8 v14, v14, -0x1

    .line 230
    .line 231
    :goto_3
    if-lez v14, :cond_6

    .line 232
    .line 233
    int-to-float v2, v14

    .line 234
    mul-float/2addr v2, v0

    .line 235
    add-float v2, v2, v16

    .line 236
    .line 237
    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 238
    .line 239
    .line 240
    move-result v6

    .line 241
    int-to-long v6, v6

    .line 242
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    int-to-long v8, v2

    .line 247
    shl-long v6, v6, p0

    .line 248
    .line 249
    and-long v8, v8, v17

    .line 250
    .line 251
    or-long/2addr v6, v8

    .line 252
    invoke-interface {v3}, LX0/e;->c()J

    .line 253
    .line 254
    .line 255
    move-result-wide v8

    .line 256
    shr-long v8, v8, p0

    .line 257
    .line 258
    long-to-int v2, v8

    .line 259
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 264
    .line 265
    .line 266
    move-result v2

    .line 267
    int-to-long v8, v2

    .line 268
    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    int-to-long v10, v2

    .line 273
    shl-long v8, v8, p0

    .line 274
    .line 275
    and-long v10, v10, v17

    .line 276
    .line 277
    or-long/2addr v8, v10

    .line 278
    const/4 v10, 0x0

    .line 279
    const/16 v12, 0x78

    .line 280
    .line 281
    const/4 v11, 0x0

    .line 282
    invoke-static/range {v3 .. v12}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 283
    .line 284
    .line 285
    add-int/lit8 v14, v14, -0x1

    .line 286
    .line 287
    goto :goto_3

    .line 288
    :cond_6
    invoke-interface {v3}, LX0/e;->getLayoutDirection()LO1/n;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    sget-object v2, LO1/n;->Ltr:LO1/n;

    .line 293
    .line 294
    if-ne v0, v2, :cond_7

    .line 295
    .line 296
    goto :goto_4

    .line 297
    :cond_7
    invoke-interface {v3}, LX0/e;->c()J

    .line 298
    .line 299
    .line 300
    move-result-wide v6

    .line 301
    shr-long v6, v6, p0

    .line 302
    .line 303
    long-to-int v0, v6

    .line 304
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 305
    .line 306
    .line 307
    move-result v15

    .line 308
    :goto_4
    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    int-to-long v6, v0

    .line 313
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    int-to-long v0, v0

    .line 318
    shl-long v6, v6, p0

    .line 319
    .line 320
    and-long v0, v0, v17

    .line 321
    .line 322
    or-long/2addr v6, v0

    .line 323
    if-eqz v20, :cond_8

    .line 324
    .line 325
    invoke-interface {v3}, LX0/e;->c()J

    .line 326
    .line 327
    .line 328
    move-result-wide v0

    .line 329
    shr-long v0, v0, p0

    .line 330
    .line 331
    long-to-int v0, v0

    .line 332
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    sub-float v21, v21, v0

    .line 337
    .line 338
    :cond_8
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 339
    .line 340
    .line 341
    move-result v0

    .line 342
    int-to-long v0, v0

    .line 343
    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 344
    .line 345
    .line 346
    move-result v2

    .line 347
    int-to-long v8, v2

    .line 348
    shl-long v0, v0, p0

    .line 349
    .line 350
    and-long v8, v8, v17

    .line 351
    .line 352
    or-long/2addr v8, v0

    .line 353
    const/4 v10, 0x0

    .line 354
    const/16 v12, 0x78

    .line 355
    .line 356
    const/4 v11, 0x0

    .line 357
    invoke-static/range {v3 .. v12}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 358
    .line 359
    .line 360
    :cond_9
    invoke-interface {v3}, LX0/c;->Z1()V

    .line 361
    .line 362
    .line 363
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 364
    .line 365
    return-object v0

    .line 366
    :pswitch_0
    move-object/from16 v0, p1

    .line 367
    .line 368
    check-cast v0, Ljava/lang/Boolean;

    .line 369
    .line 370
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 371
    .line 372
    .line 373
    move-result v0

    .line 374
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;

    .line 375
    .line 376
    check-cast v2, Loi/l;

    .line 377
    .line 378
    invoke-static {v1, v2, v0}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebContainerToAMSModalAdaptorKt;->a(Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;Loi/l;Z)Lkotlin/Unit;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    return-object v0

    .line 383
    :pswitch_1
    move-object/from16 v0, p1

    .line 384
    .line 385
    check-cast v0, Lo5/a;

    .line 386
    .line 387
    check-cast v1, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;

    .line 388
    .line 389
    check-cast v2, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;

    .line 390
    .line 391
    invoke-static {v1, v2, v0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->b(Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Lo5/a;)J

    .line 392
    .line 393
    .line 394
    move-result-wide v0

    .line 395
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    return-object v0

    .line 400
    nop

    .line 401
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
