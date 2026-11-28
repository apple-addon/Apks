.class public final synthetic Lu0/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lu0/m;

.field public final synthetic b:Lz0/D1;

.field public final synthetic c:J

.field public final synthetic d:LV0/X;


# direct methods
.method public synthetic constructor <init>(Lu0/m;Lz0/D1;JLV0/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu0/f;->a:Lu0/m;

    .line 5
    .line 6
    iput-object p2, p0, Lu0/f;->b:Lz0/D1;

    .line 7
    .line 8
    iput-wide p3, p0, Lu0/f;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lu0/f;->d:LV0/X;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-wide v1, v0, Lu0/f;->c:J

    .line 4
    .line 5
    iget-object v14, v0, Lu0/f;->d:LV0/X;

    .line 6
    .line 7
    move-object/from16 v3, p1

    .line 8
    .line 9
    check-cast v3, LX0/e;

    .line 10
    .line 11
    iget-object v4, v0, Lu0/f;->a:Lu0/m;

    .line 12
    .line 13
    invoke-virtual {v4}, Lu0/m;->a()F

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    iget-object v4, v4, Lu0/m;->g:Lz0/z0;

    .line 18
    .line 19
    invoke-virtual {v4}, Lz0/p1;->a()F

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    div-float/2addr v5, v4

    .line 24
    const/high16 v4, 0x3f800000    # 1.0f

    .line 25
    .line 26
    invoke-static {v4, v5}, Ljava/lang/Math;->min(FF)F

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    const v7, 0x3ecccccd    # 0.4f

    .line 31
    .line 32
    .line 33
    sub-float/2addr v6, v7

    .line 34
    const/4 v8, 0x0

    .line 35
    invoke-static {v6, v8}, Ljava/lang/Math;->max(FF)F

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    const/4 v9, 0x5

    .line 40
    int-to-float v9, v9

    .line 41
    mul-float/2addr v6, v9

    .line 42
    const/4 v9, 0x3

    .line 43
    int-to-float v9, v9

    .line 44
    div-float/2addr v6, v9

    .line 45
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    sub-float/2addr v5, v4

    .line 50
    cmpg-float v9, v5, v8

    .line 51
    .line 52
    if-gez v9, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move v8, v5

    .line 56
    :goto_0
    const/high16 v5, 0x40000000    # 2.0f

    .line 57
    .line 58
    cmpl-float v9, v8, v5

    .line 59
    .line 60
    if-lez v9, :cond_1

    .line 61
    .line 62
    move v8, v5

    .line 63
    :cond_1
    float-to-double v9, v8

    .line 64
    const/4 v11, 0x2

    .line 65
    int-to-double v11, v11

    .line 66
    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 67
    .line 68
    .line 69
    move-result-wide v9

    .line 70
    double-to-float v9, v9

    .line 71
    const/4 v10, 0x4

    .line 72
    int-to-float v10, v10

    .line 73
    div-float/2addr v9, v10

    .line 74
    sub-float/2addr v8, v9

    .line 75
    const v9, 0x3f4ccccd    # 0.8f

    .line 76
    .line 77
    .line 78
    mul-float/2addr v9, v6

    .line 79
    const/high16 v10, -0x41800000    # -0.25f

    .line 80
    .line 81
    mul-float/2addr v7, v6

    .line 82
    add-float/2addr v7, v10

    .line 83
    add-float/2addr v7, v8

    .line 84
    const/high16 v8, 0x3f000000    # 0.5f

    .line 85
    .line 86
    mul-float/2addr v7, v8

    .line 87
    const/16 v8, 0x168

    .line 88
    .line 89
    int-to-float v8, v8

    .line 90
    mul-float v10, v7, v8

    .line 91
    .line 92
    add-float/2addr v9, v7

    .line 93
    mul-float/2addr v9, v8

    .line 94
    invoke-static {v4, v6}, Ljava/lang/Math;->min(FF)F

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    new-instance v15, Lu0/a;

    .line 99
    .line 100
    invoke-direct {v15, v7, v10, v9, v4}, Lu0/a;-><init>(FFFF)V

    .line 101
    .line 102
    .line 103
    iget-object v0, v0, Lu0/f;->b:Lz0/D1;

    .line 104
    .line 105
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Ljava/lang/Number;

    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    invoke-interface {v3}, LX0/e;->t()J

    .line 116
    .line 117
    .line 118
    move-result-wide v11

    .line 119
    invoke-interface {v3}, LX0/e;->E1()LX0/a$b;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    move/from16 p1, v5

    .line 124
    .line 125
    invoke-virtual {v4}, LX0/a$b;->d()J

    .line 126
    .line 127
    .line 128
    move-result-wide v5

    .line 129
    invoke-virtual {v4}, LX0/a$b;->a()LV0/x;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    invoke-interface {v8}, LV0/x;->save()V

    .line 134
    .line 135
    .line 136
    :try_start_0
    iget-object v8, v4, LX0/a$b;->a:LX0/b;

    .line 137
    .line 138
    invoke-virtual {v8, v11, v12, v7}, LX0/b;->d(JF)V

    .line 139
    .line 140
    .line 141
    sget v7, Lu0/h;->c:F

    .line 142
    .line 143
    invoke-interface {v3, v7}, LO1/c;->A1(F)F

    .line 144
    .line 145
    .line 146
    move-result v7

    .line 147
    sget v8, Lu0/h;->d:F

    .line 148
    .line 149
    invoke-interface {v3, v8}, LO1/c;->A1(F)F

    .line 150
    .line 151
    .line 152
    move-result v11

    .line 153
    div-float v11, v11, p1

    .line 154
    .line 155
    add-float/2addr v11, v7

    .line 156
    new-instance v7, LU0/d;

    .line 157
    .line 158
    invoke-interface {v3}, LX0/e;->c()J

    .line 159
    .line 160
    .line 161
    move-result-wide v12

    .line 162
    invoke-static {v12, v13}, LJ2/a;->g(J)J

    .line 163
    .line 164
    .line 165
    move-result-wide v12

    .line 166
    const/16 v16, 0x20

    .line 167
    .line 168
    shr-long v12, v12, v16

    .line 169
    .line 170
    long-to-int v12, v12

    .line 171
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 172
    .line 173
    .line 174
    move-result v12

    .line 175
    sub-float/2addr v12, v11

    .line 176
    invoke-interface {v3}, LX0/e;->c()J

    .line 177
    .line 178
    .line 179
    move-result-wide v17

    .line 180
    invoke-static/range {v17 .. v18}, LJ2/a;->g(J)J

    .line 181
    .line 182
    .line 183
    move-result-wide v17

    .line 184
    const-wide v19, 0xffffffffL

    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    move/from16 p0, v0

    .line 190
    .line 191
    move-wide/from16 v21, v1

    .line 192
    .line 193
    and-long v0, v17, v19

    .line 194
    .line 195
    long-to-int v0, v0

    .line 196
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    sub-float/2addr v0, v11

    .line 201
    invoke-interface {v3}, LX0/e;->c()J

    .line 202
    .line 203
    .line 204
    move-result-wide v1

    .line 205
    invoke-static {v1, v2}, LJ2/a;->g(J)J

    .line 206
    .line 207
    .line 208
    move-result-wide v1

    .line 209
    shr-long v1, v1, v16

    .line 210
    .line 211
    long-to-int v1, v1

    .line 212
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    add-float/2addr v1, v11

    .line 217
    invoke-interface {v3}, LX0/e;->c()J

    .line 218
    .line 219
    .line 220
    move-result-wide v16

    .line 221
    invoke-static/range {v16 .. v17}, LJ2/a;->g(J)J

    .line 222
    .line 223
    .line 224
    move-result-wide v16
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 225
    move-object/from16 p1, v4

    .line 226
    .line 227
    move-wide/from16 v23, v5

    .line 228
    .line 229
    and-long v4, v16, v19

    .line 230
    .line 231
    long-to-int v2, v4

    .line 232
    :try_start_1
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    add-float/2addr v2, v11

    .line 237
    invoke-direct {v7, v12, v0, v1, v2}, LU0/d;-><init>(FFFF)V

    .line 238
    .line 239
    .line 240
    sub-float v4, v9, v10

    .line 241
    .line 242
    move-object v2, v7

    .line 243
    invoke-virtual {v2}, LU0/d;->f()J

    .line 244
    .line 245
    .line 246
    move-result-wide v6

    .line 247
    invoke-virtual {v2}, LU0/d;->e()J

    .line 248
    .line 249
    .line 250
    move-result-wide v0

    .line 251
    new-instance v25, LX0/j;

    .line 252
    .line 253
    invoke-interface {v3, v8}, LO1/c;->A1(F)F

    .line 254
    .line 255
    .line 256
    move-result v28

    .line 257
    const/16 v27, 0x0

    .line 258
    .line 259
    const/16 v30, 0x1a

    .line 260
    .line 261
    const/16 v29, 0x0

    .line 262
    .line 263
    const/16 v26, 0x2

    .line 264
    .line 265
    invoke-direct/range {v25 .. v30}, LX0/j;-><init>(IIFFI)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 266
    .line 267
    .line 268
    const/4 v12, 0x0

    .line 269
    const/16 v13, 0x300

    .line 270
    .line 271
    const/4 v5, 0x0

    .line 272
    move-wide v8, v0

    .line 273
    move-object/from16 v17, v2

    .line 274
    .line 275
    move-object v0, v3

    .line 276
    move v3, v10

    .line 277
    move-object/from16 v16, v14

    .line 278
    .line 279
    move-wide/from16 v1, v21

    .line 280
    .line 281
    move-wide/from16 v31, v23

    .line 282
    .line 283
    move-object/from16 v11, v25

    .line 284
    .line 285
    move/from16 v10, p0

    .line 286
    .line 287
    move-object/from16 v14, p1

    .line 288
    .line 289
    :try_start_2
    invoke-static/range {v0 .. v13}, LX0/e;->w1(LX0/e;JFFZJJFLX0/f;II)V

    .line 290
    .line 291
    .line 292
    move-wide v3, v1

    .line 293
    move v5, v10

    .line 294
    move-object v6, v15

    .line 295
    move-object/from16 v1, v16

    .line 296
    .line 297
    move-object/from16 v2, v17

    .line 298
    .line 299
    invoke-static/range {v0 .. v6}, Lu0/h;->c(LX0/e;LV0/X;LU0/d;JFLu0/a;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 300
    .line 301
    .line 302
    move-wide/from16 v1, v31

    .line 303
    .line 304
    invoke-static {v14, v1, v2}, LH/a;->i(LX0/a$b;J)V

    .line 305
    .line 306
    .line 307
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 308
    .line 309
    return-object v0

    .line 310
    :catchall_0
    move-exception v0

    .line 311
    move-wide/from16 v1, v31

    .line 312
    .line 313
    goto :goto_1

    .line 314
    :catchall_1
    move-exception v0

    .line 315
    move-object/from16 v14, p1

    .line 316
    .line 317
    move-wide/from16 v1, v23

    .line 318
    .line 319
    goto :goto_1

    .line 320
    :catchall_2
    move-exception v0

    .line 321
    move-object v14, v4

    .line 322
    move-wide v1, v5

    .line 323
    :goto_1
    invoke-static {v14, v1, v2}, LH/a;->i(LX0/a$b;J)V

    .line 324
    .line 325
    .line 326
    throw v0
.end method
