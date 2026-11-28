.class public final Lcom/google/protobuf/l0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/A0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/protobuf/A0<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final r:[I

.field public static final s:Lsun/misc/Unsafe;


# instance fields
.field public final a:[I

.field public final b:[Ljava/lang/Object;

.field public final c:I

.field public final d:I

.field public final e:Lcom/google/protobuf/g0;

.field public final f:Z

.field public final g:Z

.field public final h:Z

.field public final i:Z

.field public final j:[I

.field public final k:I

.field public final l:I

.field public final m:Lcom/google/protobuf/n0;

.field public final n:Lcom/google/protobuf/S;

.field public final o:Lcom/google/protobuf/L0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/L0<",
            "**>;"
        }
    .end annotation
.end field

.field public final p:Lcom/google/protobuf/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/y<",
            "*>;"
        }
    .end annotation
.end field

.field public final q:Lcom/google/protobuf/Z;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lcom/google/protobuf/l0;->r:[I

    .line 5
    .line 6
    invoke-static {}, Lcom/google/protobuf/R0;->j()Lsun/misc/Unsafe;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>([I[Ljava/lang/Object;IILcom/google/protobuf/g0;Z[IIILcom/google/protobuf/n0;Lcom/google/protobuf/S;Lcom/google/protobuf/L0;Lcom/google/protobuf/y;Lcom/google/protobuf/Z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/l0;->a:[I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/protobuf/l0;->b:[Ljava/lang/Object;

    .line 7
    .line 8
    iput p3, p0, Lcom/google/protobuf/l0;->c:I

    .line 9
    .line 10
    iput p4, p0, Lcom/google/protobuf/l0;->d:I

    .line 11
    .line 12
    instance-of p1, p5, Lcom/google/protobuf/H;

    .line 13
    .line 14
    iput-boolean p1, p0, Lcom/google/protobuf/l0;->g:Z

    .line 15
    .line 16
    iput-boolean p6, p0, Lcom/google/protobuf/l0;->h:Z

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    if-eqz p13, :cond_0

    .line 20
    .line 21
    invoke-virtual {p13, p5}, Lcom/google/protobuf/y;->e(Lcom/google/protobuf/g0;)Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    move p2, p1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p2, 0x0

    .line 30
    :goto_0
    iput-boolean p2, p0, Lcom/google/protobuf/l0;->f:Z

    .line 31
    .line 32
    iput-boolean p1, p0, Lcom/google/protobuf/l0;->i:Z

    .line 33
    .line 34
    iput-object p7, p0, Lcom/google/protobuf/l0;->j:[I

    .line 35
    .line 36
    iput p8, p0, Lcom/google/protobuf/l0;->k:I

    .line 37
    .line 38
    iput p9, p0, Lcom/google/protobuf/l0;->l:I

    .line 39
    .line 40
    iput-object p10, p0, Lcom/google/protobuf/l0;->m:Lcom/google/protobuf/n0;

    .line 41
    .line 42
    iput-object p11, p0, Lcom/google/protobuf/l0;->n:Lcom/google/protobuf/S;

    .line 43
    .line 44
    iput-object p12, p0, Lcom/google/protobuf/l0;->o:Lcom/google/protobuf/L0;

    .line 45
    .line 46
    iput-object p13, p0, Lcom/google/protobuf/l0;->p:Lcom/google/protobuf/y;

    .line 47
    .line 48
    iput-object p5, p0, Lcom/google/protobuf/l0;->e:Lcom/google/protobuf/g0;

    .line 49
    .line 50
    iput-object p14, p0, Lcom/google/protobuf/l0;->q:Lcom/google/protobuf/Z;

    .line 51
    .line 52
    return-void
.end method

.method public static B(Lcom/google/protobuf/e0;Lcom/google/protobuf/n0;Lcom/google/protobuf/S;Lcom/google/protobuf/L0;Lcom/google/protobuf/y;Lcom/google/protobuf/Z;)Lcom/google/protobuf/l0;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    instance-of v1, v0, Lcom/google/protobuf/x0;

    .line 4
    .line 5
    if-nez v1, :cond_1c

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/F0;

    .line 8
    .line 9
    sget-object v1, Lcom/google/protobuf/u0;->PROTO3:Lcom/google/protobuf/u0;

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    iget-object v4, v0, Lcom/google/protobuf/F0;->a:Lcom/google/protobuf/u0;

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    if-ne v4, v1, :cond_0

    .line 16
    .line 17
    move v12, v3

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v12, v5

    .line 20
    :goto_0
    iget-object v1, v0, Lcom/google/protobuf/F0;->d:[Lcom/google/protobuf/C;

    .line 21
    .line 22
    array-length v4, v1

    .line 23
    if-nez v4, :cond_1

    .line 24
    .line 25
    move v9, v5

    .line 26
    move v10, v9

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    aget-object v4, v1, v5

    .line 29
    .line 30
    iget v4, v4, Lcom/google/protobuf/C;->d:I

    .line 31
    .line 32
    array-length v6, v1

    .line 33
    sub-int/2addr v6, v3

    .line 34
    aget-object v6, v1, v6

    .line 35
    .line 36
    iget v6, v6, Lcom/google/protobuf/C;->d:I

    .line 37
    .line 38
    move v9, v4

    .line 39
    move v10, v6

    .line 40
    :goto_1
    array-length v4, v1

    .line 41
    mul-int/lit8 v6, v4, 0x3

    .line 42
    .line 43
    new-array v7, v6, [I

    .line 44
    .line 45
    const/4 v6, 0x2

    .line 46
    mul-int/2addr v4, v6

    .line 47
    new-array v8, v4, [Ljava/lang/Object;

    .line 48
    .line 49
    array-length v4, v1

    .line 50
    move v11, v5

    .line 51
    move v13, v11

    .line 52
    move v14, v13

    .line 53
    :goto_2
    const/16 v15, 0x31

    .line 54
    .line 55
    const/16 v16, 0x0

    .line 56
    .line 57
    const/16 v2, 0x12

    .line 58
    .line 59
    if-ge v11, v4, :cond_4

    .line 60
    .line 61
    aget-object v5, v1, v11

    .line 62
    .line 63
    iget-object v6, v5, Lcom/google/protobuf/C;->b:Lcom/google/protobuf/E;

    .line 64
    .line 65
    sget-object v3, Lcom/google/protobuf/E;->MAP:Lcom/google/protobuf/E;

    .line 66
    .line 67
    if-ne v6, v3, :cond_2

    .line 68
    .line 69
    add-int/lit8 v13, v13, 0x1

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_2
    invoke-virtual {v6}, Lcom/google/protobuf/E;->e()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-lt v3, v2, :cond_3

    .line 77
    .line 78
    iget-object v2, v5, Lcom/google/protobuf/C;->b:Lcom/google/protobuf/E;

    .line 79
    .line 80
    invoke-virtual {v2}, Lcom/google/protobuf/E;->e()I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-gt v2, v15, :cond_3

    .line 85
    .line 86
    add-int/lit8 v14, v14, 0x1

    .line 87
    .line 88
    :cond_3
    :goto_3
    add-int/lit8 v11, v11, 0x1

    .line 89
    .line 90
    const/4 v3, 0x1

    .line 91
    const/4 v5, 0x0

    .line 92
    const/4 v6, 0x2

    .line 93
    goto :goto_2

    .line 94
    :cond_4
    if-lez v13, :cond_5

    .line 95
    .line 96
    new-array v3, v13, [I

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_5
    move-object/from16 v3, v16

    .line 100
    .line 101
    :goto_4
    if-lez v14, :cond_6

    .line 102
    .line 103
    new-array v4, v14, [I

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_6
    move-object/from16 v4, v16

    .line 107
    .line 108
    :goto_5
    sget-object v5, Lcom/google/protobuf/l0;->r:[I

    .line 109
    .line 110
    iget-object v6, v0, Lcom/google/protobuf/F0;->c:[I

    .line 111
    .line 112
    if-nez v6, :cond_7

    .line 113
    .line 114
    move-object v6, v5

    .line 115
    :cond_7
    const/4 v11, 0x0

    .line 116
    const/4 v13, 0x0

    .line 117
    const/4 v14, 0x0

    .line 118
    const/16 v19, 0x0

    .line 119
    .line 120
    const/16 v20, 0x0

    .line 121
    .line 122
    :goto_6
    array-length v15, v1

    .line 123
    if-ge v11, v15, :cond_19

    .line 124
    .line 125
    aget-object v15, v1, v11

    .line 126
    .line 127
    iget v2, v15, Lcom/google/protobuf/C;->d:I

    .line 128
    .line 129
    move-object/from16 v21, v1

    .line 130
    .line 131
    iget-object v1, v15, Lcom/google/protobuf/C;->a:Ljava/lang/reflect/Field;

    .line 132
    .line 133
    move-object/from16 v22, v3

    .line 134
    .line 135
    iget-object v3, v15, Lcom/google/protobuf/C;->b:Lcom/google/protobuf/E;

    .line 136
    .line 137
    move-object/from16 v23, v4

    .line 138
    .line 139
    iget-object v4, v15, Lcom/google/protobuf/C;->j:Lcom/google/protobuf/r0;

    .line 140
    .line 141
    if-eqz v4, :cond_8

    .line 142
    .line 143
    invoke-virtual {v3}, Lcom/google/protobuf/E;->e()I

    .line 144
    .line 145
    .line 146
    move-result v24

    .line 147
    add-int/lit8 v24, v24, 0x33

    .line 148
    .line 149
    move-object/from16 v25, v5

    .line 150
    .line 151
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 152
    .line 153
    move-object/from16 v26, v7

    .line 154
    .line 155
    iget-object v7, v4, Lcom/google/protobuf/r0;->b:Ljava/lang/reflect/Field;

    .line 156
    .line 157
    move-object/from16 v27, v8

    .line 158
    .line 159
    invoke-virtual {v5, v7}, Lcom/google/protobuf/R0$e;->m(Ljava/lang/reflect/Field;)J

    .line 160
    .line 161
    .line 162
    move-result-wide v7

    .line 163
    long-to-int v7, v7

    .line 164
    iget-object v4, v4, Lcom/google/protobuf/r0;->a:Ljava/lang/reflect/Field;

    .line 165
    .line 166
    invoke-virtual {v5, v4}, Lcom/google/protobuf/R0$e;->m(Ljava/lang/reflect/Field;)J

    .line 167
    .line 168
    .line 169
    move-result-wide v4

    .line 170
    :goto_7
    long-to-int v4, v4

    .line 171
    :goto_8
    const/4 v5, 0x0

    .line 172
    goto :goto_a

    .line 173
    :cond_8
    move-object/from16 v25, v5

    .line 174
    .line 175
    move-object/from16 v26, v7

    .line 176
    .line 177
    move-object/from16 v27, v8

    .line 178
    .line 179
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 180
    .line 181
    invoke-virtual {v4, v1}, Lcom/google/protobuf/R0$e;->m(Ljava/lang/reflect/Field;)J

    .line 182
    .line 183
    .line 184
    move-result-wide v7

    .line 185
    long-to-int v7, v7

    .line 186
    invoke-virtual {v3}, Lcom/google/protobuf/E;->e()I

    .line 187
    .line 188
    .line 189
    move-result v24

    .line 190
    invoke-virtual {v3}, Lcom/google/protobuf/E;->g()Z

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    if-nez v5, :cond_a

    .line 195
    .line 196
    invoke-virtual {v3}, Lcom/google/protobuf/E;->n()Z

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    if-nez v5, :cond_a

    .line 201
    .line 202
    iget-object v5, v15, Lcom/google/protobuf/C;->e:Ljava/lang/reflect/Field;

    .line 203
    .line 204
    if-nez v5, :cond_9

    .line 205
    .line 206
    const v4, 0xfffff

    .line 207
    .line 208
    .line 209
    goto :goto_9

    .line 210
    :cond_9
    invoke-virtual {v4, v5}, Lcom/google/protobuf/R0$e;->m(Ljava/lang/reflect/Field;)J

    .line 211
    .line 212
    .line 213
    move-result-wide v4

    .line 214
    long-to-int v4, v4

    .line 215
    :goto_9
    iget v5, v15, Lcom/google/protobuf/C;->f:I

    .line 216
    .line 217
    invoke-static {v5}, Ljava/lang/Integer;->numberOfTrailingZeros(I)I

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    goto :goto_a

    .line 222
    :cond_a
    iget-object v5, v15, Lcom/google/protobuf/C;->k:Ljava/lang/reflect/Field;

    .line 223
    .line 224
    if-nez v5, :cond_b

    .line 225
    .line 226
    const/4 v4, 0x0

    .line 227
    goto :goto_8

    .line 228
    :cond_b
    invoke-virtual {v4, v5}, Lcom/google/protobuf/R0$e;->m(Ljava/lang/reflect/Field;)J

    .line 229
    .line 230
    .line 231
    move-result-wide v4

    .line 232
    goto :goto_7

    .line 233
    :goto_a
    iget v8, v15, Lcom/google/protobuf/C;->d:I

    .line 234
    .line 235
    aput v8, v26, v13

    .line 236
    .line 237
    add-int/lit8 v8, v13, 0x1

    .line 238
    .line 239
    move/from16 v28, v4

    .line 240
    .line 241
    iget-boolean v4, v15, Lcom/google/protobuf/C;->h:Z

    .line 242
    .line 243
    if-eqz v4, :cond_c

    .line 244
    .line 245
    const/high16 v4, 0x20000000

    .line 246
    .line 247
    move/from16 v29, v4

    .line 248
    .line 249
    goto :goto_b

    .line 250
    :cond_c
    const/16 v29, 0x0

    .line 251
    .line 252
    :goto_b
    iget-boolean v4, v15, Lcom/google/protobuf/C;->g:Z

    .line 253
    .line 254
    if-eqz v4, :cond_d

    .line 255
    .line 256
    const/high16 v4, 0x10000000

    .line 257
    .line 258
    goto :goto_c

    .line 259
    :cond_d
    const/4 v4, 0x0

    .line 260
    :goto_c
    or-int v4, v29, v4

    .line 261
    .line 262
    shl-int/lit8 v24, v24, 0x14

    .line 263
    .line 264
    or-int v4, v4, v24

    .line 265
    .line 266
    or-int/2addr v4, v7

    .line 267
    aput v4, v26, v8

    .line 268
    .line 269
    add-int/lit8 v4, v13, 0x2

    .line 270
    .line 271
    shl-int/lit8 v5, v5, 0x14

    .line 272
    .line 273
    or-int v5, v5, v28

    .line 274
    .line 275
    aput v5, v26, v4

    .line 276
    .line 277
    sget-object v4, Lcom/google/protobuf/C$a;->a:[I

    .line 278
    .line 279
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 280
    .line 281
    .line 282
    move-result v5

    .line 283
    aget v4, v4, v5

    .line 284
    .line 285
    const/4 v5, 0x1

    .line 286
    if-eq v4, v5, :cond_f

    .line 287
    .line 288
    const/4 v5, 0x2

    .line 289
    if-eq v4, v5, :cond_f

    .line 290
    .line 291
    const/4 v5, 0x3

    .line 292
    if-eq v4, v5, :cond_e

    .line 293
    .line 294
    const/4 v5, 0x4

    .line 295
    if-eq v4, v5, :cond_e

    .line 296
    .line 297
    move-object/from16 v4, v16

    .line 298
    .line 299
    goto :goto_d

    .line 300
    :cond_e
    iget-object v4, v15, Lcom/google/protobuf/C;->c:Ljava/lang/Class;

    .line 301
    .line 302
    goto :goto_d

    .line 303
    :cond_f
    if-eqz v1, :cond_10

    .line 304
    .line 305
    invoke-virtual {v1}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 306
    .line 307
    .line 308
    move-result-object v4

    .line 309
    goto :goto_d

    .line 310
    :cond_10
    iget-object v4, v15, Lcom/google/protobuf/C;->l:Ljava/lang/Class;

    .line 311
    .line 312
    :goto_d
    iget-object v5, v15, Lcom/google/protobuf/C;->y:Lcom/google/protobuf/K$e;

    .line 313
    .line 314
    iget-object v7, v15, Lcom/google/protobuf/C;->x:Ljava/lang/Object;

    .line 315
    .line 316
    if-eqz v7, :cond_13

    .line 317
    .line 318
    div-int/lit8 v8, v13, 0x3

    .line 319
    .line 320
    const/16 v17, 0x2

    .line 321
    .line 322
    mul-int/lit8 v8, v8, 0x2

    .line 323
    .line 324
    aput-object v7, v27, v8

    .line 325
    .line 326
    if-eqz v4, :cond_12

    .line 327
    .line 328
    add-int/lit8 v8, v8, 0x1

    .line 329
    .line 330
    aput-object v4, v27, v8

    .line 331
    .line 332
    :cond_11
    :goto_e
    const/4 v7, 0x1

    .line 333
    const/4 v8, 0x2

    .line 334
    goto :goto_f

    .line 335
    :cond_12
    if-eqz v5, :cond_11

    .line 336
    .line 337
    add-int/lit8 v8, v8, 0x1

    .line 338
    .line 339
    aput-object v5, v27, v8

    .line 340
    .line 341
    goto :goto_e

    .line 342
    :cond_13
    if-eqz v4, :cond_14

    .line 343
    .line 344
    const/4 v5, 0x3

    .line 345
    const/4 v7, 0x1

    .line 346
    const/4 v8, 0x2

    .line 347
    invoke-static {v13, v5, v8, v7}, LJ3/J;->b(IIII)I

    .line 348
    .line 349
    .line 350
    move-result v5

    .line 351
    aput-object v4, v27, v5

    .line 352
    .line 353
    goto :goto_f

    .line 354
    :cond_14
    const/4 v7, 0x1

    .line 355
    const/4 v8, 0x2

    .line 356
    if-eqz v5, :cond_15

    .line 357
    .line 358
    const/4 v4, 0x3

    .line 359
    invoke-static {v13, v4, v8, v7}, LJ3/J;->b(IIII)I

    .line 360
    .line 361
    .line 362
    move-result v4

    .line 363
    aput-object v5, v27, v4

    .line 364
    .line 365
    :cond_15
    :goto_f
    array-length v4, v6

    .line 366
    if-ge v14, v4, :cond_16

    .line 367
    .line 368
    aget v4, v6, v14

    .line 369
    .line 370
    if-ne v4, v2, :cond_16

    .line 371
    .line 372
    add-int/lit8 v2, v14, 0x1

    .line 373
    .line 374
    aput v13, v6, v14

    .line 375
    .line 376
    move v14, v2

    .line 377
    :cond_16
    sget-object v2, Lcom/google/protobuf/E;->MAP:Lcom/google/protobuf/E;

    .line 378
    .line 379
    if-ne v3, v2, :cond_17

    .line 380
    .line 381
    add-int/lit8 v1, v19, 0x1

    .line 382
    .line 383
    aput v13, v22, v19

    .line 384
    .line 385
    move/from16 v19, v1

    .line 386
    .line 387
    goto :goto_10

    .line 388
    :cond_17
    invoke-virtual {v3}, Lcom/google/protobuf/E;->e()I

    .line 389
    .line 390
    .line 391
    move-result v2

    .line 392
    const/16 v4, 0x12

    .line 393
    .line 394
    if-lt v2, v4, :cond_18

    .line 395
    .line 396
    invoke-virtual {v3}, Lcom/google/protobuf/E;->e()I

    .line 397
    .line 398
    .line 399
    move-result v2

    .line 400
    const/16 v3, 0x31

    .line 401
    .line 402
    if-gt v2, v3, :cond_18

    .line 403
    .line 404
    add-int/lit8 v2, v20, 0x1

    .line 405
    .line 406
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 407
    .line 408
    invoke-virtual {v5, v1}, Lcom/google/protobuf/R0$e;->m(Ljava/lang/reflect/Field;)J

    .line 409
    .line 410
    .line 411
    move-result-wide v3

    .line 412
    long-to-int v1, v3

    .line 413
    aput v1, v23, v20

    .line 414
    .line 415
    move/from16 v20, v2

    .line 416
    .line 417
    :cond_18
    :goto_10
    add-int/lit8 v11, v11, 0x1

    .line 418
    .line 419
    add-int/lit8 v13, v13, 0x3

    .line 420
    .line 421
    move-object/from16 v1, v21

    .line 422
    .line 423
    move-object/from16 v3, v22

    .line 424
    .line 425
    move-object/from16 v4, v23

    .line 426
    .line 427
    move-object/from16 v5, v25

    .line 428
    .line 429
    move-object/from16 v7, v26

    .line 430
    .line 431
    move-object/from16 v8, v27

    .line 432
    .line 433
    const/16 v2, 0x12

    .line 434
    .line 435
    goto/16 :goto_6

    .line 436
    .line 437
    :cond_19
    move-object/from16 v22, v3

    .line 438
    .line 439
    move-object/from16 v23, v4

    .line 440
    .line 441
    move-object/from16 v25, v5

    .line 442
    .line 443
    move-object/from16 v26, v7

    .line 444
    .line 445
    move-object/from16 v27, v8

    .line 446
    .line 447
    if-nez v22, :cond_1a

    .line 448
    .line 449
    move-object/from16 v3, v25

    .line 450
    .line 451
    goto :goto_11

    .line 452
    :cond_1a
    move-object/from16 v3, v22

    .line 453
    .line 454
    :goto_11
    if-nez v23, :cond_1b

    .line 455
    .line 456
    move-object/from16 v4, v25

    .line 457
    .line 458
    goto :goto_12

    .line 459
    :cond_1b
    move-object/from16 v4, v23

    .line 460
    .line 461
    :goto_12
    array-length v1, v6

    .line 462
    array-length v2, v3

    .line 463
    add-int/2addr v1, v2

    .line 464
    array-length v2, v4

    .line 465
    add-int/2addr v1, v2

    .line 466
    new-array v13, v1, [I

    .line 467
    .line 468
    array-length v1, v6

    .line 469
    const/4 v2, 0x0

    .line 470
    invoke-static {v6, v2, v13, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 471
    .line 472
    .line 473
    array-length v1, v6

    .line 474
    array-length v5, v3

    .line 475
    invoke-static {v3, v2, v13, v1, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 476
    .line 477
    .line 478
    array-length v1, v6

    .line 479
    array-length v5, v3

    .line 480
    add-int/2addr v1, v5

    .line 481
    array-length v5, v4

    .line 482
    invoke-static {v4, v2, v13, v1, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 483
    .line 484
    .line 485
    new-instance v1, Lcom/google/protobuf/l0;

    .line 486
    .line 487
    array-length v14, v6

    .line 488
    array-length v2, v6

    .line 489
    array-length v3, v3

    .line 490
    add-int v15, v2, v3

    .line 491
    .line 492
    iget-object v11, v0, Lcom/google/protobuf/F0;->e:Lcom/google/protobuf/g0;

    .line 493
    .line 494
    move-object/from16 v16, p1

    .line 495
    .line 496
    move-object/from16 v17, p2

    .line 497
    .line 498
    move-object/from16 v18, p3

    .line 499
    .line 500
    move-object/from16 v19, p4

    .line 501
    .line 502
    move-object/from16 v20, p5

    .line 503
    .line 504
    move-object v6, v1

    .line 505
    move-object/from16 v7, v26

    .line 506
    .line 507
    move-object/from16 v8, v27

    .line 508
    .line 509
    invoke-direct/range {v6 .. v20}, Lcom/google/protobuf/l0;-><init>([I[Ljava/lang/Object;IILcom/google/protobuf/g0;Z[IIILcom/google/protobuf/n0;Lcom/google/protobuf/S;Lcom/google/protobuf/L0;Lcom/google/protobuf/y;Lcom/google/protobuf/Z;)V

    .line 510
    .line 511
    .line 512
    return-object v6

    .line 513
    :cond_1c
    const/16 v16, 0x0

    .line 514
    .line 515
    throw v16
.end method

.method public static C(I)J
    .locals 2

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p0, v0

    .line 5
    int-to-long v0, p0

    .line 6
    return-wide v0
.end method

.method public static D(JLjava/lang/Object;)I
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static E(JLjava/lang/Object;)J
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Long;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method public static O(I)I
    .locals 1

    .line 1
    const/high16 v0, 0xff00000

    .line 2
    .line 3
    and-int/2addr p0, v0

    .line 4
    ushr-int/lit8 p0, p0, 0x14

    .line 5
    .line 6
    return p0
.end method

.method public static S(ILjava/lang/Object;Lcom/google/protobuf/U0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    instance-of v0, p1, Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    check-cast p2, Lcom/google/protobuf/l;

    .line 8
    .line 9
    iget-object p2, p2, Lcom/google/protobuf/l;->a:Lcom/google/protobuf/k;

    .line 10
    .line 11
    invoke-virtual {p2, p0, p1}, Lcom/google/protobuf/k;->O(ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    check-cast p1, Lcom/google/protobuf/h;

    .line 16
    .line 17
    check-cast p2, Lcom/google/protobuf/l;

    .line 18
    .line 19
    invoke-virtual {p2, p0, p1}, Lcom/google/protobuf/l;->b(ILcom/google/protobuf/h;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static k(Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/google/protobuf/l0;->s(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v1, "Mutating immutable message: "

    .line 11
    .line 12
    invoke-static {p0, v1}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public static s(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p0, Lcom/google/protobuf/H;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    check-cast p0, Lcom/google/protobuf/H;

    .line 11
    .line 12
    iget p0, p0, Lcom/google/protobuf/H;->a:I

    .line 13
    .line 14
    const/high16 v1, -0x80000000

    .line 15
    .line 16
    and-int/2addr p0, v1

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    return v2

    .line 20
    :cond_1
    return v0

    .line 21
    :cond_2
    return v2
.end method

.method public static u(Lcom/google/protobuf/b;J)Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p0}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public final A(IILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0, p2}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/google/protobuf/A0;->d()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p1, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lcom/google/protobuf/l0;->P(I)I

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
    invoke-static {p0}, Lcom/google/protobuf/l0;->s(Ljava/lang/Object;)Z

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
    invoke-interface {v0}, Lcom/google/protobuf/A0;->d()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p1, p0}, Lcom/google/protobuf/A0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p1
.end method

.method public final F(I)I
    .locals 5

    .line 1
    iget v0, p0, Lcom/google/protobuf/l0;->c:I

    .line 2
    .line 3
    if-lt p1, v0, :cond_3

    .line 4
    .line 5
    iget v0, p0, Lcom/google/protobuf/l0;->d:I

    .line 6
    .line 7
    if-gt p1, v0, :cond_3

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iget-object p0, p0, Lcom/google/protobuf/l0;->a:[I

    .line 11
    .line 12
    array-length v1, p0

    .line 13
    div-int/lit8 v1, v1, 0x3

    .line 14
    .line 15
    add-int/lit8 v1, v1, -0x1

    .line 16
    .line 17
    :goto_0
    if-gt v0, v1, :cond_2

    .line 18
    .line 19
    add-int v2, v1, v0

    .line 20
    .line 21
    ushr-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    mul-int/lit8 v3, v2, 0x3

    .line 24
    .line 25
    aget v4, p0, v3

    .line 26
    .line 27
    if-ne p1, v4, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    if-ge p1, v4, :cond_1

    .line 31
    .line 32
    add-int/lit8 v2, v2, -0x1

    .line 33
    .line 34
    move v1, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    move v0, v2

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 v3, -0x1

    .line 41
    :goto_1
    return v3

    .line 42
    :cond_3
    const/4 p0, -0x1

    .line 43
    return p0
.end method

.method public final G(Ljava/lang/Object;JLcom/google/protobuf/y0;Lcom/google/protobuf/A0;Lcom/google/protobuf/x;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "J",
            "Lcom/google/protobuf/y0;",
            "Lcom/google/protobuf/A0<",
            "TE;>;",
            "Lcom/google/protobuf/x;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/l0;->n:Lcom/google/protobuf/S;

    .line 2
    .line 3
    invoke-virtual {p0, p2, p3, p1}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p4, p0, p5, p6}, Lcom/google/protobuf/y0;->J(Ljava/util/List;Lcom/google/protobuf/A0;Lcom/google/protobuf/x;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final H(Ljava/lang/Object;ILcom/google/protobuf/y0;Lcom/google/protobuf/A0;Lcom/google/protobuf/x;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "I",
            "Lcom/google/protobuf/y0;",
            "Lcom/google/protobuf/A0<",
            "TE;>;",
            "Lcom/google/protobuf/x;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p2, v0

    .line 5
    int-to-long v0, p2

    .line 6
    iget-object p0, p0, Lcom/google/protobuf/l0;->n:Lcom/google/protobuf/S;

    .line 7
    .line 8
    invoke-virtual {p0, v0, v1, p1}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p3, p0, p4, p5}, Lcom/google/protobuf/y0;->K(Ljava/util/List;Lcom/google/protobuf/A0;Lcom/google/protobuf/x;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final I(Ljava/lang/Object;ILcom/google/protobuf/y0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/high16 v0, 0x20000000

    .line 2
    .line 3
    and-int/2addr v0, p2

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    const v1, 0xfffff

    .line 10
    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    and-int p0, p2, v1

    .line 15
    .line 16
    int-to-long v0, p0

    .line 17
    invoke-interface {p3}, Lcom/google/protobuf/y0;->I()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {v0, v1, p1, p0}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-boolean p0, p0, Lcom/google/protobuf/l0;->g:Z

    .line 26
    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    and-int p0, p2, v1

    .line 30
    .line 31
    int-to-long v0, p0

    .line 32
    invoke-interface {p3}, Lcom/google/protobuf/y0;->z()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {v0, v1, p1, p0}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    and-int p0, p2, v1

    .line 41
    .line 42
    int-to-long v0, p0

    .line 43
    invoke-interface {p3}, Lcom/google/protobuf/y0;->o()Lcom/google/protobuf/h;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {v0, v1, p1, p0}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final J(Ljava/lang/Object;ILcom/google/protobuf/y0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/high16 v0, 0x20000000

    .line 2
    .line 3
    and-int/2addr v0, p2

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    const v1, 0xfffff

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/google/protobuf/l0;->n:Lcom/google/protobuf/S;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    and-int/2addr p2, v1

    .line 17
    int-to-long v0, p2

    .line 18
    invoke-virtual {p0, v0, v1, p1}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p3, p0}, Lcom/google/protobuf/y0;->n(Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    and-int/2addr p2, v1

    .line 27
    int-to-long v0, p2

    .line 28
    invoke-virtual {p0, v0, v1, p1}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p3, p0}, Lcom/google/protobuf/y0;->B(Ljava/util/List;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final K(ILjava/lang/Object;)V
    .locals 4

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/l0;->a:[I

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
    sget-object p1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 26
    .line 27
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    or-int/2addr p0, p1

    .line 32
    invoke-static {p0, v0, v1, p2}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final L(IILjava/lang/Object;)V
    .locals 2

    .line 1
    add-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/l0;->a:[I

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
    invoke-static {p1, v0, v1, p3}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final M(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/google/protobuf/l0;->P(I)I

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
    invoke-virtual {p0, p2, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final N(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/google/protobuf/l0;->P(I)I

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
    invoke-virtual {v0, p3, v1, v2, p4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final P(I)I
    .locals 0

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/l0;->a:[I

    .line 4
    .line 5
    aget p0, p0, p1

    .line 6
    .line 7
    return p0
.end method

.method public final Q(Ljava/lang/Object;Lcom/google/protobuf/U0;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/protobuf/U0;",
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
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-boolean v3, v0, Lcom/google/protobuf/l0;->f:Z

    .line 8
    .line 9
    iget-object v4, v0, Lcom/google/protobuf/l0;->p:Lcom/google/protobuf/y;

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    invoke-virtual {v4, v1}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    iget-object v6, v3, Lcom/google/protobuf/D;->a:Lcom/google/protobuf/E0;

    .line 18
    .line 19
    invoke-virtual {v6}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    if-nez v6, :cond_0

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/google/protobuf/D;->p()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    check-cast v6, Ljava/util/Map$Entry;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v3, 0x0

    .line 37
    const/4 v6, 0x0

    .line 38
    :goto_0
    iget-object v7, v0, Lcom/google/protobuf/l0;->a:[I

    .line 39
    .line 40
    array-length v8, v7

    .line 41
    sget-object v9, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 42
    .line 43
    const/4 v12, 0x0

    .line 44
    const v13, 0xfffff

    .line 45
    .line 46
    .line 47
    const/4 v14, 0x0

    .line 48
    :goto_1
    if-ge v12, v8, :cond_7

    .line 49
    .line 50
    invoke-virtual {v0, v12}, Lcom/google/protobuf/l0;->P(I)I

    .line 51
    .line 52
    .line 53
    move-result v15

    .line 54
    aget v5, v7, v12

    .line 55
    .line 56
    const v16, 0xfffff

    .line 57
    .line 58
    .line 59
    invoke-static {v15}, Lcom/google/protobuf/l0;->O(I)I

    .line 60
    .line 61
    .line 62
    move-result v10

    .line 63
    const/16 v11, 0x11

    .line 64
    .line 65
    move-object/from16 v17, v3

    .line 66
    .line 67
    if-gt v10, v11, :cond_2

    .line 68
    .line 69
    add-int/lit8 v11, v12, 0x2

    .line 70
    .line 71
    aget v11, v7, v11

    .line 72
    .line 73
    const/16 v18, 0x1

    .line 74
    .line 75
    and-int v3, v11, v16

    .line 76
    .line 77
    if-eq v3, v13, :cond_1

    .line 78
    .line 79
    int-to-long v13, v3

    .line 80
    invoke-virtual {v9, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 81
    .line 82
    .line 83
    move-result v14

    .line 84
    move v13, v3

    .line 85
    :cond_1
    ushr-int/lit8 v3, v11, 0x14

    .line 86
    .line 87
    shl-int v3, v18, v3

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_2
    const/16 v18, 0x1

    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    :goto_2
    if-eqz v6, :cond_4

    .line 94
    .line 95
    invoke-virtual {v4, v6}, Lcom/google/protobuf/y;->a(Ljava/util/Map$Entry;)I

    .line 96
    .line 97
    .line 98
    move-result v11

    .line 99
    if-gt v11, v5, :cond_4

    .line 100
    .line 101
    invoke-virtual {v4, v2, v6}, Lcom/google/protobuf/y;->j(Lcom/google/protobuf/U0;Ljava/util/Map$Entry;)V

    .line 102
    .line 103
    .line 104
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-eqz v6, :cond_3

    .line 109
    .line 110
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    check-cast v6, Ljava/util/Map$Entry;

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_3
    const/4 v6, 0x0

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    and-int v11, v15, v16

    .line 120
    .line 121
    move-object/from16 v19, v6

    .line 122
    .line 123
    move-object v15, v7

    .line 124
    int-to-long v6, v11

    .line 125
    packed-switch v10, :pswitch_data_0

    .line 126
    .line 127
    .line 128
    :cond_5
    :goto_3
    const/4 v10, 0x0

    .line 129
    goto/16 :goto_4

    .line 130
    .line 131
    :pswitch_0
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    if-eqz v3, :cond_5

    .line 136
    .line 137
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-virtual {v0, v12}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    move-object v7, v2

    .line 146
    check-cast v7, Lcom/google/protobuf/l;

    .line 147
    .line 148
    invoke-virtual {v7, v5, v3, v6}, Lcom/google/protobuf/l;->j(ILjava/lang/Object;Lcom/google/protobuf/A0;)V

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :pswitch_1
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    if-eqz v3, :cond_5

    .line 157
    .line 158
    invoke-static {v6, v7, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 159
    .line 160
    .line 161
    move-result-wide v6

    .line 162
    move-object v3, v2

    .line 163
    check-cast v3, Lcom/google/protobuf/l;

    .line 164
    .line 165
    invoke-virtual {v3, v5, v6, v7}, Lcom/google/protobuf/l;->s(IJ)V

    .line 166
    .line 167
    .line 168
    goto :goto_3

    .line 169
    :pswitch_2
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    if-eqz v3, :cond_5

    .line 174
    .line 175
    invoke-static {v6, v7, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    move-object v6, v2

    .line 180
    check-cast v6, Lcom/google/protobuf/l;

    .line 181
    .line 182
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->r(II)V

    .line 183
    .line 184
    .line 185
    goto :goto_3

    .line 186
    :pswitch_3
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    if-eqz v3, :cond_5

    .line 191
    .line 192
    invoke-static {v6, v7, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 193
    .line 194
    .line 195
    move-result-wide v6

    .line 196
    move-object v3, v2

    .line 197
    check-cast v3, Lcom/google/protobuf/l;

    .line 198
    .line 199
    invoke-virtual {v3, v5, v6, v7}, Lcom/google/protobuf/l;->q(IJ)V

    .line 200
    .line 201
    .line 202
    goto :goto_3

    .line 203
    :pswitch_4
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v3

    .line 207
    if-eqz v3, :cond_5

    .line 208
    .line 209
    invoke-static {v6, v7, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    move-object v6, v2

    .line 214
    check-cast v6, Lcom/google/protobuf/l;

    .line 215
    .line 216
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->p(II)V

    .line 217
    .line 218
    .line 219
    goto :goto_3

    .line 220
    :pswitch_5
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    if-eqz v3, :cond_5

    .line 225
    .line 226
    invoke-static {v6, v7, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    move-object v6, v2

    .line 231
    check-cast v6, Lcom/google/protobuf/l;

    .line 232
    .line 233
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->d(II)V

    .line 234
    .line 235
    .line 236
    goto :goto_3

    .line 237
    :pswitch_6
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v3

    .line 241
    if-eqz v3, :cond_5

    .line 242
    .line 243
    invoke-static {v6, v7, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 244
    .line 245
    .line 246
    move-result v3

    .line 247
    move-object v6, v2

    .line 248
    check-cast v6, Lcom/google/protobuf/l;

    .line 249
    .line 250
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->t(II)V

    .line 251
    .line 252
    .line 253
    goto :goto_3

    .line 254
    :pswitch_7
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    if-eqz v3, :cond_5

    .line 259
    .line 260
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    check-cast v3, Lcom/google/protobuf/h;

    .line 265
    .line 266
    move-object v6, v2

    .line 267
    check-cast v6, Lcom/google/protobuf/l;

    .line 268
    .line 269
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->b(ILcom/google/protobuf/h;)V

    .line 270
    .line 271
    .line 272
    goto/16 :goto_3

    .line 273
    .line 274
    :pswitch_8
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    if-eqz v3, :cond_5

    .line 279
    .line 280
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    invoke-virtual {v0, v12}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 285
    .line 286
    .line 287
    move-result-object v6

    .line 288
    move-object v7, v2

    .line 289
    check-cast v7, Lcom/google/protobuf/l;

    .line 290
    .line 291
    invoke-virtual {v7, v5, v3, v6}, Lcom/google/protobuf/l;->n(ILjava/lang/Object;Lcom/google/protobuf/A0;)V

    .line 292
    .line 293
    .line 294
    goto/16 :goto_3

    .line 295
    .line 296
    :pswitch_9
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v3

    .line 300
    if-eqz v3, :cond_5

    .line 301
    .line 302
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    invoke-static {v5, v3, v2}, Lcom/google/protobuf/l0;->S(ILjava/lang/Object;Lcom/google/protobuf/U0;)V

    .line 307
    .line 308
    .line 309
    goto/16 :goto_3

    .line 310
    .line 311
    :pswitch_a
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v3

    .line 315
    if-eqz v3, :cond_5

    .line 316
    .line 317
    sget-object v3, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 318
    .line 319
    invoke-virtual {v3, v6, v7, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    check-cast v3, Ljava/lang/Boolean;

    .line 324
    .line 325
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 326
    .line 327
    .line 328
    move-result v3

    .line 329
    move-object v6, v2

    .line 330
    check-cast v6, Lcom/google/protobuf/l;

    .line 331
    .line 332
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->a(IZ)V

    .line 333
    .line 334
    .line 335
    goto/16 :goto_3

    .line 336
    .line 337
    :pswitch_b
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-result v3

    .line 341
    if-eqz v3, :cond_5

    .line 342
    .line 343
    invoke-static {v6, v7, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 344
    .line 345
    .line 346
    move-result v3

    .line 347
    move-object v6, v2

    .line 348
    check-cast v6, Lcom/google/protobuf/l;

    .line 349
    .line 350
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->e(II)V

    .line 351
    .line 352
    .line 353
    goto/16 :goto_3

    .line 354
    .line 355
    :pswitch_c
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v3

    .line 359
    if-eqz v3, :cond_5

    .line 360
    .line 361
    invoke-static {v6, v7, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 362
    .line 363
    .line 364
    move-result-wide v6

    .line 365
    move-object v3, v2

    .line 366
    check-cast v3, Lcom/google/protobuf/l;

    .line 367
    .line 368
    invoke-virtual {v3, v5, v6, v7}, Lcom/google/protobuf/l;->g(IJ)V

    .line 369
    .line 370
    .line 371
    goto/16 :goto_3

    .line 372
    .line 373
    :pswitch_d
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result v3

    .line 377
    if-eqz v3, :cond_5

    .line 378
    .line 379
    invoke-static {v6, v7, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 380
    .line 381
    .line 382
    move-result v3

    .line 383
    move-object v6, v2

    .line 384
    check-cast v6, Lcom/google/protobuf/l;

    .line 385
    .line 386
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->k(II)V

    .line 387
    .line 388
    .line 389
    goto/16 :goto_3

    .line 390
    .line 391
    :pswitch_e
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    move-result v3

    .line 395
    if-eqz v3, :cond_5

    .line 396
    .line 397
    invoke-static {v6, v7, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 398
    .line 399
    .line 400
    move-result-wide v6

    .line 401
    move-object v3, v2

    .line 402
    check-cast v3, Lcom/google/protobuf/l;

    .line 403
    .line 404
    invoke-virtual {v3, v5, v6, v7}, Lcom/google/protobuf/l;->u(IJ)V

    .line 405
    .line 406
    .line 407
    goto/16 :goto_3

    .line 408
    .line 409
    :pswitch_f
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result v3

    .line 413
    if-eqz v3, :cond_5

    .line 414
    .line 415
    invoke-static {v6, v7, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 416
    .line 417
    .line 418
    move-result-wide v6

    .line 419
    move-object v3, v2

    .line 420
    check-cast v3, Lcom/google/protobuf/l;

    .line 421
    .line 422
    invoke-virtual {v3, v5, v6, v7}, Lcom/google/protobuf/l;->l(IJ)V

    .line 423
    .line 424
    .line 425
    goto/16 :goto_3

    .line 426
    .line 427
    :pswitch_10
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-result v3

    .line 431
    if-eqz v3, :cond_5

    .line 432
    .line 433
    sget-object v3, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 434
    .line 435
    invoke-virtual {v3, v6, v7, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    check-cast v3, Ljava/lang/Float;

    .line 440
    .line 441
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 442
    .line 443
    .line 444
    move-result v3

    .line 445
    move-object v6, v2

    .line 446
    check-cast v6, Lcom/google/protobuf/l;

    .line 447
    .line 448
    invoke-virtual {v6, v3, v5}, Lcom/google/protobuf/l;->i(FI)V

    .line 449
    .line 450
    .line 451
    goto/16 :goto_3

    .line 452
    .line 453
    :pswitch_11
    invoke-virtual {v0, v5, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    move-result v3

    .line 457
    if-eqz v3, :cond_5

    .line 458
    .line 459
    sget-object v3, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 460
    .line 461
    invoke-virtual {v3, v6, v7, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    move-result-object v3

    .line 465
    check-cast v3, Ljava/lang/Double;

    .line 466
    .line 467
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 468
    .line 469
    .line 470
    move-result-wide v6

    .line 471
    move-object v3, v2

    .line 472
    check-cast v3, Lcom/google/protobuf/l;

    .line 473
    .line 474
    invoke-virtual {v3, v5, v6, v7}, Lcom/google/protobuf/l;->c(ID)V

    .line 475
    .line 476
    .line 477
    goto/16 :goto_3

    .line 478
    .line 479
    :pswitch_12
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v3

    .line 483
    invoke-virtual {v0, v2, v5, v3, v12}, Lcom/google/protobuf/l0;->R(Lcom/google/protobuf/U0;ILjava/lang/Object;I)V

    .line 484
    .line 485
    .line 486
    goto/16 :goto_3

    .line 487
    .line 488
    :pswitch_13
    aget v3, v15, v12

    .line 489
    .line 490
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v5

    .line 494
    check-cast v5, Ljava/util/List;

    .line 495
    .line 496
    invoke-virtual {v0, v12}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 497
    .line 498
    .line 499
    move-result-object v6

    .line 500
    invoke-static {v3, v5, v2, v6}, Lcom/google/protobuf/B0;->J(ILjava/util/List;Lcom/google/protobuf/U0;Lcom/google/protobuf/A0;)V

    .line 501
    .line 502
    .line 503
    goto/16 :goto_3

    .line 504
    .line 505
    :pswitch_14
    aget v3, v15, v12

    .line 506
    .line 507
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v5

    .line 511
    check-cast v5, Ljava/util/List;

    .line 512
    .line 513
    move/from16 v10, v18

    .line 514
    .line 515
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->Q(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 516
    .line 517
    .line 518
    goto/16 :goto_3

    .line 519
    .line 520
    :pswitch_15
    move/from16 v10, v18

    .line 521
    .line 522
    aget v3, v15, v12

    .line 523
    .line 524
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    move-result-object v5

    .line 528
    check-cast v5, Ljava/util/List;

    .line 529
    .line 530
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->P(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 531
    .line 532
    .line 533
    goto/16 :goto_3

    .line 534
    .line 535
    :pswitch_16
    move/from16 v10, v18

    .line 536
    .line 537
    aget v3, v15, v12

    .line 538
    .line 539
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 540
    .line 541
    .line 542
    move-result-object v5

    .line 543
    check-cast v5, Ljava/util/List;

    .line 544
    .line 545
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->O(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 546
    .line 547
    .line 548
    goto/16 :goto_3

    .line 549
    .line 550
    :pswitch_17
    move/from16 v10, v18

    .line 551
    .line 552
    aget v3, v15, v12

    .line 553
    .line 554
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v5

    .line 558
    check-cast v5, Ljava/util/List;

    .line 559
    .line 560
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->N(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 561
    .line 562
    .line 563
    goto/16 :goto_3

    .line 564
    .line 565
    :pswitch_18
    move/from16 v10, v18

    .line 566
    .line 567
    aget v3, v15, v12

    .line 568
    .line 569
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object v5

    .line 573
    check-cast v5, Ljava/util/List;

    .line 574
    .line 575
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->F(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 576
    .line 577
    .line 578
    goto/16 :goto_3

    .line 579
    .line 580
    :pswitch_19
    move/from16 v10, v18

    .line 581
    .line 582
    aget v3, v15, v12

    .line 583
    .line 584
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object v5

    .line 588
    check-cast v5, Ljava/util/List;

    .line 589
    .line 590
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->S(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 591
    .line 592
    .line 593
    goto/16 :goto_3

    .line 594
    .line 595
    :pswitch_1a
    move/from16 v10, v18

    .line 596
    .line 597
    aget v3, v15, v12

    .line 598
    .line 599
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v5

    .line 603
    check-cast v5, Ljava/util/List;

    .line 604
    .line 605
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->C(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 606
    .line 607
    .line 608
    goto/16 :goto_3

    .line 609
    .line 610
    :pswitch_1b
    move/from16 v10, v18

    .line 611
    .line 612
    aget v3, v15, v12

    .line 613
    .line 614
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    move-result-object v5

    .line 618
    check-cast v5, Ljava/util/List;

    .line 619
    .line 620
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->G(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 621
    .line 622
    .line 623
    goto/16 :goto_3

    .line 624
    .line 625
    :pswitch_1c
    move/from16 v10, v18

    .line 626
    .line 627
    aget v3, v15, v12

    .line 628
    .line 629
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 630
    .line 631
    .line 632
    move-result-object v5

    .line 633
    check-cast v5, Ljava/util/List;

    .line 634
    .line 635
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->H(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 636
    .line 637
    .line 638
    goto/16 :goto_3

    .line 639
    .line 640
    :pswitch_1d
    move/from16 v10, v18

    .line 641
    .line 642
    aget v3, v15, v12

    .line 643
    .line 644
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    move-result-object v5

    .line 648
    check-cast v5, Ljava/util/List;

    .line 649
    .line 650
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->K(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 651
    .line 652
    .line 653
    goto/16 :goto_3

    .line 654
    .line 655
    :pswitch_1e
    move/from16 v10, v18

    .line 656
    .line 657
    aget v3, v15, v12

    .line 658
    .line 659
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    move-result-object v5

    .line 663
    check-cast v5, Ljava/util/List;

    .line 664
    .line 665
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->T(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 666
    .line 667
    .line 668
    goto/16 :goto_3

    .line 669
    .line 670
    :pswitch_1f
    move/from16 v10, v18

    .line 671
    .line 672
    aget v3, v15, v12

    .line 673
    .line 674
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 675
    .line 676
    .line 677
    move-result-object v5

    .line 678
    check-cast v5, Ljava/util/List;

    .line 679
    .line 680
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->L(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 681
    .line 682
    .line 683
    goto/16 :goto_3

    .line 684
    .line 685
    :pswitch_20
    move/from16 v10, v18

    .line 686
    .line 687
    aget v3, v15, v12

    .line 688
    .line 689
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 690
    .line 691
    .line 692
    move-result-object v5

    .line 693
    check-cast v5, Ljava/util/List;

    .line 694
    .line 695
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->I(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 696
    .line 697
    .line 698
    goto/16 :goto_3

    .line 699
    .line 700
    :pswitch_21
    move/from16 v10, v18

    .line 701
    .line 702
    aget v3, v15, v12

    .line 703
    .line 704
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 705
    .line 706
    .line 707
    move-result-object v5

    .line 708
    check-cast v5, Ljava/util/List;

    .line 709
    .line 710
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->E(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 711
    .line 712
    .line 713
    goto/16 :goto_3

    .line 714
    .line 715
    :pswitch_22
    aget v3, v15, v12

    .line 716
    .line 717
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 718
    .line 719
    .line 720
    move-result-object v5

    .line 721
    check-cast v5, Ljava/util/List;

    .line 722
    .line 723
    const/4 v10, 0x0

    .line 724
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->Q(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 725
    .line 726
    .line 727
    goto/16 :goto_4

    .line 728
    .line 729
    :pswitch_23
    const/4 v10, 0x0

    .line 730
    aget v3, v15, v12

    .line 731
    .line 732
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    move-result-object v5

    .line 736
    check-cast v5, Ljava/util/List;

    .line 737
    .line 738
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->P(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 739
    .line 740
    .line 741
    goto/16 :goto_4

    .line 742
    .line 743
    :pswitch_24
    const/4 v10, 0x0

    .line 744
    aget v3, v15, v12

    .line 745
    .line 746
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 747
    .line 748
    .line 749
    move-result-object v5

    .line 750
    check-cast v5, Ljava/util/List;

    .line 751
    .line 752
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->O(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 753
    .line 754
    .line 755
    goto/16 :goto_4

    .line 756
    .line 757
    :pswitch_25
    const/4 v10, 0x0

    .line 758
    aget v3, v15, v12

    .line 759
    .line 760
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 761
    .line 762
    .line 763
    move-result-object v5

    .line 764
    check-cast v5, Ljava/util/List;

    .line 765
    .line 766
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->N(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 767
    .line 768
    .line 769
    goto/16 :goto_4

    .line 770
    .line 771
    :pswitch_26
    const/4 v10, 0x0

    .line 772
    aget v3, v15, v12

    .line 773
    .line 774
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 775
    .line 776
    .line 777
    move-result-object v5

    .line 778
    check-cast v5, Ljava/util/List;

    .line 779
    .line 780
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->F(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 781
    .line 782
    .line 783
    goto/16 :goto_4

    .line 784
    .line 785
    :pswitch_27
    const/4 v10, 0x0

    .line 786
    aget v3, v15, v12

    .line 787
    .line 788
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 789
    .line 790
    .line 791
    move-result-object v5

    .line 792
    check-cast v5, Ljava/util/List;

    .line 793
    .line 794
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->S(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 795
    .line 796
    .line 797
    goto/16 :goto_4

    .line 798
    .line 799
    :pswitch_28
    aget v3, v15, v12

    .line 800
    .line 801
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 802
    .line 803
    .line 804
    move-result-object v5

    .line 805
    check-cast v5, Ljava/util/List;

    .line 806
    .line 807
    invoke-static {v3, v5, v2}, Lcom/google/protobuf/B0;->D(ILjava/util/List;Lcom/google/protobuf/U0;)V

    .line 808
    .line 809
    .line 810
    goto/16 :goto_3

    .line 811
    .line 812
    :pswitch_29
    aget v3, v15, v12

    .line 813
    .line 814
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 815
    .line 816
    .line 817
    move-result-object v5

    .line 818
    check-cast v5, Ljava/util/List;

    .line 819
    .line 820
    invoke-virtual {v0, v12}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 821
    .line 822
    .line 823
    move-result-object v6

    .line 824
    invoke-static {v3, v5, v2, v6}, Lcom/google/protobuf/B0;->M(ILjava/util/List;Lcom/google/protobuf/U0;Lcom/google/protobuf/A0;)V

    .line 825
    .line 826
    .line 827
    goto/16 :goto_3

    .line 828
    .line 829
    :pswitch_2a
    aget v3, v15, v12

    .line 830
    .line 831
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 832
    .line 833
    .line 834
    move-result-object v5

    .line 835
    check-cast v5, Ljava/util/List;

    .line 836
    .line 837
    invoke-static {v3, v5, v2}, Lcom/google/protobuf/B0;->R(ILjava/util/List;Lcom/google/protobuf/U0;)V

    .line 838
    .line 839
    .line 840
    goto/16 :goto_3

    .line 841
    .line 842
    :pswitch_2b
    aget v3, v15, v12

    .line 843
    .line 844
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 845
    .line 846
    .line 847
    move-result-object v5

    .line 848
    check-cast v5, Ljava/util/List;

    .line 849
    .line 850
    const/4 v10, 0x0

    .line 851
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->C(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 852
    .line 853
    .line 854
    goto/16 :goto_4

    .line 855
    .line 856
    :pswitch_2c
    const/4 v10, 0x0

    .line 857
    aget v3, v15, v12

    .line 858
    .line 859
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 860
    .line 861
    .line 862
    move-result-object v5

    .line 863
    check-cast v5, Ljava/util/List;

    .line 864
    .line 865
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->G(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 866
    .line 867
    .line 868
    goto/16 :goto_4

    .line 869
    .line 870
    :pswitch_2d
    const/4 v10, 0x0

    .line 871
    aget v3, v15, v12

    .line 872
    .line 873
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 874
    .line 875
    .line 876
    move-result-object v5

    .line 877
    check-cast v5, Ljava/util/List;

    .line 878
    .line 879
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->H(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 880
    .line 881
    .line 882
    goto/16 :goto_4

    .line 883
    .line 884
    :pswitch_2e
    const/4 v10, 0x0

    .line 885
    aget v3, v15, v12

    .line 886
    .line 887
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 888
    .line 889
    .line 890
    move-result-object v5

    .line 891
    check-cast v5, Ljava/util/List;

    .line 892
    .line 893
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->K(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 894
    .line 895
    .line 896
    goto/16 :goto_4

    .line 897
    .line 898
    :pswitch_2f
    const/4 v10, 0x0

    .line 899
    aget v3, v15, v12

    .line 900
    .line 901
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 902
    .line 903
    .line 904
    move-result-object v5

    .line 905
    check-cast v5, Ljava/util/List;

    .line 906
    .line 907
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->T(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 908
    .line 909
    .line 910
    goto/16 :goto_4

    .line 911
    .line 912
    :pswitch_30
    const/4 v10, 0x0

    .line 913
    aget v3, v15, v12

    .line 914
    .line 915
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 916
    .line 917
    .line 918
    move-result-object v5

    .line 919
    check-cast v5, Ljava/util/List;

    .line 920
    .line 921
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->L(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 922
    .line 923
    .line 924
    goto/16 :goto_4

    .line 925
    .line 926
    :pswitch_31
    const/4 v10, 0x0

    .line 927
    aget v3, v15, v12

    .line 928
    .line 929
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 930
    .line 931
    .line 932
    move-result-object v5

    .line 933
    check-cast v5, Ljava/util/List;

    .line 934
    .line 935
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->I(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 936
    .line 937
    .line 938
    goto/16 :goto_4

    .line 939
    .line 940
    :pswitch_32
    const/4 v10, 0x0

    .line 941
    aget v3, v15, v12

    .line 942
    .line 943
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 944
    .line 945
    .line 946
    move-result-object v5

    .line 947
    check-cast v5, Ljava/util/List;

    .line 948
    .line 949
    invoke-static {v3, v5, v2, v10}, Lcom/google/protobuf/B0;->E(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 950
    .line 951
    .line 952
    goto/16 :goto_4

    .line 953
    .line 954
    :pswitch_33
    const/4 v10, 0x0

    .line 955
    and-int/2addr v3, v14

    .line 956
    if-eqz v3, :cond_6

    .line 957
    .line 958
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 959
    .line 960
    .line 961
    move-result-object v3

    .line 962
    invoke-virtual {v0, v12}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 963
    .line 964
    .line 965
    move-result-object v6

    .line 966
    move-object v7, v2

    .line 967
    check-cast v7, Lcom/google/protobuf/l;

    .line 968
    .line 969
    invoke-virtual {v7, v5, v3, v6}, Lcom/google/protobuf/l;->j(ILjava/lang/Object;Lcom/google/protobuf/A0;)V

    .line 970
    .line 971
    .line 972
    goto/16 :goto_4

    .line 973
    .line 974
    :pswitch_34
    const/4 v10, 0x0

    .line 975
    and-int/2addr v3, v14

    .line 976
    if-eqz v3, :cond_6

    .line 977
    .line 978
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 979
    .line 980
    .line 981
    move-result-wide v6

    .line 982
    move-object v3, v2

    .line 983
    check-cast v3, Lcom/google/protobuf/l;

    .line 984
    .line 985
    invoke-virtual {v3, v5, v6, v7}, Lcom/google/protobuf/l;->s(IJ)V

    .line 986
    .line 987
    .line 988
    goto/16 :goto_4

    .line 989
    .line 990
    :pswitch_35
    const/4 v10, 0x0

    .line 991
    and-int/2addr v3, v14

    .line 992
    if-eqz v3, :cond_6

    .line 993
    .line 994
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 995
    .line 996
    .line 997
    move-result v3

    .line 998
    move-object v6, v2

    .line 999
    check-cast v6, Lcom/google/protobuf/l;

    .line 1000
    .line 1001
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->r(II)V

    .line 1002
    .line 1003
    .line 1004
    goto/16 :goto_4

    .line 1005
    .line 1006
    :pswitch_36
    const/4 v10, 0x0

    .line 1007
    and-int/2addr v3, v14

    .line 1008
    if-eqz v3, :cond_6

    .line 1009
    .line 1010
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1011
    .line 1012
    .line 1013
    move-result-wide v6

    .line 1014
    move-object v3, v2

    .line 1015
    check-cast v3, Lcom/google/protobuf/l;

    .line 1016
    .line 1017
    invoke-virtual {v3, v5, v6, v7}, Lcom/google/protobuf/l;->q(IJ)V

    .line 1018
    .line 1019
    .line 1020
    goto/16 :goto_4

    .line 1021
    .line 1022
    :pswitch_37
    const/4 v10, 0x0

    .line 1023
    and-int/2addr v3, v14

    .line 1024
    if-eqz v3, :cond_6

    .line 1025
    .line 1026
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1027
    .line 1028
    .line 1029
    move-result v3

    .line 1030
    move-object v6, v2

    .line 1031
    check-cast v6, Lcom/google/protobuf/l;

    .line 1032
    .line 1033
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->p(II)V

    .line 1034
    .line 1035
    .line 1036
    goto/16 :goto_4

    .line 1037
    .line 1038
    :pswitch_38
    const/4 v10, 0x0

    .line 1039
    and-int/2addr v3, v14

    .line 1040
    if-eqz v3, :cond_6

    .line 1041
    .line 1042
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1043
    .line 1044
    .line 1045
    move-result v3

    .line 1046
    move-object v6, v2

    .line 1047
    check-cast v6, Lcom/google/protobuf/l;

    .line 1048
    .line 1049
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->d(II)V

    .line 1050
    .line 1051
    .line 1052
    goto/16 :goto_4

    .line 1053
    .line 1054
    :pswitch_39
    const/4 v10, 0x0

    .line 1055
    and-int/2addr v3, v14

    .line 1056
    if-eqz v3, :cond_6

    .line 1057
    .line 1058
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1059
    .line 1060
    .line 1061
    move-result v3

    .line 1062
    move-object v6, v2

    .line 1063
    check-cast v6, Lcom/google/protobuf/l;

    .line 1064
    .line 1065
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->t(II)V

    .line 1066
    .line 1067
    .line 1068
    goto/16 :goto_4

    .line 1069
    .line 1070
    :pswitch_3a
    const/4 v10, 0x0

    .line 1071
    and-int/2addr v3, v14

    .line 1072
    if-eqz v3, :cond_6

    .line 1073
    .line 1074
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v3

    .line 1078
    check-cast v3, Lcom/google/protobuf/h;

    .line 1079
    .line 1080
    move-object v6, v2

    .line 1081
    check-cast v6, Lcom/google/protobuf/l;

    .line 1082
    .line 1083
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->b(ILcom/google/protobuf/h;)V

    .line 1084
    .line 1085
    .line 1086
    goto/16 :goto_4

    .line 1087
    .line 1088
    :pswitch_3b
    const/4 v10, 0x0

    .line 1089
    and-int/2addr v3, v14

    .line 1090
    if-eqz v3, :cond_6

    .line 1091
    .line 1092
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v3

    .line 1096
    invoke-virtual {v0, v12}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v6

    .line 1100
    move-object v7, v2

    .line 1101
    check-cast v7, Lcom/google/protobuf/l;

    .line 1102
    .line 1103
    invoke-virtual {v7, v5, v3, v6}, Lcom/google/protobuf/l;->n(ILjava/lang/Object;Lcom/google/protobuf/A0;)V

    .line 1104
    .line 1105
    .line 1106
    goto/16 :goto_4

    .line 1107
    .line 1108
    :pswitch_3c
    const/4 v10, 0x0

    .line 1109
    and-int/2addr v3, v14

    .line 1110
    if-eqz v3, :cond_6

    .line 1111
    .line 1112
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v3

    .line 1116
    invoke-static {v5, v3, v2}, Lcom/google/protobuf/l0;->S(ILjava/lang/Object;Lcom/google/protobuf/U0;)V

    .line 1117
    .line 1118
    .line 1119
    goto/16 :goto_4

    .line 1120
    .line 1121
    :pswitch_3d
    const/4 v10, 0x0

    .line 1122
    and-int/2addr v3, v14

    .line 1123
    if-eqz v3, :cond_6

    .line 1124
    .line 1125
    sget-object v3, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1126
    .line 1127
    invoke-virtual {v3, v6, v7, v1}, Lcom/google/protobuf/R0$e;->d(JLjava/lang/Object;)Z

    .line 1128
    .line 1129
    .line 1130
    move-result v3

    .line 1131
    move-object v6, v2

    .line 1132
    check-cast v6, Lcom/google/protobuf/l;

    .line 1133
    .line 1134
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->a(IZ)V

    .line 1135
    .line 1136
    .line 1137
    goto/16 :goto_4

    .line 1138
    .line 1139
    :pswitch_3e
    const/4 v10, 0x0

    .line 1140
    and-int/2addr v3, v14

    .line 1141
    if-eqz v3, :cond_6

    .line 1142
    .line 1143
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1144
    .line 1145
    .line 1146
    move-result v3

    .line 1147
    move-object v6, v2

    .line 1148
    check-cast v6, Lcom/google/protobuf/l;

    .line 1149
    .line 1150
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->e(II)V

    .line 1151
    .line 1152
    .line 1153
    goto :goto_4

    .line 1154
    :pswitch_3f
    const/4 v10, 0x0

    .line 1155
    and-int/2addr v3, v14

    .line 1156
    if-eqz v3, :cond_6

    .line 1157
    .line 1158
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1159
    .line 1160
    .line 1161
    move-result-wide v6

    .line 1162
    move-object v3, v2

    .line 1163
    check-cast v3, Lcom/google/protobuf/l;

    .line 1164
    .line 1165
    invoke-virtual {v3, v5, v6, v7}, Lcom/google/protobuf/l;->g(IJ)V

    .line 1166
    .line 1167
    .line 1168
    goto :goto_4

    .line 1169
    :pswitch_40
    const/4 v10, 0x0

    .line 1170
    and-int/2addr v3, v14

    .line 1171
    if-eqz v3, :cond_6

    .line 1172
    .line 1173
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1174
    .line 1175
    .line 1176
    move-result v3

    .line 1177
    move-object v6, v2

    .line 1178
    check-cast v6, Lcom/google/protobuf/l;

    .line 1179
    .line 1180
    invoke-virtual {v6, v5, v3}, Lcom/google/protobuf/l;->k(II)V

    .line 1181
    .line 1182
    .line 1183
    goto :goto_4

    .line 1184
    :pswitch_41
    const/4 v10, 0x0

    .line 1185
    and-int/2addr v3, v14

    .line 1186
    if-eqz v3, :cond_6

    .line 1187
    .line 1188
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1189
    .line 1190
    .line 1191
    move-result-wide v6

    .line 1192
    move-object v3, v2

    .line 1193
    check-cast v3, Lcom/google/protobuf/l;

    .line 1194
    .line 1195
    invoke-virtual {v3, v5, v6, v7}, Lcom/google/protobuf/l;->u(IJ)V

    .line 1196
    .line 1197
    .line 1198
    goto :goto_4

    .line 1199
    :pswitch_42
    const/4 v10, 0x0

    .line 1200
    and-int/2addr v3, v14

    .line 1201
    if-eqz v3, :cond_6

    .line 1202
    .line 1203
    invoke-virtual {v9, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1204
    .line 1205
    .line 1206
    move-result-wide v6

    .line 1207
    move-object v3, v2

    .line 1208
    check-cast v3, Lcom/google/protobuf/l;

    .line 1209
    .line 1210
    invoke-virtual {v3, v5, v6, v7}, Lcom/google/protobuf/l;->l(IJ)V

    .line 1211
    .line 1212
    .line 1213
    goto :goto_4

    .line 1214
    :pswitch_43
    const/4 v10, 0x0

    .line 1215
    and-int/2addr v3, v14

    .line 1216
    if-eqz v3, :cond_6

    .line 1217
    .line 1218
    sget-object v3, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1219
    .line 1220
    invoke-virtual {v3, v6, v7, v1}, Lcom/google/protobuf/R0$e;->h(JLjava/lang/Object;)F

    .line 1221
    .line 1222
    .line 1223
    move-result v3

    .line 1224
    move-object v6, v2

    .line 1225
    check-cast v6, Lcom/google/protobuf/l;

    .line 1226
    .line 1227
    invoke-virtual {v6, v3, v5}, Lcom/google/protobuf/l;->i(FI)V

    .line 1228
    .line 1229
    .line 1230
    goto :goto_4

    .line 1231
    :pswitch_44
    const/4 v10, 0x0

    .line 1232
    and-int/2addr v3, v14

    .line 1233
    if-eqz v3, :cond_6

    .line 1234
    .line 1235
    sget-object v3, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1236
    .line 1237
    invoke-virtual {v3, v6, v7, v1}, Lcom/google/protobuf/R0$e;->g(JLjava/lang/Object;)D

    .line 1238
    .line 1239
    .line 1240
    move-result-wide v6

    .line 1241
    move-object v3, v2

    .line 1242
    check-cast v3, Lcom/google/protobuf/l;

    .line 1243
    .line 1244
    invoke-virtual {v3, v5, v6, v7}, Lcom/google/protobuf/l;->c(ID)V

    .line 1245
    .line 1246
    .line 1247
    :cond_6
    :goto_4
    add-int/lit8 v12, v12, 0x3

    .line 1248
    .line 1249
    move-object v7, v15

    .line 1250
    move-object/from16 v3, v17

    .line 1251
    .line 1252
    move-object/from16 v6, v19

    .line 1253
    .line 1254
    goto/16 :goto_1

    .line 1255
    .line 1256
    :cond_7
    move-object/from16 v17, v3

    .line 1257
    .line 1258
    :goto_5
    if-eqz v6, :cond_9

    .line 1259
    .line 1260
    invoke-virtual {v4, v2, v6}, Lcom/google/protobuf/y;->j(Lcom/google/protobuf/U0;Ljava/util/Map$Entry;)V

    .line 1261
    .line 1262
    .line 1263
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 1264
    .line 1265
    .line 1266
    move-result v3

    .line 1267
    if-eqz v3, :cond_8

    .line 1268
    .line 1269
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v3

    .line 1273
    check-cast v3, Ljava/util/Map$Entry;

    .line 1274
    .line 1275
    move-object v6, v3

    .line 1276
    goto :goto_5

    .line 1277
    :cond_8
    const/4 v6, 0x0

    .line 1278
    goto :goto_5

    .line 1279
    :cond_9
    iget-object v0, v0, Lcom/google/protobuf/l0;->o:Lcom/google/protobuf/L0;

    .line 1280
    .line 1281
    invoke-virtual {v0, v1}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v1

    .line 1285
    invoke-virtual {v0, v1, v2}, Lcom/google/protobuf/L0;->s(Ljava/lang/Object;Lcom/google/protobuf/U0;)V

    .line 1286
    .line 1287
    .line 1288
    return-void

    .line 1289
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

.method public final R(Lcom/google/protobuf/U0;ILjava/lang/Object;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/protobuf/U0;",
            "I",
            "Ljava/lang/Object;",
            "I)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0, p4}, Lcom/google/protobuf/l0;->n(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    iget-object p0, p0, Lcom/google/protobuf/l0;->q:Lcom/google/protobuf/Z;

    .line 8
    .line 9
    invoke-interface {p0, p4}, Lcom/google/protobuf/Z;->b(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, p3}, Lcom/google/protobuf/Z;->d(Ljava/lang/Object;)Ljava/util/Map;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p1, Lcom/google/protobuf/l;

    .line 17
    .line 18
    iget-object p1, p1, Lcom/google/protobuf/l;->a:Lcom/google/protobuf/k;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    if-nez p3, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Ljava/util/Map$Entry;

    .line 43
    .line 44
    const/4 p3, 0x2

    .line 45
    invoke-virtual {p1, p2, p3}, Lcom/google/protobuf/k;->Q(II)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    const/4 p0, 0x0

    .line 55
    throw p0

    .line 56
    :cond_1
    :goto_0
    return-void
.end method

.method public final a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/protobuf/l0;->k(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v1, p0, Lcom/google/protobuf/l0;->a:[I

    .line 9
    .line 10
    array-length v2, v1

    .line 11
    if-ge v0, v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/google/protobuf/l0;->P(I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const v3, 0xfffff

    .line 18
    .line 19
    .line 20
    and-int/2addr v3, v2

    .line 21
    int-to-long v6, v3

    .line 22
    aget v1, v1, v0

    .line 23
    .line 24
    invoke-static {v2}, Lcom/google/protobuf/l0;->O(I)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    packed-switch v2, :pswitch_data_0

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :pswitch_0
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/protobuf/l0;->y(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    :goto_1
    move-object v5, p1

    .line 36
    goto/16 :goto_2

    .line 37
    .line 38
    :pswitch_1
    invoke-virtual {p0, v1, v0, p2}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_0

    .line 43
    .line 44
    sget-object v2, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 45
    .line 46
    invoke-virtual {v2, v6, v7, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-static {v6, v7, p1, v2}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v1, v0, p1}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :pswitch_2
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/protobuf/l0;->y(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :pswitch_3
    invoke-virtual {p0, v1, v0, p2}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_0

    .line 66
    .line 67
    sget-object v2, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 68
    .line 69
    invoke-virtual {v2, v6, v7, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v6, v7, p1, v2}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v1, v0, p1}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :pswitch_4
    sget-object v1, Lcom/google/protobuf/B0;->a:Ljava/lang/Class;

    .line 81
    .line 82
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 83
    .line 84
    invoke-virtual {v1, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iget-object v3, p0, Lcom/google/protobuf/l0;->q:Lcom/google/protobuf/Z;

    .line 93
    .line 94
    invoke-interface {v3, v2, v1}, Lcom/google/protobuf/Z;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-static {v6, v7, p1, v1}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :pswitch_5
    iget-object v1, p0, Lcom/google/protobuf/l0;->n:Lcom/google/protobuf/S;

    .line 103
    .line 104
    invoke-virtual {v1, v6, v7, p1, p2}, Lcom/google/protobuf/S;->b(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :pswitch_6
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/protobuf/l0;->x(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :pswitch_7
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_0

    .line 117
    .line 118
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 119
    .line 120
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 121
    .line 122
    .line 123
    move-result-wide v1

    .line 124
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/protobuf/R0;->o(Ljava/lang/Object;JJ)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :pswitch_8
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-eqz v1, :cond_0

    .line 136
    .line 137
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 138
    .line 139
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    invoke-static {v1, v6, v7, p1}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :pswitch_9
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_0

    .line 155
    .line 156
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 157
    .line 158
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 159
    .line 160
    .line 161
    move-result-wide v1

    .line 162
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/protobuf/R0;->o(Ljava/lang/Object;JJ)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    goto/16 :goto_1

    .line 169
    .line 170
    :pswitch_a
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-eqz v1, :cond_0

    .line 175
    .line 176
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 177
    .line 178
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    invoke-static {v1, v6, v7, p1}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    goto/16 :goto_1

    .line 189
    .line 190
    :pswitch_b
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-eqz v1, :cond_0

    .line 195
    .line 196
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 197
    .line 198
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    invoke-static {v1, v6, v7, p1}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    goto/16 :goto_1

    .line 209
    .line 210
    :pswitch_c
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    if-eqz v1, :cond_0

    .line 215
    .line 216
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 217
    .line 218
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    invoke-static {v1, v6, v7, p1}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    goto/16 :goto_1

    .line 229
    .line 230
    :pswitch_d
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    if-eqz v1, :cond_0

    .line 235
    .line 236
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 237
    .line 238
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-static {v6, v7, p1, v1}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    goto/16 :goto_1

    .line 249
    .line 250
    :pswitch_e
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/protobuf/l0;->x(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    goto/16 :goto_1

    .line 254
    .line 255
    :pswitch_f
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    if-eqz v1, :cond_0

    .line 260
    .line 261
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 262
    .line 263
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    invoke-static {v6, v7, p1, v1}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    goto/16 :goto_1

    .line 274
    .line 275
    :pswitch_10
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    if-eqz v1, :cond_0

    .line 280
    .line 281
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 282
    .line 283
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->d(JLjava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    invoke-virtual {v1, v2, v6, v7, p1}, Lcom/google/protobuf/R0$e;->n(ZJLjava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    goto/16 :goto_1

    .line 294
    .line 295
    :pswitch_11
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    if-eqz v1, :cond_0

    .line 300
    .line 301
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 302
    .line 303
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    invoke-static {v1, v6, v7, p1}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_1

    .line 314
    .line 315
    :pswitch_12
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    if-eqz v1, :cond_0

    .line 320
    .line 321
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 322
    .line 323
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 324
    .line 325
    .line 326
    move-result-wide v1

    .line 327
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/protobuf/R0;->o(Ljava/lang/Object;JJ)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    goto/16 :goto_1

    .line 334
    .line 335
    :pswitch_13
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    if-eqz v1, :cond_0

    .line 340
    .line 341
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 342
    .line 343
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 344
    .line 345
    .line 346
    move-result v1

    .line 347
    invoke-static {v1, v6, v7, p1}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    goto/16 :goto_1

    .line 354
    .line 355
    :pswitch_14
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v1

    .line 359
    if-eqz v1, :cond_0

    .line 360
    .line 361
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 362
    .line 363
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 364
    .line 365
    .line 366
    move-result-wide v1

    .line 367
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/protobuf/R0;->o(Ljava/lang/Object;JJ)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    goto/16 :goto_1

    .line 374
    .line 375
    :pswitch_15
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    move-result v1

    .line 379
    if-eqz v1, :cond_0

    .line 380
    .line 381
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 382
    .line 383
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 384
    .line 385
    .line 386
    move-result-wide v1

    .line 387
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/protobuf/R0;->o(Ljava/lang/Object;JJ)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    goto/16 :goto_1

    .line 394
    .line 395
    :pswitch_16
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v1

    .line 399
    if-eqz v1, :cond_0

    .line 400
    .line 401
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 402
    .line 403
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/protobuf/R0$e;->h(JLjava/lang/Object;)F

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    invoke-virtual {v1, p1, v6, v7, v2}, Lcom/google/protobuf/R0$e;->q(Ljava/lang/Object;JF)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 411
    .line 412
    .line 413
    goto/16 :goto_1

    .line 414
    .line 415
    :pswitch_17
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v1

    .line 419
    if-eqz v1, :cond_0

    .line 420
    .line 421
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 422
    .line 423
    invoke-virtual {v4, v6, v7, p2}, Lcom/google/protobuf/R0$e;->g(JLjava/lang/Object;)D

    .line 424
    .line 425
    .line 426
    move-result-wide v8

    .line 427
    move-object v5, p1

    .line 428
    invoke-virtual/range {v4 .. v9}, Lcom/google/protobuf/R0$e;->p(Ljava/lang/Object;JD)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {p0, v0, v5}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    :goto_2
    add-int/lit8 v0, v0, 0x3

    .line 435
    .line 436
    move-object p1, v5

    .line 437
    goto/16 :goto_0

    .line 438
    .line 439
    :cond_1
    move-object v5, p1

    .line 440
    sget-object p1, Lcom/google/protobuf/B0;->a:Ljava/lang/Class;

    .line 441
    .line 442
    iget-object p1, p0, Lcom/google/protobuf/l0;->o:Lcom/google/protobuf/L0;

    .line 443
    .line 444
    invoke-virtual {p1, v5}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    invoke-virtual {p1, p2}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v1

    .line 452
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/L0;->k(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    invoke-virtual {p1, v5, v0}, Lcom/google/protobuf/L0;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    iget-boolean p1, p0, Lcom/google/protobuf/l0;->f:Z

    .line 460
    .line 461
    if-eqz p1, :cond_2

    .line 462
    .line 463
    iget-object p0, p0, Lcom/google/protobuf/l0;->p:Lcom/google/protobuf/y;

    .line 464
    .line 465
    invoke-static {p0, v5, p2}, Lcom/google/protobuf/B0;->z(Lcom/google/protobuf/y;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 466
    .line 467
    .line 468
    :cond_2
    return-void

    .line 469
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

.method public final b(Ljava/lang/Object;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/protobuf/l0;->s(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    instance-of v0, p1, Lcom/google/protobuf/H;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, Lcom/google/protobuf/H;

    .line 15
    .line 16
    const v2, 0x7fffffff

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v2}, Lcom/google/protobuf/H;->setMemoizedSerializedSize(I)V

    .line 20
    .line 21
    .line 22
    iput v1, v0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 23
    .line 24
    iget v3, v0, Lcom/google/protobuf/H;->a:I

    .line 25
    .line 26
    and-int/2addr v2, v3

    .line 27
    iput v2, v0, Lcom/google/protobuf/H;->a:I

    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, Lcom/google/protobuf/l0;->a:[I

    .line 30
    .line 31
    array-length v0, v0

    .line 32
    :goto_0
    if-ge v1, v0, :cond_4

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lcom/google/protobuf/l0;->P(I)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const v3, 0xfffff

    .line 39
    .line 40
    .line 41
    and-int/2addr v3, v2

    .line 42
    int-to-long v3, v3

    .line 43
    invoke-static {v2}, Lcom/google/protobuf/l0;->O(I)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const/16 v5, 0x9

    .line 48
    .line 49
    if-eq v2, v5, :cond_2

    .line 50
    .line 51
    packed-switch v2, :pswitch_data_0

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :pswitch_0
    sget-object v2, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 56
    .line 57
    invoke-virtual {v2, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    if-eqz v5, :cond_3

    .line 62
    .line 63
    iget-object v6, p0, Lcom/google/protobuf/l0;->q:Lcom/google/protobuf/Z;

    .line 64
    .line 65
    invoke-interface {v6, v5}, Lcom/google/protobuf/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-virtual {v2, p1, v3, v4, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :pswitch_1
    iget-object v2, p0, Lcom/google/protobuf/l0;->n:Lcom/google/protobuf/S;

    .line 74
    .line 75
    invoke-virtual {v2, v3, v4, p1}, Lcom/google/protobuf/S;->a(JLjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    :pswitch_2
    invoke-virtual {p0, v1, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    invoke-virtual {p0, v1}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    sget-object v5, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 90
    .line 91
    invoke-virtual {v5, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-interface {v2, v3}, Lcom/google/protobuf/A0;->b(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x3

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_4
    iget-object v0, p0, Lcom/google/protobuf/l0;->o:Lcom/google/protobuf/L0;

    .line 102
    .line 103
    invoke-virtual {v0, p1}, Lcom/google/protobuf/L0;->j(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    iget-boolean v0, p0, Lcom/google/protobuf/l0;->f:Z

    .line 107
    .line 108
    if-eqz v0, :cond_5

    .line 109
    .line 110
    iget-object p0, p0, Lcom/google/protobuf/l0;->p:Lcom/google/protobuf/y;

    .line 111
    .line 112
    invoke-virtual {p0, p1}, Lcom/google/protobuf/y;->f(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_5
    :goto_2
    return-void

    .line 116
    nop

    .line 117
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

.method public final c(Ljava/lang/Object;)Z
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    move v3, v0

    .line 6
    move v2, v1

    .line 7
    move v4, v2

    .line 8
    :goto_0
    iget v5, p0, Lcom/google/protobuf/l0;->k:I

    .line 9
    .line 10
    const/4 v6, 0x1

    .line 11
    if-ge v2, v5, :cond_f

    .line 12
    .line 13
    iget-object v5, p0, Lcom/google/protobuf/l0;->j:[I

    .line 14
    .line 15
    aget v5, v5, v2

    .line 16
    .line 17
    iget-object v7, p0, Lcom/google/protobuf/l0;->a:[I

    .line 18
    .line 19
    aget v8, v7, v5

    .line 20
    .line 21
    invoke-virtual {p0, v5}, Lcom/google/protobuf/l0;->P(I)I

    .line 22
    .line 23
    .line 24
    move-result v9

    .line 25
    add-int/lit8 v10, v5, 0x2

    .line 26
    .line 27
    aget v7, v7, v10

    .line 28
    .line 29
    and-int v10, v7, v0

    .line 30
    .line 31
    ushr-int/lit8 v7, v7, 0x14

    .line 32
    .line 33
    shl-int v7, v6, v7

    .line 34
    .line 35
    if-eq v10, v3, :cond_1

    .line 36
    .line 37
    if-eq v10, v0, :cond_0

    .line 38
    .line 39
    sget-object v3, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 40
    .line 41
    int-to-long v11, v10

    .line 42
    invoke-virtual {v3, p1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    :cond_0
    move v3, v10

    .line 47
    :cond_1
    const/high16 v10, 0x10000000

    .line 48
    .line 49
    and-int/2addr v10, v9

    .line 50
    if-eqz v10, :cond_4

    .line 51
    .line 52
    if-ne v3, v0, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0, v5, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v10

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    and-int v10, v4, v7

    .line 60
    .line 61
    if-eqz v10, :cond_3

    .line 62
    .line 63
    move v10, v6

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    move v10, v1

    .line 66
    :goto_1
    if-nez v10, :cond_4

    .line 67
    .line 68
    goto/16 :goto_5

    .line 69
    .line 70
    :cond_4
    invoke-static {v9}, Lcom/google/protobuf/l0;->O(I)I

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    const/16 v11, 0x9

    .line 75
    .line 76
    if-eq v10, v11, :cond_b

    .line 77
    .line 78
    const/16 v11, 0x11

    .line 79
    .line 80
    if-eq v10, v11, :cond_b

    .line 81
    .line 82
    const/16 v6, 0x1b

    .line 83
    .line 84
    if-eq v10, v6, :cond_8

    .line 85
    .line 86
    const/16 v6, 0x3c

    .line 87
    .line 88
    if-eq v10, v6, :cond_7

    .line 89
    .line 90
    const/16 v6, 0x44

    .line 91
    .line 92
    if-eq v10, v6, :cond_7

    .line 93
    .line 94
    const/16 v6, 0x31

    .line 95
    .line 96
    if-eq v10, v6, :cond_8

    .line 97
    .line 98
    const/16 v6, 0x32

    .line 99
    .line 100
    if-eq v10, v6, :cond_5

    .line 101
    .line 102
    goto/16 :goto_4

    .line 103
    .line 104
    :cond_5
    and-int v6, v9, v0

    .line 105
    .line 106
    int-to-long v6, v6

    .line 107
    sget-object v8, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 108
    .line 109
    invoke-virtual {v8, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    iget-object v7, p0, Lcom/google/protobuf/l0;->q:Lcom/google/protobuf/Z;

    .line 114
    .line 115
    invoke-interface {v7, v6}, Lcom/google/protobuf/Z;->d(Ljava/lang/Object;)Ljava/util/Map;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    invoke-interface {v6}, Ljava/util/Map;->isEmpty()Z

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    if-eqz v6, :cond_6

    .line 124
    .line 125
    goto/16 :goto_4

    .line 126
    .line 127
    :cond_6
    invoke-virtual {p0, v5}, Lcom/google/protobuf/l0;->n(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-interface {v7, p0}, Lcom/google/protobuf/Z;->b(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    const/4 p0, 0x0

    .line 135
    throw p0

    .line 136
    :cond_7
    invoke-virtual {p0, v8, v5, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    if-eqz v6, :cond_e

    .line 141
    .line 142
    invoke-virtual {p0, v5}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    and-int v6, v9, v0

    .line 147
    .line 148
    int-to-long v6, v6

    .line 149
    sget-object v8, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 150
    .line 151
    invoke-virtual {v8, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    invoke-interface {v5, v6}, Lcom/google/protobuf/A0;->c(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    if-nez v5, :cond_e

    .line 160
    .line 161
    goto :goto_5

    .line 162
    :cond_8
    and-int v6, v9, v0

    .line 163
    .line 164
    int-to-long v6, v6

    .line 165
    sget-object v8, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 166
    .line 167
    invoke-virtual {v8, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    check-cast v6, Ljava/util/List;

    .line 172
    .line 173
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 174
    .line 175
    .line 176
    move-result v7

    .line 177
    if-eqz v7, :cond_9

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :cond_9
    invoke-virtual {p0, v5}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    move v7, v1

    .line 185
    :goto_2
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 186
    .line 187
    .line 188
    move-result v8

    .line 189
    if-ge v7, v8, :cond_e

    .line 190
    .line 191
    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    invoke-interface {v5, v8}, Lcom/google/protobuf/A0;->c(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v8

    .line 199
    if-nez v8, :cond_a

    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_a
    add-int/lit8 v7, v7, 0x1

    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_b
    if-ne v3, v0, :cond_c

    .line 206
    .line 207
    invoke-virtual {p0, v5, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v6

    .line 211
    goto :goto_3

    .line 212
    :cond_c
    and-int/2addr v7, v4

    .line 213
    if-eqz v7, :cond_d

    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_d
    move v6, v1

    .line 217
    :goto_3
    if-eqz v6, :cond_e

    .line 218
    .line 219
    invoke-virtual {p0, v5}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    and-int v6, v9, v0

    .line 224
    .line 225
    int-to-long v6, v6

    .line 226
    sget-object v8, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 227
    .line 228
    invoke-virtual {v8, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    invoke-interface {v5, v6}, Lcom/google/protobuf/A0;->c(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    if-nez v5, :cond_e

    .line 237
    .line 238
    goto :goto_5

    .line 239
    :cond_e
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 240
    .line 241
    goto/16 :goto_0

    .line 242
    .line 243
    :cond_f
    iget-boolean v0, p0, Lcom/google/protobuf/l0;->f:Z

    .line 244
    .line 245
    if-eqz v0, :cond_10

    .line 246
    .line 247
    iget-object p0, p0, Lcom/google/protobuf/l0;->p:Lcom/google/protobuf/y;

    .line 248
    .line 249
    invoke-virtual {p0, p1}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    invoke-virtual {p0}, Lcom/google/protobuf/D;->m()Z

    .line 254
    .line 255
    .line 256
    move-result p0

    .line 257
    if-nez p0, :cond_10

    .line 258
    .line 259
    :goto_5
    return v1

    .line 260
    :cond_10
    return v6
.end method

.method public final d()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/l0;->m:Lcom/google/protobuf/n0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/l0;->e:Lcom/google/protobuf/g0;

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/google/protobuf/n0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final e(Ljava/lang/Object;Lcom/google/protobuf/U0;)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/protobuf/U0;",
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
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object v3, v2

    .line 8
    check-cast v3, Lcom/google/protobuf/l;

    .line 9
    .line 10
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    sget-object v4, Lcom/google/protobuf/U0$a;->ASCENDING:Lcom/google/protobuf/U0$a;

    .line 14
    .line 15
    sget-object v5, Lcom/google/protobuf/U0$a;->DESCENDING:Lcom/google/protobuf/U0$a;

    .line 16
    .line 17
    iget-object v6, v0, Lcom/google/protobuf/l0;->a:[I

    .line 18
    .line 19
    iget-object v7, v0, Lcom/google/protobuf/l0;->p:Lcom/google/protobuf/y;

    .line 20
    .line 21
    iget-boolean v8, v0, Lcom/google/protobuf/l0;->f:Z

    .line 22
    .line 23
    iget-object v9, v0, Lcom/google/protobuf/l0;->o:Lcom/google/protobuf/L0;

    .line 24
    .line 25
    const v10, 0xfffff

    .line 26
    .line 27
    .line 28
    const/4 v11, 0x1

    .line 29
    if-ne v4, v5, :cond_a

    .line 30
    .line 31
    invoke-virtual {v9, v1}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v9, v4, v2}, Lcom/google/protobuf/L0;->s(Ljava/lang/Object;Lcom/google/protobuf/U0;)V

    .line 36
    .line 37
    .line 38
    if-eqz v8, :cond_3

    .line 39
    .line 40
    invoke-virtual {v7, v1}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    iget-object v5, v4, Lcom/google/protobuf/D;->a:Lcom/google/protobuf/E0;

    .line 45
    .line 46
    invoke-virtual {v5}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-nez v5, :cond_3

    .line 51
    .line 52
    iget-boolean v5, v4, Lcom/google/protobuf/D;->c:Z

    .line 53
    .line 54
    iget-object v4, v4, Lcom/google/protobuf/D;->a:Lcom/google/protobuf/E0;

    .line 55
    .line 56
    if-eqz v5, :cond_1

    .line 57
    .line 58
    new-instance v5, Lcom/google/protobuf/N$b;

    .line 59
    .line 60
    iget-object v8, v4, Lcom/google/protobuf/E0;->g:Lcom/google/protobuf/E0$b;

    .line 61
    .line 62
    if-nez v8, :cond_0

    .line 63
    .line 64
    new-instance v8, Lcom/google/protobuf/E0$b;

    .line 65
    .line 66
    invoke-direct {v8, v4}, Lcom/google/protobuf/E0$b;-><init>(Lcom/google/protobuf/E0;)V

    .line 67
    .line 68
    .line 69
    iput-object v8, v4, Lcom/google/protobuf/E0;->g:Lcom/google/protobuf/E0$b;

    .line 70
    .line 71
    :cond_0
    iget-object v4, v4, Lcom/google/protobuf/E0;->g:Lcom/google/protobuf/E0$b;

    .line 72
    .line 73
    invoke-virtual {v4}, Lcom/google/protobuf/E0$b;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-direct {v5, v4}, Lcom/google/protobuf/N$b;-><init>(Ljava/util/Iterator;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    iget-object v5, v4, Lcom/google/protobuf/E0;->g:Lcom/google/protobuf/E0$b;

    .line 82
    .line 83
    if-nez v5, :cond_2

    .line 84
    .line 85
    new-instance v5, Lcom/google/protobuf/E0$b;

    .line 86
    .line 87
    invoke-direct {v5, v4}, Lcom/google/protobuf/E0$b;-><init>(Lcom/google/protobuf/E0;)V

    .line 88
    .line 89
    .line 90
    iput-object v5, v4, Lcom/google/protobuf/E0;->g:Lcom/google/protobuf/E0$b;

    .line 91
    .line 92
    :cond_2
    iget-object v4, v4, Lcom/google/protobuf/E0;->g:Lcom/google/protobuf/E0$b;

    .line 93
    .line 94
    invoke-virtual {v4}, Lcom/google/protobuf/E0$b;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, Ljava/util/Map$Entry;

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_3
    const/4 v4, 0x0

    .line 106
    const/4 v5, 0x0

    .line 107
    :goto_1
    array-length v8, v6

    .line 108
    add-int/lit8 v8, v8, -0x3

    .line 109
    .line 110
    :goto_2
    if-ltz v8, :cond_7

    .line 111
    .line 112
    invoke-virtual {v0, v8}, Lcom/google/protobuf/l0;->P(I)I

    .line 113
    .line 114
    .line 115
    move-result v9

    .line 116
    aget v14, v6, v8

    .line 117
    .line 118
    :goto_3
    if-eqz v4, :cond_5

    .line 119
    .line 120
    invoke-virtual {v7, v4}, Lcom/google/protobuf/y;->a(Ljava/util/Map$Entry;)I

    .line 121
    .line 122
    .line 123
    move-result v15

    .line 124
    if-le v15, v14, :cond_5

    .line 125
    .line 126
    invoke-virtual {v7, v2, v4}, Lcom/google/protobuf/y;->j(Lcom/google/protobuf/U0;Ljava/util/Map$Entry;)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-eqz v4, :cond_4

    .line 134
    .line 135
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    check-cast v4, Ljava/util/Map$Entry;

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_4
    const/4 v4, 0x0

    .line 143
    goto :goto_3

    .line 144
    :cond_5
    invoke-static {v9}, Lcom/google/protobuf/l0;->O(I)I

    .line 145
    .line 146
    .line 147
    move-result v15

    .line 148
    packed-switch v15, :pswitch_data_0

    .line 149
    .line 150
    .line 151
    goto/16 :goto_4

    .line 152
    .line 153
    :pswitch_0
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v15

    .line 157
    if-eqz v15, :cond_6

    .line 158
    .line 159
    and-int/2addr v9, v10

    .line 160
    int-to-long v12, v9

    .line 161
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 162
    .line 163
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v9

    .line 167
    invoke-virtual {v0, v8}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 168
    .line 169
    .line 170
    move-result-object v12

    .line 171
    invoke-virtual {v3, v14, v9, v12}, Lcom/google/protobuf/l;->j(ILjava/lang/Object;Lcom/google/protobuf/A0;)V

    .line 172
    .line 173
    .line 174
    goto/16 :goto_4

    .line 175
    .line 176
    :pswitch_1
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v12

    .line 180
    if-eqz v12, :cond_6

    .line 181
    .line 182
    and-int/2addr v9, v10

    .line 183
    int-to-long v12, v9

    .line 184
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 185
    .line 186
    .line 187
    move-result-wide v12

    .line 188
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->s(IJ)V

    .line 189
    .line 190
    .line 191
    goto/16 :goto_4

    .line 192
    .line 193
    :pswitch_2
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v12

    .line 197
    if-eqz v12, :cond_6

    .line 198
    .line 199
    and-int/2addr v9, v10

    .line 200
    int-to-long v12, v9

    .line 201
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 202
    .line 203
    .line 204
    move-result v9

    .line 205
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->r(II)V

    .line 206
    .line 207
    .line 208
    goto/16 :goto_4

    .line 209
    .line 210
    :pswitch_3
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v12

    .line 214
    if-eqz v12, :cond_6

    .line 215
    .line 216
    and-int/2addr v9, v10

    .line 217
    int-to-long v12, v9

    .line 218
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 219
    .line 220
    .line 221
    move-result-wide v12

    .line 222
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->q(IJ)V

    .line 223
    .line 224
    .line 225
    goto/16 :goto_4

    .line 226
    .line 227
    :pswitch_4
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v12

    .line 231
    if-eqz v12, :cond_6

    .line 232
    .line 233
    and-int/2addr v9, v10

    .line 234
    int-to-long v12, v9

    .line 235
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 236
    .line 237
    .line 238
    move-result v9

    .line 239
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->p(II)V

    .line 240
    .line 241
    .line 242
    goto/16 :goto_4

    .line 243
    .line 244
    :pswitch_5
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v12

    .line 248
    if-eqz v12, :cond_6

    .line 249
    .line 250
    and-int/2addr v9, v10

    .line 251
    int-to-long v12, v9

    .line 252
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 253
    .line 254
    .line 255
    move-result v9

    .line 256
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->d(II)V

    .line 257
    .line 258
    .line 259
    goto/16 :goto_4

    .line 260
    .line 261
    :pswitch_6
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v12

    .line 265
    if-eqz v12, :cond_6

    .line 266
    .line 267
    and-int/2addr v9, v10

    .line 268
    int-to-long v12, v9

    .line 269
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 270
    .line 271
    .line 272
    move-result v9

    .line 273
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->t(II)V

    .line 274
    .line 275
    .line 276
    goto/16 :goto_4

    .line 277
    .line 278
    :pswitch_7
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v12

    .line 282
    if-eqz v12, :cond_6

    .line 283
    .line 284
    and-int/2addr v9, v10

    .line 285
    int-to-long v12, v9

    .line 286
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 287
    .line 288
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v9

    .line 292
    check-cast v9, Lcom/google/protobuf/h;

    .line 293
    .line 294
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->b(ILcom/google/protobuf/h;)V

    .line 295
    .line 296
    .line 297
    goto/16 :goto_4

    .line 298
    .line 299
    :pswitch_8
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result v12

    .line 303
    if-eqz v12, :cond_6

    .line 304
    .line 305
    and-int/2addr v9, v10

    .line 306
    int-to-long v12, v9

    .line 307
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 308
    .line 309
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v9

    .line 313
    invoke-virtual {v0, v8}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 314
    .line 315
    .line 316
    move-result-object v12

    .line 317
    invoke-virtual {v3, v14, v9, v12}, Lcom/google/protobuf/l;->n(ILjava/lang/Object;Lcom/google/protobuf/A0;)V

    .line 318
    .line 319
    .line 320
    goto/16 :goto_4

    .line 321
    .line 322
    :pswitch_9
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v12

    .line 326
    if-eqz v12, :cond_6

    .line 327
    .line 328
    and-int/2addr v9, v10

    .line 329
    int-to-long v12, v9

    .line 330
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 331
    .line 332
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v9

    .line 336
    invoke-static {v14, v9, v2}, Lcom/google/protobuf/l0;->S(ILjava/lang/Object;Lcom/google/protobuf/U0;)V

    .line 337
    .line 338
    .line 339
    goto/16 :goto_4

    .line 340
    .line 341
    :pswitch_a
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result v12

    .line 345
    if-eqz v12, :cond_6

    .line 346
    .line 347
    and-int/2addr v9, v10

    .line 348
    int-to-long v12, v9

    .line 349
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 350
    .line 351
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v9

    .line 355
    check-cast v9, Ljava/lang/Boolean;

    .line 356
    .line 357
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 358
    .line 359
    .line 360
    move-result v9

    .line 361
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->a(IZ)V

    .line 362
    .line 363
    .line 364
    goto/16 :goto_4

    .line 365
    .line 366
    :pswitch_b
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v12

    .line 370
    if-eqz v12, :cond_6

    .line 371
    .line 372
    and-int/2addr v9, v10

    .line 373
    int-to-long v12, v9

    .line 374
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 375
    .line 376
    .line 377
    move-result v9

    .line 378
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->e(II)V

    .line 379
    .line 380
    .line 381
    goto/16 :goto_4

    .line 382
    .line 383
    :pswitch_c
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v12

    .line 387
    if-eqz v12, :cond_6

    .line 388
    .line 389
    and-int/2addr v9, v10

    .line 390
    int-to-long v12, v9

    .line 391
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 392
    .line 393
    .line 394
    move-result-wide v12

    .line 395
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->g(IJ)V

    .line 396
    .line 397
    .line 398
    goto/16 :goto_4

    .line 399
    .line 400
    :pswitch_d
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v12

    .line 404
    if-eqz v12, :cond_6

    .line 405
    .line 406
    and-int/2addr v9, v10

    .line 407
    int-to-long v12, v9

    .line 408
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 409
    .line 410
    .line 411
    move-result v9

    .line 412
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->k(II)V

    .line 413
    .line 414
    .line 415
    goto/16 :goto_4

    .line 416
    .line 417
    :pswitch_e
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v12

    .line 421
    if-eqz v12, :cond_6

    .line 422
    .line 423
    and-int/2addr v9, v10

    .line 424
    int-to-long v12, v9

    .line 425
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 426
    .line 427
    .line 428
    move-result-wide v12

    .line 429
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->u(IJ)V

    .line 430
    .line 431
    .line 432
    goto/16 :goto_4

    .line 433
    .line 434
    :pswitch_f
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    move-result v12

    .line 438
    if-eqz v12, :cond_6

    .line 439
    .line 440
    and-int/2addr v9, v10

    .line 441
    int-to-long v12, v9

    .line 442
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 443
    .line 444
    .line 445
    move-result-wide v12

    .line 446
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->l(IJ)V

    .line 447
    .line 448
    .line 449
    goto/16 :goto_4

    .line 450
    .line 451
    :pswitch_10
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    move-result v12

    .line 455
    if-eqz v12, :cond_6

    .line 456
    .line 457
    and-int/2addr v9, v10

    .line 458
    int-to-long v12, v9

    .line 459
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 460
    .line 461
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    move-result-object v9

    .line 465
    check-cast v9, Ljava/lang/Float;

    .line 466
    .line 467
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 468
    .line 469
    .line 470
    move-result v9

    .line 471
    invoke-virtual {v3, v9, v14}, Lcom/google/protobuf/l;->i(FI)V

    .line 472
    .line 473
    .line 474
    goto/16 :goto_4

    .line 475
    .line 476
    :pswitch_11
    invoke-virtual {v0, v14, v8, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result v12

    .line 480
    if-eqz v12, :cond_6

    .line 481
    .line 482
    and-int/2addr v9, v10

    .line 483
    int-to-long v12, v9

    .line 484
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 485
    .line 486
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v9

    .line 490
    check-cast v9, Ljava/lang/Double;

    .line 491
    .line 492
    invoke-virtual {v9}, Ljava/lang/Double;->doubleValue()D

    .line 493
    .line 494
    .line 495
    move-result-wide v12

    .line 496
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->c(ID)V

    .line 497
    .line 498
    .line 499
    goto/16 :goto_4

    .line 500
    .line 501
    :pswitch_12
    and-int/2addr v9, v10

    .line 502
    int-to-long v12, v9

    .line 503
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 504
    .line 505
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v9

    .line 509
    invoke-virtual {v0, v2, v14, v9, v8}, Lcom/google/protobuf/l0;->R(Lcom/google/protobuf/U0;ILjava/lang/Object;I)V

    .line 510
    .line 511
    .line 512
    goto/16 :goto_4

    .line 513
    .line 514
    :pswitch_13
    aget v12, v6, v8

    .line 515
    .line 516
    and-int/2addr v9, v10

    .line 517
    int-to-long v13, v9

    .line 518
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 519
    .line 520
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v9

    .line 524
    check-cast v9, Ljava/util/List;

    .line 525
    .line 526
    invoke-virtual {v0, v8}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 527
    .line 528
    .line 529
    move-result-object v13

    .line 530
    invoke-static {v12, v9, v2, v13}, Lcom/google/protobuf/B0;->J(ILjava/util/List;Lcom/google/protobuf/U0;Lcom/google/protobuf/A0;)V

    .line 531
    .line 532
    .line 533
    goto/16 :goto_4

    .line 534
    .line 535
    :pswitch_14
    aget v12, v6, v8

    .line 536
    .line 537
    and-int/2addr v9, v10

    .line 538
    int-to-long v13, v9

    .line 539
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 540
    .line 541
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    move-result-object v9

    .line 545
    check-cast v9, Ljava/util/List;

    .line 546
    .line 547
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->Q(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 548
    .line 549
    .line 550
    goto/16 :goto_4

    .line 551
    .line 552
    :pswitch_15
    aget v12, v6, v8

    .line 553
    .line 554
    and-int/2addr v9, v10

    .line 555
    int-to-long v13, v9

    .line 556
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 557
    .line 558
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v9

    .line 562
    check-cast v9, Ljava/util/List;

    .line 563
    .line 564
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->P(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 565
    .line 566
    .line 567
    goto/16 :goto_4

    .line 568
    .line 569
    :pswitch_16
    aget v12, v6, v8

    .line 570
    .line 571
    and-int/2addr v9, v10

    .line 572
    int-to-long v13, v9

    .line 573
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 574
    .line 575
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 576
    .line 577
    .line 578
    move-result-object v9

    .line 579
    check-cast v9, Ljava/util/List;

    .line 580
    .line 581
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->O(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 582
    .line 583
    .line 584
    goto/16 :goto_4

    .line 585
    .line 586
    :pswitch_17
    aget v12, v6, v8

    .line 587
    .line 588
    and-int/2addr v9, v10

    .line 589
    int-to-long v13, v9

    .line 590
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 591
    .line 592
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    move-result-object v9

    .line 596
    check-cast v9, Ljava/util/List;

    .line 597
    .line 598
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->N(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 599
    .line 600
    .line 601
    goto/16 :goto_4

    .line 602
    .line 603
    :pswitch_18
    aget v12, v6, v8

    .line 604
    .line 605
    and-int/2addr v9, v10

    .line 606
    int-to-long v13, v9

    .line 607
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 608
    .line 609
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 610
    .line 611
    .line 612
    move-result-object v9

    .line 613
    check-cast v9, Ljava/util/List;

    .line 614
    .line 615
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->F(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 616
    .line 617
    .line 618
    goto/16 :goto_4

    .line 619
    .line 620
    :pswitch_19
    aget v12, v6, v8

    .line 621
    .line 622
    and-int/2addr v9, v10

    .line 623
    int-to-long v13, v9

    .line 624
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 625
    .line 626
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v9

    .line 630
    check-cast v9, Ljava/util/List;

    .line 631
    .line 632
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->S(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 633
    .line 634
    .line 635
    goto/16 :goto_4

    .line 636
    .line 637
    :pswitch_1a
    aget v12, v6, v8

    .line 638
    .line 639
    and-int/2addr v9, v10

    .line 640
    int-to-long v13, v9

    .line 641
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 642
    .line 643
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 644
    .line 645
    .line 646
    move-result-object v9

    .line 647
    check-cast v9, Ljava/util/List;

    .line 648
    .line 649
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->C(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 650
    .line 651
    .line 652
    goto/16 :goto_4

    .line 653
    .line 654
    :pswitch_1b
    aget v12, v6, v8

    .line 655
    .line 656
    and-int/2addr v9, v10

    .line 657
    int-to-long v13, v9

    .line 658
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 659
    .line 660
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 661
    .line 662
    .line 663
    move-result-object v9

    .line 664
    check-cast v9, Ljava/util/List;

    .line 665
    .line 666
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->G(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 667
    .line 668
    .line 669
    goto/16 :goto_4

    .line 670
    .line 671
    :pswitch_1c
    aget v12, v6, v8

    .line 672
    .line 673
    and-int/2addr v9, v10

    .line 674
    int-to-long v13, v9

    .line 675
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 676
    .line 677
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object v9

    .line 681
    check-cast v9, Ljava/util/List;

    .line 682
    .line 683
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->H(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 684
    .line 685
    .line 686
    goto/16 :goto_4

    .line 687
    .line 688
    :pswitch_1d
    aget v12, v6, v8

    .line 689
    .line 690
    and-int/2addr v9, v10

    .line 691
    int-to-long v13, v9

    .line 692
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 693
    .line 694
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 695
    .line 696
    .line 697
    move-result-object v9

    .line 698
    check-cast v9, Ljava/util/List;

    .line 699
    .line 700
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->K(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 701
    .line 702
    .line 703
    goto/16 :goto_4

    .line 704
    .line 705
    :pswitch_1e
    aget v12, v6, v8

    .line 706
    .line 707
    and-int/2addr v9, v10

    .line 708
    int-to-long v13, v9

    .line 709
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 710
    .line 711
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 712
    .line 713
    .line 714
    move-result-object v9

    .line 715
    check-cast v9, Ljava/util/List;

    .line 716
    .line 717
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->T(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 718
    .line 719
    .line 720
    goto/16 :goto_4

    .line 721
    .line 722
    :pswitch_1f
    aget v12, v6, v8

    .line 723
    .line 724
    and-int/2addr v9, v10

    .line 725
    int-to-long v13, v9

    .line 726
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 727
    .line 728
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 729
    .line 730
    .line 731
    move-result-object v9

    .line 732
    check-cast v9, Ljava/util/List;

    .line 733
    .line 734
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->L(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 735
    .line 736
    .line 737
    goto/16 :goto_4

    .line 738
    .line 739
    :pswitch_20
    aget v12, v6, v8

    .line 740
    .line 741
    and-int/2addr v9, v10

    .line 742
    int-to-long v13, v9

    .line 743
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 744
    .line 745
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    move-result-object v9

    .line 749
    check-cast v9, Ljava/util/List;

    .line 750
    .line 751
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->I(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 752
    .line 753
    .line 754
    goto/16 :goto_4

    .line 755
    .line 756
    :pswitch_21
    aget v12, v6, v8

    .line 757
    .line 758
    and-int/2addr v9, v10

    .line 759
    int-to-long v13, v9

    .line 760
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 761
    .line 762
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 763
    .line 764
    .line 765
    move-result-object v9

    .line 766
    check-cast v9, Ljava/util/List;

    .line 767
    .line 768
    invoke-static {v12, v9, v2, v11}, Lcom/google/protobuf/B0;->E(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 769
    .line 770
    .line 771
    goto/16 :goto_4

    .line 772
    .line 773
    :pswitch_22
    aget v12, v6, v8

    .line 774
    .line 775
    and-int/2addr v9, v10

    .line 776
    int-to-long v13, v9

    .line 777
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 778
    .line 779
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 780
    .line 781
    .line 782
    move-result-object v9

    .line 783
    check-cast v9, Ljava/util/List;

    .line 784
    .line 785
    const/4 v15, 0x0

    .line 786
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->Q(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 787
    .line 788
    .line 789
    goto/16 :goto_4

    .line 790
    .line 791
    :pswitch_23
    const/4 v15, 0x0

    .line 792
    aget v12, v6, v8

    .line 793
    .line 794
    and-int/2addr v9, v10

    .line 795
    int-to-long v13, v9

    .line 796
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 797
    .line 798
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 799
    .line 800
    .line 801
    move-result-object v9

    .line 802
    check-cast v9, Ljava/util/List;

    .line 803
    .line 804
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->P(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 805
    .line 806
    .line 807
    goto/16 :goto_4

    .line 808
    .line 809
    :pswitch_24
    const/4 v15, 0x0

    .line 810
    aget v12, v6, v8

    .line 811
    .line 812
    and-int/2addr v9, v10

    .line 813
    int-to-long v13, v9

    .line 814
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 815
    .line 816
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 817
    .line 818
    .line 819
    move-result-object v9

    .line 820
    check-cast v9, Ljava/util/List;

    .line 821
    .line 822
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->O(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 823
    .line 824
    .line 825
    goto/16 :goto_4

    .line 826
    .line 827
    :pswitch_25
    const/4 v15, 0x0

    .line 828
    aget v12, v6, v8

    .line 829
    .line 830
    and-int/2addr v9, v10

    .line 831
    int-to-long v13, v9

    .line 832
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 833
    .line 834
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 835
    .line 836
    .line 837
    move-result-object v9

    .line 838
    check-cast v9, Ljava/util/List;

    .line 839
    .line 840
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->N(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 841
    .line 842
    .line 843
    goto/16 :goto_4

    .line 844
    .line 845
    :pswitch_26
    const/4 v15, 0x0

    .line 846
    aget v12, v6, v8

    .line 847
    .line 848
    and-int/2addr v9, v10

    .line 849
    int-to-long v13, v9

    .line 850
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 851
    .line 852
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 853
    .line 854
    .line 855
    move-result-object v9

    .line 856
    check-cast v9, Ljava/util/List;

    .line 857
    .line 858
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->F(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 859
    .line 860
    .line 861
    goto/16 :goto_4

    .line 862
    .line 863
    :pswitch_27
    const/4 v15, 0x0

    .line 864
    aget v12, v6, v8

    .line 865
    .line 866
    and-int/2addr v9, v10

    .line 867
    int-to-long v13, v9

    .line 868
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 869
    .line 870
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 871
    .line 872
    .line 873
    move-result-object v9

    .line 874
    check-cast v9, Ljava/util/List;

    .line 875
    .line 876
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->S(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 877
    .line 878
    .line 879
    goto/16 :goto_4

    .line 880
    .line 881
    :pswitch_28
    aget v12, v6, v8

    .line 882
    .line 883
    and-int/2addr v9, v10

    .line 884
    int-to-long v13, v9

    .line 885
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 886
    .line 887
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 888
    .line 889
    .line 890
    move-result-object v9

    .line 891
    check-cast v9, Ljava/util/List;

    .line 892
    .line 893
    invoke-static {v12, v9, v2}, Lcom/google/protobuf/B0;->D(ILjava/util/List;Lcom/google/protobuf/U0;)V

    .line 894
    .line 895
    .line 896
    goto/16 :goto_4

    .line 897
    .line 898
    :pswitch_29
    aget v12, v6, v8

    .line 899
    .line 900
    and-int/2addr v9, v10

    .line 901
    int-to-long v13, v9

    .line 902
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 903
    .line 904
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 905
    .line 906
    .line 907
    move-result-object v9

    .line 908
    check-cast v9, Ljava/util/List;

    .line 909
    .line 910
    invoke-virtual {v0, v8}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 911
    .line 912
    .line 913
    move-result-object v13

    .line 914
    invoke-static {v12, v9, v2, v13}, Lcom/google/protobuf/B0;->M(ILjava/util/List;Lcom/google/protobuf/U0;Lcom/google/protobuf/A0;)V

    .line 915
    .line 916
    .line 917
    goto/16 :goto_4

    .line 918
    .line 919
    :pswitch_2a
    aget v12, v6, v8

    .line 920
    .line 921
    and-int/2addr v9, v10

    .line 922
    int-to-long v13, v9

    .line 923
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 924
    .line 925
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 926
    .line 927
    .line 928
    move-result-object v9

    .line 929
    check-cast v9, Ljava/util/List;

    .line 930
    .line 931
    invoke-static {v12, v9, v2}, Lcom/google/protobuf/B0;->R(ILjava/util/List;Lcom/google/protobuf/U0;)V

    .line 932
    .line 933
    .line 934
    goto/16 :goto_4

    .line 935
    .line 936
    :pswitch_2b
    aget v12, v6, v8

    .line 937
    .line 938
    and-int/2addr v9, v10

    .line 939
    int-to-long v13, v9

    .line 940
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 941
    .line 942
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 943
    .line 944
    .line 945
    move-result-object v9

    .line 946
    check-cast v9, Ljava/util/List;

    .line 947
    .line 948
    const/4 v15, 0x0

    .line 949
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->C(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 950
    .line 951
    .line 952
    goto/16 :goto_4

    .line 953
    .line 954
    :pswitch_2c
    const/4 v15, 0x0

    .line 955
    aget v12, v6, v8

    .line 956
    .line 957
    and-int/2addr v9, v10

    .line 958
    int-to-long v13, v9

    .line 959
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 960
    .line 961
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 962
    .line 963
    .line 964
    move-result-object v9

    .line 965
    check-cast v9, Ljava/util/List;

    .line 966
    .line 967
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->G(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 968
    .line 969
    .line 970
    goto/16 :goto_4

    .line 971
    .line 972
    :pswitch_2d
    const/4 v15, 0x0

    .line 973
    aget v12, v6, v8

    .line 974
    .line 975
    and-int/2addr v9, v10

    .line 976
    int-to-long v13, v9

    .line 977
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 978
    .line 979
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 980
    .line 981
    .line 982
    move-result-object v9

    .line 983
    check-cast v9, Ljava/util/List;

    .line 984
    .line 985
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->H(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 986
    .line 987
    .line 988
    goto/16 :goto_4

    .line 989
    .line 990
    :pswitch_2e
    const/4 v15, 0x0

    .line 991
    aget v12, v6, v8

    .line 992
    .line 993
    and-int/2addr v9, v10

    .line 994
    int-to-long v13, v9

    .line 995
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 996
    .line 997
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 998
    .line 999
    .line 1000
    move-result-object v9

    .line 1001
    check-cast v9, Ljava/util/List;

    .line 1002
    .line 1003
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->K(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 1004
    .line 1005
    .line 1006
    goto/16 :goto_4

    .line 1007
    .line 1008
    :pswitch_2f
    const/4 v15, 0x0

    .line 1009
    aget v12, v6, v8

    .line 1010
    .line 1011
    and-int/2addr v9, v10

    .line 1012
    int-to-long v13, v9

    .line 1013
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1014
    .line 1015
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v9

    .line 1019
    check-cast v9, Ljava/util/List;

    .line 1020
    .line 1021
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->T(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 1022
    .line 1023
    .line 1024
    goto/16 :goto_4

    .line 1025
    .line 1026
    :pswitch_30
    const/4 v15, 0x0

    .line 1027
    aget v12, v6, v8

    .line 1028
    .line 1029
    and-int/2addr v9, v10

    .line 1030
    int-to-long v13, v9

    .line 1031
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1032
    .line 1033
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1034
    .line 1035
    .line 1036
    move-result-object v9

    .line 1037
    check-cast v9, Ljava/util/List;

    .line 1038
    .line 1039
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->L(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 1040
    .line 1041
    .line 1042
    goto/16 :goto_4

    .line 1043
    .line 1044
    :pswitch_31
    const/4 v15, 0x0

    .line 1045
    aget v12, v6, v8

    .line 1046
    .line 1047
    and-int/2addr v9, v10

    .line 1048
    int-to-long v13, v9

    .line 1049
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1050
    .line 1051
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v9

    .line 1055
    check-cast v9, Ljava/util/List;

    .line 1056
    .line 1057
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->I(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 1058
    .line 1059
    .line 1060
    goto/16 :goto_4

    .line 1061
    .line 1062
    :pswitch_32
    const/4 v15, 0x0

    .line 1063
    aget v12, v6, v8

    .line 1064
    .line 1065
    and-int/2addr v9, v10

    .line 1066
    int-to-long v13, v9

    .line 1067
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1068
    .line 1069
    invoke-virtual {v9, v13, v14, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v9

    .line 1073
    check-cast v9, Ljava/util/List;

    .line 1074
    .line 1075
    invoke-static {v12, v9, v2, v15}, Lcom/google/protobuf/B0;->E(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 1076
    .line 1077
    .line 1078
    goto/16 :goto_4

    .line 1079
    .line 1080
    :pswitch_33
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1081
    .line 1082
    .line 1083
    move-result v12

    .line 1084
    if-eqz v12, :cond_6

    .line 1085
    .line 1086
    and-int/2addr v9, v10

    .line 1087
    int-to-long v12, v9

    .line 1088
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1089
    .line 1090
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v9

    .line 1094
    invoke-virtual {v0, v8}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v12

    .line 1098
    invoke-virtual {v3, v14, v9, v12}, Lcom/google/protobuf/l;->j(ILjava/lang/Object;Lcom/google/protobuf/A0;)V

    .line 1099
    .line 1100
    .line 1101
    goto/16 :goto_4

    .line 1102
    .line 1103
    :pswitch_34
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1104
    .line 1105
    .line 1106
    move-result v12

    .line 1107
    if-eqz v12, :cond_6

    .line 1108
    .line 1109
    and-int/2addr v9, v10

    .line 1110
    int-to-long v12, v9

    .line 1111
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1112
    .line 1113
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 1114
    .line 1115
    .line 1116
    move-result-wide v12

    .line 1117
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->s(IJ)V

    .line 1118
    .line 1119
    .line 1120
    goto/16 :goto_4

    .line 1121
    .line 1122
    :pswitch_35
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1123
    .line 1124
    .line 1125
    move-result v12

    .line 1126
    if-eqz v12, :cond_6

    .line 1127
    .line 1128
    and-int/2addr v9, v10

    .line 1129
    int-to-long v12, v9

    .line 1130
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1131
    .line 1132
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 1133
    .line 1134
    .line 1135
    move-result v9

    .line 1136
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->r(II)V

    .line 1137
    .line 1138
    .line 1139
    goto/16 :goto_4

    .line 1140
    .line 1141
    :pswitch_36
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1142
    .line 1143
    .line 1144
    move-result v12

    .line 1145
    if-eqz v12, :cond_6

    .line 1146
    .line 1147
    and-int/2addr v9, v10

    .line 1148
    int-to-long v12, v9

    .line 1149
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1150
    .line 1151
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 1152
    .line 1153
    .line 1154
    move-result-wide v12

    .line 1155
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->q(IJ)V

    .line 1156
    .line 1157
    .line 1158
    goto/16 :goto_4

    .line 1159
    .line 1160
    :pswitch_37
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1161
    .line 1162
    .line 1163
    move-result v12

    .line 1164
    if-eqz v12, :cond_6

    .line 1165
    .line 1166
    and-int/2addr v9, v10

    .line 1167
    int-to-long v12, v9

    .line 1168
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1169
    .line 1170
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 1171
    .line 1172
    .line 1173
    move-result v9

    .line 1174
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->p(II)V

    .line 1175
    .line 1176
    .line 1177
    goto/16 :goto_4

    .line 1178
    .line 1179
    :pswitch_38
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1180
    .line 1181
    .line 1182
    move-result v12

    .line 1183
    if-eqz v12, :cond_6

    .line 1184
    .line 1185
    and-int/2addr v9, v10

    .line 1186
    int-to-long v12, v9

    .line 1187
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1188
    .line 1189
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 1190
    .line 1191
    .line 1192
    move-result v9

    .line 1193
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->d(II)V

    .line 1194
    .line 1195
    .line 1196
    goto/16 :goto_4

    .line 1197
    .line 1198
    :pswitch_39
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1199
    .line 1200
    .line 1201
    move-result v12

    .line 1202
    if-eqz v12, :cond_6

    .line 1203
    .line 1204
    and-int/2addr v9, v10

    .line 1205
    int-to-long v12, v9

    .line 1206
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1207
    .line 1208
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 1209
    .line 1210
    .line 1211
    move-result v9

    .line 1212
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->t(II)V

    .line 1213
    .line 1214
    .line 1215
    goto/16 :goto_4

    .line 1216
    .line 1217
    :pswitch_3a
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1218
    .line 1219
    .line 1220
    move-result v12

    .line 1221
    if-eqz v12, :cond_6

    .line 1222
    .line 1223
    and-int/2addr v9, v10

    .line 1224
    int-to-long v12, v9

    .line 1225
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1226
    .line 1227
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v9

    .line 1231
    check-cast v9, Lcom/google/protobuf/h;

    .line 1232
    .line 1233
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->b(ILcom/google/protobuf/h;)V

    .line 1234
    .line 1235
    .line 1236
    goto/16 :goto_4

    .line 1237
    .line 1238
    :pswitch_3b
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1239
    .line 1240
    .line 1241
    move-result v12

    .line 1242
    if-eqz v12, :cond_6

    .line 1243
    .line 1244
    and-int/2addr v9, v10

    .line 1245
    int-to-long v12, v9

    .line 1246
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1247
    .line 1248
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v9

    .line 1252
    invoke-virtual {v0, v8}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1253
    .line 1254
    .line 1255
    move-result-object v12

    .line 1256
    invoke-virtual {v3, v14, v9, v12}, Lcom/google/protobuf/l;->n(ILjava/lang/Object;Lcom/google/protobuf/A0;)V

    .line 1257
    .line 1258
    .line 1259
    goto/16 :goto_4

    .line 1260
    .line 1261
    :pswitch_3c
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1262
    .line 1263
    .line 1264
    move-result v12

    .line 1265
    if-eqz v12, :cond_6

    .line 1266
    .line 1267
    and-int/2addr v9, v10

    .line 1268
    int-to-long v12, v9

    .line 1269
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1270
    .line 1271
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1272
    .line 1273
    .line 1274
    move-result-object v9

    .line 1275
    invoke-static {v14, v9, v2}, Lcom/google/protobuf/l0;->S(ILjava/lang/Object;Lcom/google/protobuf/U0;)V

    .line 1276
    .line 1277
    .line 1278
    goto/16 :goto_4

    .line 1279
    .line 1280
    :pswitch_3d
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1281
    .line 1282
    .line 1283
    move-result v12

    .line 1284
    if-eqz v12, :cond_6

    .line 1285
    .line 1286
    and-int/2addr v9, v10

    .line 1287
    int-to-long v12, v9

    .line 1288
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1289
    .line 1290
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->d(JLjava/lang/Object;)Z

    .line 1291
    .line 1292
    .line 1293
    move-result v9

    .line 1294
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->a(IZ)V

    .line 1295
    .line 1296
    .line 1297
    goto/16 :goto_4

    .line 1298
    .line 1299
    :pswitch_3e
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1300
    .line 1301
    .line 1302
    move-result v12

    .line 1303
    if-eqz v12, :cond_6

    .line 1304
    .line 1305
    and-int/2addr v9, v10

    .line 1306
    int-to-long v12, v9

    .line 1307
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1308
    .line 1309
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 1310
    .line 1311
    .line 1312
    move-result v9

    .line 1313
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->e(II)V

    .line 1314
    .line 1315
    .line 1316
    goto :goto_4

    .line 1317
    :pswitch_3f
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1318
    .line 1319
    .line 1320
    move-result v12

    .line 1321
    if-eqz v12, :cond_6

    .line 1322
    .line 1323
    and-int/2addr v9, v10

    .line 1324
    int-to-long v12, v9

    .line 1325
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1326
    .line 1327
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 1328
    .line 1329
    .line 1330
    move-result-wide v12

    .line 1331
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->g(IJ)V

    .line 1332
    .line 1333
    .line 1334
    goto :goto_4

    .line 1335
    :pswitch_40
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1336
    .line 1337
    .line 1338
    move-result v12

    .line 1339
    if-eqz v12, :cond_6

    .line 1340
    .line 1341
    and-int/2addr v9, v10

    .line 1342
    int-to-long v12, v9

    .line 1343
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1344
    .line 1345
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 1346
    .line 1347
    .line 1348
    move-result v9

    .line 1349
    invoke-virtual {v3, v14, v9}, Lcom/google/protobuf/l;->k(II)V

    .line 1350
    .line 1351
    .line 1352
    goto :goto_4

    .line 1353
    :pswitch_41
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1354
    .line 1355
    .line 1356
    move-result v12

    .line 1357
    if-eqz v12, :cond_6

    .line 1358
    .line 1359
    and-int/2addr v9, v10

    .line 1360
    int-to-long v12, v9

    .line 1361
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1362
    .line 1363
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 1364
    .line 1365
    .line 1366
    move-result-wide v12

    .line 1367
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->u(IJ)V

    .line 1368
    .line 1369
    .line 1370
    goto :goto_4

    .line 1371
    :pswitch_42
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1372
    .line 1373
    .line 1374
    move-result v12

    .line 1375
    if-eqz v12, :cond_6

    .line 1376
    .line 1377
    and-int/2addr v9, v10

    .line 1378
    int-to-long v12, v9

    .line 1379
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1380
    .line 1381
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 1382
    .line 1383
    .line 1384
    move-result-wide v12

    .line 1385
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->l(IJ)V

    .line 1386
    .line 1387
    .line 1388
    goto :goto_4

    .line 1389
    :pswitch_43
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1390
    .line 1391
    .line 1392
    move-result v12

    .line 1393
    if-eqz v12, :cond_6

    .line 1394
    .line 1395
    and-int/2addr v9, v10

    .line 1396
    int-to-long v12, v9

    .line 1397
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1398
    .line 1399
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->h(JLjava/lang/Object;)F

    .line 1400
    .line 1401
    .line 1402
    move-result v9

    .line 1403
    invoke-virtual {v3, v9, v14}, Lcom/google/protobuf/l;->i(FI)V

    .line 1404
    .line 1405
    .line 1406
    goto :goto_4

    .line 1407
    :pswitch_44
    invoke-virtual {v0, v8, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1408
    .line 1409
    .line 1410
    move-result v12

    .line 1411
    if-eqz v12, :cond_6

    .line 1412
    .line 1413
    and-int/2addr v9, v10

    .line 1414
    int-to-long v12, v9

    .line 1415
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1416
    .line 1417
    invoke-virtual {v9, v12, v13, v1}, Lcom/google/protobuf/R0$e;->g(JLjava/lang/Object;)D

    .line 1418
    .line 1419
    .line 1420
    move-result-wide v12

    .line 1421
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->c(ID)V

    .line 1422
    .line 1423
    .line 1424
    :cond_6
    :goto_4
    add-int/lit8 v8, v8, -0x3

    .line 1425
    .line 1426
    goto/16 :goto_2

    .line 1427
    .line 1428
    :cond_7
    :goto_5
    if-eqz v4, :cond_9

    .line 1429
    .line 1430
    invoke-virtual {v7, v2, v4}, Lcom/google/protobuf/y;->j(Lcom/google/protobuf/U0;Ljava/util/Map$Entry;)V

    .line 1431
    .line 1432
    .line 1433
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1434
    .line 1435
    .line 1436
    move-result v0

    .line 1437
    if-eqz v0, :cond_8

    .line 1438
    .line 1439
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v0

    .line 1443
    check-cast v0, Ljava/util/Map$Entry;

    .line 1444
    .line 1445
    move-object v4, v0

    .line 1446
    goto :goto_5

    .line 1447
    :cond_8
    const/4 v4, 0x0

    .line 1448
    goto :goto_5

    .line 1449
    :cond_9
    return-void

    .line 1450
    :cond_a
    iget-boolean v4, v0, Lcom/google/protobuf/l0;->h:Z

    .line 1451
    .line 1452
    if-eqz v4, :cond_14

    .line 1453
    .line 1454
    if-eqz v8, :cond_b

    .line 1455
    .line 1456
    invoke-virtual {v7, v1}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v4

    .line 1460
    iget-object v5, v4, Lcom/google/protobuf/D;->a:Lcom/google/protobuf/E0;

    .line 1461
    .line 1462
    invoke-virtual {v5}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 1463
    .line 1464
    .line 1465
    move-result v5

    .line 1466
    if-nez v5, :cond_b

    .line 1467
    .line 1468
    invoke-virtual {v4}, Lcom/google/protobuf/D;->p()Ljava/util/Iterator;

    .line 1469
    .line 1470
    .line 1471
    move-result-object v4

    .line 1472
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1473
    .line 1474
    .line 1475
    move-result-object v5

    .line 1476
    check-cast v5, Ljava/util/Map$Entry;

    .line 1477
    .line 1478
    goto :goto_6

    .line 1479
    :cond_b
    const/4 v4, 0x0

    .line 1480
    const/4 v5, 0x0

    .line 1481
    :goto_6
    array-length v8, v6

    .line 1482
    const/4 v12, 0x0

    .line 1483
    :goto_7
    if-ge v12, v8, :cond_11

    .line 1484
    .line 1485
    invoke-virtual {v0, v12}, Lcom/google/protobuf/l0;->P(I)I

    .line 1486
    .line 1487
    .line 1488
    move-result v13

    .line 1489
    aget v14, v6, v12

    .line 1490
    .line 1491
    :goto_8
    move/from16 v16, v10

    .line 1492
    .line 1493
    if-eqz v5, :cond_d

    .line 1494
    .line 1495
    invoke-virtual {v7, v5}, Lcom/google/protobuf/y;->a(Ljava/util/Map$Entry;)I

    .line 1496
    .line 1497
    .line 1498
    move-result v10

    .line 1499
    if-gt v10, v14, :cond_d

    .line 1500
    .line 1501
    invoke-virtual {v7, v2, v5}, Lcom/google/protobuf/y;->j(Lcom/google/protobuf/U0;Ljava/util/Map$Entry;)V

    .line 1502
    .line 1503
    .line 1504
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1505
    .line 1506
    .line 1507
    move-result v5

    .line 1508
    if-eqz v5, :cond_c

    .line 1509
    .line 1510
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1511
    .line 1512
    .line 1513
    move-result-object v5

    .line 1514
    check-cast v5, Ljava/util/Map$Entry;

    .line 1515
    .line 1516
    goto :goto_9

    .line 1517
    :cond_c
    const/4 v5, 0x0

    .line 1518
    :goto_9
    move/from16 v10, v16

    .line 1519
    .line 1520
    goto :goto_8

    .line 1521
    :cond_d
    invoke-static {v13}, Lcom/google/protobuf/l0;->O(I)I

    .line 1522
    .line 1523
    .line 1524
    move-result v10

    .line 1525
    packed-switch v10, :pswitch_data_1

    .line 1526
    .line 1527
    .line 1528
    move/from16 v17, v11

    .line 1529
    .line 1530
    move v11, v12

    .line 1531
    :goto_a
    const/4 v15, 0x0

    .line 1532
    goto/16 :goto_e

    .line 1533
    .line 1534
    :pswitch_45
    invoke-virtual {v0, v14, v12, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1535
    .line 1536
    .line 1537
    move-result v10

    .line 1538
    if-eqz v10, :cond_f

    .line 1539
    .line 1540
    and-int v10, v13, v16

    .line 1541
    .line 1542
    move/from16 v18, v12

    .line 1543
    .line 1544
    int-to-long v11, v10

    .line 1545
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1546
    .line 1547
    invoke-virtual {v10, v11, v12, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1548
    .line 1549
    .line 1550
    move-result-object v10

    .line 1551
    move/from16 v11, v18

    .line 1552
    .line 1553
    invoke-virtual {v0, v11}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1554
    .line 1555
    .line 1556
    move-result-object v12

    .line 1557
    invoke-virtual {v3, v14, v10, v12}, Lcom/google/protobuf/l;->j(ILjava/lang/Object;Lcom/google/protobuf/A0;)V

    .line 1558
    .line 1559
    .line 1560
    :cond_e
    :goto_b
    const/4 v15, 0x0

    .line 1561
    :goto_c
    const/16 v17, 0x1

    .line 1562
    .line 1563
    goto/16 :goto_e

    .line 1564
    .line 1565
    :cond_f
    move v11, v12

    .line 1566
    goto :goto_b

    .line 1567
    :pswitch_46
    move v11, v12

    .line 1568
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1569
    .line 1570
    .line 1571
    move-result v10

    .line 1572
    if-eqz v10, :cond_e

    .line 1573
    .line 1574
    and-int v10, v13, v16

    .line 1575
    .line 1576
    int-to-long v12, v10

    .line 1577
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 1578
    .line 1579
    .line 1580
    move-result-wide v12

    .line 1581
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->s(IJ)V

    .line 1582
    .line 1583
    .line 1584
    goto :goto_b

    .line 1585
    :pswitch_47
    move v11, v12

    .line 1586
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1587
    .line 1588
    .line 1589
    move-result v10

    .line 1590
    if-eqz v10, :cond_e

    .line 1591
    .line 1592
    and-int v10, v13, v16

    .line 1593
    .line 1594
    int-to-long v12, v10

    .line 1595
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 1596
    .line 1597
    .line 1598
    move-result v10

    .line 1599
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->r(II)V

    .line 1600
    .line 1601
    .line 1602
    goto :goto_b

    .line 1603
    :pswitch_48
    move v11, v12

    .line 1604
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1605
    .line 1606
    .line 1607
    move-result v10

    .line 1608
    if-eqz v10, :cond_e

    .line 1609
    .line 1610
    and-int v10, v13, v16

    .line 1611
    .line 1612
    int-to-long v12, v10

    .line 1613
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 1614
    .line 1615
    .line 1616
    move-result-wide v12

    .line 1617
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->q(IJ)V

    .line 1618
    .line 1619
    .line 1620
    goto :goto_b

    .line 1621
    :pswitch_49
    move v11, v12

    .line 1622
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1623
    .line 1624
    .line 1625
    move-result v10

    .line 1626
    if-eqz v10, :cond_e

    .line 1627
    .line 1628
    and-int v10, v13, v16

    .line 1629
    .line 1630
    int-to-long v12, v10

    .line 1631
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 1632
    .line 1633
    .line 1634
    move-result v10

    .line 1635
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->p(II)V

    .line 1636
    .line 1637
    .line 1638
    goto :goto_b

    .line 1639
    :pswitch_4a
    move v11, v12

    .line 1640
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1641
    .line 1642
    .line 1643
    move-result v10

    .line 1644
    if-eqz v10, :cond_e

    .line 1645
    .line 1646
    and-int v10, v13, v16

    .line 1647
    .line 1648
    int-to-long v12, v10

    .line 1649
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 1650
    .line 1651
    .line 1652
    move-result v10

    .line 1653
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->d(II)V

    .line 1654
    .line 1655
    .line 1656
    goto :goto_b

    .line 1657
    :pswitch_4b
    move v11, v12

    .line 1658
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1659
    .line 1660
    .line 1661
    move-result v10

    .line 1662
    if-eqz v10, :cond_e

    .line 1663
    .line 1664
    and-int v10, v13, v16

    .line 1665
    .line 1666
    int-to-long v12, v10

    .line 1667
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 1668
    .line 1669
    .line 1670
    move-result v10

    .line 1671
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->t(II)V

    .line 1672
    .line 1673
    .line 1674
    goto :goto_b

    .line 1675
    :pswitch_4c
    move v11, v12

    .line 1676
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1677
    .line 1678
    .line 1679
    move-result v10

    .line 1680
    if-eqz v10, :cond_e

    .line 1681
    .line 1682
    and-int v10, v13, v16

    .line 1683
    .line 1684
    int-to-long v12, v10

    .line 1685
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1686
    .line 1687
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1688
    .line 1689
    .line 1690
    move-result-object v10

    .line 1691
    check-cast v10, Lcom/google/protobuf/h;

    .line 1692
    .line 1693
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->b(ILcom/google/protobuf/h;)V

    .line 1694
    .line 1695
    .line 1696
    goto/16 :goto_b

    .line 1697
    .line 1698
    :pswitch_4d
    move v11, v12

    .line 1699
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1700
    .line 1701
    .line 1702
    move-result v10

    .line 1703
    if-eqz v10, :cond_e

    .line 1704
    .line 1705
    and-int v10, v13, v16

    .line 1706
    .line 1707
    int-to-long v12, v10

    .line 1708
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1709
    .line 1710
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1711
    .line 1712
    .line 1713
    move-result-object v10

    .line 1714
    invoke-virtual {v0, v11}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1715
    .line 1716
    .line 1717
    move-result-object v12

    .line 1718
    invoke-virtual {v3, v14, v10, v12}, Lcom/google/protobuf/l;->n(ILjava/lang/Object;Lcom/google/protobuf/A0;)V

    .line 1719
    .line 1720
    .line 1721
    goto/16 :goto_b

    .line 1722
    .line 1723
    :pswitch_4e
    move v11, v12

    .line 1724
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1725
    .line 1726
    .line 1727
    move-result v10

    .line 1728
    if-eqz v10, :cond_e

    .line 1729
    .line 1730
    and-int v10, v13, v16

    .line 1731
    .line 1732
    int-to-long v12, v10

    .line 1733
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1734
    .line 1735
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1736
    .line 1737
    .line 1738
    move-result-object v10

    .line 1739
    invoke-static {v14, v10, v2}, Lcom/google/protobuf/l0;->S(ILjava/lang/Object;Lcom/google/protobuf/U0;)V

    .line 1740
    .line 1741
    .line 1742
    goto/16 :goto_b

    .line 1743
    .line 1744
    :pswitch_4f
    move v11, v12

    .line 1745
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1746
    .line 1747
    .line 1748
    move-result v10

    .line 1749
    if-eqz v10, :cond_e

    .line 1750
    .line 1751
    and-int v10, v13, v16

    .line 1752
    .line 1753
    int-to-long v12, v10

    .line 1754
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1755
    .line 1756
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1757
    .line 1758
    .line 1759
    move-result-object v10

    .line 1760
    check-cast v10, Ljava/lang/Boolean;

    .line 1761
    .line 1762
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1763
    .line 1764
    .line 1765
    move-result v10

    .line 1766
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->a(IZ)V

    .line 1767
    .line 1768
    .line 1769
    goto/16 :goto_b

    .line 1770
    .line 1771
    :pswitch_50
    move v11, v12

    .line 1772
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1773
    .line 1774
    .line 1775
    move-result v10

    .line 1776
    if-eqz v10, :cond_e

    .line 1777
    .line 1778
    and-int v10, v13, v16

    .line 1779
    .line 1780
    int-to-long v12, v10

    .line 1781
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 1782
    .line 1783
    .line 1784
    move-result v10

    .line 1785
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->e(II)V

    .line 1786
    .line 1787
    .line 1788
    goto/16 :goto_b

    .line 1789
    .line 1790
    :pswitch_51
    move v11, v12

    .line 1791
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1792
    .line 1793
    .line 1794
    move-result v10

    .line 1795
    if-eqz v10, :cond_e

    .line 1796
    .line 1797
    and-int v10, v13, v16

    .line 1798
    .line 1799
    int-to-long v12, v10

    .line 1800
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 1801
    .line 1802
    .line 1803
    move-result-wide v12

    .line 1804
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->g(IJ)V

    .line 1805
    .line 1806
    .line 1807
    goto/16 :goto_b

    .line 1808
    .line 1809
    :pswitch_52
    move v11, v12

    .line 1810
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1811
    .line 1812
    .line 1813
    move-result v10

    .line 1814
    if-eqz v10, :cond_e

    .line 1815
    .line 1816
    and-int v10, v13, v16

    .line 1817
    .line 1818
    int-to-long v12, v10

    .line 1819
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 1820
    .line 1821
    .line 1822
    move-result v10

    .line 1823
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->k(II)V

    .line 1824
    .line 1825
    .line 1826
    goto/16 :goto_b

    .line 1827
    .line 1828
    :pswitch_53
    move v11, v12

    .line 1829
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1830
    .line 1831
    .line 1832
    move-result v10

    .line 1833
    if-eqz v10, :cond_e

    .line 1834
    .line 1835
    and-int v10, v13, v16

    .line 1836
    .line 1837
    int-to-long v12, v10

    .line 1838
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 1839
    .line 1840
    .line 1841
    move-result-wide v12

    .line 1842
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->u(IJ)V

    .line 1843
    .line 1844
    .line 1845
    goto/16 :goto_b

    .line 1846
    .line 1847
    :pswitch_54
    move v11, v12

    .line 1848
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1849
    .line 1850
    .line 1851
    move-result v10

    .line 1852
    if-eqz v10, :cond_e

    .line 1853
    .line 1854
    and-int v10, v13, v16

    .line 1855
    .line 1856
    int-to-long v12, v10

    .line 1857
    invoke-static {v12, v13, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 1858
    .line 1859
    .line 1860
    move-result-wide v12

    .line 1861
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->l(IJ)V

    .line 1862
    .line 1863
    .line 1864
    goto/16 :goto_b

    .line 1865
    .line 1866
    :pswitch_55
    move v11, v12

    .line 1867
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1868
    .line 1869
    .line 1870
    move-result v10

    .line 1871
    if-eqz v10, :cond_e

    .line 1872
    .line 1873
    and-int v10, v13, v16

    .line 1874
    .line 1875
    int-to-long v12, v10

    .line 1876
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1877
    .line 1878
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1879
    .line 1880
    .line 1881
    move-result-object v10

    .line 1882
    check-cast v10, Ljava/lang/Float;

    .line 1883
    .line 1884
    invoke-virtual {v10}, Ljava/lang/Float;->floatValue()F

    .line 1885
    .line 1886
    .line 1887
    move-result v10

    .line 1888
    invoke-virtual {v3, v10, v14}, Lcom/google/protobuf/l;->i(FI)V

    .line 1889
    .line 1890
    .line 1891
    goto/16 :goto_b

    .line 1892
    .line 1893
    :pswitch_56
    move v11, v12

    .line 1894
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 1895
    .line 1896
    .line 1897
    move-result v10

    .line 1898
    if-eqz v10, :cond_e

    .line 1899
    .line 1900
    and-int v10, v13, v16

    .line 1901
    .line 1902
    int-to-long v12, v10

    .line 1903
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1904
    .line 1905
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1906
    .line 1907
    .line 1908
    move-result-object v10

    .line 1909
    check-cast v10, Ljava/lang/Double;

    .line 1910
    .line 1911
    invoke-virtual {v10}, Ljava/lang/Double;->doubleValue()D

    .line 1912
    .line 1913
    .line 1914
    move-result-wide v12

    .line 1915
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->c(ID)V

    .line 1916
    .line 1917
    .line 1918
    goto/16 :goto_b

    .line 1919
    .line 1920
    :pswitch_57
    move v11, v12

    .line 1921
    and-int v10, v13, v16

    .line 1922
    .line 1923
    int-to-long v12, v10

    .line 1924
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1925
    .line 1926
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1927
    .line 1928
    .line 1929
    move-result-object v10

    .line 1930
    invoke-virtual {v0, v2, v14, v10, v11}, Lcom/google/protobuf/l0;->R(Lcom/google/protobuf/U0;ILjava/lang/Object;I)V

    .line 1931
    .line 1932
    .line 1933
    goto/16 :goto_b

    .line 1934
    .line 1935
    :pswitch_58
    move v11, v12

    .line 1936
    aget v10, v6, v11

    .line 1937
    .line 1938
    and-int v12, v13, v16

    .line 1939
    .line 1940
    int-to-long v12, v12

    .line 1941
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1942
    .line 1943
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1944
    .line 1945
    .line 1946
    move-result-object v12

    .line 1947
    check-cast v12, Ljava/util/List;

    .line 1948
    .line 1949
    invoke-virtual {v0, v11}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1950
    .line 1951
    .line 1952
    move-result-object v13

    .line 1953
    invoke-static {v10, v12, v2, v13}, Lcom/google/protobuf/B0;->J(ILjava/util/List;Lcom/google/protobuf/U0;Lcom/google/protobuf/A0;)V

    .line 1954
    .line 1955
    .line 1956
    goto/16 :goto_b

    .line 1957
    .line 1958
    :pswitch_59
    move v11, v12

    .line 1959
    aget v10, v6, v11

    .line 1960
    .line 1961
    and-int v12, v13, v16

    .line 1962
    .line 1963
    int-to-long v12, v12

    .line 1964
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1965
    .line 1966
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1967
    .line 1968
    .line 1969
    move-result-object v12

    .line 1970
    check-cast v12, Ljava/util/List;

    .line 1971
    .line 1972
    const/4 v14, 0x1

    .line 1973
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->Q(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 1974
    .line 1975
    .line 1976
    :goto_d
    move/from16 v17, v14

    .line 1977
    .line 1978
    goto/16 :goto_a

    .line 1979
    .line 1980
    :pswitch_5a
    move v14, v11

    .line 1981
    move v11, v12

    .line 1982
    aget v10, v6, v11

    .line 1983
    .line 1984
    and-int v12, v13, v16

    .line 1985
    .line 1986
    int-to-long v12, v12

    .line 1987
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1988
    .line 1989
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1990
    .line 1991
    .line 1992
    move-result-object v12

    .line 1993
    check-cast v12, Ljava/util/List;

    .line 1994
    .line 1995
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->P(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 1996
    .line 1997
    .line 1998
    goto :goto_d

    .line 1999
    :pswitch_5b
    move v14, v11

    .line 2000
    move v11, v12

    .line 2001
    aget v10, v6, v11

    .line 2002
    .line 2003
    and-int v12, v13, v16

    .line 2004
    .line 2005
    int-to-long v12, v12

    .line 2006
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2007
    .line 2008
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2009
    .line 2010
    .line 2011
    move-result-object v12

    .line 2012
    check-cast v12, Ljava/util/List;

    .line 2013
    .line 2014
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->O(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2015
    .line 2016
    .line 2017
    goto :goto_d

    .line 2018
    :pswitch_5c
    move v14, v11

    .line 2019
    move v11, v12

    .line 2020
    aget v10, v6, v11

    .line 2021
    .line 2022
    and-int v12, v13, v16

    .line 2023
    .line 2024
    int-to-long v12, v12

    .line 2025
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2026
    .line 2027
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2028
    .line 2029
    .line 2030
    move-result-object v12

    .line 2031
    check-cast v12, Ljava/util/List;

    .line 2032
    .line 2033
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->N(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2034
    .line 2035
    .line 2036
    goto :goto_d

    .line 2037
    :pswitch_5d
    move v14, v11

    .line 2038
    move v11, v12

    .line 2039
    aget v10, v6, v11

    .line 2040
    .line 2041
    and-int v12, v13, v16

    .line 2042
    .line 2043
    int-to-long v12, v12

    .line 2044
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2045
    .line 2046
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2047
    .line 2048
    .line 2049
    move-result-object v12

    .line 2050
    check-cast v12, Ljava/util/List;

    .line 2051
    .line 2052
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->F(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2053
    .line 2054
    .line 2055
    goto :goto_d

    .line 2056
    :pswitch_5e
    move v14, v11

    .line 2057
    move v11, v12

    .line 2058
    aget v10, v6, v11

    .line 2059
    .line 2060
    and-int v12, v13, v16

    .line 2061
    .line 2062
    int-to-long v12, v12

    .line 2063
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2064
    .line 2065
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2066
    .line 2067
    .line 2068
    move-result-object v12

    .line 2069
    check-cast v12, Ljava/util/List;

    .line 2070
    .line 2071
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->S(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2072
    .line 2073
    .line 2074
    goto :goto_d

    .line 2075
    :pswitch_5f
    move v14, v11

    .line 2076
    move v11, v12

    .line 2077
    aget v10, v6, v11

    .line 2078
    .line 2079
    and-int v12, v13, v16

    .line 2080
    .line 2081
    int-to-long v12, v12

    .line 2082
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2083
    .line 2084
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2085
    .line 2086
    .line 2087
    move-result-object v12

    .line 2088
    check-cast v12, Ljava/util/List;

    .line 2089
    .line 2090
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->C(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2091
    .line 2092
    .line 2093
    goto :goto_d

    .line 2094
    :pswitch_60
    move v14, v11

    .line 2095
    move v11, v12

    .line 2096
    aget v10, v6, v11

    .line 2097
    .line 2098
    and-int v12, v13, v16

    .line 2099
    .line 2100
    int-to-long v12, v12

    .line 2101
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2102
    .line 2103
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2104
    .line 2105
    .line 2106
    move-result-object v12

    .line 2107
    check-cast v12, Ljava/util/List;

    .line 2108
    .line 2109
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->G(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2110
    .line 2111
    .line 2112
    goto/16 :goto_d

    .line 2113
    .line 2114
    :pswitch_61
    move v14, v11

    .line 2115
    move v11, v12

    .line 2116
    aget v10, v6, v11

    .line 2117
    .line 2118
    and-int v12, v13, v16

    .line 2119
    .line 2120
    int-to-long v12, v12

    .line 2121
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2122
    .line 2123
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2124
    .line 2125
    .line 2126
    move-result-object v12

    .line 2127
    check-cast v12, Ljava/util/List;

    .line 2128
    .line 2129
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->H(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2130
    .line 2131
    .line 2132
    goto/16 :goto_d

    .line 2133
    .line 2134
    :pswitch_62
    move v14, v11

    .line 2135
    move v11, v12

    .line 2136
    aget v10, v6, v11

    .line 2137
    .line 2138
    and-int v12, v13, v16

    .line 2139
    .line 2140
    int-to-long v12, v12

    .line 2141
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2142
    .line 2143
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2144
    .line 2145
    .line 2146
    move-result-object v12

    .line 2147
    check-cast v12, Ljava/util/List;

    .line 2148
    .line 2149
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->K(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2150
    .line 2151
    .line 2152
    goto/16 :goto_d

    .line 2153
    .line 2154
    :pswitch_63
    move v14, v11

    .line 2155
    move v11, v12

    .line 2156
    aget v10, v6, v11

    .line 2157
    .line 2158
    and-int v12, v13, v16

    .line 2159
    .line 2160
    int-to-long v12, v12

    .line 2161
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2162
    .line 2163
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2164
    .line 2165
    .line 2166
    move-result-object v12

    .line 2167
    check-cast v12, Ljava/util/List;

    .line 2168
    .line 2169
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->T(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2170
    .line 2171
    .line 2172
    goto/16 :goto_d

    .line 2173
    .line 2174
    :pswitch_64
    move v14, v11

    .line 2175
    move v11, v12

    .line 2176
    aget v10, v6, v11

    .line 2177
    .line 2178
    and-int v12, v13, v16

    .line 2179
    .line 2180
    int-to-long v12, v12

    .line 2181
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2182
    .line 2183
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2184
    .line 2185
    .line 2186
    move-result-object v12

    .line 2187
    check-cast v12, Ljava/util/List;

    .line 2188
    .line 2189
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->L(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2190
    .line 2191
    .line 2192
    goto/16 :goto_d

    .line 2193
    .line 2194
    :pswitch_65
    move v14, v11

    .line 2195
    move v11, v12

    .line 2196
    aget v10, v6, v11

    .line 2197
    .line 2198
    and-int v12, v13, v16

    .line 2199
    .line 2200
    int-to-long v12, v12

    .line 2201
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2202
    .line 2203
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2204
    .line 2205
    .line 2206
    move-result-object v12

    .line 2207
    check-cast v12, Ljava/util/List;

    .line 2208
    .line 2209
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->I(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2210
    .line 2211
    .line 2212
    goto/16 :goto_d

    .line 2213
    .line 2214
    :pswitch_66
    move v14, v11

    .line 2215
    move v11, v12

    .line 2216
    aget v10, v6, v11

    .line 2217
    .line 2218
    and-int v12, v13, v16

    .line 2219
    .line 2220
    int-to-long v12, v12

    .line 2221
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2222
    .line 2223
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2224
    .line 2225
    .line 2226
    move-result-object v12

    .line 2227
    check-cast v12, Ljava/util/List;

    .line 2228
    .line 2229
    invoke-static {v10, v12, v2, v14}, Lcom/google/protobuf/B0;->E(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2230
    .line 2231
    .line 2232
    goto/16 :goto_d

    .line 2233
    .line 2234
    :pswitch_67
    move v14, v11

    .line 2235
    move v11, v12

    .line 2236
    aget v10, v6, v11

    .line 2237
    .line 2238
    and-int v12, v13, v16

    .line 2239
    .line 2240
    int-to-long v12, v12

    .line 2241
    sget-object v15, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2242
    .line 2243
    invoke-virtual {v15, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2244
    .line 2245
    .line 2246
    move-result-object v12

    .line 2247
    check-cast v12, Ljava/util/List;

    .line 2248
    .line 2249
    const/4 v15, 0x0

    .line 2250
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->Q(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2251
    .line 2252
    .line 2253
    move/from16 v17, v14

    .line 2254
    .line 2255
    goto/16 :goto_e

    .line 2256
    .line 2257
    :pswitch_68
    move v14, v11

    .line 2258
    move v11, v12

    .line 2259
    const/4 v15, 0x0

    .line 2260
    aget v10, v6, v11

    .line 2261
    .line 2262
    and-int v12, v13, v16

    .line 2263
    .line 2264
    int-to-long v12, v12

    .line 2265
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2266
    .line 2267
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2268
    .line 2269
    .line 2270
    move-result-object v12

    .line 2271
    check-cast v12, Ljava/util/List;

    .line 2272
    .line 2273
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->P(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2274
    .line 2275
    .line 2276
    goto/16 :goto_c

    .line 2277
    .line 2278
    :pswitch_69
    move v11, v12

    .line 2279
    const/4 v15, 0x0

    .line 2280
    aget v10, v6, v11

    .line 2281
    .line 2282
    and-int v12, v13, v16

    .line 2283
    .line 2284
    int-to-long v12, v12

    .line 2285
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2286
    .line 2287
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2288
    .line 2289
    .line 2290
    move-result-object v12

    .line 2291
    check-cast v12, Ljava/util/List;

    .line 2292
    .line 2293
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->O(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2294
    .line 2295
    .line 2296
    goto/16 :goto_c

    .line 2297
    .line 2298
    :pswitch_6a
    move v11, v12

    .line 2299
    const/4 v15, 0x0

    .line 2300
    aget v10, v6, v11

    .line 2301
    .line 2302
    and-int v12, v13, v16

    .line 2303
    .line 2304
    int-to-long v12, v12

    .line 2305
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2306
    .line 2307
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2308
    .line 2309
    .line 2310
    move-result-object v12

    .line 2311
    check-cast v12, Ljava/util/List;

    .line 2312
    .line 2313
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->N(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2314
    .line 2315
    .line 2316
    goto/16 :goto_c

    .line 2317
    .line 2318
    :pswitch_6b
    move v11, v12

    .line 2319
    const/4 v15, 0x0

    .line 2320
    aget v10, v6, v11

    .line 2321
    .line 2322
    and-int v12, v13, v16

    .line 2323
    .line 2324
    int-to-long v12, v12

    .line 2325
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2326
    .line 2327
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2328
    .line 2329
    .line 2330
    move-result-object v12

    .line 2331
    check-cast v12, Ljava/util/List;

    .line 2332
    .line 2333
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->F(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2334
    .line 2335
    .line 2336
    goto/16 :goto_c

    .line 2337
    .line 2338
    :pswitch_6c
    move v11, v12

    .line 2339
    const/4 v15, 0x0

    .line 2340
    aget v10, v6, v11

    .line 2341
    .line 2342
    and-int v12, v13, v16

    .line 2343
    .line 2344
    int-to-long v12, v12

    .line 2345
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2346
    .line 2347
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2348
    .line 2349
    .line 2350
    move-result-object v12

    .line 2351
    check-cast v12, Ljava/util/List;

    .line 2352
    .line 2353
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->S(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2354
    .line 2355
    .line 2356
    goto/16 :goto_b

    .line 2357
    .line 2358
    :pswitch_6d
    move v11, v12

    .line 2359
    aget v10, v6, v11

    .line 2360
    .line 2361
    and-int v12, v13, v16

    .line 2362
    .line 2363
    int-to-long v12, v12

    .line 2364
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2365
    .line 2366
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2367
    .line 2368
    .line 2369
    move-result-object v12

    .line 2370
    check-cast v12, Ljava/util/List;

    .line 2371
    .line 2372
    invoke-static {v10, v12, v2}, Lcom/google/protobuf/B0;->D(ILjava/util/List;Lcom/google/protobuf/U0;)V

    .line 2373
    .line 2374
    .line 2375
    goto/16 :goto_b

    .line 2376
    .line 2377
    :pswitch_6e
    move v11, v12

    .line 2378
    aget v10, v6, v11

    .line 2379
    .line 2380
    and-int v12, v13, v16

    .line 2381
    .line 2382
    int-to-long v12, v12

    .line 2383
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2384
    .line 2385
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2386
    .line 2387
    .line 2388
    move-result-object v12

    .line 2389
    check-cast v12, Ljava/util/List;

    .line 2390
    .line 2391
    invoke-virtual {v0, v11}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 2392
    .line 2393
    .line 2394
    move-result-object v13

    .line 2395
    invoke-static {v10, v12, v2, v13}, Lcom/google/protobuf/B0;->M(ILjava/util/List;Lcom/google/protobuf/U0;Lcom/google/protobuf/A0;)V

    .line 2396
    .line 2397
    .line 2398
    goto/16 :goto_b

    .line 2399
    .line 2400
    :pswitch_6f
    move v11, v12

    .line 2401
    aget v10, v6, v11

    .line 2402
    .line 2403
    and-int v12, v13, v16

    .line 2404
    .line 2405
    int-to-long v12, v12

    .line 2406
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2407
    .line 2408
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2409
    .line 2410
    .line 2411
    move-result-object v12

    .line 2412
    check-cast v12, Ljava/util/List;

    .line 2413
    .line 2414
    invoke-static {v10, v12, v2}, Lcom/google/protobuf/B0;->R(ILjava/util/List;Lcom/google/protobuf/U0;)V

    .line 2415
    .line 2416
    .line 2417
    goto/16 :goto_b

    .line 2418
    .line 2419
    :pswitch_70
    move v11, v12

    .line 2420
    aget v10, v6, v11

    .line 2421
    .line 2422
    and-int v12, v13, v16

    .line 2423
    .line 2424
    int-to-long v12, v12

    .line 2425
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2426
    .line 2427
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2428
    .line 2429
    .line 2430
    move-result-object v12

    .line 2431
    check-cast v12, Ljava/util/List;

    .line 2432
    .line 2433
    const/4 v15, 0x0

    .line 2434
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->C(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2435
    .line 2436
    .line 2437
    goto/16 :goto_c

    .line 2438
    .line 2439
    :pswitch_71
    move v11, v12

    .line 2440
    const/4 v15, 0x0

    .line 2441
    aget v10, v6, v11

    .line 2442
    .line 2443
    and-int v12, v13, v16

    .line 2444
    .line 2445
    int-to-long v12, v12

    .line 2446
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2447
    .line 2448
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2449
    .line 2450
    .line 2451
    move-result-object v12

    .line 2452
    check-cast v12, Ljava/util/List;

    .line 2453
    .line 2454
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->G(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2455
    .line 2456
    .line 2457
    goto/16 :goto_c

    .line 2458
    .line 2459
    :pswitch_72
    move v11, v12

    .line 2460
    const/4 v15, 0x0

    .line 2461
    aget v10, v6, v11

    .line 2462
    .line 2463
    and-int v12, v13, v16

    .line 2464
    .line 2465
    int-to-long v12, v12

    .line 2466
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2467
    .line 2468
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2469
    .line 2470
    .line 2471
    move-result-object v12

    .line 2472
    check-cast v12, Ljava/util/List;

    .line 2473
    .line 2474
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->H(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2475
    .line 2476
    .line 2477
    goto/16 :goto_c

    .line 2478
    .line 2479
    :pswitch_73
    move v11, v12

    .line 2480
    const/4 v15, 0x0

    .line 2481
    aget v10, v6, v11

    .line 2482
    .line 2483
    and-int v12, v13, v16

    .line 2484
    .line 2485
    int-to-long v12, v12

    .line 2486
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2487
    .line 2488
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2489
    .line 2490
    .line 2491
    move-result-object v12

    .line 2492
    check-cast v12, Ljava/util/List;

    .line 2493
    .line 2494
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->K(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2495
    .line 2496
    .line 2497
    goto/16 :goto_c

    .line 2498
    .line 2499
    :pswitch_74
    move v11, v12

    .line 2500
    const/4 v15, 0x0

    .line 2501
    aget v10, v6, v11

    .line 2502
    .line 2503
    and-int v12, v13, v16

    .line 2504
    .line 2505
    int-to-long v12, v12

    .line 2506
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2507
    .line 2508
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2509
    .line 2510
    .line 2511
    move-result-object v12

    .line 2512
    check-cast v12, Ljava/util/List;

    .line 2513
    .line 2514
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->T(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2515
    .line 2516
    .line 2517
    goto/16 :goto_c

    .line 2518
    .line 2519
    :pswitch_75
    move v11, v12

    .line 2520
    const/4 v15, 0x0

    .line 2521
    aget v10, v6, v11

    .line 2522
    .line 2523
    and-int v12, v13, v16

    .line 2524
    .line 2525
    int-to-long v12, v12

    .line 2526
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2527
    .line 2528
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2529
    .line 2530
    .line 2531
    move-result-object v12

    .line 2532
    check-cast v12, Ljava/util/List;

    .line 2533
    .line 2534
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->L(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2535
    .line 2536
    .line 2537
    goto/16 :goto_c

    .line 2538
    .line 2539
    :pswitch_76
    move v11, v12

    .line 2540
    const/4 v15, 0x0

    .line 2541
    aget v10, v6, v11

    .line 2542
    .line 2543
    and-int v12, v13, v16

    .line 2544
    .line 2545
    int-to-long v12, v12

    .line 2546
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2547
    .line 2548
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2549
    .line 2550
    .line 2551
    move-result-object v12

    .line 2552
    check-cast v12, Ljava/util/List;

    .line 2553
    .line 2554
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->I(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2555
    .line 2556
    .line 2557
    goto/16 :goto_c

    .line 2558
    .line 2559
    :pswitch_77
    move v11, v12

    .line 2560
    const/4 v15, 0x0

    .line 2561
    aget v10, v6, v11

    .line 2562
    .line 2563
    and-int v12, v13, v16

    .line 2564
    .line 2565
    int-to-long v12, v12

    .line 2566
    sget-object v14, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2567
    .line 2568
    invoke-virtual {v14, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2569
    .line 2570
    .line 2571
    move-result-object v12

    .line 2572
    check-cast v12, Ljava/util/List;

    .line 2573
    .line 2574
    invoke-static {v10, v12, v2, v15}, Lcom/google/protobuf/B0;->E(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 2575
    .line 2576
    .line 2577
    goto/16 :goto_c

    .line 2578
    .line 2579
    :pswitch_78
    move/from16 v17, v11

    .line 2580
    .line 2581
    move v11, v12

    .line 2582
    const/4 v15, 0x0

    .line 2583
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2584
    .line 2585
    .line 2586
    move-result v10

    .line 2587
    if-eqz v10, :cond_10

    .line 2588
    .line 2589
    and-int v10, v13, v16

    .line 2590
    .line 2591
    int-to-long v12, v10

    .line 2592
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2593
    .line 2594
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2595
    .line 2596
    .line 2597
    move-result-object v10

    .line 2598
    invoke-virtual {v0, v11}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 2599
    .line 2600
    .line 2601
    move-result-object v12

    .line 2602
    invoke-virtual {v3, v14, v10, v12}, Lcom/google/protobuf/l;->j(ILjava/lang/Object;Lcom/google/protobuf/A0;)V

    .line 2603
    .line 2604
    .line 2605
    goto/16 :goto_e

    .line 2606
    .line 2607
    :pswitch_79
    move/from16 v17, v11

    .line 2608
    .line 2609
    move v11, v12

    .line 2610
    const/4 v15, 0x0

    .line 2611
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2612
    .line 2613
    .line 2614
    move-result v10

    .line 2615
    if-eqz v10, :cond_10

    .line 2616
    .line 2617
    and-int v10, v13, v16

    .line 2618
    .line 2619
    int-to-long v12, v10

    .line 2620
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2621
    .line 2622
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 2623
    .line 2624
    .line 2625
    move-result-wide v12

    .line 2626
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->s(IJ)V

    .line 2627
    .line 2628
    .line 2629
    goto/16 :goto_e

    .line 2630
    .line 2631
    :pswitch_7a
    move/from16 v17, v11

    .line 2632
    .line 2633
    move v11, v12

    .line 2634
    const/4 v15, 0x0

    .line 2635
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2636
    .line 2637
    .line 2638
    move-result v10

    .line 2639
    if-eqz v10, :cond_10

    .line 2640
    .line 2641
    and-int v10, v13, v16

    .line 2642
    .line 2643
    int-to-long v12, v10

    .line 2644
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2645
    .line 2646
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 2647
    .line 2648
    .line 2649
    move-result v10

    .line 2650
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->r(II)V

    .line 2651
    .line 2652
    .line 2653
    goto/16 :goto_e

    .line 2654
    .line 2655
    :pswitch_7b
    move/from16 v17, v11

    .line 2656
    .line 2657
    move v11, v12

    .line 2658
    const/4 v15, 0x0

    .line 2659
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2660
    .line 2661
    .line 2662
    move-result v10

    .line 2663
    if-eqz v10, :cond_10

    .line 2664
    .line 2665
    and-int v10, v13, v16

    .line 2666
    .line 2667
    int-to-long v12, v10

    .line 2668
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2669
    .line 2670
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 2671
    .line 2672
    .line 2673
    move-result-wide v12

    .line 2674
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->q(IJ)V

    .line 2675
    .line 2676
    .line 2677
    goto/16 :goto_e

    .line 2678
    .line 2679
    :pswitch_7c
    move/from16 v17, v11

    .line 2680
    .line 2681
    move v11, v12

    .line 2682
    const/4 v15, 0x0

    .line 2683
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2684
    .line 2685
    .line 2686
    move-result v10

    .line 2687
    if-eqz v10, :cond_10

    .line 2688
    .line 2689
    and-int v10, v13, v16

    .line 2690
    .line 2691
    int-to-long v12, v10

    .line 2692
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2693
    .line 2694
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 2695
    .line 2696
    .line 2697
    move-result v10

    .line 2698
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->p(II)V

    .line 2699
    .line 2700
    .line 2701
    goto/16 :goto_e

    .line 2702
    .line 2703
    :pswitch_7d
    move/from16 v17, v11

    .line 2704
    .line 2705
    move v11, v12

    .line 2706
    const/4 v15, 0x0

    .line 2707
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2708
    .line 2709
    .line 2710
    move-result v10

    .line 2711
    if-eqz v10, :cond_10

    .line 2712
    .line 2713
    and-int v10, v13, v16

    .line 2714
    .line 2715
    int-to-long v12, v10

    .line 2716
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2717
    .line 2718
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 2719
    .line 2720
    .line 2721
    move-result v10

    .line 2722
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->d(II)V

    .line 2723
    .line 2724
    .line 2725
    goto/16 :goto_e

    .line 2726
    .line 2727
    :pswitch_7e
    move/from16 v17, v11

    .line 2728
    .line 2729
    move v11, v12

    .line 2730
    const/4 v15, 0x0

    .line 2731
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2732
    .line 2733
    .line 2734
    move-result v10

    .line 2735
    if-eqz v10, :cond_10

    .line 2736
    .line 2737
    and-int v10, v13, v16

    .line 2738
    .line 2739
    int-to-long v12, v10

    .line 2740
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2741
    .line 2742
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 2743
    .line 2744
    .line 2745
    move-result v10

    .line 2746
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->t(II)V

    .line 2747
    .line 2748
    .line 2749
    goto/16 :goto_e

    .line 2750
    .line 2751
    :pswitch_7f
    move/from16 v17, v11

    .line 2752
    .line 2753
    move v11, v12

    .line 2754
    const/4 v15, 0x0

    .line 2755
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2756
    .line 2757
    .line 2758
    move-result v10

    .line 2759
    if-eqz v10, :cond_10

    .line 2760
    .line 2761
    and-int v10, v13, v16

    .line 2762
    .line 2763
    int-to-long v12, v10

    .line 2764
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2765
    .line 2766
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2767
    .line 2768
    .line 2769
    move-result-object v10

    .line 2770
    check-cast v10, Lcom/google/protobuf/h;

    .line 2771
    .line 2772
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->b(ILcom/google/protobuf/h;)V

    .line 2773
    .line 2774
    .line 2775
    goto/16 :goto_e

    .line 2776
    .line 2777
    :pswitch_80
    move/from16 v17, v11

    .line 2778
    .line 2779
    move v11, v12

    .line 2780
    const/4 v15, 0x0

    .line 2781
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2782
    .line 2783
    .line 2784
    move-result v10

    .line 2785
    if-eqz v10, :cond_10

    .line 2786
    .line 2787
    and-int v10, v13, v16

    .line 2788
    .line 2789
    int-to-long v12, v10

    .line 2790
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2791
    .line 2792
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2793
    .line 2794
    .line 2795
    move-result-object v10

    .line 2796
    invoke-virtual {v0, v11}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 2797
    .line 2798
    .line 2799
    move-result-object v12

    .line 2800
    invoke-virtual {v3, v14, v10, v12}, Lcom/google/protobuf/l;->n(ILjava/lang/Object;Lcom/google/protobuf/A0;)V

    .line 2801
    .line 2802
    .line 2803
    goto/16 :goto_e

    .line 2804
    .line 2805
    :pswitch_81
    move/from16 v17, v11

    .line 2806
    .line 2807
    move v11, v12

    .line 2808
    const/4 v15, 0x0

    .line 2809
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2810
    .line 2811
    .line 2812
    move-result v10

    .line 2813
    if-eqz v10, :cond_10

    .line 2814
    .line 2815
    and-int v10, v13, v16

    .line 2816
    .line 2817
    int-to-long v12, v10

    .line 2818
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2819
    .line 2820
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2821
    .line 2822
    .line 2823
    move-result-object v10

    .line 2824
    invoke-static {v14, v10, v2}, Lcom/google/protobuf/l0;->S(ILjava/lang/Object;Lcom/google/protobuf/U0;)V

    .line 2825
    .line 2826
    .line 2827
    goto/16 :goto_e

    .line 2828
    .line 2829
    :pswitch_82
    move/from16 v17, v11

    .line 2830
    .line 2831
    move v11, v12

    .line 2832
    const/4 v15, 0x0

    .line 2833
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2834
    .line 2835
    .line 2836
    move-result v10

    .line 2837
    if-eqz v10, :cond_10

    .line 2838
    .line 2839
    and-int v10, v13, v16

    .line 2840
    .line 2841
    int-to-long v12, v10

    .line 2842
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2843
    .line 2844
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->d(JLjava/lang/Object;)Z

    .line 2845
    .line 2846
    .line 2847
    move-result v10

    .line 2848
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->a(IZ)V

    .line 2849
    .line 2850
    .line 2851
    goto/16 :goto_e

    .line 2852
    .line 2853
    :pswitch_83
    move/from16 v17, v11

    .line 2854
    .line 2855
    move v11, v12

    .line 2856
    const/4 v15, 0x0

    .line 2857
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2858
    .line 2859
    .line 2860
    move-result v10

    .line 2861
    if-eqz v10, :cond_10

    .line 2862
    .line 2863
    and-int v10, v13, v16

    .line 2864
    .line 2865
    int-to-long v12, v10

    .line 2866
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2867
    .line 2868
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 2869
    .line 2870
    .line 2871
    move-result v10

    .line 2872
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->e(II)V

    .line 2873
    .line 2874
    .line 2875
    goto/16 :goto_e

    .line 2876
    .line 2877
    :pswitch_84
    move/from16 v17, v11

    .line 2878
    .line 2879
    move v11, v12

    .line 2880
    const/4 v15, 0x0

    .line 2881
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2882
    .line 2883
    .line 2884
    move-result v10

    .line 2885
    if-eqz v10, :cond_10

    .line 2886
    .line 2887
    and-int v10, v13, v16

    .line 2888
    .line 2889
    int-to-long v12, v10

    .line 2890
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2891
    .line 2892
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 2893
    .line 2894
    .line 2895
    move-result-wide v12

    .line 2896
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->g(IJ)V

    .line 2897
    .line 2898
    .line 2899
    goto/16 :goto_e

    .line 2900
    .line 2901
    :pswitch_85
    move/from16 v17, v11

    .line 2902
    .line 2903
    move v11, v12

    .line 2904
    const/4 v15, 0x0

    .line 2905
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2906
    .line 2907
    .line 2908
    move-result v10

    .line 2909
    if-eqz v10, :cond_10

    .line 2910
    .line 2911
    and-int v10, v13, v16

    .line 2912
    .line 2913
    int-to-long v12, v10

    .line 2914
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2915
    .line 2916
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 2917
    .line 2918
    .line 2919
    move-result v10

    .line 2920
    invoke-virtual {v3, v14, v10}, Lcom/google/protobuf/l;->k(II)V

    .line 2921
    .line 2922
    .line 2923
    goto :goto_e

    .line 2924
    :pswitch_86
    move/from16 v17, v11

    .line 2925
    .line 2926
    move v11, v12

    .line 2927
    const/4 v15, 0x0

    .line 2928
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2929
    .line 2930
    .line 2931
    move-result v10

    .line 2932
    if-eqz v10, :cond_10

    .line 2933
    .line 2934
    and-int v10, v13, v16

    .line 2935
    .line 2936
    int-to-long v12, v10

    .line 2937
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2938
    .line 2939
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 2940
    .line 2941
    .line 2942
    move-result-wide v12

    .line 2943
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->u(IJ)V

    .line 2944
    .line 2945
    .line 2946
    goto :goto_e

    .line 2947
    :pswitch_87
    move/from16 v17, v11

    .line 2948
    .line 2949
    move v11, v12

    .line 2950
    const/4 v15, 0x0

    .line 2951
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2952
    .line 2953
    .line 2954
    move-result v10

    .line 2955
    if-eqz v10, :cond_10

    .line 2956
    .line 2957
    and-int v10, v13, v16

    .line 2958
    .line 2959
    int-to-long v12, v10

    .line 2960
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2961
    .line 2962
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 2963
    .line 2964
    .line 2965
    move-result-wide v12

    .line 2966
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->l(IJ)V

    .line 2967
    .line 2968
    .line 2969
    goto :goto_e

    .line 2970
    :pswitch_88
    move/from16 v17, v11

    .line 2971
    .line 2972
    move v11, v12

    .line 2973
    const/4 v15, 0x0

    .line 2974
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2975
    .line 2976
    .line 2977
    move-result v10

    .line 2978
    if-eqz v10, :cond_10

    .line 2979
    .line 2980
    and-int v10, v13, v16

    .line 2981
    .line 2982
    int-to-long v12, v10

    .line 2983
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2984
    .line 2985
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->h(JLjava/lang/Object;)F

    .line 2986
    .line 2987
    .line 2988
    move-result v10

    .line 2989
    invoke-virtual {v3, v10, v14}, Lcom/google/protobuf/l;->i(FI)V

    .line 2990
    .line 2991
    .line 2992
    goto :goto_e

    .line 2993
    :pswitch_89
    move/from16 v17, v11

    .line 2994
    .line 2995
    move v11, v12

    .line 2996
    const/4 v15, 0x0

    .line 2997
    invoke-virtual {v0, v11, v1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2998
    .line 2999
    .line 3000
    move-result v10

    .line 3001
    if-eqz v10, :cond_10

    .line 3002
    .line 3003
    and-int v10, v13, v16

    .line 3004
    .line 3005
    int-to-long v12, v10

    .line 3006
    sget-object v10, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 3007
    .line 3008
    invoke-virtual {v10, v12, v13, v1}, Lcom/google/protobuf/R0$e;->g(JLjava/lang/Object;)D

    .line 3009
    .line 3010
    .line 3011
    move-result-wide v12

    .line 3012
    invoke-virtual {v3, v14, v12, v13}, Lcom/google/protobuf/l;->c(ID)V

    .line 3013
    .line 3014
    .line 3015
    :cond_10
    :goto_e
    add-int/lit8 v12, v11, 0x3

    .line 3016
    .line 3017
    move/from16 v10, v16

    .line 3018
    .line 3019
    move/from16 v11, v17

    .line 3020
    .line 3021
    goto/16 :goto_7

    .line 3022
    .line 3023
    :cond_11
    :goto_f
    if-eqz v5, :cond_13

    .line 3024
    .line 3025
    invoke-virtual {v7, v2, v5}, Lcom/google/protobuf/y;->j(Lcom/google/protobuf/U0;Ljava/util/Map$Entry;)V

    .line 3026
    .line 3027
    .line 3028
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 3029
    .line 3030
    .line 3031
    move-result v0

    .line 3032
    if-eqz v0, :cond_12

    .line 3033
    .line 3034
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 3035
    .line 3036
    .line 3037
    move-result-object v0

    .line 3038
    check-cast v0, Ljava/util/Map$Entry;

    .line 3039
    .line 3040
    move-object v5, v0

    .line 3041
    goto :goto_f

    .line 3042
    :cond_12
    const/4 v5, 0x0

    .line 3043
    goto :goto_f

    .line 3044
    :cond_13
    invoke-virtual {v9, v1}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3045
    .line 3046
    .line 3047
    move-result-object v0

    .line 3048
    invoke-virtual {v9, v0, v2}, Lcom/google/protobuf/L0;->s(Ljava/lang/Object;Lcom/google/protobuf/U0;)V

    .line 3049
    .line 3050
    .line 3051
    return-void

    .line 3052
    :cond_14
    invoke-virtual/range {p0 .. p2}, Lcom/google/protobuf/l0;->Q(Ljava/lang/Object;Lcom/google/protobuf/U0;)V

    .line 3053
    .line 3054
    .line 3055
    return-void

    .line 3056
    nop

    .line 3057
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

    .line 3058
    .line 3059
    .line 3060
    .line 3061
    .line 3062
    .line 3063
    .line 3064
    .line 3065
    .line 3066
    .line 3067
    .line 3068
    .line 3069
    .line 3070
    .line 3071
    .line 3072
    .line 3073
    .line 3074
    .line 3075
    .line 3076
    .line 3077
    .line 3078
    .line 3079
    .line 3080
    .line 3081
    .line 3082
    .line 3083
    .line 3084
    .line 3085
    .line 3086
    .line 3087
    .line 3088
    .line 3089
    .line 3090
    .line 3091
    .line 3092
    .line 3093
    .line 3094
    .line 3095
    .line 3096
    .line 3097
    .line 3098
    .line 3099
    .line 3100
    .line 3101
    .line 3102
    .line 3103
    .line 3104
    .line 3105
    .line 3106
    .line 3107
    .line 3108
    .line 3109
    .line 3110
    .line 3111
    .line 3112
    .line 3113
    .line 3114
    .line 3115
    .line 3116
    .line 3117
    .line 3118
    .line 3119
    .line 3120
    .line 3121
    .line 3122
    .line 3123
    .line 3124
    .line 3125
    .line 3126
    .line 3127
    .line 3128
    .line 3129
    .line 3130
    .line 3131
    .line 3132
    .line 3133
    .line 3134
    .line 3135
    .line 3136
    .line 3137
    .line 3138
    .line 3139
    .line 3140
    .line 3141
    .line 3142
    .line 3143
    .line 3144
    .line 3145
    .line 3146
    .line 3147
    .line 3148
    .line 3149
    .line 3150
    .line 3151
    .line 3152
    .line 3153
    .line 3154
    .line 3155
    .line 3156
    .line 3157
    .line 3158
    .line 3159
    .line 3160
    .line 3161
    .line 3162
    .line 3163
    .line 3164
    .line 3165
    .line 3166
    .line 3167
    .line 3168
    .line 3169
    .line 3170
    .line 3171
    .line 3172
    .line 3173
    .line 3174
    .line 3175
    .line 3176
    .line 3177
    .line 3178
    .line 3179
    .line 3180
    .line 3181
    .line 3182
    .line 3183
    .line 3184
    .line 3185
    .line 3186
    .line 3187
    .line 3188
    .line 3189
    .line 3190
    .line 3191
    .line 3192
    .line 3193
    .line 3194
    .line 3195
    .line 3196
    .line 3197
    .line 3198
    .line 3199
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_89
        :pswitch_88
        :pswitch_87
        :pswitch_86
        :pswitch_85
        :pswitch_84
        :pswitch_83
        :pswitch_82
        :pswitch_81
        :pswitch_80
        :pswitch_7f
        :pswitch_7e
        :pswitch_7d
        :pswitch_7c
        :pswitch_7b
        :pswitch_7a
        :pswitch_79
        :pswitch_78
        :pswitch_77
        :pswitch_76
        :pswitch_75
        :pswitch_74
        :pswitch_73
        :pswitch_72
        :pswitch_71
        :pswitch_70
        :pswitch_6f
        :pswitch_6e
        :pswitch_6d
        :pswitch_6c
        :pswitch_6b
        :pswitch_6a
        :pswitch_69
        :pswitch_68
        :pswitch_67
        :pswitch_66
        :pswitch_65
        :pswitch_64
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_60
        :pswitch_5f
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
    .end packed-switch
.end method

.method public final f(Lcom/google/protobuf/b;)I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/protobuf/l0;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/l0;->q(Lcom/google/protobuf/b;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/protobuf/l0;->p(Lcom/google/protobuf/b;)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public final g(Ljava/lang/Object;Lcom/google/protobuf/y0;Lcom/google/protobuf/x;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/protobuf/y0;",
            "Lcom/google/protobuf/x;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/google/protobuf/l0;->k(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/google/protobuf/l0;->o:Lcom/google/protobuf/L0;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/google/protobuf/l0;->p:Lcom/google/protobuf/y;

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    move-object v3, p1

    .line 13
    move-object v4, p2

    .line 14
    move-object v5, p3

    .line 15
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/l0;->v(Lcom/google/protobuf/L0;Lcom/google/protobuf/y;Ljava/lang/Object;Lcom/google/protobuf/y0;Lcom/google/protobuf/x;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final h(Lcom/google/protobuf/H;)I
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/l0;->a:[I

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v2, v1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0, v2}, Lcom/google/protobuf/l0;->P(I)I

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
    invoke-static {v4}, Lcom/google/protobuf/l0;->O(I)I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    const/16 v8, 0x25

    .line 24
    .line 25
    packed-switch v4, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    goto/16 :goto_3

    .line 29
    .line 30
    :pswitch_0
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 37
    .line 38
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    mul-int/lit8 v3, v3, 0x35

    .line 43
    .line 44
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    :goto_1
    add-int/2addr v4, v3

    .line 49
    move v3, v4

    .line 50
    goto/16 :goto_3

    .line 51
    .line 52
    :pswitch_1
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_1

    .line 57
    .line 58
    mul-int/lit8 v3, v3, 0x35

    .line 59
    .line 60
    invoke-static {v6, v7, p1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 61
    .line 62
    .line 63
    move-result-wide v4

    .line 64
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    goto :goto_1

    .line 69
    :pswitch_2
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-eqz v4, :cond_1

    .line 74
    .line 75
    mul-int/lit8 v3, v3, 0x35

    .line 76
    .line 77
    invoke-static {v6, v7, p1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    goto :goto_1

    .line 82
    :pswitch_3
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_1

    .line 87
    .line 88
    mul-int/lit8 v3, v3, 0x35

    .line 89
    .line 90
    invoke-static {v6, v7, p1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 91
    .line 92
    .line 93
    move-result-wide v4

    .line 94
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    goto :goto_1

    .line 99
    :pswitch_4
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    if-eqz v4, :cond_1

    .line 104
    .line 105
    mul-int/lit8 v3, v3, 0x35

    .line 106
    .line 107
    invoke-static {v6, v7, p1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    goto :goto_1

    .line 112
    :pswitch_5
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-eqz v4, :cond_1

    .line 117
    .line 118
    mul-int/lit8 v3, v3, 0x35

    .line 119
    .line 120
    invoke-static {v6, v7, p1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    goto :goto_1

    .line 125
    :pswitch_6
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-eqz v4, :cond_1

    .line 130
    .line 131
    mul-int/lit8 v3, v3, 0x35

    .line 132
    .line 133
    invoke-static {v6, v7, p1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    goto :goto_1

    .line 138
    :pswitch_7
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    if-eqz v4, :cond_1

    .line 143
    .line 144
    mul-int/lit8 v3, v3, 0x35

    .line 145
    .line 146
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 147
    .line 148
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    goto :goto_1

    .line 157
    :pswitch_8
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    if-eqz v4, :cond_1

    .line 162
    .line 163
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 164
    .line 165
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    mul-int/lit8 v3, v3, 0x35

    .line 170
    .line 171
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 172
    .line 173
    .line 174
    move-result v4

    .line 175
    goto :goto_1

    .line 176
    :pswitch_9
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    if-eqz v4, :cond_1

    .line 181
    .line 182
    mul-int/lit8 v3, v3, 0x35

    .line 183
    .line 184
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 185
    .line 186
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    check-cast v4, Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 193
    .line 194
    .line 195
    move-result v4

    .line 196
    goto/16 :goto_1

    .line 197
    .line 198
    :pswitch_a
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    if-eqz v4, :cond_1

    .line 203
    .line 204
    mul-int/lit8 v3, v3, 0x35

    .line 205
    .line 206
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 207
    .line 208
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    check-cast v4, Ljava/lang/Boolean;

    .line 213
    .line 214
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 215
    .line 216
    .line 217
    move-result v4

    .line 218
    invoke-static {v4}, Lcom/google/protobuf/K;->b(Z)I

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    goto/16 :goto_1

    .line 223
    .line 224
    :pswitch_b
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v4

    .line 228
    if-eqz v4, :cond_1

    .line 229
    .line 230
    mul-int/lit8 v3, v3, 0x35

    .line 231
    .line 232
    invoke-static {v6, v7, p1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 233
    .line 234
    .line 235
    move-result v4

    .line 236
    goto/16 :goto_1

    .line 237
    .line 238
    :pswitch_c
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v4

    .line 242
    if-eqz v4, :cond_1

    .line 243
    .line 244
    mul-int/lit8 v3, v3, 0x35

    .line 245
    .line 246
    invoke-static {v6, v7, p1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 247
    .line 248
    .line 249
    move-result-wide v4

    .line 250
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 251
    .line 252
    .line 253
    move-result v4

    .line 254
    goto/16 :goto_1

    .line 255
    .line 256
    :pswitch_d
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v4

    .line 260
    if-eqz v4, :cond_1

    .line 261
    .line 262
    mul-int/lit8 v3, v3, 0x35

    .line 263
    .line 264
    invoke-static {v6, v7, p1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 265
    .line 266
    .line 267
    move-result v4

    .line 268
    goto/16 :goto_1

    .line 269
    .line 270
    :pswitch_e
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v4

    .line 274
    if-eqz v4, :cond_1

    .line 275
    .line 276
    mul-int/lit8 v3, v3, 0x35

    .line 277
    .line 278
    invoke-static {v6, v7, p1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 279
    .line 280
    .line 281
    move-result-wide v4

    .line 282
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 283
    .line 284
    .line 285
    move-result v4

    .line 286
    goto/16 :goto_1

    .line 287
    .line 288
    :pswitch_f
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result v4

    .line 292
    if-eqz v4, :cond_1

    .line 293
    .line 294
    mul-int/lit8 v3, v3, 0x35

    .line 295
    .line 296
    invoke-static {v6, v7, p1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 297
    .line 298
    .line 299
    move-result-wide v4

    .line 300
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 301
    .line 302
    .line 303
    move-result v4

    .line 304
    goto/16 :goto_1

    .line 305
    .line 306
    :pswitch_10
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v4

    .line 310
    if-eqz v4, :cond_1

    .line 311
    .line 312
    mul-int/lit8 v3, v3, 0x35

    .line 313
    .line 314
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 315
    .line 316
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    check-cast v4, Ljava/lang/Float;

    .line 321
    .line 322
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 323
    .line 324
    .line 325
    move-result v4

    .line 326
    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 327
    .line 328
    .line 329
    move-result v4

    .line 330
    goto/16 :goto_1

    .line 331
    .line 332
    :pswitch_11
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v4

    .line 336
    if-eqz v4, :cond_1

    .line 337
    .line 338
    mul-int/lit8 v3, v3, 0x35

    .line 339
    .line 340
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 341
    .line 342
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    check-cast v4, Ljava/lang/Double;

    .line 347
    .line 348
    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    .line 349
    .line 350
    .line 351
    move-result-wide v4

    .line 352
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 353
    .line 354
    .line 355
    move-result-wide v4

    .line 356
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 357
    .line 358
    .line 359
    move-result v4

    .line 360
    goto/16 :goto_1

    .line 361
    .line 362
    :pswitch_12
    mul-int/lit8 v3, v3, 0x35

    .line 363
    .line 364
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 365
    .line 366
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v4

    .line 370
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 371
    .line 372
    .line 373
    move-result v4

    .line 374
    goto/16 :goto_1

    .line 375
    .line 376
    :pswitch_13
    mul-int/lit8 v3, v3, 0x35

    .line 377
    .line 378
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 379
    .line 380
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v4

    .line 384
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 385
    .line 386
    .line 387
    move-result v4

    .line 388
    goto/16 :goto_1

    .line 389
    .line 390
    :pswitch_14
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 391
    .line 392
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    if-eqz v4, :cond_0

    .line 397
    .line 398
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 399
    .line 400
    .line 401
    move-result v8

    .line 402
    :cond_0
    :goto_2
    mul-int/lit8 v3, v3, 0x35

    .line 403
    .line 404
    add-int/2addr v3, v8

    .line 405
    goto/16 :goto_3

    .line 406
    .line 407
    :pswitch_15
    mul-int/lit8 v3, v3, 0x35

    .line 408
    .line 409
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 410
    .line 411
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 412
    .line 413
    .line 414
    move-result-wide v4

    .line 415
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 416
    .line 417
    .line 418
    move-result v4

    .line 419
    goto/16 :goto_1

    .line 420
    .line 421
    :pswitch_16
    mul-int/lit8 v3, v3, 0x35

    .line 422
    .line 423
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 424
    .line 425
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 426
    .line 427
    .line 428
    move-result v4

    .line 429
    goto/16 :goto_1

    .line 430
    .line 431
    :pswitch_17
    mul-int/lit8 v3, v3, 0x35

    .line 432
    .line 433
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 434
    .line 435
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 436
    .line 437
    .line 438
    move-result-wide v4

    .line 439
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 440
    .line 441
    .line 442
    move-result v4

    .line 443
    goto/16 :goto_1

    .line 444
    .line 445
    :pswitch_18
    mul-int/lit8 v3, v3, 0x35

    .line 446
    .line 447
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 448
    .line 449
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 450
    .line 451
    .line 452
    move-result v4

    .line 453
    goto/16 :goto_1

    .line 454
    .line 455
    :pswitch_19
    mul-int/lit8 v3, v3, 0x35

    .line 456
    .line 457
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 458
    .line 459
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 460
    .line 461
    .line 462
    move-result v4

    .line 463
    goto/16 :goto_1

    .line 464
    .line 465
    :pswitch_1a
    mul-int/lit8 v3, v3, 0x35

    .line 466
    .line 467
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 468
    .line 469
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 470
    .line 471
    .line 472
    move-result v4

    .line 473
    goto/16 :goto_1

    .line 474
    .line 475
    :pswitch_1b
    mul-int/lit8 v3, v3, 0x35

    .line 476
    .line 477
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 478
    .line 479
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v4

    .line 483
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 484
    .line 485
    .line 486
    move-result v4

    .line 487
    goto/16 :goto_1

    .line 488
    .line 489
    :pswitch_1c
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 490
    .line 491
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v4

    .line 495
    if-eqz v4, :cond_0

    .line 496
    .line 497
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 498
    .line 499
    .line 500
    move-result v8

    .line 501
    goto :goto_2

    .line 502
    :pswitch_1d
    mul-int/lit8 v3, v3, 0x35

    .line 503
    .line 504
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 505
    .line 506
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    move-result-object v4

    .line 510
    check-cast v4, Ljava/lang/String;

    .line 511
    .line 512
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 513
    .line 514
    .line 515
    move-result v4

    .line 516
    goto/16 :goto_1

    .line 517
    .line 518
    :pswitch_1e
    mul-int/lit8 v3, v3, 0x35

    .line 519
    .line 520
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 521
    .line 522
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->d(JLjava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    move-result v4

    .line 526
    invoke-static {v4}, Lcom/google/protobuf/K;->b(Z)I

    .line 527
    .line 528
    .line 529
    move-result v4

    .line 530
    goto/16 :goto_1

    .line 531
    .line 532
    :pswitch_1f
    mul-int/lit8 v3, v3, 0x35

    .line 533
    .line 534
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 535
    .line 536
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 537
    .line 538
    .line 539
    move-result v4

    .line 540
    goto/16 :goto_1

    .line 541
    .line 542
    :pswitch_20
    mul-int/lit8 v3, v3, 0x35

    .line 543
    .line 544
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 545
    .line 546
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 547
    .line 548
    .line 549
    move-result-wide v4

    .line 550
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 551
    .line 552
    .line 553
    move-result v4

    .line 554
    goto/16 :goto_1

    .line 555
    .line 556
    :pswitch_21
    mul-int/lit8 v3, v3, 0x35

    .line 557
    .line 558
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 559
    .line 560
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 561
    .line 562
    .line 563
    move-result v4

    .line 564
    goto/16 :goto_1

    .line 565
    .line 566
    :pswitch_22
    mul-int/lit8 v3, v3, 0x35

    .line 567
    .line 568
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 569
    .line 570
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 571
    .line 572
    .line 573
    move-result-wide v4

    .line 574
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 575
    .line 576
    .line 577
    move-result v4

    .line 578
    goto/16 :goto_1

    .line 579
    .line 580
    :pswitch_23
    mul-int/lit8 v3, v3, 0x35

    .line 581
    .line 582
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 583
    .line 584
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 585
    .line 586
    .line 587
    move-result-wide v4

    .line 588
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 589
    .line 590
    .line 591
    move-result v4

    .line 592
    goto/16 :goto_1

    .line 593
    .line 594
    :pswitch_24
    mul-int/lit8 v3, v3, 0x35

    .line 595
    .line 596
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 597
    .line 598
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->h(JLjava/lang/Object;)F

    .line 599
    .line 600
    .line 601
    move-result v4

    .line 602
    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 603
    .line 604
    .line 605
    move-result v4

    .line 606
    goto/16 :goto_1

    .line 607
    .line 608
    :pswitch_25
    mul-int/lit8 v3, v3, 0x35

    .line 609
    .line 610
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 611
    .line 612
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/protobuf/R0$e;->g(JLjava/lang/Object;)D

    .line 613
    .line 614
    .line 615
    move-result-wide v4

    .line 616
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 617
    .line 618
    .line 619
    move-result-wide v4

    .line 620
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 621
    .line 622
    .line 623
    move-result v4

    .line 624
    goto/16 :goto_1

    .line 625
    .line 626
    :cond_1
    :goto_3
    add-int/lit8 v2, v2, 0x3

    .line 627
    .line 628
    goto/16 :goto_0

    .line 629
    .line 630
    :cond_2
    mul-int/lit8 v3, v3, 0x35

    .line 631
    .line 632
    iget-object v0, p0, Lcom/google/protobuf/l0;->o:Lcom/google/protobuf/L0;

    .line 633
    .line 634
    invoke-virtual {v0, p1}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v0

    .line 638
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 639
    .line 640
    .line 641
    move-result v0

    .line 642
    add-int/2addr v0, v3

    .line 643
    iget-boolean v1, p0, Lcom/google/protobuf/l0;->f:Z

    .line 644
    .line 645
    if-eqz v1, :cond_3

    .line 646
    .line 647
    mul-int/lit8 v0, v0, 0x35

    .line 648
    .line 649
    iget-object p0, p0, Lcom/google/protobuf/l0;->p:Lcom/google/protobuf/y;

    .line 650
    .line 651
    invoke-virtual {p0, p1}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 652
    .line 653
    .line 654
    move-result-object p0

    .line 655
    iget-object p0, p0, Lcom/google/protobuf/D;->a:Lcom/google/protobuf/E0;

    .line 656
    .line 657
    invoke-virtual {p0}, Lcom/google/protobuf/E0;->hashCode()I

    .line 658
    .line 659
    .line 660
    move-result p0

    .line 661
    add-int/2addr p0, v0

    .line 662
    return p0

    .line 663
    :cond_3
    return v0

    .line 664
    nop

    .line 665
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

.method public final i(Lcom/google/protobuf/H;Lcom/google/protobuf/H;)Z
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/l0;->a:[I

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
    if-ge v3, v1, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0, v3}, Lcom/google/protobuf/l0;->P(I)I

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
    invoke-static {v5}, Lcom/google/protobuf/l0;->O(I)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    packed-switch v5, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    goto/16 :goto_1

    .line 27
    .line 28
    :pswitch_0
    add-int/lit8 v5, v3, 0x2

    .line 29
    .line 30
    aget v5, v0, v5

    .line 31
    .line 32
    and-int/2addr v5, v6

    .line 33
    int-to-long v5, v5

    .line 34
    sget-object v9, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 35
    .line 36
    invoke-virtual {v9, v5, v6, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 37
    .line 38
    .line 39
    move-result v10

    .line 40
    invoke-virtual {v9, v5, v6, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-ne v10, v5, :cond_0

    .line 45
    .line 46
    invoke-virtual {v9, v7, v8, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-virtual {v9, v7, v8, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-static {v5, v6}, Lcom/google/protobuf/B0;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_0

    .line 59
    .line 60
    goto/16 :goto_1

    .line 61
    .line 62
    :cond_0
    move v4, v2

    .line 63
    goto/16 :goto_1

    .line 64
    .line 65
    :pswitch_1
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 66
    .line 67
    invoke-virtual {v4, v7, v8, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v4, v7, v8, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-static {v5, v4}, Lcom/google/protobuf/B0;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    goto/16 :goto_1

    .line 80
    .line 81
    :pswitch_2
    sget-object v4, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 82
    .line 83
    invoke-virtual {v4, v7, v8, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-virtual {v4, v7, v8, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-static {v5, v4}, Lcom/google/protobuf/B0;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    goto/16 :goto_1

    .line 96
    .line 97
    :pswitch_3
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_0

    .line 102
    .line 103
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 104
    .line 105
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-static {v6, v5}, Lcom/google/protobuf/B0;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_0

    .line 118
    .line 119
    goto/16 :goto_1

    .line 120
    .line 121
    :pswitch_4
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    if-eqz v5, :cond_0

    .line 126
    .line 127
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 128
    .line 129
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 130
    .line 131
    .line 132
    move-result-wide v9

    .line 133
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 134
    .line 135
    .line 136
    move-result-wide v5

    .line 137
    cmp-long v5, v9, v5

    .line 138
    .line 139
    if-nez v5, :cond_0

    .line 140
    .line 141
    goto/16 :goto_1

    .line 142
    .line 143
    :pswitch_5
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    if-eqz v5, :cond_0

    .line 148
    .line 149
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 150
    .line 151
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    if-ne v6, v5, :cond_0

    .line 160
    .line 161
    goto/16 :goto_1

    .line 162
    .line 163
    :pswitch_6
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 164
    .line 165
    .line 166
    move-result v5

    .line 167
    if-eqz v5, :cond_0

    .line 168
    .line 169
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 170
    .line 171
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 172
    .line 173
    .line 174
    move-result-wide v9

    .line 175
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 176
    .line 177
    .line 178
    move-result-wide v5

    .line 179
    cmp-long v5, v9, v5

    .line 180
    .line 181
    if-nez v5, :cond_0

    .line 182
    .line 183
    goto/16 :goto_1

    .line 184
    .line 185
    :pswitch_7
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    if-eqz v5, :cond_0

    .line 190
    .line 191
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 192
    .line 193
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    if-ne v6, v5, :cond_0

    .line 202
    .line 203
    goto/16 :goto_1

    .line 204
    .line 205
    :pswitch_8
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 206
    .line 207
    .line 208
    move-result v5

    .line 209
    if-eqz v5, :cond_0

    .line 210
    .line 211
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 212
    .line 213
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    if-ne v6, v5, :cond_0

    .line 222
    .line 223
    goto/16 :goto_1

    .line 224
    .line 225
    :pswitch_9
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    if-eqz v5, :cond_0

    .line 230
    .line 231
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 232
    .line 233
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 234
    .line 235
    .line 236
    move-result v6

    .line 237
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    if-ne v6, v5, :cond_0

    .line 242
    .line 243
    goto/16 :goto_1

    .line 244
    .line 245
    :pswitch_a
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    if-eqz v5, :cond_0

    .line 250
    .line 251
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 252
    .line 253
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    invoke-static {v6, v5}, Lcom/google/protobuf/B0;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v5

    .line 265
    if-eqz v5, :cond_0

    .line 266
    .line 267
    goto/16 :goto_1

    .line 268
    .line 269
    :pswitch_b
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    if-eqz v5, :cond_0

    .line 274
    .line 275
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 276
    .line 277
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    invoke-static {v6, v5}, Lcom/google/protobuf/B0;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    if-eqz v5, :cond_0

    .line 290
    .line 291
    goto/16 :goto_1

    .line 292
    .line 293
    :pswitch_c
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 294
    .line 295
    .line 296
    move-result v5

    .line 297
    if-eqz v5, :cond_0

    .line 298
    .line 299
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 300
    .line 301
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v5

    .line 309
    invoke-static {v6, v5}, Lcom/google/protobuf/B0;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v5

    .line 313
    if-eqz v5, :cond_0

    .line 314
    .line 315
    goto/16 :goto_1

    .line 316
    .line 317
    :pswitch_d
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 318
    .line 319
    .line 320
    move-result v5

    .line 321
    if-eqz v5, :cond_0

    .line 322
    .line 323
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 324
    .line 325
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->d(JLjava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v6

    .line 329
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->d(JLjava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v5

    .line 333
    if-ne v6, v5, :cond_0

    .line 334
    .line 335
    goto/16 :goto_1

    .line 336
    .line 337
    :pswitch_e
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 338
    .line 339
    .line 340
    move-result v5

    .line 341
    if-eqz v5, :cond_0

    .line 342
    .line 343
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 344
    .line 345
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 346
    .line 347
    .line 348
    move-result v6

    .line 349
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 350
    .line 351
    .line 352
    move-result v5

    .line 353
    if-ne v6, v5, :cond_0

    .line 354
    .line 355
    goto/16 :goto_1

    .line 356
    .line 357
    :pswitch_f
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 358
    .line 359
    .line 360
    move-result v5

    .line 361
    if-eqz v5, :cond_0

    .line 362
    .line 363
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 364
    .line 365
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 366
    .line 367
    .line 368
    move-result-wide v9

    .line 369
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 370
    .line 371
    .line 372
    move-result-wide v5

    .line 373
    cmp-long v5, v9, v5

    .line 374
    .line 375
    if-nez v5, :cond_0

    .line 376
    .line 377
    goto/16 :goto_1

    .line 378
    .line 379
    :pswitch_10
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 380
    .line 381
    .line 382
    move-result v5

    .line 383
    if-eqz v5, :cond_0

    .line 384
    .line 385
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 386
    .line 387
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 388
    .line 389
    .line 390
    move-result v6

    .line 391
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 392
    .line 393
    .line 394
    move-result v5

    .line 395
    if-ne v6, v5, :cond_0

    .line 396
    .line 397
    goto :goto_1

    .line 398
    :pswitch_11
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 399
    .line 400
    .line 401
    move-result v5

    .line 402
    if-eqz v5, :cond_0

    .line 403
    .line 404
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 405
    .line 406
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 407
    .line 408
    .line 409
    move-result-wide v9

    .line 410
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 411
    .line 412
    .line 413
    move-result-wide v5

    .line 414
    cmp-long v5, v9, v5

    .line 415
    .line 416
    if-nez v5, :cond_0

    .line 417
    .line 418
    goto :goto_1

    .line 419
    :pswitch_12
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 420
    .line 421
    .line 422
    move-result v5

    .line 423
    if-eqz v5, :cond_0

    .line 424
    .line 425
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 426
    .line 427
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 428
    .line 429
    .line 430
    move-result-wide v9

    .line 431
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 432
    .line 433
    .line 434
    move-result-wide v5

    .line 435
    cmp-long v5, v9, v5

    .line 436
    .line 437
    if-nez v5, :cond_0

    .line 438
    .line 439
    goto :goto_1

    .line 440
    :pswitch_13
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 441
    .line 442
    .line 443
    move-result v5

    .line 444
    if-eqz v5, :cond_0

    .line 445
    .line 446
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 447
    .line 448
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->h(JLjava/lang/Object;)F

    .line 449
    .line 450
    .line 451
    move-result v6

    .line 452
    invoke-static {v6}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 453
    .line 454
    .line 455
    move-result v6

    .line 456
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->h(JLjava/lang/Object;)F

    .line 457
    .line 458
    .line 459
    move-result v5

    .line 460
    invoke-static {v5}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 461
    .line 462
    .line 463
    move-result v5

    .line 464
    if-ne v6, v5, :cond_0

    .line 465
    .line 466
    goto :goto_1

    .line 467
    :pswitch_14
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/l0;->j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z

    .line 468
    .line 469
    .line 470
    move-result v5

    .line 471
    if-eqz v5, :cond_0

    .line 472
    .line 473
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 474
    .line 475
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/protobuf/R0$e;->g(JLjava/lang/Object;)D

    .line 476
    .line 477
    .line 478
    move-result-wide v9

    .line 479
    invoke-static {v9, v10}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 480
    .line 481
    .line 482
    move-result-wide v9

    .line 483
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/protobuf/R0$e;->g(JLjava/lang/Object;)D

    .line 484
    .line 485
    .line 486
    move-result-wide v5

    .line 487
    invoke-static {v5, v6}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 488
    .line 489
    .line 490
    move-result-wide v5

    .line 491
    cmp-long v5, v9, v5

    .line 492
    .line 493
    if-nez v5, :cond_0

    .line 494
    .line 495
    :goto_1
    if-nez v4, :cond_1

    .line 496
    .line 497
    goto :goto_2

    .line 498
    :cond_1
    add-int/lit8 v3, v3, 0x3

    .line 499
    .line 500
    goto/16 :goto_0

    .line 501
    .line 502
    :cond_2
    iget-object v0, p0, Lcom/google/protobuf/l0;->o:Lcom/google/protobuf/L0;

    .line 503
    .line 504
    invoke-virtual {v0, p1}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    move-result-object v1

    .line 508
    invoke-virtual {v0, p2}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    if-nez v0, :cond_3

    .line 517
    .line 518
    :goto_2
    return v2

    .line 519
    :cond_3
    iget-boolean v0, p0, Lcom/google/protobuf/l0;->f:Z

    .line 520
    .line 521
    if-eqz v0, :cond_4

    .line 522
    .line 523
    iget-object p0, p0, Lcom/google/protobuf/l0;->p:Lcom/google/protobuf/y;

    .line 524
    .line 525
    invoke-virtual {p0, p1}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 526
    .line 527
    .line 528
    move-result-object p1

    .line 529
    invoke-virtual {p0, p2}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 530
    .line 531
    .line 532
    move-result-object p0

    .line 533
    invoke-virtual {p1, p0}, Lcom/google/protobuf/D;->equals(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result p0

    .line 537
    return p0

    .line 538
    :cond_4
    return v4

    .line 539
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

.method public final j(Lcom/google/protobuf/H;Lcom/google/protobuf/H;I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p3, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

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

.method public final l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/L0;Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/l0;->a:[I

    .line 2
    .line 3
    aget v0, v0, p2

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/google/protobuf/l0;->P(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const v1, 0xfffff

    .line 10
    .line 11
    .line 12
    and-int/2addr v0, v1

    .line 13
    int-to-long v0, v0

    .line 14
    sget-object v2, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 15
    .line 16
    invoke-virtual {v2, v0, v1, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/protobuf/l0;->m(I)Lcom/google/protobuf/K$e;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/google/protobuf/l0;->q:Lcom/google/protobuf/Z;

    .line 31
    .line 32
    invoke-interface {v1, p1}, Lcom/google/protobuf/Z;->c(Ljava/lang/Object;)Ljava/util/Map;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p0, p2}, Lcom/google/protobuf/l0;->n(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-interface {v1, p0}, Lcom/google/protobuf/Z;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_4

    .line 56
    .line 57
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Ljava/util/Map$Entry;

    .line 62
    .line 63
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    check-cast p2, Ljava/lang/Integer;

    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    invoke-interface {v0, p2}, Lcom/google/protobuf/K$e;->a(I)Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-nez p2, :cond_2

    .line 78
    .line 79
    if-nez p3, :cond_3

    .line 80
    .line 81
    invoke-virtual {p4, p5}, Lcom/google/protobuf/L0;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    :cond_3
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    const/4 p0, 0x0

    .line 91
    throw p0

    .line 92
    :cond_4
    :goto_0
    return-void
.end method

.method public final m(I)Lcom/google/protobuf/K$e;
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    invoke-static {p1, v0, v1, v2}, LJ3/J;->b(IIII)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget-object p0, p0, Lcom/google/protobuf/l0;->b:[Ljava/lang/Object;

    .line 9
    .line 10
    aget-object p0, p0, p1

    .line 11
    .line 12
    check-cast p0, Lcom/google/protobuf/K$e;

    .line 13
    .line 14
    return-object p0
.end method

.method public final n(I)Ljava/lang/Object;
    .locals 0

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/protobuf/l0;->b:[Ljava/lang/Object;

    .line 6
    .line 7
    aget-object p0, p0, p1

    .line 8
    .line 9
    return-object p0
.end method

.method public final o(I)Lcom/google/protobuf/A0;
    .locals 2

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/protobuf/l0;->b:[Ljava/lang/Object;

    .line 6
    .line 7
    aget-object v0, p0, p1

    .line 8
    .line 9
    check-cast v0, Lcom/google/protobuf/A0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, Lcom/google/protobuf/v0;->c:Lcom/google/protobuf/v0;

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
    invoke-virtual {v0, v1}, Lcom/google/protobuf/v0;->a(Ljava/lang/Class;)Lcom/google/protobuf/A0;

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

.method public final p(Lcom/google/protobuf/b;)I
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    sget-object v3, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 7
    .line 8
    const v5, 0xfffff

    .line 9
    .line 10
    .line 11
    move v8, v5

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v9, 0x0

    .line 15
    :goto_0
    iget-object v10, v0, Lcom/google/protobuf/l0;->a:[I

    .line 16
    .line 17
    array-length v11, v10

    .line 18
    if-ge v6, v11, :cond_17

    .line 19
    .line 20
    invoke-virtual {v0, v6}, Lcom/google/protobuf/l0;->P(I)I

    .line 21
    .line 22
    .line 23
    move-result v11

    .line 24
    aget v12, v10, v6

    .line 25
    .line 26
    invoke-static {v11}, Lcom/google/protobuf/l0;->O(I)I

    .line 27
    .line 28
    .line 29
    move-result v13

    .line 30
    const/16 v14, 0x11

    .line 31
    .line 32
    iget-boolean v15, v0, Lcom/google/protobuf/l0;->i:Z

    .line 33
    .line 34
    if-gt v13, v14, :cond_0

    .line 35
    .line 36
    add-int/lit8 v14, v6, 0x2

    .line 37
    .line 38
    aget v10, v10, v14

    .line 39
    .line 40
    and-int v14, v10, v5

    .line 41
    .line 42
    ushr-int/lit8 v16, v10, 0x14

    .line 43
    .line 44
    shl-int v16, v2, v16

    .line 45
    .line 46
    if-eq v14, v8, :cond_2

    .line 47
    .line 48
    int-to-long v8, v14

    .line 49
    invoke-virtual {v3, v1, v8, v9}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    move v8, v14

    .line 54
    goto :goto_2

    .line 55
    :cond_0
    if-eqz v15, :cond_1

    .line 56
    .line 57
    sget-object v14, Lcom/google/protobuf/E;->DOUBLE_LIST_PACKED:Lcom/google/protobuf/E;

    .line 58
    .line 59
    invoke-virtual {v14}, Lcom/google/protobuf/E;->e()I

    .line 60
    .line 61
    .line 62
    move-result v14

    .line 63
    if-lt v13, v14, :cond_1

    .line 64
    .line 65
    sget-object v14, Lcom/google/protobuf/E;->SINT64_LIST_PACKED:Lcom/google/protobuf/E;

    .line 66
    .line 67
    invoke-virtual {v14}, Lcom/google/protobuf/E;->e()I

    .line 68
    .line 69
    .line 70
    move-result v14

    .line 71
    if-gt v13, v14, :cond_1

    .line 72
    .line 73
    add-int/lit8 v14, v6, 0x2

    .line 74
    .line 75
    aget v10, v10, v14

    .line 76
    .line 77
    and-int/2addr v10, v5

    .line 78
    :goto_1
    const/16 v16, 0x0

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_1
    const/4 v10, 0x0

    .line 82
    goto :goto_1

    .line 83
    :cond_2
    :goto_2
    and-int/2addr v11, v5

    .line 84
    int-to-long v4, v11

    .line 85
    const/16 v11, 0x3f

    .line 86
    .line 87
    packed-switch v13, :pswitch_data_0

    .line 88
    .line 89
    .line 90
    goto/16 :goto_d

    .line 91
    .line 92
    :pswitch_0
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v10

    .line 96
    if-eqz v10, :cond_16

    .line 97
    .line 98
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, Lcom/google/protobuf/g0;

    .line 103
    .line 104
    invoke-virtual {v0, v6}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-static {v12, v4, v5}, Lcom/google/protobuf/k;->j(ILcom/google/protobuf/g0;Lcom/google/protobuf/A0;)I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    :goto_3
    add-int/2addr v7, v4

    .line 113
    goto/16 :goto_d

    .line 114
    .line 115
    :pswitch_1
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v10

    .line 119
    if-eqz v10, :cond_16

    .line 120
    .line 121
    invoke-static {v4, v5, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 122
    .line 123
    .line 124
    move-result-wide v4

    .line 125
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 126
    .line 127
    .line 128
    move-result v10

    .line 129
    shl-long v12, v4, v2

    .line 130
    .line 131
    shr-long/2addr v4, v11

    .line 132
    xor-long/2addr v4, v12

    .line 133
    invoke-static {v4, v5}, Lcom/google/protobuf/k;->u(J)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    :goto_4
    add-int/2addr v4, v10

    .line 138
    goto :goto_3

    .line 139
    :pswitch_2
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    if-eqz v10, :cond_16

    .line 144
    .line 145
    invoke-static {v4, v5, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    shl-int/lit8 v10, v4, 0x1

    .line 154
    .line 155
    shr-int/lit8 v4, v4, 0x1f

    .line 156
    .line 157
    xor-int/2addr v4, v10

    .line 158
    invoke-static {v4}, Lcom/google/protobuf/k;->s(I)I

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    :goto_5
    add-int/2addr v4, v5

    .line 163
    goto :goto_3

    .line 164
    :pswitch_3
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    if-eqz v4, :cond_16

    .line 169
    .line 170
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    :goto_6
    add-int/lit8 v4, v4, 0x8

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :pswitch_4
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    if-eqz v4, :cond_16

    .line 182
    .line 183
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 184
    .line 185
    .line 186
    move-result v4

    .line 187
    :goto_7
    add-int/lit8 v4, v4, 0x4

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :pswitch_5
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v10

    .line 194
    if-eqz v10, :cond_16

    .line 195
    .line 196
    invoke-static {v4, v5, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 197
    .line 198
    .line 199
    move-result v4

    .line 200
    invoke-static {v12, v4}, Lcom/google/protobuf/k;->f(II)I

    .line 201
    .line 202
    .line 203
    move-result v4

    .line 204
    goto :goto_3

    .line 205
    :pswitch_6
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v10

    .line 209
    if-eqz v10, :cond_16

    .line 210
    .line 211
    invoke-static {v4, v5, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    invoke-static {v12, v4}, Lcom/google/protobuf/k;->r(II)I

    .line 216
    .line 217
    .line 218
    move-result v4

    .line 219
    goto :goto_3

    .line 220
    :pswitch_7
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v10

    .line 224
    if-eqz v10, :cond_16

    .line 225
    .line 226
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    check-cast v4, Lcom/google/protobuf/h;

    .line 231
    .line 232
    invoke-static {v12, v4}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 233
    .line 234
    .line 235
    move-result v4

    .line 236
    goto :goto_3

    .line 237
    :pswitch_8
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v10

    .line 241
    if-eqz v10, :cond_16

    .line 242
    .line 243
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v4

    .line 247
    invoke-virtual {v0, v6}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 248
    .line 249
    .line 250
    move-result-object v5

    .line 251
    invoke-static {v12, v4, v5}, Lcom/google/protobuf/B0;->l(ILjava/lang/Object;Lcom/google/protobuf/A0;)I

    .line 252
    .line 253
    .line 254
    move-result v4

    .line 255
    goto/16 :goto_3

    .line 256
    .line 257
    :pswitch_9
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v10

    .line 261
    if-eqz v10, :cond_16

    .line 262
    .line 263
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v4

    .line 267
    instance-of v5, v4, Lcom/google/protobuf/h;

    .line 268
    .line 269
    if-eqz v5, :cond_3

    .line 270
    .line 271
    check-cast v4, Lcom/google/protobuf/h;

    .line 272
    .line 273
    invoke-static {v12, v4}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 274
    .line 275
    .line 276
    move-result v4

    .line 277
    :goto_8
    add-int/2addr v4, v7

    .line 278
    move v7, v4

    .line 279
    goto/16 :goto_d

    .line 280
    .line 281
    :cond_3
    check-cast v4, Ljava/lang/String;

    .line 282
    .line 283
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 284
    .line 285
    .line 286
    move-result v5

    .line 287
    invoke-static {v4}, Lcom/google/protobuf/k;->p(Ljava/lang/String;)I

    .line 288
    .line 289
    .line 290
    move-result v4

    .line 291
    :goto_9
    add-int/2addr v4, v5

    .line 292
    goto :goto_8

    .line 293
    :pswitch_a
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v4

    .line 297
    if-eqz v4, :cond_16

    .line 298
    .line 299
    invoke-static {v12}, Lcom/google/protobuf/k;->b(I)I

    .line 300
    .line 301
    .line 302
    move-result v4

    .line 303
    goto/16 :goto_3

    .line 304
    .line 305
    :pswitch_b
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v4

    .line 309
    if-eqz v4, :cond_16

    .line 310
    .line 311
    invoke-static {v12}, Lcom/google/protobuf/k;->g(I)I

    .line 312
    .line 313
    .line 314
    move-result v4

    .line 315
    goto/16 :goto_3

    .line 316
    .line 317
    :pswitch_c
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v4

    .line 321
    if-eqz v4, :cond_16

    .line 322
    .line 323
    invoke-static {v12}, Lcom/google/protobuf/k;->h(I)I

    .line 324
    .line 325
    .line 326
    move-result v4

    .line 327
    goto/16 :goto_3

    .line 328
    .line 329
    :pswitch_d
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v10

    .line 333
    if-eqz v10, :cond_16

    .line 334
    .line 335
    invoke-static {v4, v5, v1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 336
    .line 337
    .line 338
    move-result v4

    .line 339
    invoke-static {v12, v4}, Lcom/google/protobuf/k;->k(II)I

    .line 340
    .line 341
    .line 342
    move-result v4

    .line 343
    goto/16 :goto_3

    .line 344
    .line 345
    :pswitch_e
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    move-result v10

    .line 349
    if-eqz v10, :cond_16

    .line 350
    .line 351
    invoke-static {v4, v5, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 352
    .line 353
    .line 354
    move-result-wide v4

    .line 355
    invoke-static {v12, v4, v5}, Lcom/google/protobuf/k;->t(IJ)I

    .line 356
    .line 357
    .line 358
    move-result v4

    .line 359
    goto/16 :goto_3

    .line 360
    .line 361
    :pswitch_f
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v10

    .line 365
    if-eqz v10, :cond_16

    .line 366
    .line 367
    invoke-static {v4, v5, v1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 368
    .line 369
    .line 370
    move-result-wide v4

    .line 371
    invoke-static {v12, v4, v5}, Lcom/google/protobuf/k;->m(IJ)I

    .line 372
    .line 373
    .line 374
    move-result v4

    .line 375
    goto/16 :goto_3

    .line 376
    .line 377
    :pswitch_10
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    move-result v4

    .line 381
    if-eqz v4, :cond_16

    .line 382
    .line 383
    invoke-static {v12}, Lcom/google/protobuf/k;->i(I)I

    .line 384
    .line 385
    .line 386
    move-result v4

    .line 387
    goto/16 :goto_3

    .line 388
    .line 389
    :pswitch_11
    invoke-virtual {v0, v12, v6, v1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result v4

    .line 393
    if-eqz v4, :cond_16

    .line 394
    .line 395
    invoke-static {v12}, Lcom/google/protobuf/k;->e(I)I

    .line 396
    .line 397
    .line 398
    move-result v4

    .line 399
    goto/16 :goto_3

    .line 400
    .line 401
    :pswitch_12
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v4

    .line 405
    invoke-virtual {v0, v6}, Lcom/google/protobuf/l0;->n(I)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v5

    .line 409
    iget-object v10, v0, Lcom/google/protobuf/l0;->q:Lcom/google/protobuf/Z;

    .line 410
    .line 411
    invoke-interface {v10, v4, v12, v5}, Lcom/google/protobuf/Z;->f(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 412
    .line 413
    .line 414
    goto/16 :goto_d

    .line 415
    .line 416
    :pswitch_13
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v4

    .line 420
    check-cast v4, Ljava/util/List;

    .line 421
    .line 422
    invoke-virtual {v0, v6}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 423
    .line 424
    .line 425
    move-result-object v5

    .line 426
    sget-object v10, Lcom/google/protobuf/B0;->a:Ljava/lang/Class;

    .line 427
    .line 428
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 429
    .line 430
    .line 431
    move-result v10

    .line 432
    if-nez v10, :cond_4

    .line 433
    .line 434
    const/4 v13, 0x0

    .line 435
    goto :goto_b

    .line 436
    :cond_4
    const/4 v11, 0x0

    .line 437
    const/4 v13, 0x0

    .line 438
    :goto_a
    if-ge v11, v10, :cond_5

    .line 439
    .line 440
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v15

    .line 444
    check-cast v15, Lcom/google/protobuf/g0;

    .line 445
    .line 446
    invoke-static {v12, v15, v5}, Lcom/google/protobuf/k;->j(ILcom/google/protobuf/g0;Lcom/google/protobuf/A0;)I

    .line 447
    .line 448
    .line 449
    move-result v15

    .line 450
    add-int/2addr v13, v15

    .line 451
    add-int/2addr v11, v2

    .line 452
    goto :goto_a

    .line 453
    :cond_5
    :goto_b
    add-int/2addr v7, v13

    .line 454
    goto/16 :goto_d

    .line 455
    .line 456
    :pswitch_14
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v4

    .line 460
    check-cast v4, Ljava/util/List;

    .line 461
    .line 462
    invoke-static {v4}, Lcom/google/protobuf/B0;->q(Ljava/util/List;)I

    .line 463
    .line 464
    .line 465
    move-result v4

    .line 466
    if-lez v4, :cond_16

    .line 467
    .line 468
    if-eqz v15, :cond_6

    .line 469
    .line 470
    int-to-long v10, v10

    .line 471
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 472
    .line 473
    .line 474
    :cond_6
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 475
    .line 476
    .line 477
    move-result v5

    .line 478
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 479
    .line 480
    .line 481
    move-result v7

    .line 482
    goto/16 :goto_d

    .line 483
    .line 484
    :pswitch_15
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v4

    .line 488
    check-cast v4, Ljava/util/List;

    .line 489
    .line 490
    invoke-static {v4}, Lcom/google/protobuf/B0;->o(Ljava/util/List;)I

    .line 491
    .line 492
    .line 493
    move-result v4

    .line 494
    if-lez v4, :cond_16

    .line 495
    .line 496
    if-eqz v15, :cond_7

    .line 497
    .line 498
    int-to-long v10, v10

    .line 499
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 500
    .line 501
    .line 502
    :cond_7
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 503
    .line 504
    .line 505
    move-result v5

    .line 506
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 507
    .line 508
    .line 509
    move-result v7

    .line 510
    goto/16 :goto_d

    .line 511
    .line 512
    :pswitch_16
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v4

    .line 516
    check-cast v4, Ljava/util/List;

    .line 517
    .line 518
    invoke-static {v4}, Lcom/google/protobuf/B0;->g(Ljava/util/List;)I

    .line 519
    .line 520
    .line 521
    move-result v4

    .line 522
    if-lez v4, :cond_16

    .line 523
    .line 524
    if-eqz v15, :cond_8

    .line 525
    .line 526
    int-to-long v10, v10

    .line 527
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 528
    .line 529
    .line 530
    :cond_8
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 531
    .line 532
    .line 533
    move-result v5

    .line 534
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 535
    .line 536
    .line 537
    move-result v7

    .line 538
    goto/16 :goto_d

    .line 539
    .line 540
    :pswitch_17
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v4

    .line 544
    check-cast v4, Ljava/util/List;

    .line 545
    .line 546
    invoke-static {v4}, Lcom/google/protobuf/B0;->e(Ljava/util/List;)I

    .line 547
    .line 548
    .line 549
    move-result v4

    .line 550
    if-lez v4, :cond_16

    .line 551
    .line 552
    if-eqz v15, :cond_9

    .line 553
    .line 554
    int-to-long v10, v10

    .line 555
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 556
    .line 557
    .line 558
    :cond_9
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 559
    .line 560
    .line 561
    move-result v5

    .line 562
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 563
    .line 564
    .line 565
    move-result v7

    .line 566
    goto/16 :goto_d

    .line 567
    .line 568
    :pswitch_18
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    move-result-object v4

    .line 572
    check-cast v4, Ljava/util/List;

    .line 573
    .line 574
    invoke-static {v4}, Lcom/google/protobuf/B0;->c(Ljava/util/List;)I

    .line 575
    .line 576
    .line 577
    move-result v4

    .line 578
    if-lez v4, :cond_16

    .line 579
    .line 580
    if-eqz v15, :cond_a

    .line 581
    .line 582
    int-to-long v10, v10

    .line 583
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 584
    .line 585
    .line 586
    :cond_a
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 587
    .line 588
    .line 589
    move-result v5

    .line 590
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 591
    .line 592
    .line 593
    move-result v7

    .line 594
    goto/16 :goto_d

    .line 595
    .line 596
    :pswitch_19
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v4

    .line 600
    check-cast v4, Ljava/util/List;

    .line 601
    .line 602
    invoke-static {v4}, Lcom/google/protobuf/B0;->t(Ljava/util/List;)I

    .line 603
    .line 604
    .line 605
    move-result v4

    .line 606
    if-lez v4, :cond_16

    .line 607
    .line 608
    if-eqz v15, :cond_b

    .line 609
    .line 610
    int-to-long v10, v10

    .line 611
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 612
    .line 613
    .line 614
    :cond_b
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 615
    .line 616
    .line 617
    move-result v5

    .line 618
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 619
    .line 620
    .line 621
    move-result v7

    .line 622
    goto/16 :goto_d

    .line 623
    .line 624
    :pswitch_1a
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 625
    .line 626
    .line 627
    move-result-object v4

    .line 628
    check-cast v4, Ljava/util/List;

    .line 629
    .line 630
    sget-object v5, Lcom/google/protobuf/B0;->a:Ljava/lang/Class;

    .line 631
    .line 632
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 633
    .line 634
    .line 635
    move-result v4

    .line 636
    if-lez v4, :cond_16

    .line 637
    .line 638
    if-eqz v15, :cond_c

    .line 639
    .line 640
    int-to-long v10, v10

    .line 641
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 642
    .line 643
    .line 644
    :cond_c
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 645
    .line 646
    .line 647
    move-result v5

    .line 648
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 649
    .line 650
    .line 651
    move-result v7

    .line 652
    goto/16 :goto_d

    .line 653
    .line 654
    :pswitch_1b
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    move-result-object v4

    .line 658
    check-cast v4, Ljava/util/List;

    .line 659
    .line 660
    invoke-static {v4}, Lcom/google/protobuf/B0;->e(Ljava/util/List;)I

    .line 661
    .line 662
    .line 663
    move-result v4

    .line 664
    if-lez v4, :cond_16

    .line 665
    .line 666
    if-eqz v15, :cond_d

    .line 667
    .line 668
    int-to-long v10, v10

    .line 669
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 670
    .line 671
    .line 672
    :cond_d
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 673
    .line 674
    .line 675
    move-result v5

    .line 676
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 677
    .line 678
    .line 679
    move-result v7

    .line 680
    goto/16 :goto_d

    .line 681
    .line 682
    :pswitch_1c
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 683
    .line 684
    .line 685
    move-result-object v4

    .line 686
    check-cast v4, Ljava/util/List;

    .line 687
    .line 688
    invoke-static {v4}, Lcom/google/protobuf/B0;->g(Ljava/util/List;)I

    .line 689
    .line 690
    .line 691
    move-result v4

    .line 692
    if-lez v4, :cond_16

    .line 693
    .line 694
    if-eqz v15, :cond_e

    .line 695
    .line 696
    int-to-long v10, v10

    .line 697
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 698
    .line 699
    .line 700
    :cond_e
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 701
    .line 702
    .line 703
    move-result v5

    .line 704
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 705
    .line 706
    .line 707
    move-result v7

    .line 708
    goto/16 :goto_d

    .line 709
    .line 710
    :pswitch_1d
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v4

    .line 714
    check-cast v4, Ljava/util/List;

    .line 715
    .line 716
    invoke-static {v4}, Lcom/google/protobuf/B0;->i(Ljava/util/List;)I

    .line 717
    .line 718
    .line 719
    move-result v4

    .line 720
    if-lez v4, :cond_16

    .line 721
    .line 722
    if-eqz v15, :cond_f

    .line 723
    .line 724
    int-to-long v10, v10

    .line 725
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 726
    .line 727
    .line 728
    :cond_f
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 729
    .line 730
    .line 731
    move-result v5

    .line 732
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 733
    .line 734
    .line 735
    move-result v7

    .line 736
    goto/16 :goto_d

    .line 737
    .line 738
    :pswitch_1e
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    move-result-object v4

    .line 742
    check-cast v4, Ljava/util/List;

    .line 743
    .line 744
    invoke-static {v4}, Lcom/google/protobuf/B0;->v(Ljava/util/List;)I

    .line 745
    .line 746
    .line 747
    move-result v4

    .line 748
    if-lez v4, :cond_16

    .line 749
    .line 750
    if-eqz v15, :cond_10

    .line 751
    .line 752
    int-to-long v10, v10

    .line 753
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 754
    .line 755
    .line 756
    :cond_10
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 757
    .line 758
    .line 759
    move-result v5

    .line 760
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 761
    .line 762
    .line 763
    move-result v7

    .line 764
    goto/16 :goto_d

    .line 765
    .line 766
    :pswitch_1f
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 767
    .line 768
    .line 769
    move-result-object v4

    .line 770
    check-cast v4, Ljava/util/List;

    .line 771
    .line 772
    invoke-static {v4}, Lcom/google/protobuf/B0;->k(Ljava/util/List;)I

    .line 773
    .line 774
    .line 775
    move-result v4

    .line 776
    if-lez v4, :cond_16

    .line 777
    .line 778
    if-eqz v15, :cond_11

    .line 779
    .line 780
    int-to-long v10, v10

    .line 781
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 782
    .line 783
    .line 784
    :cond_11
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 785
    .line 786
    .line 787
    move-result v5

    .line 788
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 789
    .line 790
    .line 791
    move-result v7

    .line 792
    goto/16 :goto_d

    .line 793
    .line 794
    :pswitch_20
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 795
    .line 796
    .line 797
    move-result-object v4

    .line 798
    check-cast v4, Ljava/util/List;

    .line 799
    .line 800
    invoke-static {v4}, Lcom/google/protobuf/B0;->e(Ljava/util/List;)I

    .line 801
    .line 802
    .line 803
    move-result v4

    .line 804
    if-lez v4, :cond_16

    .line 805
    .line 806
    if-eqz v15, :cond_12

    .line 807
    .line 808
    int-to-long v10, v10

    .line 809
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 810
    .line 811
    .line 812
    :cond_12
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 813
    .line 814
    .line 815
    move-result v5

    .line 816
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 817
    .line 818
    .line 819
    move-result v7

    .line 820
    goto/16 :goto_d

    .line 821
    .line 822
    :pswitch_21
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 823
    .line 824
    .line 825
    move-result-object v4

    .line 826
    check-cast v4, Ljava/util/List;

    .line 827
    .line 828
    invoke-static {v4}, Lcom/google/protobuf/B0;->g(Ljava/util/List;)I

    .line 829
    .line 830
    .line 831
    move-result v4

    .line 832
    if-lez v4, :cond_16

    .line 833
    .line 834
    if-eqz v15, :cond_13

    .line 835
    .line 836
    int-to-long v10, v10

    .line 837
    invoke-virtual {v3, v1, v10, v11, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 838
    .line 839
    .line 840
    :cond_13
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 841
    .line 842
    .line 843
    move-result v5

    .line 844
    invoke-static {v4, v5, v4, v7}, LJ3/j;->a(IIII)I

    .line 845
    .line 846
    .line 847
    move-result v7

    .line 848
    goto/16 :goto_d

    .line 849
    .line 850
    :pswitch_22
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 851
    .line 852
    .line 853
    move-result-object v4

    .line 854
    check-cast v4, Ljava/util/List;

    .line 855
    .line 856
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->p(ILjava/util/List;)I

    .line 857
    .line 858
    .line 859
    move-result v4

    .line 860
    goto/16 :goto_3

    .line 861
    .line 862
    :pswitch_23
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 863
    .line 864
    .line 865
    move-result-object v4

    .line 866
    check-cast v4, Ljava/util/List;

    .line 867
    .line 868
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->n(ILjava/util/List;)I

    .line 869
    .line 870
    .line 871
    move-result v4

    .line 872
    goto/16 :goto_3

    .line 873
    .line 874
    :pswitch_24
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 875
    .line 876
    .line 877
    move-result-object v4

    .line 878
    check-cast v4, Ljava/util/List;

    .line 879
    .line 880
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->f(ILjava/util/List;)I

    .line 881
    .line 882
    .line 883
    move-result v4

    .line 884
    goto/16 :goto_3

    .line 885
    .line 886
    :pswitch_25
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    move-result-object v4

    .line 890
    check-cast v4, Ljava/util/List;

    .line 891
    .line 892
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->d(ILjava/util/List;)I

    .line 893
    .line 894
    .line 895
    move-result v4

    .line 896
    goto/16 :goto_3

    .line 897
    .line 898
    :pswitch_26
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 899
    .line 900
    .line 901
    move-result-object v4

    .line 902
    check-cast v4, Ljava/util/List;

    .line 903
    .line 904
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->b(ILjava/util/List;)I

    .line 905
    .line 906
    .line 907
    move-result v4

    .line 908
    goto/16 :goto_3

    .line 909
    .line 910
    :pswitch_27
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 911
    .line 912
    .line 913
    move-result-object v4

    .line 914
    check-cast v4, Ljava/util/List;

    .line 915
    .line 916
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->s(ILjava/util/List;)I

    .line 917
    .line 918
    .line 919
    move-result v4

    .line 920
    goto/16 :goto_3

    .line 921
    .line 922
    :pswitch_28
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 923
    .line 924
    .line 925
    move-result-object v4

    .line 926
    check-cast v4, Ljava/util/List;

    .line 927
    .line 928
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->a(ILjava/util/List;)I

    .line 929
    .line 930
    .line 931
    move-result v4

    .line 932
    goto/16 :goto_3

    .line 933
    .line 934
    :pswitch_29
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 935
    .line 936
    .line 937
    move-result-object v4

    .line 938
    check-cast v4, Ljava/util/List;

    .line 939
    .line 940
    invoke-virtual {v0, v6}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 941
    .line 942
    .line 943
    move-result-object v5

    .line 944
    invoke-static {v12, v4, v5}, Lcom/google/protobuf/B0;->m(ILjava/util/List;Lcom/google/protobuf/A0;)I

    .line 945
    .line 946
    .line 947
    move-result v4

    .line 948
    goto/16 :goto_3

    .line 949
    .line 950
    :pswitch_2a
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 951
    .line 952
    .line 953
    move-result-object v4

    .line 954
    check-cast v4, Ljava/util/List;

    .line 955
    .line 956
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->r(ILjava/util/List;)I

    .line 957
    .line 958
    .line 959
    move-result v4

    .line 960
    goto/16 :goto_3

    .line 961
    .line 962
    :pswitch_2b
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 963
    .line 964
    .line 965
    move-result-object v4

    .line 966
    check-cast v4, Ljava/util/List;

    .line 967
    .line 968
    sget-object v5, Lcom/google/protobuf/B0;->a:Ljava/lang/Class;

    .line 969
    .line 970
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 971
    .line 972
    .line 973
    move-result v4

    .line 974
    if-nez v4, :cond_14

    .line 975
    .line 976
    const/4 v5, 0x0

    .line 977
    goto :goto_c

    .line 978
    :cond_14
    invoke-static {v12}, Lcom/google/protobuf/k;->b(I)I

    .line 979
    .line 980
    .line 981
    move-result v5

    .line 982
    mul-int/2addr v5, v4

    .line 983
    :goto_c
    add-int/2addr v7, v5

    .line 984
    goto/16 :goto_d

    .line 985
    .line 986
    :pswitch_2c
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 987
    .line 988
    .line 989
    move-result-object v4

    .line 990
    check-cast v4, Ljava/util/List;

    .line 991
    .line 992
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->d(ILjava/util/List;)I

    .line 993
    .line 994
    .line 995
    move-result v4

    .line 996
    goto/16 :goto_3

    .line 997
    .line 998
    :pswitch_2d
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 999
    .line 1000
    .line 1001
    move-result-object v4

    .line 1002
    check-cast v4, Ljava/util/List;

    .line 1003
    .line 1004
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->f(ILjava/util/List;)I

    .line 1005
    .line 1006
    .line 1007
    move-result v4

    .line 1008
    goto/16 :goto_3

    .line 1009
    .line 1010
    :pswitch_2e
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v4

    .line 1014
    check-cast v4, Ljava/util/List;

    .line 1015
    .line 1016
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->h(ILjava/util/List;)I

    .line 1017
    .line 1018
    .line 1019
    move-result v4

    .line 1020
    goto/16 :goto_3

    .line 1021
    .line 1022
    :pswitch_2f
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v4

    .line 1026
    check-cast v4, Ljava/util/List;

    .line 1027
    .line 1028
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->u(ILjava/util/List;)I

    .line 1029
    .line 1030
    .line 1031
    move-result v4

    .line 1032
    goto/16 :goto_3

    .line 1033
    .line 1034
    :pswitch_30
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v4

    .line 1038
    check-cast v4, Ljava/util/List;

    .line 1039
    .line 1040
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->j(ILjava/util/List;)I

    .line 1041
    .line 1042
    .line 1043
    move-result v4

    .line 1044
    goto/16 :goto_3

    .line 1045
    .line 1046
    :pswitch_31
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v4

    .line 1050
    check-cast v4, Ljava/util/List;

    .line 1051
    .line 1052
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->d(ILjava/util/List;)I

    .line 1053
    .line 1054
    .line 1055
    move-result v4

    .line 1056
    goto/16 :goto_3

    .line 1057
    .line 1058
    :pswitch_32
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v4

    .line 1062
    check-cast v4, Ljava/util/List;

    .line 1063
    .line 1064
    invoke-static {v12, v4}, Lcom/google/protobuf/B0;->f(ILjava/util/List;)I

    .line 1065
    .line 1066
    .line 1067
    move-result v4

    .line 1068
    goto/16 :goto_3

    .line 1069
    .line 1070
    :pswitch_33
    and-int v10, v9, v16

    .line 1071
    .line 1072
    if-eqz v10, :cond_16

    .line 1073
    .line 1074
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v4

    .line 1078
    check-cast v4, Lcom/google/protobuf/g0;

    .line 1079
    .line 1080
    invoke-virtual {v0, v6}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v5

    .line 1084
    invoke-static {v12, v4, v5}, Lcom/google/protobuf/k;->j(ILcom/google/protobuf/g0;Lcom/google/protobuf/A0;)I

    .line 1085
    .line 1086
    .line 1087
    move-result v4

    .line 1088
    goto/16 :goto_3

    .line 1089
    .line 1090
    :pswitch_34
    and-int v10, v9, v16

    .line 1091
    .line 1092
    if-eqz v10, :cond_16

    .line 1093
    .line 1094
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1095
    .line 1096
    .line 1097
    move-result-wide v4

    .line 1098
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 1099
    .line 1100
    .line 1101
    move-result v10

    .line 1102
    shl-long v12, v4, v2

    .line 1103
    .line 1104
    shr-long/2addr v4, v11

    .line 1105
    xor-long/2addr v4, v12

    .line 1106
    invoke-static {v4, v5}, Lcom/google/protobuf/k;->u(J)I

    .line 1107
    .line 1108
    .line 1109
    move-result v4

    .line 1110
    goto/16 :goto_4

    .line 1111
    .line 1112
    :pswitch_35
    and-int v10, v9, v16

    .line 1113
    .line 1114
    if-eqz v10, :cond_16

    .line 1115
    .line 1116
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1117
    .line 1118
    .line 1119
    move-result v4

    .line 1120
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 1121
    .line 1122
    .line 1123
    move-result v5

    .line 1124
    shl-int/lit8 v10, v4, 0x1

    .line 1125
    .line 1126
    shr-int/lit8 v4, v4, 0x1f

    .line 1127
    .line 1128
    xor-int/2addr v4, v10

    .line 1129
    invoke-static {v4}, Lcom/google/protobuf/k;->s(I)I

    .line 1130
    .line 1131
    .line 1132
    move-result v4

    .line 1133
    goto/16 :goto_5

    .line 1134
    .line 1135
    :pswitch_36
    and-int v4, v9, v16

    .line 1136
    .line 1137
    if-eqz v4, :cond_16

    .line 1138
    .line 1139
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 1140
    .line 1141
    .line 1142
    move-result v4

    .line 1143
    goto/16 :goto_6

    .line 1144
    .line 1145
    :pswitch_37
    and-int v4, v9, v16

    .line 1146
    .line 1147
    if-eqz v4, :cond_16

    .line 1148
    .line 1149
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 1150
    .line 1151
    .line 1152
    move-result v4

    .line 1153
    goto/16 :goto_7

    .line 1154
    .line 1155
    :pswitch_38
    and-int v10, v9, v16

    .line 1156
    .line 1157
    if-eqz v10, :cond_16

    .line 1158
    .line 1159
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1160
    .line 1161
    .line 1162
    move-result v4

    .line 1163
    invoke-static {v12, v4}, Lcom/google/protobuf/k;->f(II)I

    .line 1164
    .line 1165
    .line 1166
    move-result v4

    .line 1167
    goto/16 :goto_3

    .line 1168
    .line 1169
    :pswitch_39
    and-int v10, v9, v16

    .line 1170
    .line 1171
    if-eqz v10, :cond_16

    .line 1172
    .line 1173
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1174
    .line 1175
    .line 1176
    move-result v4

    .line 1177
    invoke-static {v12, v4}, Lcom/google/protobuf/k;->r(II)I

    .line 1178
    .line 1179
    .line 1180
    move-result v4

    .line 1181
    goto/16 :goto_3

    .line 1182
    .line 1183
    :pswitch_3a
    and-int v10, v9, v16

    .line 1184
    .line 1185
    if-eqz v10, :cond_16

    .line 1186
    .line 1187
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v4

    .line 1191
    check-cast v4, Lcom/google/protobuf/h;

    .line 1192
    .line 1193
    invoke-static {v12, v4}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 1194
    .line 1195
    .line 1196
    move-result v4

    .line 1197
    goto/16 :goto_3

    .line 1198
    .line 1199
    :pswitch_3b
    and-int v10, v9, v16

    .line 1200
    .line 1201
    if-eqz v10, :cond_16

    .line 1202
    .line 1203
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v4

    .line 1207
    invoke-virtual {v0, v6}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1208
    .line 1209
    .line 1210
    move-result-object v5

    .line 1211
    invoke-static {v12, v4, v5}, Lcom/google/protobuf/B0;->l(ILjava/lang/Object;Lcom/google/protobuf/A0;)I

    .line 1212
    .line 1213
    .line 1214
    move-result v4

    .line 1215
    goto/16 :goto_3

    .line 1216
    .line 1217
    :pswitch_3c
    and-int v10, v9, v16

    .line 1218
    .line 1219
    if-eqz v10, :cond_16

    .line 1220
    .line 1221
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v4

    .line 1225
    instance-of v5, v4, Lcom/google/protobuf/h;

    .line 1226
    .line 1227
    if-eqz v5, :cond_15

    .line 1228
    .line 1229
    check-cast v4, Lcom/google/protobuf/h;

    .line 1230
    .line 1231
    invoke-static {v12, v4}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 1232
    .line 1233
    .line 1234
    move-result v4

    .line 1235
    goto/16 :goto_8

    .line 1236
    .line 1237
    :cond_15
    check-cast v4, Ljava/lang/String;

    .line 1238
    .line 1239
    invoke-static {v12}, Lcom/google/protobuf/k;->q(I)I

    .line 1240
    .line 1241
    .line 1242
    move-result v5

    .line 1243
    invoke-static {v4}, Lcom/google/protobuf/k;->p(Ljava/lang/String;)I

    .line 1244
    .line 1245
    .line 1246
    move-result v4

    .line 1247
    goto/16 :goto_9

    .line 1248
    .line 1249
    :pswitch_3d
    and-int v4, v9, v16

    .line 1250
    .line 1251
    if-eqz v4, :cond_16

    .line 1252
    .line 1253
    invoke-static {v12}, Lcom/google/protobuf/k;->b(I)I

    .line 1254
    .line 1255
    .line 1256
    move-result v4

    .line 1257
    goto/16 :goto_3

    .line 1258
    .line 1259
    :pswitch_3e
    and-int v4, v9, v16

    .line 1260
    .line 1261
    if-eqz v4, :cond_16

    .line 1262
    .line 1263
    invoke-static {v12}, Lcom/google/protobuf/k;->g(I)I

    .line 1264
    .line 1265
    .line 1266
    move-result v4

    .line 1267
    goto/16 :goto_3

    .line 1268
    .line 1269
    :pswitch_3f
    and-int v4, v9, v16

    .line 1270
    .line 1271
    if-eqz v4, :cond_16

    .line 1272
    .line 1273
    invoke-static {v12}, Lcom/google/protobuf/k;->h(I)I

    .line 1274
    .line 1275
    .line 1276
    move-result v4

    .line 1277
    goto/16 :goto_3

    .line 1278
    .line 1279
    :pswitch_40
    and-int v10, v9, v16

    .line 1280
    .line 1281
    if-eqz v10, :cond_16

    .line 1282
    .line 1283
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1284
    .line 1285
    .line 1286
    move-result v4

    .line 1287
    invoke-static {v12, v4}, Lcom/google/protobuf/k;->k(II)I

    .line 1288
    .line 1289
    .line 1290
    move-result v4

    .line 1291
    goto/16 :goto_3

    .line 1292
    .line 1293
    :pswitch_41
    and-int v10, v9, v16

    .line 1294
    .line 1295
    if-eqz v10, :cond_16

    .line 1296
    .line 1297
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1298
    .line 1299
    .line 1300
    move-result-wide v4

    .line 1301
    invoke-static {v12, v4, v5}, Lcom/google/protobuf/k;->t(IJ)I

    .line 1302
    .line 1303
    .line 1304
    move-result v4

    .line 1305
    goto/16 :goto_3

    .line 1306
    .line 1307
    :pswitch_42
    and-int v10, v9, v16

    .line 1308
    .line 1309
    if-eqz v10, :cond_16

    .line 1310
    .line 1311
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1312
    .line 1313
    .line 1314
    move-result-wide v4

    .line 1315
    invoke-static {v12, v4, v5}, Lcom/google/protobuf/k;->m(IJ)I

    .line 1316
    .line 1317
    .line 1318
    move-result v4

    .line 1319
    goto/16 :goto_3

    .line 1320
    .line 1321
    :pswitch_43
    and-int v4, v9, v16

    .line 1322
    .line 1323
    if-eqz v4, :cond_16

    .line 1324
    .line 1325
    invoke-static {v12}, Lcom/google/protobuf/k;->i(I)I

    .line 1326
    .line 1327
    .line 1328
    move-result v4

    .line 1329
    goto/16 :goto_3

    .line 1330
    .line 1331
    :pswitch_44
    and-int v4, v9, v16

    .line 1332
    .line 1333
    if-eqz v4, :cond_16

    .line 1334
    .line 1335
    invoke-static {v12}, Lcom/google/protobuf/k;->e(I)I

    .line 1336
    .line 1337
    .line 1338
    move-result v4

    .line 1339
    goto/16 :goto_3

    .line 1340
    .line 1341
    :cond_16
    :goto_d
    add-int/lit8 v6, v6, 0x3

    .line 1342
    .line 1343
    const v5, 0xfffff

    .line 1344
    .line 1345
    .line 1346
    goto/16 :goto_0

    .line 1347
    .line 1348
    :cond_17
    iget-object v2, v0, Lcom/google/protobuf/l0;->o:Lcom/google/protobuf/L0;

    .line 1349
    .line 1350
    invoke-virtual {v2, v1}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v3

    .line 1354
    invoke-virtual {v2, v3}, Lcom/google/protobuf/L0;->h(Ljava/lang/Object;)I

    .line 1355
    .line 1356
    .line 1357
    move-result v2

    .line 1358
    add-int/2addr v2, v7

    .line 1359
    iget-boolean v3, v0, Lcom/google/protobuf/l0;->f:Z

    .line 1360
    .line 1361
    if-eqz v3, :cond_18

    .line 1362
    .line 1363
    iget-object v0, v0, Lcom/google/protobuf/l0;->p:Lcom/google/protobuf/y;

    .line 1364
    .line 1365
    invoke-virtual {v0, v1}, Lcom/google/protobuf/y;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 1366
    .line 1367
    .line 1368
    move-result-object v0

    .line 1369
    invoke-virtual {v0}, Lcom/google/protobuf/D;->k()I

    .line 1370
    .line 1371
    .line 1372
    move-result v0

    .line 1373
    add-int/2addr v0, v2

    .line 1374
    return v0

    .line 1375
    :cond_18
    return v2

    .line 1376
    nop

    .line 1377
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

.method public final q(Lcom/google/protobuf/b;)I
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    move v4, v3

    .line 7
    :goto_0
    iget-object v5, p0, Lcom/google/protobuf/l0;->a:[I

    .line 8
    .line 9
    array-length v6, v5

    .line 10
    if-ge v3, v6, :cond_15

    .line 11
    .line 12
    invoke-virtual {p0, v3}, Lcom/google/protobuf/l0;->P(I)I

    .line 13
    .line 14
    .line 15
    move-result v6

    .line 16
    invoke-static {v6}, Lcom/google/protobuf/l0;->O(I)I

    .line 17
    .line 18
    .line 19
    move-result v7

    .line 20
    aget v8, v5, v3

    .line 21
    .line 22
    const v9, 0xfffff

    .line 23
    .line 24
    .line 25
    and-int/2addr v6, v9

    .line 26
    int-to-long v10, v6

    .line 27
    sget-object v6, Lcom/google/protobuf/E;->DOUBLE_LIST_PACKED:Lcom/google/protobuf/E;

    .line 28
    .line 29
    invoke-virtual {v6}, Lcom/google/protobuf/E;->e()I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-lt v7, v6, :cond_0

    .line 34
    .line 35
    sget-object v6, Lcom/google/protobuf/E;->SINT64_LIST_PACKED:Lcom/google/protobuf/E;

    .line 36
    .line 37
    invoke-virtual {v6}, Lcom/google/protobuf/E;->e()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-gt v7, v6, :cond_0

    .line 42
    .line 43
    add-int/lit8 v6, v3, 0x2

    .line 44
    .line 45
    aget v5, v5, v6

    .line 46
    .line 47
    and-int/2addr v5, v9

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    move v5, v2

    .line 50
    :goto_1
    const/16 v6, 0x3f

    .line 51
    .line 52
    iget-boolean v9, p0, Lcom/google/protobuf/l0;->i:Z

    .line 53
    .line 54
    packed-switch v7, :pswitch_data_0

    .line 55
    .line 56
    .line 57
    goto/16 :goto_c

    .line 58
    .line 59
    :pswitch_0
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-eqz v5, :cond_14

    .line 64
    .line 65
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 66
    .line 67
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    check-cast v5, Lcom/google/protobuf/g0;

    .line 72
    .line 73
    invoke-virtual {p0, v3}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-static {v8, v5, v6}, Lcom/google/protobuf/k;->j(ILcom/google/protobuf/g0;Lcom/google/protobuf/A0;)I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    :goto_2
    add-int/2addr v4, v5

    .line 82
    goto/16 :goto_c

    .line 83
    .line 84
    :pswitch_1
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-eqz v5, :cond_14

    .line 89
    .line 90
    invoke-static {v10, v11, p1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 91
    .line 92
    .line 93
    move-result-wide v9

    .line 94
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    shl-long v7, v9, v0

    .line 99
    .line 100
    shr-long/2addr v9, v6

    .line 101
    xor-long v6, v7, v9

    .line 102
    .line 103
    invoke-static {v6, v7}, Lcom/google/protobuf/k;->u(J)I

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    :goto_3
    add-int/2addr v6, v5

    .line 108
    :goto_4
    add-int/2addr v4, v6

    .line 109
    goto/16 :goto_c

    .line 110
    .line 111
    :pswitch_2
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_14

    .line 116
    .line 117
    invoke-static {v10, v11, p1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    shl-int/lit8 v7, v5, 0x1

    .line 126
    .line 127
    shr-int/lit8 v5, v5, 0x1f

    .line 128
    .line 129
    xor-int/2addr v5, v7

    .line 130
    invoke-static {v5}, Lcom/google/protobuf/k;->s(I)I

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    :goto_5
    add-int/2addr v5, v6

    .line 135
    goto :goto_2

    .line 136
    :pswitch_3
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    if-eqz v5, :cond_14

    .line 141
    .line 142
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    :goto_6
    add-int/lit8 v5, v5, 0x8

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :pswitch_4
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    if-eqz v5, :cond_14

    .line 154
    .line 155
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    :goto_7
    add-int/lit8 v5, v5, 0x4

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :pswitch_5
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    if-eqz v5, :cond_14

    .line 167
    .line 168
    invoke-static {v10, v11, p1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    invoke-static {v8, v5}, Lcom/google/protobuf/k;->f(II)I

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    goto :goto_2

    .line 177
    :pswitch_6
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v5

    .line 181
    if-eqz v5, :cond_14

    .line 182
    .line 183
    invoke-static {v10, v11, p1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    invoke-static {v8, v5}, Lcom/google/protobuf/k;->r(II)I

    .line 188
    .line 189
    .line 190
    move-result v5

    .line 191
    goto :goto_2

    .line 192
    :pswitch_7
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    if-eqz v5, :cond_14

    .line 197
    .line 198
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 199
    .line 200
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    check-cast v5, Lcom/google/protobuf/h;

    .line 205
    .line 206
    invoke-static {v8, v5}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    goto/16 :goto_2

    .line 211
    .line 212
    :pswitch_8
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v5

    .line 216
    if-eqz v5, :cond_14

    .line 217
    .line 218
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 219
    .line 220
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    invoke-virtual {p0, v3}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    invoke-static {v8, v5, v6}, Lcom/google/protobuf/B0;->l(ILjava/lang/Object;Lcom/google/protobuf/A0;)I

    .line 229
    .line 230
    .line 231
    move-result v5

    .line 232
    goto/16 :goto_2

    .line 233
    .line 234
    :pswitch_9
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v5

    .line 238
    if-eqz v5, :cond_14

    .line 239
    .line 240
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 241
    .line 242
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    instance-of v6, v5, Lcom/google/protobuf/h;

    .line 247
    .line 248
    if-eqz v6, :cond_1

    .line 249
    .line 250
    check-cast v5, Lcom/google/protobuf/h;

    .line 251
    .line 252
    invoke-static {v8, v5}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 253
    .line 254
    .line 255
    move-result v5

    .line 256
    :goto_8
    add-int/2addr v5, v4

    .line 257
    move v4, v5

    .line 258
    goto/16 :goto_c

    .line 259
    .line 260
    :cond_1
    check-cast v5, Ljava/lang/String;

    .line 261
    .line 262
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 263
    .line 264
    .line 265
    move-result v6

    .line 266
    invoke-static {v5}, Lcom/google/protobuf/k;->p(Ljava/lang/String;)I

    .line 267
    .line 268
    .line 269
    move-result v5

    .line 270
    :goto_9
    add-int/2addr v5, v6

    .line 271
    goto :goto_8

    .line 272
    :pswitch_a
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v5

    .line 276
    if-eqz v5, :cond_14

    .line 277
    .line 278
    invoke-static {v8}, Lcom/google/protobuf/k;->b(I)I

    .line 279
    .line 280
    .line 281
    move-result v5

    .line 282
    goto/16 :goto_2

    .line 283
    .line 284
    :pswitch_b
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v5

    .line 288
    if-eqz v5, :cond_14

    .line 289
    .line 290
    invoke-static {v8}, Lcom/google/protobuf/k;->g(I)I

    .line 291
    .line 292
    .line 293
    move-result v5

    .line 294
    goto/16 :goto_2

    .line 295
    .line 296
    :pswitch_c
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v5

    .line 300
    if-eqz v5, :cond_14

    .line 301
    .line 302
    invoke-static {v8}, Lcom/google/protobuf/k;->h(I)I

    .line 303
    .line 304
    .line 305
    move-result v5

    .line 306
    goto/16 :goto_2

    .line 307
    .line 308
    :pswitch_d
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v5

    .line 312
    if-eqz v5, :cond_14

    .line 313
    .line 314
    invoke-static {v10, v11, p1}, Lcom/google/protobuf/l0;->D(JLjava/lang/Object;)I

    .line 315
    .line 316
    .line 317
    move-result v5

    .line 318
    invoke-static {v8, v5}, Lcom/google/protobuf/k;->k(II)I

    .line 319
    .line 320
    .line 321
    move-result v5

    .line 322
    goto/16 :goto_2

    .line 323
    .line 324
    :pswitch_e
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v5

    .line 328
    if-eqz v5, :cond_14

    .line 329
    .line 330
    invoke-static {v10, v11, p1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 331
    .line 332
    .line 333
    move-result-wide v5

    .line 334
    invoke-static {v8, v5, v6}, Lcom/google/protobuf/k;->t(IJ)I

    .line 335
    .line 336
    .line 337
    move-result v5

    .line 338
    goto/16 :goto_2

    .line 339
    .line 340
    :pswitch_f
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v5

    .line 344
    if-eqz v5, :cond_14

    .line 345
    .line 346
    invoke-static {v10, v11, p1}, Lcom/google/protobuf/l0;->E(JLjava/lang/Object;)J

    .line 347
    .line 348
    .line 349
    move-result-wide v5

    .line 350
    invoke-static {v8, v5, v6}, Lcom/google/protobuf/k;->m(IJ)I

    .line 351
    .line 352
    .line 353
    move-result v5

    .line 354
    goto/16 :goto_2

    .line 355
    .line 356
    :pswitch_10
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    move-result v5

    .line 360
    if-eqz v5, :cond_14

    .line 361
    .line 362
    invoke-static {v8}, Lcom/google/protobuf/k;->i(I)I

    .line 363
    .line 364
    .line 365
    move-result v5

    .line 366
    goto/16 :goto_2

    .line 367
    .line 368
    :pswitch_11
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v5

    .line 372
    if-eqz v5, :cond_14

    .line 373
    .line 374
    invoke-static {v8}, Lcom/google/protobuf/k;->e(I)I

    .line 375
    .line 376
    .line 377
    move-result v5

    .line 378
    goto/16 :goto_2

    .line 379
    .line 380
    :pswitch_12
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 381
    .line 382
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v5

    .line 386
    invoke-virtual {p0, v3}, Lcom/google/protobuf/l0;->n(I)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v6

    .line 390
    iget-object v7, p0, Lcom/google/protobuf/l0;->q:Lcom/google/protobuf/Z;

    .line 391
    .line 392
    invoke-interface {v7, v5, v8, v6}, Lcom/google/protobuf/Z;->f(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    goto/16 :goto_c

    .line 396
    .line 397
    :pswitch_13
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 398
    .line 399
    .line 400
    move-result-object v5

    .line 401
    invoke-virtual {p0, v3}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 402
    .line 403
    .line 404
    move-result-object v6

    .line 405
    sget-object v7, Lcom/google/protobuf/B0;->a:Ljava/lang/Class;

    .line 406
    .line 407
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 408
    .line 409
    .line 410
    move-result v7

    .line 411
    if-nez v7, :cond_2

    .line 412
    .line 413
    move v10, v2

    .line 414
    goto :goto_b

    .line 415
    :cond_2
    move v9, v2

    .line 416
    move v10, v9

    .line 417
    :goto_a
    if-ge v9, v7, :cond_3

    .line 418
    .line 419
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v11

    .line 423
    check-cast v11, Lcom/google/protobuf/g0;

    .line 424
    .line 425
    invoke-static {v8, v11, v6}, Lcom/google/protobuf/k;->j(ILcom/google/protobuf/g0;Lcom/google/protobuf/A0;)I

    .line 426
    .line 427
    .line 428
    move-result v11

    .line 429
    add-int/2addr v10, v11

    .line 430
    add-int/2addr v9, v0

    .line 431
    goto :goto_a

    .line 432
    :cond_3
    :goto_b
    add-int/2addr v4, v10

    .line 433
    goto/16 :goto_c

    .line 434
    .line 435
    :pswitch_14
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v6

    .line 439
    check-cast v6, Ljava/util/List;

    .line 440
    .line 441
    invoke-static {v6}, Lcom/google/protobuf/B0;->q(Ljava/util/List;)I

    .line 442
    .line 443
    .line 444
    move-result v6

    .line 445
    if-lez v6, :cond_14

    .line 446
    .line 447
    if-eqz v9, :cond_4

    .line 448
    .line 449
    int-to-long v9, v5

    .line 450
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 451
    .line 452
    .line 453
    :cond_4
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 454
    .line 455
    .line 456
    move-result v5

    .line 457
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 458
    .line 459
    .line 460
    move-result v4

    .line 461
    goto/16 :goto_c

    .line 462
    .line 463
    :pswitch_15
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v6

    .line 467
    check-cast v6, Ljava/util/List;

    .line 468
    .line 469
    invoke-static {v6}, Lcom/google/protobuf/B0;->o(Ljava/util/List;)I

    .line 470
    .line 471
    .line 472
    move-result v6

    .line 473
    if-lez v6, :cond_14

    .line 474
    .line 475
    if-eqz v9, :cond_5

    .line 476
    .line 477
    int-to-long v9, v5

    .line 478
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 479
    .line 480
    .line 481
    :cond_5
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 482
    .line 483
    .line 484
    move-result v5

    .line 485
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 486
    .line 487
    .line 488
    move-result v4

    .line 489
    goto/16 :goto_c

    .line 490
    .line 491
    :pswitch_16
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v6

    .line 495
    check-cast v6, Ljava/util/List;

    .line 496
    .line 497
    invoke-static {v6}, Lcom/google/protobuf/B0;->g(Ljava/util/List;)I

    .line 498
    .line 499
    .line 500
    move-result v6

    .line 501
    if-lez v6, :cond_14

    .line 502
    .line 503
    if-eqz v9, :cond_6

    .line 504
    .line 505
    int-to-long v9, v5

    .line 506
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 507
    .line 508
    .line 509
    :cond_6
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 510
    .line 511
    .line 512
    move-result v5

    .line 513
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 514
    .line 515
    .line 516
    move-result v4

    .line 517
    goto/16 :goto_c

    .line 518
    .line 519
    :pswitch_17
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v6

    .line 523
    check-cast v6, Ljava/util/List;

    .line 524
    .line 525
    invoke-static {v6}, Lcom/google/protobuf/B0;->e(Ljava/util/List;)I

    .line 526
    .line 527
    .line 528
    move-result v6

    .line 529
    if-lez v6, :cond_14

    .line 530
    .line 531
    if-eqz v9, :cond_7

    .line 532
    .line 533
    int-to-long v9, v5

    .line 534
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 535
    .line 536
    .line 537
    :cond_7
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 538
    .line 539
    .line 540
    move-result v5

    .line 541
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 542
    .line 543
    .line 544
    move-result v4

    .line 545
    goto/16 :goto_c

    .line 546
    .line 547
    :pswitch_18
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 548
    .line 549
    .line 550
    move-result-object v6

    .line 551
    check-cast v6, Ljava/util/List;

    .line 552
    .line 553
    invoke-static {v6}, Lcom/google/protobuf/B0;->c(Ljava/util/List;)I

    .line 554
    .line 555
    .line 556
    move-result v6

    .line 557
    if-lez v6, :cond_14

    .line 558
    .line 559
    if-eqz v9, :cond_8

    .line 560
    .line 561
    int-to-long v9, v5

    .line 562
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 563
    .line 564
    .line 565
    :cond_8
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 566
    .line 567
    .line 568
    move-result v5

    .line 569
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 570
    .line 571
    .line 572
    move-result v4

    .line 573
    goto/16 :goto_c

    .line 574
    .line 575
    :pswitch_19
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 576
    .line 577
    .line 578
    move-result-object v6

    .line 579
    check-cast v6, Ljava/util/List;

    .line 580
    .line 581
    invoke-static {v6}, Lcom/google/protobuf/B0;->t(Ljava/util/List;)I

    .line 582
    .line 583
    .line 584
    move-result v6

    .line 585
    if-lez v6, :cond_14

    .line 586
    .line 587
    if-eqz v9, :cond_9

    .line 588
    .line 589
    int-to-long v9, v5

    .line 590
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 591
    .line 592
    .line 593
    :cond_9
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 594
    .line 595
    .line 596
    move-result v5

    .line 597
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 598
    .line 599
    .line 600
    move-result v4

    .line 601
    goto/16 :goto_c

    .line 602
    .line 603
    :pswitch_1a
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 604
    .line 605
    .line 606
    move-result-object v6

    .line 607
    check-cast v6, Ljava/util/List;

    .line 608
    .line 609
    sget-object v7, Lcom/google/protobuf/B0;->a:Ljava/lang/Class;

    .line 610
    .line 611
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 612
    .line 613
    .line 614
    move-result v6

    .line 615
    if-lez v6, :cond_14

    .line 616
    .line 617
    if-eqz v9, :cond_a

    .line 618
    .line 619
    int-to-long v9, v5

    .line 620
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 621
    .line 622
    .line 623
    :cond_a
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 624
    .line 625
    .line 626
    move-result v5

    .line 627
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 628
    .line 629
    .line 630
    move-result v4

    .line 631
    goto/16 :goto_c

    .line 632
    .line 633
    :pswitch_1b
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 634
    .line 635
    .line 636
    move-result-object v6

    .line 637
    check-cast v6, Ljava/util/List;

    .line 638
    .line 639
    invoke-static {v6}, Lcom/google/protobuf/B0;->e(Ljava/util/List;)I

    .line 640
    .line 641
    .line 642
    move-result v6

    .line 643
    if-lez v6, :cond_14

    .line 644
    .line 645
    if-eqz v9, :cond_b

    .line 646
    .line 647
    int-to-long v9, v5

    .line 648
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 649
    .line 650
    .line 651
    :cond_b
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 652
    .line 653
    .line 654
    move-result v5

    .line 655
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 656
    .line 657
    .line 658
    move-result v4

    .line 659
    goto/16 :goto_c

    .line 660
    .line 661
    :pswitch_1c
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 662
    .line 663
    .line 664
    move-result-object v6

    .line 665
    check-cast v6, Ljava/util/List;

    .line 666
    .line 667
    invoke-static {v6}, Lcom/google/protobuf/B0;->g(Ljava/util/List;)I

    .line 668
    .line 669
    .line 670
    move-result v6

    .line 671
    if-lez v6, :cond_14

    .line 672
    .line 673
    if-eqz v9, :cond_c

    .line 674
    .line 675
    int-to-long v9, v5

    .line 676
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 677
    .line 678
    .line 679
    :cond_c
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 680
    .line 681
    .line 682
    move-result v5

    .line 683
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 684
    .line 685
    .line 686
    move-result v4

    .line 687
    goto/16 :goto_c

    .line 688
    .line 689
    :pswitch_1d
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 690
    .line 691
    .line 692
    move-result-object v6

    .line 693
    check-cast v6, Ljava/util/List;

    .line 694
    .line 695
    invoke-static {v6}, Lcom/google/protobuf/B0;->i(Ljava/util/List;)I

    .line 696
    .line 697
    .line 698
    move-result v6

    .line 699
    if-lez v6, :cond_14

    .line 700
    .line 701
    if-eqz v9, :cond_d

    .line 702
    .line 703
    int-to-long v9, v5

    .line 704
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 705
    .line 706
    .line 707
    :cond_d
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 708
    .line 709
    .line 710
    move-result v5

    .line 711
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 712
    .line 713
    .line 714
    move-result v4

    .line 715
    goto/16 :goto_c

    .line 716
    .line 717
    :pswitch_1e
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 718
    .line 719
    .line 720
    move-result-object v6

    .line 721
    check-cast v6, Ljava/util/List;

    .line 722
    .line 723
    invoke-static {v6}, Lcom/google/protobuf/B0;->v(Ljava/util/List;)I

    .line 724
    .line 725
    .line 726
    move-result v6

    .line 727
    if-lez v6, :cond_14

    .line 728
    .line 729
    if-eqz v9, :cond_e

    .line 730
    .line 731
    int-to-long v9, v5

    .line 732
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 733
    .line 734
    .line 735
    :cond_e
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 736
    .line 737
    .line 738
    move-result v5

    .line 739
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 740
    .line 741
    .line 742
    move-result v4

    .line 743
    goto/16 :goto_c

    .line 744
    .line 745
    :pswitch_1f
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    move-result-object v6

    .line 749
    check-cast v6, Ljava/util/List;

    .line 750
    .line 751
    invoke-static {v6}, Lcom/google/protobuf/B0;->k(Ljava/util/List;)I

    .line 752
    .line 753
    .line 754
    move-result v6

    .line 755
    if-lez v6, :cond_14

    .line 756
    .line 757
    if-eqz v9, :cond_f

    .line 758
    .line 759
    int-to-long v9, v5

    .line 760
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 761
    .line 762
    .line 763
    :cond_f
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 764
    .line 765
    .line 766
    move-result v5

    .line 767
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 768
    .line 769
    .line 770
    move-result v4

    .line 771
    goto/16 :goto_c

    .line 772
    .line 773
    :pswitch_20
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 774
    .line 775
    .line 776
    move-result-object v6

    .line 777
    check-cast v6, Ljava/util/List;

    .line 778
    .line 779
    invoke-static {v6}, Lcom/google/protobuf/B0;->e(Ljava/util/List;)I

    .line 780
    .line 781
    .line 782
    move-result v6

    .line 783
    if-lez v6, :cond_14

    .line 784
    .line 785
    if-eqz v9, :cond_10

    .line 786
    .line 787
    int-to-long v9, v5

    .line 788
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 789
    .line 790
    .line 791
    :cond_10
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 792
    .line 793
    .line 794
    move-result v5

    .line 795
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 796
    .line 797
    .line 798
    move-result v4

    .line 799
    goto/16 :goto_c

    .line 800
    .line 801
    :pswitch_21
    invoke-virtual {v1, p1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 802
    .line 803
    .line 804
    move-result-object v6

    .line 805
    check-cast v6, Ljava/util/List;

    .line 806
    .line 807
    invoke-static {v6}, Lcom/google/protobuf/B0;->g(Ljava/util/List;)I

    .line 808
    .line 809
    .line 810
    move-result v6

    .line 811
    if-lez v6, :cond_14

    .line 812
    .line 813
    if-eqz v9, :cond_11

    .line 814
    .line 815
    int-to-long v9, v5

    .line 816
    invoke-virtual {v1, p1, v9, v10, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 817
    .line 818
    .line 819
    :cond_11
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 820
    .line 821
    .line 822
    move-result v5

    .line 823
    invoke-static {v6, v5, v6, v4}, LJ3/j;->a(IIII)I

    .line 824
    .line 825
    .line 826
    move-result v4

    .line 827
    goto/16 :goto_c

    .line 828
    .line 829
    :pswitch_22
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 830
    .line 831
    .line 832
    move-result-object v5

    .line 833
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->p(ILjava/util/List;)I

    .line 834
    .line 835
    .line 836
    move-result v5

    .line 837
    goto/16 :goto_2

    .line 838
    .line 839
    :pswitch_23
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 840
    .line 841
    .line 842
    move-result-object v5

    .line 843
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->n(ILjava/util/List;)I

    .line 844
    .line 845
    .line 846
    move-result v5

    .line 847
    goto/16 :goto_2

    .line 848
    .line 849
    :pswitch_24
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 850
    .line 851
    .line 852
    move-result-object v5

    .line 853
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->f(ILjava/util/List;)I

    .line 854
    .line 855
    .line 856
    move-result v5

    .line 857
    goto/16 :goto_2

    .line 858
    .line 859
    :pswitch_25
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 860
    .line 861
    .line 862
    move-result-object v5

    .line 863
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->d(ILjava/util/List;)I

    .line 864
    .line 865
    .line 866
    move-result v5

    .line 867
    goto/16 :goto_2

    .line 868
    .line 869
    :pswitch_26
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 870
    .line 871
    .line 872
    move-result-object v5

    .line 873
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->b(ILjava/util/List;)I

    .line 874
    .line 875
    .line 876
    move-result v5

    .line 877
    goto/16 :goto_2

    .line 878
    .line 879
    :pswitch_27
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 880
    .line 881
    .line 882
    move-result-object v5

    .line 883
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->s(ILjava/util/List;)I

    .line 884
    .line 885
    .line 886
    move-result v5

    .line 887
    goto/16 :goto_2

    .line 888
    .line 889
    :pswitch_28
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 890
    .line 891
    .line 892
    move-result-object v5

    .line 893
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->a(ILjava/util/List;)I

    .line 894
    .line 895
    .line 896
    move-result v5

    .line 897
    goto/16 :goto_2

    .line 898
    .line 899
    :pswitch_29
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 900
    .line 901
    .line 902
    move-result-object v5

    .line 903
    invoke-virtual {p0, v3}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 904
    .line 905
    .line 906
    move-result-object v6

    .line 907
    invoke-static {v8, v5, v6}, Lcom/google/protobuf/B0;->m(ILjava/util/List;Lcom/google/protobuf/A0;)I

    .line 908
    .line 909
    .line 910
    move-result v5

    .line 911
    goto/16 :goto_2

    .line 912
    .line 913
    :pswitch_2a
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 914
    .line 915
    .line 916
    move-result-object v5

    .line 917
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->r(ILjava/util/List;)I

    .line 918
    .line 919
    .line 920
    move-result v5

    .line 921
    goto/16 :goto_2

    .line 922
    .line 923
    :pswitch_2b
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 924
    .line 925
    .line 926
    move-result-object v5

    .line 927
    sget-object v6, Lcom/google/protobuf/B0;->a:Ljava/lang/Class;

    .line 928
    .line 929
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 930
    .line 931
    .line 932
    move-result v5

    .line 933
    if-nez v5, :cond_12

    .line 934
    .line 935
    move v6, v2

    .line 936
    goto/16 :goto_4

    .line 937
    .line 938
    :cond_12
    invoke-static {v8}, Lcom/google/protobuf/k;->b(I)I

    .line 939
    .line 940
    .line 941
    move-result v6

    .line 942
    mul-int/2addr v6, v5

    .line 943
    goto/16 :goto_4

    .line 944
    .line 945
    :pswitch_2c
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 946
    .line 947
    .line 948
    move-result-object v5

    .line 949
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->d(ILjava/util/List;)I

    .line 950
    .line 951
    .line 952
    move-result v5

    .line 953
    goto/16 :goto_2

    .line 954
    .line 955
    :pswitch_2d
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 956
    .line 957
    .line 958
    move-result-object v5

    .line 959
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->f(ILjava/util/List;)I

    .line 960
    .line 961
    .line 962
    move-result v5

    .line 963
    goto/16 :goto_2

    .line 964
    .line 965
    :pswitch_2e
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 966
    .line 967
    .line 968
    move-result-object v5

    .line 969
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->h(ILjava/util/List;)I

    .line 970
    .line 971
    .line 972
    move-result v5

    .line 973
    goto/16 :goto_2

    .line 974
    .line 975
    :pswitch_2f
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 976
    .line 977
    .line 978
    move-result-object v5

    .line 979
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->u(ILjava/util/List;)I

    .line 980
    .line 981
    .line 982
    move-result v5

    .line 983
    goto/16 :goto_2

    .line 984
    .line 985
    :pswitch_30
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 986
    .line 987
    .line 988
    move-result-object v5

    .line 989
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->j(ILjava/util/List;)I

    .line 990
    .line 991
    .line 992
    move-result v5

    .line 993
    goto/16 :goto_2

    .line 994
    .line 995
    :pswitch_31
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 996
    .line 997
    .line 998
    move-result-object v5

    .line 999
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->d(ILjava/util/List;)I

    .line 1000
    .line 1001
    .line 1002
    move-result v5

    .line 1003
    goto/16 :goto_2

    .line 1004
    .line 1005
    :pswitch_32
    invoke-static {p1, v10, v11}, Lcom/google/protobuf/l0;->u(Lcom/google/protobuf/b;J)Ljava/util/List;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v5

    .line 1009
    invoke-static {v8, v5}, Lcom/google/protobuf/B0;->f(ILjava/util/List;)I

    .line 1010
    .line 1011
    .line 1012
    move-result v5

    .line 1013
    goto/16 :goto_2

    .line 1014
    .line 1015
    :pswitch_33
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1016
    .line 1017
    .line 1018
    move-result v5

    .line 1019
    if-eqz v5, :cond_14

    .line 1020
    .line 1021
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1022
    .line 1023
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v5

    .line 1027
    check-cast v5, Lcom/google/protobuf/g0;

    .line 1028
    .line 1029
    invoke-virtual {p0, v3}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v6

    .line 1033
    invoke-static {v8, v5, v6}, Lcom/google/protobuf/k;->j(ILcom/google/protobuf/g0;Lcom/google/protobuf/A0;)I

    .line 1034
    .line 1035
    .line 1036
    move-result v5

    .line 1037
    goto/16 :goto_2

    .line 1038
    .line 1039
    :pswitch_34
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1040
    .line 1041
    .line 1042
    move-result v5

    .line 1043
    if-eqz v5, :cond_14

    .line 1044
    .line 1045
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1046
    .line 1047
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 1048
    .line 1049
    .line 1050
    move-result-wide v9

    .line 1051
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 1052
    .line 1053
    .line 1054
    move-result v5

    .line 1055
    shl-long v7, v9, v0

    .line 1056
    .line 1057
    shr-long/2addr v9, v6

    .line 1058
    xor-long v6, v7, v9

    .line 1059
    .line 1060
    invoke-static {v6, v7}, Lcom/google/protobuf/k;->u(J)I

    .line 1061
    .line 1062
    .line 1063
    move-result v6

    .line 1064
    goto/16 :goto_3

    .line 1065
    .line 1066
    :pswitch_35
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1067
    .line 1068
    .line 1069
    move-result v5

    .line 1070
    if-eqz v5, :cond_14

    .line 1071
    .line 1072
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1073
    .line 1074
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 1075
    .line 1076
    .line 1077
    move-result v5

    .line 1078
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 1079
    .line 1080
    .line 1081
    move-result v6

    .line 1082
    shl-int/lit8 v7, v5, 0x1

    .line 1083
    .line 1084
    shr-int/lit8 v5, v5, 0x1f

    .line 1085
    .line 1086
    xor-int/2addr v5, v7

    .line 1087
    invoke-static {v5}, Lcom/google/protobuf/k;->s(I)I

    .line 1088
    .line 1089
    .line 1090
    move-result v5

    .line 1091
    goto/16 :goto_5

    .line 1092
    .line 1093
    :pswitch_36
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1094
    .line 1095
    .line 1096
    move-result v5

    .line 1097
    if-eqz v5, :cond_14

    .line 1098
    .line 1099
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 1100
    .line 1101
    .line 1102
    move-result v5

    .line 1103
    goto/16 :goto_6

    .line 1104
    .line 1105
    :pswitch_37
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1106
    .line 1107
    .line 1108
    move-result v5

    .line 1109
    if-eqz v5, :cond_14

    .line 1110
    .line 1111
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 1112
    .line 1113
    .line 1114
    move-result v5

    .line 1115
    goto/16 :goto_7

    .line 1116
    .line 1117
    :pswitch_38
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1118
    .line 1119
    .line 1120
    move-result v5

    .line 1121
    if-eqz v5, :cond_14

    .line 1122
    .line 1123
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1124
    .line 1125
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 1126
    .line 1127
    .line 1128
    move-result v5

    .line 1129
    invoke-static {v8, v5}, Lcom/google/protobuf/k;->f(II)I

    .line 1130
    .line 1131
    .line 1132
    move-result v5

    .line 1133
    goto/16 :goto_2

    .line 1134
    .line 1135
    :pswitch_39
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1136
    .line 1137
    .line 1138
    move-result v5

    .line 1139
    if-eqz v5, :cond_14

    .line 1140
    .line 1141
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1142
    .line 1143
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 1144
    .line 1145
    .line 1146
    move-result v5

    .line 1147
    invoke-static {v8, v5}, Lcom/google/protobuf/k;->r(II)I

    .line 1148
    .line 1149
    .line 1150
    move-result v5

    .line 1151
    goto/16 :goto_2

    .line 1152
    .line 1153
    :pswitch_3a
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1154
    .line 1155
    .line 1156
    move-result v5

    .line 1157
    if-eqz v5, :cond_14

    .line 1158
    .line 1159
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1160
    .line 1161
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v5

    .line 1165
    check-cast v5, Lcom/google/protobuf/h;

    .line 1166
    .line 1167
    invoke-static {v8, v5}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 1168
    .line 1169
    .line 1170
    move-result v5

    .line 1171
    goto/16 :goto_2

    .line 1172
    .line 1173
    :pswitch_3b
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1174
    .line 1175
    .line 1176
    move-result v5

    .line 1177
    if-eqz v5, :cond_14

    .line 1178
    .line 1179
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1180
    .line 1181
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v5

    .line 1185
    invoke-virtual {p0, v3}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1186
    .line 1187
    .line 1188
    move-result-object v6

    .line 1189
    invoke-static {v8, v5, v6}, Lcom/google/protobuf/B0;->l(ILjava/lang/Object;Lcom/google/protobuf/A0;)I

    .line 1190
    .line 1191
    .line 1192
    move-result v5

    .line 1193
    goto/16 :goto_2

    .line 1194
    .line 1195
    :pswitch_3c
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1196
    .line 1197
    .line 1198
    move-result v5

    .line 1199
    if-eqz v5, :cond_14

    .line 1200
    .line 1201
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1202
    .line 1203
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v5

    .line 1207
    instance-of v6, v5, Lcom/google/protobuf/h;

    .line 1208
    .line 1209
    if-eqz v6, :cond_13

    .line 1210
    .line 1211
    check-cast v5, Lcom/google/protobuf/h;

    .line 1212
    .line 1213
    invoke-static {v8, v5}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 1214
    .line 1215
    .line 1216
    move-result v5

    .line 1217
    goto/16 :goto_8

    .line 1218
    .line 1219
    :cond_13
    check-cast v5, Ljava/lang/String;

    .line 1220
    .line 1221
    invoke-static {v8}, Lcom/google/protobuf/k;->q(I)I

    .line 1222
    .line 1223
    .line 1224
    move-result v6

    .line 1225
    invoke-static {v5}, Lcom/google/protobuf/k;->p(Ljava/lang/String;)I

    .line 1226
    .line 1227
    .line 1228
    move-result v5

    .line 1229
    goto/16 :goto_9

    .line 1230
    .line 1231
    :pswitch_3d
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1232
    .line 1233
    .line 1234
    move-result v5

    .line 1235
    if-eqz v5, :cond_14

    .line 1236
    .line 1237
    invoke-static {v8}, Lcom/google/protobuf/k;->b(I)I

    .line 1238
    .line 1239
    .line 1240
    move-result v5

    .line 1241
    goto/16 :goto_2

    .line 1242
    .line 1243
    :pswitch_3e
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1244
    .line 1245
    .line 1246
    move-result v5

    .line 1247
    if-eqz v5, :cond_14

    .line 1248
    .line 1249
    invoke-static {v8}, Lcom/google/protobuf/k;->g(I)I

    .line 1250
    .line 1251
    .line 1252
    move-result v5

    .line 1253
    goto/16 :goto_2

    .line 1254
    .line 1255
    :pswitch_3f
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1256
    .line 1257
    .line 1258
    move-result v5

    .line 1259
    if-eqz v5, :cond_14

    .line 1260
    .line 1261
    invoke-static {v8}, Lcom/google/protobuf/k;->h(I)I

    .line 1262
    .line 1263
    .line 1264
    move-result v5

    .line 1265
    goto/16 :goto_2

    .line 1266
    .line 1267
    :pswitch_40
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1268
    .line 1269
    .line 1270
    move-result v5

    .line 1271
    if-eqz v5, :cond_14

    .line 1272
    .line 1273
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1274
    .line 1275
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 1276
    .line 1277
    .line 1278
    move-result v5

    .line 1279
    invoke-static {v8, v5}, Lcom/google/protobuf/k;->k(II)I

    .line 1280
    .line 1281
    .line 1282
    move-result v5

    .line 1283
    goto/16 :goto_2

    .line 1284
    .line 1285
    :pswitch_41
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1286
    .line 1287
    .line 1288
    move-result v5

    .line 1289
    if-eqz v5, :cond_14

    .line 1290
    .line 1291
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1292
    .line 1293
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 1294
    .line 1295
    .line 1296
    move-result-wide v5

    .line 1297
    invoke-static {v8, v5, v6}, Lcom/google/protobuf/k;->t(IJ)I

    .line 1298
    .line 1299
    .line 1300
    move-result v5

    .line 1301
    goto/16 :goto_2

    .line 1302
    .line 1303
    :pswitch_42
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1304
    .line 1305
    .line 1306
    move-result v5

    .line 1307
    if-eqz v5, :cond_14

    .line 1308
    .line 1309
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1310
    .line 1311
    invoke-virtual {v5, v10, v11, p1}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 1312
    .line 1313
    .line 1314
    move-result-wide v5

    .line 1315
    invoke-static {v8, v5, v6}, Lcom/google/protobuf/k;->m(IJ)I

    .line 1316
    .line 1317
    .line 1318
    move-result v5

    .line 1319
    goto/16 :goto_2

    .line 1320
    .line 1321
    :pswitch_43
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1322
    .line 1323
    .line 1324
    move-result v5

    .line 1325
    if-eqz v5, :cond_14

    .line 1326
    .line 1327
    invoke-static {v8}, Lcom/google/protobuf/k;->i(I)I

    .line 1328
    .line 1329
    .line 1330
    move-result v5

    .line 1331
    goto/16 :goto_2

    .line 1332
    .line 1333
    :pswitch_44
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 1334
    .line 1335
    .line 1336
    move-result v5

    .line 1337
    if-eqz v5, :cond_14

    .line 1338
    .line 1339
    invoke-static {v8}, Lcom/google/protobuf/k;->e(I)I

    .line 1340
    .line 1341
    .line 1342
    move-result v5

    .line 1343
    goto/16 :goto_2

    .line 1344
    .line 1345
    :cond_14
    :goto_c
    add-int/lit8 v3, v3, 0x3

    .line 1346
    .line 1347
    goto/16 :goto_0

    .line 1348
    .line 1349
    :cond_15
    iget-object p0, p0, Lcom/google/protobuf/l0;->o:Lcom/google/protobuf/L0;

    .line 1350
    .line 1351
    invoke-virtual {p0, p1}, Lcom/google/protobuf/L0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1352
    .line 1353
    .line 1354
    move-result-object p1

    .line 1355
    invoke-virtual {p0, p1}, Lcom/google/protobuf/L0;->h(Ljava/lang/Object;)I

    .line 1356
    .line 1357
    .line 1358
    move-result p0

    .line 1359
    add-int/2addr p0, v4

    .line 1360
    return p0

    .line 1361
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

.method public final r(ILjava/lang/Object;)Z
    .locals 6

    .line 1
    add-int/lit8 v0, p1, 0x2

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/l0;->a:[I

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
    invoke-virtual {p0, p1}, Lcom/google/protobuf/l0;->P(I)I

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
    invoke-static {p0}, Lcom/google/protobuf/l0;->O(I)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    const-wide/16 v2, 0x0

    .line 33
    .line 34
    packed-switch p0, :pswitch_data_0

    .line 35
    .line 36
    .line 37
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :pswitch_0
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 44
    .line 45
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_3

    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :pswitch_1
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 54
    .line 55
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 56
    .line 57
    .line 58
    move-result-wide p0

    .line 59
    cmp-long p0, p0, v2

    .line 60
    .line 61
    if-eqz p0, :cond_3

    .line 62
    .line 63
    goto/16 :goto_0

    .line 64
    .line 65
    :pswitch_2
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 66
    .line 67
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-eqz p0, :cond_3

    .line 72
    .line 73
    goto/16 :goto_0

    .line 74
    .line 75
    :pswitch_3
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 76
    .line 77
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 78
    .line 79
    .line 80
    move-result-wide p0

    .line 81
    cmp-long p0, p0, v2

    .line 82
    .line 83
    if-eqz p0, :cond_3

    .line 84
    .line 85
    goto/16 :goto_0

    .line 86
    .line 87
    :pswitch_4
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 88
    .line 89
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    if-eqz p0, :cond_3

    .line 94
    .line 95
    goto/16 :goto_0

    .line 96
    .line 97
    :pswitch_5
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 98
    .line 99
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-eqz p0, :cond_3

    .line 104
    .line 105
    goto/16 :goto_0

    .line 106
    .line 107
    :pswitch_6
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 108
    .line 109
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    if-eqz p0, :cond_3

    .line 114
    .line 115
    goto/16 :goto_0

    .line 116
    .line 117
    :pswitch_7
    sget-object p0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    .line 118
    .line 119
    sget-object p1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 120
    .line 121
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p0, p1}, Lcom/google/protobuf/h$h;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    xor-int/2addr p0, v5

    .line 130
    return p0

    .line 131
    :pswitch_8
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 132
    .line 133
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    if-eqz p0, :cond_3

    .line 138
    .line 139
    goto/16 :goto_0

    .line 140
    .line 141
    :pswitch_9
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 142
    .line 143
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    instance-of p1, p0, Ljava/lang/String;

    .line 148
    .line 149
    if-eqz p1, :cond_0

    .line 150
    .line 151
    check-cast p0, Ljava/lang/String;

    .line 152
    .line 153
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    xor-int/2addr p0, v5

    .line 158
    return p0

    .line 159
    :cond_0
    instance-of p1, p0, Lcom/google/protobuf/h;

    .line 160
    .line 161
    if-eqz p1, :cond_1

    .line 162
    .line 163
    sget-object p1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    .line 164
    .line 165
    invoke-virtual {p1, p0}, Lcom/google/protobuf/h$h;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result p0

    .line 169
    xor-int/2addr p0, v5

    .line 170
    return p0

    .line 171
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 172
    .line 173
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 174
    .line 175
    .line 176
    throw p0

    .line 177
    :pswitch_a
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 178
    .line 179
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->d(JLjava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result p0

    .line 183
    return p0

    .line 184
    :pswitch_b
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 185
    .line 186
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    if-eqz p0, :cond_3

    .line 191
    .line 192
    goto :goto_0

    .line 193
    :pswitch_c
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 194
    .line 195
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 196
    .line 197
    .line 198
    move-result-wide p0

    .line 199
    cmp-long p0, p0, v2

    .line 200
    .line 201
    if-eqz p0, :cond_3

    .line 202
    .line 203
    goto :goto_0

    .line 204
    :pswitch_d
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 205
    .line 206
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 207
    .line 208
    .line 209
    move-result p0

    .line 210
    if-eqz p0, :cond_3

    .line 211
    .line 212
    goto :goto_0

    .line 213
    :pswitch_e
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 214
    .line 215
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 216
    .line 217
    .line 218
    move-result-wide p0

    .line 219
    cmp-long p0, p0, v2

    .line 220
    .line 221
    if-eqz p0, :cond_3

    .line 222
    .line 223
    goto :goto_0

    .line 224
    :pswitch_f
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 225
    .line 226
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->j(JLjava/lang/Object;)J

    .line 227
    .line 228
    .line 229
    move-result-wide p0

    .line 230
    cmp-long p0, p0, v2

    .line 231
    .line 232
    if-eqz p0, :cond_3

    .line 233
    .line 234
    goto :goto_0

    .line 235
    :pswitch_10
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 236
    .line 237
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->h(JLjava/lang/Object;)F

    .line 238
    .line 239
    .line 240
    move-result p0

    .line 241
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 242
    .line 243
    .line 244
    move-result p0

    .line 245
    if-eqz p0, :cond_3

    .line 246
    .line 247
    goto :goto_0

    .line 248
    :pswitch_11
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 249
    .line 250
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/protobuf/R0$e;->g(JLjava/lang/Object;)D

    .line 251
    .line 252
    .line 253
    move-result-wide p0

    .line 254
    invoke-static {p0, p1}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 255
    .line 256
    .line 257
    move-result-wide p0

    .line 258
    cmp-long p0, p0, v2

    .line 259
    .line 260
    if-eqz p0, :cond_3

    .line 261
    .line 262
    goto :goto_0

    .line 263
    :cond_2
    ushr-int/lit8 p0, v0, 0x14

    .line 264
    .line 265
    shl-int p0, v5, p0

    .line 266
    .line 267
    sget-object p1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 268
    .line 269
    invoke-virtual {p1, v2, v3, p2}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

    .line 270
    .line 271
    .line 272
    move-result p1

    .line 273
    and-int/2addr p0, p1

    .line 274
    if-eqz p0, :cond_3

    .line 275
    .line 276
    :goto_0
    return v5

    .line 277
    :cond_3
    const/4 p0, 0x0

    .line 278
    return p0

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

.method public final t(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    add-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/l0;->a:[I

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
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1, p3}, Lcom/google/protobuf/R0$e;->i(JLjava/lang/Object;)I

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

.method public final v(Lcom/google/protobuf/L0;Lcom/google/protobuf/y;Ljava/lang/Object;Lcom/google/protobuf/y0;Lcom/google/protobuf/x;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            "ET::",
            "Lcom/google/protobuf/D$c<",
            "TET;>;>(",
            "Lcom/google/protobuf/L0<",
            "TUT;TUB;>;",
            "Lcom/google/protobuf/y<",
            "TET;>;TT;",
            "Lcom/google/protobuf/y0;",
            "Lcom/google/protobuf/x;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v5, p5

    .line 6
    .line 7
    iget-object v8, v1, Lcom/google/protobuf/l0;->j:[I

    .line 8
    .line 9
    iget v9, v1, Lcom/google/protobuf/l0;->l:I

    .line 10
    .line 11
    iget v10, v1, Lcom/google/protobuf/l0;->k:I

    .line 12
    .line 13
    const/4 v11, 0x0

    .line 14
    move-object/from16 v6, p4

    .line 15
    .line 16
    move-object v4, v11

    .line 17
    :goto_0
    :try_start_0
    invoke-interface {v6}, Lcom/google/protobuf/y0;->A()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v1, v2}, Lcom/google/protobuf/l0;->F(I)I

    .line 22
    .line 23
    .line 24
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_17

    .line 25
    if-gez v3, :cond_8

    .line 26
    .line 27
    const v3, 0x7fffffff

    .line 28
    .line 29
    .line 30
    if-ne v2, v3, :cond_1

    .line 31
    .line 32
    :goto_1
    if-ge v10, v9, :cond_0

    .line 33
    .line 34
    aget v3, v8, v10

    .line 35
    .line 36
    move-object/from16 v6, p3

    .line 37
    .line 38
    move-object/from16 v5, p1

    .line 39
    .line 40
    move-object/from16 v2, p3

    .line 41
    .line 42
    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/l0;->l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/L0;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    move-object v12, v4

    .line 46
    move-object v3, v5

    .line 47
    move-object v4, v2

    .line 48
    add-int/lit8 v10, v10, 0x1

    .line 49
    .line 50
    move-object v4, v12

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    move-object/from16 v3, p1

    .line 53
    .line 54
    move-object v12, v4

    .line 55
    move-object/from16 v4, p3

    .line 56
    .line 57
    if-eqz v12, :cond_15

    .line 58
    .line 59
    invoke-virtual {v3, v4, v12}, Lcom/google/protobuf/L0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_28

    .line 63
    .line 64
    :cond_1
    move-object/from16 v3, p1

    .line 65
    .line 66
    move-object v12, v4

    .line 67
    move-object/from16 v4, p3

    .line 68
    .line 69
    :try_start_1
    iget-boolean v7, v1, Lcom/google/protobuf/l0;->f:Z

    .line 70
    .line 71
    if-nez v7, :cond_2

    .line 72
    .line 73
    move-object v2, v11

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    iget-object v7, v1, Lcom/google/protobuf/l0;->e:Lcom/google/protobuf/g0;

    .line 76
    .line 77
    invoke-virtual {v0, v5, v7, v2}, Lcom/google/protobuf/y;->b(Lcom/google/protobuf/x;Lcom/google/protobuf/g0;I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    :goto_2
    if-nez v2, :cond_7

    .line 82
    .line 83
    invoke-virtual {v3, v6}, Lcom/google/protobuf/L0;->p(Lcom/google/protobuf/y0;)Z

    .line 84
    .line 85
    .line 86
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 87
    if-eqz v2, :cond_3

    .line 88
    .line 89
    :try_start_2
    invoke-interface {v6}, Lcom/google/protobuf/y0;->D()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_5

    .line 94
    .line 95
    :goto_3
    move-object v4, v12

    .line 96
    goto :goto_0

    .line 97
    :catchall_0
    move-exception v0

    .line 98
    move-object v5, v3

    .line 99
    move-object v2, v4

    .line 100
    :goto_4
    move/from16 v16, v10

    .line 101
    .line 102
    :goto_5
    move-object v4, v12

    .line 103
    goto/16 :goto_2a

    .line 104
    .line 105
    :cond_3
    if-nez v12, :cond_4

    .line 106
    .line 107
    invoke-virtual {v3, v4}, Lcom/google/protobuf/L0;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 111
    move-object v12, v2

    .line 112
    :cond_4
    :try_start_3
    invoke-virtual {v3, v12, v6}, Lcom/google/protobuf/L0;->l(Ljava/lang/Object;Lcom/google/protobuf/y0;)Z

    .line 113
    .line 114
    .line 115
    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 116
    if-eqz v2, :cond_5

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :goto_6
    if-ge v10, v9, :cond_6

    .line 120
    .line 121
    aget v3, v8, v10

    .line 122
    .line 123
    move-object/from16 v6, p3

    .line 124
    .line 125
    move-object/from16 v5, p1

    .line 126
    .line 127
    move-object/from16 v2, p3

    .line 128
    .line 129
    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/l0;->l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/L0;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    move-object v7, v2

    .line 133
    move-object v12, v4

    .line 134
    move-object v4, v5

    .line 135
    add-int/lit8 v10, v10, 0x1

    .line 136
    .line 137
    move-object v3, v4

    .line 138
    :cond_5
    move-object v4, v12

    .line 139
    goto :goto_6

    .line 140
    :cond_6
    move-object/from16 v7, p3

    .line 141
    .line 142
    move-object v12, v4

    .line 143
    move-object v4, v3

    .line 144
    if-eqz v12, :cond_15

    .line 145
    .line 146
    invoke-virtual {v4, v7, v12}, Lcom/google/protobuf/L0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    goto/16 :goto_28

    .line 150
    .line 151
    :catchall_1
    move-exception v0

    .line 152
    move-object v7, v4

    .line 153
    move-object v4, v3

    .line 154
    :goto_7
    move-object v5, v4

    .line 155
    move-object v2, v7

    .line 156
    goto :goto_4

    .line 157
    :cond_7
    move-object v7, v4

    .line 158
    move-object v4, v3

    .line 159
    :try_start_4
    invoke-virtual/range {p2 .. p3}, Lcom/google/protobuf/y;->d(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, v2}, Lcom/google/protobuf/y;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    throw v11

    .line 166
    :catchall_2
    move-exception v0

    .line 167
    goto :goto_7

    .line 168
    :cond_8
    move-object/from16 v7, p3

    .line 169
    .line 170
    move-object v12, v4

    .line 171
    move-object/from16 v4, p1

    .line 172
    .line 173
    invoke-virtual {v1, v3}, Lcom/google/protobuf/l0;->P(I)I

    .line 174
    .line 175
    .line 176
    move-result v13
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 177
    :try_start_5
    invoke-static {v13}, Lcom/google/protobuf/l0;->O(I)I

    .line 178
    .line 179
    .line 180
    move-result v14
    :try_end_5
    .catch Lcom/google/protobuf/L$a; {:try_start_5 .. :try_end_5} :catch_12
    .catchall {:try_start_5 .. :try_end_5} :catchall_14

    .line 181
    iget-object v15, v1, Lcom/google/protobuf/l0;->n:Lcom/google/protobuf/S;

    .line 182
    .line 183
    packed-switch v14, :pswitch_data_0

    .line 184
    .line 185
    .line 186
    if-nez v12, :cond_9

    .line 187
    .line 188
    :try_start_6
    invoke-virtual {v4, v7}, Lcom/google/protobuf/L0;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v2
    :try_end_6
    .catch Lcom/google/protobuf/L$a; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 192
    move-object v12, v2

    .line 193
    goto :goto_9

    .line 194
    :catch_0
    move-object v14, v4

    .line 195
    :catch_1
    move-object v13, v5

    .line 196
    move-object v2, v7

    .line 197
    move/from16 v16, v10

    .line 198
    .line 199
    move-object/from16 v17, v11

    .line 200
    .line 201
    move-object v4, v12

    .line 202
    :goto_8
    move-object v10, v1

    .line 203
    move-object v11, v6

    .line 204
    goto/16 :goto_23

    .line 205
    .line 206
    :cond_9
    :goto_9
    :try_start_7
    invoke-virtual {v4, v12, v6}, Lcom/google/protobuf/L0;->l(Ljava/lang/Object;Lcom/google/protobuf/y0;)Z

    .line 207
    .line 208
    .line 209
    move-result v2
    :try_end_7
    .catch Lcom/google/protobuf/L$a; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 210
    if-nez v2, :cond_b

    .line 211
    .line 212
    :goto_a
    if-ge v10, v9, :cond_a

    .line 213
    .line 214
    aget v3, v8, v10

    .line 215
    .line 216
    move-object/from16 v6, p3

    .line 217
    .line 218
    move-object v5, v4

    .line 219
    move-object v2, v7

    .line 220
    move-object v4, v12

    .line 221
    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/l0;->l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/L0;Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    move-object v14, v5

    .line 225
    add-int/lit8 v10, v10, 0x1

    .line 226
    .line 227
    move-object v4, v14

    .line 228
    goto :goto_a

    .line 229
    :cond_a
    move-object v14, v4

    .line 230
    move-object v4, v12

    .line 231
    if-eqz v4, :cond_15

    .line 232
    .line 233
    invoke-virtual {v14, v7, v4}, Lcom/google/protobuf/L0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    goto/16 :goto_28

    .line 237
    .line 238
    :cond_b
    move-object v14, v4

    .line 239
    move-object v4, v12

    .line 240
    move-object v13, v5

    .line 241
    move-object v2, v7

    .line 242
    move/from16 v16, v10

    .line 243
    .line 244
    move-object/from16 v17, v11

    .line 245
    .line 246
    move-object v10, v1

    .line 247
    move-object v11, v6

    .line 248
    goto/16 :goto_22

    .line 249
    .line 250
    :catchall_3
    move-exception v0

    .line 251
    move-object v14, v4

    .line 252
    move-object v4, v12

    .line 253
    move-object v2, v7

    .line 254
    move/from16 v16, v10

    .line 255
    .line 256
    :goto_b
    move-object v5, v14

    .line 257
    goto/16 :goto_2a

    .line 258
    .line 259
    :catch_2
    move-object v14, v4

    .line 260
    move-object v4, v12

    .line 261
    move-object v13, v5

    .line 262
    move-object v2, v7

    .line 263
    move/from16 v16, v10

    .line 264
    .line 265
    move-object/from16 v17, v11

    .line 266
    .line 267
    goto :goto_8

    .line 268
    :pswitch_0
    move-object v14, v4

    .line 269
    :try_start_8
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->A(IILjava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    check-cast v4, Lcom/google/protobuf/g0;

    .line 274
    .line 275
    invoke-virtual {v1, v3}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 276
    .line 277
    .line 278
    move-result-object v13

    .line 279
    invoke-interface {v6, v4, v13, v5}, Lcom/google/protobuf/y0;->L(Ljava/lang/Object;Lcom/google/protobuf/A0;Lcom/google/protobuf/x;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v1, v2, v3, v7, v4}, Lcom/google/protobuf/l0;->N(IILjava/lang/Object;Ljava/lang/Object;)V
    :try_end_8
    .catch Lcom/google/protobuf/L$a; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 283
    .line 284
    .line 285
    move-object v13, v5

    .line 286
    move-object v2, v7

    .line 287
    move/from16 v16, v10

    .line 288
    .line 289
    move-object/from16 v17, v11

    .line 290
    .line 291
    move-object v10, v1

    .line 292
    move-object v11, v6

    .line 293
    goto/16 :goto_21

    .line 294
    .line 295
    :catchall_4
    move-exception v0

    .line 296
    :goto_c
    move-object v2, v7

    .line 297
    move/from16 v16, v10

    .line 298
    .line 299
    :goto_d
    move-object v4, v12

    .line 300
    goto :goto_b

    .line 301
    :pswitch_1
    move-object v14, v4

    .line 302
    move-object/from16 v17, v11

    .line 303
    .line 304
    move-object/from16 v16, v12

    .line 305
    .line 306
    :try_start_9
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 307
    .line 308
    .line 309
    move-result-wide v11

    .line 310
    invoke-interface {v6}, Lcom/google/protobuf/y0;->y()J

    .line 311
    .line 312
    .line 313
    move-result-wide v18

    .line 314
    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    invoke-static {v11, v12, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    :goto_e
    move-object v13, v5

    .line 325
    move-object v11, v6

    .line 326
    move-object v2, v7

    .line 327
    move-object/from16 v12, v16

    .line 328
    .line 329
    move/from16 v16, v10

    .line 330
    .line 331
    move-object v10, v1

    .line 332
    goto/16 :goto_21

    .line 333
    .line 334
    :catchall_5
    move-exception v0

    .line 335
    move-object v2, v7

    .line 336
    move-object v5, v14

    .line 337
    move-object/from16 v4, v16

    .line 338
    .line 339
    :goto_f
    move/from16 v16, v10

    .line 340
    .line 341
    goto/16 :goto_2a

    .line 342
    .line 343
    :catch_3
    move-object v13, v5

    .line 344
    move-object v11, v6

    .line 345
    move-object v2, v7

    .line 346
    move-object/from16 v4, v16

    .line 347
    .line 348
    move/from16 v16, v10

    .line 349
    .line 350
    :goto_10
    move-object v10, v1

    .line 351
    goto/16 :goto_23

    .line 352
    .line 353
    :pswitch_2
    move-object v14, v4

    .line 354
    move-object/from16 v17, v11

    .line 355
    .line 356
    move-object/from16 v16, v12

    .line 357
    .line 358
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 359
    .line 360
    .line 361
    move-result-wide v11

    .line 362
    invoke-interface {v6}, Lcom/google/protobuf/y0;->l()I

    .line 363
    .line 364
    .line 365
    move-result v4

    .line 366
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 367
    .line 368
    .line 369
    move-result-object v4

    .line 370
    invoke-static {v11, v12, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 374
    .line 375
    .line 376
    goto :goto_e

    .line 377
    :pswitch_3
    move-object v14, v4

    .line 378
    move-object/from16 v17, v11

    .line 379
    .line 380
    move-object/from16 v16, v12

    .line 381
    .line 382
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 383
    .line 384
    .line 385
    move-result-wide v11

    .line 386
    invoke-interface {v6}, Lcom/google/protobuf/y0;->e()J

    .line 387
    .line 388
    .line 389
    move-result-wide v18

    .line 390
    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 391
    .line 392
    .line 393
    move-result-object v4

    .line 394
    invoke-static {v11, v12, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    goto :goto_e

    .line 401
    :pswitch_4
    move-object v14, v4

    .line 402
    move-object/from16 v17, v11

    .line 403
    .line 404
    move-object/from16 v16, v12

    .line 405
    .line 406
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 407
    .line 408
    .line 409
    move-result-wide v11

    .line 410
    invoke-interface {v6}, Lcom/google/protobuf/y0;->E()I

    .line 411
    .line 412
    .line 413
    move-result v4

    .line 414
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 415
    .line 416
    .line 417
    move-result-object v4

    .line 418
    invoke-static {v11, v12, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V
    :try_end_9
    .catch Lcom/google/protobuf/L$a; {:try_start_9 .. :try_end_9} :catch_3
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 422
    .line 423
    .line 424
    goto :goto_e

    .line 425
    :pswitch_5
    move-object v14, v4

    .line 426
    move-object/from16 v17, v11

    .line 427
    .line 428
    move-object/from16 v16, v12

    .line 429
    .line 430
    :try_start_a
    invoke-interface {v6}, Lcom/google/protobuf/y0;->k()I

    .line 431
    .line 432
    .line 433
    move-result v4

    .line 434
    invoke-virtual {v1, v3}, Lcom/google/protobuf/l0;->m(I)Lcom/google/protobuf/K$e;

    .line 435
    .line 436
    .line 437
    move-result-object v11
    :try_end_a
    .catch Lcom/google/protobuf/L$a; {:try_start_a .. :try_end_a} :catch_8
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    .line 438
    if-eqz v11, :cond_c

    .line 439
    .line 440
    :try_start_b
    invoke-interface {v11, v4}, Lcom/google/protobuf/K$e;->a(I)Z

    .line 441
    .line 442
    .line 443
    move-result v11
    :try_end_b
    .catch Lcom/google/protobuf/L$a; {:try_start_b .. :try_end_b} :catch_5
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 444
    if-eqz v11, :cond_d

    .line 445
    .line 446
    :cond_c
    move-object/from16 v12, v16

    .line 447
    .line 448
    move/from16 v16, v10

    .line 449
    .line 450
    goto :goto_12

    .line 451
    :cond_d
    move-object/from16 v12, v16

    .line 452
    .line 453
    :try_start_c
    invoke-static {v7, v2, v4, v12, v14}, Lcom/google/protobuf/B0;->B(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/protobuf/L0;)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v4
    :try_end_c
    .catch Lcom/google/protobuf/L$a; {:try_start_c .. :try_end_c} :catch_4
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 457
    move-object v13, v5

    .line 458
    move-object v11, v6

    .line 459
    move-object v2, v7

    .line 460
    move/from16 v16, v10

    .line 461
    .line 462
    move-object v10, v1

    .line 463
    goto/16 :goto_22

    .line 464
    .line 465
    :catch_4
    :goto_11
    move-object v13, v5

    .line 466
    move-object v11, v6

    .line 467
    move-object v2, v7

    .line 468
    move/from16 v16, v10

    .line 469
    .line 470
    move-object v4, v12

    .line 471
    goto :goto_10

    .line 472
    :catchall_6
    move-exception v0

    .line 473
    move-object/from16 v12, v16

    .line 474
    .line 475
    goto/16 :goto_c

    .line 476
    .line 477
    :catch_5
    move-object/from16 v12, v16

    .line 478
    .line 479
    goto :goto_11

    .line 480
    :goto_12
    :try_start_d
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 481
    .line 482
    .line 483
    move-result-wide v10

    .line 484
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 485
    .line 486
    .line 487
    move-result-object v4

    .line 488
    invoke-static {v10, v11, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 492
    .line 493
    .line 494
    :goto_13
    move-object v10, v1

    .line 495
    move-object v13, v5

    .line 496
    move-object v11, v6

    .line 497
    move-object v2, v7

    .line 498
    goto/16 :goto_21

    .line 499
    .line 500
    :catchall_7
    move-exception v0

    .line 501
    :goto_14
    move-object v2, v7

    .line 502
    goto/16 :goto_d

    .line 503
    .line 504
    :catch_6
    :goto_15
    move-object v10, v1

    .line 505
    move-object v13, v5

    .line 506
    move-object v11, v6

    .line 507
    move-object v2, v7

    .line 508
    :catch_7
    :goto_16
    move-object v4, v12

    .line 509
    goto/16 :goto_23

    .line 510
    .line 511
    :catchall_8
    move-exception v0

    .line 512
    move-object/from16 v12, v16

    .line 513
    .line 514
    move/from16 v16, v10

    .line 515
    .line 516
    goto :goto_14

    .line 517
    :catch_8
    move-object/from16 v12, v16

    .line 518
    .line 519
    move/from16 v16, v10

    .line 520
    .line 521
    goto :goto_15

    .line 522
    :pswitch_6
    move-object v14, v4

    .line 523
    move/from16 v16, v10

    .line 524
    .line 525
    move-object/from16 v17, v11

    .line 526
    .line 527
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 528
    .line 529
    .line 530
    move-result-wide v10

    .line 531
    invoke-interface {v6}, Lcom/google/protobuf/y0;->g()I

    .line 532
    .line 533
    .line 534
    move-result v4

    .line 535
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 536
    .line 537
    .line 538
    move-result-object v4

    .line 539
    invoke-static {v10, v11, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 540
    .line 541
    .line 542
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 543
    .line 544
    .line 545
    goto :goto_13

    .line 546
    :pswitch_7
    move-object v14, v4

    .line 547
    move/from16 v16, v10

    .line 548
    .line 549
    move-object/from16 v17, v11

    .line 550
    .line 551
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 552
    .line 553
    .line 554
    move-result-wide v10

    .line 555
    invoke-interface {v6}, Lcom/google/protobuf/y0;->o()Lcom/google/protobuf/h;

    .line 556
    .line 557
    .line 558
    move-result-object v4

    .line 559
    invoke-static {v10, v11, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 560
    .line 561
    .line 562
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 563
    .line 564
    .line 565
    goto :goto_13

    .line 566
    :pswitch_8
    move-object v14, v4

    .line 567
    move/from16 v16, v10

    .line 568
    .line 569
    move-object/from16 v17, v11

    .line 570
    .line 571
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->A(IILjava/lang/Object;)Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object v4

    .line 575
    check-cast v4, Lcom/google/protobuf/g0;

    .line 576
    .line 577
    invoke-virtual {v1, v3}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 578
    .line 579
    .line 580
    move-result-object v10

    .line 581
    invoke-interface {v6, v4, v10, v5}, Lcom/google/protobuf/y0;->M(Ljava/lang/Object;Lcom/google/protobuf/A0;Lcom/google/protobuf/x;)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {v1, v2, v3, v7, v4}, Lcom/google/protobuf/l0;->N(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 585
    .line 586
    .line 587
    goto :goto_13

    .line 588
    :pswitch_9
    move-object v14, v4

    .line 589
    move/from16 v16, v10

    .line 590
    .line 591
    move-object/from16 v17, v11

    .line 592
    .line 593
    invoke-virtual {v1, v7, v13, v6}, Lcom/google/protobuf/l0;->I(Ljava/lang/Object;ILcom/google/protobuf/y0;)V

    .line 594
    .line 595
    .line 596
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 597
    .line 598
    .line 599
    goto :goto_13

    .line 600
    :pswitch_a
    move-object v14, v4

    .line 601
    move/from16 v16, v10

    .line 602
    .line 603
    move-object/from16 v17, v11

    .line 604
    .line 605
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 606
    .line 607
    .line 608
    move-result-wide v10

    .line 609
    invoke-interface {v6}, Lcom/google/protobuf/y0;->d()Z

    .line 610
    .line 611
    .line 612
    move-result v4

    .line 613
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 614
    .line 615
    .line 616
    move-result-object v4

    .line 617
    invoke-static {v10, v11, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 618
    .line 619
    .line 620
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 621
    .line 622
    .line 623
    goto/16 :goto_13

    .line 624
    .line 625
    :pswitch_b
    move-object v14, v4

    .line 626
    move/from16 v16, v10

    .line 627
    .line 628
    move-object/from16 v17, v11

    .line 629
    .line 630
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 631
    .line 632
    .line 633
    move-result-wide v10

    .line 634
    invoke-interface {v6}, Lcom/google/protobuf/y0;->u()I

    .line 635
    .line 636
    .line 637
    move-result v4

    .line 638
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 639
    .line 640
    .line 641
    move-result-object v4

    .line 642
    invoke-static {v10, v11, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 643
    .line 644
    .line 645
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 646
    .line 647
    .line 648
    goto/16 :goto_13

    .line 649
    .line 650
    :pswitch_c
    move-object v14, v4

    .line 651
    move/from16 v16, v10

    .line 652
    .line 653
    move-object/from16 v17, v11

    .line 654
    .line 655
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 656
    .line 657
    .line 658
    move-result-wide v10

    .line 659
    invoke-interface {v6}, Lcom/google/protobuf/y0;->a()J

    .line 660
    .line 661
    .line 662
    move-result-wide v18

    .line 663
    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 664
    .line 665
    .line 666
    move-result-object v4

    .line 667
    invoke-static {v10, v11, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 668
    .line 669
    .line 670
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 671
    .line 672
    .line 673
    goto/16 :goto_13

    .line 674
    .line 675
    :pswitch_d
    move-object v14, v4

    .line 676
    move/from16 v16, v10

    .line 677
    .line 678
    move-object/from16 v17, v11

    .line 679
    .line 680
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 681
    .line 682
    .line 683
    move-result-wide v10

    .line 684
    invoke-interface {v6}, Lcom/google/protobuf/y0;->p()I

    .line 685
    .line 686
    .line 687
    move-result v4

    .line 688
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 689
    .line 690
    .line 691
    move-result-object v4

    .line 692
    invoke-static {v10, v11, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 693
    .line 694
    .line 695
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 696
    .line 697
    .line 698
    goto/16 :goto_13

    .line 699
    .line 700
    :pswitch_e
    move-object v14, v4

    .line 701
    move/from16 v16, v10

    .line 702
    .line 703
    move-object/from16 v17, v11

    .line 704
    .line 705
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 706
    .line 707
    .line 708
    move-result-wide v10

    .line 709
    invoke-interface {v6}, Lcom/google/protobuf/y0;->s()J

    .line 710
    .line 711
    .line 712
    move-result-wide v18

    .line 713
    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 714
    .line 715
    .line 716
    move-result-object v4

    .line 717
    invoke-static {v10, v11, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 718
    .line 719
    .line 720
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 721
    .line 722
    .line 723
    goto/16 :goto_13

    .line 724
    .line 725
    :pswitch_f
    move-object v14, v4

    .line 726
    move/from16 v16, v10

    .line 727
    .line 728
    move-object/from16 v17, v11

    .line 729
    .line 730
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 731
    .line 732
    .line 733
    move-result-wide v10

    .line 734
    invoke-interface {v6}, Lcom/google/protobuf/y0;->H()J

    .line 735
    .line 736
    .line 737
    move-result-wide v18

    .line 738
    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 739
    .line 740
    .line 741
    move-result-object v4

    .line 742
    invoke-static {v10, v11, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 743
    .line 744
    .line 745
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 746
    .line 747
    .line 748
    goto/16 :goto_13

    .line 749
    .line 750
    :pswitch_10
    move-object v14, v4

    .line 751
    move/from16 v16, v10

    .line 752
    .line 753
    move-object/from16 v17, v11

    .line 754
    .line 755
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 756
    .line 757
    .line 758
    move-result-wide v10

    .line 759
    invoke-interface {v6}, Lcom/google/protobuf/y0;->readFloat()F

    .line 760
    .line 761
    .line 762
    move-result v4

    .line 763
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 764
    .line 765
    .line 766
    move-result-object v4

    .line 767
    invoke-static {v10, v11, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 768
    .line 769
    .line 770
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 771
    .line 772
    .line 773
    goto/16 :goto_13

    .line 774
    .line 775
    :pswitch_11
    move-object v14, v4

    .line 776
    move/from16 v16, v10

    .line 777
    .line 778
    move-object/from16 v17, v11

    .line 779
    .line 780
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 781
    .line 782
    .line 783
    move-result-wide v10

    .line 784
    invoke-interface {v6}, Lcom/google/protobuf/y0;->readDouble()D

    .line 785
    .line 786
    .line 787
    move-result-wide v18

    .line 788
    invoke-static/range {v18 .. v19}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 789
    .line 790
    .line 791
    move-result-object v4

    .line 792
    invoke-static {v10, v11, v7, v4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 793
    .line 794
    .line 795
    invoke-virtual {v1, v2, v3, v7}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V
    :try_end_d
    .catch Lcom/google/protobuf/L$a; {:try_start_d .. :try_end_d} :catch_6
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 796
    .line 797
    .line 798
    goto/16 :goto_13

    .line 799
    .line 800
    :pswitch_12
    move-object v14, v4

    .line 801
    move/from16 v16, v10

    .line 802
    .line 803
    move-object/from16 v17, v11

    .line 804
    .line 805
    :try_start_e
    invoke-virtual {v1, v3}, Lcom/google/protobuf/l0;->n(I)Ljava/lang/Object;

    .line 806
    .line 807
    .line 808
    move-result-object v4

    .line 809
    move-object v2, v7

    .line 810
    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/l0;->w(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/x;Lcom/google/protobuf/y0;)V

    .line 811
    .line 812
    .line 813
    throw v17
    :try_end_e
    .catch Lcom/google/protobuf/L$a; {:try_start_e .. :try_end_e} :catch_9
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 814
    :goto_17
    move-object/from16 v2, p3

    .line 815
    .line 816
    goto/16 :goto_d

    .line 817
    .line 818
    :catch_9
    move-object/from16 v2, p3

    .line 819
    .line 820
    move-object/from16 v11, p4

    .line 821
    .line 822
    move-object/from16 v13, p5

    .line 823
    .line 824
    move-object v10, v1

    .line 825
    goto/16 :goto_16

    .line 826
    .line 827
    :catchall_9
    move-exception v0

    .line 828
    goto :goto_17

    .line 829
    :pswitch_13
    move v7, v3

    .line 830
    move-object v14, v4

    .line 831
    move/from16 v16, v10

    .line 832
    .line 833
    move-object/from16 v17, v11

    .line 834
    .line 835
    :try_start_f
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 836
    .line 837
    .line 838
    move-result-wide v3

    .line 839
    invoke-virtual {v1, v7}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 840
    .line 841
    .line 842
    move-result-object v6
    :try_end_f
    .catch Lcom/google/protobuf/L$a; {:try_start_f .. :try_end_f} :catch_9
    .catchall {:try_start_f .. :try_end_f} :catchall_b

    .line 843
    move-object/from16 v2, p3

    .line 844
    .line 845
    move-object/from16 v5, p4

    .line 846
    .line 847
    move-object/from16 v7, p5

    .line 848
    .line 849
    :try_start_10
    invoke-virtual/range {v1 .. v7}, Lcom/google/protobuf/l0;->G(Ljava/lang/Object;JLcom/google/protobuf/y0;Lcom/google/protobuf/A0;Lcom/google/protobuf/x;)V
    :try_end_10
    .catch Lcom/google/protobuf/L$a; {:try_start_10 .. :try_end_10} :catch_a
    .catchall {:try_start_10 .. :try_end_10} :catchall_a

    .line 850
    .line 851
    .line 852
    move-object v10, v1

    .line 853
    move-object v1, v2

    .line 854
    move-object v11, v5

    .line 855
    :goto_18
    move-object/from16 v13, p5

    .line 856
    .line 857
    move-object v2, v1

    .line 858
    goto/16 :goto_21

    .line 859
    .line 860
    :catchall_a
    move-exception v0

    .line 861
    move-object v10, v1

    .line 862
    move-object v1, v2

    .line 863
    goto/16 :goto_d

    .line 864
    .line 865
    :catch_a
    move-object/from16 v13, p5

    .line 866
    .line 867
    move-object v10, v1

    .line 868
    move-object v11, v5

    .line 869
    goto/16 :goto_16

    .line 870
    .line 871
    :catchall_b
    move-exception v0

    .line 872
    move-object v10, v1

    .line 873
    move-object/from16 v1, p3

    .line 874
    .line 875
    :goto_19
    move-object v2, v1

    .line 876
    goto/16 :goto_d

    .line 877
    .line 878
    :pswitch_14
    move-object v14, v4

    .line 879
    move/from16 v16, v10

    .line 880
    .line 881
    move-object/from16 v17, v11

    .line 882
    .line 883
    move-object v10, v1

    .line 884
    move-object v11, v6

    .line 885
    move-object v1, v7

    .line 886
    :try_start_11
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 887
    .line 888
    .line 889
    move-result-wide v2

    .line 890
    invoke-virtual {v15, v2, v3, v1}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 891
    .line 892
    .line 893
    move-result-object v2

    .line 894
    invoke-interface {v11, v2}, Lcom/google/protobuf/y0;->c(Ljava/util/List;)V

    .line 895
    .line 896
    .line 897
    goto :goto_18

    .line 898
    :catchall_c
    move-exception v0

    .line 899
    goto :goto_19

    .line 900
    :catch_b
    :goto_1a
    move-object/from16 v13, p5

    .line 901
    .line 902
    move-object v2, v1

    .line 903
    goto/16 :goto_16

    .line 904
    .line 905
    :pswitch_15
    move-object v14, v4

    .line 906
    move/from16 v16, v10

    .line 907
    .line 908
    move-object/from16 v17, v11

    .line 909
    .line 910
    move-object v10, v1

    .line 911
    move-object v11, v6

    .line 912
    move-object v1, v7

    .line 913
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 914
    .line 915
    .line 916
    move-result-wide v2

    .line 917
    invoke-virtual {v15, v2, v3, v1}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 918
    .line 919
    .line 920
    move-result-object v2

    .line 921
    invoke-interface {v11, v2}, Lcom/google/protobuf/y0;->r(Ljava/util/List;)V

    .line 922
    .line 923
    .line 924
    goto :goto_18

    .line 925
    :pswitch_16
    move-object v14, v4

    .line 926
    move/from16 v16, v10

    .line 927
    .line 928
    move-object/from16 v17, v11

    .line 929
    .line 930
    move-object v10, v1

    .line 931
    move-object v11, v6

    .line 932
    move-object v1, v7

    .line 933
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 934
    .line 935
    .line 936
    move-result-wide v2

    .line 937
    invoke-virtual {v15, v2, v3, v1}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 938
    .line 939
    .line 940
    move-result-object v2

    .line 941
    invoke-interface {v11, v2}, Lcom/google/protobuf/y0;->v(Ljava/util/List;)V

    .line 942
    .line 943
    .line 944
    goto :goto_18

    .line 945
    :pswitch_17
    move-object v14, v4

    .line 946
    move/from16 v16, v10

    .line 947
    .line 948
    move-object/from16 v17, v11

    .line 949
    .line 950
    move-object v10, v1

    .line 951
    move-object v11, v6

    .line 952
    move-object v1, v7

    .line 953
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 954
    .line 955
    .line 956
    move-result-wide v2

    .line 957
    invoke-virtual {v15, v2, v3, v1}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 958
    .line 959
    .line 960
    move-result-object v2

    .line 961
    invoke-interface {v11, v2}, Lcom/google/protobuf/y0;->b(Ljava/util/List;)V
    :try_end_11
    .catch Lcom/google/protobuf/L$a; {:try_start_11 .. :try_end_11} :catch_b
    .catchall {:try_start_11 .. :try_end_11} :catchall_c

    .line 962
    .line 963
    .line 964
    goto :goto_18

    .line 965
    :pswitch_18
    move-object v14, v4

    .line 966
    move/from16 v16, v10

    .line 967
    .line 968
    move-object/from16 v17, v11

    .line 969
    .line 970
    move-object v10, v1

    .line 971
    move-object v11, v6

    .line 972
    move-object v1, v7

    .line 973
    move v7, v3

    .line 974
    :try_start_12
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 975
    .line 976
    .line 977
    move-result-wide v3

    .line 978
    invoke-virtual {v15, v3, v4, v1}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 979
    .line 980
    .line 981
    move-result-object v3

    .line 982
    invoke-interface {v11, v3}, Lcom/google/protobuf/y0;->j(Ljava/util/List;)V

    .line 983
    .line 984
    .line 985
    invoke-virtual {v10, v7}, Lcom/google/protobuf/l0;->m(I)Lcom/google/protobuf/K$e;

    .line 986
    .line 987
    .line 988
    move-result-object v4
    :try_end_12
    .catch Lcom/google/protobuf/L$a; {:try_start_12 .. :try_end_12} :catch_d
    .catchall {:try_start_12 .. :try_end_12} :catchall_e

    .line 989
    move-object v5, v12

    .line 990
    move-object v6, v14

    .line 991
    :try_start_13
    invoke-static/range {v1 .. v6}, Lcom/google/protobuf/B0;->w(Ljava/lang/Object;ILjava/util/List;Lcom/google/protobuf/K$e;Ljava/lang/Object;Lcom/google/protobuf/L0;)Ljava/lang/Object;

    .line 992
    .line 993
    .line 994
    move-result-object v4
    :try_end_13
    .catch Lcom/google/protobuf/L$a; {:try_start_13 .. :try_end_13} :catch_c
    .catchall {:try_start_13 .. :try_end_13} :catchall_d

    .line 995
    move-object v2, v1

    .line 996
    move-object/from16 v14, p1

    .line 997
    .line 998
    :goto_1b
    move-object/from16 v13, p5

    .line 999
    .line 1000
    goto/16 :goto_22

    .line 1001
    .line 1002
    :catchall_d
    move-exception v0

    .line 1003
    move-object v2, v1

    .line 1004
    move-object v12, v5

    .line 1005
    :goto_1c
    move-object/from16 v5, p1

    .line 1006
    .line 1007
    goto/16 :goto_5

    .line 1008
    .line 1009
    :catch_c
    move-object v12, v5

    .line 1010
    :catch_d
    move-object/from16 v14, p1

    .line 1011
    .line 1012
    goto :goto_1a

    .line 1013
    :catchall_e
    move-exception v0

    .line 1014
    move-object v2, v1

    .line 1015
    goto :goto_1c

    .line 1016
    :pswitch_19
    move-object v2, v7

    .line 1017
    move/from16 v16, v10

    .line 1018
    .line 1019
    move-object/from16 v17, v11

    .line 1020
    .line 1021
    move-object v10, v1

    .line 1022
    move-object v11, v6

    .line 1023
    :try_start_14
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1024
    .line 1025
    .line 1026
    move-result-wide v3

    .line 1027
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v1

    .line 1031
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->t(Ljava/util/List;)V

    .line 1032
    .line 1033
    .line 1034
    :goto_1d
    move-object/from16 v14, p1

    .line 1035
    .line 1036
    :goto_1e
    move-object/from16 v13, p5

    .line 1037
    .line 1038
    goto/16 :goto_21

    .line 1039
    .line 1040
    :catchall_f
    move-exception v0

    .line 1041
    goto :goto_1c

    .line 1042
    :catch_e
    move-object/from16 v14, p1

    .line 1043
    .line 1044
    :catch_f
    move-object/from16 v13, p5

    .line 1045
    .line 1046
    goto/16 :goto_16

    .line 1047
    .line 1048
    :pswitch_1a
    move-object v2, v7

    .line 1049
    move/from16 v16, v10

    .line 1050
    .line 1051
    move-object/from16 v17, v11

    .line 1052
    .line 1053
    move-object v10, v1

    .line 1054
    move-object v11, v6

    .line 1055
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1056
    .line 1057
    .line 1058
    move-result-wide v3

    .line 1059
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v1

    .line 1063
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->m(Ljava/util/List;)V

    .line 1064
    .line 1065
    .line 1066
    goto :goto_1d

    .line 1067
    :pswitch_1b
    move-object v2, v7

    .line 1068
    move/from16 v16, v10

    .line 1069
    .line 1070
    move-object/from16 v17, v11

    .line 1071
    .line 1072
    move-object v10, v1

    .line 1073
    move-object v11, v6

    .line 1074
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1075
    .line 1076
    .line 1077
    move-result-wide v3

    .line 1078
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v1

    .line 1082
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->x(Ljava/util/List;)V

    .line 1083
    .line 1084
    .line 1085
    goto :goto_1d

    .line 1086
    :pswitch_1c
    move-object v2, v7

    .line 1087
    move/from16 v16, v10

    .line 1088
    .line 1089
    move-object/from16 v17, v11

    .line 1090
    .line 1091
    move-object v10, v1

    .line 1092
    move-object v11, v6

    .line 1093
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1094
    .line 1095
    .line 1096
    move-result-wide v3

    .line 1097
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v1

    .line 1101
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->q(Ljava/util/List;)V

    .line 1102
    .line 1103
    .line 1104
    goto :goto_1d

    .line 1105
    :pswitch_1d
    move-object v2, v7

    .line 1106
    move/from16 v16, v10

    .line 1107
    .line 1108
    move-object/from16 v17, v11

    .line 1109
    .line 1110
    move-object v10, v1

    .line 1111
    move-object v11, v6

    .line 1112
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1113
    .line 1114
    .line 1115
    move-result-wide v3

    .line 1116
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v1

    .line 1120
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->w(Ljava/util/List;)V

    .line 1121
    .line 1122
    .line 1123
    goto :goto_1d

    .line 1124
    :pswitch_1e
    move-object v2, v7

    .line 1125
    move/from16 v16, v10

    .line 1126
    .line 1127
    move-object/from16 v17, v11

    .line 1128
    .line 1129
    move-object v10, v1

    .line 1130
    move-object v11, v6

    .line 1131
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1132
    .line 1133
    .line 1134
    move-result-wide v3

    .line 1135
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v1

    .line 1139
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->f(Ljava/util/List;)V

    .line 1140
    .line 1141
    .line 1142
    goto :goto_1d

    .line 1143
    :pswitch_1f
    move-object v2, v7

    .line 1144
    move/from16 v16, v10

    .line 1145
    .line 1146
    move-object/from16 v17, v11

    .line 1147
    .line 1148
    move-object v10, v1

    .line 1149
    move-object v11, v6

    .line 1150
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1151
    .line 1152
    .line 1153
    move-result-wide v3

    .line 1154
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v1

    .line 1158
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->i(Ljava/util/List;)V

    .line 1159
    .line 1160
    .line 1161
    goto :goto_1d

    .line 1162
    :pswitch_20
    move-object v2, v7

    .line 1163
    move/from16 v16, v10

    .line 1164
    .line 1165
    move-object/from16 v17, v11

    .line 1166
    .line 1167
    move-object v10, v1

    .line 1168
    move-object v11, v6

    .line 1169
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1170
    .line 1171
    .line 1172
    move-result-wide v3

    .line 1173
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1174
    .line 1175
    .line 1176
    move-result-object v1

    .line 1177
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->C(Ljava/util/List;)V

    .line 1178
    .line 1179
    .line 1180
    goto/16 :goto_1d

    .line 1181
    .line 1182
    :pswitch_21
    move-object v2, v7

    .line 1183
    move/from16 v16, v10

    .line 1184
    .line 1185
    move-object/from16 v17, v11

    .line 1186
    .line 1187
    move-object v10, v1

    .line 1188
    move-object v11, v6

    .line 1189
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1190
    .line 1191
    .line 1192
    move-result-wide v3

    .line 1193
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1194
    .line 1195
    .line 1196
    move-result-object v1

    .line 1197
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->G(Ljava/util/List;)V

    .line 1198
    .line 1199
    .line 1200
    goto/16 :goto_1d

    .line 1201
    .line 1202
    :pswitch_22
    move-object v2, v7

    .line 1203
    move/from16 v16, v10

    .line 1204
    .line 1205
    move-object/from16 v17, v11

    .line 1206
    .line 1207
    move-object v10, v1

    .line 1208
    move-object v11, v6

    .line 1209
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1210
    .line 1211
    .line 1212
    move-result-wide v3

    .line 1213
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v1

    .line 1217
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->c(Ljava/util/List;)V

    .line 1218
    .line 1219
    .line 1220
    goto/16 :goto_1d

    .line 1221
    .line 1222
    :pswitch_23
    move-object v2, v7

    .line 1223
    move/from16 v16, v10

    .line 1224
    .line 1225
    move-object/from16 v17, v11

    .line 1226
    .line 1227
    move-object v10, v1

    .line 1228
    move-object v11, v6

    .line 1229
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1230
    .line 1231
    .line 1232
    move-result-wide v3

    .line 1233
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1234
    .line 1235
    .line 1236
    move-result-object v1

    .line 1237
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->r(Ljava/util/List;)V

    .line 1238
    .line 1239
    .line 1240
    goto/16 :goto_1d

    .line 1241
    .line 1242
    :pswitch_24
    move-object v2, v7

    .line 1243
    move/from16 v16, v10

    .line 1244
    .line 1245
    move-object/from16 v17, v11

    .line 1246
    .line 1247
    move-object v10, v1

    .line 1248
    move-object v11, v6

    .line 1249
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1250
    .line 1251
    .line 1252
    move-result-wide v3

    .line 1253
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1254
    .line 1255
    .line 1256
    move-result-object v1

    .line 1257
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->v(Ljava/util/List;)V

    .line 1258
    .line 1259
    .line 1260
    goto/16 :goto_1d

    .line 1261
    .line 1262
    :pswitch_25
    move-object v2, v7

    .line 1263
    move/from16 v16, v10

    .line 1264
    .line 1265
    move-object/from16 v17, v11

    .line 1266
    .line 1267
    move-object v10, v1

    .line 1268
    move-object v11, v6

    .line 1269
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1270
    .line 1271
    .line 1272
    move-result-wide v3

    .line 1273
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1274
    .line 1275
    .line 1276
    move-result-object v1

    .line 1277
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->b(Ljava/util/List;)V
    :try_end_14
    .catch Lcom/google/protobuf/L$a; {:try_start_14 .. :try_end_14} :catch_e
    .catchall {:try_start_14 .. :try_end_14} :catchall_f

    .line 1278
    .line 1279
    .line 1280
    goto/16 :goto_1d

    .line 1281
    .line 1282
    :pswitch_26
    move/from16 v16, v10

    .line 1283
    .line 1284
    move-object/from16 v17, v11

    .line 1285
    .line 1286
    move-object v10, v1

    .line 1287
    move v1, v2

    .line 1288
    move-object v11, v6

    .line 1289
    move-object v2, v7

    .line 1290
    move v7, v3

    .line 1291
    :try_start_15
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1292
    .line 1293
    .line 1294
    move-result-wide v3

    .line 1295
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1296
    .line 1297
    .line 1298
    move-result-object v3

    .line 1299
    invoke-interface {v11, v3}, Lcom/google/protobuf/y0;->j(Ljava/util/List;)V

    .line 1300
    .line 1301
    .line 1302
    invoke-virtual {v10, v7}, Lcom/google/protobuf/l0;->m(I)Lcom/google/protobuf/K$e;

    .line 1303
    .line 1304
    .line 1305
    move-result-object v4
    :try_end_15
    .catch Lcom/google/protobuf/L$a; {:try_start_15 .. :try_end_15} :catch_e
    .catchall {:try_start_15 .. :try_end_15} :catchall_11

    .line 1306
    move-object v5, v2

    .line 1307
    move v2, v1

    .line 1308
    move-object v1, v5

    .line 1309
    move-object/from16 v6, p1

    .line 1310
    .line 1311
    move-object v5, v12

    .line 1312
    :try_start_16
    invoke-static/range {v1 .. v6}, Lcom/google/protobuf/B0;->w(Ljava/lang/Object;ILjava/util/List;Lcom/google/protobuf/K$e;Ljava/lang/Object;Lcom/google/protobuf/L0;)Ljava/lang/Object;

    .line 1313
    .line 1314
    .line 1315
    move-result-object v4
    :try_end_16
    .catch Lcom/google/protobuf/L$a; {:try_start_16 .. :try_end_16} :catch_10
    .catchall {:try_start_16 .. :try_end_16} :catchall_10

    .line 1316
    move-object v2, v1

    .line 1317
    move-object v14, v6

    .line 1318
    goto/16 :goto_1b

    .line 1319
    .line 1320
    :catchall_10
    move-exception v0

    .line 1321
    move-object v2, v1

    .line 1322
    move-object v12, v5

    .line 1323
    move-object v14, v6

    .line 1324
    goto/16 :goto_d

    .line 1325
    .line 1326
    :catch_10
    move-object v12, v5

    .line 1327
    move-object v14, v6

    .line 1328
    goto/16 :goto_1a

    .line 1329
    .line 1330
    :catchall_11
    move-exception v0

    .line 1331
    move-object/from16 v14, p1

    .line 1332
    .line 1333
    goto/16 :goto_d

    .line 1334
    .line 1335
    :pswitch_27
    move-object v14, v4

    .line 1336
    move-object v2, v7

    .line 1337
    move/from16 v16, v10

    .line 1338
    .line 1339
    move-object/from16 v17, v11

    .line 1340
    .line 1341
    move-object v10, v1

    .line 1342
    move-object v11, v6

    .line 1343
    :try_start_17
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1344
    .line 1345
    .line 1346
    move-result-wide v3

    .line 1347
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v1

    .line 1351
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->t(Ljava/util/List;)V

    .line 1352
    .line 1353
    .line 1354
    goto/16 :goto_1e

    .line 1355
    .line 1356
    :catchall_12
    move-exception v0

    .line 1357
    goto/16 :goto_d

    .line 1358
    .line 1359
    :pswitch_28
    move-object v14, v4

    .line 1360
    move-object v2, v7

    .line 1361
    move/from16 v16, v10

    .line 1362
    .line 1363
    move-object/from16 v17, v11

    .line 1364
    .line 1365
    move-object v10, v1

    .line 1366
    move-object v11, v6

    .line 1367
    invoke-static {v13}, Lcom/google/protobuf/l0;->C(I)J

    .line 1368
    .line 1369
    .line 1370
    move-result-wide v3

    .line 1371
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1372
    .line 1373
    .line 1374
    move-result-object v1

    .line 1375
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->F(Ljava/util/List;)V

    .line 1376
    .line 1377
    .line 1378
    goto/16 :goto_1e

    .line 1379
    .line 1380
    :pswitch_29
    move-object v14, v4

    .line 1381
    move-object v2, v7

    .line 1382
    move/from16 v16, v10

    .line 1383
    .line 1384
    move-object/from16 v17, v11

    .line 1385
    .line 1386
    move-object v10, v1

    .line 1387
    move v7, v3

    .line 1388
    move-object v11, v6

    .line 1389
    invoke-virtual {v10, v7}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1390
    .line 1391
    .line 1392
    move-result-object v5
    :try_end_17
    .catch Lcom/google/protobuf/L$a; {:try_start_17 .. :try_end_17} :catch_f
    .catchall {:try_start_17 .. :try_end_17} :catchall_12

    .line 1393
    move-object/from16 v6, p5

    .line 1394
    .line 1395
    move-object v4, v11

    .line 1396
    move v3, v13

    .line 1397
    :try_start_18
    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/l0;->H(Ljava/lang/Object;ILcom/google/protobuf/y0;Lcom/google/protobuf/A0;Lcom/google/protobuf/x;)V
    :try_end_18
    .catch Lcom/google/protobuf/L$a; {:try_start_18 .. :try_end_18} :catch_11
    .catchall {:try_start_18 .. :try_end_18} :catchall_13

    .line 1398
    .line 1399
    .line 1400
    move-object v10, v1

    .line 1401
    move-object v11, v4

    .line 1402
    move-object v13, v6

    .line 1403
    goto/16 :goto_21

    .line 1404
    .line 1405
    :catchall_13
    move-exception v0

    .line 1406
    :goto_1f
    move-object v10, v1

    .line 1407
    goto/16 :goto_d

    .line 1408
    .line 1409
    :catch_11
    move-object v10, v1

    .line 1410
    move-object v11, v4

    .line 1411
    move-object v13, v6

    .line 1412
    goto/16 :goto_16

    .line 1413
    .line 1414
    :pswitch_2a
    move-object v14, v4

    .line 1415
    move-object v2, v7

    .line 1416
    move/from16 v16, v10

    .line 1417
    .line 1418
    move-object/from16 v17, v11

    .line 1419
    .line 1420
    move v3, v13

    .line 1421
    move-object v10, v1

    .line 1422
    move-object v13, v5

    .line 1423
    move-object v11, v6

    .line 1424
    :try_start_19
    invoke-virtual {v10, v2, v3, v11}, Lcom/google/protobuf/l0;->J(Ljava/lang/Object;ILcom/google/protobuf/y0;)V

    .line 1425
    .line 1426
    .line 1427
    goto/16 :goto_21

    .line 1428
    .line 1429
    :pswitch_2b
    move-object v14, v4

    .line 1430
    move-object v2, v7

    .line 1431
    move/from16 v16, v10

    .line 1432
    .line 1433
    move-object/from16 v17, v11

    .line 1434
    .line 1435
    move v3, v13

    .line 1436
    move-object v10, v1

    .line 1437
    move-object v13, v5

    .line 1438
    move-object v11, v6

    .line 1439
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1440
    .line 1441
    .line 1442
    move-result-wide v3

    .line 1443
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v1

    .line 1447
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->m(Ljava/util/List;)V

    .line 1448
    .line 1449
    .line 1450
    goto/16 :goto_21

    .line 1451
    .line 1452
    :pswitch_2c
    move-object v14, v4

    .line 1453
    move-object v2, v7

    .line 1454
    move/from16 v16, v10

    .line 1455
    .line 1456
    move-object/from16 v17, v11

    .line 1457
    .line 1458
    move v3, v13

    .line 1459
    move-object v10, v1

    .line 1460
    move-object v13, v5

    .line 1461
    move-object v11, v6

    .line 1462
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1463
    .line 1464
    .line 1465
    move-result-wide v3

    .line 1466
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1467
    .line 1468
    .line 1469
    move-result-object v1

    .line 1470
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->x(Ljava/util/List;)V

    .line 1471
    .line 1472
    .line 1473
    goto/16 :goto_21

    .line 1474
    .line 1475
    :pswitch_2d
    move-object v14, v4

    .line 1476
    move-object v2, v7

    .line 1477
    move/from16 v16, v10

    .line 1478
    .line 1479
    move-object/from16 v17, v11

    .line 1480
    .line 1481
    move v3, v13

    .line 1482
    move-object v10, v1

    .line 1483
    move-object v13, v5

    .line 1484
    move-object v11, v6

    .line 1485
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1486
    .line 1487
    .line 1488
    move-result-wide v3

    .line 1489
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1490
    .line 1491
    .line 1492
    move-result-object v1

    .line 1493
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->q(Ljava/util/List;)V

    .line 1494
    .line 1495
    .line 1496
    goto/16 :goto_21

    .line 1497
    .line 1498
    :pswitch_2e
    move-object v14, v4

    .line 1499
    move-object v2, v7

    .line 1500
    move/from16 v16, v10

    .line 1501
    .line 1502
    move-object/from16 v17, v11

    .line 1503
    .line 1504
    move v3, v13

    .line 1505
    move-object v10, v1

    .line 1506
    move-object v13, v5

    .line 1507
    move-object v11, v6

    .line 1508
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1509
    .line 1510
    .line 1511
    move-result-wide v3

    .line 1512
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1513
    .line 1514
    .line 1515
    move-result-object v1

    .line 1516
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->w(Ljava/util/List;)V

    .line 1517
    .line 1518
    .line 1519
    goto/16 :goto_21

    .line 1520
    .line 1521
    :pswitch_2f
    move-object v14, v4

    .line 1522
    move-object v2, v7

    .line 1523
    move/from16 v16, v10

    .line 1524
    .line 1525
    move-object/from16 v17, v11

    .line 1526
    .line 1527
    move v3, v13

    .line 1528
    move-object v10, v1

    .line 1529
    move-object v13, v5

    .line 1530
    move-object v11, v6

    .line 1531
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1532
    .line 1533
    .line 1534
    move-result-wide v3

    .line 1535
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1536
    .line 1537
    .line 1538
    move-result-object v1

    .line 1539
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->f(Ljava/util/List;)V

    .line 1540
    .line 1541
    .line 1542
    goto/16 :goto_21

    .line 1543
    .line 1544
    :pswitch_30
    move-object v14, v4

    .line 1545
    move-object v2, v7

    .line 1546
    move/from16 v16, v10

    .line 1547
    .line 1548
    move-object/from16 v17, v11

    .line 1549
    .line 1550
    move v3, v13

    .line 1551
    move-object v10, v1

    .line 1552
    move-object v13, v5

    .line 1553
    move-object v11, v6

    .line 1554
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1555
    .line 1556
    .line 1557
    move-result-wide v3

    .line 1558
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1559
    .line 1560
    .line 1561
    move-result-object v1

    .line 1562
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->i(Ljava/util/List;)V

    .line 1563
    .line 1564
    .line 1565
    goto/16 :goto_21

    .line 1566
    .line 1567
    :pswitch_31
    move-object v14, v4

    .line 1568
    move-object v2, v7

    .line 1569
    move/from16 v16, v10

    .line 1570
    .line 1571
    move-object/from16 v17, v11

    .line 1572
    .line 1573
    move v3, v13

    .line 1574
    move-object v10, v1

    .line 1575
    move-object v13, v5

    .line 1576
    move-object v11, v6

    .line 1577
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1578
    .line 1579
    .line 1580
    move-result-wide v3

    .line 1581
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1582
    .line 1583
    .line 1584
    move-result-object v1

    .line 1585
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->C(Ljava/util/List;)V

    .line 1586
    .line 1587
    .line 1588
    goto/16 :goto_21

    .line 1589
    .line 1590
    :pswitch_32
    move-object v14, v4

    .line 1591
    move-object v2, v7

    .line 1592
    move/from16 v16, v10

    .line 1593
    .line 1594
    move-object/from16 v17, v11

    .line 1595
    .line 1596
    move v3, v13

    .line 1597
    move-object v10, v1

    .line 1598
    move-object v13, v5

    .line 1599
    move-object v11, v6

    .line 1600
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1601
    .line 1602
    .line 1603
    move-result-wide v3

    .line 1604
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/protobuf/S;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1605
    .line 1606
    .line 1607
    move-result-object v1

    .line 1608
    invoke-interface {v11, v1}, Lcom/google/protobuf/y0;->G(Ljava/util/List;)V

    .line 1609
    .line 1610
    .line 1611
    goto/16 :goto_21

    .line 1612
    .line 1613
    :pswitch_33
    move-object v14, v4

    .line 1614
    move-object v13, v5

    .line 1615
    move-object v2, v7

    .line 1616
    move/from16 v16, v10

    .line 1617
    .line 1618
    move-object/from16 v17, v11

    .line 1619
    .line 1620
    move-object v10, v1

    .line 1621
    move v7, v3

    .line 1622
    move-object v11, v6

    .line 1623
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->z(ILjava/lang/Object;)Ljava/lang/Object;

    .line 1624
    .line 1625
    .line 1626
    move-result-object v1

    .line 1627
    check-cast v1, Lcom/google/protobuf/g0;

    .line 1628
    .line 1629
    invoke-virtual {v10, v7}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1630
    .line 1631
    .line 1632
    move-result-object v3

    .line 1633
    invoke-interface {v11, v1, v3, v13}, Lcom/google/protobuf/y0;->L(Ljava/lang/Object;Lcom/google/protobuf/A0;Lcom/google/protobuf/x;)V

    .line 1634
    .line 1635
    .line 1636
    invoke-virtual {v10, v2, v7, v1}, Lcom/google/protobuf/l0;->M(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1637
    .line 1638
    .line 1639
    goto/16 :goto_21

    .line 1640
    .line 1641
    :pswitch_34
    move-object v14, v4

    .line 1642
    move-object v2, v7

    .line 1643
    move/from16 v16, v10

    .line 1644
    .line 1645
    move-object/from16 v17, v11

    .line 1646
    .line 1647
    move-object v10, v1

    .line 1648
    move v7, v3

    .line 1649
    move-object v11, v6

    .line 1650
    move v3, v13

    .line 1651
    move-object v13, v5

    .line 1652
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1653
    .line 1654
    .line 1655
    move-result-wide v3

    .line 1656
    invoke-interface {v11}, Lcom/google/protobuf/y0;->y()J

    .line 1657
    .line 1658
    .line 1659
    move-result-wide v5

    .line 1660
    invoke-static {v2, v3, v4, v5, v6}, Lcom/google/protobuf/R0;->o(Ljava/lang/Object;JJ)V

    .line 1661
    .line 1662
    .line 1663
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 1664
    .line 1665
    .line 1666
    goto/16 :goto_21

    .line 1667
    .line 1668
    :pswitch_35
    move-object v14, v4

    .line 1669
    move-object v2, v7

    .line 1670
    move/from16 v16, v10

    .line 1671
    .line 1672
    move-object/from16 v17, v11

    .line 1673
    .line 1674
    move-object v10, v1

    .line 1675
    move v7, v3

    .line 1676
    move-object v11, v6

    .line 1677
    move v3, v13

    .line 1678
    move-object v13, v5

    .line 1679
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1680
    .line 1681
    .line 1682
    move-result-wide v3

    .line 1683
    invoke-interface {v11}, Lcom/google/protobuf/y0;->l()I

    .line 1684
    .line 1685
    .line 1686
    move-result v1

    .line 1687
    invoke-static {v1, v3, v4, v2}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 1688
    .line 1689
    .line 1690
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 1691
    .line 1692
    .line 1693
    goto/16 :goto_21

    .line 1694
    .line 1695
    :pswitch_36
    move-object v14, v4

    .line 1696
    move-object v2, v7

    .line 1697
    move/from16 v16, v10

    .line 1698
    .line 1699
    move-object/from16 v17, v11

    .line 1700
    .line 1701
    move-object v10, v1

    .line 1702
    move v7, v3

    .line 1703
    move-object v11, v6

    .line 1704
    move v3, v13

    .line 1705
    move-object v13, v5

    .line 1706
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1707
    .line 1708
    .line 1709
    move-result-wide v3

    .line 1710
    invoke-interface {v11}, Lcom/google/protobuf/y0;->e()J

    .line 1711
    .line 1712
    .line 1713
    move-result-wide v5

    .line 1714
    invoke-static {v2, v3, v4, v5, v6}, Lcom/google/protobuf/R0;->o(Ljava/lang/Object;JJ)V

    .line 1715
    .line 1716
    .line 1717
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 1718
    .line 1719
    .line 1720
    goto/16 :goto_21

    .line 1721
    .line 1722
    :pswitch_37
    move-object v14, v4

    .line 1723
    move-object v2, v7

    .line 1724
    move/from16 v16, v10

    .line 1725
    .line 1726
    move-object/from16 v17, v11

    .line 1727
    .line 1728
    move-object v10, v1

    .line 1729
    move v7, v3

    .line 1730
    move-object v11, v6

    .line 1731
    move v3, v13

    .line 1732
    move-object v13, v5

    .line 1733
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1734
    .line 1735
    .line 1736
    move-result-wide v3

    .line 1737
    invoke-interface {v11}, Lcom/google/protobuf/y0;->E()I

    .line 1738
    .line 1739
    .line 1740
    move-result v1

    .line 1741
    invoke-static {v1, v3, v4, v2}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 1742
    .line 1743
    .line 1744
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 1745
    .line 1746
    .line 1747
    goto/16 :goto_21

    .line 1748
    .line 1749
    :pswitch_38
    move-object v14, v4

    .line 1750
    move/from16 v16, v10

    .line 1751
    .line 1752
    move-object/from16 v17, v11

    .line 1753
    .line 1754
    move-object v10, v1

    .line 1755
    move v1, v2

    .line 1756
    move-object v11, v6

    .line 1757
    move-object v2, v7

    .line 1758
    move v7, v3

    .line 1759
    move v3, v13

    .line 1760
    move-object v13, v5

    .line 1761
    invoke-interface {v11}, Lcom/google/protobuf/y0;->k()I

    .line 1762
    .line 1763
    .line 1764
    move-result v4

    .line 1765
    invoke-virtual {v10, v7}, Lcom/google/protobuf/l0;->m(I)Lcom/google/protobuf/K$e;

    .line 1766
    .line 1767
    .line 1768
    move-result-object v5

    .line 1769
    if-eqz v5, :cond_f

    .line 1770
    .line 1771
    invoke-interface {v5, v4}, Lcom/google/protobuf/K$e;->a(I)Z

    .line 1772
    .line 1773
    .line 1774
    move-result v5

    .line 1775
    if-eqz v5, :cond_e

    .line 1776
    .line 1777
    goto :goto_20

    .line 1778
    :cond_e
    invoke-static {v2, v1, v4, v12, v14}, Lcom/google/protobuf/B0;->B(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/protobuf/L0;)Ljava/lang/Object;

    .line 1779
    .line 1780
    .line 1781
    move-result-object v4

    .line 1782
    goto/16 :goto_22

    .line 1783
    .line 1784
    :cond_f
    :goto_20
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1785
    .line 1786
    .line 1787
    move-result-wide v5

    .line 1788
    invoke-static {v4, v5, v6, v2}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 1789
    .line 1790
    .line 1791
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 1792
    .line 1793
    .line 1794
    goto/16 :goto_21

    .line 1795
    .line 1796
    :pswitch_39
    move-object v14, v4

    .line 1797
    move-object v2, v7

    .line 1798
    move/from16 v16, v10

    .line 1799
    .line 1800
    move-object/from16 v17, v11

    .line 1801
    .line 1802
    move-object v10, v1

    .line 1803
    move v7, v3

    .line 1804
    move-object v11, v6

    .line 1805
    move v3, v13

    .line 1806
    move-object v13, v5

    .line 1807
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1808
    .line 1809
    .line 1810
    move-result-wide v3

    .line 1811
    invoke-interface {v11}, Lcom/google/protobuf/y0;->g()I

    .line 1812
    .line 1813
    .line 1814
    move-result v1

    .line 1815
    invoke-static {v1, v3, v4, v2}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 1816
    .line 1817
    .line 1818
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 1819
    .line 1820
    .line 1821
    goto/16 :goto_21

    .line 1822
    .line 1823
    :pswitch_3a
    move-object v14, v4

    .line 1824
    move-object v2, v7

    .line 1825
    move/from16 v16, v10

    .line 1826
    .line 1827
    move-object/from16 v17, v11

    .line 1828
    .line 1829
    move-object v10, v1

    .line 1830
    move v7, v3

    .line 1831
    move-object v11, v6

    .line 1832
    move v3, v13

    .line 1833
    move-object v13, v5

    .line 1834
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1835
    .line 1836
    .line 1837
    move-result-wide v3

    .line 1838
    invoke-interface {v11}, Lcom/google/protobuf/y0;->o()Lcom/google/protobuf/h;

    .line 1839
    .line 1840
    .line 1841
    move-result-object v1

    .line 1842
    invoke-static {v3, v4, v2, v1}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 1843
    .line 1844
    .line 1845
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 1846
    .line 1847
    .line 1848
    goto/16 :goto_21

    .line 1849
    .line 1850
    :pswitch_3b
    move-object v14, v4

    .line 1851
    move-object v13, v5

    .line 1852
    move-object v2, v7

    .line 1853
    move/from16 v16, v10

    .line 1854
    .line 1855
    move-object/from16 v17, v11

    .line 1856
    .line 1857
    move-object v10, v1

    .line 1858
    move v7, v3

    .line 1859
    move-object v11, v6

    .line 1860
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->z(ILjava/lang/Object;)Ljava/lang/Object;

    .line 1861
    .line 1862
    .line 1863
    move-result-object v1

    .line 1864
    check-cast v1, Lcom/google/protobuf/g0;

    .line 1865
    .line 1866
    invoke-virtual {v10, v7}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 1867
    .line 1868
    .line 1869
    move-result-object v3

    .line 1870
    invoke-interface {v11, v1, v3, v13}, Lcom/google/protobuf/y0;->M(Ljava/lang/Object;Lcom/google/protobuf/A0;Lcom/google/protobuf/x;)V

    .line 1871
    .line 1872
    .line 1873
    invoke-virtual {v10, v2, v7, v1}, Lcom/google/protobuf/l0;->M(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1874
    .line 1875
    .line 1876
    goto/16 :goto_21

    .line 1877
    .line 1878
    :pswitch_3c
    move-object v14, v4

    .line 1879
    move-object v2, v7

    .line 1880
    move/from16 v16, v10

    .line 1881
    .line 1882
    move-object/from16 v17, v11

    .line 1883
    .line 1884
    move-object v10, v1

    .line 1885
    move v7, v3

    .line 1886
    move-object v11, v6

    .line 1887
    move v3, v13

    .line 1888
    move-object v13, v5

    .line 1889
    invoke-virtual {v10, v2, v3, v11}, Lcom/google/protobuf/l0;->I(Ljava/lang/Object;ILcom/google/protobuf/y0;)V

    .line 1890
    .line 1891
    .line 1892
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 1893
    .line 1894
    .line 1895
    goto/16 :goto_21

    .line 1896
    .line 1897
    :pswitch_3d
    move-object v14, v4

    .line 1898
    move-object v2, v7

    .line 1899
    move/from16 v16, v10

    .line 1900
    .line 1901
    move-object/from16 v17, v11

    .line 1902
    .line 1903
    move-object v10, v1

    .line 1904
    move v7, v3

    .line 1905
    move-object v11, v6

    .line 1906
    move v3, v13

    .line 1907
    move-object v13, v5

    .line 1908
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1909
    .line 1910
    .line 1911
    move-result-wide v3

    .line 1912
    invoke-interface {v11}, Lcom/google/protobuf/y0;->d()Z

    .line 1913
    .line 1914
    .line 1915
    move-result v1

    .line 1916
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 1917
    .line 1918
    invoke-virtual {v5, v1, v3, v4, v2}, Lcom/google/protobuf/R0$e;->n(ZJLjava/lang/Object;)V

    .line 1919
    .line 1920
    .line 1921
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 1922
    .line 1923
    .line 1924
    goto/16 :goto_21

    .line 1925
    .line 1926
    :pswitch_3e
    move-object v14, v4

    .line 1927
    move-object v2, v7

    .line 1928
    move/from16 v16, v10

    .line 1929
    .line 1930
    move-object/from16 v17, v11

    .line 1931
    .line 1932
    move-object v10, v1

    .line 1933
    move v7, v3

    .line 1934
    move-object v11, v6

    .line 1935
    move v3, v13

    .line 1936
    move-object v13, v5

    .line 1937
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1938
    .line 1939
    .line 1940
    move-result-wide v3

    .line 1941
    invoke-interface {v11}, Lcom/google/protobuf/y0;->u()I

    .line 1942
    .line 1943
    .line 1944
    move-result v1

    .line 1945
    invoke-static {v1, v3, v4, v2}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 1946
    .line 1947
    .line 1948
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 1949
    .line 1950
    .line 1951
    goto/16 :goto_21

    .line 1952
    .line 1953
    :pswitch_3f
    move-object v14, v4

    .line 1954
    move-object v2, v7

    .line 1955
    move/from16 v16, v10

    .line 1956
    .line 1957
    move-object/from16 v17, v11

    .line 1958
    .line 1959
    move-object v10, v1

    .line 1960
    move v7, v3

    .line 1961
    move-object v11, v6

    .line 1962
    move v3, v13

    .line 1963
    move-object v13, v5

    .line 1964
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1965
    .line 1966
    .line 1967
    move-result-wide v3

    .line 1968
    invoke-interface {v11}, Lcom/google/protobuf/y0;->a()J

    .line 1969
    .line 1970
    .line 1971
    move-result-wide v5

    .line 1972
    invoke-static {v2, v3, v4, v5, v6}, Lcom/google/protobuf/R0;->o(Ljava/lang/Object;JJ)V

    .line 1973
    .line 1974
    .line 1975
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 1976
    .line 1977
    .line 1978
    goto/16 :goto_21

    .line 1979
    .line 1980
    :pswitch_40
    move-object v14, v4

    .line 1981
    move-object v2, v7

    .line 1982
    move/from16 v16, v10

    .line 1983
    .line 1984
    move-object/from16 v17, v11

    .line 1985
    .line 1986
    move-object v10, v1

    .line 1987
    move v7, v3

    .line 1988
    move-object v11, v6

    .line 1989
    move v3, v13

    .line 1990
    move-object v13, v5

    .line 1991
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 1992
    .line 1993
    .line 1994
    move-result-wide v3

    .line 1995
    invoke-interface {v11}, Lcom/google/protobuf/y0;->p()I

    .line 1996
    .line 1997
    .line 1998
    move-result v1

    .line 1999
    invoke-static {v1, v3, v4, v2}, Lcom/google/protobuf/R0;->n(IJLjava/lang/Object;)V

    .line 2000
    .line 2001
    .line 2002
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 2003
    .line 2004
    .line 2005
    goto/16 :goto_21

    .line 2006
    .line 2007
    :pswitch_41
    move-object v14, v4

    .line 2008
    move-object v2, v7

    .line 2009
    move/from16 v16, v10

    .line 2010
    .line 2011
    move-object/from16 v17, v11

    .line 2012
    .line 2013
    move-object v10, v1

    .line 2014
    move v7, v3

    .line 2015
    move-object v11, v6

    .line 2016
    move v3, v13

    .line 2017
    move-object v13, v5

    .line 2018
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 2019
    .line 2020
    .line 2021
    move-result-wide v3

    .line 2022
    invoke-interface {v11}, Lcom/google/protobuf/y0;->s()J

    .line 2023
    .line 2024
    .line 2025
    move-result-wide v5

    .line 2026
    invoke-static {v2, v3, v4, v5, v6}, Lcom/google/protobuf/R0;->o(Ljava/lang/Object;JJ)V

    .line 2027
    .line 2028
    .line 2029
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 2030
    .line 2031
    .line 2032
    goto/16 :goto_21

    .line 2033
    .line 2034
    :pswitch_42
    move-object v14, v4

    .line 2035
    move-object v2, v7

    .line 2036
    move/from16 v16, v10

    .line 2037
    .line 2038
    move-object/from16 v17, v11

    .line 2039
    .line 2040
    move-object v10, v1

    .line 2041
    move v7, v3

    .line 2042
    move-object v11, v6

    .line 2043
    move v3, v13

    .line 2044
    move-object v13, v5

    .line 2045
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 2046
    .line 2047
    .line 2048
    move-result-wide v3

    .line 2049
    invoke-interface {v11}, Lcom/google/protobuf/y0;->H()J

    .line 2050
    .line 2051
    .line 2052
    move-result-wide v5

    .line 2053
    invoke-static {v2, v3, v4, v5, v6}, Lcom/google/protobuf/R0;->o(Ljava/lang/Object;JJ)V

    .line 2054
    .line 2055
    .line 2056
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 2057
    .line 2058
    .line 2059
    goto :goto_21

    .line 2060
    :pswitch_43
    move-object v14, v4

    .line 2061
    move-object v2, v7

    .line 2062
    move/from16 v16, v10

    .line 2063
    .line 2064
    move-object/from16 v17, v11

    .line 2065
    .line 2066
    move-object v10, v1

    .line 2067
    move v7, v3

    .line 2068
    move-object v11, v6

    .line 2069
    move v3, v13

    .line 2070
    move-object v13, v5

    .line 2071
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 2072
    .line 2073
    .line 2074
    move-result-wide v3

    .line 2075
    invoke-interface {v11}, Lcom/google/protobuf/y0;->readFloat()F

    .line 2076
    .line 2077
    .line 2078
    move-result v1

    .line 2079
    sget-object v5, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2080
    .line 2081
    invoke-virtual {v5, v2, v3, v4, v1}, Lcom/google/protobuf/R0$e;->q(Ljava/lang/Object;JF)V

    .line 2082
    .line 2083
    .line 2084
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

    .line 2085
    .line 2086
    .line 2087
    goto :goto_21

    .line 2088
    :pswitch_44
    move-object v14, v4

    .line 2089
    move-object v2, v7

    .line 2090
    move/from16 v16, v10

    .line 2091
    .line 2092
    move-object/from16 v17, v11

    .line 2093
    .line 2094
    move-object v10, v1

    .line 2095
    move v7, v3

    .line 2096
    move-object v11, v6

    .line 2097
    move v3, v13

    .line 2098
    move-object v13, v5

    .line 2099
    invoke-static {v3}, Lcom/google/protobuf/l0;->C(I)J

    .line 2100
    .line 2101
    .line 2102
    move-result-wide v3

    .line 2103
    invoke-interface {v11}, Lcom/google/protobuf/y0;->readDouble()D

    .line 2104
    .line 2105
    .line 2106
    move-result-wide v5

    .line 2107
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2108
    .line 2109
    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/R0$e;->p(Ljava/lang/Object;JD)V

    .line 2110
    .line 2111
    .line 2112
    invoke-virtual {v10, v7, v2}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V
    :try_end_19
    .catch Lcom/google/protobuf/L$a; {:try_start_19 .. :try_end_19} :catch_7
    .catchall {:try_start_19 .. :try_end_19} :catchall_12

    .line 2113
    .line 2114
    .line 2115
    :goto_21
    move-object v4, v12

    .line 2116
    :cond_10
    :goto_22
    move-object v5, v14

    .line 2117
    goto/16 :goto_29

    .line 2118
    .line 2119
    :catchall_14
    move-exception v0

    .line 2120
    move-object v14, v4

    .line 2121
    move-object v2, v7

    .line 2122
    move/from16 v16, v10

    .line 2123
    .line 2124
    goto/16 :goto_1f

    .line 2125
    .line 2126
    :catch_12
    move-object v14, v4

    .line 2127
    move-object v13, v5

    .line 2128
    move-object v2, v7

    .line 2129
    move/from16 v16, v10

    .line 2130
    .line 2131
    move-object/from16 v17, v11

    .line 2132
    .line 2133
    move-object v10, v1

    .line 2134
    move-object v11, v6

    .line 2135
    goto/16 :goto_16

    .line 2136
    .line 2137
    :goto_23
    :try_start_1a
    invoke-virtual {v14, v11}, Lcom/google/protobuf/L0;->p(Lcom/google/protobuf/y0;)Z

    .line 2138
    .line 2139
    .line 2140
    move-result v1

    .line 2141
    if-eqz v1, :cond_12

    .line 2142
    .line 2143
    invoke-interface {v11}, Lcom/google/protobuf/y0;->D()Z

    .line 2144
    .line 2145
    .line 2146
    move-result v1
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_15

    .line 2147
    if-nez v1, :cond_10

    .line 2148
    .line 2149
    move/from16 v0, v16

    .line 2150
    .line 2151
    :goto_24
    if-ge v0, v9, :cond_11

    .line 2152
    .line 2153
    aget v3, v8, v0

    .line 2154
    .line 2155
    move-object/from16 v6, p3

    .line 2156
    .line 2157
    move-object v1, v10

    .line 2158
    move-object v5, v14

    .line 2159
    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/l0;->l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/L0;Ljava/lang/Object;)V

    .line 2160
    .line 2161
    .line 2162
    add-int/lit8 v0, v0, 0x1

    .line 2163
    .line 2164
    move-object/from16 v10, p0

    .line 2165
    .line 2166
    goto :goto_24

    .line 2167
    :cond_11
    move-object v5, v14

    .line 2168
    if-eqz v4, :cond_15

    .line 2169
    .line 2170
    :goto_25
    invoke-virtual {v5, v2, v4}, Lcom/google/protobuf/L0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2171
    .line 2172
    .line 2173
    goto :goto_28

    .line 2174
    :catchall_15
    move-exception v0

    .line 2175
    goto/16 :goto_b

    .line 2176
    .line 2177
    :cond_12
    move-object v5, v14

    .line 2178
    if-nez v4, :cond_13

    .line 2179
    .line 2180
    :try_start_1b
    invoke-virtual {v5, v2}, Lcom/google/protobuf/L0;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2181
    .line 2182
    .line 2183
    move-result-object v4

    .line 2184
    goto :goto_26

    .line 2185
    :catchall_16
    move-exception v0

    .line 2186
    goto :goto_2a

    .line 2187
    :cond_13
    :goto_26
    invoke-virtual {v5, v4, v11}, Lcom/google/protobuf/L0;->l(Ljava/lang/Object;Lcom/google/protobuf/y0;)Z

    .line 2188
    .line 2189
    .line 2190
    move-result v1
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_16

    .line 2191
    if-nez v1, :cond_16

    .line 2192
    .line 2193
    move/from16 v10, v16

    .line 2194
    .line 2195
    :goto_27
    if-ge v10, v9, :cond_14

    .line 2196
    .line 2197
    aget v3, v8, v10

    .line 2198
    .line 2199
    move-object/from16 v6, p3

    .line 2200
    .line 2201
    move-object/from16 v1, p0

    .line 2202
    .line 2203
    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/l0;->l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/L0;Ljava/lang/Object;)V

    .line 2204
    .line 2205
    .line 2206
    add-int/lit8 v10, v10, 0x1

    .line 2207
    .line 2208
    goto :goto_27

    .line 2209
    :cond_14
    if-eqz v4, :cond_15

    .line 2210
    .line 2211
    goto :goto_25

    .line 2212
    :cond_15
    :goto_28
    return-void

    .line 2213
    :cond_16
    :goto_29
    move-object/from16 v1, p0

    .line 2214
    .line 2215
    move-object v6, v11

    .line 2216
    move-object v5, v13

    .line 2217
    move/from16 v10, v16

    .line 2218
    .line 2219
    move-object/from16 v11, v17

    .line 2220
    .line 2221
    goto/16 :goto_0

    .line 2222
    .line 2223
    :catchall_17
    move-exception v0

    .line 2224
    move-object/from16 v5, p1

    .line 2225
    .line 2226
    move-object/from16 v2, p3

    .line 2227
    .line 2228
    move-object v12, v4

    .line 2229
    goto/16 :goto_f

    .line 2230
    .line 2231
    :goto_2a
    move/from16 v10, v16

    .line 2232
    .line 2233
    :goto_2b
    if-ge v10, v9, :cond_17

    .line 2234
    .line 2235
    aget v3, v8, v10

    .line 2236
    .line 2237
    move-object/from16 v6, p3

    .line 2238
    .line 2239
    move-object/from16 v1, p0

    .line 2240
    .line 2241
    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/l0;->l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/L0;Ljava/lang/Object;)V

    .line 2242
    .line 2243
    .line 2244
    add-int/lit8 v10, v10, 0x1

    .line 2245
    .line 2246
    goto :goto_2b

    .line 2247
    :cond_17
    if-eqz v4, :cond_18

    .line 2248
    .line 2249
    invoke-virtual {v5, v2, v4}, Lcom/google/protobuf/L0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2250
    .line 2251
    .line 2252
    :cond_18
    throw v0

    .line 2253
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

.method public final w(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/x;Lcom/google/protobuf/y0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "I",
            "Ljava/lang/Object;",
            "Lcom/google/protobuf/x;",
            "Lcom/google/protobuf/y0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, Lcom/google/protobuf/l0;->P(I)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const p4, 0xfffff

    .line 6
    .line 7
    .line 8
    and-int/2addr p2, p4

    .line 9
    int-to-long v0, p2

    .line 10
    sget-object p2, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 11
    .line 12
    invoke-virtual {p2, v0, v1, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iget-object p0, p0, Lcom/google/protobuf/l0;->q:Lcom/google/protobuf/Z;

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-interface {p0, p2}, Lcom/google/protobuf/Z;->g(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p4

    .line 24
    if-eqz p4, :cond_1

    .line 25
    .line 26
    invoke-interface {p0, p3}, Lcom/google/protobuf/Z;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p4

    .line 30
    invoke-interface {p0, p4, p2}, Lcom/google/protobuf/Z;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1, p1, p4}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    move-object p2, p4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-interface {p0, p3}, Lcom/google/protobuf/Z;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-static {v0, v1, p1, p2}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    invoke-interface {p0, p2}, Lcom/google/protobuf/Z;->c(Ljava/lang/Object;)Ljava/util/Map;

    .line 46
    .line 47
    .line 48
    invoke-interface {p0, p3}, Lcom/google/protobuf/Z;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p5}, Lcom/google/protobuf/y0;->h()V

    .line 52
    .line 53
    .line 54
    const/4 p0, 0x0

    .line 55
    throw p0
.end method

.method public final x(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p2, p3}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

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
    invoke-virtual {p0, p2}, Lcom/google/protobuf/l0;->P(I)I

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
    sget-object v2, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 18
    .line 19
    invoke-virtual {v2, p3, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_4

    .line 24
    .line 25
    invoke-virtual {p0, p2}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {p0, p2, p1}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_2

    .line 34
    .line 35
    invoke-static {v3}, Lcom/google/protobuf/l0;->s(Ljava/lang/Object;)Z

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
    invoke-interface {p3}, Lcom/google/protobuf/A0;->d()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-interface {p3, v4, v3}, Lcom/google/protobuf/A0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, p1, v0, v1, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-virtual {p0, p2, p1}, Lcom/google/protobuf/l0;->K(ILjava/lang/Object;)V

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
    invoke-static {p0}, Lcom/google/protobuf/l0;->s(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-nez p2, :cond_3

    .line 68
    .line 69
    invoke-interface {p3}, Lcom/google/protobuf/A0;->d()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-interface {p3, p2, p0}, Lcom/google/protobuf/A0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, p1, v0, v1, p2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    move-object p0, p2

    .line 80
    :cond_3
    invoke-interface {p3, p0, v3}, Lcom/google/protobuf/A0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    new-instance v0, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    const-string v1, "Source subfield "

    .line 89
    .line 90
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object p0, p0, Lcom/google/protobuf/l0;->a:[I

    .line 94
    .line 95
    aget p0, p0, p2

    .line 96
    .line 97
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string p0, " is present but null: "

    .line 101
    .line 102
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p1
.end method

.method public final y(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/l0;->a:[I

    .line 2
    .line 3
    aget v1, v0, p2

    .line 4
    .line 5
    invoke-virtual {p0, v1, p2, p3}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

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
    invoke-virtual {p0, p2}, Lcom/google/protobuf/l0;->P(I)I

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
    int-to-long v2, v2

    .line 21
    sget-object v4, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 22
    .line 23
    invoke-virtual {v4, p3, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    if-eqz v5, :cond_4

    .line 28
    .line 29
    invoke-virtual {p0, p2}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p0, v1, p2, p1}, Lcom/google/protobuf/l0;->t(IILjava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    invoke-static {v5}, Lcom/google/protobuf/l0;->s(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {v4, p1, v2, v3, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-interface {p3}, Lcom/google/protobuf/A0;->d()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {p3, v0, v5}, Lcom/google/protobuf/A0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    invoke-virtual {p0, v1, p2, p1}, Lcom/google/protobuf/l0;->L(IILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    invoke-virtual {v4, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {p0}, Lcom/google/protobuf/l0;->s(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    if-nez p2, :cond_3

    .line 72
    .line 73
    invoke-interface {p3}, Lcom/google/protobuf/A0;->d()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-interface {p3, p2, p0}, Lcom/google/protobuf/A0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4, p1, v2, v3, p2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-object p0, p2

    .line 84
    :cond_3
    invoke-interface {p3, p0, v5}, Lcom/google/protobuf/A0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 89
    .line 90
    new-instance p1, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    const-string v1, "Source subfield "

    .line 93
    .line 94
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    aget p2, v0, p2

    .line 98
    .line 99
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string p2, " is present but null: "

    .line 103
    .line 104
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p0
.end method

.method public final z(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/l0;->o(I)Lcom/google/protobuf/A0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/l0;->P(I)I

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/l0;->r(ILjava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Lcom/google/protobuf/A0;->d()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    sget-object p0, Lcom/google/protobuf/l0;->s:Lsun/misc/Unsafe;

    .line 26
    .line 27
    invoke-virtual {p0, p2, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0}, Lcom/google/protobuf/l0;->s(Ljava/lang/Object;)Z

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
    invoke-interface {v0}, Lcom/google/protobuf/A0;->d()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p1, p0}, Lcom/google/protobuf/A0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p1
.end method
