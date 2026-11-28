.class public final Lw0/H4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# instance fields
.field public final synthetic a:Lw0/M4;


# direct methods
.method public constructor <init>(Lw0/M4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/H4;->a:Lw0/M4;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 22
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
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-wide/from16 v1, p3

    .line 4
    .line 5
    move-object v3, v0

    .line 6
    check-cast v3, Ljava/util/Collection;

    .line 7
    .line 8
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    const/4 v4, 0x0

    .line 13
    move v5, v4

    .line 14
    :goto_0
    const-string v6, "Collection contains no element matching the predicate."

    .line 15
    .line 16
    if-ge v5, v3, :cond_a

    .line 17
    .line 18
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v7

    .line 22
    check-cast v7, Lm1/Z;

    .line 23
    .line 24
    invoke-static {v7}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v8

    .line 28
    sget-object v9, Lw0/s4;->THUMB:Lw0/s4;

    .line 29
    .line 30
    if-ne v8, v9, :cond_9

    .line 31
    .line 32
    invoke-interface {v7, v1, v2}, Lm1/Z;->z(J)Lm1/y0;

    .line 33
    .line 34
    .line 35
    move-result-object v14

    .line 36
    move-object v3, v0

    .line 37
    check-cast v3, Ljava/util/Collection;

    .line 38
    .line 39
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    move v5, v4

    .line 44
    :goto_1
    if-ge v5, v3, :cond_8

    .line 45
    .line 46
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    check-cast v7, Lm1/Z;

    .line 51
    .line 52
    invoke-static {v7}, Lm1/D;->a(Lm1/Z;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    sget-object v9, Lw0/s4;->TRACK:Lw0/s4;

    .line 57
    .line 58
    if-ne v8, v9, :cond_7

    .line 59
    .line 60
    move-object/from16 v8, p0

    .line 61
    .line 62
    iget-object v0, v8, Lw0/H4;->a:Lw0/M4;

    .line 63
    .line 64
    iget-object v3, v0, Lw0/M4;->m:LO/D0;

    .line 65
    .line 66
    sget-object v5, LO/D0;->Vertical:LO/D0;

    .line 67
    .line 68
    const/4 v6, 0x2

    .line 69
    const/4 v8, 0x1

    .line 70
    if-ne v3, v5, :cond_0

    .line 71
    .line 72
    iget v3, v14, Lm1/y0;->b:I

    .line 73
    .line 74
    neg-int v3, v3

    .line 75
    invoke-static {v4, v3, v1, v2, v8}, LO1/b;->j(IIJI)J

    .line 76
    .line 77
    .line 78
    move-result-wide v15

    .line 79
    const/16 v19, 0x0

    .line 80
    .line 81
    const/16 v20, 0x0

    .line 82
    .line 83
    const/16 v17, 0x0

    .line 84
    .line 85
    const/16 v18, 0x0

    .line 86
    .line 87
    const/16 v21, 0xe

    .line 88
    .line 89
    invoke-static/range {v15 .. v21}, LO1/a;->a(JIIIII)J

    .line 90
    .line 91
    .line 92
    move-result-wide v1

    .line 93
    invoke-interface {v7, v1, v2}, Lm1/Z;->z(J)Lm1/y0;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    :goto_2
    move-object v11, v1

    .line 98
    goto :goto_3

    .line 99
    :cond_0
    iget v3, v14, Lm1/y0;->a:I

    .line 100
    .line 101
    neg-int v3, v3

    .line 102
    invoke-static {v3, v4, v1, v2, v6}, LO1/b;->j(IIJI)J

    .line 103
    .line 104
    .line 105
    move-result-wide v15

    .line 106
    const/16 v19, 0x0

    .line 107
    .line 108
    const/16 v20, 0x0

    .line 109
    .line 110
    const/16 v17, 0x0

    .line 111
    .line 112
    const/16 v18, 0x0

    .line 113
    .line 114
    const/16 v21, 0xb

    .line 115
    .line 116
    invoke-static/range {v15 .. v21}, LO1/a;->a(JIIIII)J

    .line 117
    .line 118
    .line 119
    move-result-wide v1

    .line 120
    invoke-interface {v7, v1, v2}, Lm1/Z;->z(J)Lm1/y0;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    goto :goto_2

    .line 125
    :goto_3
    new-instance v1, Lkotlin/jvm/internal/D;

    .line 126
    .line 127
    invoke-direct {v1}, Lkotlin/jvm/internal/D;-><init>()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0}, Lw0/M4;->c()F

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    iget-object v3, v0, Lw0/M4;->g:[F

    .line 135
    .line 136
    invoke-static {v3}, Lbi/n;->R([F)Ljava/lang/Float;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->a(FLjava/lang/Float;)Z

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    if-nez v7, :cond_2

    .line 145
    .line 146
    invoke-static {v3}, Lbi/n;->d0([F)Ljava/lang/Float;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->a(FLjava/lang/Float;)Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-eqz v3, :cond_1

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_1
    move v8, v4

    .line 158
    :cond_2
    :goto_4
    sget-object v3, Lw0/D4;->f:Lm1/Q0;

    .line 159
    .line 160
    invoke-interface {v11, v3}, Lm1/e0;->h(Lm1/a;)I

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    const/high16 v7, -0x80000000

    .line 165
    .line 166
    if-eq v3, v7, :cond_3

    .line 167
    .line 168
    move v4, v3

    .line 169
    :cond_3
    iget-object v3, v0, Lw0/M4;->m:LO/D0;

    .line 170
    .line 171
    iget v7, v0, Lw0/M4;->a:I

    .line 172
    .line 173
    if-ne v3, v5, :cond_5

    .line 174
    .line 175
    iget v3, v11, Lm1/y0;->a:I

    .line 176
    .line 177
    iget v5, v14, Lm1/y0;->a:I

    .line 178
    .line 179
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    iget v5, v14, Lm1/y0;->b:I

    .line 184
    .line 185
    iget v9, v11, Lm1/y0;->b:I

    .line 186
    .line 187
    add-int v10, v5, v9

    .line 188
    .line 189
    iget v12, v11, Lm1/y0;->a:I

    .line 190
    .line 191
    sub-int v12, v3, v12

    .line 192
    .line 193
    div-int/2addr v12, v6

    .line 194
    div-int/2addr v5, v6

    .line 195
    iget v13, v14, Lm1/y0;->a:I

    .line 196
    .line 197
    sub-int v13, v3, v13

    .line 198
    .line 199
    div-int/2addr v13, v6

    .line 200
    if-lez v7, :cond_4

    .line 201
    .line 202
    if-nez v8, :cond_4

    .line 203
    .line 204
    mul-int/lit8 v6, v4, 0x2

    .line 205
    .line 206
    sub-int/2addr v9, v6

    .line 207
    int-to-float v6, v9

    .line 208
    mul-float/2addr v6, v2

    .line 209
    invoke-static {v6}, Lqi/a;->b(F)I

    .line 210
    .line 211
    .line 212
    move-result v2

    .line 213
    add-int/2addr v2, v4

    .line 214
    goto :goto_5

    .line 215
    :cond_4
    int-to-float v4, v9

    .line 216
    mul-float/2addr v4, v2

    .line 217
    invoke-static {v4}, Lqi/a;->b(F)I

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    :goto_5
    iput v2, v1, Lkotlin/jvm/internal/D;->a:I

    .line 222
    .line 223
    :goto_6
    move v2, v10

    .line 224
    move v15, v13

    .line 225
    move v13, v5

    .line 226
    goto :goto_9

    .line 227
    :cond_5
    iget v3, v14, Lm1/y0;->a:I

    .line 228
    .line 229
    iget v5, v11, Lm1/y0;->a:I

    .line 230
    .line 231
    add-int/2addr v3, v5

    .line 232
    iget v5, v11, Lm1/y0;->b:I

    .line 233
    .line 234
    iget v9, v14, Lm1/y0;->b:I

    .line 235
    .line 236
    invoke-static {v5, v9}, Ljava/lang/Math;->max(II)I

    .line 237
    .line 238
    .line 239
    move-result v10

    .line 240
    iget v5, v14, Lm1/y0;->a:I

    .line 241
    .line 242
    div-int/lit8 v12, v5, 0x2

    .line 243
    .line 244
    iget v5, v11, Lm1/y0;->b:I

    .line 245
    .line 246
    sub-int v5, v10, v5

    .line 247
    .line 248
    div-int/2addr v5, v6

    .line 249
    if-lez v7, :cond_6

    .line 250
    .line 251
    if-nez v8, :cond_6

    .line 252
    .line 253
    iget v7, v11, Lm1/y0;->a:I

    .line 254
    .line 255
    mul-int/lit8 v8, v4, 0x2

    .line 256
    .line 257
    sub-int/2addr v7, v8

    .line 258
    int-to-float v7, v7

    .line 259
    mul-float/2addr v7, v2

    .line 260
    invoke-static {v7}, Lqi/a;->b(F)I

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    add-int/2addr v2, v4

    .line 265
    :goto_7
    move v13, v2

    .line 266
    goto :goto_8

    .line 267
    :cond_6
    iget v4, v11, Lm1/y0;->a:I

    .line 268
    .line 269
    int-to-float v4, v4

    .line 270
    mul-float/2addr v4, v2

    .line 271
    invoke-static {v4}, Lqi/a;->b(F)I

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    goto :goto_7

    .line 276
    :goto_8
    iget v2, v14, Lm1/y0;->b:I

    .line 277
    .line 278
    sub-int v2, v10, v2

    .line 279
    .line 280
    div-int/2addr v2, v6

    .line 281
    iput v2, v1, Lkotlin/jvm/internal/D;->a:I

    .line 282
    .line 283
    goto :goto_6

    .line 284
    :goto_9
    iget-object v4, v0, Lw0/M4;->h:Lz0/A0;

    .line 285
    .line 286
    invoke-virtual {v4, v3}, Lz0/q1;->f(I)V

    .line 287
    .line 288
    .line 289
    iget-object v0, v0, Lw0/M4;->i:Lz0/A0;

    .line 290
    .line 291
    invoke-virtual {v0, v2}, Lz0/q1;->f(I)V

    .line 292
    .line 293
    .line 294
    new-instance v10, Lw0/G4;

    .line 295
    .line 296
    move-object/from16 v16, v1

    .line 297
    .line 298
    invoke-direct/range {v10 .. v16}, Lw0/G4;-><init>(Lm1/y0;IILm1/y0;ILkotlin/jvm/internal/D;)V

    .line 299
    .line 300
    .line 301
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 302
    .line 303
    move-object/from16 v7, p1

    .line 304
    .line 305
    invoke-interface {v7, v3, v2, v0, v10}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    return-object v0

    .line 310
    :cond_7
    move-object/from16 v8, p0

    .line 311
    .line 312
    move-object/from16 v7, p1

    .line 313
    .line 314
    add-int/lit8 v5, v5, 0x1

    .line 315
    .line 316
    goto/16 :goto_1

    .line 317
    .line 318
    :cond_8
    invoke-static {v6}, LQ1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 319
    .line 320
    .line 321
    new-instance v0, Lai/h;

    .line 322
    .line 323
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 324
    .line 325
    .line 326
    throw v0

    .line 327
    :cond_9
    move-object/from16 v8, p0

    .line 328
    .line 329
    move-object/from16 v7, p1

    .line 330
    .line 331
    add-int/lit8 v5, v5, 0x1

    .line 332
    .line 333
    goto/16 :goto_0

    .line 334
    .line 335
    :cond_a
    invoke-static {v6}, LQ1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 336
    .line 337
    .line 338
    new-instance v0, Lai/h;

    .line 339
    .line 340
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 341
    .line 342
    .line 343
    throw v0
.end method
