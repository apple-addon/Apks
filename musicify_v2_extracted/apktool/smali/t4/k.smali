.class public final Lt4/k;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x1d

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lt4/k;->a:[I

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 4
        0x69736f6d
        0x69736f32
        0x69736f33
        0x69736f34
        0x69736f35
        0x69736f36
        0x69736f39
        0x61766331
        0x68766331
        0x68657631
        0x61763031
        0x6d703431
        0x6d703432
        0x33673261
        0x33673262
        0x33677236
        0x33677336
        0x33676536
        0x33676736
        0x4d345620    # 1.8909645E8f
        0x4d344120    # 1.8901043E8f
        0x66347620
        0x6b646469
        0x4d345650
        0x71742020
        0x4d534e56    # 2.215704E8f
        0x64627931
        0x69736d6c
        0x70696666
    .end array-data
.end method

.method public static a(IZ)Z
    .locals 4

    .line 1
    ushr-int/lit8 v0, p0, 0x8

    .line 2
    .line 3
    const v1, 0x336770

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    return v2

    .line 10
    :cond_0
    const v0, 0x68656963

    .line 11
    .line 12
    .line 13
    if-ne p0, v0, :cond_1

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    return v2

    .line 18
    :cond_1
    sget-object p1, Lt4/k;->a:[I

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    move v1, v0

    .line 22
    :goto_0
    const/16 v3, 0x1d

    .line 23
    .line 24
    if-ge v1, v3, :cond_3

    .line 25
    .line 26
    aget v3, p1, v1

    .line 27
    .line 28
    if-ne v3, p0, :cond_2

    .line 29
    .line 30
    return v2

    .line 31
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_3
    return v0
.end method

.method public static b(LZ3/o;ZZ)LZ3/J;
    .locals 24
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    invoke-interface {v0}, LZ3/o;->getLength()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    const-wide/16 v4, -0x1

    .line 10
    .line 11
    cmp-long v6, v2, v4

    .line 12
    .line 13
    const-wide/16 v7, 0x1000

    .line 14
    .line 15
    if-eqz v6, :cond_1

    .line 16
    .line 17
    cmp-long v9, v2, v7

    .line 18
    .line 19
    if-lez v9, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-wide v7, v2

    .line 23
    :cond_1
    :goto_0
    long-to-int v7, v7

    .line 24
    new-instance v8, LC3/K;

    .line 25
    .line 26
    const/16 v9, 0x40

    .line 27
    .line 28
    invoke-direct {v8, v9}, LC3/K;-><init>(I)V

    .line 29
    .line 30
    .line 31
    const/4 v9, 0x0

    .line 32
    move v10, v9

    .line 33
    move v11, v10

    .line 34
    :goto_1
    if-ge v10, v7, :cond_2

    .line 35
    .line 36
    const/16 v13, 0x8

    .line 37
    .line 38
    invoke-virtual {v8, v13}, LC3/K;->K(I)V

    .line 39
    .line 40
    .line 41
    iget-object v14, v8, LC3/K;->a:[B

    .line 42
    .line 43
    const/4 v15, 0x1

    .line 44
    invoke-interface {v0, v14, v9, v13, v15}, LZ3/o;->peekFully([BIIZ)Z

    .line 45
    .line 46
    .line 47
    move-result v14

    .line 48
    if-nez v14, :cond_3

    .line 49
    .line 50
    :cond_2
    move v5, v9

    .line 51
    const/16 v17, 0x0

    .line 52
    .line 53
    goto/16 :goto_e

    .line 54
    .line 55
    :cond_3
    invoke-virtual {v8}, LC3/K;->C()J

    .line 56
    .line 57
    .line 58
    move-result-wide v16

    .line 59
    invoke-virtual {v8}, LC3/K;->m()I

    .line 60
    .line 61
    .line 62
    move-result v14

    .line 63
    const-wide/16 v18, 0x1

    .line 64
    .line 65
    cmp-long v18, v16, v18

    .line 66
    .line 67
    if-nez v18, :cond_4

    .line 68
    .line 69
    move-wide/from16 v18, v4

    .line 70
    .line 71
    iget-object v4, v8, LC3/K;->a:[B

    .line 72
    .line 73
    invoke-interface {v0, v4, v13, v13}, LZ3/o;->peekFully([BII)V

    .line 74
    .line 75
    .line 76
    const/16 v4, 0x10

    .line 77
    .line 78
    invoke-virtual {v8, v4}, LC3/K;->M(I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v8}, LC3/K;->u()J

    .line 82
    .line 83
    .line 84
    move-result-wide v16

    .line 85
    move/from16 v21, v10

    .line 86
    .line 87
    :goto_2
    move-wide/from16 v9, v16

    .line 88
    .line 89
    const/4 v5, 0x0

    .line 90
    goto :goto_4

    .line 91
    :cond_4
    move-wide/from16 v18, v4

    .line 92
    .line 93
    const-wide/16 v4, 0x0

    .line 94
    .line 95
    cmp-long v4, v16, v4

    .line 96
    .line 97
    if-nez v4, :cond_5

    .line 98
    .line 99
    invoke-interface {v0}, LZ3/o;->getLength()J

    .line 100
    .line 101
    .line 102
    move-result-wide v4

    .line 103
    cmp-long v20, v4, v18

    .line 104
    .line 105
    if-eqz v20, :cond_5

    .line 106
    .line 107
    invoke-interface {v0}, LZ3/o;->getPeekPosition()J

    .line 108
    .line 109
    .line 110
    move-result-wide v16

    .line 111
    sub-long v4, v4, v16

    .line 112
    .line 113
    move/from16 v21, v10

    .line 114
    .line 115
    int-to-long v9, v13

    .line 116
    add-long v16, v4, v9

    .line 117
    .line 118
    :goto_3
    move v4, v13

    .line 119
    goto :goto_2

    .line 120
    :cond_5
    move/from16 v21, v10

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :goto_4
    int-to-long v12, v4

    .line 124
    cmp-long v17, v9, v12

    .line 125
    .line 126
    if-gez v17, :cond_7

    .line 127
    .line 128
    move-object/from16 v17, v5

    .line 129
    .line 130
    const v5, 0x66726565

    .line 131
    .line 132
    .line 133
    if-ne v14, v5, :cond_6

    .line 134
    .line 135
    const/16 v5, 0x8

    .line 136
    .line 137
    if-ne v4, v5, :cond_6

    .line 138
    .line 139
    move-wide v9, v12

    .line 140
    goto :goto_5

    .line 141
    :cond_6
    new-instance v0, Lt4/a;

    .line 142
    .line 143
    invoke-direct {v0, v14, v9, v10, v4}, Lt4/a;-><init>(IJI)V

    .line 144
    .line 145
    .line 146
    return-object v0

    .line 147
    :cond_7
    move-object/from16 v17, v5

    .line 148
    .line 149
    :goto_5
    add-int v4, v21, v4

    .line 150
    .line 151
    const v5, 0x6d6f6f76

    .line 152
    .line 153
    .line 154
    if-eq v14, v5, :cond_9

    .line 155
    .line 156
    const v15, 0x75756964

    .line 157
    .line 158
    .line 159
    if-ne v14, v15, :cond_8

    .line 160
    .line 161
    goto :goto_6

    .line 162
    :cond_8
    move v15, v6

    .line 163
    goto :goto_7

    .line 164
    :cond_9
    :goto_6
    long-to-int v15, v9

    .line 165
    add-int/2addr v7, v15

    .line 166
    move v15, v6

    .line 167
    if-eqz v6, :cond_a

    .line 168
    .line 169
    int-to-long v5, v7

    .line 170
    cmp-long v5, v5, v2

    .line 171
    .line 172
    if-lez v5, :cond_a

    .line 173
    .line 174
    long-to-int v5, v2

    .line 175
    move v7, v5

    .line 176
    :cond_a
    const v5, 0x6d6f6f76

    .line 177
    .line 178
    .line 179
    if-ne v14, v5, :cond_b

    .line 180
    .line 181
    move v10, v4

    .line 182
    move v6, v15

    .line 183
    move-wide/from16 v4, v18

    .line 184
    .line 185
    const/4 v9, 0x0

    .line 186
    goto/16 :goto_1

    .line 187
    .line 188
    :cond_b
    :goto_7
    const v5, 0x7472616b

    .line 189
    .line 190
    .line 191
    if-eq v14, v5, :cond_c

    .line 192
    .line 193
    const v5, 0x6d646961

    .line 194
    .line 195
    .line 196
    if-eq v14, v5, :cond_c

    .line 197
    .line 198
    const v5, 0x6d696e66

    .line 199
    .line 200
    .line 201
    if-ne v14, v5, :cond_d

    .line 202
    .line 203
    :cond_c
    move-wide/from16 v22, v2

    .line 204
    .line 205
    const/4 v5, 0x0

    .line 206
    goto/16 :goto_d

    .line 207
    .line 208
    :cond_d
    const v5, 0x6d6f6f66

    .line 209
    .line 210
    .line 211
    if-eq v14, v5, :cond_19

    .line 212
    .line 213
    const v5, 0x6d766578

    .line 214
    .line 215
    .line 216
    if-ne v14, v5, :cond_e

    .line 217
    .line 218
    goto/16 :goto_c

    .line 219
    .line 220
    :cond_e
    const v5, 0x6d646174

    .line 221
    .line 222
    .line 223
    if-ne v14, v5, :cond_f

    .line 224
    .line 225
    const/4 v11, 0x1

    .line 226
    :cond_f
    const v5, 0x7374626c

    .line 227
    .line 228
    .line 229
    if-ne v14, v5, :cond_10

    .line 230
    .line 231
    const-wide/32 v5, 0xf4240

    .line 232
    .line 233
    .line 234
    cmp-long v5, v9, v5

    .line 235
    .line 236
    if-lez v5, :cond_10

    .line 237
    .line 238
    :goto_8
    const/4 v9, 0x0

    .line 239
    goto/16 :goto_f

    .line 240
    .line 241
    :cond_10
    int-to-long v5, v4

    .line 242
    add-long/2addr v5, v9

    .line 243
    sub-long/2addr v5, v12

    .line 244
    move-wide/from16 v22, v2

    .line 245
    .line 246
    int-to-long v2, v7

    .line 247
    cmp-long v2, v5, v2

    .line 248
    .line 249
    if-ltz v2, :cond_11

    .line 250
    .line 251
    goto :goto_8

    .line 252
    :cond_11
    sub-long/2addr v9, v12

    .line 253
    long-to-int v2, v9

    .line 254
    add-int v10, v4, v2

    .line 255
    .line 256
    const v3, 0x66747970

    .line 257
    .line 258
    .line 259
    if-ne v14, v3, :cond_17

    .line 260
    .line 261
    const/16 v5, 0x8

    .line 262
    .line 263
    if-ge v2, v5, :cond_12

    .line 264
    .line 265
    new-instance v0, Lt4/a;

    .line 266
    .line 267
    int-to-long v1, v2

    .line 268
    invoke-direct {v0, v14, v1, v2, v5}, Lt4/a;-><init>(IJI)V

    .line 269
    .line 270
    .line 271
    return-object v0

    .line 272
    :cond_12
    invoke-virtual {v8, v2}, LC3/K;->K(I)V

    .line 273
    .line 274
    .line 275
    iget-object v3, v8, LC3/K;->a:[B

    .line 276
    .line 277
    const/4 v5, 0x0

    .line 278
    invoke-interface {v0, v3, v5, v2}, LZ3/o;->peekFully([BII)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v8}, LC3/K;->m()I

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    invoke-static {v2, v1}, Lt4/k;->a(IZ)Z

    .line 286
    .line 287
    .line 288
    move-result v3

    .line 289
    if-eqz v3, :cond_13

    .line 290
    .line 291
    const/4 v11, 0x1

    .line 292
    :cond_13
    const/4 v3, 0x4

    .line 293
    invoke-virtual {v8, v3}, LC3/K;->O(I)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v8}, LC3/K;->a()I

    .line 297
    .line 298
    .line 299
    move-result v4

    .line 300
    div-int/2addr v4, v3

    .line 301
    if-nez v11, :cond_15

    .line 302
    .line 303
    if-lez v4, :cond_15

    .line 304
    .line 305
    new-array v12, v4, [I

    .line 306
    .line 307
    move v3, v5

    .line 308
    :goto_9
    if-ge v3, v4, :cond_16

    .line 309
    .line 310
    invoke-virtual {v8}, LC3/K;->m()I

    .line 311
    .line 312
    .line 313
    move-result v6

    .line 314
    aput v6, v12, v3

    .line 315
    .line 316
    invoke-static {v6, v1}, Lt4/k;->a(IZ)Z

    .line 317
    .line 318
    .line 319
    move-result v6

    .line 320
    if-eqz v6, :cond_14

    .line 321
    .line 322
    const/4 v11, 0x1

    .line 323
    goto :goto_a

    .line 324
    :cond_14
    add-int/lit8 v3, v3, 0x1

    .line 325
    .line 326
    goto :goto_9

    .line 327
    :cond_15
    move-object/from16 v12, v17

    .line 328
    .line 329
    :cond_16
    :goto_a
    if-nez v11, :cond_18

    .line 330
    .line 331
    new-instance v0, Lt4/p;

    .line 332
    .line 333
    invoke-direct {v0, v2, v12}, Lt4/p;-><init>(I[I)V

    .line 334
    .line 335
    .line 336
    return-object v0

    .line 337
    :cond_17
    const/4 v5, 0x0

    .line 338
    if-eqz v2, :cond_18

    .line 339
    .line 340
    invoke-interface {v0, v2}, LZ3/o;->advancePeekPosition(I)V

    .line 341
    .line 342
    .line 343
    :cond_18
    :goto_b
    move v9, v5

    .line 344
    move v6, v15

    .line 345
    move-wide/from16 v4, v18

    .line 346
    .line 347
    move-wide/from16 v2, v22

    .line 348
    .line 349
    goto/16 :goto_1

    .line 350
    .line 351
    :cond_19
    :goto_c
    const/4 v9, 0x1

    .line 352
    goto :goto_f

    .line 353
    :goto_d
    move v10, v4

    .line 354
    goto :goto_b

    .line 355
    :goto_e
    move v9, v5

    .line 356
    :goto_f
    if-nez v11, :cond_1a

    .line 357
    .line 358
    sget-object v0, Lt4/h;->a:Lt4/h;

    .line 359
    .line 360
    return-object v0

    .line 361
    :cond_1a
    move/from16 v0, p1

    .line 362
    .line 363
    if-eq v0, v9, :cond_1c

    .line 364
    .line 365
    if-eqz v9, :cond_1b

    .line 366
    .line 367
    sget-object v0, Lt4/e;->b:Lt4/e;

    .line 368
    .line 369
    return-object v0

    .line 370
    :cond_1b
    sget-object v0, Lt4/e;->c:Lt4/e;

    .line 371
    .line 372
    return-object v0

    .line 373
    :cond_1c
    return-object v17
.end method
