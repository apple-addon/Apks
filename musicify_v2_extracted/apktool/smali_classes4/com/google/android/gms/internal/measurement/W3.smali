.class public final Lcom/google/android/gms/internal/measurement/W3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/f4;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/android/gms/internal/measurement/f4<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final k:[I

.field public static final l:Lsun/misc/Unsafe;


# instance fields
.field public final a:[I

.field public final b:[Ljava/lang/Object;

.field public final c:I

.field public final d:I

.field public final e:Lcom/google/android/gms/internal/measurement/T3;

.field public final f:Z

.field public final g:[I

.field public final h:I

.field public final i:I

.field public final j:Lcom/google/android/gms/internal/measurement/k3;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lcom/google/android/gms/internal/measurement/W3;->k:[I

    .line 5
    .line 6
    invoke-static {}, Lcom/google/android/gms/internal/measurement/q4;->e()Lsun/misc/Unsafe;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>([I[Ljava/lang/Object;IILcom/google/android/gms/internal/measurement/T3;[IIILcom/google/android/gms/internal/measurement/k3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/measurement/W3;->b:[Ljava/lang/Object;

    .line 7
    .line 8
    iput p3, p0, Lcom/google/android/gms/internal/measurement/W3;->c:I

    .line 9
    .line 10
    iput p4, p0, Lcom/google/android/gms/internal/measurement/W3;->d:I

    .line 11
    .line 12
    instance-of p1, p5, Lcom/google/android/gms/internal/measurement/t3;

    .line 13
    .line 14
    if-eqz p9, :cond_0

    .line 15
    .line 16
    instance-of p1, p5, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    iput-boolean p1, p0, Lcom/google/android/gms/internal/measurement/W3;->f:Z

    .line 24
    .line 25
    iput-object p6, p0, Lcom/google/android/gms/internal/measurement/W3;->g:[I

    .line 26
    .line 27
    iput p7, p0, Lcom/google/android/gms/internal/measurement/W3;->h:I

    .line 28
    .line 29
    iput p8, p0, Lcom/google/android/gms/internal/measurement/W3;->i:I

    .line 30
    .line 31
    iput-object p9, p0, Lcom/google/android/gms/internal/measurement/W3;->j:Lcom/google/android/gms/internal/measurement/k3;

    .line 32
    .line 33
    iput-object p5, p0, Lcom/google/android/gms/internal/measurement/W3;->e:Lcom/google/android/gms/internal/measurement/T3;

    .line 34
    .line 35
    return-void
.end method

.method public static B(JLjava/lang/Object;)J
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Long;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method public static F(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p0, Lcom/google/android/gms/internal/measurement/t3;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p0, Lcom/google/android/gms/internal/measurement/t3;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t3;->s()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public static l(Lcom/google/android/gms/internal/measurement/S3;Lcom/google/android/gms/internal/measurement/k3;)Lcom/google/android/gms/internal/measurement/W3;
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    instance-of v1, v0, Lcom/google/android/gms/internal/measurement/e4;

    .line 4
    .line 5
    if-eqz v1, :cond_36

    .line 6
    .line 7
    check-cast v0, Lcom/google/android/gms/internal/measurement/e4;

    .line 8
    .line 9
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/e4;->b:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const v6, 0xd800

    .line 21
    .line 22
    .line 23
    if-lt v4, v6, :cond_0

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    :goto_0
    add-int/lit8 v7, v4, 0x1

    .line 27
    .line 28
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-lt v4, v6, :cond_1

    .line 33
    .line 34
    move v4, v7

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v7, 0x1

    .line 37
    :cond_1
    add-int/lit8 v4, v7, 0x1

    .line 38
    .line 39
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-lt v7, v6, :cond_3

    .line 44
    .line 45
    and-int/lit16 v7, v7, 0x1fff

    .line 46
    .line 47
    const/16 v9, 0xd

    .line 48
    .line 49
    :goto_1
    add-int/lit8 v10, v4, 0x1

    .line 50
    .line 51
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-lt v4, v6, :cond_2

    .line 56
    .line 57
    and-int/lit16 v4, v4, 0x1fff

    .line 58
    .line 59
    shl-int/2addr v4, v9

    .line 60
    or-int/2addr v7, v4

    .line 61
    add-int/lit8 v9, v9, 0xd

    .line 62
    .line 63
    move v4, v10

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    shl-int/2addr v4, v9

    .line 66
    or-int/2addr v7, v4

    .line 67
    move v4, v10

    .line 68
    :cond_3
    if-nez v7, :cond_4

    .line 69
    .line 70
    sget-object v7, Lcom/google/android/gms/internal/measurement/W3;->k:[I

    .line 71
    .line 72
    move v9, v3

    .line 73
    move v10, v9

    .line 74
    move v11, v10

    .line 75
    move v12, v11

    .line 76
    move v13, v12

    .line 77
    move/from16 v16, v13

    .line 78
    .line 79
    move-object v15, v7

    .line 80
    move/from16 v7, v16

    .line 81
    .line 82
    goto/16 :goto_a

    .line 83
    .line 84
    :cond_4
    add-int/lit8 v7, v4, 0x1

    .line 85
    .line 86
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-lt v4, v6, :cond_6

    .line 91
    .line 92
    and-int/lit16 v4, v4, 0x1fff

    .line 93
    .line 94
    const/16 v9, 0xd

    .line 95
    .line 96
    :goto_2
    add-int/lit8 v10, v7, 0x1

    .line 97
    .line 98
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    if-lt v7, v6, :cond_5

    .line 103
    .line 104
    and-int/lit16 v7, v7, 0x1fff

    .line 105
    .line 106
    shl-int/2addr v7, v9

    .line 107
    or-int/2addr v4, v7

    .line 108
    add-int/lit8 v9, v9, 0xd

    .line 109
    .line 110
    move v7, v10

    .line 111
    goto :goto_2

    .line 112
    :cond_5
    shl-int/2addr v7, v9

    .line 113
    or-int/2addr v4, v7

    .line 114
    move v7, v10

    .line 115
    :cond_6
    add-int/lit8 v9, v7, 0x1

    .line 116
    .line 117
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-lt v7, v6, :cond_8

    .line 122
    .line 123
    and-int/lit16 v7, v7, 0x1fff

    .line 124
    .line 125
    const/16 v10, 0xd

    .line 126
    .line 127
    :goto_3
    add-int/lit8 v11, v9, 0x1

    .line 128
    .line 129
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    if-lt v9, v6, :cond_7

    .line 134
    .line 135
    and-int/lit16 v9, v9, 0x1fff

    .line 136
    .line 137
    shl-int/2addr v9, v10

    .line 138
    or-int/2addr v7, v9

    .line 139
    add-int/lit8 v10, v10, 0xd

    .line 140
    .line 141
    move v9, v11

    .line 142
    goto :goto_3

    .line 143
    :cond_7
    shl-int/2addr v9, v10

    .line 144
    or-int/2addr v7, v9

    .line 145
    move v9, v11

    .line 146
    :cond_8
    add-int/lit8 v10, v9, 0x1

    .line 147
    .line 148
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 149
    .line 150
    .line 151
    move-result v9

    .line 152
    if-lt v9, v6, :cond_a

    .line 153
    .line 154
    and-int/lit16 v9, v9, 0x1fff

    .line 155
    .line 156
    const/16 v11, 0xd

    .line 157
    .line 158
    :goto_4
    add-int/lit8 v12, v10, 0x1

    .line 159
    .line 160
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 161
    .line 162
    .line 163
    move-result v10

    .line 164
    if-lt v10, v6, :cond_9

    .line 165
    .line 166
    and-int/lit16 v10, v10, 0x1fff

    .line 167
    .line 168
    shl-int/2addr v10, v11

    .line 169
    or-int/2addr v9, v10

    .line 170
    add-int/lit8 v11, v11, 0xd

    .line 171
    .line 172
    move v10, v12

    .line 173
    goto :goto_4

    .line 174
    :cond_9
    shl-int/2addr v10, v11

    .line 175
    or-int/2addr v9, v10

    .line 176
    move v10, v12

    .line 177
    :cond_a
    add-int/lit8 v11, v10, 0x1

    .line 178
    .line 179
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 180
    .line 181
    .line 182
    move-result v10

    .line 183
    if-lt v10, v6, :cond_c

    .line 184
    .line 185
    and-int/lit16 v10, v10, 0x1fff

    .line 186
    .line 187
    const/16 v12, 0xd

    .line 188
    .line 189
    :goto_5
    add-int/lit8 v13, v11, 0x1

    .line 190
    .line 191
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    .line 192
    .line 193
    .line 194
    move-result v11

    .line 195
    if-lt v11, v6, :cond_b

    .line 196
    .line 197
    and-int/lit16 v11, v11, 0x1fff

    .line 198
    .line 199
    shl-int/2addr v11, v12

    .line 200
    or-int/2addr v10, v11

    .line 201
    add-int/lit8 v12, v12, 0xd

    .line 202
    .line 203
    move v11, v13

    .line 204
    goto :goto_5

    .line 205
    :cond_b
    shl-int/2addr v11, v12

    .line 206
    or-int/2addr v10, v11

    .line 207
    move v11, v13

    .line 208
    :cond_c
    add-int/lit8 v12, v11, 0x1

    .line 209
    .line 210
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    .line 211
    .line 212
    .line 213
    move-result v11

    .line 214
    if-lt v11, v6, :cond_e

    .line 215
    .line 216
    and-int/lit16 v11, v11, 0x1fff

    .line 217
    .line 218
    const/16 v13, 0xd

    .line 219
    .line 220
    :goto_6
    add-int/lit8 v14, v12, 0x1

    .line 221
    .line 222
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    .line 223
    .line 224
    .line 225
    move-result v12

    .line 226
    if-lt v12, v6, :cond_d

    .line 227
    .line 228
    and-int/lit16 v12, v12, 0x1fff

    .line 229
    .line 230
    shl-int/2addr v12, v13

    .line 231
    or-int/2addr v11, v12

    .line 232
    add-int/lit8 v13, v13, 0xd

    .line 233
    .line 234
    move v12, v14

    .line 235
    goto :goto_6

    .line 236
    :cond_d
    shl-int/2addr v12, v13

    .line 237
    or-int/2addr v11, v12

    .line 238
    move v12, v14

    .line 239
    :cond_e
    add-int/lit8 v13, v12, 0x1

    .line 240
    .line 241
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    .line 242
    .line 243
    .line 244
    move-result v12

    .line 245
    if-lt v12, v6, :cond_10

    .line 246
    .line 247
    and-int/lit16 v12, v12, 0x1fff

    .line 248
    .line 249
    const/16 v14, 0xd

    .line 250
    .line 251
    :goto_7
    add-int/lit8 v15, v13, 0x1

    .line 252
    .line 253
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    .line 254
    .line 255
    .line 256
    move-result v13

    .line 257
    if-lt v13, v6, :cond_f

    .line 258
    .line 259
    and-int/lit16 v13, v13, 0x1fff

    .line 260
    .line 261
    shl-int/2addr v13, v14

    .line 262
    or-int/2addr v12, v13

    .line 263
    add-int/lit8 v14, v14, 0xd

    .line 264
    .line 265
    move v13, v15

    .line 266
    goto :goto_7

    .line 267
    :cond_f
    shl-int/2addr v13, v14

    .line 268
    or-int/2addr v12, v13

    .line 269
    move v13, v15

    .line 270
    :cond_10
    add-int/lit8 v14, v13, 0x1

    .line 271
    .line 272
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    .line 273
    .line 274
    .line 275
    move-result v13

    .line 276
    if-lt v13, v6, :cond_12

    .line 277
    .line 278
    and-int/lit16 v13, v13, 0x1fff

    .line 279
    .line 280
    const/16 v15, 0xd

    .line 281
    .line 282
    :goto_8
    add-int/lit8 v16, v14, 0x1

    .line 283
    .line 284
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    .line 285
    .line 286
    .line 287
    move-result v14

    .line 288
    if-lt v14, v6, :cond_11

    .line 289
    .line 290
    and-int/lit16 v14, v14, 0x1fff

    .line 291
    .line 292
    shl-int/2addr v14, v15

    .line 293
    or-int/2addr v13, v14

    .line 294
    add-int/lit8 v15, v15, 0xd

    .line 295
    .line 296
    move/from16 v14, v16

    .line 297
    .line 298
    goto :goto_8

    .line 299
    :cond_11
    shl-int/2addr v14, v15

    .line 300
    or-int/2addr v13, v14

    .line 301
    move/from16 v14, v16

    .line 302
    .line 303
    :cond_12
    add-int/lit8 v15, v14, 0x1

    .line 304
    .line 305
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    .line 306
    .line 307
    .line 308
    move-result v14

    .line 309
    if-lt v14, v6, :cond_14

    .line 310
    .line 311
    and-int/lit16 v14, v14, 0x1fff

    .line 312
    .line 313
    const/16 v16, 0xd

    .line 314
    .line 315
    :goto_9
    add-int/lit8 v17, v15, 0x1

    .line 316
    .line 317
    invoke-virtual {v1, v15}, Ljava/lang/String;->charAt(I)C

    .line 318
    .line 319
    .line 320
    move-result v15

    .line 321
    if-lt v15, v6, :cond_13

    .line 322
    .line 323
    and-int/lit16 v15, v15, 0x1fff

    .line 324
    .line 325
    shl-int v15, v15, v16

    .line 326
    .line 327
    or-int/2addr v14, v15

    .line 328
    add-int/lit8 v16, v16, 0xd

    .line 329
    .line 330
    move/from16 v15, v17

    .line 331
    .line 332
    goto :goto_9

    .line 333
    :cond_13
    shl-int v15, v15, v16

    .line 334
    .line 335
    or-int/2addr v14, v15

    .line 336
    move/from16 v15, v17

    .line 337
    .line 338
    :cond_14
    add-int v16, v14, v12

    .line 339
    .line 340
    add-int v13, v16, v13

    .line 341
    .line 342
    new-array v13, v13, [I

    .line 343
    .line 344
    shl-int/lit8 v16, v4, 0x1

    .line 345
    .line 346
    add-int v16, v16, v7

    .line 347
    .line 348
    move v7, v12

    .line 349
    move v12, v9

    .line 350
    move v9, v7

    .line 351
    move v7, v4

    .line 352
    move v4, v15

    .line 353
    move-object v15, v13

    .line 354
    move v13, v10

    .line 355
    move/from16 v10, v16

    .line 356
    .line 357
    move/from16 v16, v14

    .line 358
    .line 359
    :goto_a
    sget-object v14, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 360
    .line 361
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/e4;->a:Lcom/google/android/gms/internal/measurement/T3;

    .line 362
    .line 363
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    const/16 v17, 0x1

    .line 368
    .line 369
    mul-int/lit8 v5, v11, 0x3

    .line 370
    .line 371
    new-array v5, v5, [I

    .line 372
    .line 373
    shl-int/lit8 v11, v11, 0x1

    .line 374
    .line 375
    new-array v11, v11, [Ljava/lang/Object;

    .line 376
    .line 377
    add-int v9, v16, v9

    .line 378
    .line 379
    move/from16 v21, v9

    .line 380
    .line 381
    move/from16 v20, v16

    .line 382
    .line 383
    const/16 v18, 0x0

    .line 384
    .line 385
    const/16 v19, 0x0

    .line 386
    .line 387
    :goto_b
    if-ge v4, v2, :cond_35

    .line 388
    .line 389
    add-int/lit8 v22, v4, 0x1

    .line 390
    .line 391
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 392
    .line 393
    .line 394
    move-result v4

    .line 395
    if-lt v4, v6, :cond_16

    .line 396
    .line 397
    and-int/lit16 v4, v4, 0x1fff

    .line 398
    .line 399
    move/from16 v8, v22

    .line 400
    .line 401
    const/16 v22, 0xd

    .line 402
    .line 403
    :goto_c
    add-int/lit8 v23, v8, 0x1

    .line 404
    .line 405
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 406
    .line 407
    .line 408
    move-result v8

    .line 409
    if-lt v8, v6, :cond_15

    .line 410
    .line 411
    and-int/lit16 v8, v8, 0x1fff

    .line 412
    .line 413
    shl-int v8, v8, v22

    .line 414
    .line 415
    or-int/2addr v4, v8

    .line 416
    add-int/lit8 v22, v22, 0xd

    .line 417
    .line 418
    move/from16 v8, v23

    .line 419
    .line 420
    goto :goto_c

    .line 421
    :cond_15
    shl-int v8, v8, v22

    .line 422
    .line 423
    or-int/2addr v4, v8

    .line 424
    move/from16 v8, v23

    .line 425
    .line 426
    goto :goto_d

    .line 427
    :cond_16
    move/from16 v8, v22

    .line 428
    .line 429
    :goto_d
    add-int/lit8 v22, v8, 0x1

    .line 430
    .line 431
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 432
    .line 433
    .line 434
    move-result v8

    .line 435
    if-lt v8, v6, :cond_18

    .line 436
    .line 437
    and-int/lit16 v8, v8, 0x1fff

    .line 438
    .line 439
    move/from16 v6, v22

    .line 440
    .line 441
    const/16 v22, 0xd

    .line 442
    .line 443
    :goto_e
    add-int/lit8 v24, v6, 0x1

    .line 444
    .line 445
    invoke-virtual {v1, v6}, Ljava/lang/String;->charAt(I)C

    .line 446
    .line 447
    .line 448
    move-result v6

    .line 449
    move/from16 v25, v2

    .line 450
    .line 451
    const v2, 0xd800

    .line 452
    .line 453
    .line 454
    if-lt v6, v2, :cond_17

    .line 455
    .line 456
    and-int/lit16 v2, v6, 0x1fff

    .line 457
    .line 458
    shl-int v2, v2, v22

    .line 459
    .line 460
    or-int/2addr v8, v2

    .line 461
    add-int/lit8 v22, v22, 0xd

    .line 462
    .line 463
    move/from16 v6, v24

    .line 464
    .line 465
    move/from16 v2, v25

    .line 466
    .line 467
    goto :goto_e

    .line 468
    :cond_17
    shl-int v2, v6, v22

    .line 469
    .line 470
    or-int/2addr v8, v2

    .line 471
    move/from16 v2, v24

    .line 472
    .line 473
    goto :goto_f

    .line 474
    :cond_18
    move/from16 v25, v2

    .line 475
    .line 476
    move/from16 v2, v22

    .line 477
    .line 478
    :goto_f
    and-int/lit16 v6, v8, 0xff

    .line 479
    .line 480
    move/from16 v22, v4

    .line 481
    .line 482
    and-int/lit16 v4, v8, 0x400

    .line 483
    .line 484
    if-eqz v4, :cond_19

    .line 485
    .line 486
    add-int/lit8 v4, v19, 0x1

    .line 487
    .line 488
    aput v18, v15, v19

    .line 489
    .line 490
    move/from16 v19, v4

    .line 491
    .line 492
    :cond_19
    iget-object v4, v0, Lcom/google/android/gms/internal/measurement/e4;->c:[Ljava/lang/Object;

    .line 493
    .line 494
    move-object/from16 v24, v4

    .line 495
    .line 496
    const/16 v4, 0x33

    .line 497
    .line 498
    if-lt v6, v4, :cond_22

    .line 499
    .line 500
    add-int/lit8 v4, v2, 0x1

    .line 501
    .line 502
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    .line 503
    .line 504
    .line 505
    move-result v2

    .line 506
    move/from16 v26, v4

    .line 507
    .line 508
    const v4, 0xd800

    .line 509
    .line 510
    .line 511
    if-lt v2, v4, :cond_1b

    .line 512
    .line 513
    and-int/lit16 v2, v2, 0x1fff

    .line 514
    .line 515
    move/from16 v4, v26

    .line 516
    .line 517
    const/16 v26, 0xd

    .line 518
    .line 519
    :goto_10
    add-int/lit8 v29, v4, 0x1

    .line 520
    .line 521
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 522
    .line 523
    .line 524
    move-result v4

    .line 525
    move/from16 v30, v2

    .line 526
    .line 527
    const v2, 0xd800

    .line 528
    .line 529
    .line 530
    if-lt v4, v2, :cond_1a

    .line 531
    .line 532
    and-int/lit16 v2, v4, 0x1fff

    .line 533
    .line 534
    shl-int v2, v2, v26

    .line 535
    .line 536
    or-int v2, v30, v2

    .line 537
    .line 538
    add-int/lit8 v26, v26, 0xd

    .line 539
    .line 540
    move/from16 v4, v29

    .line 541
    .line 542
    goto :goto_10

    .line 543
    :cond_1a
    shl-int v2, v4, v26

    .line 544
    .line 545
    or-int v2, v30, v2

    .line 546
    .line 547
    move/from16 v4, v29

    .line 548
    .line 549
    goto :goto_11

    .line 550
    :cond_1b
    move/from16 v4, v26

    .line 551
    .line 552
    :goto_11
    move/from16 v26, v2

    .line 553
    .line 554
    add-int/lit8 v2, v6, -0x33

    .line 555
    .line 556
    move/from16 v29, v4

    .line 557
    .line 558
    const/16 v4, 0x9

    .line 559
    .line 560
    if-eq v2, v4, :cond_1e

    .line 561
    .line 562
    const/16 v4, 0x11

    .line 563
    .line 564
    if-ne v2, v4, :cond_1c

    .line 565
    .line 566
    goto :goto_13

    .line 567
    :cond_1c
    const/16 v4, 0xc

    .line 568
    .line 569
    if-ne v2, v4, :cond_1f

    .line 570
    .line 571
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/e4;->b()Lcom/google/android/gms/internal/measurement/a4;

    .line 572
    .line 573
    .line 574
    move-result-object v2

    .line 575
    sget-object v4, Lcom/google/android/gms/internal/measurement/a4;->zza:Lcom/google/android/gms/internal/measurement/a4;

    .line 576
    .line 577
    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    move-result v2

    .line 581
    if-nez v2, :cond_1d

    .line 582
    .line 583
    and-int/lit16 v2, v8, 0x800

    .line 584
    .line 585
    if-eqz v2, :cond_1f

    .line 586
    .line 587
    :cond_1d
    div-int/lit8 v2, v18, 0x3

    .line 588
    .line 589
    shl-int/lit8 v2, v2, 0x1

    .line 590
    .line 591
    add-int/lit8 v2, v2, 0x1

    .line 592
    .line 593
    add-int/lit8 v4, v10, 0x1

    .line 594
    .line 595
    aget-object v10, v24, v10

    .line 596
    .line 597
    aput-object v10, v11, v2

    .line 598
    .line 599
    :goto_12
    move v10, v4

    .line 600
    goto :goto_14

    .line 601
    :cond_1e
    :goto_13
    div-int/lit8 v2, v18, 0x3

    .line 602
    .line 603
    shl-int/lit8 v2, v2, 0x1

    .line 604
    .line 605
    add-int/lit8 v2, v2, 0x1

    .line 606
    .line 607
    add-int/lit8 v4, v10, 0x1

    .line 608
    .line 609
    aget-object v10, v24, v10

    .line 610
    .line 611
    aput-object v10, v11, v2

    .line 612
    .line 613
    goto :goto_12

    .line 614
    :cond_1f
    :goto_14
    shl-int/lit8 v2, v26, 0x1

    .line 615
    .line 616
    aget-object v4, v24, v2

    .line 617
    .line 618
    move/from16 v26, v2

    .line 619
    .line 620
    instance-of v2, v4, Ljava/lang/reflect/Field;

    .line 621
    .line 622
    if-eqz v2, :cond_20

    .line 623
    .line 624
    check-cast v4, Ljava/lang/reflect/Field;

    .line 625
    .line 626
    :goto_15
    move-object/from16 v30, v5

    .line 627
    .line 628
    goto :goto_16

    .line 629
    :cond_20
    check-cast v4, Ljava/lang/String;

    .line 630
    .line 631
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/measurement/W3;->o(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 632
    .line 633
    .line 634
    move-result-object v4

    .line 635
    aput-object v4, v24, v26

    .line 636
    .line 637
    goto :goto_15

    .line 638
    :goto_16
    invoke-virtual {v14, v4}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 639
    .line 640
    .line 641
    move-result-wide v4

    .line 642
    long-to-int v2, v4

    .line 643
    add-int/lit8 v4, v26, 0x1

    .line 644
    .line 645
    aget-object v5, v24, v4

    .line 646
    .line 647
    move/from16 v26, v2

    .line 648
    .line 649
    instance-of v2, v5, Ljava/lang/reflect/Field;

    .line 650
    .line 651
    if-eqz v2, :cond_21

    .line 652
    .line 653
    check-cast v5, Ljava/lang/reflect/Field;

    .line 654
    .line 655
    goto :goto_17

    .line 656
    :cond_21
    check-cast v5, Ljava/lang/String;

    .line 657
    .line 658
    invoke-static {v3, v5}, Lcom/google/android/gms/internal/measurement/W3;->o(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 659
    .line 660
    .line 661
    move-result-object v5

    .line 662
    aput-object v5, v24, v4

    .line 663
    .line 664
    :goto_17
    invoke-virtual {v14, v5}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 665
    .line 666
    .line 667
    move-result-wide v4

    .line 668
    long-to-int v2, v4

    .line 669
    move-object/from16 v28, v1

    .line 670
    .line 671
    move v4, v2

    .line 672
    move/from16 v27, v7

    .line 673
    .line 674
    move/from16 v2, v26

    .line 675
    .line 676
    move/from16 v5, v29

    .line 677
    .line 678
    const/4 v1, 0x0

    .line 679
    goto/16 :goto_23

    .line 680
    .line 681
    :cond_22
    move-object/from16 v30, v5

    .line 682
    .line 683
    add-int/lit8 v4, v10, 0x1

    .line 684
    .line 685
    aget-object v5, v24, v10

    .line 686
    .line 687
    check-cast v5, Ljava/lang/String;

    .line 688
    .line 689
    invoke-static {v3, v5}, Lcom/google/android/gms/internal/measurement/W3;->o(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 690
    .line 691
    .line 692
    move-result-object v5

    .line 693
    move/from16 v26, v4

    .line 694
    .line 695
    const/16 v4, 0x9

    .line 696
    .line 697
    if-eq v6, v4, :cond_23

    .line 698
    .line 699
    const/16 v4, 0x11

    .line 700
    .line 701
    if-ne v6, v4, :cond_24

    .line 702
    .line 703
    :cond_23
    move/from16 v27, v7

    .line 704
    .line 705
    goto/16 :goto_1b

    .line 706
    .line 707
    :cond_24
    const/16 v4, 0x1b

    .line 708
    .line 709
    if-eq v6, v4, :cond_25

    .line 710
    .line 711
    const/16 v4, 0x31

    .line 712
    .line 713
    if-ne v6, v4, :cond_26

    .line 714
    .line 715
    :cond_25
    move/from16 v27, v7

    .line 716
    .line 717
    goto :goto_1a

    .line 718
    :cond_26
    const/16 v4, 0xc

    .line 719
    .line 720
    if-eq v6, v4, :cond_2a

    .line 721
    .line 722
    const/16 v4, 0x1e

    .line 723
    .line 724
    if-eq v6, v4, :cond_2a

    .line 725
    .line 726
    const/16 v4, 0x2c

    .line 727
    .line 728
    if-ne v6, v4, :cond_27

    .line 729
    .line 730
    goto :goto_18

    .line 731
    :cond_27
    const/16 v4, 0x32

    .line 732
    .line 733
    if-ne v6, v4, :cond_29

    .line 734
    .line 735
    add-int/lit8 v4, v20, 0x1

    .line 736
    .line 737
    aput v18, v15, v20

    .line 738
    .line 739
    div-int/lit8 v20, v18, 0x3

    .line 740
    .line 741
    shl-int/lit8 v20, v20, 0x1

    .line 742
    .line 743
    add-int/lit8 v27, v10, 0x2

    .line 744
    .line 745
    aget-object v26, v24, v26

    .line 746
    .line 747
    aput-object v26, v11, v20

    .line 748
    .line 749
    move/from16 v28, v4

    .line 750
    .line 751
    and-int/lit16 v4, v8, 0x800

    .line 752
    .line 753
    if-eqz v4, :cond_28

    .line 754
    .line 755
    add-int/lit8 v20, v20, 0x1

    .line 756
    .line 757
    add-int/lit8 v4, v10, 0x3

    .line 758
    .line 759
    aget-object v10, v24, v27

    .line 760
    .line 761
    aput-object v10, v11, v20

    .line 762
    .line 763
    move/from16 v27, v7

    .line 764
    .line 765
    move/from16 v20, v28

    .line 766
    .line 767
    move v7, v4

    .line 768
    goto :goto_1d

    .line 769
    :cond_28
    move/from16 v20, v27

    .line 770
    .line 771
    move/from16 v27, v7

    .line 772
    .line 773
    move/from16 v7, v20

    .line 774
    .line 775
    move/from16 v20, v28

    .line 776
    .line 777
    goto :goto_1d

    .line 778
    :cond_29
    move/from16 v27, v7

    .line 779
    .line 780
    goto :goto_1c

    .line 781
    :cond_2a
    :goto_18
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/e4;->b()Lcom/google/android/gms/internal/measurement/a4;

    .line 782
    .line 783
    .line 784
    move-result-object v4

    .line 785
    move/from16 v27, v7

    .line 786
    .line 787
    sget-object v7, Lcom/google/android/gms/internal/measurement/a4;->zza:Lcom/google/android/gms/internal/measurement/a4;

    .line 788
    .line 789
    if-eq v4, v7, :cond_2b

    .line 790
    .line 791
    and-int/lit16 v4, v8, 0x800

    .line 792
    .line 793
    if-eqz v4, :cond_2c

    .line 794
    .line 795
    :cond_2b
    div-int/lit8 v4, v18, 0x3

    .line 796
    .line 797
    shl-int/lit8 v4, v4, 0x1

    .line 798
    .line 799
    add-int/lit8 v4, v4, 0x1

    .line 800
    .line 801
    add-int/lit8 v10, v10, 0x2

    .line 802
    .line 803
    aget-object v7, v24, v26

    .line 804
    .line 805
    aput-object v7, v11, v4

    .line 806
    .line 807
    :goto_19
    move v7, v10

    .line 808
    goto :goto_1d

    .line 809
    :goto_1a
    div-int/lit8 v4, v18, 0x3

    .line 810
    .line 811
    shl-int/lit8 v4, v4, 0x1

    .line 812
    .line 813
    add-int/lit8 v4, v4, 0x1

    .line 814
    .line 815
    add-int/lit8 v10, v10, 0x2

    .line 816
    .line 817
    aget-object v7, v24, v26

    .line 818
    .line 819
    aput-object v7, v11, v4

    .line 820
    .line 821
    goto :goto_19

    .line 822
    :goto_1b
    div-int/lit8 v4, v18, 0x3

    .line 823
    .line 824
    shl-int/lit8 v4, v4, 0x1

    .line 825
    .line 826
    add-int/lit8 v4, v4, 0x1

    .line 827
    .line 828
    invoke-virtual {v5}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 829
    .line 830
    .line 831
    move-result-object v7

    .line 832
    aput-object v7, v11, v4

    .line 833
    .line 834
    :cond_2c
    :goto_1c
    move/from16 v7, v26

    .line 835
    .line 836
    :goto_1d
    invoke-virtual {v14, v5}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 837
    .line 838
    .line 839
    move-result-wide v4

    .line 840
    long-to-int v4, v4

    .line 841
    and-int/lit16 v5, v8, 0x1000

    .line 842
    .line 843
    if-eqz v5, :cond_30

    .line 844
    .line 845
    const/16 v5, 0x11

    .line 846
    .line 847
    if-gt v6, v5, :cond_30

    .line 848
    .line 849
    add-int/lit8 v5, v2, 0x1

    .line 850
    .line 851
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    .line 852
    .line 853
    .line 854
    move-result v2

    .line 855
    const v10, 0xd800

    .line 856
    .line 857
    .line 858
    if-lt v2, v10, :cond_2e

    .line 859
    .line 860
    and-int/lit16 v2, v2, 0x1fff

    .line 861
    .line 862
    const/16 v23, 0xd

    .line 863
    .line 864
    :goto_1e
    add-int/lit8 v26, v5, 0x1

    .line 865
    .line 866
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 867
    .line 868
    .line 869
    move-result v5

    .line 870
    if-lt v5, v10, :cond_2d

    .line 871
    .line 872
    and-int/lit16 v5, v5, 0x1fff

    .line 873
    .line 874
    shl-int v5, v5, v23

    .line 875
    .line 876
    or-int/2addr v2, v5

    .line 877
    add-int/lit8 v23, v23, 0xd

    .line 878
    .line 879
    move/from16 v5, v26

    .line 880
    .line 881
    goto :goto_1e

    .line 882
    :cond_2d
    shl-int v5, v5, v23

    .line 883
    .line 884
    or-int/2addr v2, v5

    .line 885
    move/from16 v5, v26

    .line 886
    .line 887
    :cond_2e
    shl-int/lit8 v23, v27, 0x1

    .line 888
    .line 889
    div-int/lit8 v26, v2, 0x20

    .line 890
    .line 891
    add-int v26, v26, v23

    .line 892
    .line 893
    aget-object v10, v24, v26

    .line 894
    .line 895
    move-object/from16 v28, v1

    .line 896
    .line 897
    instance-of v1, v10, Ljava/lang/reflect/Field;

    .line 898
    .line 899
    if-eqz v1, :cond_2f

    .line 900
    .line 901
    check-cast v10, Ljava/lang/reflect/Field;

    .line 902
    .line 903
    :goto_1f
    move/from16 v24, v2

    .line 904
    .line 905
    goto :goto_20

    .line 906
    :cond_2f
    check-cast v10, Ljava/lang/String;

    .line 907
    .line 908
    invoke-static {v3, v10}, Lcom/google/android/gms/internal/measurement/W3;->o(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 909
    .line 910
    .line 911
    move-result-object v10

    .line 912
    aput-object v10, v24, v26

    .line 913
    .line 914
    goto :goto_1f

    .line 915
    :goto_20
    invoke-virtual {v14, v10}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 916
    .line 917
    .line 918
    move-result-wide v1

    .line 919
    long-to-int v1, v1

    .line 920
    rem-int/lit8 v2, v24, 0x20

    .line 921
    .line 922
    goto :goto_21

    .line 923
    :cond_30
    move-object/from16 v28, v1

    .line 924
    .line 925
    const v1, 0xfffff

    .line 926
    .line 927
    .line 928
    move v5, v2

    .line 929
    const/4 v2, 0x0

    .line 930
    :goto_21
    const/16 v10, 0x12

    .line 931
    .line 932
    if-lt v6, v10, :cond_31

    .line 933
    .line 934
    const/16 v10, 0x31

    .line 935
    .line 936
    if-gt v6, v10, :cond_31

    .line 937
    .line 938
    add-int/lit8 v10, v21, 0x1

    .line 939
    .line 940
    aput v4, v15, v21

    .line 941
    .line 942
    move/from16 v21, v4

    .line 943
    .line 944
    move v4, v1

    .line 945
    move v1, v2

    .line 946
    move/from16 v2, v21

    .line 947
    .line 948
    move/from16 v21, v10

    .line 949
    .line 950
    :goto_22
    move v10, v7

    .line 951
    goto :goto_23

    .line 952
    :cond_31
    move v10, v4

    .line 953
    move v4, v1

    .line 954
    move v1, v2

    .line 955
    move v2, v10

    .line 956
    goto :goto_22

    .line 957
    :goto_23
    add-int/lit8 v7, v18, 0x1

    .line 958
    .line 959
    aput v22, v30, v18

    .line 960
    .line 961
    add-int/lit8 v22, v18, 0x2

    .line 962
    .line 963
    move/from16 v24, v1

    .line 964
    .line 965
    and-int/lit16 v1, v8, 0x200

    .line 966
    .line 967
    if-eqz v1, :cond_32

    .line 968
    .line 969
    const/high16 v1, 0x20000000

    .line 970
    .line 971
    goto :goto_24

    .line 972
    :cond_32
    const/4 v1, 0x0

    .line 973
    :goto_24
    move/from16 v26, v1

    .line 974
    .line 975
    and-int/lit16 v1, v8, 0x100

    .line 976
    .line 977
    if-eqz v1, :cond_33

    .line 978
    .line 979
    const/high16 v1, 0x10000000

    .line 980
    .line 981
    goto :goto_25

    .line 982
    :cond_33
    const/4 v1, 0x0

    .line 983
    :goto_25
    or-int v1, v26, v1

    .line 984
    .line 985
    and-int/lit16 v8, v8, 0x800

    .line 986
    .line 987
    if-eqz v8, :cond_34

    .line 988
    .line 989
    const/high16 v8, -0x80000000

    .line 990
    .line 991
    goto :goto_26

    .line 992
    :cond_34
    const/4 v8, 0x0

    .line 993
    :goto_26
    or-int/2addr v1, v8

    .line 994
    shl-int/lit8 v6, v6, 0x14

    .line 995
    .line 996
    or-int/2addr v1, v6

    .line 997
    or-int/2addr v1, v2

    .line 998
    aput v1, v30, v7

    .line 999
    .line 1000
    add-int/lit8 v18, v18, 0x3

    .line 1001
    .line 1002
    shl-int/lit8 v1, v24, 0x14

    .line 1003
    .line 1004
    or-int/2addr v1, v4

    .line 1005
    aput v1, v30, v22

    .line 1006
    .line 1007
    move v4, v5

    .line 1008
    move/from16 v2, v25

    .line 1009
    .line 1010
    move/from16 v7, v27

    .line 1011
    .line 1012
    move-object/from16 v1, v28

    .line 1013
    .line 1014
    move-object/from16 v5, v30

    .line 1015
    .line 1016
    const v6, 0xd800

    .line 1017
    .line 1018
    .line 1019
    goto/16 :goto_b

    .line 1020
    .line 1021
    :cond_35
    move-object/from16 v30, v5

    .line 1022
    .line 1023
    new-instance v1, Lcom/google/android/gms/internal/measurement/W3;

    .line 1024
    .line 1025
    iget-object v14, v0, Lcom/google/android/gms/internal/measurement/e4;->a:Lcom/google/android/gms/internal/measurement/T3;

    .line 1026
    .line 1027
    move-object/from16 v18, p1

    .line 1028
    .line 1029
    move/from16 v17, v9

    .line 1030
    .line 1031
    move-object/from16 v10, v30

    .line 1032
    .line 1033
    move-object v9, v1

    .line 1034
    invoke-direct/range {v9 .. v18}, Lcom/google/android/gms/internal/measurement/W3;-><init>([I[Ljava/lang/Object;IILcom/google/android/gms/internal/measurement/T3;[IIILcom/google/android/gms/internal/measurement/k3;)V

    .line 1035
    .line 1036
    .line 1037
    return-object v9

    .line 1038
    :cond_36
    check-cast v0, Lcom/google/android/gms/internal/measurement/m4;

    .line 1039
    .line 1040
    new-instance v0, Ljava/lang/NoSuchMethodError;

    .line 1041
    .line 1042
    invoke-direct {v0}, Ljava/lang/NoSuchMethodError;-><init>()V

    .line 1043
    .line 1044
    .line 1045
    throw v0
.end method

.method public static o(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/reflect/Field;"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    array-length v1, v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    .line 14
    aget-object v3, v0, v2

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    return-object v3

    .line 27
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v2, "Field "

    .line 41
    .line 42
    const-string v3, " for "

    .line 43
    .line 44
    const-string v4, " not found. Known fields are "

    .line 45
    .line 46
    invoke-static {v2, p1, v3, p0, v4}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-direct {v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v1
.end method

.method public static w(JLjava/lang/Object;)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static x(Ljava/lang/Object;)Lcom/google/android/gms/internal/measurement/o4;
    .locals 2

    .line 1
    check-cast p0, Lcom/google/android/gms/internal/measurement/t3;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 4
    .line 5
    sget-object v1, Lcom/google/android/gms/internal/measurement/o4;->f:Lcom/google/android/gms/internal/measurement/o4;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    new-instance v0, Lcom/google/android/gms/internal/measurement/o4;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/o4;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 15
    .line 16
    :cond_0
    return-object v0
.end method


# virtual methods
.method public final A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p3, p1}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p3, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-ne p1, p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final C(I)Lcom/google/android/gms/internal/measurement/x3;
    .locals 0

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    shl-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->b:[Ljava/lang/Object;

    .line 8
    .line 9
    aget-object p0, p0, p1

    .line 10
    .line 11
    check-cast p0, Lcom/google/android/gms/internal/measurement/x3;

    .line 12
    .line 13
    return-object p0
.end method

.method public final D(I)Lcom/google/android/gms/internal/measurement/f4;
    .locals 2

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    shl-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->b:[Ljava/lang/Object;

    .line 6
    .line 7
    aget-object v0, p0, p1

    .line 8
    .line 9
    check-cast v0, Lcom/google/android/gms/internal/measurement/f4;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, Lcom/google/android/gms/internal/measurement/d4;->c:Lcom/google/android/gms/internal/measurement/d4;

    .line 15
    .line 16
    add-int/lit8 v1, p1, 0x1

    .line 17
    .line 18
    aget-object v1, p0, v1

    .line 19
    .line 20
    check-cast v1, Ljava/lang/Class;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/measurement/d4;->a(Ljava/lang/Class;)Lcom/google/android/gms/internal/measurement/f4;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    aput-object v0, p0, p1

    .line 27
    .line 28
    return-object v0
.end method

.method public final E(I)Ljava/lang/Object;
    .locals 0

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    shl-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->b:[Ljava/lang/Object;

    .line 6
    .line 7
    aget-object p0, p0, p1

    .line 8
    .line 9
    return-object p0
.end method

.method public final a()Lcom/google/android/gms/internal/measurement/t3;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->e:Lcom/google/android/gms/internal/measurement/T3;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/gms/internal/measurement/t3;

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/measurement/t3;->l(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/google/android/gms/internal/measurement/t3;

    .line 11
    .line 12
    return-object p0
.end method

.method public final b(Ljava/lang/Object;)Z
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const v6, 0xfffff

    .line 6
    .line 7
    .line 8
    const/4 v7, 0x0

    .line 9
    move v2, v6

    .line 10
    move v3, v7

    .line 11
    move v8, v3

    .line 12
    :goto_0
    iget v4, v0, Lcom/google/android/gms/internal/measurement/W3;->h:I

    .line 13
    .line 14
    const/4 v5, 0x1

    .line 15
    if-ge v8, v4, :cond_a

    .line 16
    .line 17
    iget-object v4, v0, Lcom/google/android/gms/internal/measurement/W3;->g:[I

    .line 18
    .line 19
    aget v4, v4, v8

    .line 20
    .line 21
    iget-object v9, v0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 22
    .line 23
    aget v10, v9, v4

    .line 24
    .line 25
    invoke-virtual {v0, v4}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 26
    .line 27
    .line 28
    move-result v11

    .line 29
    add-int/lit8 v12, v4, 0x2

    .line 30
    .line 31
    aget v9, v9, v12

    .line 32
    .line 33
    and-int v12, v9, v6

    .line 34
    .line 35
    ushr-int/lit8 v9, v9, 0x14

    .line 36
    .line 37
    shl-int/2addr v5, v9

    .line 38
    if-eq v12, v2, :cond_1

    .line 39
    .line 40
    if-eq v12, v6, :cond_0

    .line 41
    .line 42
    sget-object v2, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 43
    .line 44
    int-to-long v13, v12

    .line 45
    invoke-virtual {v2, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    :cond_0
    move v2, v4

    .line 50
    move v4, v3

    .line 51
    move v3, v12

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move v15, v3

    .line 54
    move v3, v2

    .line 55
    move v2, v4

    .line 56
    move v4, v15

    .line 57
    :goto_1
    const/high16 v9, 0x10000000

    .line 58
    .line 59
    and-int/2addr v9, v11

    .line 60
    if-eqz v9, :cond_2

    .line 61
    .line 62
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 63
    .line 64
    .line 65
    move-result v9

    .line 66
    if-nez v9, :cond_2

    .line 67
    .line 68
    goto/16 :goto_3

    .line 69
    .line 70
    :cond_2
    const/high16 v9, 0xff00000

    .line 71
    .line 72
    and-int/2addr v9, v11

    .line 73
    ushr-int/lit8 v9, v9, 0x14

    .line 74
    .line 75
    const/16 v12, 0x9

    .line 76
    .line 77
    if-eq v9, v12, :cond_8

    .line 78
    .line 79
    const/16 v12, 0x11

    .line 80
    .line 81
    if-eq v9, v12, :cond_8

    .line 82
    .line 83
    const/16 v5, 0x1b

    .line 84
    .line 85
    if-eq v9, v5, :cond_6

    .line 86
    .line 87
    const/16 v5, 0x3c

    .line 88
    .line 89
    if-eq v9, v5, :cond_5

    .line 90
    .line 91
    const/16 v5, 0x44

    .line 92
    .line 93
    if-eq v9, v5, :cond_5

    .line 94
    .line 95
    const/16 v5, 0x31

    .line 96
    .line 97
    if-eq v9, v5, :cond_6

    .line 98
    .line 99
    const/16 v5, 0x32

    .line 100
    .line 101
    if-eq v9, v5, :cond_3

    .line 102
    .line 103
    goto/16 :goto_4

    .line 104
    .line 105
    :cond_3
    and-int v5, v11, v6

    .line 106
    .line 107
    int-to-long v9, v5

    .line 108
    invoke-static {v9, v10, v1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    check-cast v5, Lcom/google/android/gms/internal/measurement/Q3;

    .line 113
    .line 114
    invoke-virtual {v5}, Ljava/util/HashMap;->isEmpty()Z

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    if-eqz v5, :cond_4

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_4
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->E(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Lcom/google/android/gms/internal/measurement/P3;

    .line 126
    .line 127
    new-instance v0, Ljava/lang/NoSuchMethodError;

    .line 128
    .line 129
    invoke-direct {v0}, Ljava/lang/NoSuchMethodError;-><init>()V

    .line 130
    .line 131
    .line 132
    throw v0

    .line 133
    :cond_5
    invoke-virtual {v0, v10, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-eqz v5, :cond_9

    .line 138
    .line 139
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    and-int v5, v11, v6

    .line 144
    .line 145
    int-to-long v9, v5

    .line 146
    invoke-static {v9, v10, v1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-interface {v2, v5}, Lcom/google/android/gms/internal/measurement/f4;->b(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-nez v2, :cond_9

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_6
    and-int v5, v11, v6

    .line 158
    .line 159
    int-to-long v9, v5

    .line 160
    invoke-static {v9, v10, v1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    check-cast v5, Ljava/util/List;

    .line 165
    .line 166
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 167
    .line 168
    .line 169
    move-result v9

    .line 170
    if-nez v9, :cond_9

    .line 171
    .line 172
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    move v9, v7

    .line 177
    :goto_2
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 178
    .line 179
    .line 180
    move-result v10

    .line 181
    if-ge v9, v10, :cond_9

    .line 182
    .line 183
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v10

    .line 187
    invoke-interface {v2, v10}, Lcom/google/android/gms/internal/measurement/f4;->b(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v10

    .line 191
    if-nez v10, :cond_7

    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_7
    add-int/lit8 v9, v9, 0x1

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_8
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    if-eqz v5, :cond_9

    .line 202
    .line 203
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    and-int v5, v11, v6

    .line 208
    .line 209
    int-to-long v9, v5

    .line 210
    invoke-static {v9, v10, v1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    invoke-interface {v2, v5}, Lcom/google/android/gms/internal/measurement/f4;->b(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    if-nez v2, :cond_9

    .line 219
    .line 220
    :goto_3
    return v7

    .line 221
    :cond_9
    :goto_4
    add-int/lit8 v8, v8, 0x1

    .line 222
    .line 223
    move v2, v3

    .line 224
    move v3, v4

    .line 225
    goto/16 :goto_0

    .line 226
    .line 227
    :cond_a
    iget-boolean v2, v0, Lcom/google/android/gms/internal/measurement/W3;->f:Z

    .line 228
    .line 229
    if-eqz v2, :cond_b

    .line 230
    .line 231
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/W3;->j:Lcom/google/android/gms/internal/measurement/k3;

    .line 232
    .line 233
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    move-object v0, v1

    .line 237
    check-cast v0, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 238
    .line 239
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 240
    .line 241
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/m3;->f()Z

    .line 242
    .line 243
    .line 244
    :cond_b
    return v5
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/W3;->F(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    instance-of v0, p1, Lcom/google/android/gms/internal/measurement/t3;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Lcom/google/android/gms/internal/measurement/t3;

    .line 16
    .line 17
    const v2, 0x7fffffff

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/t3;->h(I)V

    .line 21
    .line 22
    .line 23
    iput v1, v0, Lcom/google/android/gms/internal/measurement/Q2;->zza:I

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3;->r()V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 29
    .line 30
    array-length v2, v0

    .line 31
    move v3, v1

    .line 32
    :goto_0
    if-ge v3, v2, :cond_5

    .line 33
    .line 34
    invoke-virtual {p0, v3}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    const v5, 0xfffff

    .line 39
    .line 40
    .line 41
    and-int/2addr v5, v4

    .line 42
    int-to-long v5, v5

    .line 43
    const/high16 v7, 0xff00000

    .line 44
    .line 45
    and-int/2addr v4, v7

    .line 46
    ushr-int/lit8 v4, v4, 0x14

    .line 47
    .line 48
    const/16 v7, 0x9

    .line 49
    .line 50
    if-eq v4, v7, :cond_3

    .line 51
    .line 52
    const/16 v7, 0x3c

    .line 53
    .line 54
    if-eq v4, v7, :cond_2

    .line 55
    .line 56
    const/16 v7, 0x44

    .line 57
    .line 58
    if-eq v4, v7, :cond_2

    .line 59
    .line 60
    packed-switch v4, :pswitch_data_0

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :pswitch_0
    sget-object v4, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 65
    .line 66
    invoke-virtual {v4, p1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    if-eqz v7, :cond_4

    .line 71
    .line 72
    move-object v8, v7

    .line 73
    check-cast v8, Lcom/google/android/gms/internal/measurement/Q3;

    .line 74
    .line 75
    iput-boolean v1, v8, Lcom/google/android/gms/internal/measurement/Q3;->a:Z

    .line 76
    .line 77
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :pswitch_1
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    check-cast v4, Lcom/google/android/gms/internal/measurement/C3;

    .line 86
    .line 87
    invoke-interface {v4}, Lcom/google/android/gms/internal/measurement/C3;->b()V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_2
    aget v4, v0, v3

    .line 92
    .line 93
    invoke-virtual {p0, v4, v3, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_4

    .line 98
    .line 99
    invoke-virtual {p0, v3}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    sget-object v7, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 104
    .line 105
    invoke-virtual {v7, p1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    invoke-interface {v4, v5}, Lcom/google/android/gms/internal/measurement/f4;->c(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_3
    :pswitch_2
    invoke-virtual {p0, v3, p1}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    if-eqz v4, :cond_4

    .line 118
    .line 119
    invoke-virtual {p0, v3}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    sget-object v7, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 124
    .line 125
    invoke-virtual {v7, p1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-interface {v4, v5}, Lcom/google/android/gms/internal/measurement/f4;->c(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :cond_4
    :goto_1
    add-int/lit8 v3, v3, 0x3

    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_5
    move-object v0, p1

    .line 136
    check-cast v0, Lcom/google/android/gms/internal/measurement/t3;

    .line 137
    .line 138
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 139
    .line 140
    iget-boolean v2, v0, Lcom/google/android/gms/internal/measurement/o4;->e:Z

    .line 141
    .line 142
    if-eqz v2, :cond_6

    .line 143
    .line 144
    iput-boolean v1, v0, Lcom/google/android/gms/internal/measurement/o4;->e:Z

    .line 145
    .line 146
    :cond_6
    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/W3;->f:Z

    .line 147
    .line 148
    if-eqz v0, :cond_7

    .line 149
    .line 150
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->j:Lcom/google/android/gms/internal/measurement/k3;

    .line 151
    .line 152
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    check-cast p1, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 156
    .line 157
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 158
    .line 159
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/m3;->e()V

    .line 160
    .line 161
    .line 162
    :cond_7
    :goto_2
    return-void

    .line 163
    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d(Lcom/google/android/gms/internal/measurement/t3;)I
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v2, v1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0, v2}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    aget v5, v0, v2

    .line 13
    .line 14
    const v6, 0xfffff

    .line 15
    .line 16
    .line 17
    and-int/2addr v6, v4

    .line 18
    int-to-long v6, v6

    .line 19
    const/high16 v8, 0xff00000

    .line 20
    .line 21
    and-int/2addr v4, v8

    .line 22
    ushr-int/lit8 v4, v4, 0x14

    .line 23
    .line 24
    const/16 v8, 0x4d5

    .line 25
    .line 26
    const/16 v9, 0x4cf

    .line 27
    .line 28
    const/16 v10, 0x25

    .line 29
    .line 30
    packed-switch v4, :pswitch_data_0

    .line 31
    .line 32
    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :pswitch_0
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    mul-int/lit8 v3, v3, 0x35

    .line 46
    .line 47
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    :goto_1
    add-int/2addr v4, v3

    .line 52
    move v3, v4

    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :pswitch_1
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_2

    .line 60
    .line 61
    mul-int/lit8 v3, v3, 0x35

    .line 62
    .line 63
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 64
    .line 65
    .line 66
    move-result-wide v4

    .line 67
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/v3;->a(J)I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    goto :goto_1

    .line 72
    :pswitch_2
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-eqz v4, :cond_2

    .line 77
    .line 78
    mul-int/lit8 v3, v3, 0x35

    .line 79
    .line 80
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    goto :goto_1

    .line 85
    :pswitch_3
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_2

    .line 90
    .line 91
    mul-int/lit8 v3, v3, 0x35

    .line 92
    .line 93
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 94
    .line 95
    .line 96
    move-result-wide v4

    .line 97
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/v3;->a(J)I

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    goto :goto_1

    .line 102
    :pswitch_4
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-eqz v4, :cond_2

    .line 107
    .line 108
    mul-int/lit8 v3, v3, 0x35

    .line 109
    .line 110
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    goto :goto_1

    .line 115
    :pswitch_5
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-eqz v4, :cond_2

    .line 120
    .line 121
    mul-int/lit8 v3, v3, 0x35

    .line 122
    .line 123
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    goto :goto_1

    .line 128
    :pswitch_6
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    if-eqz v4, :cond_2

    .line 133
    .line 134
    mul-int/lit8 v3, v3, 0x35

    .line 135
    .line 136
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    goto :goto_1

    .line 141
    :pswitch_7
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    if-eqz v4, :cond_2

    .line 146
    .line 147
    mul-int/lit8 v3, v3, 0x35

    .line 148
    .line 149
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    goto :goto_1

    .line 158
    :pswitch_8
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    if-eqz v4, :cond_2

    .line 163
    .line 164
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    mul-int/lit8 v3, v3, 0x35

    .line 169
    .line 170
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    goto :goto_1

    .line 175
    :pswitch_9
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    if-eqz v4, :cond_2

    .line 180
    .line 181
    mul-int/lit8 v3, v3, 0x35

    .line 182
    .line 183
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    check-cast v4, Ljava/lang/String;

    .line 188
    .line 189
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    goto/16 :goto_1

    .line 194
    .line 195
    :pswitch_a
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    if-eqz v4, :cond_2

    .line 200
    .line 201
    mul-int/lit8 v3, v3, 0x35

    .line 202
    .line 203
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    check-cast v4, Ljava/lang/Boolean;

    .line 208
    .line 209
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    sget-object v5, Lcom/google/android/gms/internal/measurement/v3;->a:Ljava/nio/charset/Charset;

    .line 214
    .line 215
    if-eqz v4, :cond_0

    .line 216
    .line 217
    :goto_2
    move v8, v9

    .line 218
    :cond_0
    add-int/2addr v8, v3

    .line 219
    move v3, v8

    .line 220
    goto/16 :goto_4

    .line 221
    .line 222
    :pswitch_b
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v4

    .line 226
    if-eqz v4, :cond_2

    .line 227
    .line 228
    mul-int/lit8 v3, v3, 0x35

    .line 229
    .line 230
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 231
    .line 232
    .line 233
    move-result v4

    .line 234
    goto/16 :goto_1

    .line 235
    .line 236
    :pswitch_c
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v4

    .line 240
    if-eqz v4, :cond_2

    .line 241
    .line 242
    mul-int/lit8 v3, v3, 0x35

    .line 243
    .line 244
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 245
    .line 246
    .line 247
    move-result-wide v4

    .line 248
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/v3;->a(J)I

    .line 249
    .line 250
    .line 251
    move-result v4

    .line 252
    goto/16 :goto_1

    .line 253
    .line 254
    :pswitch_d
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v4

    .line 258
    if-eqz v4, :cond_2

    .line 259
    .line 260
    mul-int/lit8 v3, v3, 0x35

    .line 261
    .line 262
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 263
    .line 264
    .line 265
    move-result v4

    .line 266
    goto/16 :goto_1

    .line 267
    .line 268
    :pswitch_e
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    if-eqz v4, :cond_2

    .line 273
    .line 274
    mul-int/lit8 v3, v3, 0x35

    .line 275
    .line 276
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 277
    .line 278
    .line 279
    move-result-wide v4

    .line 280
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/v3;->a(J)I

    .line 281
    .line 282
    .line 283
    move-result v4

    .line 284
    goto/16 :goto_1

    .line 285
    .line 286
    :pswitch_f
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v4

    .line 290
    if-eqz v4, :cond_2

    .line 291
    .line 292
    mul-int/lit8 v3, v3, 0x35

    .line 293
    .line 294
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 295
    .line 296
    .line 297
    move-result-wide v4

    .line 298
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/v3;->a(J)I

    .line 299
    .line 300
    .line 301
    move-result v4

    .line 302
    goto/16 :goto_1

    .line 303
    .line 304
    :pswitch_10
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v4

    .line 308
    if-eqz v4, :cond_2

    .line 309
    .line 310
    mul-int/lit8 v3, v3, 0x35

    .line 311
    .line 312
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v4

    .line 316
    check-cast v4, Ljava/lang/Float;

    .line 317
    .line 318
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 319
    .line 320
    .line 321
    move-result v4

    .line 322
    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 323
    .line 324
    .line 325
    move-result v4

    .line 326
    goto/16 :goto_1

    .line 327
    .line 328
    :pswitch_11
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result v4

    .line 332
    if-eqz v4, :cond_2

    .line 333
    .line 334
    mul-int/lit8 v3, v3, 0x35

    .line 335
    .line 336
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    check-cast v4, Ljava/lang/Double;

    .line 341
    .line 342
    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    .line 343
    .line 344
    .line 345
    move-result-wide v4

    .line 346
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 347
    .line 348
    .line 349
    move-result-wide v4

    .line 350
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/v3;->a(J)I

    .line 351
    .line 352
    .line 353
    move-result v4

    .line 354
    goto/16 :goto_1

    .line 355
    .line 356
    :pswitch_12
    mul-int/lit8 v3, v3, 0x35

    .line 357
    .line 358
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v4

    .line 362
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 363
    .line 364
    .line 365
    move-result v4

    .line 366
    goto/16 :goto_1

    .line 367
    .line 368
    :pswitch_13
    mul-int/lit8 v3, v3, 0x35

    .line 369
    .line 370
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v4

    .line 374
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 375
    .line 376
    .line 377
    move-result v4

    .line 378
    goto/16 :goto_1

    .line 379
    .line 380
    :pswitch_14
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v4

    .line 384
    if-eqz v4, :cond_1

    .line 385
    .line 386
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 387
    .line 388
    .line 389
    move-result v10

    .line 390
    :cond_1
    :goto_3
    mul-int/lit8 v3, v3, 0x35

    .line 391
    .line 392
    add-int/2addr v3, v10

    .line 393
    goto/16 :goto_4

    .line 394
    .line 395
    :pswitch_15
    mul-int/lit8 v3, v3, 0x35

    .line 396
    .line 397
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 398
    .line 399
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 400
    .line 401
    .line 402
    move-result-wide v4

    .line 403
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/v3;->a(J)I

    .line 404
    .line 405
    .line 406
    move-result v4

    .line 407
    goto/16 :goto_1

    .line 408
    .line 409
    :pswitch_16
    mul-int/lit8 v3, v3, 0x35

    .line 410
    .line 411
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 412
    .line 413
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 414
    .line 415
    .line 416
    move-result v4

    .line 417
    goto/16 :goto_1

    .line 418
    .line 419
    :pswitch_17
    mul-int/lit8 v3, v3, 0x35

    .line 420
    .line 421
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 422
    .line 423
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 424
    .line 425
    .line 426
    move-result-wide v4

    .line 427
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/v3;->a(J)I

    .line 428
    .line 429
    .line 430
    move-result v4

    .line 431
    goto/16 :goto_1

    .line 432
    .line 433
    :pswitch_18
    mul-int/lit8 v3, v3, 0x35

    .line 434
    .line 435
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 436
    .line 437
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 438
    .line 439
    .line 440
    move-result v4

    .line 441
    goto/16 :goto_1

    .line 442
    .line 443
    :pswitch_19
    mul-int/lit8 v3, v3, 0x35

    .line 444
    .line 445
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 446
    .line 447
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 448
    .line 449
    .line 450
    move-result v4

    .line 451
    goto/16 :goto_1

    .line 452
    .line 453
    :pswitch_1a
    mul-int/lit8 v3, v3, 0x35

    .line 454
    .line 455
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 456
    .line 457
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 458
    .line 459
    .line 460
    move-result v4

    .line 461
    goto/16 :goto_1

    .line 462
    .line 463
    :pswitch_1b
    mul-int/lit8 v3, v3, 0x35

    .line 464
    .line 465
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v4

    .line 469
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 470
    .line 471
    .line 472
    move-result v4

    .line 473
    goto/16 :goto_1

    .line 474
    .line 475
    :pswitch_1c
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v4

    .line 479
    if-eqz v4, :cond_1

    .line 480
    .line 481
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 482
    .line 483
    .line 484
    move-result v10

    .line 485
    goto :goto_3

    .line 486
    :pswitch_1d
    mul-int/lit8 v3, v3, 0x35

    .line 487
    .line 488
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v4

    .line 492
    check-cast v4, Ljava/lang/String;

    .line 493
    .line 494
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 495
    .line 496
    .line 497
    move-result v4

    .line 498
    goto/16 :goto_1

    .line 499
    .line 500
    :pswitch_1e
    mul-int/lit8 v3, v3, 0x35

    .line 501
    .line 502
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 503
    .line 504
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->i(JLjava/lang/Object;)Z

    .line 505
    .line 506
    .line 507
    move-result v4

    .line 508
    sget-object v5, Lcom/google/android/gms/internal/measurement/v3;->a:Ljava/nio/charset/Charset;

    .line 509
    .line 510
    if-eqz v4, :cond_0

    .line 511
    .line 512
    goto/16 :goto_2

    .line 513
    .line 514
    :pswitch_1f
    mul-int/lit8 v3, v3, 0x35

    .line 515
    .line 516
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 517
    .line 518
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 519
    .line 520
    .line 521
    move-result v4

    .line 522
    goto/16 :goto_1

    .line 523
    .line 524
    :pswitch_20
    mul-int/lit8 v3, v3, 0x35

    .line 525
    .line 526
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 527
    .line 528
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 529
    .line 530
    .line 531
    move-result-wide v4

    .line 532
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/v3;->a(J)I

    .line 533
    .line 534
    .line 535
    move-result v4

    .line 536
    goto/16 :goto_1

    .line 537
    .line 538
    :pswitch_21
    mul-int/lit8 v3, v3, 0x35

    .line 539
    .line 540
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 541
    .line 542
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 543
    .line 544
    .line 545
    move-result v4

    .line 546
    goto/16 :goto_1

    .line 547
    .line 548
    :pswitch_22
    mul-int/lit8 v3, v3, 0x35

    .line 549
    .line 550
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 551
    .line 552
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 553
    .line 554
    .line 555
    move-result-wide v4

    .line 556
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/v3;->a(J)I

    .line 557
    .line 558
    .line 559
    move-result v4

    .line 560
    goto/16 :goto_1

    .line 561
    .line 562
    :pswitch_23
    mul-int/lit8 v3, v3, 0x35

    .line 563
    .line 564
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 565
    .line 566
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 567
    .line 568
    .line 569
    move-result-wide v4

    .line 570
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/v3;->a(J)I

    .line 571
    .line 572
    .line 573
    move-result v4

    .line 574
    goto/16 :goto_1

    .line 575
    .line 576
    :pswitch_24
    mul-int/lit8 v3, v3, 0x35

    .line 577
    .line 578
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 579
    .line 580
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->h(JLjava/lang/Object;)F

    .line 581
    .line 582
    .line 583
    move-result v4

    .line 584
    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 585
    .line 586
    .line 587
    move-result v4

    .line 588
    goto/16 :goto_1

    .line 589
    .line 590
    :pswitch_25
    mul-int/lit8 v3, v3, 0x35

    .line 591
    .line 592
    sget-object v4, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 593
    .line 594
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->a(JLjava/lang/Object;)D

    .line 595
    .line 596
    .line 597
    move-result-wide v4

    .line 598
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 599
    .line 600
    .line 601
    move-result-wide v4

    .line 602
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/v3;->a(J)I

    .line 603
    .line 604
    .line 605
    move-result v4

    .line 606
    goto/16 :goto_1

    .line 607
    .line 608
    :cond_2
    :goto_4
    add-int/lit8 v2, v2, 0x3

    .line 609
    .line 610
    goto/16 :goto_0

    .line 611
    .line 612
    :cond_3
    mul-int/lit8 v3, v3, 0x35

    .line 613
    .line 614
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 615
    .line 616
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/o4;->hashCode()I

    .line 617
    .line 618
    .line 619
    move-result v0

    .line 620
    add-int/2addr v0, v3

    .line 621
    iget-boolean v1, p0, Lcom/google/android/gms/internal/measurement/W3;->f:Z

    .line 622
    .line 623
    if-eqz v1, :cond_4

    .line 624
    .line 625
    mul-int/lit8 v0, v0, 0x35

    .line 626
    .line 627
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->j:Lcom/google/android/gms/internal/measurement/k3;

    .line 628
    .line 629
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 630
    .line 631
    .line 632
    check-cast p1, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 633
    .line 634
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 635
    .line 636
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/m3;->a:Lcom/google/android/gms/internal/measurement/i4;

    .line 637
    .line 638
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/g4;->hashCode()I

    .line 639
    .line 640
    .line 641
    move-result p0

    .line 642
    add-int/2addr p0, v0

    .line 643
    return p0

    .line 644
    :cond_4
    return v0

    .line 645
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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

.method public final e(Lcom/google/android/gms/internal/measurement/Q2;)I
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    sget-object v6, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 6
    .line 7
    const/4 v7, 0x0

    .line 8
    const v8, 0xfffff

    .line 9
    .line 10
    .line 11
    move v2, v7

    .line 12
    move v4, v2

    .line 13
    move v9, v4

    .line 14
    move v3, v8

    .line 15
    :goto_0
    iget-object v5, v0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 16
    .line 17
    array-length v10, v5

    .line 18
    if-ge v2, v10, :cond_25

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 21
    .line 22
    .line 23
    move-result v10

    .line 24
    const/high16 v11, 0xff00000

    .line 25
    .line 26
    and-int/2addr v11, v10

    .line 27
    ushr-int/lit8 v11, v11, 0x14

    .line 28
    .line 29
    aget v12, v5, v2

    .line 30
    .line 31
    add-int/lit8 v13, v2, 0x2

    .line 32
    .line 33
    aget v5, v5, v13

    .line 34
    .line 35
    and-int v13, v5, v8

    .line 36
    .line 37
    const/16 v14, 0x11

    .line 38
    .line 39
    const/4 v15, 0x1

    .line 40
    if-gt v11, v14, :cond_2

    .line 41
    .line 42
    if-eq v13, v3, :cond_1

    .line 43
    .line 44
    if-ne v13, v8, :cond_0

    .line 45
    .line 46
    move v4, v7

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    int-to-long v3, v13

    .line 49
    invoke-virtual {v6, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    move v4, v3

    .line 54
    :goto_1
    move v3, v13

    .line 55
    :cond_1
    ushr-int/lit8 v5, v5, 0x14

    .line 56
    .line 57
    shl-int v5, v15, v5

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    move v5, v7

    .line 61
    :goto_2
    and-int/2addr v10, v8

    .line 62
    int-to-long v13, v10

    .line 63
    sget-object v10, Lcom/google/android/gms/internal/measurement/n3;->zza:Lcom/google/android/gms/internal/measurement/n3;

    .line 64
    .line 65
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/n3;->a()I

    .line 66
    .line 67
    .line 68
    move-result v10

    .line 69
    if-lt v11, v10, :cond_3

    .line 70
    .line 71
    sget-object v10, Lcom/google/android/gms/internal/measurement/n3;->zzb:Lcom/google/android/gms/internal/measurement/n3;

    .line 72
    .line 73
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/n3;->a()I

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    :cond_3
    const/4 v8, 0x4

    .line 78
    const/16 v16, 0x3f

    .line 79
    .line 80
    const/16 v10, 0x8

    .line 81
    .line 82
    packed-switch v11, :pswitch_data_0

    .line 83
    .line 84
    .line 85
    goto/16 :goto_1f

    .line 86
    .line 87
    :pswitch_0
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    if-eqz v5, :cond_24

    .line 92
    .line 93
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    check-cast v5, Lcom/google/android/gms/internal/measurement/T3;

    .line 98
    .line 99
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    invoke-static {v12, v5, v8}, Lcom/google/android/gms/internal/measurement/e3;->h1(ILcom/google/android/gms/internal/measurement/T3;Lcom/google/android/gms/internal/measurement/f4;)I

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    :goto_3
    add-int/2addr v9, v5

    .line 108
    goto/16 :goto_1f

    .line 109
    .line 110
    :pswitch_1
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-eqz v5, :cond_24

    .line 115
    .line 116
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 117
    .line 118
    .line 119
    move-result-wide v10

    .line 120
    shl-int/lit8 v5, v12, 0x3

    .line 121
    .line 122
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    shl-long v12, v10, v15

    .line 127
    .line 128
    shr-long v10, v10, v16

    .line 129
    .line 130
    xor-long/2addr v10, v12

    .line 131
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/e3;->k1(J)I

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    :goto_4
    add-int/2addr v8, v5

    .line 136
    :goto_5
    add-int/2addr v9, v8

    .line 137
    goto/16 :goto_1f

    .line 138
    .line 139
    :pswitch_2
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    if-eqz v5, :cond_24

    .line 144
    .line 145
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    shl-int/lit8 v8, v12, 0x3

    .line 150
    .line 151
    invoke-static {v8}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 152
    .line 153
    .line 154
    move-result v8

    .line 155
    shl-int/lit8 v10, v5, 0x1

    .line 156
    .line 157
    shr-int/lit8 v5, v5, 0x1f

    .line 158
    .line 159
    xor-int/2addr v5, v10

    .line 160
    invoke-static {v5, v8, v9}, LJ3/i;->a(III)I

    .line 161
    .line 162
    .line 163
    move-result v9

    .line 164
    goto/16 :goto_1f

    .line 165
    .line 166
    :pswitch_3
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    if-eqz v5, :cond_24

    .line 171
    .line 172
    shl-int/lit8 v5, v12, 0x3

    .line 173
    .line 174
    invoke-static {v5, v10, v9}, LJ3/i;->a(III)I

    .line 175
    .line 176
    .line 177
    move-result v9

    .line 178
    goto/16 :goto_1f

    .line 179
    .line 180
    :pswitch_4
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    if-eqz v5, :cond_24

    .line 185
    .line 186
    shl-int/lit8 v5, v12, 0x3

    .line 187
    .line 188
    invoke-static {v5, v8, v9}, LJ3/i;->a(III)I

    .line 189
    .line 190
    .line 191
    move-result v9

    .line 192
    goto/16 :goto_1f

    .line 193
    .line 194
    :pswitch_5
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v5

    .line 198
    if-eqz v5, :cond_24

    .line 199
    .line 200
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 201
    .line 202
    .line 203
    move-result v5

    .line 204
    shl-int/lit8 v8, v12, 0x3

    .line 205
    .line 206
    invoke-static {v8}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 207
    .line 208
    .line 209
    move-result v8

    .line 210
    int-to-long v10, v5

    .line 211
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/e3;->k1(J)I

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    :goto_6
    add-int/2addr v5, v8

    .line 216
    goto :goto_3

    .line 217
    :pswitch_6
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    if-eqz v5, :cond_24

    .line 222
    .line 223
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 224
    .line 225
    .line 226
    move-result v5

    .line 227
    invoke-static {v12, v5}, Lcom/google/android/gms/internal/measurement/e3;->n1(II)I

    .line 228
    .line 229
    .line 230
    move-result v5

    .line 231
    goto :goto_3

    .line 232
    :pswitch_7
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    if-eqz v5, :cond_24

    .line 237
    .line 238
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    check-cast v5, Lcom/google/android/gms/internal/measurement/X2;

    .line 243
    .line 244
    invoke-static {v12, v5}, Lcom/google/android/gms/internal/measurement/e3;->j1(ILcom/google/android/gms/internal/measurement/X2;)I

    .line 245
    .line 246
    .line 247
    move-result v5

    .line 248
    goto/16 :goto_3

    .line 249
    .line 250
    :pswitch_8
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    if-eqz v5, :cond_24

    .line 255
    .line 256
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 261
    .line 262
    .line 263
    move-result-object v8

    .line 264
    instance-of v10, v5, Lcom/google/android/gms/internal/measurement/J3;

    .line 265
    .line 266
    if-eqz v10, :cond_4

    .line 267
    .line 268
    check-cast v5, Lcom/google/android/gms/internal/measurement/J3;

    .line 269
    .line 270
    shl-int/lit8 v8, v12, 0x3

    .line 271
    .line 272
    invoke-static {v8}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 273
    .line 274
    .line 275
    move-result v8

    .line 276
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/J3;->a()I

    .line 277
    .line 278
    .line 279
    move-result v5

    .line 280
    invoke-static {v5, v5, v8}, LJ3/i;->a(III)I

    .line 281
    .line 282
    .line 283
    move-result v5

    .line 284
    goto/16 :goto_3

    .line 285
    .line 286
    :cond_4
    check-cast v5, Lcom/google/android/gms/internal/measurement/T3;

    .line 287
    .line 288
    shl-int/lit8 v10, v12, 0x3

    .line 289
    .line 290
    invoke-static {v10}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 291
    .line 292
    .line 293
    move-result v10

    .line 294
    check-cast v5, Lcom/google/android/gms/internal/measurement/Q2;

    .line 295
    .line 296
    invoke-virtual {v5, v8}, Lcom/google/android/gms/internal/measurement/Q2;->d(Lcom/google/android/gms/internal/measurement/f4;)I

    .line 297
    .line 298
    .line 299
    move-result v5

    .line 300
    invoke-static {v5, v5, v10}, LJ3/i;->a(III)I

    .line 301
    .line 302
    .line 303
    move-result v5

    .line 304
    goto/16 :goto_3

    .line 305
    .line 306
    :pswitch_9
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v5

    .line 310
    if-eqz v5, :cond_24

    .line 311
    .line 312
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    instance-of v8, v5, Lcom/google/android/gms/internal/measurement/X2;

    .line 317
    .line 318
    if-eqz v8, :cond_5

    .line 319
    .line 320
    check-cast v5, Lcom/google/android/gms/internal/measurement/X2;

    .line 321
    .line 322
    invoke-static {v12, v5}, Lcom/google/android/gms/internal/measurement/e3;->j1(ILcom/google/android/gms/internal/measurement/X2;)I

    .line 323
    .line 324
    .line 325
    move-result v5

    .line 326
    goto/16 :goto_3

    .line 327
    .line 328
    :cond_5
    check-cast v5, Ljava/lang/String;

    .line 329
    .line 330
    shl-int/lit8 v8, v12, 0x3

    .line 331
    .line 332
    invoke-static {v8}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 333
    .line 334
    .line 335
    move-result v8

    .line 336
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->i1(Ljava/lang/String;)I

    .line 337
    .line 338
    .line 339
    move-result v5

    .line 340
    goto :goto_6

    .line 341
    :pswitch_a
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result v5

    .line 345
    if-eqz v5, :cond_24

    .line 346
    .line 347
    shl-int/lit8 v5, v12, 0x3

    .line 348
    .line 349
    invoke-static {v5, v15, v9}, LJ3/i;->a(III)I

    .line 350
    .line 351
    .line 352
    move-result v9

    .line 353
    goto/16 :goto_1f

    .line 354
    .line 355
    :pswitch_b
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v5

    .line 359
    if-eqz v5, :cond_24

    .line 360
    .line 361
    shl-int/lit8 v5, v12, 0x3

    .line 362
    .line 363
    invoke-static {v5, v8, v9}, LJ3/i;->a(III)I

    .line 364
    .line 365
    .line 366
    move-result v9

    .line 367
    goto/16 :goto_1f

    .line 368
    .line 369
    :pswitch_c
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v5

    .line 373
    if-eqz v5, :cond_24

    .line 374
    .line 375
    shl-int/lit8 v5, v12, 0x3

    .line 376
    .line 377
    invoke-static {v5, v10, v9}, LJ3/i;->a(III)I

    .line 378
    .line 379
    .line 380
    move-result v9

    .line 381
    goto/16 :goto_1f

    .line 382
    .line 383
    :pswitch_d
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v5

    .line 387
    if-eqz v5, :cond_24

    .line 388
    .line 389
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 390
    .line 391
    .line 392
    move-result v5

    .line 393
    shl-int/lit8 v8, v12, 0x3

    .line 394
    .line 395
    invoke-static {v8}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 396
    .line 397
    .line 398
    move-result v8

    .line 399
    int-to-long v10, v5

    .line 400
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/e3;->k1(J)I

    .line 401
    .line 402
    .line 403
    move-result v5

    .line 404
    goto/16 :goto_6

    .line 405
    .line 406
    :pswitch_e
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    move-result v5

    .line 410
    if-eqz v5, :cond_24

    .line 411
    .line 412
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 413
    .line 414
    .line 415
    move-result-wide v10

    .line 416
    shl-int/lit8 v5, v12, 0x3

    .line 417
    .line 418
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 419
    .line 420
    .line 421
    move-result v5

    .line 422
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/e3;->k1(J)I

    .line 423
    .line 424
    .line 425
    move-result v8

    .line 426
    goto/16 :goto_4

    .line 427
    .line 428
    :pswitch_f
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    move-result v5

    .line 432
    if-eqz v5, :cond_24

    .line 433
    .line 434
    invoke-static {v13, v14, v1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 435
    .line 436
    .line 437
    move-result-wide v10

    .line 438
    shl-int/lit8 v5, v12, 0x3

    .line 439
    .line 440
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 441
    .line 442
    .line 443
    move-result v5

    .line 444
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/e3;->k1(J)I

    .line 445
    .line 446
    .line 447
    move-result v8

    .line 448
    goto/16 :goto_4

    .line 449
    .line 450
    :pswitch_10
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    move-result v5

    .line 454
    if-eqz v5, :cond_24

    .line 455
    .line 456
    shl-int/lit8 v5, v12, 0x3

    .line 457
    .line 458
    invoke-static {v5, v8, v9}, LJ3/i;->a(III)I

    .line 459
    .line 460
    .line 461
    move-result v9

    .line 462
    goto/16 :goto_1f

    .line 463
    .line 464
    :pswitch_11
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    move-result v5

    .line 468
    if-eqz v5, :cond_24

    .line 469
    .line 470
    shl-int/lit8 v5, v12, 0x3

    .line 471
    .line 472
    invoke-static {v5, v10, v9}, LJ3/i;->a(III)I

    .line 473
    .line 474
    .line 475
    move-result v9

    .line 476
    goto/16 :goto_1f

    .line 477
    .line 478
    :pswitch_12
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v5

    .line 482
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->E(I)Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v8

    .line 486
    check-cast v5, Lcom/google/android/gms/internal/measurement/Q3;

    .line 487
    .line 488
    check-cast v8, Lcom/google/android/gms/internal/measurement/P3;

    .line 489
    .line 490
    invoke-virtual {v5}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 491
    .line 492
    .line 493
    move-result v8

    .line 494
    if-eqz v8, :cond_6

    .line 495
    .line 496
    goto/16 :goto_1f

    .line 497
    .line 498
    :cond_6
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/Q3;->entrySet()Ljava/util/Set;

    .line 499
    .line 500
    .line 501
    move-result-object v5

    .line 502
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 503
    .line 504
    .line 505
    move-result-object v5

    .line 506
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 507
    .line 508
    .line 509
    move-result v8

    .line 510
    if-nez v8, :cond_7

    .line 511
    .line 512
    goto/16 :goto_1f

    .line 513
    .line 514
    :cond_7
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    check-cast v0, Ljava/util/Map$Entry;

    .line 519
    .line 520
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    new-instance v0, Ljava/lang/NoSuchMethodError;

    .line 527
    .line 528
    invoke-direct {v0}, Ljava/lang/NoSuchMethodError;-><init>()V

    .line 529
    .line 530
    .line 531
    throw v0

    .line 532
    :pswitch_13
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v5

    .line 536
    check-cast v5, Ljava/util/List;

    .line 537
    .line 538
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 539
    .line 540
    .line 541
    move-result-object v8

    .line 542
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 543
    .line 544
    .line 545
    move-result v10

    .line 546
    if-nez v10, :cond_8

    .line 547
    .line 548
    move v13, v7

    .line 549
    goto :goto_8

    .line 550
    :cond_8
    move v11, v7

    .line 551
    move v13, v11

    .line 552
    :goto_7
    if-ge v11, v10, :cond_9

    .line 553
    .line 554
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v14

    .line 558
    check-cast v14, Lcom/google/android/gms/internal/measurement/T3;

    .line 559
    .line 560
    invoke-static {v12, v14, v8}, Lcom/google/android/gms/internal/measurement/e3;->h1(ILcom/google/android/gms/internal/measurement/T3;Lcom/google/android/gms/internal/measurement/f4;)I

    .line 561
    .line 562
    .line 563
    move-result v14

    .line 564
    add-int/2addr v13, v14

    .line 565
    add-int/lit8 v11, v11, 0x1

    .line 566
    .line 567
    goto :goto_7

    .line 568
    :cond_9
    :goto_8
    add-int/2addr v9, v13

    .line 569
    goto/16 :goto_1f

    .line 570
    .line 571
    :pswitch_14
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object v5

    .line 575
    check-cast v5, Ljava/util/List;

    .line 576
    .line 577
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->o(Ljava/util/List;)I

    .line 578
    .line 579
    .line 580
    move-result v5

    .line 581
    if-lez v5, :cond_24

    .line 582
    .line 583
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 584
    .line 585
    .line 586
    move-result v8

    .line 587
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 588
    .line 589
    .line 590
    move-result v10

    .line 591
    :goto_9
    add-int/2addr v10, v8

    .line 592
    add-int/2addr v10, v5

    .line 593
    :goto_a
    add-int/2addr v9, v10

    .line 594
    goto/16 :goto_1f

    .line 595
    .line 596
    :pswitch_15
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v5

    .line 600
    check-cast v5, Ljava/util/List;

    .line 601
    .line 602
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->m(Ljava/util/List;)I

    .line 603
    .line 604
    .line 605
    move-result v5

    .line 606
    if-lez v5, :cond_24

    .line 607
    .line 608
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 609
    .line 610
    .line 611
    move-result v8

    .line 612
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 613
    .line 614
    .line 615
    move-result v10

    .line 616
    goto :goto_9

    .line 617
    :pswitch_16
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 618
    .line 619
    .line 620
    move-result-object v5

    .line 621
    check-cast v5, Ljava/util/List;

    .line 622
    .line 623
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 624
    .line 625
    .line 626
    move-result v5

    .line 627
    shl-int/lit8 v5, v5, 0x3

    .line 628
    .line 629
    if-lez v5, :cond_24

    .line 630
    .line 631
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 632
    .line 633
    .line 634
    move-result v8

    .line 635
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 636
    .line 637
    .line 638
    move-result v10

    .line 639
    goto :goto_9

    .line 640
    :pswitch_17
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 641
    .line 642
    .line 643
    move-result-object v5

    .line 644
    check-cast v5, Ljava/util/List;

    .line 645
    .line 646
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 647
    .line 648
    .line 649
    move-result v5

    .line 650
    shl-int/lit8 v5, v5, 0x2

    .line 651
    .line 652
    if-lez v5, :cond_24

    .line 653
    .line 654
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 655
    .line 656
    .line 657
    move-result v8

    .line 658
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 659
    .line 660
    .line 661
    move-result v10

    .line 662
    goto :goto_9

    .line 663
    :pswitch_18
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v5

    .line 667
    check-cast v5, Ljava/util/List;

    .line 668
    .line 669
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->e(Ljava/util/List;)I

    .line 670
    .line 671
    .line 672
    move-result v5

    .line 673
    if-lez v5, :cond_24

    .line 674
    .line 675
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 676
    .line 677
    .line 678
    move-result v8

    .line 679
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 680
    .line 681
    .line 682
    move-result v10

    .line 683
    goto :goto_9

    .line 684
    :pswitch_19
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 685
    .line 686
    .line 687
    move-result-object v5

    .line 688
    check-cast v5, Ljava/util/List;

    .line 689
    .line 690
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->q(Ljava/util/List;)I

    .line 691
    .line 692
    .line 693
    move-result v5

    .line 694
    if-lez v5, :cond_24

    .line 695
    .line 696
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 697
    .line 698
    .line 699
    move-result v8

    .line 700
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 701
    .line 702
    .line 703
    move-result v10

    .line 704
    goto :goto_9

    .line 705
    :pswitch_1a
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 706
    .line 707
    .line 708
    move-result-object v5

    .line 709
    check-cast v5, Ljava/util/List;

    .line 710
    .line 711
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 712
    .line 713
    .line 714
    move-result v5

    .line 715
    if-lez v5, :cond_24

    .line 716
    .line 717
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 718
    .line 719
    .line 720
    move-result v8

    .line 721
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 722
    .line 723
    .line 724
    move-result v10

    .line 725
    goto/16 :goto_9

    .line 726
    .line 727
    :pswitch_1b
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 728
    .line 729
    .line 730
    move-result-object v5

    .line 731
    check-cast v5, Ljava/util/List;

    .line 732
    .line 733
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 734
    .line 735
    .line 736
    move-result v5

    .line 737
    shl-int/lit8 v5, v5, 0x2

    .line 738
    .line 739
    if-lez v5, :cond_24

    .line 740
    .line 741
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 742
    .line 743
    .line 744
    move-result v8

    .line 745
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 746
    .line 747
    .line 748
    move-result v10

    .line 749
    goto/16 :goto_9

    .line 750
    .line 751
    :pswitch_1c
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 752
    .line 753
    .line 754
    move-result-object v5

    .line 755
    check-cast v5, Ljava/util/List;

    .line 756
    .line 757
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 758
    .line 759
    .line 760
    move-result v5

    .line 761
    shl-int/lit8 v5, v5, 0x3

    .line 762
    .line 763
    if-lez v5, :cond_24

    .line 764
    .line 765
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 766
    .line 767
    .line 768
    move-result v8

    .line 769
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 770
    .line 771
    .line 772
    move-result v10

    .line 773
    goto/16 :goto_9

    .line 774
    .line 775
    :pswitch_1d
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 776
    .line 777
    .line 778
    move-result-object v5

    .line 779
    check-cast v5, Ljava/util/List;

    .line 780
    .line 781
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->i(Ljava/util/List;)I

    .line 782
    .line 783
    .line 784
    move-result v5

    .line 785
    if-lez v5, :cond_24

    .line 786
    .line 787
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 788
    .line 789
    .line 790
    move-result v8

    .line 791
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 792
    .line 793
    .line 794
    move-result v10

    .line 795
    goto/16 :goto_9

    .line 796
    .line 797
    :pswitch_1e
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 798
    .line 799
    .line 800
    move-result-object v5

    .line 801
    check-cast v5, Ljava/util/List;

    .line 802
    .line 803
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->s(Ljava/util/List;)I

    .line 804
    .line 805
    .line 806
    move-result v5

    .line 807
    if-lez v5, :cond_24

    .line 808
    .line 809
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 810
    .line 811
    .line 812
    move-result v8

    .line 813
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 814
    .line 815
    .line 816
    move-result v10

    .line 817
    goto/16 :goto_9

    .line 818
    .line 819
    :pswitch_1f
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 820
    .line 821
    .line 822
    move-result-object v5

    .line 823
    check-cast v5, Ljava/util/List;

    .line 824
    .line 825
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->k(Ljava/util/List;)I

    .line 826
    .line 827
    .line 828
    move-result v5

    .line 829
    if-lez v5, :cond_24

    .line 830
    .line 831
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 832
    .line 833
    .line 834
    move-result v8

    .line 835
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 836
    .line 837
    .line 838
    move-result v10

    .line 839
    goto/16 :goto_9

    .line 840
    .line 841
    :pswitch_20
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 842
    .line 843
    .line 844
    move-result-object v5

    .line 845
    check-cast v5, Ljava/util/List;

    .line 846
    .line 847
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 848
    .line 849
    .line 850
    move-result v5

    .line 851
    shl-int/lit8 v5, v5, 0x2

    .line 852
    .line 853
    if-lez v5, :cond_24

    .line 854
    .line 855
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 856
    .line 857
    .line 858
    move-result v8

    .line 859
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 860
    .line 861
    .line 862
    move-result v10

    .line 863
    goto/16 :goto_9

    .line 864
    .line 865
    :pswitch_21
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 866
    .line 867
    .line 868
    move-result-object v5

    .line 869
    check-cast v5, Ljava/util/List;

    .line 870
    .line 871
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 872
    .line 873
    .line 874
    move-result v5

    .line 875
    shl-int/lit8 v5, v5, 0x3

    .line 876
    .line 877
    if-lez v5, :cond_24

    .line 878
    .line 879
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 880
    .line 881
    .line 882
    move-result v8

    .line 883
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 884
    .line 885
    .line 886
    move-result v10

    .line 887
    goto/16 :goto_9

    .line 888
    .line 889
    :pswitch_22
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 890
    .line 891
    .line 892
    move-result-object v5

    .line 893
    check-cast v5, Ljava/util/List;

    .line 894
    .line 895
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 896
    .line 897
    .line 898
    move-result v8

    .line 899
    if-nez v8, :cond_a

    .line 900
    .line 901
    :goto_b
    move v10, v7

    .line 902
    goto :goto_d

    .line 903
    :cond_a
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->o(Ljava/util/List;)I

    .line 904
    .line 905
    .line 906
    move-result v5

    .line 907
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 908
    .line 909
    .line 910
    move-result v10

    .line 911
    :goto_c
    mul-int/2addr v10, v8

    .line 912
    add-int/2addr v10, v5

    .line 913
    :cond_b
    :goto_d
    add-int/2addr v9, v10

    .line 914
    goto/16 :goto_1f

    .line 915
    .line 916
    :pswitch_23
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 917
    .line 918
    .line 919
    move-result-object v5

    .line 920
    check-cast v5, Ljava/util/List;

    .line 921
    .line 922
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 923
    .line 924
    .line 925
    move-result v8

    .line 926
    if-nez v8, :cond_c

    .line 927
    .line 928
    goto :goto_b

    .line 929
    :cond_c
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->m(Ljava/util/List;)I

    .line 930
    .line 931
    .line 932
    move-result v5

    .line 933
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 934
    .line 935
    .line 936
    move-result v10

    .line 937
    goto :goto_c

    .line 938
    :pswitch_24
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 939
    .line 940
    .line 941
    move-result-object v5

    .line 942
    check-cast v5, Ljava/util/List;

    .line 943
    .line 944
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 945
    .line 946
    .line 947
    move-result v5

    .line 948
    if-nez v5, :cond_d

    .line 949
    .line 950
    :goto_e
    move v8, v7

    .line 951
    goto/16 :goto_5

    .line 952
    .line 953
    :cond_d
    shl-int/lit8 v8, v12, 0x3

    .line 954
    .line 955
    invoke-static {v8}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 956
    .line 957
    .line 958
    move-result v8

    .line 959
    add-int/2addr v8, v10

    .line 960
    :goto_f
    mul-int/2addr v8, v5

    .line 961
    goto/16 :goto_5

    .line 962
    .line 963
    :pswitch_25
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 964
    .line 965
    .line 966
    move-result-object v5

    .line 967
    check-cast v5, Ljava/util/List;

    .line 968
    .line 969
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 970
    .line 971
    .line 972
    move-result v5

    .line 973
    if-nez v5, :cond_e

    .line 974
    .line 975
    :goto_10
    move v10, v7

    .line 976
    goto/16 :goto_a

    .line 977
    .line 978
    :cond_e
    shl-int/lit8 v10, v12, 0x3

    .line 979
    .line 980
    invoke-static {v10}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 981
    .line 982
    .line 983
    move-result v10

    .line 984
    add-int/2addr v10, v8

    .line 985
    :goto_11
    mul-int/2addr v10, v5

    .line 986
    goto/16 :goto_a

    .line 987
    .line 988
    :pswitch_26
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 989
    .line 990
    .line 991
    move-result-object v5

    .line 992
    check-cast v5, Ljava/util/List;

    .line 993
    .line 994
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 995
    .line 996
    .line 997
    move-result v8

    .line 998
    if-nez v8, :cond_f

    .line 999
    .line 1000
    goto :goto_b

    .line 1001
    :cond_f
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->e(Ljava/util/List;)I

    .line 1002
    .line 1003
    .line 1004
    move-result v5

    .line 1005
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 1006
    .line 1007
    .line 1008
    move-result v10

    .line 1009
    goto :goto_c

    .line 1010
    :pswitch_27
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v5

    .line 1014
    check-cast v5, Ljava/util/List;

    .line 1015
    .line 1016
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1017
    .line 1018
    .line 1019
    move-result v8

    .line 1020
    if-nez v8, :cond_10

    .line 1021
    .line 1022
    goto :goto_b

    .line 1023
    :cond_10
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->q(Ljava/util/List;)I

    .line 1024
    .line 1025
    .line 1026
    move-result v5

    .line 1027
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 1028
    .line 1029
    .line 1030
    move-result v10

    .line 1031
    goto :goto_c

    .line 1032
    :pswitch_28
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v5

    .line 1036
    check-cast v5, Ljava/util/List;

    .line 1037
    .line 1038
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1039
    .line 1040
    .line 1041
    move-result v8

    .line 1042
    if-nez v8, :cond_11

    .line 1043
    .line 1044
    goto/16 :goto_b

    .line 1045
    .line 1046
    :cond_11
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 1047
    .line 1048
    .line 1049
    move-result v10

    .line 1050
    mul-int/2addr v10, v8

    .line 1051
    move v8, v7

    .line 1052
    :goto_12
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1053
    .line 1054
    .line 1055
    move-result v11

    .line 1056
    if-ge v8, v11, :cond_b

    .line 1057
    .line 1058
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v11

    .line 1062
    check-cast v11, Lcom/google/android/gms/internal/measurement/X2;

    .line 1063
    .line 1064
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/X2;->r()I

    .line 1065
    .line 1066
    .line 1067
    move-result v11

    .line 1068
    invoke-static {v11, v11, v10}, LJ3/i;->a(III)I

    .line 1069
    .line 1070
    .line 1071
    move-result v10

    .line 1072
    add-int/lit8 v8, v8, 0x1

    .line 1073
    .line 1074
    goto :goto_12

    .line 1075
    :pswitch_29
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v5

    .line 1079
    check-cast v5, Ljava/util/List;

    .line 1080
    .line 1081
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v8

    .line 1085
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1086
    .line 1087
    .line 1088
    move-result v10

    .line 1089
    if-nez v10, :cond_12

    .line 1090
    .line 1091
    move v11, v7

    .line 1092
    goto :goto_15

    .line 1093
    :cond_12
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 1094
    .line 1095
    .line 1096
    move-result v11

    .line 1097
    mul-int/2addr v11, v10

    .line 1098
    move v12, v7

    .line 1099
    :goto_13
    if-ge v12, v10, :cond_14

    .line 1100
    .line 1101
    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v13

    .line 1105
    instance-of v14, v13, Lcom/google/android/gms/internal/measurement/J3;

    .line 1106
    .line 1107
    if-eqz v14, :cond_13

    .line 1108
    .line 1109
    check-cast v13, Lcom/google/android/gms/internal/measurement/J3;

    .line 1110
    .line 1111
    invoke-virtual {v13}, Lcom/google/android/gms/internal/measurement/J3;->a()I

    .line 1112
    .line 1113
    .line 1114
    move-result v13

    .line 1115
    invoke-static {v13}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1116
    .line 1117
    .line 1118
    move-result v14

    .line 1119
    add-int/2addr v14, v13

    .line 1120
    add-int/2addr v14, v11

    .line 1121
    move v11, v14

    .line 1122
    goto :goto_14

    .line 1123
    :cond_13
    check-cast v13, Lcom/google/android/gms/internal/measurement/T3;

    .line 1124
    .line 1125
    check-cast v13, Lcom/google/android/gms/internal/measurement/Q2;

    .line 1126
    .line 1127
    invoke-virtual {v13, v8}, Lcom/google/android/gms/internal/measurement/Q2;->d(Lcom/google/android/gms/internal/measurement/f4;)I

    .line 1128
    .line 1129
    .line 1130
    move-result v13

    .line 1131
    invoke-static {v13, v13, v11}, LJ3/i;->a(III)I

    .line 1132
    .line 1133
    .line 1134
    move-result v11

    .line 1135
    :goto_14
    add-int/lit8 v12, v12, 0x1

    .line 1136
    .line 1137
    goto :goto_13

    .line 1138
    :cond_14
    :goto_15
    add-int/2addr v9, v11

    .line 1139
    goto/16 :goto_1f

    .line 1140
    .line 1141
    :pswitch_2a
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v5

    .line 1145
    check-cast v5, Ljava/util/List;

    .line 1146
    .line 1147
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1148
    .line 1149
    .line 1150
    move-result v8

    .line 1151
    if-nez v8, :cond_15

    .line 1152
    .line 1153
    goto/16 :goto_b

    .line 1154
    .line 1155
    :cond_15
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 1156
    .line 1157
    .line 1158
    move-result v10

    .line 1159
    mul-int/2addr v10, v8

    .line 1160
    instance-of v11, v5, Lcom/google/android/gms/internal/measurement/I3;

    .line 1161
    .line 1162
    if-eqz v11, :cond_17

    .line 1163
    .line 1164
    check-cast v5, Lcom/google/android/gms/internal/measurement/I3;

    .line 1165
    .line 1166
    move v11, v7

    .line 1167
    :goto_16
    if-ge v11, v8, :cond_b

    .line 1168
    .line 1169
    invoke-interface {v5}, Lcom/google/android/gms/internal/measurement/I3;->a()Ljava/lang/Object;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v12

    .line 1173
    instance-of v13, v12, Lcom/google/android/gms/internal/measurement/X2;

    .line 1174
    .line 1175
    if-eqz v13, :cond_16

    .line 1176
    .line 1177
    check-cast v12, Lcom/google/android/gms/internal/measurement/X2;

    .line 1178
    .line 1179
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/X2;->r()I

    .line 1180
    .line 1181
    .line 1182
    move-result v12

    .line 1183
    invoke-static {v12, v12, v10}, LJ3/i;->a(III)I

    .line 1184
    .line 1185
    .line 1186
    move-result v10

    .line 1187
    goto :goto_17

    .line 1188
    :cond_16
    check-cast v12, Ljava/lang/String;

    .line 1189
    .line 1190
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->i1(Ljava/lang/String;)I

    .line 1191
    .line 1192
    .line 1193
    move-result v12

    .line 1194
    add-int/2addr v12, v10

    .line 1195
    move v10, v12

    .line 1196
    :goto_17
    add-int/lit8 v11, v11, 0x1

    .line 1197
    .line 1198
    goto :goto_16

    .line 1199
    :cond_17
    move v11, v7

    .line 1200
    :goto_18
    if-ge v11, v8, :cond_b

    .line 1201
    .line 1202
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1203
    .line 1204
    .line 1205
    move-result-object v12

    .line 1206
    instance-of v13, v12, Lcom/google/android/gms/internal/measurement/X2;

    .line 1207
    .line 1208
    if-eqz v13, :cond_18

    .line 1209
    .line 1210
    check-cast v12, Lcom/google/android/gms/internal/measurement/X2;

    .line 1211
    .line 1212
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/X2;->r()I

    .line 1213
    .line 1214
    .line 1215
    move-result v12

    .line 1216
    invoke-static {v12, v12, v10}, LJ3/i;->a(III)I

    .line 1217
    .line 1218
    .line 1219
    move-result v10

    .line 1220
    goto :goto_19

    .line 1221
    :cond_18
    check-cast v12, Ljava/lang/String;

    .line 1222
    .line 1223
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->i1(Ljava/lang/String;)I

    .line 1224
    .line 1225
    .line 1226
    move-result v12

    .line 1227
    add-int/2addr v12, v10

    .line 1228
    move v10, v12

    .line 1229
    :goto_19
    add-int/lit8 v11, v11, 0x1

    .line 1230
    .line 1231
    goto :goto_18

    .line 1232
    :pswitch_2b
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v5

    .line 1236
    check-cast v5, Ljava/util/List;

    .line 1237
    .line 1238
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1239
    .line 1240
    .line 1241
    move-result v5

    .line 1242
    if-nez v5, :cond_19

    .line 1243
    .line 1244
    move v8, v7

    .line 1245
    goto :goto_1a

    .line 1246
    :cond_19
    shl-int/lit8 v8, v12, 0x3

    .line 1247
    .line 1248
    invoke-static {v8}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1249
    .line 1250
    .line 1251
    move-result v8

    .line 1252
    add-int/2addr v8, v15

    .line 1253
    mul-int/2addr v8, v5

    .line 1254
    :goto_1a
    add-int/2addr v9, v8

    .line 1255
    goto/16 :goto_1f

    .line 1256
    .line 1257
    :pswitch_2c
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v5

    .line 1261
    check-cast v5, Ljava/util/List;

    .line 1262
    .line 1263
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1264
    .line 1265
    .line 1266
    move-result v5

    .line 1267
    if-nez v5, :cond_1a

    .line 1268
    .line 1269
    goto/16 :goto_10

    .line 1270
    .line 1271
    :cond_1a
    shl-int/lit8 v10, v12, 0x3

    .line 1272
    .line 1273
    invoke-static {v10}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1274
    .line 1275
    .line 1276
    move-result v10

    .line 1277
    add-int/2addr v10, v8

    .line 1278
    goto/16 :goto_11

    .line 1279
    .line 1280
    :pswitch_2d
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1281
    .line 1282
    .line 1283
    move-result-object v5

    .line 1284
    check-cast v5, Ljava/util/List;

    .line 1285
    .line 1286
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1287
    .line 1288
    .line 1289
    move-result v5

    .line 1290
    if-nez v5, :cond_1b

    .line 1291
    .line 1292
    goto/16 :goto_e

    .line 1293
    .line 1294
    :cond_1b
    shl-int/lit8 v8, v12, 0x3

    .line 1295
    .line 1296
    invoke-static {v8}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1297
    .line 1298
    .line 1299
    move-result v8

    .line 1300
    add-int/2addr v8, v10

    .line 1301
    goto/16 :goto_f

    .line 1302
    .line 1303
    :pswitch_2e
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v5

    .line 1307
    check-cast v5, Ljava/util/List;

    .line 1308
    .line 1309
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1310
    .line 1311
    .line 1312
    move-result v8

    .line 1313
    if-nez v8, :cond_1c

    .line 1314
    .line 1315
    goto/16 :goto_b

    .line 1316
    .line 1317
    :cond_1c
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->i(Ljava/util/List;)I

    .line 1318
    .line 1319
    .line 1320
    move-result v5

    .line 1321
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 1322
    .line 1323
    .line 1324
    move-result v10

    .line 1325
    goto/16 :goto_c

    .line 1326
    .line 1327
    :pswitch_2f
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v5

    .line 1331
    check-cast v5, Ljava/util/List;

    .line 1332
    .line 1333
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1334
    .line 1335
    .line 1336
    move-result v8

    .line 1337
    if-nez v8, :cond_1d

    .line 1338
    .line 1339
    goto/16 :goto_b

    .line 1340
    .line 1341
    :cond_1d
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->s(Ljava/util/List;)I

    .line 1342
    .line 1343
    .line 1344
    move-result v5

    .line 1345
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 1346
    .line 1347
    .line 1348
    move-result v10

    .line 1349
    goto/16 :goto_c

    .line 1350
    .line 1351
    :pswitch_30
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v5

    .line 1355
    check-cast v5, Ljava/util/List;

    .line 1356
    .line 1357
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1358
    .line 1359
    .line 1360
    move-result v8

    .line 1361
    if-nez v8, :cond_1e

    .line 1362
    .line 1363
    goto/16 :goto_b

    .line 1364
    .line 1365
    :cond_1e
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h4;->k(Ljava/util/List;)I

    .line 1366
    .line 1367
    .line 1368
    move-result v8

    .line 1369
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1370
    .line 1371
    .line 1372
    move-result v5

    .line 1373
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/e3;->l1(I)I

    .line 1374
    .line 1375
    .line 1376
    move-result v10

    .line 1377
    mul-int/2addr v10, v5

    .line 1378
    add-int/2addr v10, v8

    .line 1379
    goto/16 :goto_d

    .line 1380
    .line 1381
    :pswitch_31
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v5

    .line 1385
    check-cast v5, Ljava/util/List;

    .line 1386
    .line 1387
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1388
    .line 1389
    .line 1390
    move-result v5

    .line 1391
    if-nez v5, :cond_1f

    .line 1392
    .line 1393
    goto/16 :goto_10

    .line 1394
    .line 1395
    :cond_1f
    shl-int/lit8 v10, v12, 0x3

    .line 1396
    .line 1397
    invoke-static {v10}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1398
    .line 1399
    .line 1400
    move-result v10

    .line 1401
    add-int/2addr v10, v8

    .line 1402
    goto/16 :goto_11

    .line 1403
    .line 1404
    :pswitch_32
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1405
    .line 1406
    .line 1407
    move-result-object v5

    .line 1408
    check-cast v5, Ljava/util/List;

    .line 1409
    .line 1410
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1411
    .line 1412
    .line 1413
    move-result v5

    .line 1414
    if-nez v5, :cond_20

    .line 1415
    .line 1416
    goto/16 :goto_e

    .line 1417
    .line 1418
    :cond_20
    shl-int/lit8 v8, v12, 0x3

    .line 1419
    .line 1420
    invoke-static {v8}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1421
    .line 1422
    .line 1423
    move-result v8

    .line 1424
    add-int/2addr v8, v10

    .line 1425
    goto/16 :goto_f

    .line 1426
    .line 1427
    :pswitch_33
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1428
    .line 1429
    .line 1430
    move-result v5

    .line 1431
    if-eqz v5, :cond_24

    .line 1432
    .line 1433
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1434
    .line 1435
    .line 1436
    move-result-object v5

    .line 1437
    check-cast v5, Lcom/google/android/gms/internal/measurement/T3;

    .line 1438
    .line 1439
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v8

    .line 1443
    invoke-static {v12, v5, v8}, Lcom/google/android/gms/internal/measurement/e3;->h1(ILcom/google/android/gms/internal/measurement/T3;Lcom/google/android/gms/internal/measurement/f4;)I

    .line 1444
    .line 1445
    .line 1446
    move-result v5

    .line 1447
    goto/16 :goto_3

    .line 1448
    .line 1449
    :pswitch_34
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1450
    .line 1451
    .line 1452
    move-result v5

    .line 1453
    if-eqz v5, :cond_21

    .line 1454
    .line 1455
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1456
    .line 1457
    .line 1458
    move-result-wide v10

    .line 1459
    shl-int/lit8 v0, v12, 0x3

    .line 1460
    .line 1461
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1462
    .line 1463
    .line 1464
    move-result v0

    .line 1465
    shl-long v12, v10, v15

    .line 1466
    .line 1467
    shr-long v10, v10, v16

    .line 1468
    .line 1469
    xor-long/2addr v10, v12

    .line 1470
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/e3;->k1(J)I

    .line 1471
    .line 1472
    .line 1473
    move-result v5

    .line 1474
    :goto_1b
    add-int/2addr v5, v0

    .line 1475
    add-int/2addr v9, v5

    .line 1476
    :cond_21
    :goto_1c
    move-object/from16 v0, p0

    .line 1477
    .line 1478
    goto/16 :goto_1f

    .line 1479
    .line 1480
    :pswitch_35
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1481
    .line 1482
    .line 1483
    move-result v5

    .line 1484
    if-eqz v5, :cond_21

    .line 1485
    .line 1486
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1487
    .line 1488
    .line 1489
    move-result v0

    .line 1490
    shl-int/lit8 v5, v12, 0x3

    .line 1491
    .line 1492
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1493
    .line 1494
    .line 1495
    move-result v5

    .line 1496
    shl-int/lit8 v8, v0, 0x1

    .line 1497
    .line 1498
    shr-int/lit8 v0, v0, 0x1f

    .line 1499
    .line 1500
    xor-int/2addr v0, v8

    .line 1501
    invoke-static {v0, v5, v9}, LJ3/i;->a(III)I

    .line 1502
    .line 1503
    .line 1504
    move-result v9

    .line 1505
    goto :goto_1c

    .line 1506
    :pswitch_36
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1507
    .line 1508
    .line 1509
    move-result v5

    .line 1510
    if-eqz v5, :cond_21

    .line 1511
    .line 1512
    shl-int/lit8 v0, v12, 0x3

    .line 1513
    .line 1514
    invoke-static {v0, v10, v9}, LJ3/i;->a(III)I

    .line 1515
    .line 1516
    .line 1517
    move-result v9

    .line 1518
    goto :goto_1c

    .line 1519
    :pswitch_37
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1520
    .line 1521
    .line 1522
    move-result v5

    .line 1523
    if-eqz v5, :cond_21

    .line 1524
    .line 1525
    shl-int/lit8 v0, v12, 0x3

    .line 1526
    .line 1527
    invoke-static {v0, v8, v9}, LJ3/i;->a(III)I

    .line 1528
    .line 1529
    .line 1530
    move-result v9

    .line 1531
    goto :goto_1c

    .line 1532
    :pswitch_38
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1533
    .line 1534
    .line 1535
    move-result v5

    .line 1536
    if-eqz v5, :cond_21

    .line 1537
    .line 1538
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1539
    .line 1540
    .line 1541
    move-result v0

    .line 1542
    shl-int/lit8 v5, v12, 0x3

    .line 1543
    .line 1544
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1545
    .line 1546
    .line 1547
    move-result v5

    .line 1548
    int-to-long v10, v0

    .line 1549
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/e3;->k1(J)I

    .line 1550
    .line 1551
    .line 1552
    move-result v0

    .line 1553
    :goto_1d
    add-int/2addr v0, v5

    .line 1554
    :goto_1e
    add-int/2addr v9, v0

    .line 1555
    goto :goto_1c

    .line 1556
    :pswitch_39
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1557
    .line 1558
    .line 1559
    move-result v5

    .line 1560
    if-eqz v5, :cond_21

    .line 1561
    .line 1562
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1563
    .line 1564
    .line 1565
    move-result v0

    .line 1566
    invoke-static {v12, v0}, Lcom/google/android/gms/internal/measurement/e3;->n1(II)I

    .line 1567
    .line 1568
    .line 1569
    move-result v0

    .line 1570
    goto :goto_1e

    .line 1571
    :pswitch_3a
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1572
    .line 1573
    .line 1574
    move-result v5

    .line 1575
    if-eqz v5, :cond_21

    .line 1576
    .line 1577
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1578
    .line 1579
    .line 1580
    move-result-object v0

    .line 1581
    check-cast v0, Lcom/google/android/gms/internal/measurement/X2;

    .line 1582
    .line 1583
    invoke-static {v12, v0}, Lcom/google/android/gms/internal/measurement/e3;->j1(ILcom/google/android/gms/internal/measurement/X2;)I

    .line 1584
    .line 1585
    .line 1586
    move-result v0

    .line 1587
    goto :goto_1e

    .line 1588
    :pswitch_3b
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1589
    .line 1590
    .line 1591
    move-result v5

    .line 1592
    if-eqz v5, :cond_24

    .line 1593
    .line 1594
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1595
    .line 1596
    .line 1597
    move-result-object v5

    .line 1598
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 1599
    .line 1600
    .line 1601
    move-result-object v8

    .line 1602
    instance-of v10, v5, Lcom/google/android/gms/internal/measurement/J3;

    .line 1603
    .line 1604
    if-eqz v10, :cond_22

    .line 1605
    .line 1606
    check-cast v5, Lcom/google/android/gms/internal/measurement/J3;

    .line 1607
    .line 1608
    shl-int/lit8 v8, v12, 0x3

    .line 1609
    .line 1610
    invoke-static {v8}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1611
    .line 1612
    .line 1613
    move-result v8

    .line 1614
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/J3;->a()I

    .line 1615
    .line 1616
    .line 1617
    move-result v5

    .line 1618
    invoke-static {v5, v5, v8}, LJ3/i;->a(III)I

    .line 1619
    .line 1620
    .line 1621
    move-result v5

    .line 1622
    goto/16 :goto_3

    .line 1623
    .line 1624
    :cond_22
    check-cast v5, Lcom/google/android/gms/internal/measurement/T3;

    .line 1625
    .line 1626
    shl-int/lit8 v10, v12, 0x3

    .line 1627
    .line 1628
    invoke-static {v10}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1629
    .line 1630
    .line 1631
    move-result v10

    .line 1632
    check-cast v5, Lcom/google/android/gms/internal/measurement/Q2;

    .line 1633
    .line 1634
    invoke-virtual {v5, v8}, Lcom/google/android/gms/internal/measurement/Q2;->d(Lcom/google/android/gms/internal/measurement/f4;)I

    .line 1635
    .line 1636
    .line 1637
    move-result v5

    .line 1638
    invoke-static {v5, v5, v10}, LJ3/i;->a(III)I

    .line 1639
    .line 1640
    .line 1641
    move-result v5

    .line 1642
    goto/16 :goto_3

    .line 1643
    .line 1644
    :pswitch_3c
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1645
    .line 1646
    .line 1647
    move-result v5

    .line 1648
    if-eqz v5, :cond_21

    .line 1649
    .line 1650
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1651
    .line 1652
    .line 1653
    move-result-object v0

    .line 1654
    instance-of v5, v0, Lcom/google/android/gms/internal/measurement/X2;

    .line 1655
    .line 1656
    if-eqz v5, :cond_23

    .line 1657
    .line 1658
    check-cast v0, Lcom/google/android/gms/internal/measurement/X2;

    .line 1659
    .line 1660
    invoke-static {v12, v0}, Lcom/google/android/gms/internal/measurement/e3;->j1(ILcom/google/android/gms/internal/measurement/X2;)I

    .line 1661
    .line 1662
    .line 1663
    move-result v0

    .line 1664
    goto :goto_1e

    .line 1665
    :cond_23
    check-cast v0, Ljava/lang/String;

    .line 1666
    .line 1667
    shl-int/lit8 v5, v12, 0x3

    .line 1668
    .line 1669
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1670
    .line 1671
    .line 1672
    move-result v5

    .line 1673
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/e3;->i1(Ljava/lang/String;)I

    .line 1674
    .line 1675
    .line 1676
    move-result v0

    .line 1677
    goto :goto_1d

    .line 1678
    :pswitch_3d
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1679
    .line 1680
    .line 1681
    move-result v5

    .line 1682
    if-eqz v5, :cond_21

    .line 1683
    .line 1684
    shl-int/lit8 v0, v12, 0x3

    .line 1685
    .line 1686
    invoke-static {v0, v15, v9}, LJ3/i;->a(III)I

    .line 1687
    .line 1688
    .line 1689
    move-result v9

    .line 1690
    goto/16 :goto_1c

    .line 1691
    .line 1692
    :pswitch_3e
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1693
    .line 1694
    .line 1695
    move-result v5

    .line 1696
    if-eqz v5, :cond_21

    .line 1697
    .line 1698
    shl-int/lit8 v0, v12, 0x3

    .line 1699
    .line 1700
    invoke-static {v0, v8, v9}, LJ3/i;->a(III)I

    .line 1701
    .line 1702
    .line 1703
    move-result v9

    .line 1704
    goto/16 :goto_1c

    .line 1705
    .line 1706
    :pswitch_3f
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1707
    .line 1708
    .line 1709
    move-result v5

    .line 1710
    if-eqz v5, :cond_21

    .line 1711
    .line 1712
    shl-int/lit8 v0, v12, 0x3

    .line 1713
    .line 1714
    invoke-static {v0, v10, v9}, LJ3/i;->a(III)I

    .line 1715
    .line 1716
    .line 1717
    move-result v9

    .line 1718
    goto/16 :goto_1c

    .line 1719
    .line 1720
    :pswitch_40
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1721
    .line 1722
    .line 1723
    move-result v5

    .line 1724
    if-eqz v5, :cond_21

    .line 1725
    .line 1726
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1727
    .line 1728
    .line 1729
    move-result v0

    .line 1730
    shl-int/lit8 v5, v12, 0x3

    .line 1731
    .line 1732
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1733
    .line 1734
    .line 1735
    move-result v5

    .line 1736
    int-to-long v10, v0

    .line 1737
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/e3;->k1(J)I

    .line 1738
    .line 1739
    .line 1740
    move-result v0

    .line 1741
    goto/16 :goto_1d

    .line 1742
    .line 1743
    :pswitch_41
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1744
    .line 1745
    .line 1746
    move-result v5

    .line 1747
    if-eqz v5, :cond_21

    .line 1748
    .line 1749
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1750
    .line 1751
    .line 1752
    move-result-wide v10

    .line 1753
    shl-int/lit8 v0, v12, 0x3

    .line 1754
    .line 1755
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1756
    .line 1757
    .line 1758
    move-result v0

    .line 1759
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/e3;->k1(J)I

    .line 1760
    .line 1761
    .line 1762
    move-result v5

    .line 1763
    goto/16 :goto_1b

    .line 1764
    .line 1765
    :pswitch_42
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1766
    .line 1767
    .line 1768
    move-result v5

    .line 1769
    if-eqz v5, :cond_21

    .line 1770
    .line 1771
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1772
    .line 1773
    .line 1774
    move-result-wide v10

    .line 1775
    shl-int/lit8 v0, v12, 0x3

    .line 1776
    .line 1777
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 1778
    .line 1779
    .line 1780
    move-result v0

    .line 1781
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/e3;->k1(J)I

    .line 1782
    .line 1783
    .line 1784
    move-result v5

    .line 1785
    goto/16 :goto_1b

    .line 1786
    .line 1787
    :pswitch_43
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1788
    .line 1789
    .line 1790
    move-result v5

    .line 1791
    if-eqz v5, :cond_21

    .line 1792
    .line 1793
    shl-int/lit8 v0, v12, 0x3

    .line 1794
    .line 1795
    invoke-static {v0, v8, v9}, LJ3/i;->a(III)I

    .line 1796
    .line 1797
    .line 1798
    move-result v9

    .line 1799
    goto/16 :goto_1c

    .line 1800
    .line 1801
    :pswitch_44
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1802
    .line 1803
    .line 1804
    move-result v5

    .line 1805
    if-eqz v5, :cond_24

    .line 1806
    .line 1807
    shl-int/lit8 v1, v12, 0x3

    .line 1808
    .line 1809
    invoke-static {v1, v10, v9}, LJ3/i;->a(III)I

    .line 1810
    .line 1811
    .line 1812
    move-result v9

    .line 1813
    :cond_24
    :goto_1f
    add-int/lit8 v2, v2, 0x3

    .line 1814
    .line 1815
    move-object/from16 v1, p1

    .line 1816
    .line 1817
    const v8, 0xfffff

    .line 1818
    .line 1819
    .line 1820
    goto/16 :goto_0

    .line 1821
    .line 1822
    :cond_25
    move-object/from16 v1, p1

    .line 1823
    .line 1824
    check-cast v1, Lcom/google/android/gms/internal/measurement/t3;

    .line 1825
    .line 1826
    iget-object v1, v1, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 1827
    .line 1828
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/o4;->a()I

    .line 1829
    .line 1830
    .line 1831
    move-result v1

    .line 1832
    add-int/2addr v1, v9

    .line 1833
    iget-boolean v2, v0, Lcom/google/android/gms/internal/measurement/W3;->f:Z

    .line 1834
    .line 1835
    if-eqz v2, :cond_28

    .line 1836
    .line 1837
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/W3;->j:Lcom/google/android/gms/internal/measurement/k3;

    .line 1838
    .line 1839
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1840
    .line 1841
    .line 1842
    move-object/from16 v0, p1

    .line 1843
    .line 1844
    check-cast v0, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 1845
    .line 1846
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 1847
    .line 1848
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/m3;->a:Lcom/google/android/gms/internal/measurement/i4;

    .line 1849
    .line 1850
    iget v2, v0, Lcom/google/android/gms/internal/measurement/g4;->b:I

    .line 1851
    .line 1852
    const/4 v3, 0x0

    .line 1853
    if-gtz v2, :cond_27

    .line 1854
    .line 1855
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/g4;->f()Ljava/util/Set;

    .line 1856
    .line 1857
    .line 1858
    move-result-object v0

    .line 1859
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1860
    .line 1861
    .line 1862
    move-result-object v0

    .line 1863
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1864
    .line 1865
    .line 1866
    move-result v2

    .line 1867
    if-nez v2, :cond_26

    .line 1868
    .line 1869
    goto :goto_20

    .line 1870
    :cond_26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1871
    .line 1872
    .line 1873
    move-result-object v0

    .line 1874
    check-cast v0, Ljava/util/Map$Entry;

    .line 1875
    .line 1876
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1877
    .line 1878
    .line 1879
    move-result-object v1

    .line 1880
    check-cast v1, Lcom/google/android/gms/internal/measurement/o3;

    .line 1881
    .line 1882
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1883
    .line 1884
    .line 1885
    invoke-interface {v1}, Lcom/google/android/gms/internal/measurement/o3;->b()Lcom/google/android/gms/internal/measurement/v4;

    .line 1886
    .line 1887
    .line 1888
    throw v3

    .line 1889
    :cond_27
    invoke-virtual {v0, v7}, Lcom/google/android/gms/internal/measurement/g4;->b(I)Lcom/google/android/gms/internal/measurement/j4;

    .line 1890
    .line 1891
    .line 1892
    move-result-object v0

    .line 1893
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/j4;->a:Ljava/lang/Comparable;

    .line 1894
    .line 1895
    check-cast v1, Lcom/google/android/gms/internal/measurement/o3;

    .line 1896
    .line 1897
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/j4;->b:Ljava/lang/Object;

    .line 1898
    .line 1899
    invoke-interface {v1}, Lcom/google/android/gms/internal/measurement/o3;->b()Lcom/google/android/gms/internal/measurement/v4;

    .line 1900
    .line 1901
    .line 1902
    throw v3

    .line 1903
    :cond_28
    :goto_20
    return v1

    .line 1904
    nop

    .line 1905
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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

.method public final f(Ljava/lang/Object;Lcom/google/android/gms/internal/measurement/D4;)V
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/android/gms/internal/measurement/D4;",
            ")V"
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
    move-object/from16 v6, p2

    .line 6
    .line 7
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-boolean v2, v0, Lcom/google/android/gms/internal/measurement/W3;->f:Z

    .line 11
    .line 12
    iget-object v7, v0, Lcom/google/android/gms/internal/measurement/W3;->j:Lcom/google/android/gms/internal/measurement/k3;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 21
    .line 22
    iget-object v2, v2, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 23
    .line 24
    iget-object v3, v2, Lcom/google/android/gms/internal/measurement/m3;->a:Lcom/google/android/gms/internal/measurement/i4;

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/m3;->d()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Ljava/util/Map$Entry;

    .line 41
    .line 42
    :goto_0
    move-object v8, v2

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    const/4 v2, 0x0

    .line 45
    goto :goto_0

    .line 46
    :goto_1
    iget-object v9, v0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 47
    .line 48
    array-length v10, v9

    .line 49
    sget-object v11, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 50
    .line 51
    const/4 v2, 0x0

    .line 52
    const v3, 0xfffff

    .line 53
    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    :goto_2
    if-ge v2, v10, :cond_e

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    aget v14, v9, v2

    .line 63
    .line 64
    const/high16 v15, 0xff00000

    .line 65
    .line 66
    and-int/2addr v15, v5

    .line 67
    ushr-int/lit8 v15, v15, 0x14

    .line 68
    .line 69
    const/16 v12, 0x11

    .line 70
    .line 71
    const v17, 0xfffff

    .line 72
    .line 73
    .line 74
    if-gt v15, v12, :cond_3

    .line 75
    .line 76
    add-int/lit8 v12, v2, 0x2

    .line 77
    .line 78
    aget v12, v9, v12

    .line 79
    .line 80
    const/16 v18, 0x1

    .line 81
    .line 82
    and-int v13, v12, v17

    .line 83
    .line 84
    if-eq v13, v3, :cond_2

    .line 85
    .line 86
    move/from16 v3, v17

    .line 87
    .line 88
    if-ne v13, v3, :cond_1

    .line 89
    .line 90
    const/4 v4, 0x0

    .line 91
    goto :goto_3

    .line 92
    :cond_1
    int-to-long v3, v13

    .line 93
    invoke-virtual {v11, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    move v4, v3

    .line 98
    :goto_3
    move v3, v13

    .line 99
    goto :goto_4

    .line 100
    :cond_2
    move/from16 v19, v3

    .line 101
    .line 102
    :goto_4
    ushr-int/lit8 v12, v12, 0x14

    .line 103
    .line 104
    shl-int v12, v18, v12

    .line 105
    .line 106
    move/from16 v23, v12

    .line 107
    .line 108
    move v12, v5

    .line 109
    move/from16 v5, v23

    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_3
    move/from16 v19, v3

    .line 113
    .line 114
    const/16 v18, 0x1

    .line 115
    .line 116
    move v12, v5

    .line 117
    const/4 v5, 0x0

    .line 118
    :goto_5
    if-nez v8, :cond_d

    .line 119
    .line 120
    const v17, 0xfffff

    .line 121
    .line 122
    .line 123
    and-int v12, v12, v17

    .line 124
    .line 125
    int-to-long v12, v12

    .line 126
    const/16 v19, 0x3f

    .line 127
    .line 128
    move-object/from16 v20, v7

    .line 129
    .line 130
    const/4 v7, 0x2

    .line 131
    packed-switch v15, :pswitch_data_0

    .line 132
    .line 133
    .line 134
    :cond_4
    :goto_6
    const/4 v7, 0x0

    .line 135
    goto/16 :goto_f

    .line 136
    .line 137
    :pswitch_0
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    if-eqz v5, :cond_4

    .line 142
    .line 143
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    move-object v12, v6

    .line 152
    check-cast v12, Lcom/google/android/gms/internal/measurement/g3;

    .line 153
    .line 154
    invoke-virtual {v12, v14, v5, v7}, Lcom/google/android/gms/internal/measurement/g3;->a(ILjava/lang/Object;Lcom/google/android/gms/internal/measurement/f4;)V

    .line 155
    .line 156
    .line 157
    goto :goto_6

    .line 158
    :pswitch_1
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    if-eqz v5, :cond_4

    .line 163
    .line 164
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 165
    .line 166
    .line 167
    move-result-wide v12

    .line 168
    move-object v5, v6

    .line 169
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 170
    .line 171
    shl-long v21, v12, v18

    .line 172
    .line 173
    shr-long v12, v12, v19

    .line 174
    .line 175
    xor-long v12, v21, v12

    .line 176
    .line 177
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 178
    .line 179
    invoke-virtual {v5, v14, v12, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->C1(IJ)V

    .line 180
    .line 181
    .line 182
    goto :goto_6

    .line 183
    :pswitch_2
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    if-eqz v5, :cond_4

    .line 188
    .line 189
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 190
    .line 191
    .line 192
    move-result v5

    .line 193
    move-object v7, v6

    .line 194
    check-cast v7, Lcom/google/android/gms/internal/measurement/g3;

    .line 195
    .line 196
    shl-int/lit8 v12, v5, 0x1

    .line 197
    .line 198
    shr-int/lit8 v5, v5, 0x1f

    .line 199
    .line 200
    xor-int/2addr v5, v12

    .line 201
    iget-object v7, v7, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 202
    .line 203
    invoke-virtual {v7, v14, v5}, Lcom/google/android/gms/internal/measurement/e3$a;->G1(II)V

    .line 204
    .line 205
    .line 206
    goto :goto_6

    .line 207
    :pswitch_3
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    if-eqz v5, :cond_4

    .line 212
    .line 213
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 214
    .line 215
    .line 216
    move-result-wide v12

    .line 217
    move-object v5, v6

    .line 218
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 219
    .line 220
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 221
    .line 222
    invoke-virtual {v5, v14, v12, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->u1(IJ)V

    .line 223
    .line 224
    .line 225
    goto :goto_6

    .line 226
    :pswitch_4
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v5

    .line 230
    if-eqz v5, :cond_4

    .line 231
    .line 232
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    move-object v7, v6

    .line 237
    check-cast v7, Lcom/google/android/gms/internal/measurement/g3;

    .line 238
    .line 239
    iget-object v7, v7, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 240
    .line 241
    invoke-virtual {v7, v14, v5}, Lcom/google/android/gms/internal/measurement/e3$a;->t1(II)V

    .line 242
    .line 243
    .line 244
    goto :goto_6

    .line 245
    :pswitch_5
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    if-eqz v5, :cond_4

    .line 250
    .line 251
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 252
    .line 253
    .line 254
    move-result v5

    .line 255
    move-object v7, v6

    .line 256
    check-cast v7, Lcom/google/android/gms/internal/measurement/g3;

    .line 257
    .line 258
    iget-object v7, v7, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 259
    .line 260
    invoke-virtual {v7, v14, v5}, Lcom/google/android/gms/internal/measurement/e3$a;->B1(II)V

    .line 261
    .line 262
    .line 263
    goto/16 :goto_6

    .line 264
    .line 265
    :pswitch_6
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v5

    .line 269
    if-eqz v5, :cond_4

    .line 270
    .line 271
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 272
    .line 273
    .line 274
    move-result v5

    .line 275
    move-object v7, v6

    .line 276
    check-cast v7, Lcom/google/android/gms/internal/measurement/g3;

    .line 277
    .line 278
    iget-object v7, v7, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 279
    .line 280
    invoke-virtual {v7, v14, v5}, Lcom/google/android/gms/internal/measurement/e3$a;->G1(II)V

    .line 281
    .line 282
    .line 283
    goto/16 :goto_6

    .line 284
    .line 285
    :pswitch_7
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    if-eqz v5, :cond_4

    .line 290
    .line 291
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v5

    .line 295
    check-cast v5, Lcom/google/android/gms/internal/measurement/X2;

    .line 296
    .line 297
    move-object v7, v6

    .line 298
    check-cast v7, Lcom/google/android/gms/internal/measurement/g3;

    .line 299
    .line 300
    iget-object v7, v7, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 301
    .line 302
    invoke-virtual {v7, v14, v5}, Lcom/google/android/gms/internal/measurement/e3$a;->v1(ILcom/google/android/gms/internal/measurement/X2;)V

    .line 303
    .line 304
    .line 305
    goto/16 :goto_6

    .line 306
    .line 307
    :pswitch_8
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    if-eqz v5, :cond_4

    .line 312
    .line 313
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v5

    .line 317
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 318
    .line 319
    .line 320
    move-result-object v12

    .line 321
    move-object v13, v6

    .line 322
    check-cast v13, Lcom/google/android/gms/internal/measurement/g3;

    .line 323
    .line 324
    check-cast v5, Lcom/google/android/gms/internal/measurement/T3;

    .line 325
    .line 326
    iget-object v13, v13, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 327
    .line 328
    invoke-virtual {v13, v14, v7}, Lcom/google/android/gms/internal/measurement/e3$a;->F1(II)V

    .line 329
    .line 330
    .line 331
    move-object v7, v5

    .line 332
    check-cast v7, Lcom/google/android/gms/internal/measurement/Q2;

    .line 333
    .line 334
    invoke-virtual {v7, v12}, Lcom/google/android/gms/internal/measurement/Q2;->d(Lcom/google/android/gms/internal/measurement/f4;)I

    .line 335
    .line 336
    .line 337
    move-result v7

    .line 338
    invoke-virtual {v13, v7}, Lcom/google/android/gms/internal/measurement/e3$a;->E1(I)V

    .line 339
    .line 340
    .line 341
    iget-object v7, v13, Lcom/google/android/gms/internal/measurement/e3;->b:Lcom/google/android/gms/internal/measurement/g3;

    .line 342
    .line 343
    invoke-interface {v12, v5, v7}, Lcom/google/android/gms/internal/measurement/f4;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/measurement/D4;)V

    .line 344
    .line 345
    .line 346
    goto/16 :goto_6

    .line 347
    .line 348
    :pswitch_9
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    move-result v5

    .line 352
    if-eqz v5, :cond_4

    .line 353
    .line 354
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v5

    .line 358
    instance-of v7, v5, Ljava/lang/String;

    .line 359
    .line 360
    if-eqz v7, :cond_5

    .line 361
    .line 362
    check-cast v5, Ljava/lang/String;

    .line 363
    .line 364
    move-object v7, v6

    .line 365
    check-cast v7, Lcom/google/android/gms/internal/measurement/g3;

    .line 366
    .line 367
    iget-object v7, v7, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 368
    .line 369
    invoke-virtual {v7, v14, v5}, Lcom/google/android/gms/internal/measurement/e3$a;->w1(ILjava/lang/String;)V

    .line 370
    .line 371
    .line 372
    goto/16 :goto_6

    .line 373
    .line 374
    :cond_5
    check-cast v5, Lcom/google/android/gms/internal/measurement/X2;

    .line 375
    .line 376
    move-object v7, v6

    .line 377
    check-cast v7, Lcom/google/android/gms/internal/measurement/g3;

    .line 378
    .line 379
    iget-object v7, v7, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 380
    .line 381
    invoke-virtual {v7, v14, v5}, Lcom/google/android/gms/internal/measurement/e3$a;->v1(ILcom/google/android/gms/internal/measurement/X2;)V

    .line 382
    .line 383
    .line 384
    goto/16 :goto_6

    .line 385
    .line 386
    :pswitch_a
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v5

    .line 390
    if-eqz v5, :cond_4

    .line 391
    .line 392
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v5

    .line 396
    check-cast v5, Ljava/lang/Boolean;

    .line 397
    .line 398
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 399
    .line 400
    .line 401
    move-result v5

    .line 402
    move-object v7, v6

    .line 403
    check-cast v7, Lcom/google/android/gms/internal/measurement/g3;

    .line 404
    .line 405
    iget-object v7, v7, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 406
    .line 407
    invoke-virtual {v7, v14, v5}, Lcom/google/android/gms/internal/measurement/e3$a;->x1(IZ)V

    .line 408
    .line 409
    .line 410
    goto/16 :goto_6

    .line 411
    .line 412
    :pswitch_b
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result v5

    .line 416
    if-eqz v5, :cond_4

    .line 417
    .line 418
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 419
    .line 420
    .line 421
    move-result v5

    .line 422
    move-object v7, v6

    .line 423
    check-cast v7, Lcom/google/android/gms/internal/measurement/g3;

    .line 424
    .line 425
    iget-object v7, v7, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 426
    .line 427
    invoke-virtual {v7, v14, v5}, Lcom/google/android/gms/internal/measurement/e3$a;->t1(II)V

    .line 428
    .line 429
    .line 430
    goto/16 :goto_6

    .line 431
    .line 432
    :pswitch_c
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 433
    .line 434
    .line 435
    move-result v5

    .line 436
    if-eqz v5, :cond_4

    .line 437
    .line 438
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 439
    .line 440
    .line 441
    move-result-wide v12

    .line 442
    move-object v5, v6

    .line 443
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 444
    .line 445
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 446
    .line 447
    invoke-virtual {v5, v14, v12, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->u1(IJ)V

    .line 448
    .line 449
    .line 450
    goto/16 :goto_6

    .line 451
    .line 452
    :pswitch_d
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 453
    .line 454
    .line 455
    move-result v5

    .line 456
    if-eqz v5, :cond_4

    .line 457
    .line 458
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/W3;->w(JLjava/lang/Object;)I

    .line 459
    .line 460
    .line 461
    move-result v5

    .line 462
    move-object v7, v6

    .line 463
    check-cast v7, Lcom/google/android/gms/internal/measurement/g3;

    .line 464
    .line 465
    iget-object v7, v7, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 466
    .line 467
    invoke-virtual {v7, v14, v5}, Lcom/google/android/gms/internal/measurement/e3$a;->B1(II)V

    .line 468
    .line 469
    .line 470
    goto/16 :goto_6

    .line 471
    .line 472
    :pswitch_e
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v5

    .line 476
    if-eqz v5, :cond_4

    .line 477
    .line 478
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 479
    .line 480
    .line 481
    move-result-wide v12

    .line 482
    move-object v5, v6

    .line 483
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 484
    .line 485
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 486
    .line 487
    invoke-virtual {v5, v14, v12, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->C1(IJ)V

    .line 488
    .line 489
    .line 490
    goto/16 :goto_6

    .line 491
    .line 492
    :pswitch_f
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    move-result v5

    .line 496
    if-eqz v5, :cond_4

    .line 497
    .line 498
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/W3;->B(JLjava/lang/Object;)J

    .line 499
    .line 500
    .line 501
    move-result-wide v12

    .line 502
    move-object v5, v6

    .line 503
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 504
    .line 505
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 506
    .line 507
    invoke-virtual {v5, v14, v12, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->C1(IJ)V

    .line 508
    .line 509
    .line 510
    goto/16 :goto_6

    .line 511
    .line 512
    :pswitch_10
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v5

    .line 516
    if-eqz v5, :cond_4

    .line 517
    .line 518
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object v5

    .line 522
    check-cast v5, Ljava/lang/Float;

    .line 523
    .line 524
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 525
    .line 526
    .line 527
    move-result v5

    .line 528
    move-object v7, v6

    .line 529
    check-cast v7, Lcom/google/android/gms/internal/measurement/g3;

    .line 530
    .line 531
    iget-object v7, v7, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 532
    .line 533
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 534
    .line 535
    .line 536
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 537
    .line 538
    .line 539
    move-result v5

    .line 540
    invoke-virtual {v7, v14, v5}, Lcom/google/android/gms/internal/measurement/e3$a;->t1(II)V

    .line 541
    .line 542
    .line 543
    goto/16 :goto_6

    .line 544
    .line 545
    :pswitch_11
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 546
    .line 547
    .line 548
    move-result v5

    .line 549
    if-eqz v5, :cond_4

    .line 550
    .line 551
    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v5

    .line 555
    check-cast v5, Ljava/lang/Double;

    .line 556
    .line 557
    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    .line 558
    .line 559
    .line 560
    move-result-wide v12

    .line 561
    move-object v5, v6

    .line 562
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 563
    .line 564
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 565
    .line 566
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 567
    .line 568
    .line 569
    invoke-static {v12, v13}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 570
    .line 571
    .line 572
    move-result-wide v12

    .line 573
    invoke-virtual {v5, v14, v12, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->u1(IJ)V

    .line 574
    .line 575
    .line 576
    goto/16 :goto_6

    .line 577
    .line 578
    :pswitch_12
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v5

    .line 582
    if-nez v5, :cond_6

    .line 583
    .line 584
    goto/16 :goto_6

    .line 585
    .line 586
    :cond_6
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->E(I)Ljava/lang/Object;

    .line 587
    .line 588
    .line 589
    move-result-object v0

    .line 590
    check-cast v0, Lcom/google/android/gms/internal/measurement/P3;

    .line 591
    .line 592
    new-instance v0, Ljava/lang/NoSuchMethodError;

    .line 593
    .line 594
    invoke-direct {v0}, Ljava/lang/NoSuchMethodError;-><init>()V

    .line 595
    .line 596
    .line 597
    throw v0

    .line 598
    :pswitch_13
    aget v5, v9, v2

    .line 599
    .line 600
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 601
    .line 602
    .line 603
    move-result-object v7

    .line 604
    check-cast v7, Ljava/util/List;

    .line 605
    .line 606
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 607
    .line 608
    .line 609
    move-result-object v12

    .line 610
    if-eqz v7, :cond_4

    .line 611
    .line 612
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 613
    .line 614
    .line 615
    move-result v13

    .line 616
    if-nez v13, :cond_4

    .line 617
    .line 618
    move-object v13, v6

    .line 619
    check-cast v13, Lcom/google/android/gms/internal/measurement/g3;

    .line 620
    .line 621
    const/4 v14, 0x0

    .line 622
    :goto_7
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 623
    .line 624
    .line 625
    move-result v15

    .line 626
    if-ge v14, v15, :cond_4

    .line 627
    .line 628
    invoke-interface {v7, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 629
    .line 630
    .line 631
    move-result-object v15

    .line 632
    invoke-virtual {v13, v5, v15, v12}, Lcom/google/android/gms/internal/measurement/g3;->a(ILjava/lang/Object;Lcom/google/android/gms/internal/measurement/f4;)V

    .line 633
    .line 634
    .line 635
    add-int/lit8 v14, v14, 0x1

    .line 636
    .line 637
    goto :goto_7

    .line 638
    :pswitch_14
    aget v5, v9, v2

    .line 639
    .line 640
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 641
    .line 642
    .line 643
    move-result-object v7

    .line 644
    check-cast v7, Ljava/util/List;

    .line 645
    .line 646
    move/from16 v14, v18

    .line 647
    .line 648
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->v(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 649
    .line 650
    .line 651
    goto/16 :goto_6

    .line 652
    .line 653
    :pswitch_15
    move/from16 v14, v18

    .line 654
    .line 655
    aget v5, v9, v2

    .line 656
    .line 657
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 658
    .line 659
    .line 660
    move-result-object v7

    .line 661
    check-cast v7, Ljava/util/List;

    .line 662
    .line 663
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->u(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 664
    .line 665
    .line 666
    goto/16 :goto_6

    .line 667
    .line 668
    :pswitch_16
    move/from16 v14, v18

    .line 669
    .line 670
    aget v5, v9, v2

    .line 671
    .line 672
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 673
    .line 674
    .line 675
    move-result-object v7

    .line 676
    check-cast v7, Ljava/util/List;

    .line 677
    .line 678
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->t(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 679
    .line 680
    .line 681
    goto/16 :goto_6

    .line 682
    .line 683
    :pswitch_17
    move/from16 v14, v18

    .line 684
    .line 685
    aget v5, v9, v2

    .line 686
    .line 687
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 688
    .line 689
    .line 690
    move-result-object v7

    .line 691
    check-cast v7, Ljava/util/List;

    .line 692
    .line 693
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->r(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 694
    .line 695
    .line 696
    goto/16 :goto_6

    .line 697
    .line 698
    :pswitch_18
    move/from16 v14, v18

    .line 699
    .line 700
    aget v5, v9, v2

    .line 701
    .line 702
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 703
    .line 704
    .line 705
    move-result-object v7

    .line 706
    check-cast v7, Ljava/util/List;

    .line 707
    .line 708
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->g(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 709
    .line 710
    .line 711
    goto/16 :goto_6

    .line 712
    .line 713
    :pswitch_19
    move/from16 v14, v18

    .line 714
    .line 715
    aget v5, v9, v2

    .line 716
    .line 717
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 718
    .line 719
    .line 720
    move-result-object v7

    .line 721
    check-cast v7, Ljava/util/List;

    .line 722
    .line 723
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->w(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 724
    .line 725
    .line 726
    goto/16 :goto_6

    .line 727
    .line 728
    :pswitch_1a
    move/from16 v14, v18

    .line 729
    .line 730
    aget v5, v9, v2

    .line 731
    .line 732
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    move-result-object v7

    .line 736
    check-cast v7, Ljava/util/List;

    .line 737
    .line 738
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->a(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 739
    .line 740
    .line 741
    goto/16 :goto_6

    .line 742
    .line 743
    :pswitch_1b
    move/from16 v14, v18

    .line 744
    .line 745
    aget v5, v9, v2

    .line 746
    .line 747
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 748
    .line 749
    .line 750
    move-result-object v7

    .line 751
    check-cast v7, Ljava/util/List;

    .line 752
    .line 753
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->h(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 754
    .line 755
    .line 756
    goto/16 :goto_6

    .line 757
    .line 758
    :pswitch_1c
    move/from16 v14, v18

    .line 759
    .line 760
    aget v5, v9, v2

    .line 761
    .line 762
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 763
    .line 764
    .line 765
    move-result-object v7

    .line 766
    check-cast v7, Ljava/util/List;

    .line 767
    .line 768
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->j(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 769
    .line 770
    .line 771
    goto/16 :goto_6

    .line 772
    .line 773
    :pswitch_1d
    move/from16 v14, v18

    .line 774
    .line 775
    aget v5, v9, v2

    .line 776
    .line 777
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 778
    .line 779
    .line 780
    move-result-object v7

    .line 781
    check-cast v7, Ljava/util/List;

    .line 782
    .line 783
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->n(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 784
    .line 785
    .line 786
    goto/16 :goto_6

    .line 787
    .line 788
    :pswitch_1e
    move/from16 v14, v18

    .line 789
    .line 790
    aget v5, v9, v2

    .line 791
    .line 792
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 793
    .line 794
    .line 795
    move-result-object v7

    .line 796
    check-cast v7, Ljava/util/List;

    .line 797
    .line 798
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->x(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 799
    .line 800
    .line 801
    goto/16 :goto_6

    .line 802
    .line 803
    :pswitch_1f
    move/from16 v14, v18

    .line 804
    .line 805
    aget v5, v9, v2

    .line 806
    .line 807
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 808
    .line 809
    .line 810
    move-result-object v7

    .line 811
    check-cast v7, Ljava/util/List;

    .line 812
    .line 813
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->p(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 814
    .line 815
    .line 816
    goto/16 :goto_6

    .line 817
    .line 818
    :pswitch_20
    move/from16 v14, v18

    .line 819
    .line 820
    aget v5, v9, v2

    .line 821
    .line 822
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 823
    .line 824
    .line 825
    move-result-object v7

    .line 826
    check-cast v7, Ljava/util/List;

    .line 827
    .line 828
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->l(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 829
    .line 830
    .line 831
    goto/16 :goto_6

    .line 832
    .line 833
    :pswitch_21
    move/from16 v14, v18

    .line 834
    .line 835
    aget v5, v9, v2

    .line 836
    .line 837
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 838
    .line 839
    .line 840
    move-result-object v7

    .line 841
    check-cast v7, Ljava/util/List;

    .line 842
    .line 843
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->f(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 844
    .line 845
    .line 846
    goto/16 :goto_6

    .line 847
    .line 848
    :pswitch_22
    aget v5, v9, v2

    .line 849
    .line 850
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 851
    .line 852
    .line 853
    move-result-object v7

    .line 854
    check-cast v7, Ljava/util/List;

    .line 855
    .line 856
    const/4 v14, 0x0

    .line 857
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->v(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 858
    .line 859
    .line 860
    :goto_8
    move v7, v14

    .line 861
    goto/16 :goto_f

    .line 862
    .line 863
    :pswitch_23
    const/4 v14, 0x0

    .line 864
    aget v5, v9, v2

    .line 865
    .line 866
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 867
    .line 868
    .line 869
    move-result-object v7

    .line 870
    check-cast v7, Ljava/util/List;

    .line 871
    .line 872
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->u(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 873
    .line 874
    .line 875
    goto :goto_8

    .line 876
    :pswitch_24
    const/4 v14, 0x0

    .line 877
    aget v5, v9, v2

    .line 878
    .line 879
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 880
    .line 881
    .line 882
    move-result-object v7

    .line 883
    check-cast v7, Ljava/util/List;

    .line 884
    .line 885
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->t(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 886
    .line 887
    .line 888
    goto :goto_8

    .line 889
    :pswitch_25
    const/4 v14, 0x0

    .line 890
    aget v5, v9, v2

    .line 891
    .line 892
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 893
    .line 894
    .line 895
    move-result-object v7

    .line 896
    check-cast v7, Ljava/util/List;

    .line 897
    .line 898
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->r(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 899
    .line 900
    .line 901
    goto :goto_8

    .line 902
    :pswitch_26
    const/4 v14, 0x0

    .line 903
    aget v5, v9, v2

    .line 904
    .line 905
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 906
    .line 907
    .line 908
    move-result-object v7

    .line 909
    check-cast v7, Ljava/util/List;

    .line 910
    .line 911
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->g(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 912
    .line 913
    .line 914
    goto :goto_8

    .line 915
    :pswitch_27
    const/4 v14, 0x0

    .line 916
    aget v5, v9, v2

    .line 917
    .line 918
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 919
    .line 920
    .line 921
    move-result-object v7

    .line 922
    check-cast v7, Ljava/util/List;

    .line 923
    .line 924
    invoke-static {v5, v7, v6, v14}, Lcom/google/android/gms/internal/measurement/h4;->w(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 925
    .line 926
    .line 927
    goto :goto_8

    .line 928
    :pswitch_28
    aget v5, v9, v2

    .line 929
    .line 930
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 931
    .line 932
    .line 933
    move-result-object v7

    .line 934
    check-cast v7, Ljava/util/List;

    .line 935
    .line 936
    if-eqz v7, :cond_4

    .line 937
    .line 938
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 939
    .line 940
    .line 941
    move-result v12

    .line 942
    if-nez v12, :cond_4

    .line 943
    .line 944
    move-object v12, v6

    .line 945
    check-cast v12, Lcom/google/android/gms/internal/measurement/g3;

    .line 946
    .line 947
    const/4 v14, 0x0

    .line 948
    :goto_9
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 949
    .line 950
    .line 951
    move-result v13

    .line 952
    if-ge v14, v13, :cond_4

    .line 953
    .line 954
    invoke-interface {v7, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 955
    .line 956
    .line 957
    move-result-object v13

    .line 958
    check-cast v13, Lcom/google/android/gms/internal/measurement/X2;

    .line 959
    .line 960
    iget-object v15, v12, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 961
    .line 962
    invoke-virtual {v15, v5, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->v1(ILcom/google/android/gms/internal/measurement/X2;)V

    .line 963
    .line 964
    .line 965
    add-int/lit8 v14, v14, 0x1

    .line 966
    .line 967
    goto :goto_9

    .line 968
    :pswitch_29
    aget v5, v9, v2

    .line 969
    .line 970
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 971
    .line 972
    .line 973
    move-result-object v12

    .line 974
    check-cast v12, Ljava/util/List;

    .line 975
    .line 976
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 977
    .line 978
    .line 979
    move-result-object v13

    .line 980
    if-eqz v12, :cond_7

    .line 981
    .line 982
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 983
    .line 984
    .line 985
    move-result v14

    .line 986
    if-nez v14, :cond_7

    .line 987
    .line 988
    move-object v14, v6

    .line 989
    check-cast v14, Lcom/google/android/gms/internal/measurement/g3;

    .line 990
    .line 991
    const/4 v15, 0x0

    .line 992
    :goto_a
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 993
    .line 994
    .line 995
    move-result v7

    .line 996
    if-ge v15, v7, :cond_7

    .line 997
    .line 998
    invoke-interface {v12, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 999
    .line 1000
    .line 1001
    move-result-object v7

    .line 1002
    check-cast v7, Lcom/google/android/gms/internal/measurement/T3;

    .line 1003
    .line 1004
    iget-object v0, v14, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1005
    .line 1006
    move/from16 v21, v2

    .line 1007
    .line 1008
    const/4 v2, 0x2

    .line 1009
    invoke-virtual {v0, v5, v2}, Lcom/google/android/gms/internal/measurement/e3$a;->F1(II)V

    .line 1010
    .line 1011
    .line 1012
    move-object v2, v7

    .line 1013
    check-cast v2, Lcom/google/android/gms/internal/measurement/Q2;

    .line 1014
    .line 1015
    invoke-virtual {v2, v13}, Lcom/google/android/gms/internal/measurement/Q2;->d(Lcom/google/android/gms/internal/measurement/f4;)I

    .line 1016
    .line 1017
    .line 1018
    move-result v2

    .line 1019
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/e3$a;->E1(I)V

    .line 1020
    .line 1021
    .line 1022
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/e3;->b:Lcom/google/android/gms/internal/measurement/g3;

    .line 1023
    .line 1024
    invoke-interface {v13, v7, v0}, Lcom/google/android/gms/internal/measurement/f4;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/measurement/D4;)V

    .line 1025
    .line 1026
    .line 1027
    add-int/lit8 v15, v15, 0x1

    .line 1028
    .line 1029
    move-object/from16 v0, p0

    .line 1030
    .line 1031
    move/from16 v2, v21

    .line 1032
    .line 1033
    goto :goto_a

    .line 1034
    :cond_7
    move/from16 v21, v2

    .line 1035
    .line 1036
    :cond_8
    move/from16 v2, v21

    .line 1037
    .line 1038
    goto/16 :goto_6

    .line 1039
    .line 1040
    :pswitch_2a
    move/from16 v21, v2

    .line 1041
    .line 1042
    aget v0, v9, v21

    .line 1043
    .line 1044
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v2

    .line 1048
    check-cast v2, Ljava/util/List;

    .line 1049
    .line 1050
    if-eqz v2, :cond_8

    .line 1051
    .line 1052
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 1053
    .line 1054
    .line 1055
    move-result v5

    .line 1056
    if-nez v5, :cond_8

    .line 1057
    .line 1058
    move-object v5, v6

    .line 1059
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 1060
    .line 1061
    instance-of v7, v2, Lcom/google/android/gms/internal/measurement/I3;

    .line 1062
    .line 1063
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1064
    .line 1065
    if-eqz v7, :cond_a

    .line 1066
    .line 1067
    move-object v7, v2

    .line 1068
    check-cast v7, Lcom/google/android/gms/internal/measurement/I3;

    .line 1069
    .line 1070
    const/4 v14, 0x0

    .line 1071
    :goto_b
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 1072
    .line 1073
    .line 1074
    move-result v12

    .line 1075
    if-ge v14, v12, :cond_8

    .line 1076
    .line 1077
    invoke-interface {v7}, Lcom/google/android/gms/internal/measurement/I3;->a()Ljava/lang/Object;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v12

    .line 1081
    instance-of v13, v12, Ljava/lang/String;

    .line 1082
    .line 1083
    if-eqz v13, :cond_9

    .line 1084
    .line 1085
    check-cast v12, Ljava/lang/String;

    .line 1086
    .line 1087
    invoke-virtual {v5, v0, v12}, Lcom/google/android/gms/internal/measurement/e3$a;->w1(ILjava/lang/String;)V

    .line 1088
    .line 1089
    .line 1090
    goto :goto_c

    .line 1091
    :cond_9
    check-cast v12, Lcom/google/android/gms/internal/measurement/X2;

    .line 1092
    .line 1093
    invoke-virtual {v5, v0, v12}, Lcom/google/android/gms/internal/measurement/e3$a;->v1(ILcom/google/android/gms/internal/measurement/X2;)V

    .line 1094
    .line 1095
    .line 1096
    :goto_c
    add-int/lit8 v14, v14, 0x1

    .line 1097
    .line 1098
    goto :goto_b

    .line 1099
    :cond_a
    const/4 v14, 0x0

    .line 1100
    :goto_d
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 1101
    .line 1102
    .line 1103
    move-result v7

    .line 1104
    if-ge v14, v7, :cond_8

    .line 1105
    .line 1106
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v7

    .line 1110
    check-cast v7, Ljava/lang/String;

    .line 1111
    .line 1112
    invoke-virtual {v5, v0, v7}, Lcom/google/android/gms/internal/measurement/e3$a;->w1(ILjava/lang/String;)V

    .line 1113
    .line 1114
    .line 1115
    add-int/lit8 v14, v14, 0x1

    .line 1116
    .line 1117
    goto :goto_d

    .line 1118
    :pswitch_2b
    move/from16 v21, v2

    .line 1119
    .line 1120
    aget v0, v9, v21

    .line 1121
    .line 1122
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v2

    .line 1126
    check-cast v2, Ljava/util/List;

    .line 1127
    .line 1128
    const/4 v7, 0x0

    .line 1129
    invoke-static {v0, v2, v6, v7}, Lcom/google/android/gms/internal/measurement/h4;->a(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 1130
    .line 1131
    .line 1132
    :goto_e
    move/from16 v2, v21

    .line 1133
    .line 1134
    goto/16 :goto_f

    .line 1135
    .line 1136
    :pswitch_2c
    move/from16 v21, v2

    .line 1137
    .line 1138
    const/4 v7, 0x0

    .line 1139
    aget v0, v9, v21

    .line 1140
    .line 1141
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v2

    .line 1145
    check-cast v2, Ljava/util/List;

    .line 1146
    .line 1147
    invoke-static {v0, v2, v6, v7}, Lcom/google/android/gms/internal/measurement/h4;->h(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 1148
    .line 1149
    .line 1150
    goto :goto_e

    .line 1151
    :pswitch_2d
    move/from16 v21, v2

    .line 1152
    .line 1153
    const/4 v7, 0x0

    .line 1154
    aget v0, v9, v21

    .line 1155
    .line 1156
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v2

    .line 1160
    check-cast v2, Ljava/util/List;

    .line 1161
    .line 1162
    invoke-static {v0, v2, v6, v7}, Lcom/google/android/gms/internal/measurement/h4;->j(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 1163
    .line 1164
    .line 1165
    goto :goto_e

    .line 1166
    :pswitch_2e
    move/from16 v21, v2

    .line 1167
    .line 1168
    const/4 v7, 0x0

    .line 1169
    aget v0, v9, v21

    .line 1170
    .line 1171
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v2

    .line 1175
    check-cast v2, Ljava/util/List;

    .line 1176
    .line 1177
    invoke-static {v0, v2, v6, v7}, Lcom/google/android/gms/internal/measurement/h4;->n(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 1178
    .line 1179
    .line 1180
    goto :goto_e

    .line 1181
    :pswitch_2f
    move/from16 v21, v2

    .line 1182
    .line 1183
    const/4 v7, 0x0

    .line 1184
    aget v0, v9, v21

    .line 1185
    .line 1186
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1187
    .line 1188
    .line 1189
    move-result-object v2

    .line 1190
    check-cast v2, Ljava/util/List;

    .line 1191
    .line 1192
    invoke-static {v0, v2, v6, v7}, Lcom/google/android/gms/internal/measurement/h4;->x(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 1193
    .line 1194
    .line 1195
    goto :goto_e

    .line 1196
    :pswitch_30
    move/from16 v21, v2

    .line 1197
    .line 1198
    const/4 v7, 0x0

    .line 1199
    aget v0, v9, v21

    .line 1200
    .line 1201
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v2

    .line 1205
    check-cast v2, Ljava/util/List;

    .line 1206
    .line 1207
    invoke-static {v0, v2, v6, v7}, Lcom/google/android/gms/internal/measurement/h4;->p(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 1208
    .line 1209
    .line 1210
    goto :goto_e

    .line 1211
    :pswitch_31
    move/from16 v21, v2

    .line 1212
    .line 1213
    const/4 v7, 0x0

    .line 1214
    aget v0, v9, v21

    .line 1215
    .line 1216
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v2

    .line 1220
    check-cast v2, Ljava/util/List;

    .line 1221
    .line 1222
    invoke-static {v0, v2, v6, v7}, Lcom/google/android/gms/internal/measurement/h4;->l(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 1223
    .line 1224
    .line 1225
    goto :goto_e

    .line 1226
    :pswitch_32
    move/from16 v21, v2

    .line 1227
    .line 1228
    const/4 v7, 0x0

    .line 1229
    aget v0, v9, v21

    .line 1230
    .line 1231
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v2

    .line 1235
    check-cast v2, Ljava/util/List;

    .line 1236
    .line 1237
    invoke-static {v0, v2, v6, v7}, Lcom/google/android/gms/internal/measurement/h4;->f(ILjava/util/List;Lcom/google/android/gms/internal/measurement/D4;Z)V

    .line 1238
    .line 1239
    .line 1240
    goto :goto_e

    .line 1241
    :pswitch_33
    const/4 v7, 0x0

    .line 1242
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1243
    .line 1244
    .line 1245
    move-result v5

    .line 1246
    if-eqz v5, :cond_c

    .line 1247
    .line 1248
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v5

    .line 1252
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 1253
    .line 1254
    .line 1255
    move-result-object v12

    .line 1256
    move-object v13, v6

    .line 1257
    check-cast v13, Lcom/google/android/gms/internal/measurement/g3;

    .line 1258
    .line 1259
    invoke-virtual {v13, v14, v5, v12}, Lcom/google/android/gms/internal/measurement/g3;->a(ILjava/lang/Object;Lcom/google/android/gms/internal/measurement/f4;)V

    .line 1260
    .line 1261
    .line 1262
    goto/16 :goto_f

    .line 1263
    .line 1264
    :pswitch_34
    const/4 v7, 0x0

    .line 1265
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1266
    .line 1267
    .line 1268
    move-result v5

    .line 1269
    if-eqz v5, :cond_c

    .line 1270
    .line 1271
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1272
    .line 1273
    .line 1274
    move-result-wide v12

    .line 1275
    move-object v0, v6

    .line 1276
    check-cast v0, Lcom/google/android/gms/internal/measurement/g3;

    .line 1277
    .line 1278
    const/16 v18, 0x1

    .line 1279
    .line 1280
    shl-long v15, v12, v18

    .line 1281
    .line 1282
    shr-long v12, v12, v19

    .line 1283
    .line 1284
    xor-long/2addr v12, v15

    .line 1285
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1286
    .line 1287
    invoke-virtual {v0, v14, v12, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->C1(IJ)V

    .line 1288
    .line 1289
    .line 1290
    goto/16 :goto_f

    .line 1291
    .line 1292
    :pswitch_35
    const/4 v7, 0x0

    .line 1293
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1294
    .line 1295
    .line 1296
    move-result v5

    .line 1297
    if-eqz v5, :cond_c

    .line 1298
    .line 1299
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1300
    .line 1301
    .line 1302
    move-result v0

    .line 1303
    move-object v5, v6

    .line 1304
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 1305
    .line 1306
    shl-int/lit8 v12, v0, 0x1

    .line 1307
    .line 1308
    shr-int/lit8 v0, v0, 0x1f

    .line 1309
    .line 1310
    xor-int/2addr v0, v12

    .line 1311
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1312
    .line 1313
    invoke-virtual {v5, v14, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->G1(II)V

    .line 1314
    .line 1315
    .line 1316
    goto/16 :goto_f

    .line 1317
    .line 1318
    :pswitch_36
    const/4 v7, 0x0

    .line 1319
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1320
    .line 1321
    .line 1322
    move-result v5

    .line 1323
    if-eqz v5, :cond_c

    .line 1324
    .line 1325
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1326
    .line 1327
    .line 1328
    move-result-wide v12

    .line 1329
    move-object v0, v6

    .line 1330
    check-cast v0, Lcom/google/android/gms/internal/measurement/g3;

    .line 1331
    .line 1332
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1333
    .line 1334
    invoke-virtual {v0, v14, v12, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->u1(IJ)V

    .line 1335
    .line 1336
    .line 1337
    goto/16 :goto_f

    .line 1338
    .line 1339
    :pswitch_37
    const/4 v7, 0x0

    .line 1340
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1341
    .line 1342
    .line 1343
    move-result v5

    .line 1344
    if-eqz v5, :cond_c

    .line 1345
    .line 1346
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1347
    .line 1348
    .line 1349
    move-result v0

    .line 1350
    move-object v5, v6

    .line 1351
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 1352
    .line 1353
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1354
    .line 1355
    invoke-virtual {v5, v14, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->t1(II)V

    .line 1356
    .line 1357
    .line 1358
    goto/16 :goto_f

    .line 1359
    .line 1360
    :pswitch_38
    const/4 v7, 0x0

    .line 1361
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1362
    .line 1363
    .line 1364
    move-result v5

    .line 1365
    if-eqz v5, :cond_c

    .line 1366
    .line 1367
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1368
    .line 1369
    .line 1370
    move-result v0

    .line 1371
    move-object v5, v6

    .line 1372
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 1373
    .line 1374
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1375
    .line 1376
    invoke-virtual {v5, v14, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->B1(II)V

    .line 1377
    .line 1378
    .line 1379
    goto/16 :goto_f

    .line 1380
    .line 1381
    :pswitch_39
    const/4 v7, 0x0

    .line 1382
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1383
    .line 1384
    .line 1385
    move-result v5

    .line 1386
    if-eqz v5, :cond_c

    .line 1387
    .line 1388
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1389
    .line 1390
    .line 1391
    move-result v0

    .line 1392
    move-object v5, v6

    .line 1393
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 1394
    .line 1395
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1396
    .line 1397
    invoke-virtual {v5, v14, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->G1(II)V

    .line 1398
    .line 1399
    .line 1400
    goto/16 :goto_f

    .line 1401
    .line 1402
    :pswitch_3a
    const/4 v7, 0x0

    .line 1403
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1404
    .line 1405
    .line 1406
    move-result v5

    .line 1407
    if-eqz v5, :cond_c

    .line 1408
    .line 1409
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1410
    .line 1411
    .line 1412
    move-result-object v0

    .line 1413
    check-cast v0, Lcom/google/android/gms/internal/measurement/X2;

    .line 1414
    .line 1415
    move-object v5, v6

    .line 1416
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 1417
    .line 1418
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1419
    .line 1420
    invoke-virtual {v5, v14, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->v1(ILcom/google/android/gms/internal/measurement/X2;)V

    .line 1421
    .line 1422
    .line 1423
    goto/16 :goto_f

    .line 1424
    .line 1425
    :pswitch_3b
    const/4 v7, 0x0

    .line 1426
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1427
    .line 1428
    .line 1429
    move-result v5

    .line 1430
    if-eqz v5, :cond_c

    .line 1431
    .line 1432
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1433
    .line 1434
    .line 1435
    move-result-object v5

    .line 1436
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v12

    .line 1440
    move-object v13, v6

    .line 1441
    check-cast v13, Lcom/google/android/gms/internal/measurement/g3;

    .line 1442
    .line 1443
    check-cast v5, Lcom/google/android/gms/internal/measurement/T3;

    .line 1444
    .line 1445
    iget-object v13, v13, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1446
    .line 1447
    const/4 v15, 0x2

    .line 1448
    invoke-virtual {v13, v14, v15}, Lcom/google/android/gms/internal/measurement/e3$a;->F1(II)V

    .line 1449
    .line 1450
    .line 1451
    move-object v14, v5

    .line 1452
    check-cast v14, Lcom/google/android/gms/internal/measurement/Q2;

    .line 1453
    .line 1454
    invoke-virtual {v14, v12}, Lcom/google/android/gms/internal/measurement/Q2;->d(Lcom/google/android/gms/internal/measurement/f4;)I

    .line 1455
    .line 1456
    .line 1457
    move-result v14

    .line 1458
    invoke-virtual {v13, v14}, Lcom/google/android/gms/internal/measurement/e3$a;->E1(I)V

    .line 1459
    .line 1460
    .line 1461
    iget-object v13, v13, Lcom/google/android/gms/internal/measurement/e3;->b:Lcom/google/android/gms/internal/measurement/g3;

    .line 1462
    .line 1463
    invoke-interface {v12, v5, v13}, Lcom/google/android/gms/internal/measurement/f4;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/measurement/D4;)V

    .line 1464
    .line 1465
    .line 1466
    goto/16 :goto_f

    .line 1467
    .line 1468
    :pswitch_3c
    const/4 v7, 0x0

    .line 1469
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1470
    .line 1471
    .line 1472
    move-result v5

    .line 1473
    if-eqz v5, :cond_c

    .line 1474
    .line 1475
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1476
    .line 1477
    .line 1478
    move-result-object v0

    .line 1479
    instance-of v5, v0, Ljava/lang/String;

    .line 1480
    .line 1481
    if-eqz v5, :cond_b

    .line 1482
    .line 1483
    check-cast v0, Ljava/lang/String;

    .line 1484
    .line 1485
    move-object v5, v6

    .line 1486
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 1487
    .line 1488
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1489
    .line 1490
    invoke-virtual {v5, v14, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->w1(ILjava/lang/String;)V

    .line 1491
    .line 1492
    .line 1493
    goto/16 :goto_f

    .line 1494
    .line 1495
    :cond_b
    check-cast v0, Lcom/google/android/gms/internal/measurement/X2;

    .line 1496
    .line 1497
    move-object v5, v6

    .line 1498
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 1499
    .line 1500
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1501
    .line 1502
    invoke-virtual {v5, v14, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->v1(ILcom/google/android/gms/internal/measurement/X2;)V

    .line 1503
    .line 1504
    .line 1505
    goto/16 :goto_f

    .line 1506
    .line 1507
    :pswitch_3d
    const/4 v7, 0x0

    .line 1508
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1509
    .line 1510
    .line 1511
    move-result v5

    .line 1512
    if-eqz v5, :cond_c

    .line 1513
    .line 1514
    sget-object v0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 1515
    .line 1516
    invoke-virtual {v0, v12, v13, v1}, Lcom/google/android/gms/internal/measurement/q4$b;->i(JLjava/lang/Object;)Z

    .line 1517
    .line 1518
    .line 1519
    move-result v0

    .line 1520
    move-object v5, v6

    .line 1521
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 1522
    .line 1523
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1524
    .line 1525
    invoke-virtual {v5, v14, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->x1(IZ)V

    .line 1526
    .line 1527
    .line 1528
    goto/16 :goto_f

    .line 1529
    .line 1530
    :pswitch_3e
    const/4 v7, 0x0

    .line 1531
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1532
    .line 1533
    .line 1534
    move-result v5

    .line 1535
    if-eqz v5, :cond_c

    .line 1536
    .line 1537
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1538
    .line 1539
    .line 1540
    move-result v0

    .line 1541
    move-object v5, v6

    .line 1542
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 1543
    .line 1544
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1545
    .line 1546
    invoke-virtual {v5, v14, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->t1(II)V

    .line 1547
    .line 1548
    .line 1549
    goto/16 :goto_f

    .line 1550
    .line 1551
    :pswitch_3f
    const/4 v7, 0x0

    .line 1552
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1553
    .line 1554
    .line 1555
    move-result v5

    .line 1556
    if-eqz v5, :cond_c

    .line 1557
    .line 1558
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1559
    .line 1560
    .line 1561
    move-result-wide v12

    .line 1562
    move-object v0, v6

    .line 1563
    check-cast v0, Lcom/google/android/gms/internal/measurement/g3;

    .line 1564
    .line 1565
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1566
    .line 1567
    invoke-virtual {v0, v14, v12, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->u1(IJ)V

    .line 1568
    .line 1569
    .line 1570
    goto/16 :goto_f

    .line 1571
    .line 1572
    :pswitch_40
    const/4 v7, 0x0

    .line 1573
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1574
    .line 1575
    .line 1576
    move-result v5

    .line 1577
    if-eqz v5, :cond_c

    .line 1578
    .line 1579
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1580
    .line 1581
    .line 1582
    move-result v0

    .line 1583
    move-object v5, v6

    .line 1584
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 1585
    .line 1586
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1587
    .line 1588
    invoke-virtual {v5, v14, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->B1(II)V

    .line 1589
    .line 1590
    .line 1591
    goto :goto_f

    .line 1592
    :pswitch_41
    const/4 v7, 0x0

    .line 1593
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1594
    .line 1595
    .line 1596
    move-result v5

    .line 1597
    if-eqz v5, :cond_c

    .line 1598
    .line 1599
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1600
    .line 1601
    .line 1602
    move-result-wide v12

    .line 1603
    move-object v0, v6

    .line 1604
    check-cast v0, Lcom/google/android/gms/internal/measurement/g3;

    .line 1605
    .line 1606
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1607
    .line 1608
    invoke-virtual {v0, v14, v12, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->C1(IJ)V

    .line 1609
    .line 1610
    .line 1611
    goto :goto_f

    .line 1612
    :pswitch_42
    const/4 v7, 0x0

    .line 1613
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1614
    .line 1615
    .line 1616
    move-result v5

    .line 1617
    if-eqz v5, :cond_c

    .line 1618
    .line 1619
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1620
    .line 1621
    .line 1622
    move-result-wide v12

    .line 1623
    move-object v0, v6

    .line 1624
    check-cast v0, Lcom/google/android/gms/internal/measurement/g3;

    .line 1625
    .line 1626
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1627
    .line 1628
    invoke-virtual {v0, v14, v12, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->C1(IJ)V

    .line 1629
    .line 1630
    .line 1631
    goto :goto_f

    .line 1632
    :pswitch_43
    const/4 v7, 0x0

    .line 1633
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1634
    .line 1635
    .line 1636
    move-result v5

    .line 1637
    if-eqz v5, :cond_c

    .line 1638
    .line 1639
    sget-object v0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 1640
    .line 1641
    invoke-virtual {v0, v12, v13, v1}, Lcom/google/android/gms/internal/measurement/q4$b;->h(JLjava/lang/Object;)F

    .line 1642
    .line 1643
    .line 1644
    move-result v0

    .line 1645
    move-object v5, v6

    .line 1646
    check-cast v5, Lcom/google/android/gms/internal/measurement/g3;

    .line 1647
    .line 1648
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1649
    .line 1650
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1651
    .line 1652
    .line 1653
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 1654
    .line 1655
    .line 1656
    move-result v0

    .line 1657
    invoke-virtual {v5, v14, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->t1(II)V

    .line 1658
    .line 1659
    .line 1660
    goto :goto_f

    .line 1661
    :pswitch_44
    const/4 v7, 0x0

    .line 1662
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/W3;->s(Ljava/lang/Object;IIII)Z

    .line 1663
    .line 1664
    .line 1665
    move-result v5

    .line 1666
    if-eqz v5, :cond_c

    .line 1667
    .line 1668
    sget-object v0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 1669
    .line 1670
    invoke-virtual {v0, v12, v13, v1}, Lcom/google/android/gms/internal/measurement/q4$b;->a(JLjava/lang/Object;)D

    .line 1671
    .line 1672
    .line 1673
    move-result-wide v12

    .line 1674
    move-object v0, v6

    .line 1675
    check-cast v0, Lcom/google/android/gms/internal/measurement/g3;

    .line 1676
    .line 1677
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 1678
    .line 1679
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1680
    .line 1681
    .line 1682
    invoke-static {v12, v13}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 1683
    .line 1684
    .line 1685
    move-result-wide v12

    .line 1686
    invoke-virtual {v0, v14, v12, v13}, Lcom/google/android/gms/internal/measurement/e3$a;->u1(IJ)V

    .line 1687
    .line 1688
    .line 1689
    :cond_c
    :goto_f
    add-int/lit8 v2, v2, 0x3

    .line 1690
    .line 1691
    move-object/from16 v0, p0

    .line 1692
    .line 1693
    move-object/from16 v7, v20

    .line 1694
    .line 1695
    goto/16 :goto_2

    .line 1696
    .line 1697
    :cond_d
    move-object/from16 v20, v7

    .line 1698
    .line 1699
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1700
    .line 1701
    .line 1702
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1703
    .line 1704
    .line 1705
    move-result-object v0

    .line 1706
    check-cast v0, Lcom/google/android/gms/internal/measurement/t3$c;

    .line 1707
    .line 1708
    new-instance v0, Ljava/lang/NoSuchMethodError;

    .line 1709
    .line 1710
    invoke-direct {v0}, Ljava/lang/NoSuchMethodError;-><init>()V

    .line 1711
    .line 1712
    .line 1713
    throw v0

    .line 1714
    :cond_e
    move-object/from16 v20, v7

    .line 1715
    .line 1716
    if-nez v8, :cond_f

    .line 1717
    .line 1718
    move-object v0, v1

    .line 1719
    check-cast v0, Lcom/google/android/gms/internal/measurement/t3;

    .line 1720
    .line 1721
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 1722
    .line 1723
    invoke-virtual {v0, v6}, Lcom/google/android/gms/internal/measurement/o4;->d(Lcom/google/android/gms/internal/measurement/D4;)V

    .line 1724
    .line 1725
    .line 1726
    return-void

    .line 1727
    :cond_f
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1728
    .line 1729
    .line 1730
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1731
    .line 1732
    .line 1733
    move-result-object v0

    .line 1734
    check-cast v0, Lcom/google/android/gms/internal/measurement/t3$c;

    .line 1735
    .line 1736
    new-instance v0, Ljava/lang/NoSuchMethodError;

    .line 1737
    .line 1738
    invoke-direct {v0}, Ljava/lang/NoSuchMethodError;-><init>()V

    .line 1739
    .line 1740
    .line 1741
    throw v0

    .line 1742
    nop

    .line 1743
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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

.method public final g(Ljava/lang/Object;[BIILcom/google/android/gms/internal/measurement/W2;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BII",
            "Lcom/google/android/gms/internal/measurement/W2;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v6, p5

    .line 8
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/gms/internal/measurement/W3;->k(Ljava/lang/Object;[BIIILcom/google/android/gms/internal/measurement/W2;)I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final h(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;)Z
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    const/4 v4, 0x1

    .line 7
    if-ge v3, v1, :cond_3

    .line 8
    .line 9
    invoke-virtual {p0, v3}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 10
    .line 11
    .line 12
    move-result v5

    .line 13
    const v6, 0xfffff

    .line 14
    .line 15
    .line 16
    and-int v7, v5, v6

    .line 17
    .line 18
    int-to-long v7, v7

    .line 19
    const/high16 v9, 0xff00000

    .line 20
    .line 21
    and-int/2addr v5, v9

    .line 22
    ushr-int/lit8 v5, v5, 0x14

    .line 23
    .line 24
    packed-switch v5, :pswitch_data_0

    .line 25
    .line 26
    .line 27
    goto/16 :goto_2

    .line 28
    .line 29
    :pswitch_0
    add-int/lit8 v5, v3, 0x2

    .line 30
    .line 31
    aget v5, v0, v5

    .line 32
    .line 33
    and-int/2addr v5, v6

    .line 34
    int-to-long v5, v5

    .line 35
    sget-object v9, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 36
    .line 37
    invoke-virtual {v9, v5, v6, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 38
    .line 39
    .line 40
    move-result v10

    .line 41
    invoke-virtual {v9, v5, v6, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-ne v10, v5, :cond_0

    .line 46
    .line 47
    invoke-static {v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/measurement/h4;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-nez v5, :cond_1

    .line 60
    .line 61
    :cond_0
    :goto_1
    move v4, v2

    .line 62
    goto/16 :goto_2

    .line 63
    .line 64
    :pswitch_1
    invoke-static {v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/h4;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    goto/16 :goto_2

    .line 77
    .line 78
    :pswitch_2
    invoke-static {v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/h4;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    goto/16 :goto_2

    .line 91
    .line 92
    :pswitch_3
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    if-eqz v5, :cond_0

    .line 97
    .line 98
    invoke-static {v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/measurement/h4;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    if-nez v5, :cond_1

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :pswitch_4
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_0

    .line 118
    .line 119
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 120
    .line 121
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 122
    .line 123
    .line 124
    move-result-wide v9

    .line 125
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 126
    .line 127
    .line 128
    move-result-wide v5

    .line 129
    cmp-long v5, v9, v5

    .line 130
    .line 131
    if-eqz v5, :cond_1

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :pswitch_5
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    if-eqz v5, :cond_0

    .line 139
    .line 140
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 141
    .line 142
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 143
    .line 144
    .line 145
    move-result v6

    .line 146
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-eq v6, v5, :cond_1

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :pswitch_6
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    if-eqz v5, :cond_0

    .line 158
    .line 159
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 160
    .line 161
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 162
    .line 163
    .line 164
    move-result-wide v9

    .line 165
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 166
    .line 167
    .line 168
    move-result-wide v5

    .line 169
    cmp-long v5, v9, v5

    .line 170
    .line 171
    if-eqz v5, :cond_1

    .line 172
    .line 173
    goto :goto_1

    .line 174
    :pswitch_7
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    if-eqz v5, :cond_0

    .line 179
    .line 180
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 181
    .line 182
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 187
    .line 188
    .line 189
    move-result v5

    .line 190
    if-eq v6, v5, :cond_1

    .line 191
    .line 192
    goto/16 :goto_1

    .line 193
    .line 194
    :pswitch_8
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 195
    .line 196
    .line 197
    move-result v5

    .line 198
    if-eqz v5, :cond_0

    .line 199
    .line 200
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 201
    .line 202
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 203
    .line 204
    .line 205
    move-result v6

    .line 206
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    if-eq v6, v5, :cond_1

    .line 211
    .line 212
    goto/16 :goto_1

    .line 213
    .line 214
    :pswitch_9
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 215
    .line 216
    .line 217
    move-result v5

    .line 218
    if-eqz v5, :cond_0

    .line 219
    .line 220
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 221
    .line 222
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 223
    .line 224
    .line 225
    move-result v6

    .line 226
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 227
    .line 228
    .line 229
    move-result v5

    .line 230
    if-eq v6, v5, :cond_1

    .line 231
    .line 232
    goto/16 :goto_1

    .line 233
    .line 234
    :pswitch_a
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 235
    .line 236
    .line 237
    move-result v5

    .line 238
    if-eqz v5, :cond_0

    .line 239
    .line 240
    invoke-static {v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/measurement/h4;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v5

    .line 252
    if-nez v5, :cond_1

    .line 253
    .line 254
    goto/16 :goto_1

    .line 255
    .line 256
    :pswitch_b
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 257
    .line 258
    .line 259
    move-result v5

    .line 260
    if-eqz v5, :cond_0

    .line 261
    .line 262
    invoke-static {v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v6

    .line 270
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/measurement/h4;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v5

    .line 274
    if-nez v5, :cond_1

    .line 275
    .line 276
    goto/16 :goto_1

    .line 277
    .line 278
    :pswitch_c
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 279
    .line 280
    .line 281
    move-result v5

    .line 282
    if-eqz v5, :cond_0

    .line 283
    .line 284
    invoke-static {v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v5

    .line 288
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v6

    .line 292
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/measurement/h4;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v5

    .line 296
    if-nez v5, :cond_1

    .line 297
    .line 298
    goto/16 :goto_1

    .line 299
    .line 300
    :pswitch_d
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 301
    .line 302
    .line 303
    move-result v5

    .line 304
    if-eqz v5, :cond_0

    .line 305
    .line 306
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 307
    .line 308
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->i(JLjava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v6

    .line 312
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->i(JLjava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v5

    .line 316
    if-eq v6, v5, :cond_1

    .line 317
    .line 318
    goto/16 :goto_1

    .line 319
    .line 320
    :pswitch_e
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 321
    .line 322
    .line 323
    move-result v5

    .line 324
    if-eqz v5, :cond_0

    .line 325
    .line 326
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 327
    .line 328
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 329
    .line 330
    .line 331
    move-result v6

    .line 332
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 333
    .line 334
    .line 335
    move-result v5

    .line 336
    if-eq v6, v5, :cond_1

    .line 337
    .line 338
    goto/16 :goto_1

    .line 339
    .line 340
    :pswitch_f
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 341
    .line 342
    .line 343
    move-result v5

    .line 344
    if-eqz v5, :cond_0

    .line 345
    .line 346
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 347
    .line 348
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 349
    .line 350
    .line 351
    move-result-wide v9

    .line 352
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 353
    .line 354
    .line 355
    move-result-wide v5

    .line 356
    cmp-long v5, v9, v5

    .line 357
    .line 358
    if-eqz v5, :cond_1

    .line 359
    .line 360
    goto/16 :goto_1

    .line 361
    .line 362
    :pswitch_10
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 363
    .line 364
    .line 365
    move-result v5

    .line 366
    if-eqz v5, :cond_0

    .line 367
    .line 368
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 369
    .line 370
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 371
    .line 372
    .line 373
    move-result v6

    .line 374
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 375
    .line 376
    .line 377
    move-result v5

    .line 378
    if-eq v6, v5, :cond_1

    .line 379
    .line 380
    goto/16 :goto_1

    .line 381
    .line 382
    :pswitch_11
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 383
    .line 384
    .line 385
    move-result v5

    .line 386
    if-eqz v5, :cond_0

    .line 387
    .line 388
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 389
    .line 390
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 391
    .line 392
    .line 393
    move-result-wide v9

    .line 394
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 395
    .line 396
    .line 397
    move-result-wide v5

    .line 398
    cmp-long v5, v9, v5

    .line 399
    .line 400
    if-eqz v5, :cond_1

    .line 401
    .line 402
    goto/16 :goto_1

    .line 403
    .line 404
    :pswitch_12
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 405
    .line 406
    .line 407
    move-result v5

    .line 408
    if-eqz v5, :cond_0

    .line 409
    .line 410
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 411
    .line 412
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 413
    .line 414
    .line 415
    move-result-wide v9

    .line 416
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 417
    .line 418
    .line 419
    move-result-wide v5

    .line 420
    cmp-long v5, v9, v5

    .line 421
    .line 422
    if-eqz v5, :cond_1

    .line 423
    .line 424
    goto/16 :goto_1

    .line 425
    .line 426
    :pswitch_13
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 427
    .line 428
    .line 429
    move-result v5

    .line 430
    if-eqz v5, :cond_0

    .line 431
    .line 432
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 433
    .line 434
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->h(JLjava/lang/Object;)F

    .line 435
    .line 436
    .line 437
    move-result v6

    .line 438
    invoke-static {v6}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 439
    .line 440
    .line 441
    move-result v6

    .line 442
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->h(JLjava/lang/Object;)F

    .line 443
    .line 444
    .line 445
    move-result v5

    .line 446
    invoke-static {v5}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 447
    .line 448
    .line 449
    move-result v5

    .line 450
    if-eq v6, v5, :cond_1

    .line 451
    .line 452
    goto/16 :goto_1

    .line 453
    .line 454
    :pswitch_14
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/android/gms/internal/measurement/W3;->A(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;I)Z

    .line 455
    .line 456
    .line 457
    move-result v5

    .line 458
    if-eqz v5, :cond_0

    .line 459
    .line 460
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 461
    .line 462
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->a(JLjava/lang/Object;)D

    .line 463
    .line 464
    .line 465
    move-result-wide v9

    .line 466
    invoke-static {v9, v10}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 467
    .line 468
    .line 469
    move-result-wide v9

    .line 470
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->a(JLjava/lang/Object;)D

    .line 471
    .line 472
    .line 473
    move-result-wide v5

    .line 474
    invoke-static {v5, v6}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 475
    .line 476
    .line 477
    move-result-wide v5

    .line 478
    cmp-long v5, v9, v5

    .line 479
    .line 480
    if-eqz v5, :cond_1

    .line 481
    .line 482
    goto/16 :goto_1

    .line 483
    .line 484
    :cond_1
    :goto_2
    if-nez v4, :cond_2

    .line 485
    .line 486
    goto :goto_3

    .line 487
    :cond_2
    add-int/lit8 v3, v3, 0x3

    .line 488
    .line 489
    goto/16 :goto_0

    .line 490
    .line 491
    :cond_3
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 492
    .line 493
    iget-object v1, p2, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 494
    .line 495
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/measurement/o4;->equals(Ljava/lang/Object;)Z

    .line 496
    .line 497
    .line 498
    move-result v0

    .line 499
    if-nez v0, :cond_4

    .line 500
    .line 501
    :goto_3
    return v2

    .line 502
    :cond_4
    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/W3;->f:Z

    .line 503
    .line 504
    if-eqz v0, :cond_5

    .line 505
    .line 506
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->j:Lcom/google/android/gms/internal/measurement/k3;

    .line 507
    .line 508
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 509
    .line 510
    .line 511
    check-cast p1, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 512
    .line 513
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 514
    .line 515
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 516
    .line 517
    .line 518
    check-cast p2, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 519
    .line 520
    iget-object p0, p2, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 521
    .line 522
    invoke-virtual {p1, p0}, Lcom/google/android/gms/internal/measurement/m3;->equals(Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    move-result p0

    .line 526
    return p0

    .line 527
    :cond_5
    return v4

    .line 528
    nop

    .line 529
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final i(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/W3;->F(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_a

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 12
    .line 13
    array-length v2, v1

    .line 14
    if-ge v0, v2, :cond_8

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const v3, 0xfffff

    .line 21
    .line 22
    .line 23
    and-int v4, v2, v3

    .line 24
    .line 25
    int-to-long v7, v4

    .line 26
    aget v4, v1, v0

    .line 27
    .line 28
    const/high16 v5, 0xff00000

    .line 29
    .line 30
    and-int/2addr v2, v5

    .line 31
    ushr-int/lit8 v2, v2, 0x14

    .line 32
    .line 33
    packed-switch v2, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    :cond_0
    :goto_1
    move-object v6, p1

    .line 37
    goto/16 :goto_3

    .line 38
    .line 39
    :pswitch_0
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->u(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :pswitch_1
    invoke-virtual {p0, v4, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_0

    .line 48
    .line 49
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {v7, v8, p1, v2}, Lcom/google/android/gms/internal/measurement/q4;->c(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v2, v0, 0x2

    .line 57
    .line 58
    aget v1, v1, v2

    .line 59
    .line 60
    and-int/2addr v1, v3

    .line 61
    int-to-long v1, v1

    .line 62
    invoke-static {v4, v1, v2, p1}, Lcom/google/android/gms/internal/measurement/q4;->b(IJLjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :pswitch_2
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->u(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :pswitch_3
    invoke-virtual {p0, v4, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_0

    .line 75
    .line 76
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-static {v7, v8, p1, v2}, Lcom/google/android/gms/internal/measurement/q4;->c(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    add-int/lit8 v2, v0, 0x2

    .line 84
    .line 85
    aget v1, v1, v2

    .line 86
    .line 87
    and-int/2addr v1, v3

    .line 88
    int-to-long v1, v1

    .line 89
    invoke-static {v4, v1, v2, p1}, Lcom/google/android/gms/internal/measurement/q4;->b(IJLjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :pswitch_4
    invoke-static {v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    check-cast v1, Lcom/google/android/gms/internal/measurement/Q3;

    .line 102
    .line 103
    check-cast v2, Lcom/google/android/gms/internal/measurement/Q3;

    .line 104
    .line 105
    invoke-virtual {v2}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    if-nez v3, :cond_3

    .line 110
    .line 111
    iget-boolean v3, v1, Lcom/google/android/gms/internal/measurement/Q3;->a:Z

    .line 112
    .line 113
    if-nez v3, :cond_2

    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-eqz v3, :cond_1

    .line 120
    .line 121
    new-instance v1, Lcom/google/android/gms/internal/measurement/Q3;

    .line 122
    .line 123
    invoke-direct {v1}, Lcom/google/android/gms/internal/measurement/Q3;-><init>()V

    .line 124
    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_1
    new-instance v3, Lcom/google/android/gms/internal/measurement/Q3;

    .line 128
    .line 129
    invoke-direct {v3, v1}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    .line 130
    .line 131
    .line 132
    const/4 v1, 0x1

    .line 133
    iput-boolean v1, v3, Lcom/google/android/gms/internal/measurement/Q3;->a:Z

    .line 134
    .line 135
    move-object v1, v3

    .line 136
    :cond_2
    :goto_2
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/Q3;->b()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    if-nez v3, :cond_3

    .line 144
    .line 145
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/measurement/Q3;->putAll(Ljava/util/Map;)V

    .line 146
    .line 147
    .line 148
    :cond_3
    invoke-static {v7, v8, p1, v1}, Lcom/google/android/gms/internal/measurement/q4;->c(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    goto :goto_1

    .line 152
    :pswitch_5
    invoke-static {v7, v8, p1}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    check-cast v1, Lcom/google/android/gms/internal/measurement/C3;

    .line 157
    .line 158
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    check-cast v2, Lcom/google/android/gms/internal/measurement/C3;

    .line 163
    .line 164
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 169
    .line 170
    .line 171
    move-result v4

    .line 172
    if-lez v3, :cond_5

    .line 173
    .line 174
    if-lez v4, :cond_5

    .line 175
    .line 176
    invoke-interface {v1}, Lcom/google/android/gms/internal/measurement/C3;->c()Z

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    if-nez v5, :cond_4

    .line 181
    .line 182
    add-int/2addr v4, v3

    .line 183
    invoke-interface {v1, v4}, Lcom/google/android/gms/internal/measurement/C3;->l(I)Lcom/google/android/gms/internal/measurement/C3;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    :cond_4
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 188
    .line 189
    .line 190
    :cond_5
    if-lez v3, :cond_6

    .line 191
    .line 192
    move-object v2, v1

    .line 193
    :cond_6
    invoke-static {v7, v8, p1, v2}, Lcom/google/android/gms/internal/measurement/q4;->c(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    goto/16 :goto_1

    .line 197
    .line 198
    :pswitch_6
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/android/gms/internal/measurement/W3;->r(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 199
    .line 200
    .line 201
    goto/16 :goto_1

    .line 202
    .line 203
    :pswitch_7
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    if-eqz v1, :cond_0

    .line 208
    .line 209
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 210
    .line 211
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 212
    .line 213
    .line 214
    move-result-wide v9

    .line 215
    move-object v6, p1

    .line 216
    invoke-virtual/range {v5 .. v10}, Lcom/google/android/gms/internal/measurement/q4$b;->f(Ljava/lang/Object;JJ)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    goto/16 :goto_3

    .line 223
    .line 224
    :pswitch_8
    move-object v6, p1

    .line 225
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    if-eqz p1, :cond_7

    .line 230
    .line 231
    sget-object p1, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 232
    .line 233
    invoke-virtual {p1, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    invoke-static {p1, v7, v8, v6}, Lcom/google/android/gms/internal/measurement/q4;->b(IJLjava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    goto/16 :goto_3

    .line 244
    .line 245
    :pswitch_9
    move-object v6, p1

    .line 246
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result p1

    .line 250
    if-eqz p1, :cond_7

    .line 251
    .line 252
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 253
    .line 254
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 255
    .line 256
    .line 257
    move-result-wide v9

    .line 258
    invoke-virtual/range {v5 .. v10}, Lcom/google/android/gms/internal/measurement/q4$b;->f(Ljava/lang/Object;JJ)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    goto/16 :goto_3

    .line 265
    .line 266
    :pswitch_a
    move-object v6, p1

    .line 267
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result p1

    .line 271
    if-eqz p1, :cond_7

    .line 272
    .line 273
    sget-object p1, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 274
    .line 275
    invoke-virtual {p1, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 276
    .line 277
    .line 278
    move-result p1

    .line 279
    invoke-static {p1, v7, v8, v6}, Lcom/google/android/gms/internal/measurement/q4;->b(IJLjava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    goto/16 :goto_3

    .line 286
    .line 287
    :pswitch_b
    move-object v6, p1

    .line 288
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result p1

    .line 292
    if-eqz p1, :cond_7

    .line 293
    .line 294
    sget-object p1, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 295
    .line 296
    invoke-virtual {p1, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 297
    .line 298
    .line 299
    move-result p1

    .line 300
    invoke-static {p1, v7, v8, v6}, Lcom/google/android/gms/internal/measurement/q4;->b(IJLjava/lang/Object;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    goto/16 :goto_3

    .line 307
    .line 308
    :pswitch_c
    move-object v6, p1

    .line 309
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result p1

    .line 313
    if-eqz p1, :cond_7

    .line 314
    .line 315
    sget-object p1, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 316
    .line 317
    invoke-virtual {p1, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 318
    .line 319
    .line 320
    move-result p1

    .line 321
    invoke-static {p1, v7, v8, v6}, Lcom/google/android/gms/internal/measurement/q4;->b(IJLjava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    goto/16 :goto_3

    .line 328
    .line 329
    :pswitch_d
    move-object v6, p1

    .line 330
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    move-result p1

    .line 334
    if-eqz p1, :cond_7

    .line 335
    .line 336
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object p1

    .line 340
    invoke-static {v7, v8, v6, p1}, Lcom/google/android/gms/internal/measurement/q4;->c(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    goto/16 :goto_3

    .line 347
    .line 348
    :pswitch_e
    move-object v6, p1

    .line 349
    invoke-virtual {p0, v6, p2, v0}, Lcom/google/android/gms/internal/measurement/W3;->r(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 350
    .line 351
    .line 352
    goto/16 :goto_3

    .line 353
    .line 354
    :pswitch_f
    move-object v6, p1

    .line 355
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result p1

    .line 359
    if-eqz p1, :cond_7

    .line 360
    .line 361
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object p1

    .line 365
    invoke-static {v7, v8, v6, p1}, Lcom/google/android/gms/internal/measurement/q4;->c(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 369
    .line 370
    .line 371
    goto/16 :goto_3

    .line 372
    .line 373
    :pswitch_10
    move-object v6, p1

    .line 374
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result p1

    .line 378
    if-eqz p1, :cond_7

    .line 379
    .line 380
    sget-object p1, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 381
    .line 382
    invoke-virtual {p1, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->i(JLjava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v1

    .line 386
    invoke-virtual {p1, v1, v7, v8, v6}, Lcom/google/android/gms/internal/measurement/q4$b;->g(ZJLjava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    goto/16 :goto_3

    .line 393
    .line 394
    :pswitch_11
    move-object v6, p1

    .line 395
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result p1

    .line 399
    if-eqz p1, :cond_7

    .line 400
    .line 401
    sget-object p1, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 402
    .line 403
    invoke-virtual {p1, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 404
    .line 405
    .line 406
    move-result p1

    .line 407
    invoke-static {p1, v7, v8, v6}, Lcom/google/android/gms/internal/measurement/q4;->b(IJLjava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 411
    .line 412
    .line 413
    goto/16 :goto_3

    .line 414
    .line 415
    :pswitch_12
    move-object v6, p1

    .line 416
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    move-result p1

    .line 420
    if-eqz p1, :cond_7

    .line 421
    .line 422
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 423
    .line 424
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 425
    .line 426
    .line 427
    move-result-wide v9

    .line 428
    invoke-virtual/range {v5 .. v10}, Lcom/google/android/gms/internal/measurement/q4$b;->f(Ljava/lang/Object;JJ)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    goto :goto_3

    .line 435
    :pswitch_13
    move-object v6, p1

    .line 436
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 437
    .line 438
    .line 439
    move-result p1

    .line 440
    if-eqz p1, :cond_7

    .line 441
    .line 442
    sget-object p1, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 443
    .line 444
    invoke-virtual {p1, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 445
    .line 446
    .line 447
    move-result p1

    .line 448
    invoke-static {p1, v7, v8, v6}, Lcom/google/android/gms/internal/measurement/q4;->b(IJLjava/lang/Object;)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 452
    .line 453
    .line 454
    goto :goto_3

    .line 455
    :pswitch_14
    move-object v6, p1

    .line 456
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result p1

    .line 460
    if-eqz p1, :cond_7

    .line 461
    .line 462
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 463
    .line 464
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 465
    .line 466
    .line 467
    move-result-wide v9

    .line 468
    invoke-virtual/range {v5 .. v10}, Lcom/google/android/gms/internal/measurement/q4$b;->f(Ljava/lang/Object;JJ)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 472
    .line 473
    .line 474
    goto :goto_3

    .line 475
    :pswitch_15
    move-object v6, p1

    .line 476
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result p1

    .line 480
    if-eqz p1, :cond_7

    .line 481
    .line 482
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 483
    .line 484
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 485
    .line 486
    .line 487
    move-result-wide v9

    .line 488
    invoke-virtual/range {v5 .. v10}, Lcom/google/android/gms/internal/measurement/q4$b;->f(Ljava/lang/Object;JJ)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 492
    .line 493
    .line 494
    goto :goto_3

    .line 495
    :pswitch_16
    move-object v6, p1

    .line 496
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    move-result p1

    .line 500
    if-eqz p1, :cond_7

    .line 501
    .line 502
    sget-object p1, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 503
    .line 504
    invoke-virtual {p1, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->h(JLjava/lang/Object;)F

    .line 505
    .line 506
    .line 507
    move-result v1

    .line 508
    invoke-virtual {p1, v6, v7, v8, v1}, Lcom/google/android/gms/internal/measurement/q4$b;->e(Ljava/lang/Object;JF)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 512
    .line 513
    .line 514
    goto :goto_3

    .line 515
    :pswitch_17
    move-object v6, p1

    .line 516
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    move-result p1

    .line 520
    if-eqz p1, :cond_7

    .line 521
    .line 522
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 523
    .line 524
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->a(JLjava/lang/Object;)D

    .line 525
    .line 526
    .line 527
    move-result-wide v9

    .line 528
    invoke-virtual/range {v5 .. v10}, Lcom/google/android/gms/internal/measurement/q4$b;->d(Ljava/lang/Object;JD)V

    .line 529
    .line 530
    .line 531
    invoke-virtual {p0, v0, v6}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 532
    .line 533
    .line 534
    :cond_7
    :goto_3
    add-int/lit8 v0, v0, 0x3

    .line 535
    .line 536
    move-object p1, v6

    .line 537
    goto/16 :goto_0

    .line 538
    .line 539
    :cond_8
    move-object v6, p1

    .line 540
    invoke-static {v6, p2}, Lcom/google/android/gms/internal/measurement/h4;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    iget-boolean p1, p0, Lcom/google/android/gms/internal/measurement/W3;->f:Z

    .line 544
    .line 545
    if-eqz p1, :cond_9

    .line 546
    .line 547
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->j:Lcom/google/android/gms/internal/measurement/k3;

    .line 548
    .line 549
    invoke-static {p0, v6, p2}, Lcom/google/android/gms/internal/measurement/h4;->b(Lcom/google/android/gms/internal/measurement/k3;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 550
    .line 551
    .line 552
    :cond_9
    return-void

    .line 553
    :cond_a
    move-object v6, p1

    .line 554
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 555
    .line 556
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object p1

    .line 560
    const-string p2, "Mutating immutable message: "

    .line 561
    .line 562
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object p1

    .line 566
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 567
    .line 568
    .line 569
    throw p0

    .line 570
    nop

    .line 571
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final j(II)I
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    div-int/lit8 v0, v0, 0x3

    .line 5
    .line 6
    add-int/lit8 v0, v0, -0x1

    .line 7
    .line 8
    :goto_0
    if-gt p2, v0, :cond_2

    .line 9
    .line 10
    add-int v1, v0, p2

    .line 11
    .line 12
    ushr-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    mul-int/lit8 v2, v1, 0x3

    .line 15
    .line 16
    aget v3, p0, v2

    .line 17
    .line 18
    if-ne p1, v3, :cond_0

    .line 19
    .line 20
    return v2

    .line 21
    :cond_0
    if-ge p1, v3, :cond_1

    .line 22
    .line 23
    add-int/lit8 v0, v1, -0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    add-int/lit8 p2, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/4 p0, -0x1

    .line 30
    return p0
.end method

.method public final k(Ljava/lang/Object;[BIIILcom/google/android/gms/internal/measurement/W2;)I
    .locals 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIII",
            "Lcom/google/android/gms/internal/measurement/W2;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v5, p4

    move-object/from16 v6, p6

    .line 1
    invoke-static {v2}, Lcom/google/android/gms/internal/measurement/W3;->F(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a6

    .line 2
    sget-object v1, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    move/from16 v4, p3

    const/4 v7, -0x1

    const/4 v8, 0x0

    const v9, 0xfffff

    const/4 v14, 0x0

    const/4 v15, 0x0

    :goto_0
    const v16, 0xfffff

    .line 3
    :goto_1
    iget-object v12, v0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    if-ge v4, v5, :cond_9e

    add-int/lit8 v15, v4, 0x1

    .line 4
    aget-byte v4, v3, v4

    if-gez v4, :cond_0

    .line 5
    invoke-static {v4, v3, v15, v6}, Lcom/google/android/gms/internal/measurement/T2;->d(I[BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v15

    .line 6
    iget v4, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    :cond_0
    move/from16 v30, v15

    move v15, v4

    move/from16 v4, v30

    ushr-int/lit8 v13, v15, 0x3

    and-int/lit8 v11, v15, 0x7

    const/16 p3, 0x3

    .line 7
    iget v3, v0, Lcom/google/android/gms/internal/measurement/W3;->d:I

    move/from16 v19, v4

    iget v4, v0, Lcom/google/android/gms/internal/measurement/W3;->c:I

    if-le v13, v7, :cond_2

    .line 8
    div-int/lit8 v8, v8, 0x3

    if-lt v13, v4, :cond_1

    if-gt v13, v3, :cond_1

    .line 9
    invoke-virtual {v0, v13, v8}, Lcom/google/android/gms/internal/measurement/W3;->j(II)I

    move-result v3

    goto :goto_2

    :cond_1
    const/4 v3, -0x1

    :goto_2
    const/4 v4, -0x1

    goto :goto_4

    :cond_2
    if-lt v13, v4, :cond_3

    if-gt v13, v3, :cond_3

    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v13, v3}, Lcom/google/android/gms/internal/measurement/W3;->j(II)I

    move-result v4

    goto :goto_3

    :cond_3
    const/4 v4, -0x1

    :goto_3
    move v3, v4

    goto :goto_2

    :goto_4
    if-ne v3, v4, :cond_4

    move-object/from16 v3, p2

    move/from16 v10, p5

    move-object/from16 v28, v1

    move/from16 v17, v4

    move/from16 v20, v9

    move v1, v15

    move/from16 v4, v19

    const/4 v8, 0x0

    const/16 v18, 0x0

    move-object v9, v6

    move-object/from16 v19, v12

    move-object v12, v2

    goto/16 :goto_62

    :cond_4
    add-int/lit8 v7, v3, 0x1

    .line 11
    aget v7, v12, v7

    const/high16 v8, 0xff00000

    and-int/2addr v8, v7

    ushr-int/lit8 v8, v8, 0x14

    and-int v4, v7, v16

    int-to-long v4, v4

    move-wide/from16 v20, v4

    .line 12
    const-string v4, ""

    const/16 v23, 0x1

    const/16 v5, 0x11

    const/high16 v24, 0x20000000

    const-wide/16 v25, 0x0

    if-gt v8, v5, :cond_28

    add-int/lit8 v5, v3, 0x2

    .line 13
    aget v5, v12, v5

    ushr-int/lit8 v27, v5, 0x14

    shl-int v27, v23, v27

    and-int v5, v5, v16

    if-eq v5, v9, :cond_7

    move/from16 v6, v16

    move/from16 v28, v7

    if-eq v9, v6, :cond_5

    int-to-long v6, v9

    .line 14
    invoke-virtual {v1, v2, v6, v7, v14}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    const v6, 0xfffff

    :cond_5
    if-ne v5, v6, :cond_6

    const/4 v6, 0x0

    goto :goto_5

    :cond_6
    int-to-long v6, v5

    .line 15
    invoke-virtual {v1, v2, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v6

    :goto_5
    move v14, v5

    move/from16 v29, v6

    goto :goto_6

    :cond_7
    move/from16 v28, v7

    move/from16 v29, v14

    move v14, v9

    :goto_6
    packed-switch v8, :pswitch_data_0

    move/from16 p3, v19

    move-object/from16 v19, v12

    move/from16 v12, p3

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move/from16 v20, v3

    move/from16 p3, v14

    const/4 v8, 0x0

    const/16 v17, -0x1

    :cond_8
    :goto_7
    move-object v14, v1

    :cond_9
    move-object v1, v2

    goto/16 :goto_17

    :pswitch_0
    move/from16 v4, p3

    if-ne v11, v4, :cond_a

    .line 16
    invoke-virtual {v0, v3, v2}, Lcom/google/android/gms/internal/measurement/W3;->n(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    shl-int/lit8 v5, v13, 0x3

    or-int/lit8 v8, v5, 0x4

    move-object v5, v4

    .line 17
    invoke-virtual {v0, v3}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    move-result-object v4

    move/from16 v7, p4

    move-object/from16 v9, p6

    move v11, v3

    move-object v3, v5

    move/from16 v6, v19

    const/16 v17, -0x1

    move-object/from16 v5, p2

    .line 18
    invoke-static/range {v3 .. v9}, Lcom/google/android/gms/internal/measurement/T2;->e(Ljava/lang/Object;Lcom/google/android/gms/internal/measurement/f4;[BIIILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    move-object v7, v5

    .line 19
    invoke-virtual {v0, v2, v11, v3}, Lcom/google/android/gms/internal/measurement/W3;->q(Ljava/lang/Object;ILjava/lang/Object;)V

    or-int v3, v29, v27

    move/from16 v5, p4

    move-object v6, v9

    move v8, v11

    :goto_8
    move v9, v14

    const v16, 0xfffff

    move v14, v3

    move-object v3, v7

    move v7, v13

    goto/16 :goto_1

    :cond_a
    const/16 v17, -0x1

    move/from16 p3, v19

    move-object/from16 v19, v12

    move/from16 v12, p3

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move/from16 v20, v3

    move/from16 p3, v14

    const/4 v8, 0x0

    goto :goto_7

    :pswitch_1
    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move v8, v3

    move/from16 v4, v19

    const/16 v17, -0x1

    if-nez v11, :cond_b

    .line 20
    invoke-static {v7, v4, v9}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v11

    .line 21
    iget-wide v3, v9, Lcom/google/android/gms/internal/measurement/W2;->b:J

    .line 22
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/measurement/d3;->b(J)J

    move-result-wide v5

    move-wide/from16 v3, v20

    .line 23
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object/from16 v30, v2

    move-object v2, v1

    move-object/from16 v1, v30

    or-int v3, v29, v27

    move-object v4, v2

    move-object v2, v1

    move-object v1, v4

    move/from16 v5, p4

    move-object v6, v9

    move v4, v11

    goto :goto_8

    :cond_b
    move-object/from16 v30, v2

    move-object v2, v1

    move-object/from16 v1, v30

    :cond_c
    move/from16 v20, v8

    move-object/from16 v19, v12

    move/from16 p3, v14

    const/4 v8, 0x0

    move-object v14, v2

    move v12, v4

    goto/16 :goto_17

    :pswitch_2
    move-object v4, v2

    move-object v2, v1

    move-object v1, v4

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move v8, v3

    move/from16 v4, v19

    move-wide/from16 v5, v20

    const/16 v17, -0x1

    if-nez v11, :cond_c

    .line 24
    invoke-static {v7, v4, v9}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 25
    iget v3, v9, Lcom/google/android/gms/internal/measurement/W2;->a:I

    .line 26
    invoke-static {v3}, Lcom/google/android/gms/internal/measurement/d3;->a(I)I

    move-result v3

    .line 27
    invoke-virtual {v2, v1, v5, v6, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_9
    or-int v3, v29, v27

    move-object v5, v2

    move-object v2, v1

    move-object v1, v5

    move/from16 v5, p4

    move-object v6, v9

    goto :goto_8

    :pswitch_3
    move-object v4, v2

    move-object v2, v1

    move-object v1, v4

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move v8, v3

    move/from16 v4, v19

    move-wide/from16 v5, v20

    const/16 v17, -0x1

    if-nez v11, :cond_c

    .line 28
    invoke-static {v7, v4, v9}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 29
    iget v3, v9, Lcom/google/android/gms/internal/measurement/W2;->a:I

    .line 30
    invoke-virtual {v0, v8}, Lcom/google/android/gms/internal/measurement/W3;->C(I)Lcom/google/android/gms/internal/measurement/x3;

    move-result-object v11

    const/high16 v12, -0x80000000

    and-int v12, v28, v12

    if-eqz v12, :cond_e

    if-eqz v11, :cond_e

    .line 31
    invoke-interface {v11, v3}, Lcom/google/android/gms/internal/measurement/x3;->l(I)Z

    move-result v11

    if-eqz v11, :cond_d

    goto :goto_a

    .line 32
    :cond_d
    invoke-static {v1}, Lcom/google/android/gms/internal/measurement/W3;->x(Ljava/lang/Object;)Lcom/google/android/gms/internal/measurement/o4;

    move-result-object v5

    int-to-long v11, v3

    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v5, v15, v3}, Lcom/google/android/gms/internal/measurement/o4;->c(ILjava/lang/Object;)V

    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move/from16 v5, p4

    move-object v3, v7

    move-object v6, v9

    move v7, v13

    move v9, v14

    move/from16 v14, v29

    goto/16 :goto_0

    .line 33
    :cond_e
    :goto_a
    invoke-virtual {v2, v1, v5, v6, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_9

    :pswitch_4
    move-object v4, v2

    move-object v2, v1

    move-object v1, v4

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move v8, v3

    move/from16 v4, v19

    move-wide/from16 v5, v20

    const/4 v3, 0x2

    const/16 v17, -0x1

    if-ne v11, v3, :cond_c

    .line 34
    invoke-static {v7, v4, v9}, Lcom/google/android/gms/internal/measurement/T2;->g([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 35
    iget-object v3, v9, Lcom/google/android/gms/internal/measurement/W2;->c:Ljava/lang/Object;

    invoke-virtual {v2, v1, v5, v6, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_9

    :pswitch_5
    move-object v4, v2

    move-object v2, v1

    move-object v1, v4

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move v8, v3

    move/from16 v4, v19

    const/4 v3, 0x2

    const/16 v17, -0x1

    if-ne v11, v3, :cond_f

    move-object v3, v1

    .line 36
    invoke-virtual {v0, v8, v3}, Lcom/google/android/gms/internal/measurement/W3;->n(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v5, v2

    .line 37
    invoke-virtual {v0, v8}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    move-result-object v2

    move-object v6, v7

    move-object v7, v3

    move-object v3, v6

    move-object v6, v9

    move-object v9, v5

    move/from16 v5, p4

    .line 38
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/measurement/T2;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/measurement/f4;[BIILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    move-object v2, v3

    move-object v3, v1

    move-object v1, v2

    move-object v2, v6

    .line 39
    invoke-virtual {v0, v7, v8, v3}, Lcom/google/android/gms/internal/measurement/W3;->q(Ljava/lang/Object;ILjava/lang/Object;)V

    or-int v3, v29, v27

    move v5, v3

    move-object v3, v1

    move-object v1, v9

    move v9, v14

    move v14, v5

    move/from16 v5, p4

    move-object v2, v7

    move v7, v13

    goto/16 :goto_0

    :cond_f
    move-object/from16 v30, v7

    move-object v7, v1

    move-object/from16 v1, v30

    move-object/from16 v30, v9

    move-object v9, v2

    move-object/from16 v2, v30

    move-object/from16 p3, v7

    move-object v7, v1

    move-object/from16 v1, p3

    move/from16 v20, v8

    move-object/from16 v19, v12

    move/from16 p3, v14

    const/4 v8, 0x0

    move v12, v4

    :goto_b
    move-object v14, v9

    move-object v9, v2

    goto/16 :goto_17

    :pswitch_6
    move/from16 v5, v19

    move-object/from16 v19, v12

    move v12, v5

    move-object v9, v1

    move-object v7, v2

    move v8, v3

    move-wide/from16 v5, v20

    const/4 v3, 0x2

    const/16 v17, -0x1

    move-object/from16 v1, p2

    move-object/from16 v2, p6

    if-ne v11, v3, :cond_24

    and-int v3, v28, v24

    if-eqz v3, :cond_21

    .line 40
    invoke-static {v1, v12, v2}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v3

    .line 41
    iget v11, v2, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ltz v11, :cond_20

    if-nez v11, :cond_10

    .line 42
    iput-object v4, v2, Lcom/google/android/gms/internal/measurement/W2;->c:Ljava/lang/Object;

    move/from16 v20, v8

    move/from16 p3, v14

    const/4 v8, 0x0

    goto/16 :goto_11

    .line 43
    :cond_10
    sget-object v4, Lcom/google/android/gms/internal/measurement/s4;->a:Lcom/google/android/gms/internal/measurement/t4;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int v4, v3, v11

    .line 44
    array-length v12, v1

    sub-int/2addr v12, v3

    sub-int/2addr v12, v11

    or-int/2addr v4, v12

    if-ltz v4, :cond_1f

    add-int v4, v3, v11

    .line 45
    new-array v11, v11, [C

    const/4 v12, 0x0

    :goto_c
    move/from16 v19, v3

    if-ge v3, v4, :cond_11

    .line 46
    aget-byte v3, v1, v19

    if-ltz v3, :cond_11

    add-int/lit8 v19, v19, 0x1

    add-int/lit8 v20, v12, 0x1

    int-to-char v3, v3

    .line 47
    aput-char v3, v11, v12

    move/from16 v3, v19

    move/from16 v12, v20

    goto :goto_c

    :cond_11
    move/from16 v3, v19

    :goto_d
    if-ge v3, v4, :cond_1e

    move/from16 v19, v3

    add-int/lit8 v3, v19, 0x1

    move/from16 v20, v8

    .line 48
    aget-byte v8, v1, v19

    if-ltz v8, :cond_13

    add-int/lit8 v19, v12, 0x1

    int-to-char v8, v8

    .line 49
    aput-char v8, v11, v12

    :goto_e
    if-ge v3, v4, :cond_12

    .line 50
    aget-byte v8, v1, v3

    if-ltz v8, :cond_12

    add-int/lit8 v3, v3, 0x1

    add-int/lit8 v12, v19, 0x1

    int-to-char v8, v8

    .line 51
    aput-char v8, v11, v19

    move/from16 v19, v12

    goto :goto_e

    :cond_12
    move/from16 v23, v4

    move/from16 p3, v14

    move/from16 v12, v19

    goto/16 :goto_10

    :cond_13
    move/from16 p3, v14

    const/16 v14, -0x20

    if-ge v8, v14, :cond_16

    if-ge v3, v4, :cond_15

    add-int/lit8 v14, v19, 0x2

    .line 52
    aget-byte v3, v1, v3

    add-int/lit8 v19, v12, 0x1

    move/from16 v21, v3

    const/16 v3, -0x3e

    if-lt v8, v3, :cond_14

    .line 53
    invoke-static/range {v21 .. v21}, Ls7/x;->g(B)Z

    move-result v3

    if-nez v3, :cond_14

    and-int/lit8 v3, v8, 0x1f

    shl-int/lit8 v3, v3, 0x6

    and-int/lit8 v8, v21, 0x3f

    or-int/2addr v3, v8

    int-to-char v3, v3

    .line 54
    aput-char v3, v11, v12

    move v3, v14

    move/from16 v12, v19

    move/from16 v8, v20

    move/from16 v14, p3

    goto :goto_d

    .line 55
    :cond_14
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->a()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 56
    :cond_15
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->a()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_16
    const/16 v14, -0x10

    if-ge v8, v14, :cond_1b

    add-int/lit8 v14, v4, -0x1

    if-ge v3, v14, :cond_1a

    add-int/lit8 v14, v19, 0x2

    .line 57
    aget-byte v3, v1, v3

    add-int/lit8 v19, v19, 0x3

    aget-byte v14, v1, v14

    add-int/lit8 v22, v12, 0x1

    .line 58
    invoke-static {v3}, Ls7/x;->g(B)Z

    move-result v23

    if-nez v23, :cond_19

    move/from16 v23, v4

    const/16 v4, -0x60

    move/from16 v24, v14

    const/16 v14, -0x20

    if-ne v8, v14, :cond_17

    if-lt v3, v4, :cond_19

    :cond_17
    const/16 v14, -0x13

    if-ne v8, v14, :cond_18

    if-ge v3, v4, :cond_19

    .line 59
    :cond_18
    invoke-static/range {v24 .. v24}, Ls7/x;->g(B)Z

    move-result v4

    if-nez v4, :cond_19

    and-int/lit8 v4, v8, 0xf

    shl-int/lit8 v4, v4, 0xc

    and-int/lit8 v3, v3, 0x3f

    shl-int/lit8 v3, v3, 0x6

    or-int/2addr v3, v4

    and-int/lit8 v4, v24, 0x3f

    or-int/2addr v3, v4

    int-to-char v3, v3

    .line 60
    aput-char v3, v11, v12

    move/from16 v14, p3

    move/from16 v3, v19

    move/from16 v8, v20

    move/from16 v12, v22

    :goto_f
    move/from16 v4, v23

    goto/16 :goto_d

    .line 61
    :cond_19
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->a()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 62
    :cond_1a
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->a()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_1b
    move/from16 v23, v4

    add-int/lit8 v4, v23, -0x2

    if-ge v3, v4, :cond_1d

    add-int/lit8 v4, v19, 0x2

    .line 63
    aget-byte v3, v1, v3

    add-int/lit8 v14, v19, 0x3

    aget-byte v4, v1, v4

    add-int/lit8 v19, v19, 0x4

    aget-byte v14, v1, v14

    add-int/lit8 v21, v12, 0x1

    .line 64
    invoke-static {v3}, Ls7/x;->g(B)Z

    move-result v22

    if-nez v22, :cond_1c

    shl-int/lit8 v22, v8, 0x1c

    add-int/lit8 v24, v3, 0x70

    add-int v24, v24, v22

    shr-int/lit8 v22, v24, 0x1e

    if-nez v22, :cond_1c

    .line 65
    invoke-static {v4}, Ls7/x;->g(B)Z

    move-result v22

    if-nez v22, :cond_1c

    .line 66
    invoke-static {v14}, Ls7/x;->g(B)Z

    move-result v22

    if-nez v22, :cond_1c

    and-int/lit8 v8, v8, 0x7

    shl-int/lit8 v8, v8, 0x12

    and-int/lit8 v3, v3, 0x3f

    shl-int/lit8 v3, v3, 0xc

    or-int/2addr v3, v8

    and-int/lit8 v4, v4, 0x3f

    shl-int/lit8 v4, v4, 0x6

    or-int/2addr v3, v4

    and-int/lit8 v4, v14, 0x3f

    or-int/2addr v3, v4

    ushr-int/lit8 v4, v3, 0xa

    const v8, 0xd7c0

    add-int/2addr v4, v8

    int-to-char v4, v4

    .line 67
    aput-char v4, v11, v12

    and-int/lit16 v3, v3, 0x3ff

    const v4, 0xdc00

    add-int/2addr v3, v4

    int-to-char v3, v3

    .line 68
    aput-char v3, v11, v21

    add-int/lit8 v12, v12, 0x2

    move/from16 v3, v19

    :goto_10
    move/from16 v14, p3

    move/from16 v8, v20

    goto :goto_f

    .line 69
    :cond_1c
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->a()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 70
    :cond_1d
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->a()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_1e
    move/from16 v23, v4

    move/from16 v20, v8

    move/from16 p3, v14

    .line 71
    new-instance v3, Ljava/lang/String;

    const/4 v8, 0x0

    invoke-direct {v3, v11, v8, v12}, Ljava/lang/String;-><init>([CII)V

    .line 72
    iput-object v3, v2, Lcom/google/android/gms/internal/measurement/W2;->c:Ljava/lang/Object;

    move/from16 v3, v23

    :goto_11
    move v4, v3

    goto :goto_12

    .line 73
    :cond_1f
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    array-length v1, v1

    .line 74
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v1, v2, v3}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "buffer length=%d, index=%d, size=%d"

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 75
    :cond_20
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->b()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_21
    move/from16 v20, v8

    move/from16 p3, v14

    const/4 v8, 0x0

    .line 76
    invoke-static {v1, v12, v2}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v3

    .line 77
    iget v11, v2, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ltz v11, :cond_23

    if-nez v11, :cond_22

    .line 78
    iput-object v4, v2, Lcom/google/android/gms/internal/measurement/W2;->c:Ljava/lang/Object;

    goto :goto_11

    .line 79
    :cond_22
    new-instance v4, Ljava/lang/String;

    sget-object v12, Lcom/google/android/gms/internal/measurement/v3;->a:Ljava/nio/charset/Charset;

    invoke-direct {v4, v1, v3, v11, v12}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    iput-object v4, v2, Lcom/google/android/gms/internal/measurement/W2;->c:Ljava/lang/Object;

    add-int/2addr v3, v11

    goto :goto_11

    .line 80
    :goto_12
    iget-object v3, v2, Lcom/google/android/gms/internal/measurement/W2;->c:Ljava/lang/Object;

    invoke-virtual {v9, v7, v5, v6, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_13
    or-int v14, v29, v27

    move/from16 v5, p4

    move-object v3, v1

    move-object v6, v2

    move-object v2, v7

    move-object v1, v9

    :goto_14
    move v7, v13

    move/from16 v8, v20

    const v16, 0xfffff

    move/from16 v9, p3

    goto/16 :goto_1

    .line 81
    :cond_23
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->b()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_24
    move/from16 v20, v8

    move/from16 p3, v14

    const/4 v8, 0x0

    :cond_25
    move-object v14, v7

    move-object v7, v1

    move-object v1, v14

    goto/16 :goto_b

    :pswitch_7
    move/from16 p3, v19

    move-object/from16 v19, v12

    move/from16 v12, p3

    move-object v9, v1

    move-object v7, v2

    move/from16 p3, v14

    move-wide/from16 v5, v20

    const/4 v8, 0x0

    const/16 v17, -0x1

    move-object/from16 v1, p2

    move-object/from16 v2, p6

    move/from16 v20, v3

    if-nez v11, :cond_25

    .line 82
    invoke-static {v1, v12, v2}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 83
    iget-wide v11, v2, Lcom/google/android/gms/internal/measurement/W2;->b:J

    cmp-long v3, v11, v25

    if-eqz v3, :cond_26

    move/from16 v3, v23

    goto :goto_15

    :cond_26
    move v3, v8

    .line 84
    :goto_15
    sget-object v11, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    invoke-virtual {v11, v3, v5, v6, v7}, Lcom/google/android/gms/internal/measurement/q4$b;->g(ZJLjava/lang/Object;)V

    goto :goto_13

    :pswitch_8
    move/from16 p3, v19

    move-object/from16 v19, v12

    move/from16 v12, p3

    move-object v9, v1

    move-object v7, v2

    move/from16 p3, v14

    move-wide/from16 v5, v20

    const/4 v8, 0x0

    const/16 v17, -0x1

    move-object/from16 v1, p2

    move-object/from16 v2, p6

    move/from16 v20, v3

    const/4 v3, 0x5

    if-ne v11, v3, :cond_25

    .line 85
    invoke-static {v12, v1}, Lcom/google/android/gms/internal/measurement/T2;->i(I[B)I

    move-result v3

    invoke-virtual {v9, v7, v5, v6, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    add-int/lit8 v4, v12, 0x4

    goto :goto_13

    :pswitch_9
    move/from16 p3, v19

    move-object/from16 v19, v12

    move/from16 v12, p3

    move-object v9, v1

    move-object v7, v2

    move/from16 p3, v14

    move-wide/from16 v5, v20

    const/4 v8, 0x0

    const/16 v17, -0x1

    move-object/from16 v1, p2

    move-object/from16 v2, p6

    move/from16 v20, v3

    move/from16 v3, v23

    if-ne v11, v3, :cond_27

    move-wide v3, v5

    .line 86
    invoke-static {v12, v1}, Lcom/google/android/gms/internal/measurement/T2;->l(I[B)J

    move-result-wide v5

    move-object/from16 v30, v7

    move-object v7, v1

    move-object v1, v9

    move-object v9, v2

    move-object/from16 v2, v30

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    add-int/lit8 v4, v12, 0x8

    or-int v14, v29, v27

    :goto_16
    move/from16 v5, p4

    move-object v3, v7

    move-object v6, v9

    goto/16 :goto_14

    :cond_27
    move-object/from16 v30, v7

    move-object v7, v1

    move-object v1, v9

    move-object v9, v2

    move-object/from16 v2, v30

    goto/16 :goto_7

    :pswitch_a
    move-wide/from16 v7, v20

    move/from16 v20, v3

    move-wide v3, v7

    move/from16 p3, v19

    move-object/from16 v19, v12

    move/from16 v12, p3

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move/from16 p3, v14

    const/4 v8, 0x0

    const/16 v17, -0x1

    if-nez v11, :cond_8

    .line 87
    invoke-static {v7, v12, v9}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v5

    .line 88
    iget v6, v9, Lcom/google/android/gms/internal/measurement/W2;->a:I

    invoke-virtual {v1, v2, v3, v4, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    or-int v14, v29, v27

    move v4, v5

    move-object v3, v7

    move-object v6, v9

    move v7, v13

    move/from16 v8, v20

    const v16, 0xfffff

    move/from16 v9, p3

    move/from16 v5, p4

    goto/16 :goto_1

    :pswitch_b
    move-wide/from16 v7, v20

    move/from16 v20, v3

    move-wide v3, v7

    move/from16 p3, v19

    move-object/from16 v19, v12

    move/from16 v12, p3

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move/from16 p3, v14

    const/4 v8, 0x0

    const/16 v17, -0x1

    if-nez v11, :cond_8

    .line 89
    invoke-static {v7, v12, v9}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v11

    .line 90
    iget-wide v5, v9, Lcom/google/android/gms/internal/measurement/W2;->b:J

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object v14, v1

    or-int v1, v29, v27

    move-object v3, v14

    move v14, v1

    move-object v1, v3

    move/from16 v5, p4

    move-object v3, v7

    move-object v6, v9

    move v4, v11

    goto/16 :goto_14

    :pswitch_c
    move-wide/from16 v7, v20

    move/from16 v20, v3

    move-wide v3, v7

    move/from16 p3, v19

    move-object/from16 v19, v12

    move/from16 v12, p3

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move/from16 p3, v14

    const/4 v8, 0x0

    const/16 v17, -0x1

    move-object v14, v1

    const/4 v1, 0x5

    if-ne v11, v1, :cond_9

    .line 91
    invoke-static {v12, v7}, Lcom/google/android/gms/internal/measurement/T2;->i(I[B)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    .line 92
    sget-object v5, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    invoke-virtual {v5, v2, v3, v4, v1}, Lcom/google/android/gms/internal/measurement/q4$b;->e(Ljava/lang/Object;JF)V

    add-int/lit8 v4, v12, 0x4

    or-int v1, v29, v27

    move-object v3, v14

    move v14, v1

    move-object v1, v3

    goto/16 :goto_16

    :pswitch_d
    move-wide/from16 v7, v20

    move/from16 v20, v3

    move-wide v3, v7

    move/from16 p3, v19

    move-object/from16 v19, v12

    move/from16 v12, p3

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move/from16 p3, v14

    const/4 v8, 0x0

    const/16 v17, -0x1

    move-object v14, v1

    move/from16 v1, v23

    if-ne v11, v1, :cond_9

    .line 93
    invoke-static {v12, v7}, Lcom/google/android/gms/internal/measurement/T2;->l(I[B)J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v5

    .line 94
    sget-object v1, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    invoke-virtual/range {v1 .. v6}, Lcom/google/android/gms/internal/measurement/q4$b;->d(Ljava/lang/Object;JD)V

    move-object v1, v2

    add-int/lit8 v4, v12, 0x8

    or-int v2, v29, v27

    move v3, v2

    move-object v2, v1

    move-object v1, v14

    move v14, v3

    goto/16 :goto_16

    :goto_17
    move/from16 v10, p5

    move-object v3, v7

    move/from16 v18, v8

    move v4, v12

    move-object/from16 v28, v14

    move/from16 v8, v20

    move/from16 v14, v29

    move/from16 v20, p3

    move-object v12, v1

    move v1, v15

    goto/16 :goto_62

    :cond_28
    move-object v5, v2

    move-object v2, v1

    move-object v1, v5

    move/from16 v5, v19

    move-object/from16 v19, v12

    move v12, v5

    move/from16 v28, v7

    move-wide/from16 v5, v20

    const/16 v17, -0x1

    const/16 v18, 0x0

    const/16 v7, 0x1b

    move/from16 v20, v9

    if-ne v8, v7, :cond_2c

    const/4 v7, 0x2

    if-ne v11, v7, :cond_2b

    .line 95
    invoke-virtual {v2, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/google/android/gms/internal/measurement/C3;

    .line 96
    invoke-interface {v4}, Lcom/google/android/gms/internal/measurement/C3;->c()Z

    move-result v7

    if-nez v7, :cond_2a

    .line 97
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v7

    if-nez v7, :cond_29

    const/16 v9, 0xa

    goto :goto_18

    :cond_29
    shl-int/lit8 v9, v7, 0x1

    .line 98
    :goto_18
    invoke-interface {v4, v9}, Lcom/google/android/gms/internal/measurement/C3;->l(I)Lcom/google/android/gms/internal/measurement/C3;

    move-result-object v4

    .line 99
    invoke-virtual {v2, v1, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_2a
    move-object v6, v4

    .line 100
    invoke-virtual {v0, v3}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    move-result-object v1

    move v4, v15

    move-object v15, v2

    move v2, v4

    move/from16 v5, p4

    move-object/from16 v7, p6

    move v11, v3

    move v4, v12

    move-object/from16 v12, p1

    move-object/from16 v3, p2

    .line 101
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/measurement/T2;->h(Lcom/google/android/gms/internal/measurement/f4;I[BIILcom/google/android/gms/internal/measurement/C3;Lcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    move v1, v2

    move-object v2, v15

    move v15, v1

    move-object v1, v2

    move-object/from16 v6, p6

    move v8, v11

    move-object v2, v12

    move v7, v13

    move/from16 v9, v20

    goto/16 :goto_0

    :cond_2b
    move v11, v3

    move v3, v12

    move-object v12, v1

    move/from16 v1, p4

    move-object/from16 v9, p6

    move-object/from16 v28, v2

    move v2, v3

    move/from16 v27, v14

    move-object/from16 v3, p2

    move v14, v11

    goto/16 :goto_58

    :cond_2c
    move/from16 v30, v12

    move-object v12, v1

    move v1, v15

    move-object v15, v2

    move v2, v3

    move/from16 v3, v30

    const/16 v7, 0x31

    if-gt v8, v7, :cond_85

    move/from16 v7, v28

    int-to-long v9, v7

    .line 102
    sget-object v7, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    invoke-virtual {v7, v12, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v24

    move/from16 v27, v1

    move-object/from16 v1, v24

    check-cast v1, Lcom/google/android/gms/internal/measurement/C3;

    .line 103
    invoke-interface {v1}, Lcom/google/android/gms/internal/measurement/C3;->c()Z

    move-result v24

    if-nez v24, :cond_2d

    .line 104
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v24

    move/from16 v28, v3

    const/16 v23, 0x1

    shl-int/lit8 v3, v24, 0x1

    .line 105
    invoke-interface {v1, v3}, Lcom/google/android/gms/internal/measurement/C3;->l(I)Lcom/google/android/gms/internal/measurement/C3;

    move-result-object v1

    .line 106
    invoke-virtual {v7, v12, v5, v6, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_19
    move-object v5, v1

    goto :goto_1a

    :cond_2d
    move/from16 v28, v3

    goto :goto_19

    :goto_1a
    packed-switch v8, :pswitch_data_1

    :cond_2e
    move v1, v14

    move v14, v2

    move/from16 v2, v28

    move-object/from16 v28, v15

    move/from16 v15, v27

    move/from16 v27, v1

    move-object/from16 v3, p2

    move/from16 v1, p4

    move-object/from16 v9, p6

    goto/16 :goto_51

    :pswitch_e
    const/4 v4, 0x3

    if-ne v11, v4, :cond_2e

    move v11, v2

    .line 107
    invoke-virtual {v0, v11}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    move-result-object v2

    and-int/lit8 v1, v27, -0x8

    or-int/lit8 v6, v1, 0x4

    .line 108
    invoke-interface {v2}, Lcom/google/android/gms/internal/measurement/f4;->a()Lcom/google/android/gms/internal/measurement/t3;

    move-result-object v1

    move-object/from16 v3, p2

    move-object/from16 v7, p6

    move-object v10, v5

    move v9, v11

    move/from16 v8, v27

    move/from16 v4, v28

    move/from16 v5, p4

    .line 109
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/measurement/T2;->e(Ljava/lang/Object;Lcom/google/android/gms/internal/measurement/f4;[BIIILcom/google/android/gms/internal/measurement/W2;)I

    move-result v11

    move-object/from16 v30, v7

    move-object v7, v1

    move v1, v6

    move-object/from16 v6, v30

    .line 110
    invoke-interface {v2, v7}, Lcom/google/android/gms/internal/measurement/f4;->c(Ljava/lang/Object;)V

    .line 111
    iput-object v7, v6, Lcom/google/android/gms/internal/measurement/W2;->c:Ljava/lang/Object;

    .line 112
    invoke-interface {v10, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_1b
    if-ge v11, v5, :cond_30

    move/from16 v28, v4

    .line 113
    invoke-static {v3, v11, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 114
    iget v7, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ne v8, v7, :cond_2f

    move v6, v1

    .line 115
    invoke-interface {v2}, Lcom/google/android/gms/internal/measurement/f4;->a()Lcom/google/android/gms/internal/measurement/t3;

    move-result-object v1

    move-object/from16 v7, p6

    .line 116
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/measurement/T2;->e(Ljava/lang/Object;Lcom/google/android/gms/internal/measurement/f4;[BIIILcom/google/android/gms/internal/measurement/W2;)I

    move-result v11

    move-object v4, v1

    move v1, v6

    move-object v6, v7

    .line 117
    invoke-interface {v2, v4}, Lcom/google/android/gms/internal/measurement/f4;->c(Ljava/lang/Object;)V

    .line 118
    iput-object v4, v6, Lcom/google/android/gms/internal/measurement/W2;->c:Ljava/lang/Object;

    .line 119
    invoke-interface {v10, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move/from16 v4, v28

    goto :goto_1b

    :cond_2f
    move/from16 v4, v28

    :cond_30
    move v2, v4

    move v1, v5

    move v4, v11

    :goto_1c
    move/from16 v27, v14

    move-object/from16 v28, v15

    move v15, v8

    :goto_1d
    move v14, v9

    :goto_1e
    move-object v9, v6

    goto/16 :goto_52

    :pswitch_f
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move v9, v2

    move-object v10, v5

    move/from16 v8, v27

    move/from16 v4, v28

    const/4 v7, 0x2

    move/from16 v5, p4

    if-ne v11, v7, :cond_34

    .line 120
    move-object v1, v10

    check-cast v1, Lcom/google/android/gms/internal/measurement/L3;

    .line 121
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 122
    iget v7, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    add-int/2addr v7, v2

    :goto_1f
    if-ge v2, v7, :cond_31

    .line 123
    invoke-static {v3, v2, v6}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 124
    iget-wide v10, v6, Lcom/google/android/gms/internal/measurement/W2;->b:J

    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/d3;->b(J)J

    move-result-wide v10

    invoke-virtual {v1, v10, v11}, Lcom/google/android/gms/internal/measurement/L3;->d(J)V

    goto :goto_1f

    :cond_31
    if-ne v2, v7, :cond_33

    :cond_32
    :goto_20
    move v1, v4

    move v4, v2

    move v2, v1

    move v1, v5

    goto :goto_1c

    .line 125
    :cond_33
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_34
    if-nez v11, :cond_35

    .line 126
    move-object v1, v10

    check-cast v1, Lcom/google/android/gms/internal/measurement/L3;

    .line 127
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 128
    iget-wide v10, v6, Lcom/google/android/gms/internal/measurement/W2;->b:J

    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/d3;->b(J)J

    move-result-wide v10

    invoke-virtual {v1, v10, v11}, Lcom/google/android/gms/internal/measurement/L3;->d(J)V

    :goto_21
    if-ge v2, v5, :cond_32

    .line 129
    invoke-static {v3, v2, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v7

    .line 130
    iget v10, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ne v8, v10, :cond_32

    .line 131
    invoke-static {v3, v7, v6}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 132
    iget-wide v10, v6, Lcom/google/android/gms/internal/measurement/W2;->b:J

    invoke-static {v10, v11}, Lcom/google/android/gms/internal/measurement/d3;->b(J)J

    move-result-wide v10

    invoke-virtual {v1, v10, v11}, Lcom/google/android/gms/internal/measurement/L3;->d(J)V

    goto :goto_21

    :cond_35
    move v2, v4

    move v1, v5

    move/from16 v27, v14

    move-object/from16 v28, v15

    :goto_22
    move v15, v8

    :goto_23
    move v14, v9

    :goto_24
    move-object v9, v6

    goto/16 :goto_51

    :pswitch_10
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move v9, v2

    move-object v10, v5

    move/from16 v8, v27

    move/from16 v4, v28

    const/4 v7, 0x2

    move/from16 v5, p4

    if-ne v11, v7, :cond_38

    .line 133
    move-object v1, v10

    check-cast v1, Lcom/google/android/gms/internal/measurement/w3;

    .line 134
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 135
    iget v7, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    add-int/2addr v7, v2

    :goto_25
    if-ge v2, v7, :cond_36

    .line 136
    invoke-static {v3, v2, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 137
    iget v10, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    invoke-static {v10}, Lcom/google/android/gms/internal/measurement/d3;->a(I)I

    move-result v10

    invoke-virtual {v1, v10}, Lcom/google/android/gms/internal/measurement/w3;->f(I)V

    goto :goto_25

    :cond_36
    if-ne v2, v7, :cond_37

    goto :goto_20

    .line 138
    :cond_37
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_38
    if-nez v11, :cond_35

    .line 139
    move-object v1, v10

    check-cast v1, Lcom/google/android/gms/internal/measurement/w3;

    .line 140
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 141
    iget v7, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    invoke-static {v7}, Lcom/google/android/gms/internal/measurement/d3;->a(I)I

    move-result v7

    invoke-virtual {v1, v7}, Lcom/google/android/gms/internal/measurement/w3;->f(I)V

    :goto_26
    if-ge v2, v5, :cond_32

    .line 142
    invoke-static {v3, v2, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v7

    .line 143
    iget v10, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ne v8, v10, :cond_32

    .line 144
    invoke-static {v3, v7, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 145
    iget v7, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    invoke-static {v7}, Lcom/google/android/gms/internal/measurement/d3;->a(I)I

    move-result v7

    invoke-virtual {v1, v7}, Lcom/google/android/gms/internal/measurement/w3;->f(I)V

    goto :goto_26

    :pswitch_11
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move v9, v2

    move-object v10, v5

    move/from16 v8, v27

    move/from16 v4, v28

    const/4 v7, 0x2

    move/from16 v5, p4

    if-ne v11, v7, :cond_3b

    .line 146
    move-object v1, v10

    check-cast v1, Lcom/google/android/gms/internal/measurement/w3;

    .line 147
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 148
    iget v7, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    add-int/2addr v7, v2

    :goto_27
    if-ge v2, v7, :cond_39

    .line 149
    invoke-static {v3, v2, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 150
    iget v11, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    invoke-virtual {v1, v11}, Lcom/google/android/gms/internal/measurement/w3;->f(I)V

    goto :goto_27

    :cond_39
    if-ne v2, v7, :cond_3a

    move v1, v8

    goto :goto_28

    .line 151
    :cond_3a
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_3b
    if-nez v11, :cond_43

    move-object v2, v3

    move v3, v4

    move v4, v5

    move v1, v8

    move-object v5, v10

    .line 152
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/measurement/T2;->b(I[BIILcom/google/android/gms/internal/measurement/C3;Lcom/google/android/gms/internal/measurement/W2;)I

    move-result v7

    move v5, v4

    move v4, v3

    move-object v3, v2

    move v2, v7

    .line 153
    :goto_28
    invoke-virtual {v0, v9}, Lcom/google/android/gms/internal/measurement/W3;->C(I)Lcom/google/android/gms/internal/measurement/x3;

    move-result-object v7

    if-nez v7, :cond_3c

    move/from16 p3, v2

    move/from16 v27, v14

    move-object/from16 v28, v15

    goto/16 :goto_2d

    .line 154
    :cond_3c
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v8

    const/4 v11, 0x0

    move/from16 p3, v2

    move-object/from16 v21, v11

    move/from16 v2, v18

    move v11, v2

    :goto_29
    if-ge v11, v8, :cond_41

    .line 155
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    move/from16 v27, v14

    move-object/from16 v14, v22

    check-cast v14, Ljava/lang/Integer;

    move-object/from16 v28, v15

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v15

    .line 156
    invoke-interface {v7, v15}, Lcom/google/android/gms/internal/measurement/x3;->l(I)Z

    move-result v22

    if-eqz v22, :cond_3e

    if-eq v11, v2, :cond_3d

    .line 157
    invoke-interface {v10, v2, v14}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_3d
    add-int/lit8 v2, v2, 0x1

    move-object/from16 v22, v7

    move/from16 v23, v11

    goto :goto_2c

    :cond_3e
    if-nez v21, :cond_40

    .line 158
    move-object v14, v12

    check-cast v14, Lcom/google/android/gms/internal/measurement/t3;

    move-object/from16 v22, v7

    iget-object v7, v14, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    move/from16 v23, v11

    .line 159
    sget-object v11, Lcom/google/android/gms/internal/measurement/o4;->f:Lcom/google/android/gms/internal/measurement/o4;

    if-ne v7, v11, :cond_3f

    .line 160
    new-instance v7, Lcom/google/android/gms/internal/measurement/o4;

    invoke-direct {v7}, Lcom/google/android/gms/internal/measurement/o4;-><init>()V

    .line 161
    iput-object v7, v14, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    :cond_3f
    move-object/from16 v21, v7

    :goto_2a
    move-object/from16 v7, v21

    goto :goto_2b

    :cond_40
    move-object/from16 v22, v7

    move/from16 v23, v11

    goto :goto_2a

    :goto_2b
    int-to-long v14, v15

    shl-int/lit8 v11, v13, 0x3

    .line 162
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v14

    invoke-virtual {v7, v11, v14}, Lcom/google/android/gms/internal/measurement/o4;->c(ILjava/lang/Object;)V

    move-object/from16 v21, v7

    :goto_2c
    add-int/lit8 v11, v23, 0x1

    move-object/from16 v7, v22

    move/from16 v14, v27

    move-object/from16 v15, v28

    goto :goto_29

    :cond_41
    move/from16 v27, v14

    move-object/from16 v28, v15

    if-eq v2, v8, :cond_42

    .line 163
    invoke-interface {v10, v2, v8}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->clear()V

    :cond_42
    :goto_2d
    move v15, v1

    move v2, v4

    move v1, v5

    move v14, v9

    move/from16 v4, p3

    goto/16 :goto_1e

    :cond_43
    move/from16 v27, v14

    move-object/from16 v28, v15

    move v2, v4

    move v1, v5

    goto/16 :goto_22

    :pswitch_12
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move v9, v2

    move-object v10, v5

    move/from16 v1, v27

    move/from16 v4, v28

    const/4 v7, 0x2

    move/from16 v5, p4

    move/from16 v27, v14

    move-object/from16 v28, v15

    if-ne v11, v7, :cond_4b

    .line 164
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 165
    iget v7, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ltz v7, :cond_4a

    .line 166
    array-length v8, v3

    sub-int/2addr v8, v2

    if-gt v7, v8, :cond_49

    if-nez v7, :cond_44

    .line 167
    sget-object v7, Lcom/google/android/gms/internal/measurement/X2;->b:Lcom/google/android/gms/internal/measurement/c3;

    invoke-interface {v10, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2f

    .line 168
    :cond_44
    invoke-static {v3, v2, v7}, Lcom/google/android/gms/internal/measurement/X2;->g([BII)Lcom/google/android/gms/internal/measurement/c3;

    move-result-object v8

    invoke-interface {v10, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_2e
    add-int/2addr v2, v7

    :goto_2f
    if-ge v2, v5, :cond_48

    .line 169
    invoke-static {v3, v2, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v7

    .line 170
    iget v8, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ne v1, v8, :cond_48

    .line 171
    invoke-static {v3, v7, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 172
    iget v7, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ltz v7, :cond_47

    .line 173
    array-length v8, v3

    sub-int/2addr v8, v2

    if-gt v7, v8, :cond_46

    if-nez v7, :cond_45

    .line 174
    sget-object v7, Lcom/google/android/gms/internal/measurement/X2;->b:Lcom/google/android/gms/internal/measurement/c3;

    invoke-interface {v10, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2f

    .line 175
    :cond_45
    invoke-static {v3, v2, v7}, Lcom/google/android/gms/internal/measurement/X2;->g([BII)Lcom/google/android/gms/internal/measurement/c3;

    move-result-object v8

    invoke-interface {v10, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2e

    .line 176
    :cond_46
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 177
    :cond_47
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->b()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_48
    move v14, v4

    move v4, v2

    move v2, v14

    move v15, v1

    move v1, v5

    goto/16 :goto_1d

    .line 178
    :cond_49
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 179
    :cond_4a
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->b()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_4b
    move v15, v1

    move v2, v4

    move v1, v5

    goto/16 :goto_23

    :pswitch_13
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move v9, v2

    move-object v10, v5

    move/from16 v1, v27

    move/from16 v4, v28

    const/4 v7, 0x2

    move/from16 v5, p4

    move/from16 v27, v14

    move-object/from16 v28, v15

    if-ne v11, v7, :cond_4b

    move v2, v1

    .line 180
    invoke-virtual {v0, v9}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    move-result-object v1

    move-object v7, v6

    move-object v6, v10

    .line 181
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/measurement/T2;->h(Lcom/google/android/gms/internal/measurement/f4;I[BIILcom/google/android/gms/internal/measurement/C3;Lcom/google/android/gms/internal/measurement/W2;)I

    move-result v1

    move v15, v2

    move v2, v4

    move v14, v9

    move v4, v1

    move v1, v5

    move-object v9, v7

    goto/16 :goto_52

    :pswitch_14
    move v1, v14

    move v14, v2

    move/from16 v2, v27

    move/from16 v27, v1

    move/from16 v1, v28

    move-object/from16 v28, v15

    move v15, v1

    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v1, v5

    const/4 v7, 0x2

    move/from16 v5, p4

    if-ne v11, v7, :cond_58

    const-wide/32 v7, 0x20000000

    and-long/2addr v7, v9

    cmp-long v7, v7, v25

    if-nez v7, :cond_51

    .line 182
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v7

    .line 183
    iget v8, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ltz v8, :cond_50

    if-nez v8, :cond_4c

    .line 184
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_31

    .line 185
    :cond_4c
    new-instance v9, Ljava/lang/String;

    sget-object v10, Lcom/google/android/gms/internal/measurement/v3;->a:Ljava/nio/charset/Charset;

    invoke-direct {v9, v3, v7, v8, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 186
    invoke-interface {v1, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_30
    add-int/2addr v7, v8

    :goto_31
    if-ge v7, v5, :cond_4f

    .line 187
    invoke-static {v3, v7, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v8

    .line 188
    iget v9, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ne v2, v9, :cond_4f

    .line 189
    invoke-static {v3, v8, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v7

    .line 190
    iget v8, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ltz v8, :cond_4e

    if-nez v8, :cond_4d

    .line 191
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_31

    .line 192
    :cond_4d
    new-instance v9, Ljava/lang/String;

    sget-object v10, Lcom/google/android/gms/internal/measurement/v3;->a:Ljava/nio/charset/Charset;

    invoke-direct {v9, v3, v7, v8, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 193
    invoke-interface {v1, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_30

    .line 194
    :cond_4e
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->b()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_4f
    move v1, v15

    move v15, v2

    move v2, v1

    move v1, v5

    move-object v9, v6

    move v4, v7

    goto/16 :goto_52

    .line 195
    :cond_50
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->b()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 196
    :cond_51
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v7

    .line 197
    iget v8, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ltz v8, :cond_57

    if-nez v8, :cond_52

    .line 198
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_33

    :cond_52
    add-int v9, v7, v8

    .line 199
    invoke-static {v3, v7, v9}, Lcom/google/android/gms/internal/measurement/s4;->d([BII)Z

    move-result v10

    if-eqz v10, :cond_56

    .line 200
    new-instance v10, Ljava/lang/String;

    sget-object v11, Lcom/google/android/gms/internal/measurement/v3;->a:Ljava/nio/charset/Charset;

    invoke-direct {v10, v3, v7, v8, v11}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 201
    invoke-interface {v1, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_32
    move v7, v9

    :goto_33
    if-ge v7, v5, :cond_4f

    .line 202
    invoke-static {v3, v7, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v8

    .line 203
    iget v9, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ne v2, v9, :cond_4f

    .line 204
    invoke-static {v3, v8, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v7

    .line 205
    iget v8, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ltz v8, :cond_55

    if-nez v8, :cond_53

    .line 206
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_33

    :cond_53
    add-int v9, v7, v8

    .line 207
    invoke-static {v3, v7, v9}, Lcom/google/android/gms/internal/measurement/s4;->d([BII)Z

    move-result v10

    if-eqz v10, :cond_54

    .line 208
    new-instance v10, Ljava/lang/String;

    sget-object v11, Lcom/google/android/gms/internal/measurement/v3;->a:Ljava/nio/charset/Charset;

    invoke-direct {v10, v3, v7, v8, v11}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 209
    invoke-interface {v1, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_32

    .line 210
    :cond_54
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->a()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 211
    :cond_55
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->b()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 212
    :cond_56
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->a()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 213
    :cond_57
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->b()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_58
    move v1, v15

    move v15, v2

    move v2, v1

    move v1, v5

    goto/16 :goto_24

    :pswitch_15
    move v1, v14

    move v14, v2

    move/from16 v2, v27

    move/from16 v27, v1

    move/from16 v1, v28

    move-object/from16 v28, v15

    move v15, v1

    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v1, v5

    const/4 v7, 0x2

    move/from16 v5, p4

    if-ne v11, v7, :cond_5d

    .line 214
    check-cast v1, Lcom/google/android/gms/internal/measurement/V2;

    .line 215
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 216
    iget v7, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    add-int/2addr v7, v4

    :goto_34
    if-ge v4, v7, :cond_5a

    .line 217
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 218
    iget-wide v8, v6, Lcom/google/android/gms/internal/measurement/W2;->b:J

    cmp-long v8, v8, v25

    if-eqz v8, :cond_59

    const/4 v8, 0x1

    goto :goto_35

    :cond_59
    move/from16 v8, v18

    :goto_35
    invoke-virtual {v1, v8}, Lcom/google/android/gms/internal/measurement/V2;->d(Z)V

    goto :goto_34

    :cond_5a
    if-ne v4, v7, :cond_5c

    :cond_5b
    :goto_36
    move v1, v15

    move v15, v2

    move v2, v1

    move v1, v5

    goto/16 :goto_1e

    .line 219
    :cond_5c
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_5d
    if-nez v11, :cond_58

    .line 220
    check-cast v1, Lcom/google/android/gms/internal/measurement/V2;

    .line 221
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 222
    iget-wide v7, v6, Lcom/google/android/gms/internal/measurement/W2;->b:J

    cmp-long v7, v7, v25

    if-eqz v7, :cond_5e

    const/4 v7, 0x1

    goto :goto_37

    :cond_5e
    move/from16 v7, v18

    :goto_37
    invoke-virtual {v1, v7}, Lcom/google/android/gms/internal/measurement/V2;->d(Z)V

    :goto_38
    if-ge v4, v5, :cond_5b

    .line 223
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v7

    .line 224
    iget v8, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ne v2, v8, :cond_5b

    .line 225
    invoke-static {v3, v7, v6}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 226
    iget-wide v7, v6, Lcom/google/android/gms/internal/measurement/W2;->b:J

    cmp-long v7, v7, v25

    if-eqz v7, :cond_5f

    const/4 v7, 0x1

    goto :goto_39

    :cond_5f
    move/from16 v7, v18

    :goto_39
    invoke-virtual {v1, v7}, Lcom/google/android/gms/internal/measurement/V2;->d(Z)V

    goto :goto_38

    :pswitch_16
    move v1, v14

    move v14, v2

    move/from16 v2, v27

    move/from16 v27, v1

    move/from16 v1, v28

    move-object/from16 v28, v15

    move v15, v1

    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v1, v5

    const/4 v7, 0x2

    move/from16 v5, p4

    if-ne v11, v7, :cond_66

    .line 227
    check-cast v1, Lcom/google/android/gms/internal/measurement/w3;

    .line 228
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 229
    iget v7, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    add-int v8, v4, v7

    .line 230
    array-length v9, v3

    if-gt v8, v9, :cond_65

    .line 231
    iget v9, v1, Lcom/google/android/gms/internal/measurement/w3;->c:I

    .line 232
    div-int/lit8 v7, v7, 0x4

    add-int/2addr v7, v9

    .line 233
    iget-object v9, v1, Lcom/google/android/gms/internal/measurement/w3;->b:[I

    array-length v10, v9

    if-gt v7, v10, :cond_60

    :goto_3a
    move/from16 p3, v4

    goto :goto_3c

    .line 234
    :cond_60
    array-length v10, v9

    if-nez v10, :cond_61

    const/16 v10, 0xa

    .line 235
    invoke-static {v7, v10}, Ljava/lang/Math;->max(II)I

    move-result v7

    new-array v7, v7, [I

    iput-object v7, v1, Lcom/google/android/gms/internal/measurement/w3;->b:[I

    goto :goto_3a

    :cond_61
    const/16 v10, 0xa

    .line 236
    array-length v9, v9

    :goto_3b
    if-ge v9, v7, :cond_62

    const/4 v11, 0x3

    move/from16 p3, v4

    move/from16 v24, v7

    const/4 v4, 0x2

    const/4 v7, 0x1

    .line 237
    invoke-static {v9, v11, v4, v7, v10}, LJ3/k;->a(IIIII)I

    move-result v9

    move/from16 v4, p3

    move/from16 v7, v24

    const/16 v10, 0xa

    goto :goto_3b

    :cond_62
    move/from16 p3, v4

    .line 238
    iget-object v4, v1, Lcom/google/android/gms/internal/measurement/w3;->b:[I

    invoke-static {v4, v9}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v4

    iput-object v4, v1, Lcom/google/android/gms/internal/measurement/w3;->b:[I

    :goto_3c
    move/from16 v4, p3

    :goto_3d
    if-ge v4, v8, :cond_63

    .line 239
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/measurement/T2;->i(I[B)I

    move-result v7

    invoke-virtual {v1, v7}, Lcom/google/android/gms/internal/measurement/w3;->f(I)V

    add-int/lit8 v4, v4, 0x4

    goto :goto_3d

    :cond_63
    if-ne v4, v8, :cond_64

    goto/16 :goto_36

    .line 240
    :cond_64
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 241
    :cond_65
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_66
    const/4 v4, 0x5

    if-ne v11, v4, :cond_58

    .line 242
    check-cast v1, Lcom/google/android/gms/internal/measurement/w3;

    .line 243
    invoke-static {v15, v3}, Lcom/google/android/gms/internal/measurement/T2;->i(I[B)I

    move-result v4

    invoke-virtual {v1, v4}, Lcom/google/android/gms/internal/measurement/w3;->f(I)V

    add-int/lit8 v4, v15, 0x4

    :goto_3e
    if-ge v4, v5, :cond_5b

    .line 244
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v7

    .line 245
    iget v8, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ne v2, v8, :cond_5b

    .line 246
    invoke-static {v7, v3}, Lcom/google/android/gms/internal/measurement/T2;->i(I[B)I

    move-result v4

    invoke-virtual {v1, v4}, Lcom/google/android/gms/internal/measurement/w3;->f(I)V

    add-int/lit8 v4, v7, 0x4

    goto :goto_3e

    :pswitch_17
    move v1, v14

    move v14, v2

    move/from16 v2, v27

    move/from16 v27, v1

    move/from16 v1, v28

    move-object/from16 v28, v15

    move v15, v1

    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v1, v5

    const/4 v7, 0x2

    move/from16 v5, p4

    if-ne v11, v7, :cond_6d

    .line 247
    check-cast v1, Lcom/google/android/gms/internal/measurement/L3;

    .line 248
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 249
    iget v7, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    add-int v8, v4, v7

    .line 250
    array-length v9, v3

    if-gt v8, v9, :cond_6c

    .line 251
    iget v9, v1, Lcom/google/android/gms/internal/measurement/L3;->c:I

    .line 252
    div-int/lit8 v7, v7, 0x8

    add-int/2addr v7, v9

    .line 253
    iget-object v9, v1, Lcom/google/android/gms/internal/measurement/L3;->b:[J

    array-length v10, v9

    if-gt v7, v10, :cond_67

    :goto_3f
    move/from16 p3, v4

    goto :goto_41

    .line 254
    :cond_67
    array-length v10, v9

    if-nez v10, :cond_68

    const/16 v10, 0xa

    .line 255
    invoke-static {v7, v10}, Ljava/lang/Math;->max(II)I

    move-result v7

    new-array v7, v7, [J

    iput-object v7, v1, Lcom/google/android/gms/internal/measurement/L3;->b:[J

    goto :goto_3f

    :cond_68
    const/16 v10, 0xa

    .line 256
    array-length v9, v9

    :goto_40
    if-ge v9, v7, :cond_69

    const/4 v11, 0x3

    move/from16 p3, v4

    move/from16 v24, v7

    const/4 v4, 0x2

    const/4 v7, 0x1

    .line 257
    invoke-static {v9, v11, v4, v7, v10}, LJ3/k;->a(IIIII)I

    move-result v9

    move/from16 v4, p3

    move/from16 v7, v24

    const/16 v10, 0xa

    goto :goto_40

    :cond_69
    move/from16 p3, v4

    .line 258
    iget-object v4, v1, Lcom/google/android/gms/internal/measurement/L3;->b:[J

    invoke-static {v4, v9}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v4

    iput-object v4, v1, Lcom/google/android/gms/internal/measurement/L3;->b:[J

    :goto_41
    move/from16 v4, p3

    :goto_42
    if-ge v4, v8, :cond_6a

    .line 259
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/measurement/T2;->l(I[B)J

    move-result-wide v9

    invoke-virtual {v1, v9, v10}, Lcom/google/android/gms/internal/measurement/L3;->d(J)V

    add-int/lit8 v4, v4, 0x8

    goto :goto_42

    :cond_6a
    if-ne v4, v8, :cond_6b

    goto/16 :goto_36

    .line 260
    :cond_6b
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 261
    :cond_6c
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_6d
    const/4 v7, 0x1

    if-ne v11, v7, :cond_58

    .line 262
    check-cast v1, Lcom/google/android/gms/internal/measurement/L3;

    .line 263
    invoke-static {v15, v3}, Lcom/google/android/gms/internal/measurement/T2;->l(I[B)J

    move-result-wide v7

    invoke-virtual {v1, v7, v8}, Lcom/google/android/gms/internal/measurement/L3;->d(J)V

    add-int/lit8 v4, v15, 0x8

    :goto_43
    if-ge v4, v5, :cond_5b

    .line 264
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v7

    .line 265
    iget v8, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ne v2, v8, :cond_5b

    .line 266
    invoke-static {v7, v3}, Lcom/google/android/gms/internal/measurement/T2;->l(I[B)J

    move-result-wide v8

    invoke-virtual {v1, v8, v9}, Lcom/google/android/gms/internal/measurement/L3;->d(J)V

    add-int/lit8 v4, v7, 0x8

    goto :goto_43

    :pswitch_18
    move v1, v14

    move v14, v2

    move/from16 v2, v27

    move/from16 v27, v1

    move/from16 v1, v28

    move-object/from16 v28, v15

    move v15, v1

    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v1, v5

    const/4 v7, 0x2

    move/from16 v5, p4

    if-ne v11, v7, :cond_70

    .line 267
    check-cast v1, Lcom/google/android/gms/internal/measurement/w3;

    .line 268
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 269
    iget v7, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    add-int/2addr v7, v4

    :goto_44
    if-ge v4, v7, :cond_6e

    .line 270
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 271
    iget v8, v6, Lcom/google/android/gms/internal/measurement/W2;->a:I

    invoke-virtual {v1, v8}, Lcom/google/android/gms/internal/measurement/w3;->f(I)V

    goto :goto_44

    :cond_6e
    if-ne v4, v7, :cond_6f

    goto/16 :goto_36

    .line 272
    :cond_6f
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_70
    if-nez v11, :cond_58

    move v4, v5

    move-object v5, v1

    move v1, v2

    move-object v2, v3

    move v3, v15

    .line 273
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/measurement/T2;->b(I[BIILcom/google/android/gms/internal/measurement/C3;Lcom/google/android/gms/internal/measurement/W2;)I

    move-result v5

    move v9, v3

    move-object v3, v2

    move v2, v9

    move v15, v1

    move v1, v4

    move-object v9, v6

    move v4, v5

    goto/16 :goto_52

    :pswitch_19
    move v1, v14

    move v14, v2

    move/from16 v2, v28

    move-object/from16 v28, v15

    move/from16 v15, v27

    move/from16 v27, v1

    move-object/from16 v3, p2

    move/from16 v1, p4

    move-object/from16 v9, p6

    move-object v10, v5

    const/4 v7, 0x2

    if-ne v11, v7, :cond_73

    .line 274
    move-object v5, v10

    check-cast v5, Lcom/google/android/gms/internal/measurement/L3;

    .line 275
    invoke-static {v3, v2, v9}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 276
    iget v6, v9, Lcom/google/android/gms/internal/measurement/W2;->a:I

    add-int/2addr v6, v4

    :goto_45
    if-ge v4, v6, :cond_71

    .line 277
    invoke-static {v3, v4, v9}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 278
    iget-wide v7, v9, Lcom/google/android/gms/internal/measurement/W2;->b:J

    invoke-virtual {v5, v7, v8}, Lcom/google/android/gms/internal/measurement/L3;->d(J)V

    goto :goto_45

    :cond_71
    if-ne v4, v6, :cond_72

    goto/16 :goto_52

    .line 279
    :cond_72
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_73
    if-nez v11, :cond_82

    .line 280
    move-object v5, v10

    check-cast v5, Lcom/google/android/gms/internal/measurement/L3;

    .line 281
    invoke-static {v3, v2, v9}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 282
    iget-wide v6, v9, Lcom/google/android/gms/internal/measurement/W2;->b:J

    invoke-virtual {v5, v6, v7}, Lcom/google/android/gms/internal/measurement/L3;->d(J)V

    :goto_46
    if-ge v4, v1, :cond_83

    .line 283
    invoke-static {v3, v4, v9}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v6

    .line 284
    iget v7, v9, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ne v15, v7, :cond_83

    .line 285
    invoke-static {v3, v6, v9}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 286
    iget-wide v6, v9, Lcom/google/android/gms/internal/measurement/W2;->b:J

    invoke-virtual {v5, v6, v7}, Lcom/google/android/gms/internal/measurement/L3;->d(J)V

    goto :goto_46

    :pswitch_1a
    move v1, v14

    move v14, v2

    move/from16 v2, v28

    move-object/from16 v28, v15

    move/from16 v15, v27

    move/from16 v27, v1

    move-object/from16 v3, p2

    move/from16 v1, p4

    move-object/from16 v9, p6

    move-object v10, v5

    const/4 v7, 0x2

    if-ne v11, v7, :cond_7a

    .line 287
    move-object v5, v10

    check-cast v5, Lcom/google/android/gms/internal/measurement/s3;

    .line 288
    invoke-static {v3, v2, v9}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 289
    iget v6, v9, Lcom/google/android/gms/internal/measurement/W2;->a:I

    add-int v7, v4, v6

    .line 290
    array-length v8, v3

    if-gt v7, v8, :cond_79

    .line 291
    iget v8, v5, Lcom/google/android/gms/internal/measurement/s3;->c:I

    .line 292
    div-int/lit8 v6, v6, 0x4

    add-int/2addr v6, v8

    .line 293
    iget-object v8, v5, Lcom/google/android/gms/internal/measurement/s3;->b:[F

    array-length v10, v8

    if-gt v6, v10, :cond_74

    :goto_47
    move/from16 p3, v4

    goto :goto_49

    .line 294
    :cond_74
    array-length v10, v8

    if-nez v10, :cond_75

    const/16 v10, 0xa

    .line 295
    invoke-static {v6, v10}, Ljava/lang/Math;->max(II)I

    move-result v6

    new-array v6, v6, [F

    iput-object v6, v5, Lcom/google/android/gms/internal/measurement/s3;->b:[F

    goto :goto_47

    :cond_75
    const/16 v10, 0xa

    .line 296
    array-length v8, v8

    :goto_48
    if-ge v8, v6, :cond_76

    const/4 v11, 0x3

    move/from16 p3, v4

    move/from16 v24, v6

    const/4 v4, 0x2

    const/4 v6, 0x1

    .line 297
    invoke-static {v8, v11, v4, v6, v10}, LJ3/k;->a(IIIII)I

    move-result v8

    move/from16 v4, p3

    move/from16 v6, v24

    const/16 v10, 0xa

    goto :goto_48

    :cond_76
    move/from16 p3, v4

    .line 298
    iget-object v4, v5, Lcom/google/android/gms/internal/measurement/s3;->b:[F

    invoke-static {v4, v8}, Ljava/util/Arrays;->copyOf([FI)[F

    move-result-object v4

    iput-object v4, v5, Lcom/google/android/gms/internal/measurement/s3;->b:[F

    :goto_49
    move/from16 v4, p3

    :goto_4a
    if-ge v4, v7, :cond_77

    .line 299
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/measurement/T2;->i(I[B)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    .line 300
    invoke-virtual {v5, v6}, Lcom/google/android/gms/internal/measurement/s3;->d(F)V

    add-int/lit8 v4, v4, 0x4

    goto :goto_4a

    :cond_77
    if-ne v4, v7, :cond_78

    goto/16 :goto_52

    .line 301
    :cond_78
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 302
    :cond_79
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_7a
    const/4 v4, 0x5

    if-ne v11, v4, :cond_82

    .line 303
    move-object v5, v10

    check-cast v5, Lcom/google/android/gms/internal/measurement/s3;

    .line 304
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/measurement/T2;->i(I[B)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    .line 305
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/measurement/s3;->d(F)V

    add-int/lit8 v4, v2, 0x4

    :goto_4b
    if-ge v4, v1, :cond_83

    .line 306
    invoke-static {v3, v4, v9}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v6

    .line 307
    iget v7, v9, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ne v15, v7, :cond_83

    .line 308
    invoke-static {v6, v3}, Lcom/google/android/gms/internal/measurement/T2;->i(I[B)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    .line 309
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/measurement/s3;->d(F)V

    add-int/lit8 v4, v6, 0x4

    goto :goto_4b

    :pswitch_1b
    move v1, v14

    move v14, v2

    move/from16 v2, v28

    move-object/from16 v28, v15

    move/from16 v15, v27

    move/from16 v27, v1

    move-object/from16 v3, p2

    move/from16 v1, p4

    move-object/from16 v9, p6

    move-object v10, v5

    const/4 v7, 0x2

    if-ne v11, v7, :cond_81

    .line 310
    move-object v5, v10

    check-cast v5, Lcom/google/android/gms/internal/measurement/f3;

    .line 311
    invoke-static {v3, v2, v9}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 312
    iget v6, v9, Lcom/google/android/gms/internal/measurement/W2;->a:I

    add-int v7, v4, v6

    .line 313
    array-length v8, v3

    if-gt v7, v8, :cond_80

    .line 314
    iget v8, v5, Lcom/google/android/gms/internal/measurement/f3;->c:I

    .line 315
    div-int/lit8 v6, v6, 0x8

    add-int/2addr v6, v8

    .line 316
    iget-object v8, v5, Lcom/google/android/gms/internal/measurement/f3;->b:[D

    array-length v10, v8

    if-gt v6, v10, :cond_7b

    :goto_4c
    move/from16 p3, v4

    goto :goto_4e

    .line 317
    :cond_7b
    array-length v10, v8

    if-nez v10, :cond_7c

    const/16 v10, 0xa

    .line 318
    invoke-static {v6, v10}, Ljava/lang/Math;->max(II)I

    move-result v6

    new-array v6, v6, [D

    iput-object v6, v5, Lcom/google/android/gms/internal/measurement/f3;->b:[D

    goto :goto_4c

    :cond_7c
    const/16 v10, 0xa

    .line 319
    array-length v8, v8

    :goto_4d
    if-ge v8, v6, :cond_7d

    const/4 v11, 0x3

    move/from16 p3, v4

    move/from16 v21, v6

    const/4 v4, 0x2

    const/4 v6, 0x1

    .line 320
    invoke-static {v8, v11, v4, v6, v10}, LJ3/k;->a(IIIII)I

    move-result v8

    move/from16 v4, p3

    move/from16 v6, v21

    goto :goto_4d

    :cond_7d
    move/from16 p3, v4

    .line 321
    iget-object v4, v5, Lcom/google/android/gms/internal/measurement/f3;->b:[D

    invoke-static {v4, v8}, Ljava/util/Arrays;->copyOf([DI)[D

    move-result-object v4

    iput-object v4, v5, Lcom/google/android/gms/internal/measurement/f3;->b:[D

    :goto_4e
    move/from16 v4, p3

    :goto_4f
    if-ge v4, v7, :cond_7e

    .line 322
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/measurement/T2;->l(I[B)J

    move-result-wide v10

    invoke-static {v10, v11}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v10

    .line 323
    invoke-virtual {v5, v10, v11}, Lcom/google/android/gms/internal/measurement/f3;->d(D)V

    add-int/lit8 v4, v4, 0x8

    goto :goto_4f

    :cond_7e
    if-ne v4, v7, :cond_7f

    goto :goto_52

    .line 324
    :cond_7f
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 325
    :cond_80
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->d()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_81
    const/4 v7, 0x1

    if-ne v11, v7, :cond_82

    .line 326
    move-object v5, v10

    check-cast v5, Lcom/google/android/gms/internal/measurement/f3;

    .line 327
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/measurement/T2;->l(I[B)J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v6

    .line 328
    invoke-virtual {v5, v6, v7}, Lcom/google/android/gms/internal/measurement/f3;->d(D)V

    add-int/lit8 v4, v2, 0x8

    :goto_50
    if-ge v4, v1, :cond_83

    .line 329
    invoke-static {v3, v4, v9}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v6

    .line 330
    iget v7, v9, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-ne v15, v7, :cond_83

    .line 331
    invoke-static {v6, v3}, Lcom/google/android/gms/internal/measurement/T2;->l(I[B)J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v7

    .line 332
    invoke-virtual {v5, v7, v8}, Lcom/google/android/gms/internal/measurement/f3;->d(D)V

    add-int/lit8 v4, v6, 0x8

    goto :goto_50

    :cond_82
    :goto_51
    move v4, v2

    :cond_83
    :goto_52
    if-ne v4, v2, :cond_84

    move/from16 v10, p5

    :goto_53
    move v8, v14

    move v1, v15

    :goto_54
    move/from16 v14, v27

    goto/16 :goto_62

    :cond_84
    move v5, v1

    move-object v6, v9

    move-object v2, v12

    move v7, v13

    move v8, v14

    move/from16 v9, v20

    :goto_55
    move/from16 v14, v27

    move-object/from16 v1, v28

    goto/16 :goto_0

    :cond_85
    move-object/from16 v9, p6

    move/from16 v27, v14

    move/from16 v7, v28

    move v14, v2

    move v2, v3

    move-object/from16 v28, v15

    move-object/from16 v3, p2

    move v15, v1

    move/from16 v1, p4

    const/16 v10, 0x32

    if-ne v8, v10, :cond_8c

    const/4 v10, 0x2

    if-ne v11, v10, :cond_8b

    .line 333
    sget-object v1, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 334
    invoke-virtual {v0, v14}, Lcom/google/android/gms/internal/measurement/W3;->E(I)Ljava/lang/Object;

    move-result-object v0

    .line 335
    invoke-virtual {v1, v12, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    .line 336
    move-object v3, v2

    check-cast v3, Lcom/google/android/gms/internal/measurement/Q3;

    .line 337
    iget-boolean v3, v3, Lcom/google/android/gms/internal/measurement/Q3;->a:Z

    if-nez v3, :cond_8a

    .line 338
    sget-object v3, Lcom/google/android/gms/internal/measurement/Q3;->b:Lcom/google/android/gms/internal/measurement/Q3;

    .line 339
    invoke-virtual {v3}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_86

    .line 340
    new-instance v3, Lcom/google/android/gms/internal/measurement/Q3;

    invoke-direct {v3}, Lcom/google/android/gms/internal/measurement/Q3;-><init>()V

    goto :goto_56

    :cond_86
    new-instance v4, Lcom/google/android/gms/internal/measurement/Q3;

    .line 341
    invoke-direct {v4, v3}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    const/4 v7, 0x1

    .line 342
    iput-boolean v7, v4, Lcom/google/android/gms/internal/measurement/Q3;->a:Z

    move-object v3, v4

    .line 343
    :goto_56
    check-cast v2, Lcom/google/android/gms/internal/measurement/Q3;

    .line 344
    invoke-virtual {v2}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_89

    .line 345
    iget-boolean v4, v3, Lcom/google/android/gms/internal/measurement/Q3;->a:Z

    if-nez v4, :cond_88

    .line 346
    invoke-virtual {v3}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_87

    new-instance v4, Lcom/google/android/gms/internal/measurement/Q3;

    invoke-direct {v4}, Lcom/google/android/gms/internal/measurement/Q3;-><init>()V

    goto :goto_57

    :cond_87
    new-instance v4, Lcom/google/android/gms/internal/measurement/Q3;

    .line 347
    invoke-direct {v4, v3}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    const/4 v7, 0x1

    .line 348
    iput-boolean v7, v4, Lcom/google/android/gms/internal/measurement/Q3;->a:Z

    goto :goto_57

    :cond_88
    move-object v4, v3

    .line 349
    :goto_57
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/Q3;->b()V

    .line 350
    invoke-virtual {v2}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_89

    .line 351
    invoke-virtual {v4, v2}, Lcom/google/android/gms/internal/measurement/Q3;->putAll(Ljava/util/Map;)V

    .line 352
    :cond_89
    invoke-virtual {v1, v12, v5, v6, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 353
    :cond_8a
    check-cast v0, Lcom/google/android/gms/internal/measurement/P3;

    .line 354
    new-instance v0, Ljava/lang/NoSuchMethodError;

    invoke-direct {v0}, Ljava/lang/NoSuchMethodError;-><init>()V

    throw v0

    :cond_8b
    :goto_58
    move/from16 v10, p5

    move v4, v2

    goto/16 :goto_53

    .line 355
    :cond_8c
    sget-object v10, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    add-int/lit8 v21, v14, 0x2

    .line 356
    aget v21, v19, v21

    const v16, 0xfffff

    and-int v1, v21, v16

    move/from16 v21, v2

    int-to-long v1, v1

    packed-switch v8, :pswitch_data_2

    :cond_8d
    move v8, v15

    move/from16 v7, v21

    move/from16 v21, v14

    goto/16 :goto_60

    :pswitch_1c
    const/4 v4, 0x3

    if-ne v11, v4, :cond_8d

    .line 357
    invoke-virtual {v0, v13, v14, v12}, Lcom/google/android/gms/internal/measurement/W3;->m(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    and-int/lit8 v2, v15, -0x8

    or-int/lit8 v6, v2, 0x4

    .line 358
    invoke-virtual {v0, v14}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    move-result-object v2

    move/from16 v5, p4

    move-object v7, v9

    move/from16 v4, v21

    .line 359
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/measurement/T2;->e(Ljava/lang/Object;Lcom/google/android/gms/internal/measurement/f4;[BIIILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    .line 360
    invoke-virtual {v0, v13, v14, v12, v1}, Lcom/google/android/gms/internal/measurement/W3;->p(IILjava/lang/Object;Ljava/lang/Object;)V

    move/from16 v21, v14

    move v8, v15

    move v7, v4

    :goto_59
    move v4, v2

    goto/16 :goto_61

    :pswitch_1d
    move-object v7, v9

    move/from16 v4, v21

    if-nez v11, :cond_8e

    .line 361
    invoke-static {v3, v4, v7}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v8

    move/from16 p3, v8

    .line 362
    iget-wide v8, v7, Lcom/google/android/gms/internal/measurement/W2;->b:J

    invoke-static {v8, v9}, Lcom/google/android/gms/internal/measurement/d3;->b(J)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v10, v12, v5, v6, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 363
    invoke-virtual {v10, v12, v1, v2, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    move-object v9, v7

    move/from16 v21, v14

    move v8, v15

    move v7, v4

    move/from16 v4, p3

    goto/16 :goto_61

    :cond_8e
    move-object v9, v7

    move/from16 v21, v14

    move v8, v15

    move v7, v4

    goto/16 :goto_60

    :pswitch_1e
    move-object v7, v9

    move/from16 v4, v21

    if-nez v11, :cond_8e

    .line 364
    invoke-static {v3, v4, v7}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v8

    .line 365
    iget v9, v7, Lcom/google/android/gms/internal/measurement/W2;->a:I

    invoke-static {v9}, Lcom/google/android/gms/internal/measurement/d3;->a(I)I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v10, v12, v5, v6, v9}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 366
    invoke-virtual {v10, v12, v1, v2, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_5a
    move-object v9, v7

    move/from16 v21, v14

    move v7, v4

    :goto_5b
    move v4, v8

    move v8, v15

    goto/16 :goto_61

    :pswitch_1f
    move-object v7, v9

    move/from16 v4, v21

    if-nez v11, :cond_8e

    .line 367
    invoke-static {v3, v4, v7}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v8

    .line 368
    iget v9, v7, Lcom/google/android/gms/internal/measurement/W2;->a:I

    .line 369
    invoke-virtual {v0, v14}, Lcom/google/android/gms/internal/measurement/W3;->C(I)Lcom/google/android/gms/internal/measurement/x3;

    move-result-object v11

    if-eqz v11, :cond_90

    .line 370
    invoke-interface {v11, v9}, Lcom/google/android/gms/internal/measurement/x3;->l(I)Z

    move-result v11

    if-eqz v11, :cond_8f

    goto :goto_5c

    .line 371
    :cond_8f
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/W3;->x(Ljava/lang/Object;)Lcom/google/android/gms/internal/measurement/o4;

    move-result-object v1

    int-to-long v5, v9

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v1, v15, v2}, Lcom/google/android/gms/internal/measurement/o4;->c(ILjava/lang/Object;)V

    goto :goto_5a

    .line 372
    :cond_90
    :goto_5c
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v10, v12, v5, v6, v9}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 373
    invoke-virtual {v10, v12, v1, v2, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_5a

    :pswitch_20
    move-object v7, v9

    move/from16 v4, v21

    const/4 v8, 0x2

    if-ne v11, v8, :cond_8e

    .line 374
    invoke-static {v3, v4, v7}, Lcom/google/android/gms/internal/measurement/T2;->g([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v8

    .line 375
    iget-object v9, v7, Lcom/google/android/gms/internal/measurement/W2;->c:Ljava/lang/Object;

    invoke-virtual {v10, v12, v5, v6, v9}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 376
    invoke-virtual {v10, v12, v1, v2, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_5a

    :pswitch_21
    move-object v7, v9

    move/from16 v4, v21

    const/4 v8, 0x2

    if-ne v11, v8, :cond_91

    .line 377
    invoke-virtual {v0, v13, v14, v12}, Lcom/google/android/gms/internal/measurement/W3;->m(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 378
    invoke-virtual {v0, v14}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    move-result-object v2

    move/from16 v5, p4

    move-object v6, v7

    .line 379
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/measurement/T2;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/measurement/f4;[BIILcom/google/android/gms/internal/measurement/W2;)I

    move-result v2

    move-object v9, v6

    .line 380
    invoke-virtual {v0, v13, v14, v12, v1}, Lcom/google/android/gms/internal/measurement/W3;->p(IILjava/lang/Object;Ljava/lang/Object;)V

    move v7, v4

    move/from16 v21, v14

    move v8, v15

    goto/16 :goto_59

    :cond_91
    move-object v9, v7

    move v7, v4

    :cond_92
    move/from16 v21, v14

    :cond_93
    move v8, v15

    goto/16 :goto_60

    :pswitch_22
    move/from16 v8, v21

    move/from16 v21, v7

    move v7, v8

    const/4 v8, 0x2

    if-ne v11, v8, :cond_92

    .line 381
    invoke-static {v3, v7, v9}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v8

    .line 382
    iget v11, v9, Lcom/google/android/gms/internal/measurement/W2;->a:I

    if-nez v11, :cond_94

    .line 383
    invoke-virtual {v10, v12, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move/from16 v21, v14

    goto :goto_5e

    :cond_94
    and-int v4, v21, v24

    if-eqz v4, :cond_96

    add-int v4, v8, v11

    .line 384
    invoke-static {v3, v8, v4}, Lcom/google/android/gms/internal/measurement/s4;->d([BII)Z

    move-result v4

    if-eqz v4, :cond_95

    goto :goto_5d

    .line 385
    :cond_95
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->a()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    .line 386
    :cond_96
    :goto_5d
    new-instance v4, Ljava/lang/String;

    move/from16 v21, v14

    sget-object v14, Lcom/google/android/gms/internal/measurement/v3;->a:Ljava/nio/charset/Charset;

    invoke-direct {v4, v3, v8, v11, v14}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 387
    invoke-virtual {v10, v12, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/2addr v8, v11

    .line 388
    :goto_5e
    invoke-virtual {v10, v12, v1, v2, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_5b

    :pswitch_23
    move/from16 v7, v21

    move/from16 v21, v14

    if-nez v11, :cond_93

    .line 389
    invoke-static {v3, v7, v9}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    move v8, v15

    .line 390
    iget-wide v14, v9, Lcom/google/android/gms/internal/measurement/W2;->b:J

    cmp-long v11, v14, v25

    if-eqz v11, :cond_97

    const/16 v23, 0x1

    goto :goto_5f

    :cond_97
    move/from16 v23, v18

    :goto_5f
    invoke-static/range {v23 .. v23}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v11

    invoke-virtual {v10, v12, v5, v6, v11}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 391
    invoke-virtual {v10, v12, v1, v2, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_61

    :pswitch_24
    move v8, v15

    move/from16 v7, v21

    const/4 v4, 0x5

    move/from16 v21, v14

    if-ne v11, v4, :cond_98

    .line 392
    invoke-static {v7, v3}, Lcom/google/android/gms/internal/measurement/T2;->i(I[B)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v10, v12, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v4, v7, 0x4

    .line 393
    invoke-virtual {v10, v12, v1, v2, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_61

    :pswitch_25
    move v8, v15

    move/from16 v7, v21

    const/4 v4, 0x1

    move/from16 v21, v14

    if-ne v11, v4, :cond_98

    .line 394
    invoke-static {v7, v3}, Lcom/google/android/gms/internal/measurement/T2;->l(I[B)J

    move-result-wide v14

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v10, v12, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v4, v7, 0x8

    .line 395
    invoke-virtual {v10, v12, v1, v2, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_61

    :pswitch_26
    move v8, v15

    move/from16 v7, v21

    move/from16 v21, v14

    if-nez v11, :cond_98

    .line 396
    invoke-static {v3, v7, v9}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 397
    iget v11, v9, Lcom/google/android/gms/internal/measurement/W2;->a:I

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v10, v12, v5, v6, v11}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 398
    invoke-virtual {v10, v12, v1, v2, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_61

    :pswitch_27
    move v8, v15

    move/from16 v7, v21

    move/from16 v21, v14

    if-nez v11, :cond_98

    .line 399
    invoke-static {v3, v7, v9}, Lcom/google/android/gms/internal/measurement/T2;->k([BILcom/google/android/gms/internal/measurement/W2;)I

    move-result v4

    .line 400
    iget-wide v14, v9, Lcom/google/android/gms/internal/measurement/W2;->b:J

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v11

    invoke-virtual {v10, v12, v5, v6, v11}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 401
    invoke-virtual {v10, v12, v1, v2, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_61

    :pswitch_28
    move v8, v15

    move/from16 v7, v21

    const/4 v4, 0x5

    move/from16 v21, v14

    if-ne v11, v4, :cond_98

    .line 402
    invoke-static {v7, v3}, Lcom/google/android/gms/internal/measurement/T2;->i(I[B)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    .line 403
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v10, v12, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v4, v7, 0x4

    .line 404
    invoke-virtual {v10, v12, v1, v2, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_61

    :pswitch_29
    move v8, v15

    move/from16 v7, v21

    const/4 v4, 0x1

    move/from16 v21, v14

    if-ne v11, v4, :cond_98

    .line 405
    invoke-static {v7, v3}, Lcom/google/android/gms/internal/measurement/T2;->l(I[B)J

    move-result-wide v14

    invoke-static {v14, v15}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v14

    .line 406
    invoke-static {v14, v15}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    invoke-virtual {v10, v12, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v4, v7, 0x8

    .line 407
    invoke-virtual {v10, v12, v1, v2, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_61

    :cond_98
    :goto_60
    move v4, v7

    :goto_61
    move/from16 v10, p5

    move v1, v8

    if-ne v4, v7, :cond_9d

    move/from16 v8, v21

    goto/16 :goto_54

    :goto_62
    if-ne v1, v10, :cond_9a

    if-nez v10, :cond_99

    goto :goto_64

    :cond_99
    move/from16 v5, p4

    move v15, v1

    move-object/from16 v1, v28

    move/from16 v9, v20

    :goto_63
    const v6, 0xfffff

    goto/16 :goto_66

    .line 408
    :cond_9a
    :goto_64
    iget-boolean v2, v0, Lcom/google/android/gms/internal/measurement/W3;->f:Z

    if-eqz v2, :cond_9c

    .line 409
    sget-object v2, Lcom/google/android/gms/internal/measurement/h3;->c:Lcom/google/android/gms/internal/measurement/h3;

    .line 410
    iget-object v5, v9, Lcom/google/android/gms/internal/measurement/W2;->d:Lcom/google/android/gms/internal/measurement/h3;

    if-eq v5, v2, :cond_9c

    .line 411
    iget-object v2, v0, Lcom/google/android/gms/internal/measurement/W3;->e:Lcom/google/android/gms/internal/measurement/T3;

    invoke-virtual {v5, v2, v13}, Lcom/google/android/gms/internal/measurement/h3;->a(Lcom/google/android/gms/internal/measurement/T3;I)Lcom/google/android/gms/internal/measurement/t3$f;

    move-result-object v2

    if-nez v2, :cond_9b

    .line 412
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/W3;->x(Ljava/lang/Object;)Lcom/google/android/gms/internal/measurement/o4;

    move-result-object v5

    move-object v2, v3

    move v3, v4

    move-object v6, v9

    move/from16 v4, p4

    .line 413
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/measurement/T2;->c(I[BIILcom/google/android/gms/internal/measurement/o4;Lcom/google/android/gms/internal/measurement/W2;)I

    move-result v3

    move/from16 v5, p4

    move-object/from16 v6, p6

    move v15, v1

    move v4, v3

    move-object v2, v12

    move v7, v13

    move/from16 v9, v20

    move-object/from16 v1, v28

    const v16, 0xfffff

    :goto_65
    move-object/from16 v3, p2

    goto/16 :goto_1

    .line 414
    :cond_9b
    move-object v0, v12

    check-cast v0, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 415
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$d;->t()Lcom/google/android/gms/internal/measurement/m3;

    .line 416
    new-instance v0, Ljava/lang/NoSuchMethodError;

    invoke-direct {v0}, Ljava/lang/NoSuchMethodError;-><init>()V

    throw v0

    :cond_9c
    move v3, v4

    .line 417
    invoke-static {v12}, Lcom/google/android/gms/internal/measurement/W3;->x(Ljava/lang/Object;)Lcom/google/android/gms/internal/measurement/o4;

    move-result-object v5

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v6, p6

    .line 418
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/measurement/T2;->c(I[BIILcom/google/android/gms/internal/measurement/o4;Lcom/google/android/gms/internal/measurement/W2;)I

    move-result v3

    move v15, v1

    move v5, v4

    move-object v2, v12

    move v7, v13

    move/from16 v9, v20

    move-object/from16 v1, v28

    const v16, 0xfffff

    move v4, v3

    goto :goto_65

    :cond_9d
    move-object/from16 v3, p2

    move/from16 v5, p4

    move-object/from16 v6, p6

    move v15, v1

    move-object v2, v12

    move v7, v13

    move/from16 v9, v20

    move/from16 v8, v21

    goto/16 :goto_55

    :cond_9e
    move/from16 v10, p5

    move/from16 v20, v9

    move-object/from16 v19, v12

    move/from16 v27, v14

    move-object v12, v2

    goto :goto_63

    :goto_66
    if-eq v9, v6, :cond_9f

    int-to-long v2, v9

    .line 419
    invoke-virtual {v1, v12, v2, v3, v14}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 420
    :cond_9f
    iget v1, v0, Lcom/google/android/gms/internal/measurement/W3;->h:I

    :goto_67
    iget v2, v0, Lcom/google/android/gms/internal/measurement/W3;->i:I

    if-ge v1, v2, :cond_a2

    .line 421
    iget-object v2, v0, Lcom/google/android/gms/internal/measurement/W3;->g:[I

    aget v2, v2, v1

    .line 422
    aget v3, v19, v2

    .line 423
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    move-result v3

    const v16, 0xfffff

    and-int v3, v3, v16

    int-to-long v6, v3

    .line 424
    invoke-static {v6, v7, v12}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_a0

    goto :goto_68

    .line 425
    :cond_a0
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->C(I)Lcom/google/android/gms/internal/measurement/x3;

    move-result-object v6

    if-nez v6, :cond_a1

    :goto_68
    add-int/lit8 v1, v1, 0x1

    goto :goto_67

    .line 426
    :cond_a1
    check-cast v3, Lcom/google/android/gms/internal/measurement/Q3;

    .line 427
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/W3;->E(I)Ljava/lang/Object;

    move-result-object v0

    .line 428
    check-cast v0, Lcom/google/android/gms/internal/measurement/P3;

    .line 429
    new-instance v0, Ljava/lang/NoSuchMethodError;

    invoke-direct {v0}, Ljava/lang/NoSuchMethodError;-><init>()V

    throw v0

    :cond_a2
    if-nez v10, :cond_a4

    if-ne v4, v5, :cond_a3

    goto :goto_69

    .line 430
    :cond_a3
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->c()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_a4
    if-gt v4, v5, :cond_a5

    if-ne v15, v10, :cond_a5

    :goto_69
    return v4

    .line 431
    :cond_a5
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->c()Lcom/google/android/gms/internal/measurement/B3;

    move-result-object v0

    throw v0

    :cond_a6
    move-object v12, v2

    .line 432
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static {v12}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Mutating immutable message: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x12
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_18
        :pswitch_11
        :pswitch_16
        :pswitch_17
        :pswitch_10
        :pswitch_f
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_18
        :pswitch_11
        :pswitch_16
        :pswitch_17
        :pswitch_10
        :pswitch_f
        :pswitch_e
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x33
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_26
        :pswitch_1f
        :pswitch_24
        :pswitch_25
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
    .end packed-switch
.end method

.method public final m(IILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/f4;->a()Lcom/google/android/gms/internal/measurement/t3;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p1, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    const p2, 0xfffff

    .line 23
    .line 24
    .line 25
    and-int/2addr p0, p2

    .line 26
    int-to-long v1, p0

    .line 27
    invoke-virtual {p1, p3, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/W3;->F(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/f4;->a()Lcom/google/android/gms/internal/measurement/t3;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p1, p0}, Lcom/google/android/gms/internal/measurement/f4;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p1
.end method

.method public final n(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const v2, 0xfffff

    .line 10
    .line 11
    .line 12
    and-int/2addr v1, v2

    .line 13
    int-to-long v1, v1

    .line 14
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/f4;->a()Lcom/google/android/gms/internal/measurement/t3;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 26
    .line 27
    invoke-virtual {p0, p2, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/W3;->F(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/f4;->a()Lcom/google/android/gms/internal/measurement/t3;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p1, p0}, Lcom/google/android/gms/internal/measurement/f4;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p1
.end method

.method public final p(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v3, v1

    .line 12
    invoke-virtual {v0, p3, v3, v4, p4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 p2, p2, 0x2

    .line 16
    .line 17
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 18
    .line 19
    aget p0, p0, p2

    .line 20
    .line 21
    and-int/2addr p0, v2

    .line 22
    int-to-long v0, p0

    .line 23
    invoke-static {p1, v0, v1, p3}, Lcom/google/android/gms/internal/measurement/q4;->b(IJLjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final q(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, p1, v1, v2, p3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final r(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;I)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3, p2}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p3}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0xfffff

    .line 13
    .line 14
    .line 15
    and-int/2addr v0, v1

    .line 16
    int-to-long v0, v0

    .line 17
    sget-object v2, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 18
    .line 19
    invoke-virtual {v2, p2, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_4

    .line 24
    .line 25
    invoke-virtual {p0, p3}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p0, p3, p1}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_2

    .line 34
    .line 35
    invoke-static {v3}, Lcom/google/android/gms/internal/measurement/W3;->F(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v2, p1, v0, v1, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {p2}, Lcom/google/android/gms/internal/measurement/f4;->a()Lcom/google/android/gms/internal/measurement/t3;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-interface {p2, v4, v3}, Lcom/google/android/gms/internal/measurement/f4;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, p1, v0, v1, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-virtual {p0, p3, p1}, Lcom/google/android/gms/internal/measurement/W3;->t(ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    invoke-virtual {v2, p1, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/W3;->F(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p3

    .line 67
    if-nez p3, :cond_3

    .line 68
    .line 69
    invoke-interface {p2}, Lcom/google/android/gms/internal/measurement/f4;->a()Lcom/google/android/gms/internal/measurement/t3;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    invoke-interface {p2, p3, p0}, Lcom/google/android/gms/internal/measurement/f4;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, p1, v0, v1, p3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    move-object p0, p3

    .line 80
    :cond_3
    invoke-interface {p2, p0, v3}, Lcom/google/android/gms/internal/measurement/f4;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 87
    .line 88
    aget p0, p0, p3

    .line 89
    .line 90
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    new-instance p3, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v0, "Source subfield "

    .line 97
    .line 98
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string p0, " is present but null: "

    .line 105
    .line 106
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p1
.end method

.method public final s(Ljava/lang/Object;IIII)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;IIII)Z"
        }
    .end annotation

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    if-ne p3, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/measurement/W3;->z(ILjava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0

    .line 11
    :cond_0
    and-int p0, p4, p5

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final t(ILjava/lang/Object;)V
    .locals 4

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 4
    .line 5
    aget p0, p0, p1

    .line 6
    .line 7
    const p1, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p1, p0

    .line 11
    int-to-long v0, p1

    .line 12
    const-wide/32 v2, 0xfffff

    .line 13
    .line 14
    .line 15
    cmp-long p1, v0, v2

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    ushr-int/lit8 p0, p0, 0x14

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    shl-int p0, p1, p0

    .line 24
    .line 25
    sget-object p1, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 26
    .line 27
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    or-int/2addr p0, p1

    .line 32
    invoke-static {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4;->b(IJLjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final u(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 2
    .line 3
    aget v1, v0, p2

    .line 4
    .line 5
    invoke-virtual {p0, v1, p2, p3}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const v3, 0xfffff

    .line 17
    .line 18
    .line 19
    and-int/2addr v2, v3

    .line 20
    int-to-long v4, v2

    .line 21
    sget-object v2, Lcom/google/android/gms/internal/measurement/W3;->l:Lsun/misc/Unsafe;

    .line 22
    .line 23
    invoke-virtual {v2, p3, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    if-eqz v6, :cond_4

    .line 28
    .line 29
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/measurement/W3;->D(I)Lcom/google/android/gms/internal/measurement/f4;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p0, v1, p2, p1}, Lcom/google/android/gms/internal/measurement/W3;->y(IILjava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_2

    .line 38
    .line 39
    invoke-static {v6}, Lcom/google/android/gms/internal/measurement/W3;->F(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_1

    .line 44
    .line 45
    invoke-virtual {v2, p1, v4, v5, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-interface {p3}, Lcom/google/android/gms/internal/measurement/f4;->a()Lcom/google/android/gms/internal/measurement/t3;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-interface {p3, p0, v6}, Lcom/google/android/gms/internal/measurement/f4;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, p1, v4, v5, p0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    add-int/lit8 p2, p2, 0x2

    .line 60
    .line 61
    aget p0, v0, p2

    .line 62
    .line 63
    and-int/2addr p0, v3

    .line 64
    int-to-long p2, p0

    .line 65
    invoke-static {v1, p2, p3, p1}, Lcom/google/android/gms/internal/measurement/q4;->b(IJLjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    invoke-virtual {v2, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/W3;->F(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-nez p2, :cond_3

    .line 78
    .line 79
    invoke-interface {p3}, Lcom/google/android/gms/internal/measurement/f4;->a()Lcom/google/android/gms/internal/measurement/t3;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-interface {p3, p2, p0}, Lcom/google/android/gms/internal/measurement/f4;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, p1, v4, v5, p2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object p0, p2

    .line 90
    :cond_3
    invoke-interface {p3, p0, v6}, Lcom/google/android/gms/internal/measurement/f4;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 95
    .line 96
    aget p1, v0, p2

    .line 97
    .line 98
    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    new-instance p3, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    const-string v0, "Source subfield "

    .line 105
    .line 106
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string p1, " is present but null: "

    .line 113
    .line 114
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p0
.end method

.method public final v(I)I
    .locals 0

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 4
    .line 5
    aget p0, p0, p1

    .line 6
    .line 7
    return p0
.end method

.method public final y(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    add-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 4
    .line 5
    aget p0, p0, p2

    .line 6
    .line 7
    const p2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p0, p2

    .line 11
    int-to-long v0, p0

    .line 12
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1, p3}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-ne p0, p1, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final z(ILjava/lang/Object;)Z
    .locals 6

    .line 1
    add-int/lit8 v0, p1, 0x2

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/gms/internal/measurement/W3;->a:[I

    .line 4
    .line 5
    aget v0, v1, v0

    .line 6
    .line 7
    const v1, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int v2, v0, v1

    .line 11
    .line 12
    int-to-long v2, v2

    .line 13
    const-wide/32 v4, 0xfffff

    .line 14
    .line 15
    .line 16
    cmp-long v4, v2, v4

    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    if-nez v4, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/W3;->v(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    and-int p1, p0, v1

    .line 26
    .line 27
    int-to-long v0, p1

    .line 28
    const/high16 p1, 0xff00000

    .line 29
    .line 30
    and-int/2addr p0, p1

    .line 31
    ushr-int/lit8 p0, p0, 0x14

    .line 32
    .line 33
    const-wide/16 v2, 0x0

    .line 34
    .line 35
    packed-switch p0, :pswitch_data_0

    .line 36
    .line 37
    .line 38
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 39
    .line 40
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :pswitch_0
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_3

    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :pswitch_1
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 53
    .line 54
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 55
    .line 56
    .line 57
    move-result-wide p0

    .line 58
    cmp-long p0, p0, v2

    .line 59
    .line 60
    if-eqz p0, :cond_3

    .line 61
    .line 62
    goto/16 :goto_0

    .line 63
    .line 64
    :pswitch_2
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 65
    .line 66
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    if-eqz p0, :cond_3

    .line 71
    .line 72
    goto/16 :goto_0

    .line 73
    .line 74
    :pswitch_3
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 75
    .line 76
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 77
    .line 78
    .line 79
    move-result-wide p0

    .line 80
    cmp-long p0, p0, v2

    .line 81
    .line 82
    if-eqz p0, :cond_3

    .line 83
    .line 84
    goto/16 :goto_0

    .line 85
    .line 86
    :pswitch_4
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 87
    .line 88
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    if-eqz p0, :cond_3

    .line 93
    .line 94
    goto/16 :goto_0

    .line 95
    .line 96
    :pswitch_5
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 97
    .line 98
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    if-eqz p0, :cond_3

    .line 103
    .line 104
    goto/16 :goto_0

    .line 105
    .line 106
    :pswitch_6
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 107
    .line 108
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    if-eqz p0, :cond_3

    .line 113
    .line 114
    goto/16 :goto_0

    .line 115
    .line 116
    :pswitch_7
    sget-object p0, Lcom/google/android/gms/internal/measurement/X2;->b:Lcom/google/android/gms/internal/measurement/c3;

    .line 117
    .line 118
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/c3;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    if-nez p0, :cond_3

    .line 127
    .line 128
    goto/16 :goto_0

    .line 129
    .line 130
    :pswitch_8
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    if-eqz p0, :cond_3

    .line 135
    .line 136
    goto/16 :goto_0

    .line 137
    .line 138
    :pswitch_9
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4;->j(JLjava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    instance-of p1, p0, Ljava/lang/String;

    .line 143
    .line 144
    if-eqz p1, :cond_0

    .line 145
    .line 146
    check-cast p0, Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 149
    .line 150
    .line 151
    move-result p0

    .line 152
    if-nez p0, :cond_3

    .line 153
    .line 154
    goto/16 :goto_0

    .line 155
    .line 156
    :cond_0
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/X2;

    .line 157
    .line 158
    if-eqz p1, :cond_1

    .line 159
    .line 160
    sget-object p1, Lcom/google/android/gms/internal/measurement/X2;->b:Lcom/google/android/gms/internal/measurement/c3;

    .line 161
    .line 162
    invoke-virtual {p1, p0}, Lcom/google/android/gms/internal/measurement/c3;->equals(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    if-nez p0, :cond_3

    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 171
    .line 172
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 173
    .line 174
    .line 175
    throw p0

    .line 176
    :pswitch_a
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 177
    .line 178
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->i(JLjava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result p0

    .line 182
    return p0

    .line 183
    :pswitch_b
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 184
    .line 185
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 186
    .line 187
    .line 188
    move-result p0

    .line 189
    if-eqz p0, :cond_3

    .line 190
    .line 191
    goto :goto_0

    .line 192
    :pswitch_c
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 193
    .line 194
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 195
    .line 196
    .line 197
    move-result-wide p0

    .line 198
    cmp-long p0, p0, v2

    .line 199
    .line 200
    if-eqz p0, :cond_3

    .line 201
    .line 202
    goto :goto_0

    .line 203
    :pswitch_d
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 204
    .line 205
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 206
    .line 207
    .line 208
    move-result p0

    .line 209
    if-eqz p0, :cond_3

    .line 210
    .line 211
    goto :goto_0

    .line 212
    :pswitch_e
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 213
    .line 214
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 215
    .line 216
    .line 217
    move-result-wide p0

    .line 218
    cmp-long p0, p0, v2

    .line 219
    .line 220
    if-eqz p0, :cond_3

    .line 221
    .line 222
    goto :goto_0

    .line 223
    :pswitch_f
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 224
    .line 225
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 226
    .line 227
    .line 228
    move-result-wide p0

    .line 229
    cmp-long p0, p0, v2

    .line 230
    .line 231
    if-eqz p0, :cond_3

    .line 232
    .line 233
    goto :goto_0

    .line 234
    :pswitch_10
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 235
    .line 236
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->h(JLjava/lang/Object;)F

    .line 237
    .line 238
    .line 239
    move-result p0

    .line 240
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 241
    .line 242
    .line 243
    move-result p0

    .line 244
    if-eqz p0, :cond_3

    .line 245
    .line 246
    goto :goto_0

    .line 247
    :pswitch_11
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 248
    .line 249
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->a(JLjava/lang/Object;)D

    .line 250
    .line 251
    .line 252
    move-result-wide p0

    .line 253
    invoke-static {p0, p1}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 254
    .line 255
    .line 256
    move-result-wide p0

    .line 257
    cmp-long p0, p0, v2

    .line 258
    .line 259
    if-eqz p0, :cond_3

    .line 260
    .line 261
    goto :goto_0

    .line 262
    :cond_2
    ushr-int/lit8 p0, v0, 0x14

    .line 263
    .line 264
    shl-int p0, v5, p0

    .line 265
    .line 266
    sget-object p1, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 267
    .line 268
    invoke-virtual {p1, v2, v3, p2}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 269
    .line 270
    .line 271
    move-result p1

    .line 272
    and-int/2addr p0, p1

    .line 273
    if-eqz p0, :cond_3

    .line 274
    .line 275
    :goto_0
    return v5

    .line 276
    :cond_3
    const/4 p0, 0x0

    .line 277
    return p0

    .line 278
    nop

    .line 279
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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
