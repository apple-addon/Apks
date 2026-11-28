.class public final Lׅ/so0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/li0;


# instance fields
.field public A:J

.field public final B:Lׅ/to0;

.field public X:I

.field public final А:Lׅ/ik0;

.field public final В:Lׅ/jo0;

.field public Х:I

.field public х:I


# direct methods
.method public constructor <init>(Lׅ/jo0;Lׅ/to0;Lׅ/ik0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/so0;->В:Lׅ/jo0;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/so0;->B:Lׅ/to0;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/so0;->А:Lׅ/ik0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final A(Lׅ/ej0;)V
    .locals 6

    .line 1
    iget-wide v0, p0, Lׅ/so0;->A:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    goto :goto_3

    .line 10
    :cond_0
    iput-wide v2, p0, Lׅ/so0;->A:J

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/so0;->В:Lׅ/jo0;

    .line 13
    .line 14
    iget-object v1, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 15
    .line 16
    invoke-virtual {v1}, Lׅ/p9;->B()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget-object v2, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 21
    .line 22
    invoke-virtual {v2}, Lׅ/p9;->А()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-gt v1, v2, :cond_5

    .line 27
    .line 28
    :goto_0
    invoke-virtual {p1, v0, v1}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    iget-object v4, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 36
    .line 37
    iget v4, v4, Lׅ/p9;->В:I

    .line 38
    .line 39
    invoke-virtual {v3, v4}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-nez v3, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    iget-object v3, v3, Lׅ/bj0;->Н:Lׅ/j31;

    .line 47
    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    const/4 v3, 0x0

    .line 52
    :goto_1
    if-eqz v3, :cond_4

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    iput v4, v3, Lׅ/j31;->А:F

    .line 56
    .line 57
    sget-object v4, Lׅ/i31;->B:Lׅ/i31;

    .line 58
    .line 59
    iput-object v4, v3, Lׅ/j31;->B:Lׅ/i31;

    .line 60
    .line 61
    iget-object v4, v3, Lׅ/j31;->В:Lׅ/bj0;

    .line 62
    .line 63
    invoke-virtual {v4}, Lׅ/bj0;->B()I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    iget v3, v3, Lׅ/j31;->Х:F

    .line 68
    .line 69
    invoke-static {v3}, Lkotlin/math/MathKt;->А(F)I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    iput v3, v4, Lׅ/bj0;->B:I

    .line 74
    .line 75
    add-int/2addr v3, v5

    .line 76
    iput v3, v4, Lׅ/bj0;->A:I

    .line 77
    .line 78
    :cond_4
    :goto_2
    if-eq v1, v2, :cond_5

    .line 79
    .line 80
    add-int/lit8 v1, v1, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_5
    :goto_3
    return-void
.end method

.method public final B()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lׅ/so0;->A:J

    .line 4
    .line 5
    return-void
.end method

.method public final А()Z
    .locals 5

    .line 1
    iget-wide v0, p0, Lׅ/so0;->A:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public final В(IIILׅ/ej0;J)Z
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    iget-wide v4, v0, Lׅ/so0;->A:J

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    const-wide/16 v7, 0x0

    .line 13
    .line 14
    cmp-long v9, v4, v7

    .line 15
    .line 16
    if-nez v9, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v4, v0, Lׅ/so0;->А:Lׅ/ik0;

    .line 20
    .line 21
    iget v5, v4, Lׅ/ik0;->A:I

    .line 22
    .line 23
    const/4 v9, -0x1

    .line 24
    if-ne v5, v9, :cond_1

    .line 25
    .line 26
    :goto_0
    return v6

    .line 27
    :cond_1
    const/4 v9, 0x1

    .line 28
    add-int/2addr v5, v9

    .line 29
    move/from16 v10, p2

    .line 30
    .line 31
    invoke-static {v10, v5}, Ljava/lang/Math;->max(II)I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-gt v5, v2, :cond_16

    .line 36
    .line 37
    :goto_1
    iget-object v10, v0, Lׅ/so0;->В:Lׅ/jo0;

    .line 38
    .line 39
    invoke-virtual {v3, v10, v5}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 40
    .line 41
    .line 42
    move-result-object v11

    .line 43
    if-nez v11, :cond_2

    .line 44
    .line 45
    :goto_2
    move-object/from16 v19, v4

    .line 46
    .line 47
    move-wide/from16 v16, v7

    .line 48
    .line 49
    goto/16 :goto_d

    .line 50
    .line 51
    :cond_2
    invoke-virtual {v11, v1}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 52
    .line 53
    .line 54
    move-result-object v11

    .line 55
    if-nez v11, :cond_3

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    add-int/lit8 v12, v5, -0x1

    .line 59
    .line 60
    invoke-virtual {v3, v10, v12}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 61
    .line 62
    .line 63
    move-result-object v10

    .line 64
    if-eqz v10, :cond_4

    .line 65
    .line 66
    invoke-virtual {v10, v1}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 67
    .line 68
    .line 69
    move-result-object v10

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/4 v10, 0x0

    .line 72
    :goto_3
    if-nez v10, :cond_5

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_5
    iget-object v13, v11, Lׅ/bj0;->Н:Lׅ/j31;

    .line 76
    .line 77
    if-eqz v13, :cond_6

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_6
    const/4 v13, 0x0

    .line 81
    :goto_4
    sget-object v14, Lׅ/i31;->A:Lׅ/i31;

    .line 82
    .line 83
    sget-object v15, Lׅ/i31;->x:Lׅ/i31;

    .line 84
    .line 85
    sget-object v9, Lׅ/i31;->X:Lׅ/i31;

    .line 86
    .line 87
    const/4 v12, 0x0

    .line 88
    move-wide/from16 v16, v7

    .line 89
    .line 90
    if-eqz v13, :cond_9

    .line 91
    .line 92
    iget-object v7, v13, Lׅ/j31;->B:Lׅ/i31;

    .line 93
    .line 94
    sget-object v8, Lׅ/i31;->B:Lׅ/i31;

    .line 95
    .line 96
    if-ne v7, v8, :cond_7

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_7
    if-ne v7, v15, :cond_d

    .line 100
    .line 101
    :cond_8
    move-object/from16 v19, v4

    .line 102
    .line 103
    goto/16 :goto_d

    .line 104
    .line 105
    :cond_9
    :goto_5
    invoke-static {v11}, Lׅ/s21;->р(Lׅ/bj0;)Lׅ/j31;

    .line 106
    .line 107
    .line 108
    move-result-object v13

    .line 109
    iput-object v14, v13, Lׅ/j31;->B:Lׅ/i31;

    .line 110
    .line 111
    iget v7, v0, Lׅ/so0;->х:I

    .line 112
    .line 113
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 114
    .line 115
    .line 116
    move-result v7

    .line 117
    int-to-float v7, v7

    .line 118
    iput v7, v13, Lׅ/j31;->А:F

    .line 119
    .line 120
    iget v7, v0, Lׅ/so0;->Х:I

    .line 121
    .line 122
    iput v7, v13, Lׅ/j31;->x:I

    .line 123
    .line 124
    iget-object v7, v10, Lׅ/bj0;->Н:Lׅ/j31;

    .line 125
    .line 126
    if-eqz v7, :cond_a

    .line 127
    .line 128
    goto :goto_6

    .line 129
    :cond_a
    const/4 v7, 0x0

    .line 130
    :goto_6
    if-eqz v7, :cond_8

    .line 131
    .line 132
    iget-object v6, v7, Lׅ/j31;->B:Lׅ/i31;

    .line 133
    .line 134
    if-eq v6, v14, :cond_c

    .line 135
    .line 136
    if-ne v6, v9, :cond_b

    .line 137
    .line 138
    goto :goto_7

    .line 139
    :cond_b
    iget v6, v10, Lׅ/bj0;->A:I

    .line 140
    .line 141
    int-to-float v6, v6

    .line 142
    iput v6, v13, Lׅ/j31;->Х:F

    .line 143
    .line 144
    iput v6, v13, Lׅ/j31;->х:F

    .line 145
    .line 146
    goto :goto_8

    .line 147
    :cond_c
    :goto_7
    iget v6, v7, Lׅ/j31;->Х:F

    .line 148
    .line 149
    invoke-virtual {v10}, Lׅ/bj0;->B()I

    .line 150
    .line 151
    .line 152
    move-result v8

    .line 153
    int-to-float v8, v8

    .line 154
    add-float/2addr v6, v8

    .line 155
    iput v6, v13, Lׅ/j31;->Х:F

    .line 156
    .line 157
    iput v6, v13, Lׅ/j31;->х:F

    .line 158
    .line 159
    iget v6, v7, Lׅ/j31;->А:F

    .line 160
    .line 161
    invoke-static {v6, v12}, Ljava/lang/Math;->max(FF)F

    .line 162
    .line 163
    .line 164
    move-result v6

    .line 165
    iput v6, v13, Lׅ/j31;->А:F

    .line 166
    .line 167
    :cond_d
    :goto_8
    iget-object v6, v0, Lׅ/so0;->B:Lׅ/to0;

    .line 168
    .line 169
    iget-object v6, v6, Lׅ/fc;->с:Lׅ/ec;

    .line 170
    .line 171
    if-eqz v6, :cond_e

    .line 172
    .line 173
    iget-object v6, v6, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 174
    .line 175
    goto :goto_9

    .line 176
    :cond_e
    const/4 v6, 0x0

    .line 177
    :goto_9
    iget-object v7, v13, Lׅ/j31;->B:Lׅ/i31;

    .line 178
    .line 179
    if-ne v7, v14, :cond_10

    .line 180
    .line 181
    iget v7, v4, Lׅ/ik0;->A:I

    .line 182
    .line 183
    sub-int v7, v5, v7

    .line 184
    .line 185
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    move-object/from16 p2, v9

    .line 190
    .line 191
    iget-wide v8, v0, Lׅ/so0;->A:J

    .line 192
    .line 193
    sub-long v8, p5, v8

    .line 194
    .line 195
    iget v12, v0, Lׅ/so0;->X:I

    .line 196
    .line 197
    mul-int v12, v12, v7

    .line 198
    .line 199
    move-object/from16 v19, v4

    .line 200
    .line 201
    int-to-long v3, v12

    .line 202
    sub-long/2addr v8, v3

    .line 203
    cmp-long v3, v8, v16

    .line 204
    .line 205
    if-ltz v3, :cond_f

    .line 206
    .line 207
    move-object/from16 v3, p2

    .line 208
    .line 209
    iput-object v3, v13, Lׅ/j31;->B:Lׅ/i31;

    .line 210
    .line 211
    sub-long v8, p5, v8

    .line 212
    .line 213
    iput-wide v8, v13, Lׅ/j31;->X:J

    .line 214
    .line 215
    move-object v9, v3

    .line 216
    move-object/from16 v4, v19

    .line 217
    .line 218
    const/4 v12, 0x0

    .line 219
    move-object/from16 v3, p4

    .line 220
    .line 221
    goto :goto_9

    .line 222
    :cond_f
    move-object/from16 v3, p2

    .line 223
    .line 224
    const/4 v8, 0x0

    .line 225
    goto :goto_b

    .line 226
    :cond_10
    move-object/from16 v19, v4

    .line 227
    .line 228
    move-object v3, v9

    .line 229
    if-ne v7, v3, :cond_15

    .line 230
    .line 231
    iget v4, v13, Lׅ/j31;->x:I

    .line 232
    .line 233
    if-lez v4, :cond_11

    .line 234
    .line 235
    iget-wide v7, v13, Lׅ/j31;->X:J

    .line 236
    .line 237
    sub-long v7, p5, v7

    .line 238
    .line 239
    long-to-float v7, v7

    .line 240
    int-to-float v4, v4

    .line 241
    div-float/2addr v7, v4

    .line 242
    const/high16 v4, 0x3f800000    # 1.0f

    .line 243
    .line 244
    const/4 v8, 0x0

    .line 245
    invoke-static {v7, v8, v4}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 246
    .line 247
    .line 248
    move-result v7

    .line 249
    move v8, v7

    .line 250
    goto :goto_a

    .line 251
    :cond_11
    const/4 v8, 0x0

    .line 252
    :goto_a
    if-eqz v6, :cond_12

    .line 253
    .line 254
    invoke-interface {v6, v8}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 255
    .line 256
    .line 257
    move-result v4

    .line 258
    move v8, v4

    .line 259
    :cond_12
    iget v4, v13, Lׅ/j31;->А:F

    .line 260
    .line 261
    mul-float v4, v4, v8

    .line 262
    .line 263
    iget v6, v13, Lׅ/j31;->Х:F

    .line 264
    .line 265
    sub-float/2addr v6, v4

    .line 266
    iput v6, v13, Lׅ/j31;->х:F

    .line 267
    .line 268
    :goto_b
    iget v4, v10, Lׅ/bj0;->A:I

    .line 269
    .line 270
    iget v6, v13, Lׅ/j31;->х:F

    .line 271
    .line 272
    invoke-static {v6}, Lkotlin/math/MathKt;->А(F)I

    .line 273
    .line 274
    .line 275
    move-result v6

    .line 276
    if-gt v6, v4, :cond_13

    .line 277
    .line 278
    goto :goto_c

    .line 279
    :cond_13
    move v4, v6

    .line 280
    :goto_c
    iget-object v6, v13, Lׅ/j31;->B:Lׅ/i31;

    .line 281
    .line 282
    if-ne v6, v3, :cond_14

    .line 283
    .line 284
    const/high16 v18, 0x3f800000    # 1.0f

    .line 285
    .line 286
    cmpl-float v3, v8, v18

    .line 287
    .line 288
    if-ltz v3, :cond_14

    .line 289
    .line 290
    const/4 v8, 0x0

    .line 291
    iput v8, v13, Lׅ/j31;->А:F

    .line 292
    .line 293
    iput-object v15, v13, Lׅ/j31;->B:Lׅ/i31;

    .line 294
    .line 295
    :cond_14
    invoke-virtual {v11}, Lׅ/bj0;->B()I

    .line 296
    .line 297
    .line 298
    move-result v3

    .line 299
    iput v4, v11, Lׅ/bj0;->B:I

    .line 300
    .line 301
    add-int/2addr v4, v3

    .line 302
    iput v4, v11, Lׅ/bj0;->A:I

    .line 303
    .line 304
    const/4 v6, 0x1

    .line 305
    goto :goto_d

    .line 306
    :cond_15
    new-instance v1, Ljava/lang/AssertionError;

    .line 307
    .line 308
    iget-object v2, v13, Lׅ/j31;->B:Lׅ/i31;

    .line 309
    .line 310
    new-instance v3, Ljava/lang/StringBuilder;

    .line 311
    .line 312
    const-string v4, "pos="

    .line 313
    .line 314
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    const-string v4, " state="

    .line 321
    .line 322
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    invoke-direct {v1, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    throw v1

    .line 336
    :goto_d
    if-eq v5, v2, :cond_17

    .line 337
    .line 338
    add-int/lit8 v5, v5, 0x1

    .line 339
    .line 340
    move-object/from16 v3, p4

    .line 341
    .line 342
    move-wide/from16 v7, v16

    .line 343
    .line 344
    move-object/from16 v4, v19

    .line 345
    .line 346
    const/4 v9, 0x1

    .line 347
    goto/16 :goto_1

    .line 348
    .line 349
    :cond_16
    move-wide/from16 v16, v7

    .line 350
    .line 351
    :cond_17
    if-nez v6, :cond_18

    .line 352
    .line 353
    move-wide/from16 v1, v16

    .line 354
    .line 355
    iput-wide v1, v0, Lׅ/so0;->A:J

    .line 356
    .line 357
    :cond_18
    return v6
.end method
