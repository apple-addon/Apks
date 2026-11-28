.class public final synthetic Lw0/u3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:F

.field public final synthetic c:LI/O$a;

.field public final synthetic d:J

.field public final synthetic e:LI/O$a;

.field public final synthetic f:J

.field public final synthetic g:LI/O$a;

.field public final synthetic h:LI/O$a;


# direct methods
.method public synthetic constructor <init>(IFLI/O$a;JLI/O$a;JLI/O$a;LI/O$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lw0/u3;->a:I

    .line 5
    .line 6
    iput p2, p0, Lw0/u3;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lw0/u3;->c:LI/O$a;

    .line 9
    .line 10
    iput-wide p4, p0, Lw0/u3;->d:J

    .line 11
    .line 12
    iput-object p6, p0, Lw0/u3;->e:LI/O$a;

    .line 13
    .line 14
    iput-wide p7, p0, Lw0/u3;->f:J

    .line 15
    .line 16
    iput-object p9, p0, Lw0/u3;->g:LI/O$a;

    .line 17
    .line 18
    iput-object p10, p0, Lw0/u3;->h:LI/O$a;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LX0/e;

    .line 6
    .line 7
    invoke-interface {v1}, LX0/e;->c()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    const-wide v4, 0xffffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    and-long/2addr v2, v4

    .line 17
    long-to-int v2, v2

    .line 18
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    iget v7, v0, Lw0/u3;->a:I

    .line 23
    .line 24
    iget v2, v0, Lw0/u3;->b:F

    .line 25
    .line 26
    const/16 v3, 0x20

    .line 27
    .line 28
    if-nez v7, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-interface {v1}, LX0/e;->c()J

    .line 32
    .line 33
    .line 34
    move-result-wide v8

    .line 35
    and-long/2addr v4, v8

    .line 36
    long-to-int v4, v4

    .line 37
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-interface {v1}, LX0/e;->c()J

    .line 42
    .line 43
    .line 44
    move-result-wide v8

    .line 45
    shr-long/2addr v8, v3

    .line 46
    long-to-int v5, v8

    .line 47
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    cmpl-float v4, v4, v5

    .line 52
    .line 53
    if-lez v4, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-interface {v1, v6}, LO1/c;->r1(F)F

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    add-float/2addr v2, v4

    .line 61
    :goto_0
    invoke-interface {v1}, LX0/e;->c()J

    .line 62
    .line 63
    .line 64
    move-result-wide v4

    .line 65
    shr-long v3, v4, v3

    .line 66
    .line 67
    long-to-int v3, v3

    .line 68
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    invoke-interface {v1, v3}, LO1/c;->r1(F)F

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    div-float v8, v2, v3

    .line 77
    .line 78
    iget-object v2, v0, Lw0/u3;->c:LI/O$a;

    .line 79
    .line 80
    iget-object v3, v2, LI/O$a;->d:Lz0/C0;

    .line 81
    .line 82
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    check-cast v3, Ljava/lang/Number;

    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    const/high16 v9, 0x3f800000    # 1.0f

    .line 93
    .line 94
    sub-float v4, v9, v8

    .line 95
    .line 96
    cmpg-float v3, v3, v4

    .line 97
    .line 98
    iget-object v10, v2, LI/O$a;->d:Lz0/C0;

    .line 99
    .line 100
    iget-wide v4, v0, Lw0/u3;->d:J

    .line 101
    .line 102
    const/4 v11, 0x0

    .line 103
    if-gez v3, :cond_3

    .line 104
    .line 105
    invoke-virtual {v10}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    check-cast v2, Ljava/lang/Number;

    .line 110
    .line 111
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    cmpl-float v2, v2, v11

    .line 116
    .line 117
    if-lez v2, :cond_2

    .line 118
    .line 119
    invoke-virtual {v10}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    check-cast v2, Ljava/lang/Number;

    .line 124
    .line 125
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    add-float/2addr v2, v8

    .line 130
    goto :goto_1

    .line 131
    :cond_2
    move v2, v11

    .line 132
    :goto_1
    const/high16 v3, 0x3f800000    # 1.0f

    .line 133
    .line 134
    invoke-static/range {v1 .. v7}, Lw0/w3;->f(LX0/e;FFJFI)V

    .line 135
    .line 136
    .line 137
    :cond_3
    move-wide v12, v4

    .line 138
    invoke-virtual {v10}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    check-cast v2, Ljava/lang/Number;

    .line 143
    .line 144
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    iget-object v3, v0, Lw0/u3;->e:LI/O$a;

    .line 149
    .line 150
    iget-object v4, v3, LI/O$a;->d:Lz0/C0;

    .line 151
    .line 152
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    check-cast v4, Ljava/lang/Number;

    .line 157
    .line 158
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    sub-float/2addr v2, v4

    .line 163
    cmpl-float v2, v2, v11

    .line 164
    .line 165
    iget-object v14, v3, LI/O$a;->d:Lz0/C0;

    .line 166
    .line 167
    iget-wide v3, v0, Lw0/u3;->f:J

    .line 168
    .line 169
    if-lez v2, :cond_4

    .line 170
    .line 171
    invoke-virtual {v10}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    check-cast v2, Ljava/lang/Number;

    .line 176
    .line 177
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    check-cast v5, Ljava/lang/Number;

    .line 186
    .line 187
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 188
    .line 189
    .line 190
    move-result v5

    .line 191
    move-wide/from16 v17, v3

    .line 192
    .line 193
    move v3, v5

    .line 194
    move-wide/from16 v4, v17

    .line 195
    .line 196
    invoke-static/range {v1 .. v7}, Lw0/w3;->f(LX0/e;FFJFI)V

    .line 197
    .line 198
    .line 199
    move-wide v15, v4

    .line 200
    goto :goto_2

    .line 201
    :cond_4
    move-wide v15, v3

    .line 202
    :goto_2
    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    check-cast v2, Ljava/lang/Number;

    .line 207
    .line 208
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    cmpl-float v2, v2, v8

    .line 213
    .line 214
    iget-object v10, v0, Lw0/u3;->g:LI/O$a;

    .line 215
    .line 216
    if-lez v2, :cond_7

    .line 217
    .line 218
    iget-object v2, v10, LI/O$a;->d:Lz0/C0;

    .line 219
    .line 220
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    check-cast v2, Ljava/lang/Number;

    .line 225
    .line 226
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    cmpl-float v2, v2, v11

    .line 231
    .line 232
    if-lez v2, :cond_5

    .line 233
    .line 234
    iget-object v2, v10, LI/O$a;->d:Lz0/C0;

    .line 235
    .line 236
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    check-cast v2, Ljava/lang/Number;

    .line 241
    .line 242
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    add-float/2addr v2, v8

    .line 247
    goto :goto_3

    .line 248
    :cond_5
    move v2, v11

    .line 249
    :goto_3
    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    check-cast v3, Ljava/lang/Number;

    .line 254
    .line 255
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    cmpg-float v3, v3, v9

    .line 260
    .line 261
    if-gez v3, :cond_6

    .line 262
    .line 263
    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    check-cast v3, Ljava/lang/Number;

    .line 268
    .line 269
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 270
    .line 271
    .line 272
    move-result v3

    .line 273
    sub-float/2addr v3, v8

    .line 274
    :goto_4
    move-wide v4, v12

    .line 275
    goto :goto_5

    .line 276
    :cond_6
    move v3, v9

    .line 277
    goto :goto_4

    .line 278
    :goto_5
    invoke-static/range {v1 .. v7}, Lw0/w3;->f(LX0/e;FFJFI)V

    .line 279
    .line 280
    .line 281
    move-wide v12, v4

    .line 282
    :cond_7
    iget-object v2, v10, LI/O$a;->d:Lz0/C0;

    .line 283
    .line 284
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    check-cast v2, Ljava/lang/Number;

    .line 289
    .line 290
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    iget-object v0, v0, Lw0/u3;->h:LI/O$a;

    .line 295
    .line 296
    iget-object v3, v0, LI/O$a;->d:Lz0/C0;

    .line 297
    .line 298
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    check-cast v3, Ljava/lang/Number;

    .line 303
    .line 304
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 305
    .line 306
    .line 307
    move-result v3

    .line 308
    sub-float/2addr v2, v3

    .line 309
    cmpl-float v2, v2, v11

    .line 310
    .line 311
    iget-object v11, v0, LI/O$a;->d:Lz0/C0;

    .line 312
    .line 313
    if-lez v2, :cond_8

    .line 314
    .line 315
    iget-object v0, v10, LI/O$a;->d:Lz0/C0;

    .line 316
    .line 317
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    check-cast v0, Ljava/lang/Number;

    .line 322
    .line 323
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 324
    .line 325
    .line 326
    move-result v0

    .line 327
    invoke-virtual {v11}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v2

    .line 331
    check-cast v2, Ljava/lang/Number;

    .line 332
    .line 333
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    move-object v3, v1

    .line 338
    move v1, v0

    .line 339
    move-object v0, v3

    .line 340
    move v5, v6

    .line 341
    move v6, v7

    .line 342
    move-wide v3, v15

    .line 343
    invoke-static/range {v0 .. v6}, Lw0/w3;->f(LX0/e;FFJFI)V

    .line 344
    .line 345
    .line 346
    move-object v1, v0

    .line 347
    move v6, v5

    .line 348
    :cond_8
    invoke-virtual {v11}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    check-cast v0, Ljava/lang/Number;

    .line 353
    .line 354
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    cmpl-float v0, v0, v8

    .line 359
    .line 360
    if-lez v0, :cond_a

    .line 361
    .line 362
    invoke-virtual {v11}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    check-cast v0, Ljava/lang/Number;

    .line 367
    .line 368
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 369
    .line 370
    .line 371
    move-result v0

    .line 372
    cmpg-float v0, v0, v9

    .line 373
    .line 374
    if-gez v0, :cond_9

    .line 375
    .line 376
    invoke-virtual {v11}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    check-cast v0, Ljava/lang/Number;

    .line 381
    .line 382
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 383
    .line 384
    .line 385
    move-result v0

    .line 386
    sub-float v9, v0, v8

    .line 387
    .line 388
    :cond_9
    move-object v0, v1

    .line 389
    move v2, v9

    .line 390
    const/4 v1, 0x0

    .line 391
    move v5, v6

    .line 392
    move v6, v7

    .line 393
    move-wide v3, v12

    .line 394
    invoke-static/range {v0 .. v6}, Lw0/w3;->f(LX0/e;FFJFI)V

    .line 395
    .line 396
    .line 397
    :cond_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 398
    .line 399
    return-object v0
.end method
