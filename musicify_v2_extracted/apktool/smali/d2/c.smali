.class public final Ld2/c;
.super Ld2/p;
.source "MusicApp"


# instance fields
.field public final k:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ld2/p;",
            ">;"
        }
    .end annotation
.end field

.field public l:I


# direct methods
.method public constructor <init>(Lc2/e;I)V
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Ld2/p;-><init>(Lc2/e;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Ld2/c;->k:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput p2, p0, Ld2/p;->f:I

    .line 12
    .line 13
    iget-object p1, p0, Ld2/p;->b:Lc2/e;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lc2/e;->r(I)Lc2/e;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    :goto_0
    move-object v3, p2

    .line 20
    move-object p2, p1

    .line 21
    move-object p1, v3

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    iget p2, p0, Ld2/p;->f:I

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lc2/e;->r(I)Lc2/e;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iput-object p2, p0, Ld2/p;->b:Lc2/e;

    .line 32
    .line 33
    iget p1, p0, Ld2/p;->f:I

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    const/4 v1, 0x1

    .line 37
    if-nez p1, :cond_1

    .line 38
    .line 39
    iget-object p1, p2, Lc2/e;->d:Ld2/l;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    if-ne p1, v1, :cond_2

    .line 43
    .line 44
    iget-object p1, p2, Lc2/e;->e:Ld2/n;

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    move-object p1, v0

    .line 48
    :goto_1
    iget-object v2, p0, Ld2/c;->k:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    iget p1, p0, Ld2/p;->f:I

    .line 54
    .line 55
    invoke-virtual {p2, p1}, Lc2/e;->q(I)Lc2/e;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    :goto_2
    if-eqz p1, :cond_5

    .line 60
    .line 61
    iget p2, p0, Ld2/p;->f:I

    .line 62
    .line 63
    if-nez p2, :cond_3

    .line 64
    .line 65
    iget-object p2, p1, Lc2/e;->d:Ld2/l;

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    if-ne p2, v1, :cond_4

    .line 69
    .line 70
    iget-object p2, p1, Lc2/e;->e:Ld2/n;

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_4
    move-object p2, v0

    .line 74
    :goto_3
    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    iget p2, p0, Ld2/p;->f:I

    .line 78
    .line 79
    invoke-virtual {p1, p2}, Lc2/e;->q(I)Lc2/e;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    goto :goto_2

    .line 84
    :cond_5
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    :cond_6
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    if-eqz p2, :cond_8

    .line 93
    .line 94
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    check-cast p2, Ld2/p;

    .line 99
    .line 100
    iget v0, p0, Ld2/p;->f:I

    .line 101
    .line 102
    if-nez v0, :cond_7

    .line 103
    .line 104
    iget-object p2, p2, Ld2/p;->b:Lc2/e;

    .line 105
    .line 106
    iput-object p0, p2, Lc2/e;->b:Ld2/c;

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_7
    if-ne v0, v1, :cond_6

    .line 110
    .line 111
    iget-object p2, p2, Ld2/p;->b:Lc2/e;

    .line 112
    .line 113
    iput-object p0, p2, Lc2/e;->c:Ld2/c;

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_8
    iget p1, p0, Ld2/p;->f:I

    .line 117
    .line 118
    if-nez p1, :cond_9

    .line 119
    .line 120
    iget-object p1, p0, Ld2/p;->b:Lc2/e;

    .line 121
    .line 122
    iget-object p1, p1, Lc2/e;->W:Lc2/e;

    .line 123
    .line 124
    check-cast p1, Lc2/f;

    .line 125
    .line 126
    iget-boolean p1, p1, Lc2/f;->A0:Z

    .line 127
    .line 128
    if-eqz p1, :cond_9

    .line 129
    .line 130
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-le p1, v1, :cond_9

    .line 135
    .line 136
    invoke-static {v1, v2}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, Ld2/p;

    .line 141
    .line 142
    iget-object p1, p1, Ld2/p;->b:Lc2/e;

    .line 143
    .line 144
    iput-object p1, p0, Ld2/p;->b:Lc2/e;

    .line 145
    .line 146
    :cond_9
    iget p1, p0, Ld2/p;->f:I

    .line 147
    .line 148
    if-nez p1, :cond_a

    .line 149
    .line 150
    iget-object p1, p0, Ld2/p;->b:Lc2/e;

    .line 151
    .line 152
    iget p1, p1, Lc2/e;->m0:I

    .line 153
    .line 154
    goto :goto_5

    .line 155
    :cond_a
    iget-object p1, p0, Ld2/p;->b:Lc2/e;

    .line 156
    .line 157
    iget p1, p1, Lc2/e;->n0:I

    .line 158
    .line 159
    :goto_5
    iput p1, p0, Ld2/c;->l:I

    .line 160
    .line 161
    return-void
.end method


# virtual methods
.method public final a(Ld2/d;)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Ld2/p;->h:Ld2/f;

    .line 4
    .line 5
    iget-boolean v2, v1, Ld2/f;->j:Z

    .line 6
    .line 7
    if-eqz v2, :cond_56

    .line 8
    .line 9
    iget-object v2, v0, Ld2/p;->i:Ld2/f;

    .line 10
    .line 11
    iget-boolean v3, v2, Ld2/f;->j:Z

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    goto/16 :goto_33

    .line 16
    .line 17
    :cond_0
    iget-object v3, v0, Ld2/p;->b:Lc2/e;

    .line 18
    .line 19
    iget-object v3, v3, Lc2/e;->W:Lc2/e;

    .line 20
    .line 21
    instance-of v4, v3, Lc2/f;

    .line 22
    .line 23
    if-eqz v4, :cond_1

    .line 24
    .line 25
    check-cast v3, Lc2/f;

    .line 26
    .line 27
    iget-boolean v3, v3, Lc2/f;->A0:Z

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v3, 0x0

    .line 31
    :goto_0
    iget v4, v2, Ld2/f;->g:I

    .line 32
    .line 33
    iget v6, v1, Ld2/f;->g:I

    .line 34
    .line 35
    sub-int/2addr v4, v6

    .line 36
    iget-object v6, v0, Ld2/c;->k:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    const/4 v8, 0x0

    .line 43
    :goto_1
    const/4 v9, -0x1

    .line 44
    const/16 v10, 0x8

    .line 45
    .line 46
    if-ge v8, v7, :cond_2

    .line 47
    .line 48
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v11

    .line 52
    check-cast v11, Ld2/p;

    .line 53
    .line 54
    iget-object v11, v11, Ld2/p;->b:Lc2/e;

    .line 55
    .line 56
    iget v11, v11, Lc2/e;->j0:I

    .line 57
    .line 58
    if-ne v11, v10, :cond_3

    .line 59
    .line 60
    add-int/lit8 v8, v8, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    move v8, v9

    .line 64
    :cond_3
    add-int/lit8 v11, v7, -0x1

    .line 65
    .line 66
    move v12, v11

    .line 67
    :goto_2
    if-ltz v12, :cond_5

    .line 68
    .line 69
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v13

    .line 73
    check-cast v13, Ld2/p;

    .line 74
    .line 75
    iget-object v13, v13, Ld2/p;->b:Lc2/e;

    .line 76
    .line 77
    iget v13, v13, Lc2/e;->j0:I

    .line 78
    .line 79
    if-ne v13, v10, :cond_4

    .line 80
    .line 81
    add-int/lit8 v12, v12, -0x1

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    move v9, v12

    .line 85
    :cond_5
    const/4 v12, 0x0

    .line 86
    :goto_3
    const/4 v15, 0x2

    .line 87
    if-ge v12, v15, :cond_14

    .line 88
    .line 89
    const/16 p1, 0x0

    .line 90
    .line 91
    const/4 v5, 0x0

    .line 92
    const/4 v14, 0x0

    .line 93
    const/16 v16, 0x0

    .line 94
    .line 95
    const/16 v17, 0x0

    .line 96
    .line 97
    const/16 v18, 0x0

    .line 98
    .line 99
    :goto_4
    if-ge v14, v7, :cond_11

    .line 100
    .line 101
    invoke-virtual {v6, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v19

    .line 105
    move-object/from16 v15, v19

    .line 106
    .line 107
    check-cast v15, Ld2/p;

    .line 108
    .line 109
    iget-object v13, v15, Ld2/p;->b:Lc2/e;

    .line 110
    .line 111
    move/from16 v21, v3

    .line 112
    .line 113
    iget v3, v13, Lc2/e;->j0:I

    .line 114
    .line 115
    if-ne v3, v10, :cond_6

    .line 116
    .line 117
    goto/16 :goto_a

    .line 118
    .line 119
    :cond_6
    add-int/lit8 v17, v17, 0x1

    .line 120
    .line 121
    if-lez v14, :cond_7

    .line 122
    .line 123
    if-lt v14, v8, :cond_7

    .line 124
    .line 125
    iget-object v3, v15, Ld2/p;->h:Ld2/f;

    .line 126
    .line 127
    iget v3, v3, Ld2/f;->f:I

    .line 128
    .line 129
    add-int/2addr v5, v3

    .line 130
    :cond_7
    iget-object v3, v15, Ld2/p;->e:Ld2/g;

    .line 131
    .line 132
    iget v10, v3, Ld2/f;->g:I

    .line 133
    .line 134
    move/from16 v22, v5

    .line 135
    .line 136
    iget-object v5, v15, Ld2/p;->d:Lc2/e$b;

    .line 137
    .line 138
    move/from16 v23, v10

    .line 139
    .line 140
    sget-object v10, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 141
    .line 142
    if-eq v5, v10, :cond_8

    .line 143
    .line 144
    const/4 v5, 0x1

    .line 145
    goto :goto_5

    .line 146
    :cond_8
    const/4 v5, 0x0

    .line 147
    :goto_5
    if-eqz v5, :cond_b

    .line 148
    .line 149
    iget v3, v0, Ld2/p;->f:I

    .line 150
    .line 151
    if-nez v3, :cond_9

    .line 152
    .line 153
    iget-object v10, v13, Lc2/e;->d:Ld2/l;

    .line 154
    .line 155
    iget-object v10, v10, Ld2/p;->e:Ld2/g;

    .line 156
    .line 157
    iget-boolean v10, v10, Ld2/f;->j:Z

    .line 158
    .line 159
    if-nez v10, :cond_9

    .line 160
    .line 161
    goto/16 :goto_33

    .line 162
    .line 163
    :cond_9
    const/4 v10, 0x1

    .line 164
    if-ne v3, v10, :cond_a

    .line 165
    .line 166
    iget-object v3, v13, Lc2/e;->e:Ld2/n;

    .line 167
    .line 168
    iget-object v3, v3, Ld2/p;->e:Ld2/g;

    .line 169
    .line 170
    iget-boolean v3, v3, Ld2/f;->j:Z

    .line 171
    .line 172
    if-nez v3, :cond_a

    .line 173
    .line 174
    goto/16 :goto_33

    .line 175
    .line 176
    :cond_a
    move/from16 v24, v5

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_b
    move/from16 v24, v5

    .line 180
    .line 181
    const/4 v10, 0x1

    .line 182
    iget v5, v15, Ld2/p;->a:I

    .line 183
    .line 184
    if-ne v5, v10, :cond_c

    .line 185
    .line 186
    if-nez v12, :cond_c

    .line 187
    .line 188
    iget v10, v3, Ld2/g;->m:I

    .line 189
    .line 190
    add-int/lit8 v16, v16, 0x1

    .line 191
    .line 192
    :goto_6
    const/16 v24, 0x1

    .line 193
    .line 194
    goto :goto_8

    .line 195
    :cond_c
    iget-boolean v3, v3, Ld2/f;->j:Z

    .line 196
    .line 197
    if-eqz v3, :cond_d

    .line 198
    .line 199
    move/from16 v10, v23

    .line 200
    .line 201
    goto :goto_6

    .line 202
    :cond_d
    :goto_7
    move/from16 v10, v23

    .line 203
    .line 204
    :goto_8
    if-nez v24, :cond_f

    .line 205
    .line 206
    add-int/lit8 v16, v16, 0x1

    .line 207
    .line 208
    iget-object v3, v13, Lc2/e;->o0:[F

    .line 209
    .line 210
    iget v5, v0, Ld2/p;->f:I

    .line 211
    .line 212
    aget v3, v3, v5

    .line 213
    .line 214
    cmpl-float v5, v3, p1

    .line 215
    .line 216
    if-ltz v5, :cond_e

    .line 217
    .line 218
    add-float v18, v18, v3

    .line 219
    .line 220
    :cond_e
    move/from16 v5, v22

    .line 221
    .line 222
    goto :goto_9

    .line 223
    :cond_f
    add-int v5, v22, v10

    .line 224
    .line 225
    :goto_9
    if-ge v14, v11, :cond_10

    .line 226
    .line 227
    if-ge v14, v9, :cond_10

    .line 228
    .line 229
    iget-object v3, v15, Ld2/p;->i:Ld2/f;

    .line 230
    .line 231
    iget v3, v3, Ld2/f;->f:I

    .line 232
    .line 233
    neg-int v3, v3

    .line 234
    add-int/2addr v5, v3

    .line 235
    :cond_10
    :goto_a
    add-int/lit8 v14, v14, 0x1

    .line 236
    .line 237
    move/from16 v3, v21

    .line 238
    .line 239
    const/16 v10, 0x8

    .line 240
    .line 241
    const/4 v15, 0x2

    .line 242
    goto/16 :goto_4

    .line 243
    .line 244
    :cond_11
    move/from16 v21, v3

    .line 245
    .line 246
    if-lt v5, v4, :cond_13

    .line 247
    .line 248
    if-nez v16, :cond_12

    .line 249
    .line 250
    goto :goto_b

    .line 251
    :cond_12
    add-int/lit8 v12, v12, 0x1

    .line 252
    .line 253
    move/from16 v3, v21

    .line 254
    .line 255
    const/16 v10, 0x8

    .line 256
    .line 257
    goto/16 :goto_3

    .line 258
    .line 259
    :cond_13
    :goto_b
    move/from16 v3, v16

    .line 260
    .line 261
    move/from16 v10, v17

    .line 262
    .line 263
    goto :goto_c

    .line 264
    :cond_14
    move/from16 v21, v3

    .line 265
    .line 266
    const/16 p1, 0x0

    .line 267
    .line 268
    move/from16 v18, p1

    .line 269
    .line 270
    const/4 v3, 0x0

    .line 271
    const/4 v5, 0x0

    .line 272
    const/4 v10, 0x0

    .line 273
    :goto_c
    iget v1, v1, Ld2/f;->g:I

    .line 274
    .line 275
    if-eqz v21, :cond_15

    .line 276
    .line 277
    iget v1, v2, Ld2/f;->g:I

    .line 278
    .line 279
    :cond_15
    const/high16 v2, 0x3f000000    # 0.5f

    .line 280
    .line 281
    if-le v5, v4, :cond_17

    .line 282
    .line 283
    const/high16 v12, 0x40000000    # 2.0f

    .line 284
    .line 285
    if-eqz v21, :cond_16

    .line 286
    .line 287
    sub-int v13, v5, v4

    .line 288
    .line 289
    int-to-float v13, v13

    .line 290
    div-float/2addr v13, v12

    .line 291
    add-float/2addr v13, v2

    .line 292
    float-to-int v12, v13

    .line 293
    add-int/2addr v1, v12

    .line 294
    goto :goto_d

    .line 295
    :cond_16
    sub-int v13, v5, v4

    .line 296
    .line 297
    int-to-float v13, v13

    .line 298
    div-float/2addr v13, v12

    .line 299
    add-float/2addr v13, v2

    .line 300
    float-to-int v12, v13

    .line 301
    sub-int/2addr v1, v12

    .line 302
    :cond_17
    :goto_d
    if-lez v3, :cond_26

    .line 303
    .line 304
    sub-int v12, v4, v5

    .line 305
    .line 306
    int-to-float v12, v12

    .line 307
    int-to-float v13, v3

    .line 308
    div-float v13, v12, v13

    .line 309
    .line 310
    add-float/2addr v13, v2

    .line 311
    float-to-int v13, v13

    .line 312
    const/4 v14, 0x0

    .line 313
    const/4 v15, 0x0

    .line 314
    :goto_e
    if-ge v14, v7, :cond_1f

    .line 315
    .line 316
    invoke-virtual {v6, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v16

    .line 320
    move/from16 v17, v2

    .line 321
    .line 322
    move-object/from16 v2, v16

    .line 323
    .line 324
    check-cast v2, Ld2/p;

    .line 325
    .line 326
    move/from16 v16, v1

    .line 327
    .line 328
    iget-object v1, v2, Ld2/p;->b:Lc2/e;

    .line 329
    .line 330
    move/from16 v22, v3

    .line 331
    .line 332
    iget v3, v1, Lc2/e;->j0:I

    .line 333
    .line 334
    move/from16 v23, v5

    .line 335
    .line 336
    const/16 v5, 0x8

    .line 337
    .line 338
    if-ne v3, v5, :cond_19

    .line 339
    .line 340
    :cond_18
    move/from16 v24, v12

    .line 341
    .line 342
    move/from16 v25, v13

    .line 343
    .line 344
    goto :goto_13

    .line 345
    :cond_19
    iget-object v3, v2, Ld2/p;->d:Lc2/e$b;

    .line 346
    .line 347
    sget-object v5, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 348
    .line 349
    if-ne v3, v5, :cond_18

    .line 350
    .line 351
    iget-object v3, v2, Ld2/p;->e:Ld2/g;

    .line 352
    .line 353
    iget-boolean v5, v3, Ld2/f;->j:Z

    .line 354
    .line 355
    if-nez v5, :cond_18

    .line 356
    .line 357
    cmpl-float v5, v18, p1

    .line 358
    .line 359
    if-lez v5, :cond_1a

    .line 360
    .line 361
    iget-object v5, v1, Lc2/e;->o0:[F

    .line 362
    .line 363
    move-object/from16 v24, v5

    .line 364
    .line 365
    iget v5, v0, Ld2/p;->f:I

    .line 366
    .line 367
    aget v5, v24, v5

    .line 368
    .line 369
    mul-float/2addr v5, v12

    .line 370
    div-float v5, v5, v18

    .line 371
    .line 372
    add-float v5, v5, v17

    .line 373
    .line 374
    float-to-int v5, v5

    .line 375
    :goto_f
    move/from16 v24, v12

    .line 376
    .line 377
    goto :goto_10

    .line 378
    :cond_1a
    move v5, v13

    .line 379
    goto :goto_f

    .line 380
    :goto_10
    iget v12, v0, Ld2/p;->f:I

    .line 381
    .line 382
    if-nez v12, :cond_1b

    .line 383
    .line 384
    iget v12, v1, Lc2/e;->w:I

    .line 385
    .line 386
    iget v1, v1, Lc2/e;->v:I

    .line 387
    .line 388
    goto :goto_11

    .line 389
    :cond_1b
    iget v12, v1, Lc2/e;->z:I

    .line 390
    .line 391
    iget v1, v1, Lc2/e;->y:I

    .line 392
    .line 393
    :goto_11
    iget v2, v2, Ld2/p;->a:I

    .line 394
    .line 395
    move/from16 v25, v13

    .line 396
    .line 397
    const/4 v13, 0x1

    .line 398
    if-ne v2, v13, :cond_1c

    .line 399
    .line 400
    iget v2, v3, Ld2/g;->m:I

    .line 401
    .line 402
    invoke-static {v5, v2}, Ljava/lang/Math;->min(II)I

    .line 403
    .line 404
    .line 405
    move-result v2

    .line 406
    goto :goto_12

    .line 407
    :cond_1c
    move v2, v5

    .line 408
    :goto_12
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    if-lez v12, :cond_1d

    .line 413
    .line 414
    invoke-static {v12, v1}, Ljava/lang/Math;->min(II)I

    .line 415
    .line 416
    .line 417
    move-result v1

    .line 418
    :cond_1d
    if-eq v1, v5, :cond_1e

    .line 419
    .line 420
    add-int/lit8 v15, v15, 0x1

    .line 421
    .line 422
    move v5, v1

    .line 423
    :cond_1e
    invoke-virtual {v3, v5}, Ld2/g;->d(I)V

    .line 424
    .line 425
    .line 426
    :goto_13
    add-int/lit8 v14, v14, 0x1

    .line 427
    .line 428
    move/from16 v1, v16

    .line 429
    .line 430
    move/from16 v2, v17

    .line 431
    .line 432
    move/from16 v3, v22

    .line 433
    .line 434
    move/from16 v5, v23

    .line 435
    .line 436
    move/from16 v12, v24

    .line 437
    .line 438
    move/from16 v13, v25

    .line 439
    .line 440
    goto :goto_e

    .line 441
    :cond_1f
    move/from16 v16, v1

    .line 442
    .line 443
    move/from16 v17, v2

    .line 444
    .line 445
    move/from16 v22, v3

    .line 446
    .line 447
    move/from16 v23, v5

    .line 448
    .line 449
    if-lez v15, :cond_23

    .line 450
    .line 451
    sub-int v3, v22, v15

    .line 452
    .line 453
    const/4 v1, 0x0

    .line 454
    const/4 v5, 0x0

    .line 455
    :goto_14
    if-ge v1, v7, :cond_24

    .line 456
    .line 457
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 458
    .line 459
    .line 460
    move-result-object v2

    .line 461
    check-cast v2, Ld2/p;

    .line 462
    .line 463
    iget-object v12, v2, Ld2/p;->b:Lc2/e;

    .line 464
    .line 465
    iget v12, v12, Lc2/e;->j0:I

    .line 466
    .line 467
    const/16 v13, 0x8

    .line 468
    .line 469
    if-ne v12, v13, :cond_20

    .line 470
    .line 471
    goto :goto_15

    .line 472
    :cond_20
    if-lez v1, :cond_21

    .line 473
    .line 474
    if-lt v1, v8, :cond_21

    .line 475
    .line 476
    iget-object v12, v2, Ld2/p;->h:Ld2/f;

    .line 477
    .line 478
    iget v12, v12, Ld2/f;->f:I

    .line 479
    .line 480
    add-int/2addr v5, v12

    .line 481
    :cond_21
    iget-object v12, v2, Ld2/p;->e:Ld2/g;

    .line 482
    .line 483
    iget v12, v12, Ld2/f;->g:I

    .line 484
    .line 485
    add-int/2addr v5, v12

    .line 486
    if-ge v1, v11, :cond_22

    .line 487
    .line 488
    if-ge v1, v9, :cond_22

    .line 489
    .line 490
    iget-object v2, v2, Ld2/p;->i:Ld2/f;

    .line 491
    .line 492
    iget v2, v2, Ld2/f;->f:I

    .line 493
    .line 494
    neg-int v2, v2

    .line 495
    add-int/2addr v5, v2

    .line 496
    :cond_22
    :goto_15
    add-int/lit8 v1, v1, 0x1

    .line 497
    .line 498
    goto :goto_14

    .line 499
    :cond_23
    move/from16 v3, v22

    .line 500
    .line 501
    move/from16 v5, v23

    .line 502
    .line 503
    :cond_24
    iget v1, v0, Ld2/c;->l:I

    .line 504
    .line 505
    const/4 v2, 0x2

    .line 506
    if-ne v1, v2, :cond_25

    .line 507
    .line 508
    if-nez v15, :cond_25

    .line 509
    .line 510
    const/4 v1, 0x0

    .line 511
    iput v1, v0, Ld2/c;->l:I

    .line 512
    .line 513
    goto :goto_16

    .line 514
    :cond_25
    const/4 v1, 0x0

    .line 515
    goto :goto_16

    .line 516
    :cond_26
    move/from16 v16, v1

    .line 517
    .line 518
    move/from16 v17, v2

    .line 519
    .line 520
    move/from16 v22, v3

    .line 521
    .line 522
    move/from16 v23, v5

    .line 523
    .line 524
    const/4 v1, 0x0

    .line 525
    const/4 v2, 0x2

    .line 526
    :goto_16
    if-le v5, v4, :cond_27

    .line 527
    .line 528
    iput v2, v0, Ld2/c;->l:I

    .line 529
    .line 530
    :cond_27
    if-lez v10, :cond_28

    .line 531
    .line 532
    if-nez v3, :cond_28

    .line 533
    .line 534
    if-ne v8, v9, :cond_28

    .line 535
    .line 536
    iput v2, v0, Ld2/c;->l:I

    .line 537
    .line 538
    :cond_28
    iget v2, v0, Ld2/c;->l:I

    .line 539
    .line 540
    const/4 v13, 0x1

    .line 541
    if-ne v2, v13, :cond_38

    .line 542
    .line 543
    if-le v10, v13, :cond_29

    .line 544
    .line 545
    sub-int/2addr v4, v5

    .line 546
    sub-int/2addr v10, v13

    .line 547
    div-int/2addr v4, v10

    .line 548
    goto :goto_17

    .line 549
    :cond_29
    if-ne v10, v13, :cond_2a

    .line 550
    .line 551
    sub-int/2addr v4, v5

    .line 552
    const/16 v20, 0x2

    .line 553
    .line 554
    div-int/lit8 v4, v4, 0x2

    .line 555
    .line 556
    goto :goto_17

    .line 557
    :cond_2a
    move v4, v1

    .line 558
    :goto_17
    if-lez v3, :cond_2b

    .line 559
    .line 560
    move v4, v1

    .line 561
    :cond_2b
    move v5, v1

    .line 562
    move/from16 v1, v16

    .line 563
    .line 564
    :goto_18
    if-ge v5, v7, :cond_56

    .line 565
    .line 566
    if-eqz v21, :cond_2c

    .line 567
    .line 568
    add-int/lit8 v0, v5, 0x1

    .line 569
    .line 570
    sub-int v0, v7, v0

    .line 571
    .line 572
    goto :goto_19

    .line 573
    :cond_2c
    move v0, v5

    .line 574
    :goto_19
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object v0

    .line 578
    check-cast v0, Ld2/p;

    .line 579
    .line 580
    iget-object v2, v0, Ld2/p;->b:Lc2/e;

    .line 581
    .line 582
    iget v2, v2, Lc2/e;->j0:I

    .line 583
    .line 584
    iget-object v3, v0, Ld2/p;->i:Ld2/f;

    .line 585
    .line 586
    iget-object v10, v0, Ld2/p;->h:Ld2/f;

    .line 587
    .line 588
    const/16 v13, 0x8

    .line 589
    .line 590
    if-ne v2, v13, :cond_2d

    .line 591
    .line 592
    invoke-virtual {v10, v1}, Ld2/f;->d(I)V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v3, v1}, Ld2/f;->d(I)V

    .line 596
    .line 597
    .line 598
    goto :goto_20

    .line 599
    :cond_2d
    if-lez v5, :cond_2f

    .line 600
    .line 601
    if-eqz v21, :cond_2e

    .line 602
    .line 603
    sub-int/2addr v1, v4

    .line 604
    goto :goto_1a

    .line 605
    :cond_2e
    add-int/2addr v1, v4

    .line 606
    :cond_2f
    :goto_1a
    if-lez v5, :cond_31

    .line 607
    .line 608
    if-lt v5, v8, :cond_31

    .line 609
    .line 610
    if-eqz v21, :cond_30

    .line 611
    .line 612
    iget v2, v10, Ld2/f;->f:I

    .line 613
    .line 614
    sub-int/2addr v1, v2

    .line 615
    goto :goto_1b

    .line 616
    :cond_30
    iget v2, v10, Ld2/f;->f:I

    .line 617
    .line 618
    add-int/2addr v1, v2

    .line 619
    :cond_31
    :goto_1b
    if-eqz v21, :cond_32

    .line 620
    .line 621
    invoke-virtual {v3, v1}, Ld2/f;->d(I)V

    .line 622
    .line 623
    .line 624
    goto :goto_1c

    .line 625
    :cond_32
    invoke-virtual {v10, v1}, Ld2/f;->d(I)V

    .line 626
    .line 627
    .line 628
    :goto_1c
    iget-object v2, v0, Ld2/p;->e:Ld2/g;

    .line 629
    .line 630
    iget v12, v2, Ld2/f;->g:I

    .line 631
    .line 632
    iget-object v13, v0, Ld2/p;->d:Lc2/e$b;

    .line 633
    .line 634
    sget-object v14, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 635
    .line 636
    if-ne v13, v14, :cond_33

    .line 637
    .line 638
    iget v13, v0, Ld2/p;->a:I

    .line 639
    .line 640
    const/4 v14, 0x1

    .line 641
    if-ne v13, v14, :cond_33

    .line 642
    .line 643
    iget v12, v2, Ld2/g;->m:I

    .line 644
    .line 645
    :cond_33
    if-eqz v21, :cond_34

    .line 646
    .line 647
    sub-int/2addr v1, v12

    .line 648
    goto :goto_1d

    .line 649
    :cond_34
    add-int/2addr v1, v12

    .line 650
    :goto_1d
    if-eqz v21, :cond_35

    .line 651
    .line 652
    invoke-virtual {v10, v1}, Ld2/f;->d(I)V

    .line 653
    .line 654
    .line 655
    :goto_1e
    const/4 v13, 0x1

    .line 656
    goto :goto_1f

    .line 657
    :cond_35
    invoke-virtual {v3, v1}, Ld2/f;->d(I)V

    .line 658
    .line 659
    .line 660
    goto :goto_1e

    .line 661
    :goto_1f
    iput-boolean v13, v0, Ld2/p;->g:Z

    .line 662
    .line 663
    if-ge v5, v11, :cond_37

    .line 664
    .line 665
    if-ge v5, v9, :cond_37

    .line 666
    .line 667
    if-eqz v21, :cond_36

    .line 668
    .line 669
    iget v0, v3, Ld2/f;->f:I

    .line 670
    .line 671
    neg-int v0, v0

    .line 672
    sub-int/2addr v1, v0

    .line 673
    goto :goto_20

    .line 674
    :cond_36
    iget v0, v3, Ld2/f;->f:I

    .line 675
    .line 676
    neg-int v0, v0

    .line 677
    add-int/2addr v1, v0

    .line 678
    :cond_37
    :goto_20
    add-int/lit8 v5, v5, 0x1

    .line 679
    .line 680
    goto :goto_18

    .line 681
    :cond_38
    if-nez v2, :cond_45

    .line 682
    .line 683
    sub-int/2addr v4, v5

    .line 684
    const/16 v19, 0x1

    .line 685
    .line 686
    add-int/lit8 v10, v10, 0x1

    .line 687
    .line 688
    div-int/2addr v4, v10

    .line 689
    if-lez v3, :cond_39

    .line 690
    .line 691
    move v4, v1

    .line 692
    :cond_39
    move v5, v1

    .line 693
    move/from16 v1, v16

    .line 694
    .line 695
    :goto_21
    if-ge v5, v7, :cond_56

    .line 696
    .line 697
    if-eqz v21, :cond_3a

    .line 698
    .line 699
    add-int/lit8 v0, v5, 0x1

    .line 700
    .line 701
    sub-int v0, v7, v0

    .line 702
    .line 703
    goto :goto_22

    .line 704
    :cond_3a
    move v0, v5

    .line 705
    :goto_22
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 706
    .line 707
    .line 708
    move-result-object v0

    .line 709
    check-cast v0, Ld2/p;

    .line 710
    .line 711
    iget-object v2, v0, Ld2/p;->b:Lc2/e;

    .line 712
    .line 713
    iget v2, v2, Lc2/e;->j0:I

    .line 714
    .line 715
    iget-object v3, v0, Ld2/p;->i:Ld2/f;

    .line 716
    .line 717
    iget-object v10, v0, Ld2/p;->h:Ld2/f;

    .line 718
    .line 719
    const/16 v13, 0x8

    .line 720
    .line 721
    if-ne v2, v13, :cond_3b

    .line 722
    .line 723
    invoke-virtual {v10, v1}, Ld2/f;->d(I)V

    .line 724
    .line 725
    .line 726
    invoke-virtual {v3, v1}, Ld2/f;->d(I)V

    .line 727
    .line 728
    .line 729
    goto :goto_28

    .line 730
    :cond_3b
    if-eqz v21, :cond_3c

    .line 731
    .line 732
    sub-int/2addr v1, v4

    .line 733
    goto :goto_23

    .line 734
    :cond_3c
    add-int/2addr v1, v4

    .line 735
    :goto_23
    if-lez v5, :cond_3e

    .line 736
    .line 737
    if-lt v5, v8, :cond_3e

    .line 738
    .line 739
    if-eqz v21, :cond_3d

    .line 740
    .line 741
    iget v2, v10, Ld2/f;->f:I

    .line 742
    .line 743
    sub-int/2addr v1, v2

    .line 744
    goto :goto_24

    .line 745
    :cond_3d
    iget v2, v10, Ld2/f;->f:I

    .line 746
    .line 747
    add-int/2addr v1, v2

    .line 748
    :cond_3e
    :goto_24
    if-eqz v21, :cond_3f

    .line 749
    .line 750
    invoke-virtual {v3, v1}, Ld2/f;->d(I)V

    .line 751
    .line 752
    .line 753
    goto :goto_25

    .line 754
    :cond_3f
    invoke-virtual {v10, v1}, Ld2/f;->d(I)V

    .line 755
    .line 756
    .line 757
    :goto_25
    iget-object v2, v0, Ld2/p;->e:Ld2/g;

    .line 758
    .line 759
    iget v12, v2, Ld2/f;->g:I

    .line 760
    .line 761
    iget-object v13, v0, Ld2/p;->d:Lc2/e$b;

    .line 762
    .line 763
    sget-object v14, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 764
    .line 765
    if-ne v13, v14, :cond_40

    .line 766
    .line 767
    iget v0, v0, Ld2/p;->a:I

    .line 768
    .line 769
    const/4 v13, 0x1

    .line 770
    if-ne v0, v13, :cond_40

    .line 771
    .line 772
    iget v0, v2, Ld2/g;->m:I

    .line 773
    .line 774
    invoke-static {v12, v0}, Ljava/lang/Math;->min(II)I

    .line 775
    .line 776
    .line 777
    move-result v12

    .line 778
    :cond_40
    if-eqz v21, :cond_41

    .line 779
    .line 780
    sub-int/2addr v1, v12

    .line 781
    goto :goto_26

    .line 782
    :cond_41
    add-int/2addr v1, v12

    .line 783
    :goto_26
    if-eqz v21, :cond_42

    .line 784
    .line 785
    invoke-virtual {v10, v1}, Ld2/f;->d(I)V

    .line 786
    .line 787
    .line 788
    goto :goto_27

    .line 789
    :cond_42
    invoke-virtual {v3, v1}, Ld2/f;->d(I)V

    .line 790
    .line 791
    .line 792
    :goto_27
    if-ge v5, v11, :cond_44

    .line 793
    .line 794
    if-ge v5, v9, :cond_44

    .line 795
    .line 796
    if-eqz v21, :cond_43

    .line 797
    .line 798
    iget v0, v3, Ld2/f;->f:I

    .line 799
    .line 800
    neg-int v0, v0

    .line 801
    sub-int/2addr v1, v0

    .line 802
    goto :goto_28

    .line 803
    :cond_43
    iget v0, v3, Ld2/f;->f:I

    .line 804
    .line 805
    neg-int v0, v0

    .line 806
    add-int/2addr v1, v0

    .line 807
    :cond_44
    :goto_28
    add-int/lit8 v5, v5, 0x1

    .line 808
    .line 809
    goto :goto_21

    .line 810
    :cond_45
    const/4 v10, 0x2

    .line 811
    if-ne v2, v10, :cond_56

    .line 812
    .line 813
    iget v2, v0, Ld2/p;->f:I

    .line 814
    .line 815
    if-nez v2, :cond_46

    .line 816
    .line 817
    iget-object v0, v0, Ld2/p;->b:Lc2/e;

    .line 818
    .line 819
    iget v0, v0, Lc2/e;->g0:F

    .line 820
    .line 821
    goto :goto_29

    .line 822
    :cond_46
    iget-object v0, v0, Ld2/p;->b:Lc2/e;

    .line 823
    .line 824
    iget v0, v0, Lc2/e;->h0:F

    .line 825
    .line 826
    :goto_29
    if-eqz v21, :cond_47

    .line 827
    .line 828
    const/high16 v2, 0x3f800000    # 1.0f

    .line 829
    .line 830
    sub-float v0, v2, v0

    .line 831
    .line 832
    :cond_47
    sub-int/2addr v4, v5

    .line 833
    int-to-float v2, v4

    .line 834
    mul-float/2addr v2, v0

    .line 835
    add-float v2, v2, v17

    .line 836
    .line 837
    float-to-int v0, v2

    .line 838
    if-ltz v0, :cond_48

    .line 839
    .line 840
    if-lez v3, :cond_49

    .line 841
    .line 842
    :cond_48
    move v0, v1

    .line 843
    :cond_49
    if-eqz v21, :cond_4a

    .line 844
    .line 845
    sub-int v0, v16, v0

    .line 846
    .line 847
    goto :goto_2a

    .line 848
    :cond_4a
    add-int v0, v16, v0

    .line 849
    .line 850
    :goto_2a
    move v5, v1

    .line 851
    :goto_2b
    if-ge v5, v7, :cond_56

    .line 852
    .line 853
    if-eqz v21, :cond_4b

    .line 854
    .line 855
    add-int/lit8 v1, v5, 0x1

    .line 856
    .line 857
    sub-int v1, v7, v1

    .line 858
    .line 859
    goto :goto_2c

    .line 860
    :cond_4b
    move v1, v5

    .line 861
    :goto_2c
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 862
    .line 863
    .line 864
    move-result-object v1

    .line 865
    check-cast v1, Ld2/p;

    .line 866
    .line 867
    iget-object v2, v1, Ld2/p;->b:Lc2/e;

    .line 868
    .line 869
    iget v2, v2, Lc2/e;->j0:I

    .line 870
    .line 871
    iget-object v3, v1, Ld2/p;->i:Ld2/f;

    .line 872
    .line 873
    iget-object v4, v1, Ld2/p;->h:Ld2/f;

    .line 874
    .line 875
    const/16 v13, 0x8

    .line 876
    .line 877
    if-ne v2, v13, :cond_4c

    .line 878
    .line 879
    invoke-virtual {v4, v0}, Ld2/f;->d(I)V

    .line 880
    .line 881
    .line 882
    invoke-virtual {v3, v0}, Ld2/f;->d(I)V

    .line 883
    .line 884
    .line 885
    const/4 v14, 0x1

    .line 886
    goto :goto_32

    .line 887
    :cond_4c
    if-lez v5, :cond_4e

    .line 888
    .line 889
    if-lt v5, v8, :cond_4e

    .line 890
    .line 891
    if-eqz v21, :cond_4d

    .line 892
    .line 893
    iget v2, v4, Ld2/f;->f:I

    .line 894
    .line 895
    sub-int/2addr v0, v2

    .line 896
    goto :goto_2d

    .line 897
    :cond_4d
    iget v2, v4, Ld2/f;->f:I

    .line 898
    .line 899
    add-int/2addr v0, v2

    .line 900
    :cond_4e
    :goto_2d
    if-eqz v21, :cond_4f

    .line 901
    .line 902
    invoke-virtual {v3, v0}, Ld2/f;->d(I)V

    .line 903
    .line 904
    .line 905
    goto :goto_2e

    .line 906
    :cond_4f
    invoke-virtual {v4, v0}, Ld2/f;->d(I)V

    .line 907
    .line 908
    .line 909
    :goto_2e
    iget-object v2, v1, Ld2/p;->e:Ld2/g;

    .line 910
    .line 911
    iget v10, v2, Ld2/f;->g:I

    .line 912
    .line 913
    iget-object v12, v1, Ld2/p;->d:Lc2/e$b;

    .line 914
    .line 915
    sget-object v14, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 916
    .line 917
    if-ne v12, v14, :cond_50

    .line 918
    .line 919
    iget v1, v1, Ld2/p;->a:I

    .line 920
    .line 921
    const/4 v14, 0x1

    .line 922
    if-ne v1, v14, :cond_51

    .line 923
    .line 924
    iget v10, v2, Ld2/g;->m:I

    .line 925
    .line 926
    goto :goto_2f

    .line 927
    :cond_50
    const/4 v14, 0x1

    .line 928
    :cond_51
    :goto_2f
    if-eqz v21, :cond_52

    .line 929
    .line 930
    sub-int/2addr v0, v10

    .line 931
    goto :goto_30

    .line 932
    :cond_52
    add-int/2addr v0, v10

    .line 933
    :goto_30
    if-eqz v21, :cond_53

    .line 934
    .line 935
    invoke-virtual {v4, v0}, Ld2/f;->d(I)V

    .line 936
    .line 937
    .line 938
    goto :goto_31

    .line 939
    :cond_53
    invoke-virtual {v3, v0}, Ld2/f;->d(I)V

    .line 940
    .line 941
    .line 942
    :goto_31
    if-ge v5, v11, :cond_55

    .line 943
    .line 944
    if-ge v5, v9, :cond_55

    .line 945
    .line 946
    if-eqz v21, :cond_54

    .line 947
    .line 948
    iget v1, v3, Ld2/f;->f:I

    .line 949
    .line 950
    neg-int v1, v1

    .line 951
    sub-int/2addr v0, v1

    .line 952
    goto :goto_32

    .line 953
    :cond_54
    iget v1, v3, Ld2/f;->f:I

    .line 954
    .line 955
    neg-int v1, v1

    .line 956
    add-int/2addr v0, v1

    .line 957
    :cond_55
    :goto_32
    add-int/lit8 v5, v5, 0x1

    .line 958
    .line 959
    goto :goto_2b

    .line 960
    :cond_56
    :goto_33
    return-void
.end method

.method public final d()V
    .locals 7

    .line 1
    iget-object v0, p0, Ld2/c;->k:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ld2/p;

    .line 18
    .line 19
    invoke-virtual {v2}, Ld2/p;->d()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x1

    .line 28
    if-ge v1, v2, :cond_1

    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    const/4 v3, 0x0

    .line 32
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    check-cast v4, Ld2/p;

    .line 37
    .line 38
    iget-object v4, v4, Ld2/p;->b:Lc2/e;

    .line 39
    .line 40
    sub-int/2addr v1, v2

    .line 41
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ld2/p;

    .line 46
    .line 47
    iget-object v0, v0, Ld2/p;->b:Lc2/e;

    .line 48
    .line 49
    iget v1, p0, Ld2/p;->f:I

    .line 50
    .line 51
    iget-object v5, p0, Ld2/p;->i:Ld2/f;

    .line 52
    .line 53
    iget-object v6, p0, Ld2/p;->h:Ld2/f;

    .line 54
    .line 55
    if-nez v1, :cond_5

    .line 56
    .line 57
    iget-object v1, v4, Lc2/e;->K:Lc2/d;

    .line 58
    .line 59
    iget-object v0, v0, Lc2/e;->M:Lc2/d;

    .line 60
    .line 61
    invoke-static {v1, v3}, Ld2/p;->i(Lc2/d;I)Ld2/f;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v1}, Lc2/d;->e()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-virtual {p0}, Ld2/c;->m()Lc2/e;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    if-eqz v4, :cond_2

    .line 74
    .line 75
    iget-object v1, v4, Lc2/e;->K:Lc2/d;

    .line 76
    .line 77
    invoke-virtual {v1}, Lc2/d;->e()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    :cond_2
    if-eqz v2, :cond_3

    .line 82
    .line 83
    invoke-static {v6, v2, v1}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 84
    .line 85
    .line 86
    :cond_3
    invoke-static {v0, v3}, Ld2/p;->i(Lc2/d;I)Ld2/f;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v0}, Lc2/d;->e()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-virtual {p0}, Ld2/c;->n()Lc2/e;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    if-eqz v2, :cond_4

    .line 99
    .line 100
    iget-object v0, v2, Lc2/e;->M:Lc2/d;

    .line 101
    .line 102
    invoke-virtual {v0}, Lc2/d;->e()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    :cond_4
    if-eqz v1, :cond_9

    .line 107
    .line 108
    neg-int v0, v0

    .line 109
    invoke-static {v5, v1, v0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_5
    iget-object v1, v4, Lc2/e;->L:Lc2/d;

    .line 114
    .line 115
    iget-object v0, v0, Lc2/e;->N:Lc2/d;

    .line 116
    .line 117
    invoke-static {v1, v2}, Ld2/p;->i(Lc2/d;I)Ld2/f;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v1}, Lc2/d;->e()I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    invoke-virtual {p0}, Ld2/c;->m()Lc2/e;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    if-eqz v4, :cond_6

    .line 130
    .line 131
    iget-object v1, v4, Lc2/e;->L:Lc2/d;

    .line 132
    .line 133
    invoke-virtual {v1}, Lc2/d;->e()I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    :cond_6
    if-eqz v3, :cond_7

    .line 138
    .line 139
    invoke-static {v6, v3, v1}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 140
    .line 141
    .line 142
    :cond_7
    invoke-static {v0, v2}, Ld2/p;->i(Lc2/d;I)Ld2/f;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {v0}, Lc2/d;->e()I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    invoke-virtual {p0}, Ld2/c;->n()Lc2/e;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    if-eqz v2, :cond_8

    .line 155
    .line 156
    iget-object v0, v2, Lc2/e;->N:Lc2/d;

    .line 157
    .line 158
    invoke-virtual {v0}, Lc2/d;->e()I

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    :cond_8
    if-eqz v1, :cond_9

    .line 163
    .line 164
    neg-int v0, v0

    .line 165
    invoke-static {v5, v1, v0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 166
    .line 167
    .line 168
    :cond_9
    :goto_1
    iput-object p0, v6, Ld2/f;->a:Ld2/p;

    .line 169
    .line 170
    iput-object p0, v5, Ld2/f;->a:Ld2/p;

    .line 171
    .line 172
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Ld2/c;->k:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-ge v0, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Ld2/p;

    .line 15
    .line 16
    invoke-virtual {v1}, Ld2/p;->e()V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Ld2/p;->c:Ld2/m;

    .line 3
    .line 4
    iget-object p0, p0, Ld2/c;->k:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ld2/p;

    .line 21
    .line 22
    invoke-virtual {v0}, Ld2/p;->f()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public final j()J
    .locals 7

    .line 1
    iget-object p0, p0, Ld2/c;->k:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    check-cast v4, Ld2/p;

    .line 17
    .line 18
    iget-object v5, v4, Ld2/p;->h:Ld2/f;

    .line 19
    .line 20
    iget v5, v5, Ld2/f;->f:I

    .line 21
    .line 22
    int-to-long v5, v5

    .line 23
    add-long/2addr v1, v5

    .line 24
    invoke-virtual {v4}, Ld2/p;->j()J

    .line 25
    .line 26
    .line 27
    move-result-wide v5

    .line 28
    add-long/2addr v5, v1

    .line 29
    iget-object v1, v4, Ld2/p;->i:Ld2/f;

    .line 30
    .line 31
    iget v1, v1, Ld2/f;->f:I

    .line 32
    .line 33
    int-to-long v1, v1

    .line 34
    add-long/2addr v1, v5

    .line 35
    add-int/lit8 v3, v3, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-wide v1
.end method

.method public final k()Z
    .locals 4

    .line 1
    iget-object p0, p0, Ld2/c;->k:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    check-cast v3, Ld2/p;

    .line 16
    .line 17
    invoke-virtual {v3}, Ld2/p;->k()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    return v1

    .line 24
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p0, 0x1

    .line 28
    return p0
.end method

.method public final m()Lc2/e;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Ld2/c;->k:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-ge v0, v2, :cond_1

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Ld2/p;

    .line 15
    .line 16
    iget-object v1, v1, Ld2/p;->b:Lc2/e;

    .line 17
    .line 18
    iget v2, v1, Lc2/e;->j0:I

    .line 19
    .line 20
    const/16 v3, 0x8

    .line 21
    .line 22
    if-eq v2, v3, :cond_0

    .line 23
    .line 24
    return-object v1

    .line 25
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method

.method public final n()Lc2/e;
    .locals 4

    .line 1
    iget-object p0, p0, Ld2/c;->k:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    :goto_0
    if-ltz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ld2/p;

    .line 16
    .line 17
    iget-object v1, v1, Ld2/p;->b:Lc2/e;

    .line 18
    .line 19
    iget v2, v1, Lc2/e;->j0:I

    .line 20
    .line 21
    const/16 v3, 0x8

    .line 22
    .line 23
    if-eq v2, v3, :cond_0

    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ChainRun "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Ld2/p;->f:I

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const-string v1, "horizontal : "

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v1, "vertical : "

    .line 16
    .line 17
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Ld2/c;->k:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Ld2/p;

    .line 37
    .line 38
    const-string v2, "<"

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, "> "

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method
