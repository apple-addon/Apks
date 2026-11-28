.class public final Lw0/O5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# instance fields
.field public final a:Z

.field public final b:Lw0/J5$b;

.field public final c:Lx0/G0$b;

.field public final d:LS/T0;

.field public final e:F


# direct methods
.method public constructor <init>(ZLw0/J5$b;Lx0/G0$b;LS/T0;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/O5;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw0/O5;->b:Lw0/J5$b;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/O5;->c:Lx0/G0$b;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/O5;->d:LS/T0;

    .line 11
    .line 12
    iput p5, p0, Lw0/O5;->e:F

    .line 13
    .line 14
    return-void
.end method

.method public static c(ILjava/util/List;Loi/p;)I
    .locals 13

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 3
    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    move v3, v2

    .line 10
    :goto_0
    if-ge v3, v1, :cond_13

    .line 11
    .line 12
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    move-object v5, v4

    .line 17
    check-cast v5, Lm1/u;

    .line 18
    .line 19
    invoke-static {v5}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    const-string v6, "TextField"

    .line 24
    .line 25
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-eqz v5, :cond_12

    .line 30
    .line 31
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {p2, v4, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Ljava/lang/Number;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    move v4, v2

    .line 50
    :goto_1
    const/4 v5, 0x0

    .line 51
    if-ge v4, v3, :cond_1

    .line 52
    .line 53
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    move-object v7, v6

    .line 58
    check-cast v7, Lm1/u;

    .line 59
    .line 60
    invoke-static {v7}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    const-string v8, "Label"

    .line 65
    .line 66
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-eqz v7, :cond_0

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    move-object v6, v5

    .line 77
    :goto_2
    check-cast v6, Lm1/u;

    .line 78
    .line 79
    if-eqz v6, :cond_2

    .line 80
    .line 81
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-interface {p2, v6, v3}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    check-cast v3, Ljava/lang/Number;

    .line 90
    .line 91
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    goto :goto_3

    .line 96
    :cond_2
    move v3, v2

    .line 97
    :goto_3
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    move v6, v2

    .line 102
    :goto_4
    if-ge v6, v4, :cond_4

    .line 103
    .line 104
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    move-object v8, v7

    .line 109
    check-cast v8, Lm1/u;

    .line 110
    .line 111
    invoke-static {v8}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v8

    .line 115
    const-string v9, "Trailing"

    .line 116
    .line 117
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    if-eqz v8, :cond_3

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 125
    .line 126
    goto :goto_4

    .line 127
    :cond_4
    move-object v7, v5

    .line 128
    :goto_5
    check-cast v7, Lm1/u;

    .line 129
    .line 130
    if-eqz v7, :cond_5

    .line 131
    .line 132
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    invoke-interface {p2, v7, v4}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    check-cast v4, Ljava/lang/Number;

    .line 141
    .line 142
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    goto :goto_6

    .line 147
    :cond_5
    move v4, v2

    .line 148
    :goto_6
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    move v7, v2

    .line 153
    :goto_7
    if-ge v7, v6, :cond_7

    .line 154
    .line 155
    invoke-interface {p1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    move-object v9, v8

    .line 160
    check-cast v9, Lm1/u;

    .line 161
    .line 162
    invoke-static {v9}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v9

    .line 166
    const-string v10, "Prefix"

    .line 167
    .line 168
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v9

    .line 172
    if-eqz v9, :cond_6

    .line 173
    .line 174
    goto :goto_8

    .line 175
    :cond_6
    add-int/lit8 v7, v7, 0x1

    .line 176
    .line 177
    goto :goto_7

    .line 178
    :cond_7
    move-object v8, v5

    .line 179
    :goto_8
    check-cast v8, Lm1/u;

    .line 180
    .line 181
    if-eqz v8, :cond_8

    .line 182
    .line 183
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    invoke-interface {p2, v8, v6}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    check-cast v6, Ljava/lang/Number;

    .line 192
    .line 193
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    goto :goto_9

    .line 198
    :cond_8
    move v6, v2

    .line 199
    :goto_9
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    move v8, v2

    .line 204
    :goto_a
    if-ge v8, v7, :cond_a

    .line 205
    .line 206
    invoke-interface {p1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v9

    .line 210
    move-object v10, v9

    .line 211
    check-cast v10, Lm1/u;

    .line 212
    .line 213
    invoke-static {v10}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v10

    .line 217
    const-string v11, "Suffix"

    .line 218
    .line 219
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v10

    .line 223
    if-eqz v10, :cond_9

    .line 224
    .line 225
    goto :goto_b

    .line 226
    :cond_9
    add-int/lit8 v8, v8, 0x1

    .line 227
    .line 228
    goto :goto_a

    .line 229
    :cond_a
    move-object v9, v5

    .line 230
    :goto_b
    check-cast v9, Lm1/u;

    .line 231
    .line 232
    if-eqz v9, :cond_b

    .line 233
    .line 234
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 235
    .line 236
    .line 237
    move-result-object v7

    .line 238
    invoke-interface {p2, v9, v7}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    check-cast v7, Ljava/lang/Number;

    .line 243
    .line 244
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 245
    .line 246
    .line 247
    move-result v7

    .line 248
    goto :goto_c

    .line 249
    :cond_b
    move v7, v2

    .line 250
    :goto_c
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 251
    .line 252
    .line 253
    move-result v8

    .line 254
    move v9, v2

    .line 255
    :goto_d
    if-ge v9, v8, :cond_d

    .line 256
    .line 257
    invoke-interface {p1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v10

    .line 261
    move-object v11, v10

    .line 262
    check-cast v11, Lm1/u;

    .line 263
    .line 264
    invoke-static {v11}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v11

    .line 268
    const-string v12, "Leading"

    .line 269
    .line 270
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v11

    .line 274
    if-eqz v11, :cond_c

    .line 275
    .line 276
    goto :goto_e

    .line 277
    :cond_c
    add-int/lit8 v9, v9, 0x1

    .line 278
    .line 279
    goto :goto_d

    .line 280
    :cond_d
    move-object v10, v5

    .line 281
    :goto_e
    check-cast v10, Lm1/u;

    .line 282
    .line 283
    if-eqz v10, :cond_e

    .line 284
    .line 285
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 286
    .line 287
    .line 288
    move-result-object v8

    .line 289
    invoke-interface {p2, v10, v8}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v8

    .line 293
    check-cast v8, Ljava/lang/Number;

    .line 294
    .line 295
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 296
    .line 297
    .line 298
    move-result v8

    .line 299
    goto :goto_f

    .line 300
    :cond_e
    move v8, v2

    .line 301
    :goto_f
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    move v9, v2

    .line 306
    :goto_10
    if-ge v9, v0, :cond_10

    .line 307
    .line 308
    invoke-interface {p1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v10

    .line 312
    move-object v11, v10

    .line 313
    check-cast v11, Lm1/u;

    .line 314
    .line 315
    invoke-static {v11}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v11

    .line 319
    const-string v12, "Hint"

    .line 320
    .line 321
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v11

    .line 325
    if-eqz v11, :cond_f

    .line 326
    .line 327
    move-object v5, v10

    .line 328
    goto :goto_11

    .line 329
    :cond_f
    add-int/lit8 v9, v9, 0x1

    .line 330
    .line 331
    goto :goto_10

    .line 332
    :cond_10
    :goto_11
    check-cast v5, Lm1/u;

    .line 333
    .line 334
    if-eqz v5, :cond_11

    .line 335
    .line 336
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 337
    .line 338
    .line 339
    move-result-object p0

    .line 340
    invoke-interface {p2, v5, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object p0

    .line 344
    check-cast p0, Ljava/lang/Number;

    .line 345
    .line 346
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 347
    .line 348
    .line 349
    move-result p0

    .line 350
    goto :goto_12

    .line 351
    :cond_11
    move p0, v2

    .line 352
    :goto_12
    const/16 p1, 0xf

    .line 353
    .line 354
    invoke-static {v2, v2, p1}, LO1/b;->b(III)J

    .line 355
    .line 356
    .line 357
    move-result-wide p1

    .line 358
    add-int/2addr v6, v7

    .line 359
    add-int/2addr v1, v6

    .line 360
    add-int/2addr p0, v6

    .line 361
    invoke-static {p0, v3}, Ljava/lang/Math;->max(II)I

    .line 362
    .line 363
    .line 364
    move-result p0

    .line 365
    invoke-static {v1, p0}, Ljava/lang/Math;->max(II)I

    .line 366
    .line 367
    .line 368
    move-result p0

    .line 369
    add-int/2addr p0, v8

    .line 370
    add-int/2addr p0, v4

    .line 371
    invoke-static {p0, p1, p2}, LO1/b;->g(IJ)I

    .line 372
    .line 373
    .line 374
    move-result p0

    .line 375
    return p0

    .line 376
    :cond_12
    add-int/lit8 v3, v3, 0x1

    .line 377
    .line 378
    goto/16 :goto_0

    .line 379
    .line 380
    :cond_13
    const-string p0, "Collection contains no element matching the predicate."

    .line 381
    .line 382
    invoke-static {p0}, LQ1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 383
    .line 384
    .line 385
    new-instance p0, Lai/h;

    .line 386
    .line 387
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 388
    .line 389
    .line 390
    throw p0
.end method

.method public static final d(Lw0/O5;IILm1/y0;)I
    .locals 0

    .line 1
    iget-boolean p0, p0, Lw0/O5;->a:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget p0, p3, Lm1/y0;->b:I

    .line 6
    .line 7
    sub-int/2addr p1, p0

    .line 8
    int-to-float p0, p1

    .line 9
    const/high16 p1, 0x40000000    # 2.0f

    .line 10
    .line 11
    div-float/2addr p0, p1

    .line 12
    const/4 p1, 0x1

    .line 13
    int-to-float p1, p1

    .line 14
    const/4 p2, 0x0

    .line 15
    add-float/2addr p1, p2

    .line 16
    mul-float/2addr p1, p0

    .line 17
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_0
    return p2
.end method


# virtual methods
.method public final a(Lm1/v;IIIIIIIIJZF)I
    .locals 6

    .line 1
    move/from16 v0, p13

    .line 2
    .line 3
    iget-object v1, p0, Lw0/O5;->d:LS/T0;

    .line 4
    .line 5
    iget v2, v1, LS/T0;->c:F

    .line 6
    .line 7
    iget v1, v1, LS/T0;->e:F

    .line 8
    .line 9
    add-float/2addr v1, v2

    .line 10
    invoke-interface {p1, v1}, LO1/c;->x0(F)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz p12, :cond_0

    .line 16
    .line 17
    move v3, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {v0, p3, v2}, LO1/q;->n(FII)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    :goto_0
    filled-new-array {p8, p6, p7, v3}, [I

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    move v4, v2

    .line 28
    :goto_1
    const/4 v5, 0x4

    .line 29
    if-ge v4, v5, :cond_1

    .line 30
    .line 31
    aget v5, v3, v4

    .line 32
    .line 33
    invoke-static {p2, v5}, Ljava/lang/Math;->max(II)I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    add-int/lit8 v4, v4, 0x1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    if-lez p3, :cond_2

    .line 41
    .line 42
    if-nez p12, :cond_2

    .line 43
    .line 44
    const/4 v3, 0x2

    .line 45
    int-to-float v3, v3

    .line 46
    iget p0, p0, Lw0/O5;->e:F

    .line 47
    .line 48
    mul-float/2addr p0, v3

    .line 49
    invoke-interface {p1, p0}, LO1/c;->x0(F)I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    sget-object p1, Ly0/B;->a:LI/w;

    .line 54
    .line 55
    invoke-virtual {p1, v0}, LI/w;->a(F)F

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    invoke-static {p1, v2, p3}, LO1/q;->n(FII)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    move p0, v2

    .line 69
    :goto_2
    add-int/2addr v1, p0

    .line 70
    add-int/2addr v1, p2

    .line 71
    if-eqz p12, :cond_3

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    move p3, v2

    .line 75
    :goto_3
    invoke-static {p5, v1}, Ljava/lang/Math;->max(II)I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    invoke-static {p4, p0}, Ljava/lang/Math;->max(II)I

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    add-int/2addr p0, p3

    .line 84
    add-int/2addr p0, p9

    .line 85
    move-wide/from16 p1, p10

    .line 86
    .line 87
    invoke-static {p0, p1, p2}, LO1/b;->f(IJ)I

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    return p0
.end method

.method public final b(Lm1/v;Ljava/util/List;ILoi/p;)I
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I",
            "Loi/p<",
            "-",
            "Lm1/u;",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)I"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    move-object v2, v0

    .line 6
    check-cast v2, Ljava/util/Collection;

    .line 7
    .line 8
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    const/4 v5, 0x0

    .line 13
    :goto_0
    if-ge v5, v3, :cond_1

    .line 14
    .line 15
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v7

    .line 19
    move-object v8, v7

    .line 20
    check-cast v8, Lm1/u;

    .line 21
    .line 22
    invoke-static {v8}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    const-string v9, "Leading"

    .line 27
    .line 28
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v8

    .line 32
    if-eqz v8, :cond_0

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v7, 0x0

    .line 39
    :goto_1
    check-cast v7, Lm1/u;

    .line 40
    .line 41
    const v3, 0x7fffffff

    .line 42
    .line 43
    .line 44
    if-eqz v7, :cond_2

    .line 45
    .line 46
    invoke-interface {v7, v3}, Lm1/u;->x(I)I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    move/from16 v8, p3

    .line 51
    .line 52
    invoke-static {v8, v5}, Lcom/apple/android/music/library3/librarypin/q;->o(II)I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    invoke-interface {v1, v7, v9}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    check-cast v7, Ljava/lang/Number;

    .line 65
    .line 66
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    move v11, v7

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    move/from16 v8, p3

    .line 73
    .line 74
    move v5, v8

    .line 75
    const/4 v11, 0x0

    .line 76
    :goto_2
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    const/4 v9, 0x0

    .line 81
    :goto_3
    if-ge v9, v7, :cond_4

    .line 82
    .line 83
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    move-object v12, v10

    .line 88
    check-cast v12, Lm1/u;

    .line 89
    .line 90
    invoke-static {v12}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v12

    .line 94
    const-string v13, "Trailing"

    .line 95
    .line 96
    invoke-static {v12, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v12

    .line 100
    if-eqz v12, :cond_3

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_3
    add-int/lit8 v9, v9, 0x1

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_4
    const/4 v10, 0x0

    .line 107
    :goto_4
    check-cast v10, Lm1/u;

    .line 108
    .line 109
    if-eqz v10, :cond_5

    .line 110
    .line 111
    invoke-interface {v10, v3}, Lm1/u;->x(I)I

    .line 112
    .line 113
    .line 114
    move-result v7

    .line 115
    invoke-static {v5, v7}, Lcom/apple/android/music/library3/librarypin/q;->o(II)I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    invoke-interface {v1, v10, v7}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    check-cast v7, Ljava/lang/Number;

    .line 128
    .line 129
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    move v12, v7

    .line 134
    goto :goto_5

    .line 135
    :cond_5
    const/4 v12, 0x0

    .line 136
    :goto_5
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    const/4 v9, 0x0

    .line 141
    :goto_6
    if-ge v9, v7, :cond_7

    .line 142
    .line 143
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    move-object v13, v10

    .line 148
    check-cast v13, Lm1/u;

    .line 149
    .line 150
    invoke-static {v13}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v13

    .line 154
    const-string v14, "Label"

    .line 155
    .line 156
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v13

    .line 160
    if-eqz v13, :cond_6

    .line 161
    .line 162
    goto :goto_7

    .line 163
    :cond_6
    add-int/lit8 v9, v9, 0x1

    .line 164
    .line 165
    goto :goto_6

    .line 166
    :cond_7
    const/4 v10, 0x0

    .line 167
    :goto_7
    check-cast v10, Lm1/u;

    .line 168
    .line 169
    if-eqz v10, :cond_8

    .line 170
    .line 171
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    invoke-interface {v1, v10, v7}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    check-cast v7, Ljava/lang/Number;

    .line 180
    .line 181
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 182
    .line 183
    .line 184
    move-result v7

    .line 185
    move v10, v7

    .line 186
    goto :goto_8

    .line 187
    :cond_8
    const/4 v10, 0x0

    .line 188
    :goto_8
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 189
    .line 190
    .line 191
    move-result v7

    .line 192
    const/4 v9, 0x0

    .line 193
    :goto_9
    if-ge v9, v7, :cond_a

    .line 194
    .line 195
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v13

    .line 199
    move-object v14, v13

    .line 200
    check-cast v14, Lm1/u;

    .line 201
    .line 202
    invoke-static {v14}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v14

    .line 206
    const-string v15, "Prefix"

    .line 207
    .line 208
    invoke-static {v14, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v14

    .line 212
    if-eqz v14, :cond_9

    .line 213
    .line 214
    goto :goto_a

    .line 215
    :cond_9
    add-int/lit8 v9, v9, 0x1

    .line 216
    .line 217
    goto :goto_9

    .line 218
    :cond_a
    const/4 v13, 0x0

    .line 219
    :goto_a
    check-cast v13, Lm1/u;

    .line 220
    .line 221
    if-eqz v13, :cond_b

    .line 222
    .line 223
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 224
    .line 225
    .line 226
    move-result-object v7

    .line 227
    invoke-interface {v1, v13, v7}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    check-cast v7, Ljava/lang/Number;

    .line 232
    .line 233
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 234
    .line 235
    .line 236
    move-result v7

    .line 237
    invoke-interface {v13, v3}, Lm1/u;->x(I)I

    .line 238
    .line 239
    .line 240
    move-result v9

    .line 241
    invoke-static {v5, v9}, Lcom/apple/android/music/library3/librarypin/q;->o(II)I

    .line 242
    .line 243
    .line 244
    move-result v5

    .line 245
    move v13, v7

    .line 246
    goto :goto_b

    .line 247
    :cond_b
    const/4 v13, 0x0

    .line 248
    :goto_b
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 249
    .line 250
    .line 251
    move-result v7

    .line 252
    const/4 v9, 0x0

    .line 253
    :goto_c
    if-ge v9, v7, :cond_d

    .line 254
    .line 255
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v14

    .line 259
    move-object v15, v14

    .line 260
    check-cast v15, Lm1/u;

    .line 261
    .line 262
    invoke-static {v15}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v15

    .line 266
    const-string v6, "Suffix"

    .line 267
    .line 268
    invoke-static {v15, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v6

    .line 272
    if-eqz v6, :cond_c

    .line 273
    .line 274
    goto :goto_d

    .line 275
    :cond_c
    add-int/lit8 v9, v9, 0x1

    .line 276
    .line 277
    goto :goto_c

    .line 278
    :cond_d
    const/4 v14, 0x0

    .line 279
    :goto_d
    check-cast v14, Lm1/u;

    .line 280
    .line 281
    if-eqz v14, :cond_e

    .line 282
    .line 283
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v6

    .line 287
    invoke-interface {v1, v14, v6}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v6

    .line 291
    check-cast v6, Ljava/lang/Number;

    .line 292
    .line 293
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 294
    .line 295
    .line 296
    move-result v6

    .line 297
    invoke-interface {v14, v3}, Lm1/u;->x(I)I

    .line 298
    .line 299
    .line 300
    move-result v3

    .line 301
    invoke-static {v5, v3}, Lcom/apple/android/music/library3/librarypin/q;->o(II)I

    .line 302
    .line 303
    .line 304
    move-result v5

    .line 305
    move v14, v6

    .line 306
    goto :goto_e

    .line 307
    :cond_e
    const/4 v14, 0x0

    .line 308
    :goto_e
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 309
    .line 310
    .line 311
    move-result v3

    .line 312
    const/4 v6, 0x0

    .line 313
    :goto_f
    if-ge v6, v3, :cond_16

    .line 314
    .line 315
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v7

    .line 319
    move-object v9, v7

    .line 320
    check-cast v9, Lm1/u;

    .line 321
    .line 322
    invoke-static {v9}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v9

    .line 326
    const-string v15, "TextField"

    .line 327
    .line 328
    invoke-static {v9, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result v9

    .line 332
    if-eqz v9, :cond_15

    .line 333
    .line 334
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    invoke-interface {v1, v7, v3}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v3

    .line 342
    check-cast v3, Ljava/lang/Number;

    .line 343
    .line 344
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 345
    .line 346
    .line 347
    move-result v9

    .line 348
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 349
    .line 350
    .line 351
    move-result v3

    .line 352
    const/4 v6, 0x0

    .line 353
    :goto_10
    if-ge v6, v3, :cond_10

    .line 354
    .line 355
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v7

    .line 359
    move-object v15, v7

    .line 360
    check-cast v15, Lm1/u;

    .line 361
    .line 362
    invoke-static {v15}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v15

    .line 366
    const-string v4, "Hint"

    .line 367
    .line 368
    invoke-static {v15, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v4

    .line 372
    if-eqz v4, :cond_f

    .line 373
    .line 374
    goto :goto_11

    .line 375
    :cond_f
    add-int/lit8 v6, v6, 0x1

    .line 376
    .line 377
    goto :goto_10

    .line 378
    :cond_10
    const/4 v7, 0x0

    .line 379
    :goto_11
    check-cast v7, Lm1/u;

    .line 380
    .line 381
    if-eqz v7, :cond_11

    .line 382
    .line 383
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    invoke-interface {v1, v7, v3}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v3

    .line 391
    check-cast v3, Ljava/lang/Number;

    .line 392
    .line 393
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 394
    .line 395
    .line 396
    move-result v3

    .line 397
    move v15, v3

    .line 398
    goto :goto_12

    .line 399
    :cond_11
    const/4 v15, 0x0

    .line 400
    :goto_12
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    const/4 v3, 0x0

    .line 405
    :goto_13
    if-ge v3, v2, :cond_13

    .line 406
    .line 407
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v4

    .line 411
    move-object v5, v4

    .line 412
    check-cast v5, Lm1/u;

    .line 413
    .line 414
    invoke-static {v5}, Lcom/apple/android/music/library3/librarypin/q;->k(Lm1/u;)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v5

    .line 418
    const-string v6, "Supporting"

    .line 419
    .line 420
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    move-result v5

    .line 424
    if-eqz v5, :cond_12

    .line 425
    .line 426
    move-object v6, v4

    .line 427
    goto :goto_14

    .line 428
    :cond_12
    add-int/lit8 v3, v3, 0x1

    .line 429
    .line 430
    goto :goto_13

    .line 431
    :cond_13
    const/4 v6, 0x0

    .line 432
    :goto_14
    check-cast v6, Lm1/u;

    .line 433
    .line 434
    if-eqz v6, :cond_14

    .line 435
    .line 436
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 437
    .line 438
    .line 439
    move-result-object v0

    .line 440
    invoke-interface {v1, v6, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    check-cast v0, Ljava/lang/Number;

    .line 445
    .line 446
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 447
    .line 448
    .line 449
    move-result v0

    .line 450
    move/from16 v16, v0

    .line 451
    .line 452
    goto :goto_15

    .line 453
    :cond_14
    const/16 v16, 0x0

    .line 454
    .line 455
    :goto_15
    const/16 v0, 0xf

    .line 456
    .line 457
    const/4 v4, 0x0

    .line 458
    invoke-static {v4, v4, v0}, LO1/b;->b(III)J

    .line 459
    .line 460
    .line 461
    move-result-wide v17

    .line 462
    const/16 v19, 0x0

    .line 463
    .line 464
    move-object/from16 v7, p0

    .line 465
    .line 466
    iget-object v0, v7, Lw0/O5;->c:Lx0/G0$b;

    .line 467
    .line 468
    invoke-virtual {v0}, Lx0/G0$b;->invoke()F

    .line 469
    .line 470
    .line 471
    move-result v20

    .line 472
    move-object/from16 v8, p1

    .line 473
    .line 474
    invoke-virtual/range {v7 .. v20}, Lw0/O5;->a(Lm1/v;IIIIIIIIJZF)I

    .line 475
    .line 476
    .line 477
    move-result v0

    .line 478
    return v0

    .line 479
    :cond_15
    const/4 v4, 0x0

    .line 480
    add-int/lit8 v6, v6, 0x1

    .line 481
    .line 482
    goto/16 :goto_f

    .line 483
    .line 484
    :cond_16
    const-string v0, "Collection contains no element matching the predicate."

    .line 485
    .line 486
    invoke-static {v0}, LQ1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 487
    .line 488
    .line 489
    new-instance v0, Lai/h;

    .line 490
    .line 491
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 492
    .line 493
    .line 494
    throw v0
.end method

.method public final g(Lm1/v;Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    new-instance p0, Lw0/L5;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p3, p2, p0}, Lw0/O5;->c(ILjava/util/List;Loi/p;)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 39
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v14, p2

    .line 6
    .line 7
    iget-object v2, v0, Lw0/O5;->c:Lx0/G0$b;

    .line 8
    .line 9
    invoke-virtual {v2}, Lx0/G0$b;->invoke()F

    .line 10
    .line 11
    .line 12
    move-result v13

    .line 13
    iget-object v2, v0, Lw0/O5;->d:LS/T0;

    .line 14
    .line 15
    iget v3, v2, LS/T0;->c:F

    .line 16
    .line 17
    invoke-interface {v1, v3}, LO1/c;->x0(F)I

    .line 18
    .line 19
    .line 20
    move-result v15

    .line 21
    iget v2, v2, LS/T0;->e:F

    .line 22
    .line 23
    invoke-interface {v1, v2}, LO1/c;->x0(F)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v8, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x0

    .line 31
    const/16 v9, 0xa

    .line 32
    .line 33
    move-wide/from16 v3, p3

    .line 34
    .line 35
    invoke-static/range {v3 .. v9}, LO1/a;->a(JIIIII)J

    .line 36
    .line 37
    .line 38
    move-result-wide v5

    .line 39
    move-object v3, v14

    .line 40
    check-cast v3, Ljava/util/Collection;

    .line 41
    .line 42
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    move v8, v7

    .line 47
    :goto_0
    if-ge v8, v4, :cond_1

    .line 48
    .line 49
    invoke-interface {v14, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v10

    .line 53
    move-object v11, v10

    .line 54
    check-cast v11, Lm1/Z;

    .line 55
    .line 56
    invoke-static {v11}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v11

    .line 60
    const-string v12, "Leading"

    .line 61
    .line 62
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v11

    .line 66
    if-eqz v11, :cond_0

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_0
    add-int/lit8 v8, v8, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    const/4 v10, 0x0

    .line 73
    :goto_1
    check-cast v10, Lm1/Z;

    .line 74
    .line 75
    if-eqz v10, :cond_2

    .line 76
    .line 77
    invoke-interface {v10, v5, v6}, Lm1/Z;->z(J)Lm1/y0;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    goto :goto_2

    .line 82
    :cond_2
    const/4 v4, 0x0

    .line 83
    :goto_2
    if-eqz v4, :cond_3

    .line 84
    .line 85
    iget v8, v4, Lm1/y0;->a:I

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_3
    move v8, v7

    .line 89
    :goto_3
    if-eqz v4, :cond_4

    .line 90
    .line 91
    iget v10, v4, Lm1/y0;->b:I

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_4
    move v10, v7

    .line 95
    :goto_4
    invoke-static {v7, v10}, Ljava/lang/Math;->max(II)I

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 100
    .line 101
    .line 102
    move-result v11

    .line 103
    move v12, v7

    .line 104
    :goto_5
    if-ge v12, v11, :cond_6

    .line 105
    .line 106
    invoke-interface {v14, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v16

    .line 110
    move-object/from16 v17, v16

    .line 111
    .line 112
    check-cast v17, Lm1/Z;

    .line 113
    .line 114
    invoke-static/range {v17 .. v17}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    const-string v7, "Trailing"

    .line 119
    .line 120
    invoke-static {v9, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v7

    .line 124
    if-eqz v7, :cond_5

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_5
    add-int/lit8 v12, v12, 0x1

    .line 128
    .line 129
    const/4 v7, 0x0

    .line 130
    goto :goto_5

    .line 131
    :cond_6
    const/16 v16, 0x0

    .line 132
    .line 133
    :goto_6
    move-object/from16 v7, v16

    .line 134
    .line 135
    check-cast v7, Lm1/Z;

    .line 136
    .line 137
    const/4 v9, 0x2

    .line 138
    if-eqz v7, :cond_7

    .line 139
    .line 140
    neg-int v11, v8

    .line 141
    const/4 v12, 0x0

    .line 142
    invoke-static {v11, v12, v5, v6, v9}, LO1/b;->j(IIJI)J

    .line 143
    .line 144
    .line 145
    move-result-wide v0

    .line 146
    invoke-interface {v7, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    goto :goto_7

    .line 151
    :cond_7
    const/4 v0, 0x0

    .line 152
    :goto_7
    if-eqz v0, :cond_8

    .line 153
    .line 154
    iget v1, v0, Lm1/y0;->a:I

    .line 155
    .line 156
    goto :goto_8

    .line 157
    :cond_8
    const/4 v1, 0x0

    .line 158
    :goto_8
    add-int/2addr v8, v1

    .line 159
    if-eqz v0, :cond_9

    .line 160
    .line 161
    iget v1, v0, Lm1/y0;->b:I

    .line 162
    .line 163
    goto :goto_9

    .line 164
    :cond_9
    const/4 v1, 0x0

    .line 165
    :goto_9
    invoke-static {v10, v1}, Ljava/lang/Math;->max(II)I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 170
    .line 171
    .line 172
    move-result v7

    .line 173
    const/4 v10, 0x0

    .line 174
    :goto_a
    if-ge v10, v7, :cond_b

    .line 175
    .line 176
    invoke-interface {v14, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v11

    .line 180
    move-object v12, v11

    .line 181
    check-cast v12, Lm1/Z;

    .line 182
    .line 183
    invoke-static {v12}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v12

    .line 187
    const-string v9, "Prefix"

    .line 188
    .line 189
    invoke-static {v12, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v9

    .line 193
    if-eqz v9, :cond_a

    .line 194
    .line 195
    goto :goto_b

    .line 196
    :cond_a
    add-int/lit8 v10, v10, 0x1

    .line 197
    .line 198
    const/4 v9, 0x2

    .line 199
    goto :goto_a

    .line 200
    :cond_b
    const/4 v11, 0x0

    .line 201
    :goto_b
    check-cast v11, Lm1/Z;

    .line 202
    .line 203
    if-eqz v11, :cond_c

    .line 204
    .line 205
    neg-int v7, v8

    .line 206
    move v10, v8

    .line 207
    const/4 v9, 0x2

    .line 208
    const/4 v12, 0x0

    .line 209
    invoke-static {v7, v12, v5, v6, v9}, LO1/b;->j(IIJI)J

    .line 210
    .line 211
    .line 212
    move-result-wide v7

    .line 213
    invoke-interface {v11, v7, v8}, Lm1/Z;->z(J)Lm1/y0;

    .line 214
    .line 215
    .line 216
    move-result-object v7

    .line 217
    goto :goto_c

    .line 218
    :cond_c
    move v10, v8

    .line 219
    const/4 v7, 0x0

    .line 220
    :goto_c
    if-eqz v7, :cond_d

    .line 221
    .line 222
    iget v8, v7, Lm1/y0;->a:I

    .line 223
    .line 224
    goto :goto_d

    .line 225
    :cond_d
    const/4 v8, 0x0

    .line 226
    :goto_d
    add-int/2addr v8, v10

    .line 227
    if-eqz v7, :cond_e

    .line 228
    .line 229
    iget v9, v7, Lm1/y0;->b:I

    .line 230
    .line 231
    goto :goto_e

    .line 232
    :cond_e
    const/4 v9, 0x0

    .line 233
    :goto_e
    invoke-static {v1, v9}, Ljava/lang/Math;->max(II)I

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 238
    .line 239
    .line 240
    move-result v9

    .line 241
    const/4 v10, 0x0

    .line 242
    :goto_f
    if-ge v10, v9, :cond_10

    .line 243
    .line 244
    invoke-interface {v14, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v11

    .line 248
    move-object v12, v11

    .line 249
    check-cast v12, Lm1/Z;

    .line 250
    .line 251
    invoke-static {v12}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v12

    .line 255
    move-object/from16 v25, v3

    .line 256
    .line 257
    const-string v3, "Suffix"

    .line 258
    .line 259
    invoke-static {v12, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v3

    .line 263
    if-eqz v3, :cond_f

    .line 264
    .line 265
    goto :goto_10

    .line 266
    :cond_f
    add-int/lit8 v10, v10, 0x1

    .line 267
    .line 268
    move-object/from16 v3, v25

    .line 269
    .line 270
    goto :goto_f

    .line 271
    :cond_10
    move-object/from16 v25, v3

    .line 272
    .line 273
    const/4 v11, 0x0

    .line 274
    :goto_10
    check-cast v11, Lm1/Z;

    .line 275
    .line 276
    if-eqz v11, :cond_11

    .line 277
    .line 278
    neg-int v3, v8

    .line 279
    const/4 v9, 0x2

    .line 280
    const/4 v12, 0x0

    .line 281
    invoke-static {v3, v12, v5, v6, v9}, LO1/b;->j(IIJI)J

    .line 282
    .line 283
    .line 284
    move-result-wide v9

    .line 285
    invoke-interface {v11, v9, v10}, Lm1/Z;->z(J)Lm1/y0;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    goto :goto_11

    .line 290
    :cond_11
    const/4 v3, 0x0

    .line 291
    :goto_11
    if-eqz v3, :cond_12

    .line 292
    .line 293
    iget v9, v3, Lm1/y0;->a:I

    .line 294
    .line 295
    goto :goto_12

    .line 296
    :cond_12
    const/4 v9, 0x0

    .line 297
    :goto_12
    add-int/2addr v8, v9

    .line 298
    if-eqz v3, :cond_13

    .line 299
    .line 300
    iget v9, v3, Lm1/y0;->b:I

    .line 301
    .line 302
    goto :goto_13

    .line 303
    :cond_13
    const/4 v9, 0x0

    .line 304
    :goto_13
    invoke-static {v1, v9}, Ljava/lang/Math;->max(II)I

    .line 305
    .line 306
    .line 307
    move-result v1

    .line 308
    invoke-interface/range {v25 .. v25}, Ljava/util/Collection;->size()I

    .line 309
    .line 310
    .line 311
    move-result v9

    .line 312
    const/4 v10, 0x0

    .line 313
    :goto_14
    if-ge v10, v9, :cond_15

    .line 314
    .line 315
    invoke-interface {v14, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v11

    .line 319
    move-object/from16 v16, v11

    .line 320
    .line 321
    check-cast v16, Lm1/Z;

    .line 322
    .line 323
    invoke-static/range {v16 .. v16}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v12

    .line 327
    move/from16 v16, v9

    .line 328
    .line 329
    const-string v9, "Label"

    .line 330
    .line 331
    invoke-static {v12, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v9

    .line 335
    if-eqz v9, :cond_14

    .line 336
    .line 337
    goto :goto_15

    .line 338
    :cond_14
    add-int/lit8 v10, v10, 0x1

    .line 339
    .line 340
    move/from16 v9, v16

    .line 341
    .line 342
    goto :goto_14

    .line 343
    :cond_15
    const/4 v11, 0x0

    .line 344
    :goto_15
    check-cast v11, Lm1/Z;

    .line 345
    .line 346
    new-instance v9, Lkotlin/jvm/internal/F;

    .line 347
    .line 348
    invoke-direct {v9}, Lkotlin/jvm/internal/F;-><init>()V

    .line 349
    .line 350
    .line 351
    neg-int v10, v2

    .line 352
    neg-int v12, v8

    .line 353
    move/from16 v27, v13

    .line 354
    .line 355
    invoke-static {v12, v10, v5, v6}, LO1/b;->i(IIJ)J

    .line 356
    .line 357
    .line 358
    move-result-wide v12

    .line 359
    if-eqz v11, :cond_16

    .line 360
    .line 361
    invoke-interface {v11, v12, v13}, Lm1/Z;->z(J)Lm1/y0;

    .line 362
    .line 363
    .line 364
    move-result-object v10

    .line 365
    goto :goto_16

    .line 366
    :cond_16
    const/4 v10, 0x0

    .line 367
    :goto_16
    iput-object v10, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 368
    .line 369
    invoke-interface/range {v25 .. v25}, Ljava/util/Collection;->size()I

    .line 370
    .line 371
    .line 372
    move-result v10

    .line 373
    const/4 v11, 0x0

    .line 374
    :goto_17
    if-ge v11, v10, :cond_18

    .line 375
    .line 376
    invoke-interface {v14, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v12

    .line 380
    move-object v13, v12

    .line 381
    check-cast v13, Lm1/Z;

    .line 382
    .line 383
    invoke-static {v13}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v13

    .line 387
    move/from16 v28, v2

    .line 388
    .line 389
    const-string v2, "Supporting"

    .line 390
    .line 391
    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    move-result v2

    .line 395
    if-eqz v2, :cond_17

    .line 396
    .line 397
    goto :goto_18

    .line 398
    :cond_17
    add-int/lit8 v11, v11, 0x1

    .line 399
    .line 400
    move/from16 v2, v28

    .line 401
    .line 402
    goto :goto_17

    .line 403
    :cond_18
    move/from16 v28, v2

    .line 404
    .line 405
    const/4 v12, 0x0

    .line 406
    :goto_18
    check-cast v12, Lm1/Z;

    .line 407
    .line 408
    if-eqz v12, :cond_19

    .line 409
    .line 410
    invoke-static/range {p3 .. p4}, LO1/a;->j(J)I

    .line 411
    .line 412
    .line 413
    move-result v2

    .line 414
    invoke-interface {v12, v2}, Lm1/u;->o(I)I

    .line 415
    .line 416
    .line 417
    move-result v2

    .line 418
    goto :goto_19

    .line 419
    :cond_19
    const/4 v2, 0x0

    .line 420
    :goto_19
    iget-object v10, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 421
    .line 422
    check-cast v10, Lm1/y0;

    .line 423
    .line 424
    if-eqz v10, :cond_1a

    .line 425
    .line 426
    iget v10, v10, Lm1/y0;->b:I

    .line 427
    .line 428
    move/from16 v24, v10

    .line 429
    .line 430
    :goto_1a
    const/4 v10, 0x0

    .line 431
    goto :goto_1b

    .line 432
    :cond_1a
    const/16 v24, 0x0

    .line 433
    .line 434
    goto :goto_1a

    .line 435
    :goto_1b
    add-int/lit8 v11, v24, 0x0

    .line 436
    .line 437
    add-int/2addr v11, v15

    .line 438
    const/16 v20, 0x0

    .line 439
    .line 440
    const/16 v21, 0x0

    .line 441
    .line 442
    const/16 v18, 0x0

    .line 443
    .line 444
    const/16 v19, 0x0

    .line 445
    .line 446
    const/16 v22, 0xb

    .line 447
    .line 448
    move-wide/from16 v16, p3

    .line 449
    .line 450
    move-object v10, v12

    .line 451
    invoke-static/range {v16 .. v22}, LO1/a;->a(JIIIII)J

    .line 452
    .line 453
    .line 454
    move-result-wide v12

    .line 455
    move/from16 v16, v2

    .line 456
    .line 457
    neg-int v2, v11

    .line 458
    sub-int v2, v2, v28

    .line 459
    .line 460
    sub-int v2, v2, v16

    .line 461
    .line 462
    neg-int v8, v8

    .line 463
    invoke-static {v8, v2, v12, v13}, LO1/b;->i(IIJ)J

    .line 464
    .line 465
    .line 466
    move-result-wide v12

    .line 467
    invoke-interface/range {v25 .. v25}, Ljava/util/Collection;->size()I

    .line 468
    .line 469
    .line 470
    move-result v2

    .line 471
    const/4 v8, 0x0

    .line 472
    :goto_1c
    const-string v25, "Collection contains no element matching the predicate."

    .line 473
    .line 474
    if-ge v8, v2, :cond_33

    .line 475
    .line 476
    invoke-interface {v14, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v16

    .line 480
    move/from16 v17, v2

    .line 481
    .line 482
    move-object/from16 v2, v16

    .line 483
    .line 484
    check-cast v2, Lm1/Z;

    .line 485
    .line 486
    move/from16 v16, v8

    .line 487
    .line 488
    invoke-static {v2}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v8

    .line 492
    move-object/from16 v29, v10

    .line 493
    .line 494
    const-string v10, "TextField"

    .line 495
    .line 496
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    move-result v8

    .line 500
    if-eqz v8, :cond_32

    .line 501
    .line 502
    invoke-interface {v2, v12, v13}, Lm1/Z;->z(J)Lm1/y0;

    .line 503
    .line 504
    .line 505
    move-result-object v2

    .line 506
    const/16 v20, 0x0

    .line 507
    .line 508
    const/16 v21, 0x0

    .line 509
    .line 510
    const/16 v18, 0x0

    .line 511
    .line 512
    const/16 v19, 0x0

    .line 513
    .line 514
    const/16 v22, 0xe

    .line 515
    .line 516
    move-wide/from16 v16, v12

    .line 517
    .line 518
    invoke-static/range {v16 .. v22}, LO1/a;->a(JIIIII)J

    .line 519
    .line 520
    .line 521
    move-result-wide v12

    .line 522
    move-object/from16 v16, v14

    .line 523
    .line 524
    check-cast v16, Ljava/util/Collection;

    .line 525
    .line 526
    invoke-interface/range {v16 .. v16}, Ljava/util/Collection;->size()I

    .line 527
    .line 528
    .line 529
    move-result v8

    .line 530
    const/4 v10, 0x0

    .line 531
    :goto_1d
    if-ge v10, v8, :cond_1c

    .line 532
    .line 533
    invoke-interface {v14, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object v17

    .line 537
    move-object/from16 v18, v17

    .line 538
    .line 539
    check-cast v18, Lm1/Z;

    .line 540
    .line 541
    move/from16 v19, v8

    .line 542
    .line 543
    invoke-static/range {v18 .. v18}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    move-result-object v8

    .line 547
    move/from16 v18, v10

    .line 548
    .line 549
    const-string v10, "Hint"

    .line 550
    .line 551
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    move-result v8

    .line 555
    if-eqz v8, :cond_1b

    .line 556
    .line 557
    goto :goto_1e

    .line 558
    :cond_1b
    add-int/lit8 v10, v18, 0x1

    .line 559
    .line 560
    move/from16 v8, v19

    .line 561
    .line 562
    goto :goto_1d

    .line 563
    :cond_1c
    const/16 v17, 0x0

    .line 564
    .line 565
    :goto_1e
    move-object/from16 v8, v17

    .line 566
    .line 567
    check-cast v8, Lm1/Z;

    .line 568
    .line 569
    if-eqz v8, :cond_1d

    .line 570
    .line 571
    invoke-interface {v8, v12, v13}, Lm1/Z;->z(J)Lm1/y0;

    .line 572
    .line 573
    .line 574
    move-result-object v8

    .line 575
    goto :goto_1f

    .line 576
    :cond_1d
    const/4 v8, 0x0

    .line 577
    :goto_1f
    iget v10, v2, Lm1/y0;->b:I

    .line 578
    .line 579
    if-eqz v8, :cond_1e

    .line 580
    .line 581
    iget v12, v8, Lm1/y0;->b:I

    .line 582
    .line 583
    goto :goto_20

    .line 584
    :cond_1e
    const/4 v12, 0x0

    .line 585
    :goto_20
    invoke-static {v10, v12}, Ljava/lang/Math;->max(II)I

    .line 586
    .line 587
    .line 588
    move-result v10

    .line 589
    add-int/2addr v10, v11

    .line 590
    add-int v10, v10, v28

    .line 591
    .line 592
    invoke-static {v1, v10}, Ljava/lang/Math;->max(II)I

    .line 593
    .line 594
    .line 595
    move-result v1

    .line 596
    if-eqz v4, :cond_1f

    .line 597
    .line 598
    iget v12, v4, Lm1/y0;->a:I

    .line 599
    .line 600
    goto :goto_21

    .line 601
    :cond_1f
    const/4 v12, 0x0

    .line 602
    :goto_21
    if-eqz v0, :cond_20

    .line 603
    .line 604
    iget v10, v0, Lm1/y0;->a:I

    .line 605
    .line 606
    goto :goto_22

    .line 607
    :cond_20
    const/4 v10, 0x0

    .line 608
    :goto_22
    if-eqz v7, :cond_21

    .line 609
    .line 610
    iget v11, v7, Lm1/y0;->a:I

    .line 611
    .line 612
    goto :goto_23

    .line 613
    :cond_21
    const/4 v11, 0x0

    .line 614
    :goto_23
    if-eqz v3, :cond_22

    .line 615
    .line 616
    iget v13, v3, Lm1/y0;->a:I

    .line 617
    .line 618
    :goto_24
    move/from16 v17, v10

    .line 619
    .line 620
    goto :goto_25

    .line 621
    :cond_22
    const/4 v13, 0x0

    .line 622
    goto :goto_24

    .line 623
    :goto_25
    iget v10, v2, Lm1/y0;->a:I

    .line 624
    .line 625
    move/from16 v18, v10

    .line 626
    .line 627
    iget-object v10, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 628
    .line 629
    check-cast v10, Lm1/y0;

    .line 630
    .line 631
    if-eqz v10, :cond_23

    .line 632
    .line 633
    iget v10, v10, Lm1/y0;->a:I

    .line 634
    .line 635
    goto :goto_26

    .line 636
    :cond_23
    const/4 v10, 0x0

    .line 637
    :goto_26
    move/from16 v19, v11

    .line 638
    .line 639
    if-eqz v8, :cond_24

    .line 640
    .line 641
    iget v11, v8, Lm1/y0;->a:I

    .line 642
    .line 643
    goto :goto_27

    .line 644
    :cond_24
    const/4 v11, 0x0

    .line 645
    :goto_27
    add-int v13, v19, v13

    .line 646
    .line 647
    move/from16 v19, v11

    .line 648
    .line 649
    add-int v11, v18, v13

    .line 650
    .line 651
    add-int v13, v19, v13

    .line 652
    .line 653
    invoke-static {v13, v10}, Ljava/lang/Math;->max(II)I

    .line 654
    .line 655
    .line 656
    move-result v10

    .line 657
    invoke-static {v11, v10}, Ljava/lang/Math;->max(II)I

    .line 658
    .line 659
    .line 660
    move-result v10

    .line 661
    add-int/2addr v10, v12

    .line 662
    add-int v10, v10, v17

    .line 663
    .line 664
    move-wide/from16 v11, p3

    .line 665
    .line 666
    invoke-static {v10, v11, v12}, LO1/b;->g(IJ)I

    .line 667
    .line 668
    .line 669
    move-result v33

    .line 670
    neg-int v1, v1

    .line 671
    const/4 v10, 0x1

    .line 672
    const/4 v13, 0x0

    .line 673
    invoke-static {v13, v1, v5, v6, v10}, LO1/b;->j(IIJI)J

    .line 674
    .line 675
    .line 676
    move-result-wide v30

    .line 677
    const/16 v34, 0x0

    .line 678
    .line 679
    const/16 v35, 0x0

    .line 680
    .line 681
    const/16 v32, 0x0

    .line 682
    .line 683
    const/16 v36, 0x9

    .line 684
    .line 685
    invoke-static/range {v30 .. v36}, LO1/a;->a(JIIIII)J

    .line 686
    .line 687
    .line 688
    move-result-wide v5

    .line 689
    if-eqz v29, :cond_25

    .line 690
    .line 691
    move-object/from16 v10, v29

    .line 692
    .line 693
    invoke-interface {v10, v5, v6}, Lm1/Z;->z(J)Lm1/y0;

    .line 694
    .line 695
    .line 696
    move-result-object v1

    .line 697
    goto :goto_28

    .line 698
    :cond_25
    const/4 v1, 0x0

    .line 699
    :goto_28
    if-eqz v1, :cond_26

    .line 700
    .line 701
    iget v5, v1, Lm1/y0;->b:I

    .line 702
    .line 703
    move/from16 v17, v5

    .line 704
    .line 705
    :goto_29
    move-object v5, v2

    .line 706
    goto :goto_2a

    .line 707
    :cond_26
    move/from16 v17, v13

    .line 708
    .line 709
    goto :goto_29

    .line 710
    :goto_2a
    iget v2, v5, Lm1/y0;->b:I

    .line 711
    .line 712
    iget-object v6, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 713
    .line 714
    check-cast v6, Lm1/y0;

    .line 715
    .line 716
    if-eqz v6, :cond_27

    .line 717
    .line 718
    iget v6, v6, Lm1/y0;->b:I

    .line 719
    .line 720
    goto :goto_2b

    .line 721
    :cond_27
    move v6, v13

    .line 722
    :goto_2b
    if-eqz v4, :cond_28

    .line 723
    .line 724
    iget v10, v4, Lm1/y0;->b:I

    .line 725
    .line 726
    move/from16 v37, v10

    .line 727
    .line 728
    move-object v10, v4

    .line 729
    move/from16 v4, v37

    .line 730
    .line 731
    goto :goto_2c

    .line 732
    :cond_28
    move-object v10, v4

    .line 733
    move v4, v13

    .line 734
    :goto_2c
    if-eqz v0, :cond_29

    .line 735
    .line 736
    iget v13, v0, Lm1/y0;->b:I

    .line 737
    .line 738
    move/from16 v37, v13

    .line 739
    .line 740
    move-object v13, v5

    .line 741
    move/from16 v5, v37

    .line 742
    .line 743
    goto :goto_2d

    .line 744
    :cond_29
    move-object v13, v5

    .line 745
    const/4 v5, 0x0

    .line 746
    :goto_2d
    move-object/from16 v18, v0

    .line 747
    .line 748
    if-eqz v7, :cond_2a

    .line 749
    .line 750
    iget v0, v7, Lm1/y0;->b:I

    .line 751
    .line 752
    move/from16 v37, v6

    .line 753
    .line 754
    move v6, v0

    .line 755
    move/from16 v0, v37

    .line 756
    .line 757
    goto :goto_2e

    .line 758
    :cond_2a
    move v0, v6

    .line 759
    const/4 v6, 0x0

    .line 760
    :goto_2e
    move/from16 v19, v0

    .line 761
    .line 762
    if-eqz v3, :cond_2b

    .line 763
    .line 764
    iget v0, v3, Lm1/y0;->b:I

    .line 765
    .line 766
    move-object/from16 v23, v7

    .line 767
    .line 768
    move v7, v0

    .line 769
    goto :goto_2f

    .line 770
    :cond_2b
    move-object/from16 v23, v7

    .line 771
    .line 772
    const/4 v7, 0x0

    .line 773
    :goto_2f
    if-eqz v8, :cond_2c

    .line 774
    .line 775
    iget v0, v8, Lm1/y0;->b:I

    .line 776
    .line 777
    move-object/from16 v37, v8

    .line 778
    .line 779
    move v8, v0

    .line 780
    move-object/from16 v0, v37

    .line 781
    .line 782
    goto :goto_30

    .line 783
    :cond_2c
    move-object v0, v8

    .line 784
    const/4 v8, 0x0

    .line 785
    :goto_30
    if-eqz v1, :cond_2d

    .line 786
    .line 787
    move-object/from16 v20, v0

    .line 788
    .line 789
    iget v0, v1, Lm1/y0;->b:I

    .line 790
    .line 791
    move-object/from16 v21, v9

    .line 792
    .line 793
    move-object/from16 v26, v20

    .line 794
    .line 795
    move v9, v0

    .line 796
    move-object/from16 v22, v13

    .line 797
    .line 798
    move-object/from16 v28, v16

    .line 799
    .line 800
    move/from16 v13, v27

    .line 801
    .line 802
    const/16 v24, 0x0

    .line 803
    .line 804
    move-object/from16 v16, v1

    .line 805
    .line 806
    move-object/from16 v20, v3

    .line 807
    .line 808
    move/from16 v27, v15

    .line 809
    .line 810
    move/from16 v3, v19

    .line 811
    .line 812
    move-object/from16 v19, v23

    .line 813
    .line 814
    move/from16 v15, v33

    .line 815
    .line 816
    move-object/from16 v0, p0

    .line 817
    .line 818
    move-object/from16 v1, p1

    .line 819
    .line 820
    move-object/from16 v23, v18

    .line 821
    .line 822
    :goto_31
    move-object/from16 v18, v10

    .line 823
    .line 824
    move-wide v10, v11

    .line 825
    const/4 v12, 0x0

    .line 826
    goto :goto_32

    .line 827
    :cond_2d
    move-object/from16 v26, v0

    .line 828
    .line 829
    move-object/from16 v21, v9

    .line 830
    .line 831
    const/4 v9, 0x0

    .line 832
    move-object/from16 v20, v3

    .line 833
    .line 834
    move-object/from16 v22, v13

    .line 835
    .line 836
    move-object/from16 v28, v16

    .line 837
    .line 838
    move/from16 v3, v19

    .line 839
    .line 840
    move-object/from16 v19, v23

    .line 841
    .line 842
    move/from16 v13, v27

    .line 843
    .line 844
    const/16 v24, 0x0

    .line 845
    .line 846
    move-object/from16 v0, p0

    .line 847
    .line 848
    move-object/from16 v16, v1

    .line 849
    .line 850
    move/from16 v27, v15

    .line 851
    .line 852
    move-object/from16 v23, v18

    .line 853
    .line 854
    move/from16 v15, v33

    .line 855
    .line 856
    move-object/from16 v1, p1

    .line 857
    .line 858
    goto :goto_31

    .line 859
    :goto_32
    invoke-virtual/range {v0 .. v13}, Lw0/O5;->a(Lm1/v;IIIIIIIIJZF)I

    .line 860
    .line 861
    .line 862
    move-result v8

    .line 863
    sub-int v0, v8, v17

    .line 864
    .line 865
    add-int/lit8 v4, v0, 0x0

    .line 866
    .line 867
    invoke-interface/range {v28 .. v28}, Ljava/util/Collection;->size()I

    .line 868
    .line 869
    .line 870
    move-result v0

    .line 871
    move/from16 v7, v24

    .line 872
    .line 873
    :goto_33
    if-ge v7, v0, :cond_31

    .line 874
    .line 875
    invoke-interface {v14, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 876
    .line 877
    .line 878
    move-result-object v1

    .line 879
    check-cast v1, Lm1/Z;

    .line 880
    .line 881
    invoke-static {v1}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 882
    .line 883
    .line 884
    move-result-object v2

    .line 885
    const-string v3, "Container"

    .line 886
    .line 887
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 888
    .line 889
    .line 890
    move-result v2

    .line 891
    if-eqz v2, :cond_30

    .line 892
    .line 893
    const v0, 0x7fffffff

    .line 894
    .line 895
    .line 896
    if-eq v15, v0, :cond_2e

    .line 897
    .line 898
    move v7, v15

    .line 899
    goto :goto_34

    .line 900
    :cond_2e
    move/from16 v7, v24

    .line 901
    .line 902
    :goto_34
    if-eq v4, v0, :cond_2f

    .line 903
    .line 904
    move v0, v4

    .line 905
    goto :goto_35

    .line 906
    :cond_2f
    move/from16 v0, v24

    .line 907
    .line 908
    :goto_35
    invoke-static {v7, v15, v0, v4}, LO1/b;->a(IIII)J

    .line 909
    .line 910
    .line 911
    move-result-wide v2

    .line 912
    invoke-interface {v1, v2, v3}, Lm1/Z;->z(J)Lm1/y0;

    .line 913
    .line 914
    .line 915
    move-result-object v0

    .line 916
    move/from16 v33, v15

    .line 917
    .line 918
    move-object v15, v0

    .line 919
    new-instance v0, Lw0/M5;

    .line 920
    .line 921
    move-object/from16 v3, p0

    .line 922
    .line 923
    move-object/from16 v6, p1

    .line 924
    .line 925
    move v2, v12

    .line 926
    move/from16 v17, v13

    .line 927
    .line 928
    move-object/from16 v11, v18

    .line 929
    .line 930
    move-object/from16 v13, v19

    .line 931
    .line 932
    move-object/from16 v14, v20

    .line 933
    .line 934
    move-object/from16 v1, v21

    .line 935
    .line 936
    move-object/from16 v9, v22

    .line 937
    .line 938
    move-object/from16 v12, v23

    .line 939
    .line 940
    move-object/from16 v10, v26

    .line 941
    .line 942
    move/from16 v5, v27

    .line 943
    .line 944
    move/from16 v7, v33

    .line 945
    .line 946
    invoke-direct/range {v0 .. v17}, Lw0/M5;-><init>(Lkotlin/jvm/internal/F;ZLw0/O5;IILm1/d0;IILm1/y0;Lm1/y0;Lm1/y0;Lm1/y0;Lm1/y0;Lm1/y0;Lm1/y0;Lm1/y0;F)V

    .line 947
    .line 948
    .line 949
    move-object v2, v6

    .line 950
    move v15, v7

    .line 951
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 952
    .line 953
    invoke-interface {v2, v15, v8, v1, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 954
    .line 955
    .line 956
    move-result-object v0

    .line 957
    return-object v0

    .line 958
    :cond_30
    move-object/from16 v2, p1

    .line 959
    .line 960
    move v3, v12

    .line 961
    move-object/from16 v5, v22

    .line 962
    .line 963
    move-object/from16 v12, v23

    .line 964
    .line 965
    add-int/lit8 v7, v7, 0x1

    .line 966
    .line 967
    move v12, v3

    .line 968
    goto :goto_33

    .line 969
    :cond_31
    invoke-static/range {v25 .. v25}, LQ1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 970
    .line 971
    .line 972
    new-instance v0, Lai/h;

    .line 973
    .line 974
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 975
    .line 976
    .line 977
    throw v0

    .line 978
    :cond_32
    move-object/from16 v2, p1

    .line 979
    .line 980
    move-object/from16 v20, v3

    .line 981
    .line 982
    move-object/from16 v18, v4

    .line 983
    .line 984
    move-object/from16 v19, v7

    .line 985
    .line 986
    move-object/from16 v21, v9

    .line 987
    .line 988
    move-wide v7, v12

    .line 989
    move/from16 v13, v27

    .line 990
    .line 991
    move-object/from16 v10, v29

    .line 992
    .line 993
    const/4 v3, 0x0

    .line 994
    const/16 v24, 0x0

    .line 995
    .line 996
    move-object v12, v0

    .line 997
    move/from16 v27, v15

    .line 998
    .line 999
    add-int/lit8 v0, v16, 0x1

    .line 1000
    .line 1001
    move/from16 v2, v17

    .line 1002
    .line 1003
    move-object/from16 v3, v20

    .line 1004
    .line 1005
    move/from16 v27, v13

    .line 1006
    .line 1007
    move-wide/from16 v37, v7

    .line 1008
    .line 1009
    move v8, v0

    .line 1010
    move-object v0, v12

    .line 1011
    move-object/from16 v7, v19

    .line 1012
    .line 1013
    move-wide/from16 v12, v37

    .line 1014
    .line 1015
    goto/16 :goto_1c

    .line 1016
    .line 1017
    :cond_33
    invoke-static/range {v25 .. v25}, LQ1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 1018
    .line 1019
    .line 1020
    new-instance v0, Lai/h;

    .line 1021
    .line 1022
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1023
    .line 1024
    .line 1025
    throw v0
.end method

.method public final j(Lm1/v;Ljava/util/List;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    new-instance v0, Lw0/N5;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, p3, v0}, Lw0/O5;->b(Lm1/v;Ljava/util/List;ILoi/p;)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public final k(Lm1/v;Ljava/util/List;I)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    new-instance v0, Lcb/U;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lcb/U;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3, v0}, Lw0/O5;->b(Lm1/v;Ljava/util/List;ILoi/p;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final l(Lm1/v;Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    new-instance p0, Lj3/l;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lj3/l;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p3, p2, p0}, Lw0/O5;->c(ILjava/util/List;Loi/p;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
