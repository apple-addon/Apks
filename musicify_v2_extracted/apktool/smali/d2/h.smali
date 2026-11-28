.class public final Ld2/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ld2/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ld2/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ld2/h;->a:Ld2/b$a;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Lc2/e;)Z
    .locals 8

    .line 1
    iget-object v0, p0, Lc2/e;->V:[Lc2/e$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v2, v0, v1

    .line 5
    .line 6
    const/4 v3, 0x1

    .line 7
    aget-object v0, v0, v3

    .line 8
    .line 9
    iget-object v4, p0, Lc2/e;->W:Lc2/e;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    check-cast v4, Lc2/f;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v4, 0x0

    .line 17
    :goto_0
    if-eqz v4, :cond_1

    .line 18
    .line 19
    iget-object v5, v4, Lc2/e;->V:[Lc2/e$b;

    .line 20
    .line 21
    aget-object v5, v5, v1

    .line 22
    .line 23
    sget-object v6, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 24
    .line 25
    :cond_1
    if-eqz v4, :cond_2

    .line 26
    .line 27
    iget-object v4, v4, Lc2/e;->V:[Lc2/e$b;

    .line 28
    .line 29
    aget-object v4, v4, v3

    .line 30
    .line 31
    sget-object v5, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 32
    .line 33
    :cond_2
    sget-object v4, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    if-eq v2, v4, :cond_5

    .line 37
    .line 38
    invoke-virtual {p0}, Lc2/e;->F()Z

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    if-nez v6, :cond_5

    .line 43
    .line 44
    sget-object v6, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 45
    .line 46
    if-eq v2, v6, :cond_5

    .line 47
    .line 48
    sget-object v6, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 49
    .line 50
    if-ne v2, v6, :cond_3

    .line 51
    .line 52
    iget v7, p0, Lc2/e;->s:I

    .line 53
    .line 54
    if-nez v7, :cond_3

    .line 55
    .line 56
    iget v7, p0, Lc2/e;->Z:F

    .line 57
    .line 58
    cmpl-float v7, v7, v5

    .line 59
    .line 60
    if-nez v7, :cond_3

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Lc2/e;->y(I)Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    if-nez v7, :cond_5

    .line 67
    .line 68
    :cond_3
    if-ne v2, v6, :cond_4

    .line 69
    .line 70
    iget v2, p0, Lc2/e;->s:I

    .line 71
    .line 72
    if-ne v2, v3, :cond_4

    .line 73
    .line 74
    invoke-virtual {p0}, Lc2/e;->v()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    invoke-virtual {p0, v1, v2}, Lc2/e;->z(II)Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-eqz v2, :cond_4

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    move v2, v1

    .line 86
    goto :goto_2

    .line 87
    :cond_5
    :goto_1
    move v2, v3

    .line 88
    :goto_2
    if-eq v0, v4, :cond_8

    .line 89
    .line 90
    invoke-virtual {p0}, Lc2/e;->G()Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-nez v4, :cond_8

    .line 95
    .line 96
    sget-object v4, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 97
    .line 98
    if-eq v0, v4, :cond_8

    .line 99
    .line 100
    sget-object v4, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 101
    .line 102
    if-ne v0, v4, :cond_6

    .line 103
    .line 104
    iget v6, p0, Lc2/e;->t:I

    .line 105
    .line 106
    if-nez v6, :cond_6

    .line 107
    .line 108
    iget v6, p0, Lc2/e;->Z:F

    .line 109
    .line 110
    cmpl-float v6, v6, v5

    .line 111
    .line 112
    if-nez v6, :cond_6

    .line 113
    .line 114
    invoke-virtual {p0, v3}, Lc2/e;->y(I)Z

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    if-nez v6, :cond_8

    .line 119
    .line 120
    :cond_6
    if-ne v0, v4, :cond_7

    .line 121
    .line 122
    iget v0, p0, Lc2/e;->t:I

    .line 123
    .line 124
    if-ne v0, v3, :cond_7

    .line 125
    .line 126
    invoke-virtual {p0}, Lc2/e;->p()I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    invoke-virtual {p0, v3, v0}, Lc2/e;->z(II)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_7

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_7
    move v0, v1

    .line 138
    goto :goto_4

    .line 139
    :cond_8
    :goto_3
    move v0, v3

    .line 140
    :goto_4
    iget p0, p0, Lc2/e;->Z:F

    .line 141
    .line 142
    cmpl-float p0, p0, v5

    .line 143
    .line 144
    if-lez p0, :cond_9

    .line 145
    .line 146
    if-nez v2, :cond_a

    .line 147
    .line 148
    if-eqz v0, :cond_9

    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_9
    if-eqz v2, :cond_b

    .line 152
    .line 153
    if-eqz v0, :cond_b

    .line 154
    .line 155
    :cond_a
    :goto_5
    return v3

    .line 156
    :cond_b
    return v1
.end method

.method public static b(ILc2/e;Ld2/b$b;Z)V
    .locals 19

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    iget-boolean v3, v0, Lc2/e;->n:Z

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    goto/16 :goto_4

    .line 12
    .line 13
    :cond_0
    instance-of v3, v0, Lc2/f;

    .line 14
    .line 15
    if-nez v3, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lc2/e;->E()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-static {v0}, Ld2/h;->a(Lc2/e;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    new-instance v3, Ld2/b$a;

    .line 30
    .line 31
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-static {v0, v1, v3}, Lc2/f;->e0(Lc2/e;Ld2/b$b;Ld2/b$a;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    sget-object v3, Lc2/d$a;->LEFT:Lc2/d$a;

    .line 38
    .line 39
    invoke-virtual {v0, v3}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    sget-object v4, Lc2/d$a;->RIGHT:Lc2/d$a;

    .line 44
    .line 45
    invoke-virtual {v0, v4}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {v3}, Lc2/d;->d()I

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    invoke-virtual {v4}, Lc2/d;->d()I

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    iget-object v7, v3, Lc2/d;->a:Ljava/util/HashSet;

    .line 58
    .line 59
    if-eqz v7, :cond_d

    .line 60
    .line 61
    iget-boolean v3, v3, Lc2/d;->c:Z

    .line 62
    .line 63
    if-eqz v3, :cond_d

    .line 64
    .line 65
    invoke-virtual {v7}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    :cond_2
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-eqz v7, :cond_d

    .line 74
    .line 75
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    check-cast v7, Lc2/d;

    .line 80
    .line 81
    iget-object v12, v7, Lc2/d;->d:Lc2/e;

    .line 82
    .line 83
    add-int/lit8 v13, p0, 0x1

    .line 84
    .line 85
    invoke-static {v12}, Ld2/h;->a(Lc2/e;)Z

    .line 86
    .line 87
    .line 88
    move-result v14

    .line 89
    invoke-virtual {v12}, Lc2/e;->E()Z

    .line 90
    .line 91
    .line 92
    move-result v15

    .line 93
    if-eqz v15, :cond_3

    .line 94
    .line 95
    if-eqz v14, :cond_3

    .line 96
    .line 97
    new-instance v15, Ld2/b$a;

    .line 98
    .line 99
    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-static {v12, v1, v15}, Lc2/f;->e0(Lc2/e;Ld2/b$b;Ld2/b$a;)V

    .line 103
    .line 104
    .line 105
    :cond_3
    iget-object v15, v12, Lc2/e;->K:Lc2/d;

    .line 106
    .line 107
    const/16 v16, 0x0

    .line 108
    .line 109
    iget-object v9, v12, Lc2/e;->M:Lc2/d;

    .line 110
    .line 111
    const/16 v17, 0x0

    .line 112
    .line 113
    if-ne v7, v15, :cond_4

    .line 114
    .line 115
    iget-object v10, v9, Lc2/d;->f:Lc2/d;

    .line 116
    .line 117
    if-eqz v10, :cond_4

    .line 118
    .line 119
    iget-boolean v10, v10, Lc2/d;->c:Z

    .line 120
    .line 121
    if-nez v10, :cond_5

    .line 122
    .line 123
    :cond_4
    if-ne v7, v9, :cond_6

    .line 124
    .line 125
    iget-object v10, v15, Lc2/d;->f:Lc2/d;

    .line 126
    .line 127
    if-eqz v10, :cond_6

    .line 128
    .line 129
    iget-boolean v10, v10, Lc2/d;->c:Z

    .line 130
    .line 131
    if-eqz v10, :cond_6

    .line 132
    .line 133
    :cond_5
    const/4 v10, 0x1

    .line 134
    :goto_1
    const/16 v18, 0x1

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_6
    move/from16 v10, v16

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :goto_2
    iget-object v8, v12, Lc2/e;->V:[Lc2/e$b;

    .line 141
    .line 142
    aget-object v8, v8, v16

    .line 143
    .line 144
    sget-object v11, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 145
    .line 146
    if-ne v8, v11, :cond_9

    .line 147
    .line 148
    if-eqz v14, :cond_7

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_7
    if-ne v8, v11, :cond_2

    .line 152
    .line 153
    iget v7, v12, Lc2/e;->w:I

    .line 154
    .line 155
    if-ltz v7, :cond_2

    .line 156
    .line 157
    iget v7, v12, Lc2/e;->v:I

    .line 158
    .line 159
    if-ltz v7, :cond_2

    .line 160
    .line 161
    iget v7, v12, Lc2/e;->j0:I

    .line 162
    .line 163
    const/16 v8, 0x8

    .line 164
    .line 165
    if-eq v7, v8, :cond_8

    .line 166
    .line 167
    iget v7, v12, Lc2/e;->s:I

    .line 168
    .line 169
    if-nez v7, :cond_2

    .line 170
    .line 171
    iget v7, v12, Lc2/e;->Z:F

    .line 172
    .line 173
    cmpl-float v7, v7, v17

    .line 174
    .line 175
    if-nez v7, :cond_2

    .line 176
    .line 177
    :cond_8
    invoke-virtual {v12}, Lc2/e;->C()Z

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    if-nez v7, :cond_2

    .line 182
    .line 183
    iget-boolean v7, v12, Lc2/e;->H:Z

    .line 184
    .line 185
    if-nez v7, :cond_2

    .line 186
    .line 187
    if-eqz v10, :cond_2

    .line 188
    .line 189
    invoke-virtual {v12}, Lc2/e;->C()Z

    .line 190
    .line 191
    .line 192
    move-result v7

    .line 193
    if-nez v7, :cond_2

    .line 194
    .line 195
    invoke-static {v13, v0, v1, v12, v2}, Ld2/h;->d(ILc2/e;Ld2/b$b;Lc2/e;Z)V

    .line 196
    .line 197
    .line 198
    goto/16 :goto_0

    .line 199
    .line 200
    :cond_9
    :goto_3
    invoke-virtual {v12}, Lc2/e;->E()Z

    .line 201
    .line 202
    .line 203
    move-result v8

    .line 204
    if-eqz v8, :cond_a

    .line 205
    .line 206
    goto/16 :goto_0

    .line 207
    .line 208
    :cond_a
    if-ne v7, v15, :cond_b

    .line 209
    .line 210
    iget-object v8, v9, Lc2/d;->f:Lc2/d;

    .line 211
    .line 212
    if-nez v8, :cond_b

    .line 213
    .line 214
    invoke-virtual {v15}, Lc2/d;->e()I

    .line 215
    .line 216
    .line 217
    move-result v7

    .line 218
    add-int/2addr v7, v5

    .line 219
    invoke-virtual {v12}, Lc2/e;->v()I

    .line 220
    .line 221
    .line 222
    move-result v8

    .line 223
    add-int/2addr v8, v7

    .line 224
    invoke-virtual {v12, v7, v8}, Lc2/e;->P(II)V

    .line 225
    .line 226
    .line 227
    invoke-static {v13, v12, v1, v2}, Ld2/h;->b(ILc2/e;Ld2/b$b;Z)V

    .line 228
    .line 229
    .line 230
    goto/16 :goto_0

    .line 231
    .line 232
    :cond_b
    if-ne v7, v9, :cond_c

    .line 233
    .line 234
    iget-object v7, v15, Lc2/d;->f:Lc2/d;

    .line 235
    .line 236
    if-nez v7, :cond_c

    .line 237
    .line 238
    invoke-virtual {v9}, Lc2/d;->e()I

    .line 239
    .line 240
    .line 241
    move-result v7

    .line 242
    sub-int v7, v5, v7

    .line 243
    .line 244
    invoke-virtual {v12}, Lc2/e;->v()I

    .line 245
    .line 246
    .line 247
    move-result v8

    .line 248
    sub-int v8, v7, v8

    .line 249
    .line 250
    invoke-virtual {v12, v8, v7}, Lc2/e;->P(II)V

    .line 251
    .line 252
    .line 253
    invoke-static {v13, v12, v1, v2}, Ld2/h;->b(ILc2/e;Ld2/b$b;Z)V

    .line 254
    .line 255
    .line 256
    goto/16 :goto_0

    .line 257
    .line 258
    :cond_c
    if-eqz v10, :cond_2

    .line 259
    .line 260
    invoke-virtual {v12}, Lc2/e;->C()Z

    .line 261
    .line 262
    .line 263
    move-result v7

    .line 264
    if-nez v7, :cond_2

    .line 265
    .line 266
    invoke-static {v13, v12, v1, v2}, Ld2/h;->c(ILc2/e;Ld2/b$b;Z)V

    .line 267
    .line 268
    .line 269
    goto/16 :goto_0

    .line 270
    .line 271
    :cond_d
    const/16 v16, 0x0

    .line 272
    .line 273
    const/16 v17, 0x0

    .line 274
    .line 275
    const/16 v18, 0x1

    .line 276
    .line 277
    instance-of v3, v0, Lc2/h;

    .line 278
    .line 279
    if-eqz v3, :cond_e

    .line 280
    .line 281
    :goto_4
    return-void

    .line 282
    :cond_e
    iget-object v3, v4, Lc2/d;->a:Ljava/util/HashSet;

    .line 283
    .line 284
    if-eqz v3, :cond_1b

    .line 285
    .line 286
    iget-boolean v4, v4, Lc2/d;->c:Z

    .line 287
    .line 288
    if-eqz v4, :cond_1b

    .line 289
    .line 290
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    :cond_f
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 295
    .line 296
    .line 297
    move-result v4

    .line 298
    if-eqz v4, :cond_1b

    .line 299
    .line 300
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    check-cast v4, Lc2/d;

    .line 305
    .line 306
    iget-object v5, v4, Lc2/d;->d:Lc2/e;

    .line 307
    .line 308
    add-int/lit8 v8, p0, 0x1

    .line 309
    .line 310
    invoke-static {v5}, Ld2/h;->a(Lc2/e;)Z

    .line 311
    .line 312
    .line 313
    move-result v7

    .line 314
    invoke-virtual {v5}, Lc2/e;->E()Z

    .line 315
    .line 316
    .line 317
    move-result v9

    .line 318
    if-eqz v9, :cond_10

    .line 319
    .line 320
    if-eqz v7, :cond_10

    .line 321
    .line 322
    new-instance v9, Ld2/b$a;

    .line 323
    .line 324
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 325
    .line 326
    .line 327
    invoke-static {v5, v1, v9}, Lc2/f;->e0(Lc2/e;Ld2/b$b;Ld2/b$a;)V

    .line 328
    .line 329
    .line 330
    :cond_10
    iget-object v9, v5, Lc2/e;->K:Lc2/d;

    .line 331
    .line 332
    iget-object v10, v5, Lc2/e;->M:Lc2/d;

    .line 333
    .line 334
    if-ne v4, v9, :cond_11

    .line 335
    .line 336
    iget-object v11, v10, Lc2/d;->f:Lc2/d;

    .line 337
    .line 338
    if-eqz v11, :cond_11

    .line 339
    .line 340
    iget-boolean v11, v11, Lc2/d;->c:Z

    .line 341
    .line 342
    if-nez v11, :cond_12

    .line 343
    .line 344
    :cond_11
    if-ne v4, v10, :cond_13

    .line 345
    .line 346
    iget-object v11, v9, Lc2/d;->f:Lc2/d;

    .line 347
    .line 348
    if-eqz v11, :cond_13

    .line 349
    .line 350
    iget-boolean v11, v11, Lc2/d;->c:Z

    .line 351
    .line 352
    if-eqz v11, :cond_13

    .line 353
    .line 354
    :cond_12
    move/from16 v11, v18

    .line 355
    .line 356
    goto :goto_6

    .line 357
    :cond_13
    move/from16 v11, v16

    .line 358
    .line 359
    :goto_6
    iget-object v12, v5, Lc2/e;->V:[Lc2/e$b;

    .line 360
    .line 361
    aget-object v12, v12, v16

    .line 362
    .line 363
    sget-object v13, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 364
    .line 365
    if-ne v12, v13, :cond_14

    .line 366
    .line 367
    if-eqz v7, :cond_15

    .line 368
    .line 369
    :cond_14
    const/16 v7, 0x8

    .line 370
    .line 371
    goto :goto_7

    .line 372
    :cond_15
    if-ne v12, v13, :cond_17

    .line 373
    .line 374
    iget v4, v5, Lc2/e;->w:I

    .line 375
    .line 376
    if-ltz v4, :cond_17

    .line 377
    .line 378
    iget v4, v5, Lc2/e;->v:I

    .line 379
    .line 380
    if-ltz v4, :cond_17

    .line 381
    .line 382
    iget v4, v5, Lc2/e;->j0:I

    .line 383
    .line 384
    const/16 v7, 0x8

    .line 385
    .line 386
    if-eq v4, v7, :cond_16

    .line 387
    .line 388
    iget v4, v5, Lc2/e;->s:I

    .line 389
    .line 390
    if-nez v4, :cond_f

    .line 391
    .line 392
    iget v4, v5, Lc2/e;->Z:F

    .line 393
    .line 394
    cmpl-float v4, v4, v17

    .line 395
    .line 396
    if-nez v4, :cond_f

    .line 397
    .line 398
    :cond_16
    invoke-virtual {v5}, Lc2/e;->C()Z

    .line 399
    .line 400
    .line 401
    move-result v4

    .line 402
    if-nez v4, :cond_f

    .line 403
    .line 404
    iget-boolean v4, v5, Lc2/e;->H:Z

    .line 405
    .line 406
    if-nez v4, :cond_f

    .line 407
    .line 408
    if-eqz v11, :cond_f

    .line 409
    .line 410
    invoke-virtual {v5}, Lc2/e;->C()Z

    .line 411
    .line 412
    .line 413
    move-result v4

    .line 414
    if-nez v4, :cond_f

    .line 415
    .line 416
    invoke-static {v8, v0, v1, v5, v2}, Ld2/h;->d(ILc2/e;Ld2/b$b;Lc2/e;Z)V

    .line 417
    .line 418
    .line 419
    goto :goto_5

    .line 420
    :cond_17
    const/16 v7, 0x8

    .line 421
    .line 422
    goto/16 :goto_5

    .line 423
    .line 424
    :goto_7
    invoke-virtual {v5}, Lc2/e;->E()Z

    .line 425
    .line 426
    .line 427
    move-result v12

    .line 428
    if-eqz v12, :cond_18

    .line 429
    .line 430
    goto/16 :goto_5

    .line 431
    .line 432
    :cond_18
    if-ne v4, v9, :cond_19

    .line 433
    .line 434
    iget-object v12, v10, Lc2/d;->f:Lc2/d;

    .line 435
    .line 436
    if-nez v12, :cond_19

    .line 437
    .line 438
    invoke-virtual {v9}, Lc2/d;->e()I

    .line 439
    .line 440
    .line 441
    move-result v4

    .line 442
    add-int/2addr v4, v6

    .line 443
    invoke-virtual {v5}, Lc2/e;->v()I

    .line 444
    .line 445
    .line 446
    move-result v9

    .line 447
    add-int/2addr v9, v4

    .line 448
    invoke-virtual {v5, v4, v9}, Lc2/e;->P(II)V

    .line 449
    .line 450
    .line 451
    invoke-static {v8, v5, v1, v2}, Ld2/h;->b(ILc2/e;Ld2/b$b;Z)V

    .line 452
    .line 453
    .line 454
    goto/16 :goto_5

    .line 455
    .line 456
    :cond_19
    if-ne v4, v10, :cond_1a

    .line 457
    .line 458
    iget-object v4, v9, Lc2/d;->f:Lc2/d;

    .line 459
    .line 460
    if-nez v4, :cond_1a

    .line 461
    .line 462
    invoke-virtual {v10}, Lc2/d;->e()I

    .line 463
    .line 464
    .line 465
    move-result v4

    .line 466
    sub-int v4, v6, v4

    .line 467
    .line 468
    invoke-virtual {v5}, Lc2/e;->v()I

    .line 469
    .line 470
    .line 471
    move-result v9

    .line 472
    sub-int v9, v4, v9

    .line 473
    .line 474
    invoke-virtual {v5, v9, v4}, Lc2/e;->P(II)V

    .line 475
    .line 476
    .line 477
    invoke-static {v8, v5, v1, v2}, Ld2/h;->b(ILc2/e;Ld2/b$b;Z)V

    .line 478
    .line 479
    .line 480
    goto/16 :goto_5

    .line 481
    .line 482
    :cond_1a
    if-eqz v11, :cond_f

    .line 483
    .line 484
    invoke-virtual {v5}, Lc2/e;->C()Z

    .line 485
    .line 486
    .line 487
    move-result v4

    .line 488
    if-nez v4, :cond_f

    .line 489
    .line 490
    invoke-static {v8, v5, v1, v2}, Ld2/h;->c(ILc2/e;Ld2/b$b;Z)V

    .line 491
    .line 492
    .line 493
    goto/16 :goto_5

    .line 494
    .line 495
    :cond_1b
    move/from16 v1, v18

    .line 496
    .line 497
    iput-boolean v1, v0, Lc2/e;->n:Z

    .line 498
    .line 499
    return-void
.end method

.method public static c(ILc2/e;Ld2/b$b;Z)V
    .locals 6

    .line 1
    iget v0, p1, Lc2/e;->g0:F

    .line 2
    .line 3
    iget-object v1, p1, Lc2/e;->K:Lc2/d;

    .line 4
    .line 5
    iget-object v2, v1, Lc2/d;->f:Lc2/d;

    .line 6
    .line 7
    invoke-virtual {v2}, Lc2/d;->d()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-object v3, p1, Lc2/e;->M:Lc2/d;

    .line 12
    .line 13
    iget-object v4, v3, Lc2/d;->f:Lc2/d;

    .line 14
    .line 15
    invoke-virtual {v4}, Lc2/d;->d()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    invoke-virtual {v1}, Lc2/d;->e()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    add-int/2addr v1, v2

    .line 24
    invoke-virtual {v3}, Lc2/d;->e()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    sub-int v3, v4, v3

    .line 29
    .line 30
    const/high16 v5, 0x3f000000    # 0.5f

    .line 31
    .line 32
    if-ne v2, v4, :cond_0

    .line 33
    .line 34
    move v0, v5

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v2, v1

    .line 37
    move v4, v3

    .line 38
    :goto_0
    invoke-virtual {p1}, Lc2/e;->v()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    sub-int v3, v4, v2

    .line 43
    .line 44
    sub-int/2addr v3, v1

    .line 45
    if-le v2, v4, :cond_1

    .line 46
    .line 47
    sub-int v3, v2, v4

    .line 48
    .line 49
    sub-int/2addr v3, v1

    .line 50
    :cond_1
    if-lez v3, :cond_2

    .line 51
    .line 52
    int-to-float v3, v3

    .line 53
    mul-float/2addr v0, v3

    .line 54
    add-float/2addr v0, v5

    .line 55
    :goto_1
    float-to-int v0, v0

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    int-to-float v3, v3

    .line 58
    mul-float/2addr v0, v3

    .line 59
    goto :goto_1

    .line 60
    :goto_2
    add-int/2addr v0, v2

    .line 61
    add-int v3, v0, v1

    .line 62
    .line 63
    if-le v2, v4, :cond_3

    .line 64
    .line 65
    sub-int v3, v0, v1

    .line 66
    .line 67
    :cond_3
    invoke-virtual {p1, v0, v3}, Lc2/e;->P(II)V

    .line 68
    .line 69
    .line 70
    add-int/lit8 p0, p0, 0x1

    .line 71
    .line 72
    invoke-static {p0, p1, p2, p3}, Ld2/h;->b(ILc2/e;Ld2/b$b;Z)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public static d(ILc2/e;Ld2/b$b;Lc2/e;Z)V
    .locals 7

    .line 1
    iget v0, p3, Lc2/e;->g0:F

    .line 2
    .line 3
    iget-object v1, p3, Lc2/e;->K:Lc2/d;

    .line 4
    .line 5
    iget-object v2, v1, Lc2/d;->f:Lc2/d;

    .line 6
    .line 7
    invoke-virtual {v2}, Lc2/d;->d()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-virtual {v1}, Lc2/d;->e()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v2

    .line 16
    iget-object v2, p3, Lc2/e;->M:Lc2/d;

    .line 17
    .line 18
    iget-object v3, v2, Lc2/d;->f:Lc2/d;

    .line 19
    .line 20
    invoke-virtual {v3}, Lc2/d;->d()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-virtual {v2}, Lc2/d;->e()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    sub-int/2addr v3, v2

    .line 29
    if-lt v3, v1, :cond_4

    .line 30
    .line 31
    invoke-virtual {p3}, Lc2/e;->v()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    iget v4, p3, Lc2/e;->j0:I

    .line 36
    .line 37
    const/16 v5, 0x8

    .line 38
    .line 39
    const/high16 v6, 0x3f000000    # 0.5f

    .line 40
    .line 41
    if-eq v4, v5, :cond_3

    .line 42
    .line 43
    iget v4, p3, Lc2/e;->s:I

    .line 44
    .line 45
    const/4 v5, 0x2

    .line 46
    if-ne v4, v5, :cond_1

    .line 47
    .line 48
    instance-of v2, p1, Lc2/f;

    .line 49
    .line 50
    if-eqz v2, :cond_0

    .line 51
    .line 52
    invoke-virtual {p1}, Lc2/e;->v()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    iget-object p1, p1, Lc2/e;->W:Lc2/e;

    .line 58
    .line 59
    invoke-virtual {p1}, Lc2/e;->v()I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    :goto_0
    iget v2, p3, Lc2/e;->g0:F

    .line 64
    .line 65
    mul-float/2addr v2, v6

    .line 66
    int-to-float p1, p1

    .line 67
    mul-float/2addr v2, p1

    .line 68
    float-to-int v2, v2

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    if-nez v4, :cond_2

    .line 71
    .line 72
    sub-int v2, v3, v1

    .line 73
    .line 74
    :cond_2
    :goto_1
    iget p1, p3, Lc2/e;->v:I

    .line 75
    .line 76
    invoke-static {p1, v2}, Ljava/lang/Math;->max(II)I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    iget p1, p3, Lc2/e;->w:I

    .line 81
    .line 82
    if-lez p1, :cond_3

    .line 83
    .line 84
    invoke-static {p1, v2}, Ljava/lang/Math;->min(II)I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    :cond_3
    sub-int/2addr v3, v1

    .line 89
    sub-int/2addr v3, v2

    .line 90
    int-to-float p1, v3

    .line 91
    mul-float/2addr v0, p1

    .line 92
    add-float/2addr v0, v6

    .line 93
    float-to-int p1, v0

    .line 94
    add-int/2addr v1, p1

    .line 95
    add-int/2addr v2, v1

    .line 96
    invoke-virtual {p3, v1, v2}, Lc2/e;->P(II)V

    .line 97
    .line 98
    .line 99
    add-int/lit8 p0, p0, 0x1

    .line 100
    .line 101
    invoke-static {p0, p3, p2, p4}, Ld2/h;->b(ILc2/e;Ld2/b$b;Z)V

    .line 102
    .line 103
    .line 104
    :cond_4
    return-void
.end method

.method public static e(ILc2/e;Ld2/b$b;)V
    .locals 6

    .line 1
    iget v0, p1, Lc2/e;->h0:F

    .line 2
    .line 3
    iget-object v1, p1, Lc2/e;->L:Lc2/d;

    .line 4
    .line 5
    iget-object v2, v1, Lc2/d;->f:Lc2/d;

    .line 6
    .line 7
    invoke-virtual {v2}, Lc2/d;->d()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-object v3, p1, Lc2/e;->N:Lc2/d;

    .line 12
    .line 13
    iget-object v4, v3, Lc2/d;->f:Lc2/d;

    .line 14
    .line 15
    invoke-virtual {v4}, Lc2/d;->d()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    invoke-virtual {v1}, Lc2/d;->e()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    add-int/2addr v1, v2

    .line 24
    invoke-virtual {v3}, Lc2/d;->e()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    sub-int v3, v4, v3

    .line 29
    .line 30
    const/high16 v5, 0x3f000000    # 0.5f

    .line 31
    .line 32
    if-ne v2, v4, :cond_0

    .line 33
    .line 34
    move v0, v5

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v2, v1

    .line 37
    move v4, v3

    .line 38
    :goto_0
    invoke-virtual {p1}, Lc2/e;->p()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    sub-int v3, v4, v2

    .line 43
    .line 44
    sub-int/2addr v3, v1

    .line 45
    if-le v2, v4, :cond_1

    .line 46
    .line 47
    sub-int v3, v2, v4

    .line 48
    .line 49
    sub-int/2addr v3, v1

    .line 50
    :cond_1
    if-lez v3, :cond_2

    .line 51
    .line 52
    int-to-float v3, v3

    .line 53
    mul-float/2addr v0, v3

    .line 54
    add-float/2addr v0, v5

    .line 55
    :goto_1
    float-to-int v0, v0

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    int-to-float v3, v3

    .line 58
    mul-float/2addr v0, v3

    .line 59
    goto :goto_1

    .line 60
    :goto_2
    add-int v3, v2, v0

    .line 61
    .line 62
    add-int v5, v3, v1

    .line 63
    .line 64
    if-le v2, v4, :cond_3

    .line 65
    .line 66
    sub-int v3, v2, v0

    .line 67
    .line 68
    sub-int v5, v3, v1

    .line 69
    .line 70
    :cond_3
    invoke-virtual {p1, v3, v5}, Lc2/e;->Q(II)V

    .line 71
    .line 72
    .line 73
    add-int/lit8 p0, p0, 0x1

    .line 74
    .line 75
    invoke-static {p0, p1, p2}, Ld2/h;->g(ILc2/e;Ld2/b$b;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public static f(ILc2/e;Ld2/b$b;Lc2/e;)V
    .locals 7

    .line 1
    iget v0, p3, Lc2/e;->h0:F

    .line 2
    .line 3
    iget-object v1, p3, Lc2/e;->L:Lc2/d;

    .line 4
    .line 5
    iget-object v2, v1, Lc2/d;->f:Lc2/d;

    .line 6
    .line 7
    invoke-virtual {v2}, Lc2/d;->d()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-virtual {v1}, Lc2/d;->e()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v2

    .line 16
    iget-object v2, p3, Lc2/e;->N:Lc2/d;

    .line 17
    .line 18
    iget-object v3, v2, Lc2/d;->f:Lc2/d;

    .line 19
    .line 20
    invoke-virtual {v3}, Lc2/d;->d()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-virtual {v2}, Lc2/d;->e()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    sub-int/2addr v3, v2

    .line 29
    if-lt v3, v1, :cond_4

    .line 30
    .line 31
    invoke-virtual {p3}, Lc2/e;->p()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    iget v4, p3, Lc2/e;->j0:I

    .line 36
    .line 37
    const/16 v5, 0x8

    .line 38
    .line 39
    const/high16 v6, 0x3f000000    # 0.5f

    .line 40
    .line 41
    if-eq v4, v5, :cond_3

    .line 42
    .line 43
    iget v4, p3, Lc2/e;->t:I

    .line 44
    .line 45
    const/4 v5, 0x2

    .line 46
    if-ne v4, v5, :cond_1

    .line 47
    .line 48
    instance-of v2, p1, Lc2/f;

    .line 49
    .line 50
    if-eqz v2, :cond_0

    .line 51
    .line 52
    invoke-virtual {p1}, Lc2/e;->p()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    iget-object p1, p1, Lc2/e;->W:Lc2/e;

    .line 58
    .line 59
    invoke-virtual {p1}, Lc2/e;->p()I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    :goto_0
    mul-float v2, v0, v6

    .line 64
    .line 65
    int-to-float p1, p1

    .line 66
    mul-float/2addr v2, p1

    .line 67
    float-to-int v2, v2

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    if-nez v4, :cond_2

    .line 70
    .line 71
    sub-int v2, v3, v1

    .line 72
    .line 73
    :cond_2
    :goto_1
    iget p1, p3, Lc2/e;->y:I

    .line 74
    .line 75
    invoke-static {p1, v2}, Ljava/lang/Math;->max(II)I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    iget p1, p3, Lc2/e;->z:I

    .line 80
    .line 81
    if-lez p1, :cond_3

    .line 82
    .line 83
    invoke-static {p1, v2}, Ljava/lang/Math;->min(II)I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    :cond_3
    sub-int/2addr v3, v1

    .line 88
    sub-int/2addr v3, v2

    .line 89
    int-to-float p1, v3

    .line 90
    mul-float/2addr v0, p1

    .line 91
    add-float/2addr v0, v6

    .line 92
    float-to-int p1, v0

    .line 93
    add-int/2addr v1, p1

    .line 94
    add-int/2addr v2, v1

    .line 95
    invoke-virtual {p3, v1, v2}, Lc2/e;->Q(II)V

    .line 96
    .line 97
    .line 98
    add-int/lit8 p0, p0, 0x1

    .line 99
    .line 100
    invoke-static {p0, p3, p2}, Ld2/h;->g(ILc2/e;Ld2/b$b;)V

    .line 101
    .line 102
    .line 103
    :cond_4
    return-void
.end method

.method public static g(ILc2/e;Ld2/b$b;)V
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget-boolean v2, v0, Lc2/e;->o:Z

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_5

    .line 10
    .line 11
    :cond_0
    instance-of v2, v0, Lc2/f;

    .line 12
    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lc2/e;->E()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-static {v0}, Ld2/h;->a(Lc2/e;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    new-instance v2, Ld2/b$a;

    .line 28
    .line 29
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-static {v0, v1, v2}, Lc2/f;->e0(Lc2/e;Ld2/b$b;Ld2/b$a;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    sget-object v2, Lc2/d$a;->TOP:Lc2/d$a;

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    sget-object v3, Lc2/d$a;->BOTTOM:Lc2/d$a;

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v2}, Lc2/d;->d()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    invoke-virtual {v3}, Lc2/d;->d()I

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    iget-object v6, v2, Lc2/d;->a:Ljava/util/HashSet;

    .line 56
    .line 57
    const/4 v7, 0x1

    .line 58
    const/16 v10, 0x8

    .line 59
    .line 60
    if-eqz v6, :cond_d

    .line 61
    .line 62
    iget-boolean v2, v2, Lc2/d;->c:Z

    .line 63
    .line 64
    if-eqz v2, :cond_d

    .line 65
    .line 66
    invoke-virtual {v6}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-eqz v6, :cond_d

    .line 75
    .line 76
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    check-cast v6, Lc2/d;

    .line 81
    .line 82
    iget-object v11, v6, Lc2/d;->d:Lc2/e;

    .line 83
    .line 84
    add-int/lit8 v12, p0, 0x1

    .line 85
    .line 86
    invoke-static {v11}, Ld2/h;->a(Lc2/e;)Z

    .line 87
    .line 88
    .line 89
    move-result v13

    .line 90
    invoke-virtual {v11}, Lc2/e;->E()Z

    .line 91
    .line 92
    .line 93
    move-result v14

    .line 94
    if-eqz v14, :cond_2

    .line 95
    .line 96
    if-eqz v13, :cond_2

    .line 97
    .line 98
    new-instance v14, Ld2/b$a;

    .line 99
    .line 100
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-static {v11, v1, v14}, Lc2/f;->e0(Lc2/e;Ld2/b$b;Ld2/b$a;)V

    .line 104
    .line 105
    .line 106
    :cond_2
    iget-object v14, v11, Lc2/e;->L:Lc2/d;

    .line 107
    .line 108
    iget-object v15, v11, Lc2/e;->N:Lc2/d;

    .line 109
    .line 110
    if-ne v6, v14, :cond_3

    .line 111
    .line 112
    iget-object v8, v15, Lc2/d;->f:Lc2/d;

    .line 113
    .line 114
    if-eqz v8, :cond_3

    .line 115
    .line 116
    iget-boolean v8, v8, Lc2/d;->c:Z

    .line 117
    .line 118
    if-nez v8, :cond_4

    .line 119
    .line 120
    :cond_3
    if-ne v6, v15, :cond_5

    .line 121
    .line 122
    iget-object v8, v14, Lc2/d;->f:Lc2/d;

    .line 123
    .line 124
    if-eqz v8, :cond_5

    .line 125
    .line 126
    iget-boolean v8, v8, Lc2/d;->c:Z

    .line 127
    .line 128
    if-eqz v8, :cond_5

    .line 129
    .line 130
    :cond_4
    move v8, v7

    .line 131
    :goto_1
    const/16 v16, 0x0

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_5
    const/4 v8, 0x0

    .line 135
    goto :goto_1

    .line 136
    :goto_2
    iget-object v9, v11, Lc2/e;->V:[Lc2/e$b;

    .line 137
    .line 138
    aget-object v9, v9, v7

    .line 139
    .line 140
    move/from16 v17, v7

    .line 141
    .line 142
    sget-object v7, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 143
    .line 144
    if-ne v9, v7, :cond_8

    .line 145
    .line 146
    if-eqz v13, :cond_6

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_6
    if-ne v9, v7, :cond_9

    .line 150
    .line 151
    iget v6, v11, Lc2/e;->z:I

    .line 152
    .line 153
    if-ltz v6, :cond_9

    .line 154
    .line 155
    iget v6, v11, Lc2/e;->y:I

    .line 156
    .line 157
    if-ltz v6, :cond_9

    .line 158
    .line 159
    iget v6, v11, Lc2/e;->j0:I

    .line 160
    .line 161
    if-eq v6, v10, :cond_7

    .line 162
    .line 163
    iget v6, v11, Lc2/e;->t:I

    .line 164
    .line 165
    if-nez v6, :cond_9

    .line 166
    .line 167
    iget v6, v11, Lc2/e;->Z:F

    .line 168
    .line 169
    cmpl-float v6, v6, v16

    .line 170
    .line 171
    if-nez v6, :cond_9

    .line 172
    .line 173
    :cond_7
    invoke-virtual {v11}, Lc2/e;->D()Z

    .line 174
    .line 175
    .line 176
    move-result v6

    .line 177
    if-nez v6, :cond_9

    .line 178
    .line 179
    iget-boolean v6, v11, Lc2/e;->H:Z

    .line 180
    .line 181
    if-nez v6, :cond_9

    .line 182
    .line 183
    if-eqz v8, :cond_9

    .line 184
    .line 185
    invoke-virtual {v11}, Lc2/e;->D()Z

    .line 186
    .line 187
    .line 188
    move-result v6

    .line 189
    if-nez v6, :cond_9

    .line 190
    .line 191
    invoke-static {v12, v0, v1, v11}, Ld2/h;->f(ILc2/e;Ld2/b$b;Lc2/e;)V

    .line 192
    .line 193
    .line 194
    goto :goto_4

    .line 195
    :cond_8
    :goto_3
    invoke-virtual {v11}, Lc2/e;->E()Z

    .line 196
    .line 197
    .line 198
    move-result v7

    .line 199
    if-eqz v7, :cond_a

    .line 200
    .line 201
    :cond_9
    :goto_4
    move/from16 v7, v17

    .line 202
    .line 203
    goto/16 :goto_0

    .line 204
    .line 205
    :cond_a
    if-ne v6, v14, :cond_b

    .line 206
    .line 207
    iget-object v7, v15, Lc2/d;->f:Lc2/d;

    .line 208
    .line 209
    if-nez v7, :cond_b

    .line 210
    .line 211
    invoke-virtual {v14}, Lc2/d;->e()I

    .line 212
    .line 213
    .line 214
    move-result v6

    .line 215
    add-int/2addr v6, v4

    .line 216
    invoke-virtual {v11}, Lc2/e;->p()I

    .line 217
    .line 218
    .line 219
    move-result v7

    .line 220
    add-int/2addr v7, v6

    .line 221
    invoke-virtual {v11, v6, v7}, Lc2/e;->Q(II)V

    .line 222
    .line 223
    .line 224
    invoke-static {v12, v11, v1}, Ld2/h;->g(ILc2/e;Ld2/b$b;)V

    .line 225
    .line 226
    .line 227
    goto :goto_4

    .line 228
    :cond_b
    if-ne v6, v15, :cond_c

    .line 229
    .line 230
    iget-object v6, v14, Lc2/d;->f:Lc2/d;

    .line 231
    .line 232
    if-nez v6, :cond_c

    .line 233
    .line 234
    invoke-virtual {v15}, Lc2/d;->e()I

    .line 235
    .line 236
    .line 237
    move-result v6

    .line 238
    sub-int v6, v4, v6

    .line 239
    .line 240
    invoke-virtual {v11}, Lc2/e;->p()I

    .line 241
    .line 242
    .line 243
    move-result v7

    .line 244
    sub-int v7, v6, v7

    .line 245
    .line 246
    invoke-virtual {v11, v7, v6}, Lc2/e;->Q(II)V

    .line 247
    .line 248
    .line 249
    invoke-static {v12, v11, v1}, Ld2/h;->g(ILc2/e;Ld2/b$b;)V

    .line 250
    .line 251
    .line 252
    goto :goto_4

    .line 253
    :cond_c
    if-eqz v8, :cond_9

    .line 254
    .line 255
    invoke-virtual {v11}, Lc2/e;->D()Z

    .line 256
    .line 257
    .line 258
    move-result v6

    .line 259
    if-nez v6, :cond_9

    .line 260
    .line 261
    invoke-static {v12, v11, v1}, Ld2/h;->e(ILc2/e;Ld2/b$b;)V

    .line 262
    .line 263
    .line 264
    goto :goto_4

    .line 265
    :cond_d
    move/from16 v17, v7

    .line 266
    .line 267
    const/16 v16, 0x0

    .line 268
    .line 269
    instance-of v2, v0, Lc2/h;

    .line 270
    .line 271
    if-eqz v2, :cond_e

    .line 272
    .line 273
    :goto_5
    return-void

    .line 274
    :cond_e
    iget-object v2, v3, Lc2/d;->a:Ljava/util/HashSet;

    .line 275
    .line 276
    if-eqz v2, :cond_1a

    .line 277
    .line 278
    iget-boolean v3, v3, Lc2/d;->c:Z

    .line 279
    .line 280
    if-eqz v3, :cond_1a

    .line 281
    .line 282
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    :cond_f
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 287
    .line 288
    .line 289
    move-result v3

    .line 290
    if-eqz v3, :cond_1a

    .line 291
    .line 292
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    check-cast v3, Lc2/d;

    .line 297
    .line 298
    iget-object v4, v3, Lc2/d;->d:Lc2/e;

    .line 299
    .line 300
    add-int/lit8 v6, p0, 0x1

    .line 301
    .line 302
    invoke-static {v4}, Ld2/h;->a(Lc2/e;)Z

    .line 303
    .line 304
    .line 305
    move-result v7

    .line 306
    invoke-virtual {v4}, Lc2/e;->E()Z

    .line 307
    .line 308
    .line 309
    move-result v8

    .line 310
    if-eqz v8, :cond_10

    .line 311
    .line 312
    if-eqz v7, :cond_10

    .line 313
    .line 314
    new-instance v8, Ld2/b$a;

    .line 315
    .line 316
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 317
    .line 318
    .line 319
    invoke-static {v4, v1, v8}, Lc2/f;->e0(Lc2/e;Ld2/b$b;Ld2/b$a;)V

    .line 320
    .line 321
    .line 322
    :cond_10
    iget-object v8, v4, Lc2/e;->L:Lc2/d;

    .line 323
    .line 324
    iget-object v9, v4, Lc2/e;->N:Lc2/d;

    .line 325
    .line 326
    if-ne v3, v8, :cond_11

    .line 327
    .line 328
    iget-object v11, v9, Lc2/d;->f:Lc2/d;

    .line 329
    .line 330
    if-eqz v11, :cond_11

    .line 331
    .line 332
    iget-boolean v11, v11, Lc2/d;->c:Z

    .line 333
    .line 334
    if-nez v11, :cond_12

    .line 335
    .line 336
    :cond_11
    if-ne v3, v9, :cond_13

    .line 337
    .line 338
    iget-object v11, v8, Lc2/d;->f:Lc2/d;

    .line 339
    .line 340
    if-eqz v11, :cond_13

    .line 341
    .line 342
    iget-boolean v11, v11, Lc2/d;->c:Z

    .line 343
    .line 344
    if-eqz v11, :cond_13

    .line 345
    .line 346
    :cond_12
    move/from16 v11, v17

    .line 347
    .line 348
    goto :goto_7

    .line 349
    :cond_13
    const/4 v11, 0x0

    .line 350
    :goto_7
    iget-object v12, v4, Lc2/e;->V:[Lc2/e$b;

    .line 351
    .line 352
    aget-object v12, v12, v17

    .line 353
    .line 354
    sget-object v13, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 355
    .line 356
    if-ne v12, v13, :cond_16

    .line 357
    .line 358
    if-eqz v7, :cond_14

    .line 359
    .line 360
    goto :goto_8

    .line 361
    :cond_14
    if-ne v12, v13, :cond_f

    .line 362
    .line 363
    iget v3, v4, Lc2/e;->z:I

    .line 364
    .line 365
    if-ltz v3, :cond_f

    .line 366
    .line 367
    iget v3, v4, Lc2/e;->y:I

    .line 368
    .line 369
    if-ltz v3, :cond_f

    .line 370
    .line 371
    iget v3, v4, Lc2/e;->j0:I

    .line 372
    .line 373
    if-eq v3, v10, :cond_15

    .line 374
    .line 375
    iget v3, v4, Lc2/e;->t:I

    .line 376
    .line 377
    if-nez v3, :cond_f

    .line 378
    .line 379
    iget v3, v4, Lc2/e;->Z:F

    .line 380
    .line 381
    cmpl-float v3, v3, v16

    .line 382
    .line 383
    if-nez v3, :cond_f

    .line 384
    .line 385
    :cond_15
    invoke-virtual {v4}, Lc2/e;->D()Z

    .line 386
    .line 387
    .line 388
    move-result v3

    .line 389
    if-nez v3, :cond_f

    .line 390
    .line 391
    iget-boolean v3, v4, Lc2/e;->H:Z

    .line 392
    .line 393
    if-nez v3, :cond_f

    .line 394
    .line 395
    if-eqz v11, :cond_f

    .line 396
    .line 397
    invoke-virtual {v4}, Lc2/e;->D()Z

    .line 398
    .line 399
    .line 400
    move-result v3

    .line 401
    if-nez v3, :cond_f

    .line 402
    .line 403
    invoke-static {v6, v0, v1, v4}, Ld2/h;->f(ILc2/e;Ld2/b$b;Lc2/e;)V

    .line 404
    .line 405
    .line 406
    goto :goto_6

    .line 407
    :cond_16
    :goto_8
    invoke-virtual {v4}, Lc2/e;->E()Z

    .line 408
    .line 409
    .line 410
    move-result v7

    .line 411
    if-eqz v7, :cond_17

    .line 412
    .line 413
    goto :goto_6

    .line 414
    :cond_17
    if-ne v3, v8, :cond_18

    .line 415
    .line 416
    iget-object v7, v9, Lc2/d;->f:Lc2/d;

    .line 417
    .line 418
    if-nez v7, :cond_18

    .line 419
    .line 420
    invoke-virtual {v8}, Lc2/d;->e()I

    .line 421
    .line 422
    .line 423
    move-result v3

    .line 424
    add-int/2addr v3, v5

    .line 425
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 426
    .line 427
    .line 428
    move-result v7

    .line 429
    add-int/2addr v7, v3

    .line 430
    invoke-virtual {v4, v3, v7}, Lc2/e;->Q(II)V

    .line 431
    .line 432
    .line 433
    invoke-static {v6, v4, v1}, Ld2/h;->g(ILc2/e;Ld2/b$b;)V

    .line 434
    .line 435
    .line 436
    goto/16 :goto_6

    .line 437
    .line 438
    :cond_18
    if-ne v3, v9, :cond_19

    .line 439
    .line 440
    iget-object v3, v8, Lc2/d;->f:Lc2/d;

    .line 441
    .line 442
    if-nez v3, :cond_19

    .line 443
    .line 444
    invoke-virtual {v9}, Lc2/d;->e()I

    .line 445
    .line 446
    .line 447
    move-result v3

    .line 448
    sub-int v3, v5, v3

    .line 449
    .line 450
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 451
    .line 452
    .line 453
    move-result v7

    .line 454
    sub-int v7, v3, v7

    .line 455
    .line 456
    invoke-virtual {v4, v7, v3}, Lc2/e;->Q(II)V

    .line 457
    .line 458
    .line 459
    invoke-static {v6, v4, v1}, Ld2/h;->g(ILc2/e;Ld2/b$b;)V

    .line 460
    .line 461
    .line 462
    goto/16 :goto_6

    .line 463
    .line 464
    :cond_19
    if-eqz v11, :cond_f

    .line 465
    .line 466
    invoke-virtual {v4}, Lc2/e;->D()Z

    .line 467
    .line 468
    .line 469
    move-result v3

    .line 470
    if-nez v3, :cond_f

    .line 471
    .line 472
    invoke-static {v6, v4, v1}, Ld2/h;->e(ILc2/e;Ld2/b$b;)V

    .line 473
    .line 474
    .line 475
    goto/16 :goto_6

    .line 476
    .line 477
    :cond_1a
    sget-object v2, Lc2/d$a;->BASELINE:Lc2/d$a;

    .line 478
    .line 479
    invoke-virtual {v0, v2}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 480
    .line 481
    .line 482
    move-result-object v2

    .line 483
    iget-object v3, v2, Lc2/d;->a:Ljava/util/HashSet;

    .line 484
    .line 485
    if-eqz v3, :cond_20

    .line 486
    .line 487
    iget-boolean v3, v2, Lc2/d;->c:Z

    .line 488
    .line 489
    if-eqz v3, :cond_20

    .line 490
    .line 491
    invoke-virtual {v2}, Lc2/d;->d()I

    .line 492
    .line 493
    .line 494
    move-result v3

    .line 495
    iget-object v2, v2, Lc2/d;->a:Ljava/util/HashSet;

    .line 496
    .line 497
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 498
    .line 499
    .line 500
    move-result-object v2

    .line 501
    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 502
    .line 503
    .line 504
    move-result v4

    .line 505
    if-eqz v4, :cond_20

    .line 506
    .line 507
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v4

    .line 511
    check-cast v4, Lc2/d;

    .line 512
    .line 513
    iget-object v5, v4, Lc2/d;->d:Lc2/e;

    .line 514
    .line 515
    add-int/lit8 v7, p0, 0x1

    .line 516
    .line 517
    invoke-static {v5}, Ld2/h;->a(Lc2/e;)Z

    .line 518
    .line 519
    .line 520
    move-result v6

    .line 521
    invoke-virtual {v5}, Lc2/e;->E()Z

    .line 522
    .line 523
    .line 524
    move-result v8

    .line 525
    if-eqz v8, :cond_1b

    .line 526
    .line 527
    if-eqz v6, :cond_1b

    .line 528
    .line 529
    new-instance v8, Ld2/b$a;

    .line 530
    .line 531
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 532
    .line 533
    .line 534
    invoke-static {v5, v1, v8}, Lc2/f;->e0(Lc2/e;Ld2/b$b;Ld2/b$a;)V

    .line 535
    .line 536
    .line 537
    :cond_1b
    iget-object v8, v5, Lc2/e;->V:[Lc2/e$b;

    .line 538
    .line 539
    aget-object v8, v8, v17

    .line 540
    .line 541
    sget-object v9, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 542
    .line 543
    if-ne v8, v9, :cond_1d

    .line 544
    .line 545
    if-eqz v6, :cond_1c

    .line 546
    .line 547
    goto :goto_a

    .line 548
    :cond_1c
    move/from16 v4, v17

    .line 549
    .line 550
    goto :goto_c

    .line 551
    :cond_1d
    :goto_a
    invoke-virtual {v5}, Lc2/e;->E()Z

    .line 552
    .line 553
    .line 554
    move-result v6

    .line 555
    if-eqz v6, :cond_1e

    .line 556
    .line 557
    goto :goto_9

    .line 558
    :cond_1e
    iget-object v6, v5, Lc2/e;->O:Lc2/d;

    .line 559
    .line 560
    if-ne v4, v6, :cond_1c

    .line 561
    .line 562
    invoke-virtual {v4}, Lc2/d;->e()I

    .line 563
    .line 564
    .line 565
    move-result v4

    .line 566
    add-int/2addr v4, v3

    .line 567
    iget-boolean v8, v5, Lc2/e;->F:Z

    .line 568
    .line 569
    if-nez v8, :cond_1f

    .line 570
    .line 571
    move/from16 v4, v17

    .line 572
    .line 573
    goto :goto_b

    .line 574
    :cond_1f
    iget v8, v5, Lc2/e;->d0:I

    .line 575
    .line 576
    sub-int v8, v4, v8

    .line 577
    .line 578
    iget v9, v5, Lc2/e;->Y:I

    .line 579
    .line 580
    add-int/2addr v9, v8

    .line 581
    iput v8, v5, Lc2/e;->c0:I

    .line 582
    .line 583
    iget-object v10, v5, Lc2/e;->L:Lc2/d;

    .line 584
    .line 585
    invoke-virtual {v10, v8}, Lc2/d;->l(I)V

    .line 586
    .line 587
    .line 588
    iget-object v8, v5, Lc2/e;->N:Lc2/d;

    .line 589
    .line 590
    invoke-virtual {v8, v9}, Lc2/d;->l(I)V

    .line 591
    .line 592
    .line 593
    invoke-virtual {v6, v4}, Lc2/d;->l(I)V

    .line 594
    .line 595
    .line 596
    move/from16 v4, v17

    .line 597
    .line 598
    iput-boolean v4, v5, Lc2/e;->m:Z

    .line 599
    .line 600
    :goto_b
    invoke-static {v7, v5, v1}, Ld2/h;->g(ILc2/e;Ld2/b$b;)V

    .line 601
    .line 602
    .line 603
    :goto_c
    move/from16 v17, v4

    .line 604
    .line 605
    goto :goto_9

    .line 606
    :cond_20
    move/from16 v4, v17

    .line 607
    .line 608
    iput-boolean v4, v0, Lc2/e;->o:Z

    .line 609
    .line 610
    return-void
.end method
