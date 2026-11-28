.class public final Ld2/n;
.super Ld2/p;
.source "MusicApp"


# instance fields
.field public k:Ld2/f;

.field public l:Ld2/a;


# virtual methods
.method public final a(Ld2/d;)V
    .locals 9

    .line 1
    sget-object p1, Ld2/n$a;->a:[I

    .line 2
    .line 3
    iget-object v0, p0, Ld2/p;->j:Ld2/p$b;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    aget p1, p1, v0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    const/4 v1, 0x3

    .line 13
    if-eq p1, v1, :cond_e

    .line 14
    .line 15
    iget-object p1, p0, Ld2/p;->e:Ld2/g;

    .line 16
    .line 17
    iget-boolean v2, p1, Ld2/f;->c:Z

    .line 18
    .line 19
    const/high16 v3, 0x3f000000    # 0.5f

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    if-eqz v2, :cond_5

    .line 23
    .line 24
    iget-boolean v2, p1, Ld2/f;->j:Z

    .line 25
    .line 26
    if-nez v2, :cond_5

    .line 27
    .line 28
    iget-object v2, p0, Ld2/p;->d:Lc2/e$b;

    .line 29
    .line 30
    sget-object v5, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 31
    .line 32
    if-ne v2, v5, :cond_5

    .line 33
    .line 34
    iget-object v2, p0, Ld2/p;->b:Lc2/e;

    .line 35
    .line 36
    iget v5, v2, Lc2/e;->t:I

    .line 37
    .line 38
    const/4 v6, 0x2

    .line 39
    if-eq v5, v6, :cond_4

    .line 40
    .line 41
    if-eq v5, v1, :cond_0

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_0
    iget-object v1, v2, Lc2/e;->d:Ld2/l;

    .line 45
    .line 46
    iget-object v1, v1, Ld2/p;->e:Ld2/g;

    .line 47
    .line 48
    iget-boolean v5, v1, Ld2/f;->j:Z

    .line 49
    .line 50
    if-eqz v5, :cond_5

    .line 51
    .line 52
    iget v5, v2, Lc2/e;->a0:I

    .line 53
    .line 54
    const/4 v6, -0x1

    .line 55
    if-eq v5, v6, :cond_3

    .line 56
    .line 57
    if-eqz v5, :cond_2

    .line 58
    .line 59
    if-eq v5, v0, :cond_1

    .line 60
    .line 61
    move v1, v4

    .line 62
    goto :goto_2

    .line 63
    :cond_1
    iget v1, v1, Ld2/f;->g:I

    .line 64
    .line 65
    int-to-float v1, v1

    .line 66
    iget v2, v2, Lc2/e;->Z:F

    .line 67
    .line 68
    :goto_0
    div-float/2addr v1, v2

    .line 69
    :goto_1
    add-float/2addr v1, v3

    .line 70
    float-to-int v1, v1

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    iget v1, v1, Ld2/f;->g:I

    .line 73
    .line 74
    int-to-float v1, v1

    .line 75
    iget v2, v2, Lc2/e;->Z:F

    .line 76
    .line 77
    mul-float/2addr v1, v2

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    iget v1, v1, Ld2/f;->g:I

    .line 80
    .line 81
    int-to-float v1, v1

    .line 82
    iget v2, v2, Lc2/e;->Z:F

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :goto_2
    invoke-virtual {p1, v1}, Ld2/g;->d(I)V

    .line 86
    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_4
    iget-object v1, v2, Lc2/e;->W:Lc2/e;

    .line 90
    .line 91
    if-eqz v1, :cond_5

    .line 92
    .line 93
    iget-object v1, v1, Lc2/e;->e:Ld2/n;

    .line 94
    .line 95
    iget-object v1, v1, Ld2/p;->e:Ld2/g;

    .line 96
    .line 97
    iget-boolean v5, v1, Ld2/f;->j:Z

    .line 98
    .line 99
    if-eqz v5, :cond_5

    .line 100
    .line 101
    iget v2, v2, Lc2/e;->A:F

    .line 102
    .line 103
    iget v1, v1, Ld2/f;->g:I

    .line 104
    .line 105
    int-to-float v1, v1

    .line 106
    mul-float/2addr v1, v2

    .line 107
    add-float/2addr v1, v3

    .line 108
    float-to-int v1, v1

    .line 109
    invoke-virtual {p1, v1}, Ld2/g;->d(I)V

    .line 110
    .line 111
    .line 112
    :cond_5
    :goto_3
    iget-object v1, p0, Ld2/p;->h:Ld2/f;

    .line 113
    .line 114
    iget-boolean v2, v1, Ld2/f;->c:Z

    .line 115
    .line 116
    if-eqz v2, :cond_d

    .line 117
    .line 118
    iget-object v2, p0, Ld2/p;->i:Ld2/f;

    .line 119
    .line 120
    iget-boolean v5, v2, Ld2/f;->c:Z

    .line 121
    .line 122
    if-nez v5, :cond_6

    .line 123
    .line 124
    goto/16 :goto_6

    .line 125
    .line 126
    :cond_6
    iget-boolean v5, v1, Ld2/f;->j:Z

    .line 127
    .line 128
    if-eqz v5, :cond_7

    .line 129
    .line 130
    iget-boolean v5, v2, Ld2/f;->j:Z

    .line 131
    .line 132
    if-eqz v5, :cond_7

    .line 133
    .line 134
    iget-boolean v5, p1, Ld2/f;->j:Z

    .line 135
    .line 136
    if-eqz v5, :cond_7

    .line 137
    .line 138
    goto/16 :goto_6

    .line 139
    .line 140
    :cond_7
    iget-boolean v5, p1, Ld2/f;->j:Z

    .line 141
    .line 142
    if-nez v5, :cond_8

    .line 143
    .line 144
    iget-object v5, p0, Ld2/p;->d:Lc2/e$b;

    .line 145
    .line 146
    sget-object v6, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 147
    .line 148
    if-ne v5, v6, :cond_8

    .line 149
    .line 150
    iget-object v5, p0, Ld2/p;->b:Lc2/e;

    .line 151
    .line 152
    iget v6, v5, Lc2/e;->s:I

    .line 153
    .line 154
    if-nez v6, :cond_8

    .line 155
    .line 156
    invoke-virtual {v5}, Lc2/e;->D()Z

    .line 157
    .line 158
    .line 159
    move-result v5

    .line 160
    if-nez v5, :cond_8

    .line 161
    .line 162
    iget-object p0, v1, Ld2/f;->l:Ljava/util/ArrayList;

    .line 163
    .line 164
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    check-cast p0, Ld2/f;

    .line 169
    .line 170
    iget-object v0, v2, Ld2/f;->l:Ljava/util/ArrayList;

    .line 171
    .line 172
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    check-cast v0, Ld2/f;

    .line 177
    .line 178
    iget p0, p0, Ld2/f;->g:I

    .line 179
    .line 180
    iget v3, v1, Ld2/f;->f:I

    .line 181
    .line 182
    add-int/2addr p0, v3

    .line 183
    iget v0, v0, Ld2/f;->g:I

    .line 184
    .line 185
    iget v3, v2, Ld2/f;->f:I

    .line 186
    .line 187
    add-int/2addr v0, v3

    .line 188
    sub-int v3, v0, p0

    .line 189
    .line 190
    invoke-virtual {v1, p0}, Ld2/f;->d(I)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v2, v0}, Ld2/f;->d(I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p1, v3}, Ld2/g;->d(I)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_8
    iget-boolean v5, p1, Ld2/f;->j:Z

    .line 201
    .line 202
    if-nez v5, :cond_a

    .line 203
    .line 204
    iget-object v5, p0, Ld2/p;->d:Lc2/e$b;

    .line 205
    .line 206
    sget-object v6, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 207
    .line 208
    if-ne v5, v6, :cond_a

    .line 209
    .line 210
    iget v5, p0, Ld2/p;->a:I

    .line 211
    .line 212
    if-ne v5, v0, :cond_a

    .line 213
    .line 214
    iget-object v0, v1, Ld2/f;->l:Ljava/util/ArrayList;

    .line 215
    .line 216
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-lez v0, :cond_a

    .line 221
    .line 222
    iget-object v0, v2, Ld2/f;->l:Ljava/util/ArrayList;

    .line 223
    .line 224
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-lez v0, :cond_a

    .line 229
    .line 230
    iget-object v0, v1, Ld2/f;->l:Ljava/util/ArrayList;

    .line 231
    .line 232
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Ld2/f;

    .line 237
    .line 238
    iget-object v5, v2, Ld2/f;->l:Ljava/util/ArrayList;

    .line 239
    .line 240
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    check-cast v5, Ld2/f;

    .line 245
    .line 246
    iget v0, v0, Ld2/f;->g:I

    .line 247
    .line 248
    iget v6, v1, Ld2/f;->f:I

    .line 249
    .line 250
    add-int/2addr v0, v6

    .line 251
    iget v5, v5, Ld2/f;->g:I

    .line 252
    .line 253
    iget v6, v2, Ld2/f;->f:I

    .line 254
    .line 255
    add-int/2addr v5, v6

    .line 256
    sub-int/2addr v5, v0

    .line 257
    iget v0, p1, Ld2/g;->m:I

    .line 258
    .line 259
    if-ge v5, v0, :cond_9

    .line 260
    .line 261
    invoke-virtual {p1, v5}, Ld2/g;->d(I)V

    .line 262
    .line 263
    .line 264
    goto :goto_4

    .line 265
    :cond_9
    invoke-virtual {p1, v0}, Ld2/g;->d(I)V

    .line 266
    .line 267
    .line 268
    :cond_a
    :goto_4
    iget-boolean v0, p1, Ld2/f;->j:Z

    .line 269
    .line 270
    if-nez v0, :cond_b

    .line 271
    .line 272
    goto :goto_6

    .line 273
    :cond_b
    iget-object v0, v1, Ld2/f;->l:Ljava/util/ArrayList;

    .line 274
    .line 275
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-lez v0, :cond_d

    .line 280
    .line 281
    iget-object v0, v2, Ld2/f;->l:Ljava/util/ArrayList;

    .line 282
    .line 283
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-lez v0, :cond_d

    .line 288
    .line 289
    iget-object v0, v1, Ld2/f;->l:Ljava/util/ArrayList;

    .line 290
    .line 291
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    check-cast v0, Ld2/f;

    .line 296
    .line 297
    iget-object v5, v2, Ld2/f;->l:Ljava/util/ArrayList;

    .line 298
    .line 299
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    check-cast v4, Ld2/f;

    .line 304
    .line 305
    iget v5, v0, Ld2/f;->g:I

    .line 306
    .line 307
    iget v6, v1, Ld2/f;->f:I

    .line 308
    .line 309
    add-int/2addr v6, v5

    .line 310
    iget v7, v4, Ld2/f;->g:I

    .line 311
    .line 312
    iget v8, v2, Ld2/f;->f:I

    .line 313
    .line 314
    add-int/2addr v8, v7

    .line 315
    iget-object p0, p0, Ld2/p;->b:Lc2/e;

    .line 316
    .line 317
    iget p0, p0, Lc2/e;->h0:F

    .line 318
    .line 319
    if-ne v0, v4, :cond_c

    .line 320
    .line 321
    move p0, v3

    .line 322
    goto :goto_5

    .line 323
    :cond_c
    move v5, v6

    .line 324
    move v7, v8

    .line 325
    :goto_5
    sub-int/2addr v7, v5

    .line 326
    iget v0, p1, Ld2/f;->g:I

    .line 327
    .line 328
    sub-int/2addr v7, v0

    .line 329
    int-to-float v0, v5

    .line 330
    add-float/2addr v0, v3

    .line 331
    int-to-float v3, v7

    .line 332
    mul-float/2addr v3, p0

    .line 333
    add-float/2addr v3, v0

    .line 334
    float-to-int p0, v3

    .line 335
    invoke-virtual {v1, p0}, Ld2/f;->d(I)V

    .line 336
    .line 337
    .line 338
    iget p0, v1, Ld2/f;->g:I

    .line 339
    .line 340
    iget p1, p1, Ld2/f;->g:I

    .line 341
    .line 342
    add-int/2addr p0, p1

    .line 343
    invoke-virtual {v2, p0}, Ld2/f;->d(I)V

    .line 344
    .line 345
    .line 346
    :cond_d
    :goto_6
    return-void

    .line 347
    :cond_e
    iget-object p1, p0, Ld2/p;->b:Lc2/e;

    .line 348
    .line 349
    iget-object v1, p1, Lc2/e;->L:Lc2/d;

    .line 350
    .line 351
    iget-object p1, p1, Lc2/e;->N:Lc2/d;

    .line 352
    .line 353
    invoke-virtual {p0, v1, p1, v0}, Ld2/p;->l(Lc2/d;Lc2/d;I)V

    .line 354
    .line 355
    .line 356
    return-void
.end method

.method public final d()V
    .locals 14

    .line 1
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 2
    .line 3
    iget-boolean v1, v0, Lc2/e;->a:Z

    .line 4
    .line 5
    iget-object v2, p0, Ld2/p;->e:Ld2/g;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lc2/e;->p()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {v2, v0}, Ld2/g;->d(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-boolean v0, v2, Ld2/f;->j:Z

    .line 17
    .line 18
    iget-object v1, p0, Ld2/p;->i:Ld2/f;

    .line 19
    .line 20
    iget-object v3, p0, Ld2/p;->h:Ld2/f;

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    if-nez v0, :cond_3

    .line 24
    .line 25
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 26
    .line 27
    iget-object v5, v0, Lc2/e;->V:[Lc2/e$b;

    .line 28
    .line 29
    aget-object v5, v5, v4

    .line 30
    .line 31
    iput-object v5, p0, Ld2/p;->d:Lc2/e$b;

    .line 32
    .line 33
    iget-boolean v0, v0, Lc2/e;->F:Z

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    new-instance v0, Ld2/a;

    .line 38
    .line 39
    invoke-direct {v0, p0}, Ld2/g;-><init>(Ld2/p;)V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Ld2/n;->l:Ld2/a;

    .line 43
    .line 44
    :cond_1
    iget-object v0, p0, Ld2/p;->d:Lc2/e$b;

    .line 45
    .line 46
    sget-object v5, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 47
    .line 48
    if-eq v0, v5, :cond_4

    .line 49
    .line 50
    sget-object v5, Lc2/e$b;->MATCH_PARENT:Lc2/e$b;

    .line 51
    .line 52
    if-ne v0, v5, :cond_2

    .line 53
    .line 54
    iget-object v5, p0, Ld2/p;->b:Lc2/e;

    .line 55
    .line 56
    iget-object v5, v5, Lc2/e;->W:Lc2/e;

    .line 57
    .line 58
    if-eqz v5, :cond_2

    .line 59
    .line 60
    iget-object v6, v5, Lc2/e;->V:[Lc2/e$b;

    .line 61
    .line 62
    aget-object v6, v6, v4

    .line 63
    .line 64
    sget-object v7, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 65
    .line 66
    if-ne v6, v7, :cond_2

    .line 67
    .line 68
    invoke-virtual {v5}, Lc2/e;->p()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    iget-object v4, p0, Ld2/p;->b:Lc2/e;

    .line 73
    .line 74
    iget-object v4, v4, Lc2/e;->L:Lc2/d;

    .line 75
    .line 76
    invoke-virtual {v4}, Lc2/d;->e()I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    sub-int/2addr v0, v4

    .line 81
    iget-object v4, p0, Ld2/p;->b:Lc2/e;

    .line 82
    .line 83
    iget-object v4, v4, Lc2/e;->N:Lc2/d;

    .line 84
    .line 85
    invoke-virtual {v4}, Lc2/d;->e()I

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    sub-int/2addr v0, v4

    .line 90
    iget-object v4, v5, Lc2/e;->e:Ld2/n;

    .line 91
    .line 92
    iget-object v4, v4, Ld2/p;->h:Ld2/f;

    .line 93
    .line 94
    iget-object v6, p0, Ld2/p;->b:Lc2/e;

    .line 95
    .line 96
    iget-object v6, v6, Lc2/e;->L:Lc2/d;

    .line 97
    .line 98
    invoke-virtual {v6}, Lc2/d;->e()I

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    invoke-static {v3, v4, v6}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 103
    .line 104
    .line 105
    iget-object v3, v5, Lc2/e;->e:Ld2/n;

    .line 106
    .line 107
    iget-object v3, v3, Ld2/p;->i:Ld2/f;

    .line 108
    .line 109
    iget-object p0, p0, Ld2/p;->b:Lc2/e;

    .line 110
    .line 111
    iget-object p0, p0, Lc2/e;->N:Lc2/d;

    .line 112
    .line 113
    invoke-virtual {p0}, Lc2/d;->e()I

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    neg-int p0, p0

    .line 118
    invoke-static {v1, v3, p0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, v0}, Ld2/g;->d(I)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_2
    sget-object v5, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 126
    .line 127
    if-ne v0, v5, :cond_4

    .line 128
    .line 129
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 130
    .line 131
    invoke-virtual {v0}, Lc2/e;->p()I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    invoke-virtual {v2, v0}, Ld2/g;->d(I)V

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_3
    iget-object v0, p0, Ld2/p;->d:Lc2/e$b;

    .line 140
    .line 141
    sget-object v5, Lc2/e$b;->MATCH_PARENT:Lc2/e$b;

    .line 142
    .line 143
    if-ne v0, v5, :cond_4

    .line 144
    .line 145
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 146
    .line 147
    iget-object v5, v0, Lc2/e;->W:Lc2/e;

    .line 148
    .line 149
    if-eqz v5, :cond_4

    .line 150
    .line 151
    iget-object v6, v5, Lc2/e;->V:[Lc2/e$b;

    .line 152
    .line 153
    aget-object v6, v6, v4

    .line 154
    .line 155
    sget-object v7, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 156
    .line 157
    if-ne v6, v7, :cond_4

    .line 158
    .line 159
    iget-object v2, v5, Lc2/e;->e:Ld2/n;

    .line 160
    .line 161
    iget-object v2, v2, Ld2/p;->h:Ld2/f;

    .line 162
    .line 163
    iget-object v0, v0, Lc2/e;->L:Lc2/d;

    .line 164
    .line 165
    invoke-virtual {v0}, Lc2/d;->e()I

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    invoke-static {v3, v2, v0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 170
    .line 171
    .line 172
    iget-object v0, v5, Lc2/e;->e:Ld2/n;

    .line 173
    .line 174
    iget-object v0, v0, Ld2/p;->i:Ld2/f;

    .line 175
    .line 176
    iget-object p0, p0, Ld2/p;->b:Lc2/e;

    .line 177
    .line 178
    iget-object p0, p0, Lc2/e;->N:Lc2/d;

    .line 179
    .line 180
    invoke-virtual {p0}, Lc2/d;->e()I

    .line 181
    .line 182
    .line 183
    move-result p0

    .line 184
    neg-int p0, p0

    .line 185
    invoke-static {v1, v0, p0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 186
    .line 187
    .line 188
    return-void

    .line 189
    :cond_4
    :goto_0
    iget-boolean v0, v2, Ld2/f;->j:Z

    .line 190
    .line 191
    iget-object v5, p0, Ld2/n;->k:Ld2/f;

    .line 192
    .line 193
    const/4 v6, 0x0

    .line 194
    const/4 v7, 0x4

    .line 195
    const/4 v8, 0x2

    .line 196
    const/4 v9, 0x3

    .line 197
    if-eqz v0, :cond_d

    .line 198
    .line 199
    iget-object v10, p0, Ld2/p;->b:Lc2/e;

    .line 200
    .line 201
    iget-boolean v11, v10, Lc2/e;->a:Z

    .line 202
    .line 203
    if-eqz v11, :cond_d

    .line 204
    .line 205
    iget-object v0, v10, Lc2/e;->S:[Lc2/d;

    .line 206
    .line 207
    aget-object v11, v0, v8

    .line 208
    .line 209
    iget-object v12, v11, Lc2/d;->f:Lc2/d;

    .line 210
    .line 211
    if-eqz v12, :cond_8

    .line 212
    .line 213
    aget-object v13, v0, v9

    .line 214
    .line 215
    iget-object v13, v13, Lc2/d;->f:Lc2/d;

    .line 216
    .line 217
    if-eqz v13, :cond_8

    .line 218
    .line 219
    invoke-virtual {v10}, Lc2/e;->D()Z

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    if-eqz v0, :cond_5

    .line 224
    .line 225
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 226
    .line 227
    iget-object v0, v0, Lc2/e;->S:[Lc2/d;

    .line 228
    .line 229
    aget-object v0, v0, v8

    .line 230
    .line 231
    invoke-virtual {v0}, Lc2/d;->e()I

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    iput v0, v3, Ld2/f;->f:I

    .line 236
    .line 237
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 238
    .line 239
    iget-object v0, v0, Lc2/e;->S:[Lc2/d;

    .line 240
    .line 241
    aget-object v0, v0, v9

    .line 242
    .line 243
    invoke-virtual {v0}, Lc2/d;->e()I

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    neg-int v0, v0

    .line 248
    iput v0, v1, Ld2/f;->f:I

    .line 249
    .line 250
    goto :goto_1

    .line 251
    :cond_5
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 252
    .line 253
    iget-object v0, v0, Lc2/e;->S:[Lc2/d;

    .line 254
    .line 255
    aget-object v0, v0, v8

    .line 256
    .line 257
    invoke-static {v0}, Ld2/p;->h(Lc2/d;)Ld2/f;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    if-eqz v0, :cond_6

    .line 262
    .line 263
    iget-object v2, p0, Ld2/p;->b:Lc2/e;

    .line 264
    .line 265
    iget-object v2, v2, Lc2/e;->S:[Lc2/d;

    .line 266
    .line 267
    aget-object v2, v2, v8

    .line 268
    .line 269
    invoke-virtual {v2}, Lc2/d;->e()I

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    invoke-static {v3, v0, v2}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 274
    .line 275
    .line 276
    :cond_6
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 277
    .line 278
    iget-object v0, v0, Lc2/e;->S:[Lc2/d;

    .line 279
    .line 280
    aget-object v0, v0, v9

    .line 281
    .line 282
    invoke-static {v0}, Ld2/p;->h(Lc2/d;)Ld2/f;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    if-eqz v0, :cond_7

    .line 287
    .line 288
    iget-object v2, p0, Ld2/p;->b:Lc2/e;

    .line 289
    .line 290
    iget-object v2, v2, Lc2/e;->S:[Lc2/d;

    .line 291
    .line 292
    aget-object v2, v2, v9

    .line 293
    .line 294
    invoke-virtual {v2}, Lc2/d;->e()I

    .line 295
    .line 296
    .line 297
    move-result v2

    .line 298
    neg-int v2, v2

    .line 299
    invoke-static {v1, v0, v2}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 300
    .line 301
    .line 302
    :cond_7
    iput-boolean v4, v3, Ld2/f;->b:Z

    .line 303
    .line 304
    iput-boolean v4, v1, Ld2/f;->b:Z

    .line 305
    .line 306
    :goto_1
    iget-object p0, p0, Ld2/p;->b:Lc2/e;

    .line 307
    .line 308
    iget-boolean v0, p0, Lc2/e;->F:Z

    .line 309
    .line 310
    if-eqz v0, :cond_1e

    .line 311
    .line 312
    iget p0, p0, Lc2/e;->d0:I

    .line 313
    .line 314
    invoke-static {v5, v3, p0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 315
    .line 316
    .line 317
    return-void

    .line 318
    :cond_8
    if-eqz v12, :cond_9

    .line 319
    .line 320
    invoke-static {v11}, Ld2/p;->h(Lc2/d;)Ld2/f;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    if-eqz v0, :cond_1e

    .line 325
    .line 326
    iget-object v4, p0, Ld2/p;->b:Lc2/e;

    .line 327
    .line 328
    iget-object v4, v4, Lc2/e;->S:[Lc2/d;

    .line 329
    .line 330
    aget-object v4, v4, v8

    .line 331
    .line 332
    invoke-virtual {v4}, Lc2/d;->e()I

    .line 333
    .line 334
    .line 335
    move-result v4

    .line 336
    invoke-static {v3, v0, v4}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 337
    .line 338
    .line 339
    iget v0, v2, Ld2/f;->g:I

    .line 340
    .line 341
    invoke-static {v1, v3, v0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 342
    .line 343
    .line 344
    iget-object p0, p0, Ld2/p;->b:Lc2/e;

    .line 345
    .line 346
    iget-boolean v0, p0, Lc2/e;->F:Z

    .line 347
    .line 348
    if-eqz v0, :cond_1e

    .line 349
    .line 350
    iget p0, p0, Lc2/e;->d0:I

    .line 351
    .line 352
    invoke-static {v5, v3, p0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 353
    .line 354
    .line 355
    return-void

    .line 356
    :cond_9
    aget-object v4, v0, v9

    .line 357
    .line 358
    iget-object v8, v4, Lc2/d;->f:Lc2/d;

    .line 359
    .line 360
    if-eqz v8, :cond_b

    .line 361
    .line 362
    invoke-static {v4}, Ld2/p;->h(Lc2/d;)Ld2/f;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    if-eqz v0, :cond_a

    .line 367
    .line 368
    iget-object v4, p0, Ld2/p;->b:Lc2/e;

    .line 369
    .line 370
    iget-object v4, v4, Lc2/e;->S:[Lc2/d;

    .line 371
    .line 372
    aget-object v4, v4, v9

    .line 373
    .line 374
    invoke-virtual {v4}, Lc2/d;->e()I

    .line 375
    .line 376
    .line 377
    move-result v4

    .line 378
    neg-int v4, v4

    .line 379
    invoke-static {v1, v0, v4}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 380
    .line 381
    .line 382
    iget v0, v2, Ld2/f;->g:I

    .line 383
    .line 384
    neg-int v0, v0

    .line 385
    invoke-static {v3, v1, v0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 386
    .line 387
    .line 388
    :cond_a
    iget-object p0, p0, Ld2/p;->b:Lc2/e;

    .line 389
    .line 390
    iget-boolean v0, p0, Lc2/e;->F:Z

    .line 391
    .line 392
    if-eqz v0, :cond_1e

    .line 393
    .line 394
    iget p0, p0, Lc2/e;->d0:I

    .line 395
    .line 396
    invoke-static {v5, v3, p0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 397
    .line 398
    .line 399
    return-void

    .line 400
    :cond_b
    aget-object v0, v0, v7

    .line 401
    .line 402
    iget-object v4, v0, Lc2/d;->f:Lc2/d;

    .line 403
    .line 404
    if-eqz v4, :cond_c

    .line 405
    .line 406
    invoke-static {v0}, Ld2/p;->h(Lc2/d;)Ld2/f;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    if-eqz v0, :cond_1e

    .line 411
    .line 412
    invoke-static {v5, v0, v6}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 413
    .line 414
    .line 415
    iget-object p0, p0, Ld2/p;->b:Lc2/e;

    .line 416
    .line 417
    iget p0, p0, Lc2/e;->d0:I

    .line 418
    .line 419
    neg-int p0, p0

    .line 420
    invoke-static {v3, v5, p0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 421
    .line 422
    .line 423
    iget p0, v2, Ld2/f;->g:I

    .line 424
    .line 425
    invoke-static {v1, v3, p0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 426
    .line 427
    .line 428
    return-void

    .line 429
    :cond_c
    instance-of v0, v10, Lc2/i;

    .line 430
    .line 431
    if-nez v0, :cond_1e

    .line 432
    .line 433
    iget-object v0, v10, Lc2/e;->W:Lc2/e;

    .line 434
    .line 435
    if-eqz v0, :cond_1e

    .line 436
    .line 437
    sget-object v0, Lc2/d$a;->CENTER:Lc2/d$a;

    .line 438
    .line 439
    invoke-virtual {v10, v0}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    iget-object v0, v0, Lc2/d;->f:Lc2/d;

    .line 444
    .line 445
    if-nez v0, :cond_1e

    .line 446
    .line 447
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 448
    .line 449
    iget-object v4, v0, Lc2/e;->W:Lc2/e;

    .line 450
    .line 451
    iget-object v4, v4, Lc2/e;->e:Ld2/n;

    .line 452
    .line 453
    iget-object v4, v4, Ld2/p;->h:Ld2/f;

    .line 454
    .line 455
    invoke-virtual {v0}, Lc2/e;->x()I

    .line 456
    .line 457
    .line 458
    move-result v0

    .line 459
    invoke-static {v3, v4, v0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 460
    .line 461
    .line 462
    iget v0, v2, Ld2/f;->g:I

    .line 463
    .line 464
    invoke-static {v1, v3, v0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 465
    .line 466
    .line 467
    iget-object p0, p0, Ld2/p;->b:Lc2/e;

    .line 468
    .line 469
    iget-boolean v0, p0, Lc2/e;->F:Z

    .line 470
    .line 471
    if-eqz v0, :cond_1e

    .line 472
    .line 473
    iget p0, p0, Lc2/e;->d0:I

    .line 474
    .line 475
    invoke-static {v5, v3, p0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 476
    .line 477
    .line 478
    return-void

    .line 479
    :cond_d
    if-nez v0, :cond_12

    .line 480
    .line 481
    iget-object v0, p0, Ld2/p;->d:Lc2/e$b;

    .line 482
    .line 483
    sget-object v10, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 484
    .line 485
    if-ne v0, v10, :cond_12

    .line 486
    .line 487
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 488
    .line 489
    iget v10, v0, Lc2/e;->t:I

    .line 490
    .line 491
    if-eq v10, v8, :cond_10

    .line 492
    .line 493
    if-eq v10, v9, :cond_e

    .line 494
    .line 495
    goto :goto_2

    .line 496
    :cond_e
    invoke-virtual {v0}, Lc2/e;->D()Z

    .line 497
    .line 498
    .line 499
    move-result v0

    .line 500
    if-nez v0, :cond_13

    .line 501
    .line 502
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 503
    .line 504
    iget v10, v0, Lc2/e;->s:I

    .line 505
    .line 506
    if-ne v10, v9, :cond_f

    .line 507
    .line 508
    goto :goto_2

    .line 509
    :cond_f
    iget-object v0, v0, Lc2/e;->d:Ld2/l;

    .line 510
    .line 511
    iget-object v0, v0, Ld2/p;->e:Ld2/g;

    .line 512
    .line 513
    iget-object v10, v2, Ld2/f;->l:Ljava/util/ArrayList;

    .line 514
    .line 515
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    iget-object v0, v0, Ld2/f;->k:Ljava/util/ArrayList;

    .line 519
    .line 520
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 521
    .line 522
    .line 523
    iput-boolean v4, v2, Ld2/f;->b:Z

    .line 524
    .line 525
    iget-object v0, v2, Ld2/f;->k:Ljava/util/ArrayList;

    .line 526
    .line 527
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 528
    .line 529
    .line 530
    iget-object v0, v2, Ld2/f;->k:Ljava/util/ArrayList;

    .line 531
    .line 532
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 533
    .line 534
    .line 535
    goto :goto_2

    .line 536
    :cond_10
    iget-object v0, v0, Lc2/e;->W:Lc2/e;

    .line 537
    .line 538
    if-nez v0, :cond_11

    .line 539
    .line 540
    goto :goto_2

    .line 541
    :cond_11
    iget-object v0, v0, Lc2/e;->e:Ld2/n;

    .line 542
    .line 543
    iget-object v0, v0, Ld2/p;->e:Ld2/g;

    .line 544
    .line 545
    iget-object v10, v2, Ld2/f;->l:Ljava/util/ArrayList;

    .line 546
    .line 547
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    iget-object v0, v0, Ld2/f;->k:Ljava/util/ArrayList;

    .line 551
    .line 552
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 553
    .line 554
    .line 555
    iput-boolean v4, v2, Ld2/f;->b:Z

    .line 556
    .line 557
    iget-object v0, v2, Ld2/f;->k:Ljava/util/ArrayList;

    .line 558
    .line 559
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 560
    .line 561
    .line 562
    iget-object v0, v2, Ld2/f;->k:Ljava/util/ArrayList;

    .line 563
    .line 564
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 565
    .line 566
    .line 567
    goto :goto_2

    .line 568
    :cond_12
    invoke-virtual {v2, p0}, Ld2/f;->b(Ld2/p;)V

    .line 569
    .line 570
    .line 571
    :cond_13
    :goto_2
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 572
    .line 573
    iget-object v10, v0, Lc2/e;->S:[Lc2/d;

    .line 574
    .line 575
    aget-object v11, v10, v8

    .line 576
    .line 577
    iget-object v12, v11, Lc2/d;->f:Lc2/d;

    .line 578
    .line 579
    if-eqz v12, :cond_17

    .line 580
    .line 581
    aget-object v13, v10, v9

    .line 582
    .line 583
    iget-object v13, v13, Lc2/d;->f:Lc2/d;

    .line 584
    .line 585
    if-eqz v13, :cond_17

    .line 586
    .line 587
    invoke-virtual {v0}, Lc2/e;->D()Z

    .line 588
    .line 589
    .line 590
    move-result v0

    .line 591
    if-eqz v0, :cond_14

    .line 592
    .line 593
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 594
    .line 595
    iget-object v0, v0, Lc2/e;->S:[Lc2/d;

    .line 596
    .line 597
    aget-object v0, v0, v8

    .line 598
    .line 599
    invoke-virtual {v0}, Lc2/d;->e()I

    .line 600
    .line 601
    .line 602
    move-result v0

    .line 603
    iput v0, v3, Ld2/f;->f:I

    .line 604
    .line 605
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 606
    .line 607
    iget-object v0, v0, Lc2/e;->S:[Lc2/d;

    .line 608
    .line 609
    aget-object v0, v0, v9

    .line 610
    .line 611
    invoke-virtual {v0}, Lc2/d;->e()I

    .line 612
    .line 613
    .line 614
    move-result v0

    .line 615
    neg-int v0, v0

    .line 616
    iput v0, v1, Ld2/f;->f:I

    .line 617
    .line 618
    goto :goto_3

    .line 619
    :cond_14
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 620
    .line 621
    iget-object v0, v0, Lc2/e;->S:[Lc2/d;

    .line 622
    .line 623
    aget-object v0, v0, v8

    .line 624
    .line 625
    invoke-static {v0}, Ld2/p;->h(Lc2/d;)Ld2/f;

    .line 626
    .line 627
    .line 628
    move-result-object v0

    .line 629
    iget-object v1, p0, Ld2/p;->b:Lc2/e;

    .line 630
    .line 631
    iget-object v1, v1, Lc2/e;->S:[Lc2/d;

    .line 632
    .line 633
    aget-object v1, v1, v9

    .line 634
    .line 635
    invoke-static {v1}, Ld2/p;->h(Lc2/d;)Ld2/f;

    .line 636
    .line 637
    .line 638
    move-result-object v1

    .line 639
    if-eqz v0, :cond_15

    .line 640
    .line 641
    invoke-virtual {v0, p0}, Ld2/f;->b(Ld2/p;)V

    .line 642
    .line 643
    .line 644
    :cond_15
    if-eqz v1, :cond_16

    .line 645
    .line 646
    invoke-virtual {v1, p0}, Ld2/f;->b(Ld2/p;)V

    .line 647
    .line 648
    .line 649
    :cond_16
    sget-object v0, Ld2/p$b;->CENTER:Ld2/p$b;

    .line 650
    .line 651
    iput-object v0, p0, Ld2/p;->j:Ld2/p$b;

    .line 652
    .line 653
    :goto_3
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 654
    .line 655
    iget-boolean v0, v0, Lc2/e;->F:Z

    .line 656
    .line 657
    if-eqz v0, :cond_1d

    .line 658
    .line 659
    iget-object v0, p0, Ld2/n;->l:Ld2/a;

    .line 660
    .line 661
    invoke-virtual {p0, v5, v3, v4, v0}, Ld2/p;->c(Ld2/f;Ld2/f;ILd2/g;)V

    .line 662
    .line 663
    .line 664
    goto/16 :goto_4

    .line 665
    .line 666
    :cond_17
    const/4 v13, 0x0

    .line 667
    if-eqz v12, :cond_19

    .line 668
    .line 669
    invoke-static {v11}, Ld2/p;->h(Lc2/d;)Ld2/f;

    .line 670
    .line 671
    .line 672
    move-result-object v0

    .line 673
    if-eqz v0, :cond_1d

    .line 674
    .line 675
    iget-object v6, p0, Ld2/p;->b:Lc2/e;

    .line 676
    .line 677
    iget-object v6, v6, Lc2/e;->S:[Lc2/d;

    .line 678
    .line 679
    aget-object v6, v6, v8

    .line 680
    .line 681
    invoke-virtual {v6}, Lc2/d;->e()I

    .line 682
    .line 683
    .line 684
    move-result v6

    .line 685
    invoke-static {v3, v0, v6}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 686
    .line 687
    .line 688
    invoke-virtual {p0, v1, v3, v4, v2}, Ld2/p;->c(Ld2/f;Ld2/f;ILd2/g;)V

    .line 689
    .line 690
    .line 691
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 692
    .line 693
    iget-boolean v0, v0, Lc2/e;->F:Z

    .line 694
    .line 695
    if-eqz v0, :cond_18

    .line 696
    .line 697
    iget-object v0, p0, Ld2/n;->l:Ld2/a;

    .line 698
    .line 699
    invoke-virtual {p0, v5, v3, v4, v0}, Ld2/p;->c(Ld2/f;Ld2/f;ILd2/g;)V

    .line 700
    .line 701
    .line 702
    :cond_18
    iget-object v0, p0, Ld2/p;->d:Lc2/e$b;

    .line 703
    .line 704
    sget-object v1, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 705
    .line 706
    if-ne v0, v1, :cond_1d

    .line 707
    .line 708
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 709
    .line 710
    iget v3, v0, Lc2/e;->Z:F

    .line 711
    .line 712
    cmpl-float v3, v3, v13

    .line 713
    .line 714
    if-lez v3, :cond_1d

    .line 715
    .line 716
    iget-object v0, v0, Lc2/e;->d:Ld2/l;

    .line 717
    .line 718
    iget-object v3, v0, Ld2/p;->d:Lc2/e$b;

    .line 719
    .line 720
    if-ne v3, v1, :cond_1d

    .line 721
    .line 722
    iget-object v0, v0, Ld2/p;->e:Ld2/g;

    .line 723
    .line 724
    iget-object v0, v0, Ld2/f;->k:Ljava/util/ArrayList;

    .line 725
    .line 726
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 727
    .line 728
    .line 729
    iget-object v0, v2, Ld2/f;->l:Ljava/util/ArrayList;

    .line 730
    .line 731
    iget-object v1, p0, Ld2/p;->b:Lc2/e;

    .line 732
    .line 733
    iget-object v1, v1, Lc2/e;->d:Ld2/l;

    .line 734
    .line 735
    iget-object v1, v1, Ld2/p;->e:Ld2/g;

    .line 736
    .line 737
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 738
    .line 739
    .line 740
    iput-object p0, v2, Ld2/f;->a:Ld2/p;

    .line 741
    .line 742
    goto/16 :goto_4

    .line 743
    .line 744
    :cond_19
    aget-object v8, v10, v9

    .line 745
    .line 746
    iget-object v11, v8, Lc2/d;->f:Lc2/d;

    .line 747
    .line 748
    const/4 v12, -0x1

    .line 749
    if-eqz v11, :cond_1a

    .line 750
    .line 751
    invoke-static {v8}, Ld2/p;->h(Lc2/d;)Ld2/f;

    .line 752
    .line 753
    .line 754
    move-result-object v0

    .line 755
    if-eqz v0, :cond_1d

    .line 756
    .line 757
    iget-object v6, p0, Ld2/p;->b:Lc2/e;

    .line 758
    .line 759
    iget-object v6, v6, Lc2/e;->S:[Lc2/d;

    .line 760
    .line 761
    aget-object v6, v6, v9

    .line 762
    .line 763
    invoke-virtual {v6}, Lc2/d;->e()I

    .line 764
    .line 765
    .line 766
    move-result v6

    .line 767
    neg-int v6, v6

    .line 768
    invoke-static {v1, v0, v6}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 769
    .line 770
    .line 771
    invoke-virtual {p0, v3, v1, v12, v2}, Ld2/p;->c(Ld2/f;Ld2/f;ILd2/g;)V

    .line 772
    .line 773
    .line 774
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 775
    .line 776
    iget-boolean v0, v0, Lc2/e;->F:Z

    .line 777
    .line 778
    if-eqz v0, :cond_1d

    .line 779
    .line 780
    iget-object v0, p0, Ld2/n;->l:Ld2/a;

    .line 781
    .line 782
    invoke-virtual {p0, v5, v3, v4, v0}, Ld2/p;->c(Ld2/f;Ld2/f;ILd2/g;)V

    .line 783
    .line 784
    .line 785
    goto :goto_4

    .line 786
    :cond_1a
    aget-object v7, v10, v7

    .line 787
    .line 788
    iget-object v8, v7, Lc2/d;->f:Lc2/d;

    .line 789
    .line 790
    if-eqz v8, :cond_1b

    .line 791
    .line 792
    invoke-static {v7}, Ld2/p;->h(Lc2/d;)Ld2/f;

    .line 793
    .line 794
    .line 795
    move-result-object v0

    .line 796
    if-eqz v0, :cond_1d

    .line 797
    .line 798
    invoke-static {v5, v0, v6}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 799
    .line 800
    .line 801
    iget-object v0, p0, Ld2/n;->l:Ld2/a;

    .line 802
    .line 803
    invoke-virtual {p0, v3, v5, v12, v0}, Ld2/p;->c(Ld2/f;Ld2/f;ILd2/g;)V

    .line 804
    .line 805
    .line 806
    invoke-virtual {p0, v1, v3, v4, v2}, Ld2/p;->c(Ld2/f;Ld2/f;ILd2/g;)V

    .line 807
    .line 808
    .line 809
    goto :goto_4

    .line 810
    :cond_1b
    instance-of v6, v0, Lc2/i;

    .line 811
    .line 812
    if-nez v6, :cond_1d

    .line 813
    .line 814
    iget-object v6, v0, Lc2/e;->W:Lc2/e;

    .line 815
    .line 816
    if-eqz v6, :cond_1d

    .line 817
    .line 818
    iget-object v6, v6, Lc2/e;->e:Ld2/n;

    .line 819
    .line 820
    iget-object v6, v6, Ld2/p;->h:Ld2/f;

    .line 821
    .line 822
    invoke-virtual {v0}, Lc2/e;->x()I

    .line 823
    .line 824
    .line 825
    move-result v0

    .line 826
    invoke-static {v3, v6, v0}, Ld2/p;->b(Ld2/f;Ld2/f;I)V

    .line 827
    .line 828
    .line 829
    invoke-virtual {p0, v1, v3, v4, v2}, Ld2/p;->c(Ld2/f;Ld2/f;ILd2/g;)V

    .line 830
    .line 831
    .line 832
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 833
    .line 834
    iget-boolean v0, v0, Lc2/e;->F:Z

    .line 835
    .line 836
    if-eqz v0, :cond_1c

    .line 837
    .line 838
    iget-object v0, p0, Ld2/n;->l:Ld2/a;

    .line 839
    .line 840
    invoke-virtual {p0, v5, v3, v4, v0}, Ld2/p;->c(Ld2/f;Ld2/f;ILd2/g;)V

    .line 841
    .line 842
    .line 843
    :cond_1c
    iget-object v0, p0, Ld2/p;->d:Lc2/e$b;

    .line 844
    .line 845
    sget-object v1, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 846
    .line 847
    if-ne v0, v1, :cond_1d

    .line 848
    .line 849
    iget-object v0, p0, Ld2/p;->b:Lc2/e;

    .line 850
    .line 851
    iget v3, v0, Lc2/e;->Z:F

    .line 852
    .line 853
    cmpl-float v3, v3, v13

    .line 854
    .line 855
    if-lez v3, :cond_1d

    .line 856
    .line 857
    iget-object v0, v0, Lc2/e;->d:Ld2/l;

    .line 858
    .line 859
    iget-object v3, v0, Ld2/p;->d:Lc2/e$b;

    .line 860
    .line 861
    if-ne v3, v1, :cond_1d

    .line 862
    .line 863
    iget-object v0, v0, Ld2/p;->e:Ld2/g;

    .line 864
    .line 865
    iget-object v0, v0, Ld2/f;->k:Ljava/util/ArrayList;

    .line 866
    .line 867
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 868
    .line 869
    .line 870
    iget-object v0, v2, Ld2/f;->l:Ljava/util/ArrayList;

    .line 871
    .line 872
    iget-object v1, p0, Ld2/p;->b:Lc2/e;

    .line 873
    .line 874
    iget-object v1, v1, Lc2/e;->d:Ld2/l;

    .line 875
    .line 876
    iget-object v1, v1, Ld2/p;->e:Ld2/g;

    .line 877
    .line 878
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 879
    .line 880
    .line 881
    iput-object p0, v2, Ld2/f;->a:Ld2/p;

    .line 882
    .line 883
    :cond_1d
    :goto_4
    iget-object p0, v2, Ld2/f;->l:Ljava/util/ArrayList;

    .line 884
    .line 885
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 886
    .line 887
    .line 888
    move-result p0

    .line 889
    if-nez p0, :cond_1e

    .line 890
    .line 891
    iput-boolean v4, v2, Ld2/f;->c:Z

    .line 892
    .line 893
    :cond_1e
    return-void
.end method

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, Ld2/p;->h:Ld2/f;

    .line 2
    .line 3
    iget-boolean v1, v0, Ld2/f;->j:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Ld2/p;->b:Lc2/e;

    .line 8
    .line 9
    iget v0, v0, Ld2/f;->g:I

    .line 10
    .line 11
    iput v0, p0, Lc2/e;->c0:I

    .line 12
    .line 13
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
    iget-object v0, p0, Ld2/p;->h:Ld2/f;

    .line 5
    .line 6
    invoke-virtual {v0}, Ld2/f;->c()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ld2/p;->i:Ld2/f;

    .line 10
    .line 11
    invoke-virtual {v0}, Ld2/f;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Ld2/n;->k:Ld2/f;

    .line 15
    .line 16
    invoke-virtual {v0}, Ld2/f;->c()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Ld2/p;->e:Ld2/g;

    .line 20
    .line 21
    invoke-virtual {v0}, Ld2/f;->c()V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-boolean v0, p0, Ld2/p;->g:Z

    .line 26
    .line 27
    return-void
.end method

.method public final k()Z
    .locals 3

    .line 1
    iget-object v0, p0, Ld2/p;->d:Lc2/e$b;

    .line 2
    .line 3
    sget-object v1, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    iget-object p0, p0, Ld2/p;->b:Lc2/e;

    .line 9
    .line 10
    iget p0, p0, Lc2/e;->t:I

    .line 11
    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_1
    return v2
.end method

.method public final m()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Ld2/p;->g:Z

    .line 3
    .line 4
    iget-object v1, p0, Ld2/p;->h:Ld2/f;

    .line 5
    .line 6
    invoke-virtual {v1}, Ld2/f;->c()V

    .line 7
    .line 8
    .line 9
    iput-boolean v0, v1, Ld2/f;->j:Z

    .line 10
    .line 11
    iget-object v1, p0, Ld2/p;->i:Ld2/f;

    .line 12
    .line 13
    invoke-virtual {v1}, Ld2/f;->c()V

    .line 14
    .line 15
    .line 16
    iput-boolean v0, v1, Ld2/f;->j:Z

    .line 17
    .line 18
    iget-object v1, p0, Ld2/n;->k:Ld2/f;

    .line 19
    .line 20
    invoke-virtual {v1}, Ld2/f;->c()V

    .line 21
    .line 22
    .line 23
    iput-boolean v0, v1, Ld2/f;->j:Z

    .line 24
    .line 25
    iget-object p0, p0, Ld2/p;->e:Ld2/g;

    .line 26
    .line 27
    iput-boolean v0, p0, Ld2/f;->j:Z

    .line 28
    .line 29
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "VerticalRun "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Ld2/p;->b:Lc2/e;

    .line 9
    .line 10
    iget-object p0, p0, Lc2/e;->l0:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
