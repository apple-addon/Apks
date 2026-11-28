.class public LK2/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK2/a$a;
    }
.end annotation


# static fields
.field public static final A:I = -0x1

.field public static final B:I = -0x1

.field public static final C:Landroid/graphics/Bitmap$Config;

.field public static final q:Ljava/lang/String; = "a"

.field public static final r:I = 0x0

.field public static final s:I = 0x1

.field public static final t:I = 0x2

.field public static final u:I = 0x3

.field public static final v:I = 0x1000

.field public static final w:I = 0x0

.field public static final x:I = 0x1

.field public static final y:I = 0x2

.field public static final z:I = 0x3


# instance fields
.field public a:[I

.field public b:Ljava/nio/ByteBuffer;

.field public final c:[B

.field public d:LK2/d;

.field public e:[S

.field public f:[B

.field public g:[B

.field public h:[B

.field public i:[I

.field public j:I

.field public k:[B

.field public l:LK2/c;

.field public m:LK2/a$a;

.field public n:Landroid/graphics/Bitmap;

.field public o:Z

.field public p:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    sput-object v0, LK2/a;->C:Landroid/graphics/Bitmap$Config;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(LK2/a$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x100

    .line 5
    .line 6
    new-array v0, v0, [B

    .line 7
    .line 8
    iput-object v0, p0, LK2/a;->c:[B

    .line 9
    .line 10
    iput-object p1, p0, LK2/a;->m:LK2/a$a;

    .line 11
    .line 12
    new-instance p1, LK2/c;

    .line 13
    .line 14
    invoke-direct {p1}, LK2/c;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, LK2/a;->l:LK2/c;

    .line 18
    .line 19
    return-void
.end method

.method public static u(Landroid/graphics/Bitmap;)V
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0xc
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget v0, p0, LK2/a;->j:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget-object v1, p0, LK2/a;->l:LK2/c;

    .line 6
    .line 7
    iget v1, v1, LK2/c;->c:I

    .line 8
    .line 9
    rem-int/2addr v0, v1

    .line 10
    iput v0, p0, LK2/a;->j:I

    .line 11
    .line 12
    return-void
.end method

.method public b()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LK2/a;->l:LK2/c;

    .line 3
    .line 4
    iput-object v0, p0, LK2/a;->k:[B

    .line 5
    .line 6
    iput-object v0, p0, LK2/a;->h:[B

    .line 7
    .line 8
    iput-object v0, p0, LK2/a;->i:[I

    .line 9
    .line 10
    iget-object v1, p0, LK2/a;->n:Landroid/graphics/Bitmap;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v2, p0, LK2/a;->m:LK2/a$a;

    .line 15
    .line 16
    invoke-interface {v2, v1}, LK2/a$a;->a(Landroid/graphics/Bitmap;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iput-object v0, p0, LK2/a;->n:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    iput-object v0, p0, LK2/a;->b:Ljava/nio/ByteBuffer;

    .line 22
    .line 23
    return-void
.end method

.method public final c(LK2/b;)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v2, v0, LK2/a;->b:Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    iget v3, v1, LK2/b;->j:I

    .line 10
    .line 11
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 12
    .line 13
    .line 14
    :cond_0
    if-nez v1, :cond_1

    .line 15
    .line 16
    iget-object v1, v0, LK2/a;->l:LK2/c;

    .line 17
    .line 18
    iget v2, v1, LK2/c;->f:I

    .line 19
    .line 20
    iget v1, v1, LK2/c;->g:I

    .line 21
    .line 22
    :goto_0
    mul-int v2, v2, v1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    iget v2, v1, LK2/b;->c:I

    .line 26
    .line 27
    iget v1, v1, LK2/b;->d:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :goto_1
    iget-object v1, v0, LK2/a;->h:[B

    .line 31
    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    array-length v1, v1

    .line 35
    if-ge v1, v2, :cond_3

    .line 36
    .line 37
    :cond_2
    new-array v1, v2, [B

    .line 38
    .line 39
    iput-object v1, v0, LK2/a;->h:[B

    .line 40
    .line 41
    :cond_3
    iget-object v1, v0, LK2/a;->e:[S

    .line 42
    .line 43
    const/16 v3, 0x1000

    .line 44
    .line 45
    if-nez v1, :cond_4

    .line 46
    .line 47
    new-array v1, v3, [S

    .line 48
    .line 49
    iput-object v1, v0, LK2/a;->e:[S

    .line 50
    .line 51
    :cond_4
    iget-object v1, v0, LK2/a;->f:[B

    .line 52
    .line 53
    if-nez v1, :cond_5

    .line 54
    .line 55
    new-array v1, v3, [B

    .line 56
    .line 57
    iput-object v1, v0, LK2/a;->f:[B

    .line 58
    .line 59
    :cond_5
    iget-object v1, v0, LK2/a;->g:[B

    .line 60
    .line 61
    if-nez v1, :cond_6

    .line 62
    .line 63
    const/16 v1, 0x1001

    .line 64
    .line 65
    new-array v1, v1, [B

    .line 66
    .line 67
    iput-object v1, v0, LK2/a;->g:[B

    .line 68
    .line 69
    :cond_6
    invoke-virtual/range {p0 .. p0}, LK2/a;->p()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    const/4 v4, 0x1

    .line 74
    shl-int v5, v4, v1

    .line 75
    .line 76
    add-int/lit8 v6, v5, 0x1

    .line 77
    .line 78
    add-int/lit8 v7, v5, 0x2

    .line 79
    .line 80
    add-int/2addr v1, v4

    .line 81
    shl-int v8, v4, v1

    .line 82
    .line 83
    sub-int/2addr v8, v4

    .line 84
    const/4 v9, 0x0

    .line 85
    const/4 v10, 0x0

    .line 86
    :goto_2
    if-ge v10, v5, :cond_7

    .line 87
    .line 88
    iget-object v11, v0, LK2/a;->e:[S

    .line 89
    .line 90
    aput-short v9, v11, v10

    .line 91
    .line 92
    iget-object v11, v0, LK2/a;->f:[B

    .line 93
    .line 94
    int-to-byte v12, v10

    .line 95
    aput-byte v12, v11, v10

    .line 96
    .line 97
    add-int/lit8 v10, v10, 0x1

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_7
    const/4 v10, -0x1

    .line 101
    move/from16 v19, v1

    .line 102
    .line 103
    move/from16 v17, v7

    .line 104
    .line 105
    move/from16 v18, v8

    .line 106
    .line 107
    const/4 v11, 0x0

    .line 108
    const/4 v12, 0x0

    .line 109
    const/4 v13, 0x0

    .line 110
    const/4 v14, 0x0

    .line 111
    const/4 v15, 0x0

    .line 112
    const/16 v16, 0x0

    .line 113
    .line 114
    const/16 v20, -0x1

    .line 115
    .line 116
    const/16 v21, 0x0

    .line 117
    .line 118
    const/16 v22, 0x0

    .line 119
    .line 120
    :goto_3
    if-ge v11, v2, :cond_14

    .line 121
    .line 122
    const/4 v9, 0x3

    .line 123
    if-nez v12, :cond_9

    .line 124
    .line 125
    invoke-virtual/range {p0 .. p0}, LK2/a;->s()I

    .line 126
    .line 127
    .line 128
    move-result v12

    .line 129
    if-gtz v12, :cond_8

    .line 130
    .line 131
    iput v9, v0, LK2/a;->p:I

    .line 132
    .line 133
    goto/16 :goto_9

    .line 134
    .line 135
    :cond_8
    const/4 v13, 0x0

    .line 136
    :cond_9
    iget-object v3, v0, LK2/a;->c:[B

    .line 137
    .line 138
    aget-byte v3, v3, v13

    .line 139
    .line 140
    and-int/lit16 v3, v3, 0xff

    .line 141
    .line 142
    shl-int/2addr v3, v14

    .line 143
    add-int/2addr v15, v3

    .line 144
    add-int/lit8 v14, v14, 0x8

    .line 145
    .line 146
    add-int/2addr v13, v4

    .line 147
    add-int/2addr v12, v10

    .line 148
    move/from16 v3, v17

    .line 149
    .line 150
    move/from16 v4, v19

    .line 151
    .line 152
    move/from16 v23, v20

    .line 153
    .line 154
    move/from16 v24, v21

    .line 155
    .line 156
    :goto_4
    if-lt v14, v4, :cond_13

    .line 157
    .line 158
    and-int v10, v15, v18

    .line 159
    .line 160
    shr-int/2addr v15, v4

    .line 161
    sub-int/2addr v14, v4

    .line 162
    if-ne v10, v5, :cond_a

    .line 163
    .line 164
    move v4, v1

    .line 165
    move v3, v7

    .line 166
    move/from16 v18, v8

    .line 167
    .line 168
    const/4 v10, -0x1

    .line 169
    const/16 v23, -0x1

    .line 170
    .line 171
    goto :goto_4

    .line 172
    :cond_a
    if-le v10, v3, :cond_b

    .line 173
    .line 174
    iput v9, v0, LK2/a;->p:I

    .line 175
    .line 176
    goto :goto_5

    .line 177
    :cond_b
    if-ne v10, v6, :cond_c

    .line 178
    .line 179
    :goto_5
    move/from16 v17, v3

    .line 180
    .line 181
    move/from16 v19, v4

    .line 182
    .line 183
    move/from16 v20, v23

    .line 184
    .line 185
    move/from16 v21, v24

    .line 186
    .line 187
    const/16 v3, 0x1000

    .line 188
    .line 189
    const/4 v4, 0x1

    .line 190
    const/4 v9, 0x0

    .line 191
    const/4 v10, -0x1

    .line 192
    goto :goto_3

    .line 193
    :cond_c
    move/from16 v19, v1

    .line 194
    .line 195
    move/from16 v9, v23

    .line 196
    .line 197
    const/4 v1, -0x1

    .line 198
    if-ne v9, v1, :cond_d

    .line 199
    .line 200
    iget-object v9, v0, LK2/a;->g:[B

    .line 201
    .line 202
    add-int/lit8 v21, v22, 0x1

    .line 203
    .line 204
    iget-object v1, v0, LK2/a;->f:[B

    .line 205
    .line 206
    aget-byte v1, v1, v10

    .line 207
    .line 208
    aput-byte v1, v9, v22

    .line 209
    .line 210
    move/from16 v23, v10

    .line 211
    .line 212
    move/from16 v24, v23

    .line 213
    .line 214
    move/from16 v1, v19

    .line 215
    .line 216
    move/from16 v22, v21

    .line 217
    .line 218
    const/4 v9, 0x3

    .line 219
    const/4 v10, -0x1

    .line 220
    goto :goto_4

    .line 221
    :cond_d
    if-lt v10, v3, :cond_e

    .line 222
    .line 223
    iget-object v1, v0, LK2/a;->g:[B

    .line 224
    .line 225
    add-int/lit8 v21, v22, 0x1

    .line 226
    .line 227
    move/from16 v25, v6

    .line 228
    .line 229
    move/from16 v6, v24

    .line 230
    .line 231
    int-to-byte v6, v6

    .line 232
    aput-byte v6, v1, v22

    .line 233
    .line 234
    move v1, v9

    .line 235
    move/from16 v22, v21

    .line 236
    .line 237
    goto :goto_6

    .line 238
    :cond_e
    move/from16 v25, v6

    .line 239
    .line 240
    move v1, v10

    .line 241
    :goto_6
    if-lt v1, v5, :cond_f

    .line 242
    .line 243
    iget-object v6, v0, LK2/a;->g:[B

    .line 244
    .line 245
    add-int/lit8 v21, v22, 0x1

    .line 246
    .line 247
    move/from16 v24, v5

    .line 248
    .line 249
    iget-object v5, v0, LK2/a;->f:[B

    .line 250
    .line 251
    aget-byte v5, v5, v1

    .line 252
    .line 253
    aput-byte v5, v6, v22

    .line 254
    .line 255
    iget-object v5, v0, LK2/a;->e:[S

    .line 256
    .line 257
    aget-short v1, v5, v1

    .line 258
    .line 259
    move/from16 v22, v21

    .line 260
    .line 261
    move/from16 v5, v24

    .line 262
    .line 263
    goto :goto_6

    .line 264
    :cond_f
    move/from16 v24, v5

    .line 265
    .line 266
    iget-object v5, v0, LK2/a;->f:[B

    .line 267
    .line 268
    aget-byte v1, v5, v1

    .line 269
    .line 270
    and-int/lit16 v1, v1, 0xff

    .line 271
    .line 272
    iget-object v6, v0, LK2/a;->g:[B

    .line 273
    .line 274
    add-int/lit8 v21, v22, 0x1

    .line 275
    .line 276
    move/from16 v26, v7

    .line 277
    .line 278
    int-to-byte v7, v1

    .line 279
    aput-byte v7, v6, v22

    .line 280
    .line 281
    const/16 v6, 0x1000

    .line 282
    .line 283
    if-ge v3, v6, :cond_10

    .line 284
    .line 285
    iget-object v6, v0, LK2/a;->e:[S

    .line 286
    .line 287
    int-to-short v9, v9

    .line 288
    aput-short v9, v6, v3

    .line 289
    .line 290
    aput-byte v7, v5, v3

    .line 291
    .line 292
    add-int/lit8 v3, v3, 0x1

    .line 293
    .line 294
    and-int v5, v3, v18

    .line 295
    .line 296
    if-nez v5, :cond_10

    .line 297
    .line 298
    const/16 v5, 0x1000

    .line 299
    .line 300
    if-ge v3, v5, :cond_11

    .line 301
    .line 302
    add-int/lit8 v4, v4, 0x1

    .line 303
    .line 304
    add-int v18, v18, v3

    .line 305
    .line 306
    goto :goto_7

    .line 307
    :cond_10
    const/16 v5, 0x1000

    .line 308
    .line 309
    :cond_11
    :goto_7
    move/from16 v22, v21

    .line 310
    .line 311
    :goto_8
    if-lez v22, :cond_12

    .line 312
    .line 313
    add-int/lit8 v22, v22, -0x1

    .line 314
    .line 315
    iget-object v6, v0, LK2/a;->h:[B

    .line 316
    .line 317
    add-int/lit8 v7, v16, 0x1

    .line 318
    .line 319
    iget-object v9, v0, LK2/a;->g:[B

    .line 320
    .line 321
    aget-byte v9, v9, v22

    .line 322
    .line 323
    aput-byte v9, v6, v16

    .line 324
    .line 325
    add-int/lit8 v11, v11, 0x1

    .line 326
    .line 327
    move/from16 v16, v7

    .line 328
    .line 329
    goto :goto_8

    .line 330
    :cond_12
    move/from16 v23, v10

    .line 331
    .line 332
    move/from16 v5, v24

    .line 333
    .line 334
    move/from16 v6, v25

    .line 335
    .line 336
    move/from16 v7, v26

    .line 337
    .line 338
    const/4 v9, 0x3

    .line 339
    const/4 v10, -0x1

    .line 340
    move/from16 v24, v1

    .line 341
    .line 342
    move/from16 v1, v19

    .line 343
    .line 344
    goto/16 :goto_4

    .line 345
    .line 346
    :cond_13
    move/from16 v25, v6

    .line 347
    .line 348
    move/from16 v9, v23

    .line 349
    .line 350
    move/from16 v6, v24

    .line 351
    .line 352
    move/from16 v17, v3

    .line 353
    .line 354
    move/from16 v19, v4

    .line 355
    .line 356
    move/from16 v21, v6

    .line 357
    .line 358
    move/from16 v20, v9

    .line 359
    .line 360
    move/from16 v6, v25

    .line 361
    .line 362
    const/16 v3, 0x1000

    .line 363
    .line 364
    const/4 v4, 0x1

    .line 365
    const/4 v9, 0x0

    .line 366
    goto/16 :goto_3

    .line 367
    .line 368
    :cond_14
    :goto_9
    move/from16 v1, v16

    .line 369
    .line 370
    :goto_a
    if-ge v1, v2, :cond_15

    .line 371
    .line 372
    iget-object v3, v0, LK2/a;->h:[B

    .line 373
    .line 374
    const/4 v4, 0x0

    .line 375
    aput-byte v4, v3, v1

    .line 376
    .line 377
    add-int/lit8 v1, v1, 0x1

    .line 378
    .line 379
    goto :goto_a

    .line 380
    :cond_15
    return-void
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, LK2/a;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public e()[B
    .locals 1

    .line 1
    iget-object v0, p0, LK2/a;->k:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public f(I)I
    .locals 2

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LK2/a;->l:LK2/c;

    .line 4
    .line 5
    iget v1, v0, LK2/c;->c:I

    .line 6
    .line 7
    if-ge p1, v1, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, LK2/c;->e:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, LK2/b;

    .line 16
    .line 17
    iget p1, p1, LK2/b;->i:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, -0x1

    .line 21
    :goto_0
    return p1
.end method

.method public g()I
    .locals 1

    .line 1
    iget-object v0, p0, LK2/a;->l:LK2/c;

    .line 2
    .line 3
    iget v0, v0, LK2/c;->c:I

    .line 4
    .line 5
    return v0
.end method

.method public final h()LK2/d;
    .locals 1

    .line 1
    iget-object v0, p0, LK2/a;->d:LK2/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LK2/d;

    .line 6
    .line 7
    invoke-direct {v0}, LK2/d;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LK2/a;->d:LK2/d;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LK2/a;->d:LK2/d;

    .line 13
    .line 14
    return-object v0
.end method

.method public i()I
    .locals 1

    .line 1
    iget-object v0, p0, LK2/a;->l:LK2/c;

    .line 2
    .line 3
    iget v0, v0, LK2/c;->g:I

    .line 4
    .line 5
    return v0
.end method

.method public j()I
    .locals 1

    .line 1
    iget-object v0, p0, LK2/a;->l:LK2/c;

    .line 2
    .line 3
    iget v0, v0, LK2/c;->m:I

    .line 4
    .line 5
    return v0
.end method

.method public final k()Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    iget-object v0, p0, LK2/a;->m:LK2/a$a;

    .line 2
    .line 3
    iget-object v1, p0, LK2/a;->l:LK2/c;

    .line 4
    .line 5
    iget v2, v1, LK2/c;->f:I

    .line 6
    .line 7
    iget v1, v1, LK2/c;->g:I

    .line 8
    .line 9
    sget-object v3, LK2/a;->C:Landroid/graphics/Bitmap$Config;

    .line 10
    .line 11
    invoke-interface {v0, v2, v1, v3}, LK2/a$a;->b(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LK2/a;->l:LK2/c;

    .line 18
    .line 19
    iget v1, v0, LK2/c;->f:I

    .line 20
    .line 21
    iget v0, v0, LK2/c;->g:I

    .line 22
    .line 23
    invoke-static {v1, v0, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_0
    invoke-static {v0}, LK2/a;->u(Landroid/graphics/Bitmap;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public l()I
    .locals 1

    .line 1
    iget-object v0, p0, LK2/a;->l:LK2/c;

    .line 2
    .line 3
    iget v0, v0, LK2/c;->c:I

    .line 4
    .line 5
    if-lez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, LK2/a;->j:I

    .line 8
    .line 9
    if-gez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0, v0}, LK2/a;->f(I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0

    .line 17
    :cond_1
    :goto_0
    const/4 v0, -0x1

    .line 18
    return v0
.end method

.method public declared-synchronized m()Landroid/graphics/Bitmap;
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LK2/a;->l:LK2/c;

    .line 3
    .line 4
    iget v0, v0, LK2/c;->c:I

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    const/4 v2, 0x1

    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    iget v0, p0, LK2/a;->j:I

    .line 11
    .line 12
    if-gez v0, :cond_2

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    goto/16 :goto_4

    .line 17
    .line 18
    :cond_0
    :goto_0
    sget-object v0, LK2/a;->q:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    new-instance v3, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v4, "unable to decode frame, frameCount="

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v4, p0, LK2/a;->l:LK2/c;

    .line 37
    .line 38
    iget v4, v4, LK2/c;->c:I

    .line 39
    .line 40
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v4, " framePointer="

    .line 44
    .line 45
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget v4, p0, LK2/a;->j:I

    .line 49
    .line 50
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-static {v0, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    :cond_1
    iput v2, p0, LK2/a;->p:I

    .line 61
    .line 62
    :cond_2
    iget v0, p0, LK2/a;->p:I

    .line 63
    .line 64
    const/4 v3, 0x0

    .line 65
    if-eq v0, v2, :cond_b

    .line 66
    .line 67
    const/4 v4, 0x2

    .line 68
    if-ne v0, v4, :cond_3

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    const/4 v0, 0x0

    .line 72
    iput v0, p0, LK2/a;->p:I

    .line 73
    .line 74
    iget-object v4, p0, LK2/a;->l:LK2/c;

    .line 75
    .line 76
    iget-object v4, v4, LK2/c;->e:Ljava/util/List;

    .line 77
    .line 78
    iget v5, p0, LK2/a;->j:I

    .line 79
    .line 80
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    check-cast v4, LK2/b;

    .line 85
    .line 86
    iget v5, p0, LK2/a;->j:I

    .line 87
    .line 88
    sub-int/2addr v5, v2

    .line 89
    if-ltz v5, :cond_4

    .line 90
    .line 91
    iget-object v6, p0, LK2/a;->l:LK2/c;

    .line 92
    .line 93
    iget-object v6, v6, LK2/c;->e:Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {v6, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    check-cast v5, LK2/b;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_4
    move-object v5, v3

    .line 103
    :goto_1
    iget-object v6, v4, LK2/b;->k:[I

    .line 104
    .line 105
    if-nez v6, :cond_5

    .line 106
    .line 107
    iget-object v6, p0, LK2/a;->l:LK2/c;

    .line 108
    .line 109
    iget-object v6, v6, LK2/c;->a:[I

    .line 110
    .line 111
    iput-object v6, p0, LK2/a;->a:[I

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_5
    iput-object v6, p0, LK2/a;->a:[I

    .line 115
    .line 116
    iget-object v6, p0, LK2/a;->l:LK2/c;

    .line 117
    .line 118
    iget v7, v6, LK2/c;->j:I

    .line 119
    .line 120
    iget v8, v4, LK2/b;->h:I

    .line 121
    .line 122
    if-ne v7, v8, :cond_6

    .line 123
    .line 124
    iput v0, v6, LK2/c;->l:I

    .line 125
    .line 126
    :cond_6
    :goto_2
    iget-boolean v6, v4, LK2/b;->f:Z

    .line 127
    .line 128
    if-eqz v6, :cond_7

    .line 129
    .line 130
    iget-object v6, p0, LK2/a;->a:[I

    .line 131
    .line 132
    iget v7, v4, LK2/b;->h:I

    .line 133
    .line 134
    aget v8, v6, v7

    .line 135
    .line 136
    aput v0, v6, v7

    .line 137
    .line 138
    move v0, v8

    .line 139
    :cond_7
    iget-object v6, p0, LK2/a;->a:[I

    .line 140
    .line 141
    if-nez v6, :cond_9

    .line 142
    .line 143
    sget-object v0, LK2/a;->q:Ljava/lang/String;

    .line 144
    .line 145
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-eqz v1, :cond_8

    .line 150
    .line 151
    const-string v1, "No Valid Color Table"

    .line 152
    .line 153
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 154
    .line 155
    .line 156
    :cond_8
    iput v2, p0, LK2/a;->p:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 157
    .line 158
    monitor-exit p0

    .line 159
    return-object v3

    .line 160
    :cond_9
    :try_start_1
    invoke-virtual {p0, v4, v5}, LK2/a;->w(LK2/b;LK2/b;)Landroid/graphics/Bitmap;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    iget-boolean v2, v4, LK2/b;->f:Z

    .line 165
    .line 166
    if-eqz v2, :cond_a

    .line 167
    .line 168
    iget-object v2, p0, LK2/a;->a:[I

    .line 169
    .line 170
    iget v3, v4, LK2/b;->h:I

    .line 171
    .line 172
    aput v0, v2, v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 173
    .line 174
    :cond_a
    monitor-exit p0

    .line 175
    return-object v1

    .line 176
    :cond_b
    :goto_3
    :try_start_2
    sget-object v0, LK2/a;->q:Ljava/lang/String;

    .line 177
    .line 178
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-eqz v1, :cond_c

    .line 183
    .line 184
    new-instance v1, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 187
    .line 188
    .line 189
    const-string v2, "Unable to decode frame, status="

    .line 190
    .line 191
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    iget v2, p0, LK2/a;->p:I

    .line 195
    .line 196
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 204
    .line 205
    .line 206
    :cond_c
    monitor-exit p0

    .line 207
    return-object v3

    .line 208
    :goto_4
    monitor-exit p0

    .line 209
    throw v0
.end method

.method public n()I
    .locals 1

    .line 1
    iget v0, p0, LK2/a;->p:I

    .line 2
    .line 3
    return v0
.end method

.method public o()I
    .locals 1

    .line 1
    iget-object v0, p0, LK2/a;->l:LK2/c;

    .line 2
    .line 3
    iget v0, v0, LK2/c;->f:I

    .line 4
    .line 5
    return v0
.end method

.method public final p()I
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, LK2/a;->b:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->get()B

    .line 4
    .line 5
    .line 6
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    and-int/lit16 v0, v0, 0xff

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catch_0
    const/4 v0, 0x1

    .line 11
    iput v0, p0, LK2/a;->p:I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public q(Ljava/io/InputStream;I)I
    .locals 5

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    const/16 v0, 0x4000

    .line 4
    .line 5
    if-lez p2, :cond_0

    .line 6
    .line 7
    add-int/lit16 p2, p2, 0x1000

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 p2, 0x4000

    .line 11
    .line 12
    :goto_0
    :try_start_0
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 13
    .line 14
    invoke-direct {v1, p2}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 15
    .line 16
    .line 17
    new-array p2, v0, [B

    .line 18
    .line 19
    :goto_1
    const/4 v2, 0x0

    .line 20
    invoke-virtual {p1, p2, v2, v0}, Ljava/io/InputStream;->read([BII)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v4, -0x1

    .line 25
    if-eq v3, v4, :cond_1

    .line 26
    .line 27
    invoke-virtual {v1, p2, v2, v3}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :catch_0
    move-exception p2

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    invoke-virtual {v1}, Ljava/io/OutputStream;->flush()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p0, p2}, LK2/a;->r([B)I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_3

    .line 44
    :goto_2
    sget-object v0, LK2/a;->q:Ljava/lang/String;

    .line 45
    .line 46
    const-string v1, "Error reading data from stream"

    .line 47
    .line 48
    invoke-static {v0, v1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 49
    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_2
    const/4 p2, 0x2

    .line 53
    iput p2, p0, LK2/a;->p:I

    .line 54
    .line 55
    :goto_3
    if-eqz p1, :cond_3

    .line 56
    .line 57
    :try_start_1
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 58
    .line 59
    .line 60
    goto :goto_4

    .line 61
    :catch_1
    move-exception p1

    .line 62
    sget-object p2, LK2/a;->q:Ljava/lang/String;

    .line 63
    .line 64
    const-string v0, "Error closing stream"

    .line 65
    .line 66
    invoke-static {p2, v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 67
    .line 68
    .line 69
    :cond_3
    :goto_4
    iget p1, p0, LK2/a;->p:I

    .line 70
    .line 71
    return p1
.end method

.method public r([B)I
    .locals 3

    .line 1
    iput-object p1, p0, LK2/a;->k:[B

    .line 2
    .line 3
    invoke-virtual {p0}, LK2/a;->h()LK2/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, LK2/d;->o([B)LK2/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, LK2/d;->c()LK2/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LK2/a;->l:LK2/c;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, LK2/a;->b:Ljava/nio/ByteBuffer;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LK2/a;->b:Ljava/nio/ByteBuffer;

    .line 29
    .line 30
    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LK2/a;->l:LK2/c;

    .line 36
    .line 37
    iget v0, p1, LK2/c;->f:I

    .line 38
    .line 39
    iget v1, p1, LK2/c;->g:I

    .line 40
    .line 41
    mul-int v2, v0, v1

    .line 42
    .line 43
    new-array v2, v2, [B

    .line 44
    .line 45
    iput-object v2, p0, LK2/a;->h:[B

    .line 46
    .line 47
    mul-int v0, v0, v1

    .line 48
    .line 49
    new-array v0, v0, [I

    .line 50
    .line 51
    iput-object v0, p0, LK2/a;->i:[I

    .line 52
    .line 53
    const/4 v0, 0x0

    .line 54
    iput-boolean v0, p0, LK2/a;->o:Z

    .line 55
    .line 56
    iget-object p1, p1, LK2/c;->e:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_1

    .line 67
    .line 68
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, LK2/b;

    .line 73
    .line 74
    iget v0, v0, LK2/b;->g:I

    .line 75
    .line 76
    const/4 v1, 0x3

    .line 77
    if-ne v0, v1, :cond_0

    .line 78
    .line 79
    const/4 p1, 0x1

    .line 80
    iput-boolean p1, p0, LK2/a;->o:Z

    .line 81
    .line 82
    :cond_1
    iget p1, p0, LK2/a;->p:I

    .line 83
    .line 84
    return p1
.end method

.method public final s()I
    .locals 5

    .line 1
    invoke-virtual {p0}, LK2/a;->p()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    sub-int v2, v0, v1

    .line 11
    .line 12
    :try_start_0
    iget-object v3, p0, LK2/a;->b:Ljava/nio/ByteBuffer;

    .line 13
    .line 14
    iget-object v4, p0, LK2/a;->c:[B

    .line 15
    .line 16
    invoke-virtual {v3, v4, v1, v2}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    add-int/2addr v1, v2

    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception v0

    .line 22
    sget-object v2, LK2/a;->q:Ljava/lang/String;

    .line 23
    .line 24
    const-string v3, "Error Reading Block"

    .line 25
    .line 26
    invoke-static {v2, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    iput v0, p0, LK2/a;->p:I

    .line 31
    .line 32
    :cond_0
    return v1
.end method

.method public t()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, LK2/a;->j:I

    .line 3
    .line 4
    return-void
.end method

.method public v(LK2/c;[B)V
    .locals 2

    .line 1
    iput-object p1, p0, LK2/a;->l:LK2/c;

    .line 2
    .line 3
    iput-object p2, p0, LK2/a;->k:[B

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, LK2/a;->p:I

    .line 7
    .line 8
    const/4 v1, -0x1

    .line 9
    iput v1, p0, LK2/a;->j:I

    .line 10
    .line 11
    invoke-static {p2}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iput-object p2, p0, LK2/a;->b:Ljava/nio/ByteBuffer;

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 18
    .line 19
    .line 20
    iget-object p2, p0, LK2/a;->b:Ljava/nio/ByteBuffer;

    .line 21
    .line 22
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 23
    .line 24
    invoke-virtual {p2, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 25
    .line 26
    .line 27
    iput-boolean v0, p0, LK2/a;->o:Z

    .line 28
    .line 29
    iget-object p2, p1, LK2/c;->e:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, LK2/b;

    .line 46
    .line 47
    iget v0, v0, LK2/b;->g:I

    .line 48
    .line 49
    const/4 v1, 0x3

    .line 50
    if-ne v0, v1, :cond_0

    .line 51
    .line 52
    const/4 p2, 0x1

    .line 53
    iput-boolean p2, p0, LK2/a;->o:Z

    .line 54
    .line 55
    :cond_1
    iget p2, p1, LK2/c;->f:I

    .line 56
    .line 57
    iget p1, p1, LK2/c;->g:I

    .line 58
    .line 59
    mul-int v0, p2, p1

    .line 60
    .line 61
    new-array v0, v0, [B

    .line 62
    .line 63
    iput-object v0, p0, LK2/a;->h:[B

    .line 64
    .line 65
    mul-int p2, p2, p1

    .line 66
    .line 67
    new-array p1, p2, [I

    .line 68
    .line 69
    iput-object p1, p0, LK2/a;->i:[I

    .line 70
    .line 71
    return-void
.end method

.method public final w(LK2/b;LK2/b;)Landroid/graphics/Bitmap;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, LK2/a;->l:LK2/c;

    .line 8
    .line 9
    iget v12, v3, LK2/c;->f:I

    .line 10
    .line 11
    iget v13, v3, LK2/c;->g:I

    .line 12
    .line 13
    iget-object v14, v0, LK2/a;->i:[I

    .line 14
    .line 15
    const/4 v15, 0x3

    .line 16
    const/16 v16, 0x0

    .line 17
    .line 18
    const/4 v11, 0x2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    iget v2, v2, LK2/b;->g:I

    .line 22
    .line 23
    if-lez v2, :cond_1

    .line 24
    .line 25
    if-ne v2, v11, :cond_2

    .line 26
    .line 27
    iget-boolean v2, v1, LK2/b;->f:Z

    .line 28
    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    iget v2, v3, LK2/c;->l:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v2, 0x0

    .line 35
    :goto_0
    invoke-static {v14, v2}, Ljava/util/Arrays;->fill([II)V

    .line 36
    .line 37
    .line 38
    :cond_1
    const/4 v2, 0x2

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    if-ne v2, v15, :cond_1

    .line 41
    .line 42
    iget-object v4, v0, LK2/a;->n:Landroid/graphics/Bitmap;

    .line 43
    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    const/4 v8, 0x0

    .line 47
    const/4 v9, 0x0

    .line 48
    const/4 v6, 0x0

    .line 49
    move-object v5, v14

    .line 50
    move v7, v12

    .line 51
    move v10, v12

    .line 52
    const/4 v2, 0x2

    .line 53
    move v11, v13

    .line 54
    invoke-virtual/range {v4 .. v11}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 55
    .line 56
    .line 57
    :goto_1
    invoke-virtual/range {p0 .. p1}, LK2/a;->c(LK2/b;)V

    .line 58
    .line 59
    .line 60
    const/4 v11, 0x1

    .line 61
    const/16 v3, 0x8

    .line 62
    .line 63
    const/4 v4, 0x0

    .line 64
    const/4 v5, 0x0

    .line 65
    const/4 v6, 0x1

    .line 66
    :goto_2
    iget v7, v1, LK2/b;->d:I

    .line 67
    .line 68
    if-ge v4, v7, :cond_b

    .line 69
    .line 70
    iget-boolean v8, v1, LK2/b;->e:Z

    .line 71
    .line 72
    if-eqz v8, :cond_7

    .line 73
    .line 74
    if-lt v5, v7, :cond_6

    .line 75
    .line 76
    add-int/lit8 v6, v6, 0x1

    .line 77
    .line 78
    const/4 v7, 0x4

    .line 79
    if-eq v6, v2, :cond_5

    .line 80
    .line 81
    if-eq v6, v15, :cond_4

    .line 82
    .line 83
    if-eq v6, v7, :cond_3

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_3
    const/4 v3, 0x2

    .line 87
    const/4 v5, 0x1

    .line 88
    goto :goto_3

    .line 89
    :cond_4
    const/4 v3, 0x4

    .line 90
    const/4 v5, 0x2

    .line 91
    goto :goto_3

    .line 92
    :cond_5
    const/4 v5, 0x4

    .line 93
    :cond_6
    :goto_3
    add-int v7, v5, v3

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_7
    move v7, v5

    .line 97
    move v5, v4

    .line 98
    :goto_4
    iget v8, v1, LK2/b;->b:I

    .line 99
    .line 100
    add-int/2addr v5, v8

    .line 101
    iget-object v8, v0, LK2/a;->l:LK2/c;

    .line 102
    .line 103
    iget v9, v8, LK2/c;->g:I

    .line 104
    .line 105
    if-ge v5, v9, :cond_a

    .line 106
    .line 107
    iget v8, v8, LK2/c;->f:I

    .line 108
    .line 109
    mul-int v5, v5, v8

    .line 110
    .line 111
    iget v9, v1, LK2/b;->a:I

    .line 112
    .line 113
    add-int/2addr v9, v5

    .line 114
    iget v10, v1, LK2/b;->c:I

    .line 115
    .line 116
    add-int v2, v9, v10

    .line 117
    .line 118
    add-int v15, v5, v8

    .line 119
    .line 120
    if-ge v15, v2, :cond_8

    .line 121
    .line 122
    add-int v2, v5, v8

    .line 123
    .line 124
    :cond_8
    mul-int v10, v10, v4

    .line 125
    .line 126
    :goto_5
    if-ge v9, v2, :cond_a

    .line 127
    .line 128
    iget-object v5, v0, LK2/a;->h:[B

    .line 129
    .line 130
    add-int/lit8 v8, v10, 0x1

    .line 131
    .line 132
    aget-byte v5, v5, v10

    .line 133
    .line 134
    and-int/lit16 v5, v5, 0xff

    .line 135
    .line 136
    iget-object v10, v0, LK2/a;->a:[I

    .line 137
    .line 138
    aget v5, v10, v5

    .line 139
    .line 140
    if-eqz v5, :cond_9

    .line 141
    .line 142
    aput v5, v14, v9

    .line 143
    .line 144
    :cond_9
    add-int/lit8 v9, v9, 0x1

    .line 145
    .line 146
    move v10, v8

    .line 147
    goto :goto_5

    .line 148
    :cond_a
    add-int/lit8 v4, v4, 0x1

    .line 149
    .line 150
    move v5, v7

    .line 151
    const/4 v2, 0x2

    .line 152
    const/4 v15, 0x3

    .line 153
    goto :goto_2

    .line 154
    :cond_b
    iget-boolean v2, v0, LK2/a;->o:Z

    .line 155
    .line 156
    if-eqz v2, :cond_e

    .line 157
    .line 158
    iget v1, v1, LK2/b;->g:I

    .line 159
    .line 160
    if-eqz v1, :cond_c

    .line 161
    .line 162
    if-ne v1, v11, :cond_e

    .line 163
    .line 164
    :cond_c
    iget-object v1, v0, LK2/a;->n:Landroid/graphics/Bitmap;

    .line 165
    .line 166
    if-nez v1, :cond_d

    .line 167
    .line 168
    invoke-virtual/range {p0 .. p0}, LK2/a;->k()Landroid/graphics/Bitmap;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    iput-object v1, v0, LK2/a;->n:Landroid/graphics/Bitmap;

    .line 173
    .line 174
    :cond_d
    iget-object v4, v0, LK2/a;->n:Landroid/graphics/Bitmap;

    .line 175
    .line 176
    const/4 v8, 0x0

    .line 177
    const/4 v9, 0x0

    .line 178
    const/4 v6, 0x0

    .line 179
    move-object v5, v14

    .line 180
    move v7, v12

    .line 181
    move v10, v12

    .line 182
    move v11, v13

    .line 183
    invoke-virtual/range {v4 .. v11}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    .line 184
    .line 185
    .line 186
    :cond_e
    invoke-virtual/range {p0 .. p0}, LK2/a;->k()Landroid/graphics/Bitmap;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    const/4 v8, 0x0

    .line 191
    const/4 v9, 0x0

    .line 192
    const/4 v6, 0x0

    .line 193
    move-object v4, v1

    .line 194
    move-object v5, v14

    .line 195
    move v7, v12

    .line 196
    move v10, v12

    .line 197
    move v11, v13

    .line 198
    invoke-virtual/range {v4 .. v11}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    .line 199
    .line 200
    .line 201
    return-object v1
.end method
