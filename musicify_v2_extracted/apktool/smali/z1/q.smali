.class public final synthetic Lz1/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:[F

.field public final synthetic c:Lkotlin/jvm/internal/D;

.field public final synthetic d:Lkotlin/jvm/internal/C;


# direct methods
.method public synthetic constructor <init>(J[FLkotlin/jvm/internal/D;Lkotlin/jvm/internal/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lz1/q;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lz1/q;->b:[F

    .line 7
    .line 8
    iput-object p4, p0, Lz1/q;->c:Lkotlin/jvm/internal/D;

    .line 9
    .line 10
    iput-object p5, p0, Lz1/q;->d:Lkotlin/jvm/internal/C;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lz1/u;

    .line 6
    .line 7
    iget v2, v1, Lz1/u;->b:I

    .line 8
    .line 9
    iget-wide v3, v0, Lz1/q;->a:J

    .line 10
    .line 11
    invoke-static {v3, v4}, Lz1/W;->g(J)I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    if-le v2, v5, :cond_0

    .line 16
    .line 17
    iget v2, v1, Lz1/u;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {v3, v4}, Lz1/W;->g(J)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    :goto_0
    invoke-static {v3, v4}, Lz1/W;->f(J)I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    iget v6, v1, Lz1/u;->c:I

    .line 29
    .line 30
    if-ge v6, v5, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-static {v3, v4}, Lz1/W;->f(J)I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    :goto_1
    invoke-virtual {v1, v2}, Lz1/u;->d(I)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-virtual {v1, v6}, Lz1/u;->d(I)I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-static {v2, v3}, LNj/u0;->d(II)J

    .line 46
    .line 47
    .line 48
    move-result-wide v2

    .line 49
    iget-object v4, v0, Lz1/q;->c:Lkotlin/jvm/internal/D;

    .line 50
    .line 51
    iget v5, v4, Lkotlin/jvm/internal/D;->a:I

    .line 52
    .line 53
    iget-object v1, v1, Lz1/u;->a:Lz1/b;

    .line 54
    .line 55
    iget-object v6, v0, Lz1/q;->b:[F

    .line 56
    .line 57
    invoke-static {v2, v3}, Lz1/W;->g(J)I

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    invoke-static {v2, v3}, Lz1/W;->f(J)I

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    iget-object v9, v1, Lz1/b;->d:LA1/D;

    .line 66
    .line 67
    iget-object v10, v9, LA1/D;->f:Landroid/text/Layout;

    .line 68
    .line 69
    invoke-virtual {v10}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 70
    .line 71
    .line 72
    move-result-object v11

    .line 73
    invoke-interface {v11}, Ljava/lang/CharSequence;->length()I

    .line 74
    .line 75
    .line 76
    move-result v11

    .line 77
    if-ltz v7, :cond_2

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_2
    const-string v12, "startOffset must be > 0"

    .line 81
    .line 82
    invoke-static {v12}, LF1/a;->a(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :goto_2
    if-ge v7, v11, :cond_3

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_3
    const-string v12, "startOffset must be less than text length"

    .line 89
    .line 90
    invoke-static {v12}, LF1/a;->a(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :goto_3
    if-le v8, v7, :cond_4

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_4
    const-string v12, "endOffset must be greater than startOffset"

    .line 97
    .line 98
    invoke-static {v12}, LF1/a;->a(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    :goto_4
    if-gt v8, v11, :cond_5

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_5
    const-string v11, "endOffset must be smaller or equal to text length"

    .line 105
    .line 106
    invoke-static {v11}, LF1/a;->a(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :goto_5
    sub-int v11, v8, v7

    .line 110
    .line 111
    mul-int/lit8 v11, v11, 0x4

    .line 112
    .line 113
    array-length v12, v6

    .line 114
    sub-int/2addr v12, v5

    .line 115
    if-lt v12, v11, :cond_6

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_6
    const-string v11, "array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4"

    .line 119
    .line 120
    invoke-static {v11}, LF1/a;->a(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :goto_6
    invoke-virtual {v10, v7}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 124
    .line 125
    .line 126
    move-result v11

    .line 127
    add-int/lit8 v12, v8, -0x1

    .line 128
    .line 129
    invoke-virtual {v10, v12}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 130
    .line 131
    .line 132
    move-result v12

    .line 133
    new-instance v13, LA1/m;

    .line 134
    .line 135
    invoke-direct {v13, v9}, LA1/m;-><init>(LA1/D;)V

    .line 136
    .line 137
    .line 138
    if-gt v11, v12, :cond_c

    .line 139
    .line 140
    :goto_7
    invoke-virtual {v10, v11}, Landroid/text/Layout;->getLineStart(I)I

    .line 141
    .line 142
    .line 143
    move-result v14

    .line 144
    invoke-virtual {v9, v11}, LA1/D;->f(I)I

    .line 145
    .line 146
    .line 147
    move-result v15

    .line 148
    invoke-static {v7, v14}, Ljava/lang/Math;->max(II)I

    .line 149
    .line 150
    .line 151
    move-result v14

    .line 152
    invoke-static {v8, v15}, Ljava/lang/Math;->min(II)I

    .line 153
    .line 154
    .line 155
    move-result v15

    .line 156
    invoke-virtual {v9, v11}, LA1/D;->g(I)F

    .line 157
    .line 158
    .line 159
    move-result v16

    .line 160
    invoke-virtual {v9, v11}, LA1/D;->e(I)F

    .line 161
    .line 162
    .line 163
    move-result v17

    .line 164
    move-object/from16 p1, v1

    .line 165
    .line 166
    invoke-virtual {v10, v11}, Landroid/text/Layout;->getParagraphDirection(I)I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    move-wide/from16 v18, v2

    .line 171
    .line 172
    const/4 v2, 0x1

    .line 173
    const/4 v3, 0x0

    .line 174
    if-ne v1, v2, :cond_7

    .line 175
    .line 176
    move v1, v2

    .line 177
    goto :goto_8

    .line 178
    :cond_7
    move v1, v3

    .line 179
    :goto_8
    if-ge v14, v15, :cond_b

    .line 180
    .line 181
    invoke-virtual {v10, v14}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 182
    .line 183
    .line 184
    move-result v20

    .line 185
    if-eqz v1, :cond_8

    .line 186
    .line 187
    if-nez v20, :cond_8

    .line 188
    .line 189
    invoke-virtual {v13, v3, v3, v2, v14}, LA1/m;->a(ZZZI)F

    .line 190
    .line 191
    .line 192
    move-result v20

    .line 193
    add-int/lit8 v3, v14, 0x1

    .line 194
    .line 195
    invoke-virtual {v13, v2, v2, v2, v3}, LA1/m;->a(ZZZI)F

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    move/from16 v21, v1

    .line 200
    .line 201
    move v1, v3

    .line 202
    :goto_9
    const/4 v3, 0x0

    .line 203
    goto :goto_a

    .line 204
    :cond_8
    if-eqz v1, :cond_9

    .line 205
    .line 206
    if-eqz v20, :cond_9

    .line 207
    .line 208
    const/4 v3, 0x0

    .line 209
    invoke-virtual {v13, v3, v3, v3, v14}, LA1/m;->a(ZZZI)F

    .line 210
    .line 211
    .line 212
    move-result v20

    .line 213
    move/from16 v21, v1

    .line 214
    .line 215
    add-int/lit8 v1, v14, 0x1

    .line 216
    .line 217
    invoke-virtual {v13, v2, v2, v3, v1}, LA1/m;->a(ZZZI)F

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    move/from16 v22, v20

    .line 222
    .line 223
    move/from16 v20, v1

    .line 224
    .line 225
    move/from16 v1, v22

    .line 226
    .line 227
    goto :goto_a

    .line 228
    :cond_9
    move/from16 v21, v1

    .line 229
    .line 230
    const/4 v3, 0x0

    .line 231
    if-nez v21, :cond_a

    .line 232
    .line 233
    if-eqz v20, :cond_a

    .line 234
    .line 235
    invoke-virtual {v13, v3, v3, v2, v14}, LA1/m;->a(ZZZI)F

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    add-int/lit8 v3, v14, 0x1

    .line 240
    .line 241
    invoke-virtual {v13, v2, v2, v2, v3}, LA1/m;->a(ZZZI)F

    .line 242
    .line 243
    .line 244
    move-result v3

    .line 245
    move/from16 v20, v3

    .line 246
    .line 247
    goto :goto_9

    .line 248
    :cond_a
    invoke-virtual {v13, v3, v3, v3, v14}, LA1/m;->a(ZZZI)F

    .line 249
    .line 250
    .line 251
    move-result v20

    .line 252
    add-int/lit8 v1, v14, 0x1

    .line 253
    .line 254
    invoke-virtual {v13, v2, v2, v3, v1}, LA1/m;->a(ZZZI)F

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    :goto_a
    aput v20, v6, v5

    .line 259
    .line 260
    add-int/lit8 v20, v5, 0x1

    .line 261
    .line 262
    aput v16, v6, v20

    .line 263
    .line 264
    add-int/lit8 v20, v5, 0x2

    .line 265
    .line 266
    aput v1, v6, v20

    .line 267
    .line 268
    add-int/lit8 v1, v5, 0x3

    .line 269
    .line 270
    aput v17, v6, v1

    .line 271
    .line 272
    add-int/lit8 v5, v5, 0x4

    .line 273
    .line 274
    add-int/lit8 v14, v14, 0x1

    .line 275
    .line 276
    move/from16 v1, v21

    .line 277
    .line 278
    goto :goto_8

    .line 279
    :cond_b
    if-eq v11, v12, :cond_d

    .line 280
    .line 281
    add-int/lit8 v11, v11, 0x1

    .line 282
    .line 283
    move-object/from16 v1, p1

    .line 284
    .line 285
    move-wide/from16 v2, v18

    .line 286
    .line 287
    goto/16 :goto_7

    .line 288
    .line 289
    :cond_c
    move-object/from16 p1, v1

    .line 290
    .line 291
    move-wide/from16 v18, v2

    .line 292
    .line 293
    :cond_d
    iget v1, v4, Lkotlin/jvm/internal/D;->a:I

    .line 294
    .line 295
    invoke-static/range {v18 .. v19}, Lz1/W;->e(J)I

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    mul-int/lit8 v2, v2, 0x4

    .line 300
    .line 301
    add-int/2addr v2, v1

    .line 302
    iget v1, v4, Lkotlin/jvm/internal/D;->a:I

    .line 303
    .line 304
    :goto_b
    iget-object v3, v0, Lz1/q;->d:Lkotlin/jvm/internal/C;

    .line 305
    .line 306
    if-ge v1, v2, :cond_e

    .line 307
    .line 308
    add-int/lit8 v5, v1, 0x1

    .line 309
    .line 310
    aget v7, v6, v5

    .line 311
    .line 312
    iget v3, v3, Lkotlin/jvm/internal/C;->a:F

    .line 313
    .line 314
    add-float/2addr v7, v3

    .line 315
    aput v7, v6, v5

    .line 316
    .line 317
    add-int/lit8 v5, v1, 0x3

    .line 318
    .line 319
    aget v7, v6, v5

    .line 320
    .line 321
    add-float/2addr v7, v3

    .line 322
    aput v7, v6, v5

    .line 323
    .line 324
    add-int/lit8 v1, v1, 0x4

    .line 325
    .line 326
    goto :goto_b

    .line 327
    :cond_e
    iput v2, v4, Lkotlin/jvm/internal/D;->a:I

    .line 328
    .line 329
    iget v0, v3, Lkotlin/jvm/internal/C;->a:F

    .line 330
    .line 331
    invoke-virtual/range {p1 .. p1}, Lz1/b;->d()F

    .line 332
    .line 333
    .line 334
    move-result v1

    .line 335
    add-float/2addr v1, v0

    .line 336
    iput v1, v3, Lkotlin/jvm/internal/C;->a:F

    .line 337
    .line 338
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 339
    .line 340
    return-object v0
.end method
