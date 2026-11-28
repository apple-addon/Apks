.class public final Lׅ/ub0;
.super Lׅ/ca2;
.source "_"


# static fields
.field public static final К:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lׅ/ub0;->К:[I

    .line 5
    .line 6
    return-void
.end method

.method public static Н([IIIIIFI)V
    .locals 2

    .line 1
    sub-int/2addr p2, p1

    .line 2
    sub-int/2addr p4, p3

    .line 3
    const/4 p1, -0x1

    .line 4
    const/4 p3, 0x0

    .line 5
    const/high16 v0, 0x3f000000    # 0.5f

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p6, p1, :cond_2

    .line 9
    .line 10
    if-eqz p6, :cond_1

    .line 11
    .line 12
    if-eq p6, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    int-to-float p1, p2

    .line 16
    mul-float p1, p1, p5

    .line 17
    .line 18
    add-float/2addr p1, v0

    .line 19
    float-to-int p1, p1

    .line 20
    aput p2, p0, p3

    .line 21
    .line 22
    aput p1, p0, v1

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    int-to-float p1, p4

    .line 26
    mul-float p1, p1, p5

    .line 27
    .line 28
    add-float/2addr p1, v0

    .line 29
    float-to-int p1, p1

    .line 30
    aput p1, p0, p3

    .line 31
    .line 32
    aput p4, p0, v1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    int-to-float p1, p4

    .line 36
    mul-float p1, p1, p5

    .line 37
    .line 38
    add-float/2addr p1, v0

    .line 39
    float-to-int p1, p1

    .line 40
    int-to-float p6, p2

    .line 41
    div-float/2addr p6, p5

    .line 42
    add-float/2addr p6, v0

    .line 43
    float-to-int p5, p6

    .line 44
    if-gt p1, p2, :cond_3

    .line 45
    .line 46
    aput p1, p0, p3

    .line 47
    .line 48
    aput p4, p0, v1

    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    if-gt p5, p4, :cond_4

    .line 52
    .line 53
    aput p2, p0, p3

    .line 54
    .line 55
    aput p5, p0, v1

    .line 56
    .line 57
    :cond_4
    :goto_0
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/hp;->В:Z

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/ca2;->х:Lׅ/kv;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/hp;->у()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {v2, v0}, Lׅ/kv;->A(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-boolean v0, v2, Lׅ/mu;->у:Z

    .line 17
    .line 18
    iget-object v1, v2, Lׅ/mu;->К:Ljava/util/ArrayList;

    .line 19
    .line 20
    iget-object v3, v2, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 21
    .line 22
    const/4 v4, 0x3

    .line 23
    const/4 v5, 0x4

    .line 24
    const/4 v6, 0x1

    .line 25
    const/4 v7, 0x0

    .line 26
    iget-object v8, p0, Lׅ/ca2;->y:Lׅ/mu;

    .line 27
    .line 28
    iget-object v9, p0, Lׅ/ca2;->x:Lׅ/mu;

    .line 29
    .line 30
    if-nez v0, :cond_4

    .line 31
    .line 32
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 33
    .line 34
    iget-object v10, v0, Lׅ/hp;->M:[I

    .line 35
    .line 36
    aget v10, v10, v7

    .line 37
    .line 38
    iput v10, p0, Lׅ/ca2;->A:I

    .line 39
    .line 40
    if-eq v10, v4, :cond_7

    .line 41
    .line 42
    if-ne v10, v5, :cond_3

    .line 43
    .line 44
    iget-object v11, v0, Lׅ/hp;->j:Lׅ/hp;

    .line 45
    .line 46
    if-eqz v11, :cond_1

    .line 47
    .line 48
    iget-object v12, v11, Lׅ/hp;->M:[I

    .line 49
    .line 50
    aget v12, v12, v7

    .line 51
    .line 52
    if-eq v12, v6, :cond_2

    .line 53
    .line 54
    :cond_1
    iget-object v12, v11, Lׅ/hp;->M:[I

    .line 55
    .line 56
    aget v12, v12, v7

    .line 57
    .line 58
    if-ne v12, v5, :cond_3

    .line 59
    .line 60
    :cond_2
    invoke-virtual {v11}, Lׅ/hp;->у()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iget-object v1, v11, Lׅ/hp;->A:Lׅ/ub0;

    .line 65
    .line 66
    iget-object v3, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 67
    .line 68
    iget-object v3, v3, Lׅ/hp;->С:Lׅ/uo;

    .line 69
    .line 70
    invoke-virtual {v3}, Lׅ/uo;->B()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    sub-int/2addr v0, v3

    .line 75
    iget-object v3, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 76
    .line 77
    iget-object v3, v3, Lׅ/hp;->с:Lׅ/uo;

    .line 78
    .line 79
    invoke-virtual {v3}, Lׅ/uo;->B()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    sub-int/2addr v0, v3

    .line 84
    iget-object v3, v1, Lׅ/ca2;->x:Lׅ/mu;

    .line 85
    .line 86
    iget-object v4, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 87
    .line 88
    iget-object v4, v4, Lׅ/hp;->С:Lׅ/uo;

    .line 89
    .line 90
    invoke-virtual {v4}, Lׅ/uo;->B()I

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    invoke-static {v9, v3, v4}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 95
    .line 96
    .line 97
    iget-object v1, v1, Lׅ/ca2;->y:Lׅ/mu;

    .line 98
    .line 99
    iget-object v3, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 100
    .line 101
    iget-object v3, v3, Lׅ/hp;->с:Lׅ/uo;

    .line 102
    .line 103
    invoke-virtual {v3}, Lׅ/uo;->B()I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    neg-int v3, v3

    .line 108
    invoke-static {v8, v1, v3}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2, v0}, Lׅ/kv;->A(I)V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :cond_3
    if-ne v10, v6, :cond_7

    .line 116
    .line 117
    invoke-virtual {v0}, Lׅ/hp;->у()I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    invoke-virtual {v2, v0}, Lׅ/kv;->A(I)V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_4
    iget v0, p0, Lׅ/ca2;->A:I

    .line 126
    .line 127
    if-ne v0, v5, :cond_7

    .line 128
    .line 129
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 130
    .line 131
    iget-object v10, v0, Lׅ/hp;->j:Lׅ/hp;

    .line 132
    .line 133
    if-eqz v10, :cond_5

    .line 134
    .line 135
    iget-object v11, v10, Lׅ/hp;->M:[I

    .line 136
    .line 137
    aget v11, v11, v7

    .line 138
    .line 139
    if-eq v11, v6, :cond_6

    .line 140
    .line 141
    :cond_5
    iget-object v11, v10, Lׅ/hp;->M:[I

    .line 142
    .line 143
    aget v11, v11, v7

    .line 144
    .line 145
    if-ne v11, v5, :cond_7

    .line 146
    .line 147
    :cond_6
    iget-object v1, v10, Lׅ/hp;->A:Lׅ/ub0;

    .line 148
    .line 149
    iget-object v1, v1, Lׅ/ca2;->x:Lׅ/mu;

    .line 150
    .line 151
    iget-object v0, v0, Lׅ/hp;->С:Lׅ/uo;

    .line 152
    .line 153
    invoke-virtual {v0}, Lׅ/uo;->B()I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    invoke-static {v9, v1, v0}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 158
    .line 159
    .line 160
    iget-object v0, v10, Lׅ/hp;->A:Lׅ/ub0;

    .line 161
    .line 162
    iget-object v0, v0, Lׅ/ca2;->y:Lׅ/mu;

    .line 163
    .line 164
    iget-object v1, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 165
    .line 166
    iget-object v1, v1, Lׅ/hp;->с:Lׅ/uo;

    .line 167
    .line 168
    invoke-virtual {v1}, Lׅ/uo;->B()I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    neg-int v1, v1

    .line 173
    invoke-static {v8, v0, v1}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_7
    :goto_0
    iget-boolean v0, v2, Lׅ/mu;->у:Z

    .line 178
    .line 179
    if-eqz v0, :cond_e

    .line 180
    .line 181
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 182
    .line 183
    iget-boolean v10, v0, Lׅ/hp;->В:Z

    .line 184
    .line 185
    if-eqz v10, :cond_e

    .line 186
    .line 187
    iget-object v1, v0, Lׅ/hp;->g:[Lׅ/uo;

    .line 188
    .line 189
    aget-object v3, v1, v7

    .line 190
    .line 191
    iget-object v4, v3, Lׅ/uo;->A:Lׅ/uo;

    .line 192
    .line 193
    if-eqz v4, :cond_b

    .line 194
    .line 195
    aget-object v5, v1, v6

    .line 196
    .line 197
    iget-object v5, v5, Lׅ/uo;->A:Lׅ/uo;

    .line 198
    .line 199
    if-eqz v5, :cond_b

    .line 200
    .line 201
    invoke-virtual {v0}, Lׅ/hp;->Р()Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-eqz v0, :cond_8

    .line 206
    .line 207
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 208
    .line 209
    iget-object v0, v0, Lׅ/hp;->g:[Lׅ/uo;

    .line 210
    .line 211
    aget-object v0, v0, v7

    .line 212
    .line 213
    invoke-virtual {v0}, Lׅ/uo;->B()I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    iput v0, v9, Lׅ/mu;->Х:I

    .line 218
    .line 219
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 220
    .line 221
    iget-object v0, v0, Lׅ/hp;->g:[Lׅ/uo;

    .line 222
    .line 223
    aget-object v0, v0, v6

    .line 224
    .line 225
    invoke-virtual {v0}, Lׅ/uo;->B()I

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    neg-int v0, v0

    .line 230
    iput v0, v8, Lׅ/mu;->Х:I

    .line 231
    .line 232
    return-void

    .line 233
    :cond_8
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 234
    .line 235
    iget-object v0, v0, Lׅ/hp;->g:[Lׅ/uo;

    .line 236
    .line 237
    aget-object v0, v0, v7

    .line 238
    .line 239
    invoke-static {v0}, Lׅ/ca2;->x(Lׅ/uo;)Lׅ/mu;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    if-eqz v0, :cond_9

    .line 244
    .line 245
    iget-object v1, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 246
    .line 247
    iget-object v1, v1, Lׅ/hp;->g:[Lׅ/uo;

    .line 248
    .line 249
    aget-object v1, v1, v7

    .line 250
    .line 251
    invoke-virtual {v1}, Lׅ/uo;->B()I

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    invoke-static {v9, v0, v1}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 256
    .line 257
    .line 258
    :cond_9
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 259
    .line 260
    iget-object v0, v0, Lׅ/hp;->g:[Lׅ/uo;

    .line 261
    .line 262
    aget-object v0, v0, v6

    .line 263
    .line 264
    invoke-static {v0}, Lׅ/ca2;->x(Lׅ/uo;)Lׅ/mu;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    if-eqz v0, :cond_a

    .line 269
    .line 270
    iget-object v1, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 271
    .line 272
    iget-object v1, v1, Lׅ/hp;->g:[Lׅ/uo;

    .line 273
    .line 274
    aget-object v1, v1, v6

    .line 275
    .line 276
    invoke-virtual {v1}, Lׅ/uo;->B()I

    .line 277
    .line 278
    .line 279
    move-result v1

    .line 280
    neg-int v1, v1

    .line 281
    invoke-static {v8, v0, v1}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 282
    .line 283
    .line 284
    :cond_a
    iput-boolean v6, v9, Lׅ/mu;->B:Z

    .line 285
    .line 286
    iput-boolean v6, v8, Lׅ/mu;->B:Z

    .line 287
    .line 288
    return-void

    .line 289
    :cond_b
    if-eqz v4, :cond_c

    .line 290
    .line 291
    invoke-static {v3}, Lׅ/ca2;->x(Lׅ/uo;)Lׅ/mu;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    if-eqz v0, :cond_1a

    .line 296
    .line 297
    iget-object v1, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 298
    .line 299
    iget-object v1, v1, Lׅ/hp;->g:[Lׅ/uo;

    .line 300
    .line 301
    aget-object v1, v1, v7

    .line 302
    .line 303
    invoke-virtual {v1}, Lׅ/uo;->B()I

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    invoke-static {v9, v0, v1}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 308
    .line 309
    .line 310
    iget v0, v2, Lׅ/mu;->X:I

    .line 311
    .line 312
    invoke-static {v8, v9, v0}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 313
    .line 314
    .line 315
    return-void

    .line 316
    :cond_c
    aget-object v1, v1, v6

    .line 317
    .line 318
    iget-object v3, v1, Lׅ/uo;->A:Lׅ/uo;

    .line 319
    .line 320
    if-eqz v3, :cond_d

    .line 321
    .line 322
    invoke-static {v1}, Lׅ/ca2;->x(Lׅ/uo;)Lׅ/mu;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    if-eqz v0, :cond_1a

    .line 327
    .line 328
    iget-object v1, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 329
    .line 330
    iget-object v1, v1, Lׅ/hp;->g:[Lׅ/uo;

    .line 331
    .line 332
    aget-object v1, v1, v6

    .line 333
    .line 334
    invoke-virtual {v1}, Lׅ/uo;->B()I

    .line 335
    .line 336
    .line 337
    move-result v1

    .line 338
    neg-int v1, v1

    .line 339
    invoke-static {v8, v0, v1}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 340
    .line 341
    .line 342
    iget v0, v2, Lׅ/mu;->X:I

    .line 343
    .line 344
    neg-int v0, v0

    .line 345
    invoke-static {v9, v8, v0}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 346
    .line 347
    .line 348
    return-void

    .line 349
    :cond_d
    instance-of v1, v0, Lׅ/ec;

    .line 350
    .line 351
    if-nez v1, :cond_1a

    .line 352
    .line 353
    iget-object v1, v0, Lׅ/hp;->j:Lׅ/hp;

    .line 354
    .line 355
    if-eqz v1, :cond_1a

    .line 356
    .line 357
    const/4 v1, 0x7

    .line 358
    invoke-virtual {v0, v1}, Lׅ/hp;->х(I)Lׅ/uo;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    iget-object v0, v0, Lׅ/uo;->A:Lׅ/uo;

    .line 363
    .line 364
    if-nez v0, :cond_1a

    .line 365
    .line 366
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 367
    .line 368
    iget-object v1, v0, Lׅ/hp;->j:Lׅ/hp;

    .line 369
    .line 370
    iget-object v1, v1, Lׅ/hp;->A:Lׅ/ub0;

    .line 371
    .line 372
    iget-object v1, v1, Lׅ/ca2;->x:Lׅ/mu;

    .line 373
    .line 374
    invoke-virtual {v0}, Lׅ/hp;->К()I

    .line 375
    .line 376
    .line 377
    move-result v0

    .line 378
    invoke-static {v9, v1, v0}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 379
    .line 380
    .line 381
    iget v0, v2, Lׅ/mu;->X:I

    .line 382
    .line 383
    invoke-static {v8, v9, v0}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 384
    .line 385
    .line 386
    return-void

    .line 387
    :cond_e
    iget v0, p0, Lׅ/ca2;->A:I

    .line 388
    .line 389
    if-ne v0, v4, :cond_15

    .line 390
    .line 391
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 392
    .line 393
    iget v10, v0, Lׅ/hp;->у:I

    .line 394
    .line 395
    iget-object v11, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 396
    .line 397
    const/4 v12, 0x2

    .line 398
    if-eq v10, v12, :cond_13

    .line 399
    .line 400
    if-eq v10, v4, :cond_f

    .line 401
    .line 402
    goto/16 :goto_1

    .line 403
    .line 404
    :cond_f
    iget v10, v0, Lׅ/hp;->К:I

    .line 405
    .line 406
    if-ne v10, v4, :cond_12

    .line 407
    .line 408
    iput-object p0, v9, Lׅ/mu;->В:Lׅ/ca2;

    .line 409
    .line 410
    iput-object p0, v8, Lׅ/mu;->В:Lׅ/ca2;

    .line 411
    .line 412
    iget-object v4, v11, Lׅ/ca2;->x:Lׅ/mu;

    .line 413
    .line 414
    iput-object p0, v4, Lׅ/mu;->В:Lׅ/ca2;

    .line 415
    .line 416
    iget-object v4, v11, Lׅ/ca2;->y:Lׅ/mu;

    .line 417
    .line 418
    iput-object p0, v4, Lׅ/mu;->В:Lׅ/ca2;

    .line 419
    .line 420
    iput-object p0, v2, Lׅ/mu;->В:Lׅ/ca2;

    .line 421
    .line 422
    invoke-virtual {v0}, Lׅ/hp;->P()Z

    .line 423
    .line 424
    .line 425
    move-result v0

    .line 426
    if-eqz v0, :cond_10

    .line 427
    .line 428
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 429
    .line 430
    iget-object v0, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 431
    .line 432
    iget-object v0, v0, Lׅ/ca2;->х:Lׅ/kv;

    .line 433
    .line 434
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 438
    .line 439
    iget-object v0, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 440
    .line 441
    iget-object v0, v0, Lׅ/ca2;->х:Lׅ/kv;

    .line 442
    .line 443
    iget-object v0, v0, Lׅ/mu;->К:Ljava/util/ArrayList;

    .line 444
    .line 445
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 449
    .line 450
    iget-object v0, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 451
    .line 452
    iget-object v1, v0, Lׅ/ca2;->х:Lׅ/kv;

    .line 453
    .line 454
    iput-object p0, v1, Lׅ/mu;->В:Lׅ/ca2;

    .line 455
    .line 456
    iget-object v0, v0, Lׅ/ca2;->x:Lׅ/mu;

    .line 457
    .line 458
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 459
    .line 460
    .line 461
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 462
    .line 463
    iget-object v0, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 464
    .line 465
    iget-object v0, v0, Lׅ/ca2;->y:Lׅ/mu;

    .line 466
    .line 467
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 471
    .line 472
    iget-object v0, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 473
    .line 474
    iget-object v0, v0, Lׅ/ca2;->x:Lׅ/mu;

    .line 475
    .line 476
    iget-object v0, v0, Lׅ/mu;->К:Ljava/util/ArrayList;

    .line 477
    .line 478
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 482
    .line 483
    iget-object v0, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 484
    .line 485
    iget-object v0, v0, Lׅ/ca2;->y:Lׅ/mu;

    .line 486
    .line 487
    iget-object v0, v0, Lׅ/mu;->К:Ljava/util/ArrayList;

    .line 488
    .line 489
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    goto/16 :goto_1

    .line 493
    .line 494
    :cond_10
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 495
    .line 496
    invoke-virtual {v0}, Lׅ/hp;->Р()Z

    .line 497
    .line 498
    .line 499
    move-result v0

    .line 500
    if-eqz v0, :cond_11

    .line 501
    .line 502
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 503
    .line 504
    iget-object v0, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 505
    .line 506
    iget-object v0, v0, Lׅ/ca2;->х:Lׅ/kv;

    .line 507
    .line 508
    iget-object v0, v0, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 509
    .line 510
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 511
    .line 512
    .line 513
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 514
    .line 515
    iget-object v0, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 516
    .line 517
    iget-object v0, v0, Lׅ/ca2;->х:Lׅ/kv;

    .line 518
    .line 519
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 520
    .line 521
    .line 522
    goto :goto_1

    .line 523
    :cond_11
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 524
    .line 525
    iget-object v0, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 526
    .line 527
    iget-object v0, v0, Lׅ/ca2;->х:Lׅ/kv;

    .line 528
    .line 529
    iget-object v0, v0, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 530
    .line 531
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 532
    .line 533
    .line 534
    goto :goto_1

    .line 535
    :cond_12
    iget-object v0, v11, Lׅ/ca2;->х:Lׅ/kv;

    .line 536
    .line 537
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 538
    .line 539
    .line 540
    iget-object v0, v0, Lׅ/mu;->К:Ljava/util/ArrayList;

    .line 541
    .line 542
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 543
    .line 544
    .line 545
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 546
    .line 547
    iget-object v0, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 548
    .line 549
    iget-object v0, v0, Lׅ/ca2;->x:Lׅ/mu;

    .line 550
    .line 551
    iget-object v0, v0, Lׅ/mu;->К:Ljava/util/ArrayList;

    .line 552
    .line 553
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 554
    .line 555
    .line 556
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 557
    .line 558
    iget-object v0, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 559
    .line 560
    iget-object v0, v0, Lׅ/ca2;->y:Lׅ/mu;

    .line 561
    .line 562
    iget-object v0, v0, Lׅ/mu;->К:Ljava/util/ArrayList;

    .line 563
    .line 564
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 565
    .line 566
    .line 567
    iput-boolean v6, v2, Lׅ/mu;->B:Z

    .line 568
    .line 569
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 570
    .line 571
    .line 572
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 573
    .line 574
    .line 575
    iget-object v0, v9, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 576
    .line 577
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    iget-object v0, v8, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 581
    .line 582
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    goto :goto_1

    .line 586
    :cond_13
    iget-object v0, v0, Lׅ/hp;->j:Lׅ/hp;

    .line 587
    .line 588
    if-nez v0, :cond_14

    .line 589
    .line 590
    goto :goto_1

    .line 591
    :cond_14
    iget-object v0, v0, Lׅ/hp;->х:Lׅ/b72;

    .line 592
    .line 593
    iget-object v0, v0, Lׅ/ca2;->х:Lׅ/kv;

    .line 594
    .line 595
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 596
    .line 597
    .line 598
    iget-object v0, v0, Lׅ/mu;->К:Ljava/util/ArrayList;

    .line 599
    .line 600
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 601
    .line 602
    .line 603
    iput-boolean v6, v2, Lׅ/mu;->B:Z

    .line 604
    .line 605
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 606
    .line 607
    .line 608
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 609
    .line 610
    .line 611
    :cond_15
    :goto_1
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 612
    .line 613
    iget-object v1, v0, Lׅ/hp;->g:[Lׅ/uo;

    .line 614
    .line 615
    aget-object v3, v1, v7

    .line 616
    .line 617
    iget-object v4, v3, Lׅ/uo;->A:Lׅ/uo;

    .line 618
    .line 619
    if-eqz v4, :cond_17

    .line 620
    .line 621
    aget-object v10, v1, v6

    .line 622
    .line 623
    iget-object v10, v10, Lׅ/uo;->A:Lׅ/uo;

    .line 624
    .line 625
    if-eqz v10, :cond_17

    .line 626
    .line 627
    invoke-virtual {v0}, Lׅ/hp;->Р()Z

    .line 628
    .line 629
    .line 630
    move-result v0

    .line 631
    if-eqz v0, :cond_16

    .line 632
    .line 633
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 634
    .line 635
    iget-object v0, v0, Lׅ/hp;->g:[Lׅ/uo;

    .line 636
    .line 637
    aget-object v0, v0, v7

    .line 638
    .line 639
    invoke-virtual {v0}, Lׅ/uo;->B()I

    .line 640
    .line 641
    .line 642
    move-result v0

    .line 643
    iput v0, v9, Lׅ/mu;->Х:I

    .line 644
    .line 645
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 646
    .line 647
    iget-object v0, v0, Lׅ/hp;->g:[Lׅ/uo;

    .line 648
    .line 649
    aget-object v0, v0, v6

    .line 650
    .line 651
    invoke-virtual {v0}, Lׅ/uo;->B()I

    .line 652
    .line 653
    .line 654
    move-result v0

    .line 655
    neg-int v0, v0

    .line 656
    iput v0, v8, Lׅ/mu;->Х:I

    .line 657
    .line 658
    return-void

    .line 659
    :cond_16
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 660
    .line 661
    iget-object v0, v0, Lׅ/hp;->g:[Lׅ/uo;

    .line 662
    .line 663
    aget-object v0, v0, v7

    .line 664
    .line 665
    invoke-static {v0}, Lׅ/ca2;->x(Lׅ/uo;)Lׅ/mu;

    .line 666
    .line 667
    .line 668
    move-result-object v0

    .line 669
    iget-object v1, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 670
    .line 671
    iget-object v1, v1, Lׅ/hp;->g:[Lׅ/uo;

    .line 672
    .line 673
    aget-object v1, v1, v6

    .line 674
    .line 675
    invoke-static {v1}, Lׅ/ca2;->x(Lׅ/uo;)Lׅ/mu;

    .line 676
    .line 677
    .line 678
    move-result-object v1

    .line 679
    invoke-virtual {v0, p0}, Lׅ/mu;->B(Lׅ/ca2;)V

    .line 680
    .line 681
    .line 682
    invoke-virtual {v1, p0}, Lׅ/mu;->B(Lׅ/ca2;)V

    .line 683
    .line 684
    .line 685
    iput v5, p0, Lׅ/ca2;->у:I

    .line 686
    .line 687
    return-void

    .line 688
    :cond_17
    if-eqz v4, :cond_18

    .line 689
    .line 690
    invoke-static {v3}, Lׅ/ca2;->x(Lׅ/uo;)Lׅ/mu;

    .line 691
    .line 692
    .line 693
    move-result-object v0

    .line 694
    if-eqz v0, :cond_1a

    .line 695
    .line 696
    iget-object v1, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 697
    .line 698
    iget-object v1, v1, Lׅ/hp;->g:[Lׅ/uo;

    .line 699
    .line 700
    aget-object v1, v1, v7

    .line 701
    .line 702
    invoke-virtual {v1}, Lׅ/uo;->B()I

    .line 703
    .line 704
    .line 705
    move-result v1

    .line 706
    invoke-static {v9, v0, v1}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 707
    .line 708
    .line 709
    invoke-virtual {p0, v8, v9, v6, v2}, Lׅ/ca2;->А(Lׅ/mu;Lׅ/mu;ILׅ/kv;)V

    .line 710
    .line 711
    .line 712
    return-void

    .line 713
    :cond_18
    aget-object v1, v1, v6

    .line 714
    .line 715
    iget-object v3, v1, Lׅ/uo;->A:Lׅ/uo;

    .line 716
    .line 717
    if-eqz v3, :cond_19

    .line 718
    .line 719
    invoke-static {v1}, Lׅ/ca2;->x(Lׅ/uo;)Lׅ/mu;

    .line 720
    .line 721
    .line 722
    move-result-object v0

    .line 723
    if-eqz v0, :cond_1a

    .line 724
    .line 725
    iget-object v1, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 726
    .line 727
    iget-object v1, v1, Lׅ/hp;->g:[Lׅ/uo;

    .line 728
    .line 729
    aget-object v1, v1, v6

    .line 730
    .line 731
    invoke-virtual {v1}, Lׅ/uo;->B()I

    .line 732
    .line 733
    .line 734
    move-result v1

    .line 735
    neg-int v1, v1

    .line 736
    invoke-static {v8, v0, v1}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 737
    .line 738
    .line 739
    const/4 v0, -0x1

    .line 740
    invoke-virtual {p0, v9, v8, v0, v2}, Lׅ/ca2;->А(Lׅ/mu;Lׅ/mu;ILׅ/kv;)V

    .line 741
    .line 742
    .line 743
    return-void

    .line 744
    :cond_19
    instance-of v1, v0, Lׅ/ec;

    .line 745
    .line 746
    if-nez v1, :cond_1a

    .line 747
    .line 748
    iget-object v1, v0, Lׅ/hp;->j:Lׅ/hp;

    .line 749
    .line 750
    if-eqz v1, :cond_1a

    .line 751
    .line 752
    iget-object v1, v1, Lׅ/hp;->A:Lׅ/ub0;

    .line 753
    .line 754
    iget-object v1, v1, Lׅ/ca2;->x:Lׅ/mu;

    .line 755
    .line 756
    invoke-virtual {v0}, Lׅ/hp;->К()I

    .line 757
    .line 758
    .line 759
    move-result v0

    .line 760
    invoke-static {v9, v1, v0}, Lׅ/ca2;->B(Lׅ/mu;Lׅ/mu;I)V

    .line 761
    .line 762
    .line 763
    invoke-virtual {p0, v8, v9, v6, v2}, Lׅ/ca2;->А(Lׅ/mu;Lׅ/mu;ILׅ/kv;)V

    .line 764
    .line 765
    .line 766
    :cond_1a
    return-void
.end method

.method public final H()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/ca2;->X:Z

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/ca2;->x:Lׅ/mu;

    .line 5
    .line 6
    invoke-virtual {v1}, Lׅ/mu;->А()V

    .line 7
    .line 8
    .line 9
    iput-boolean v0, v1, Lׅ/mu;->у:Z

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/ca2;->y:Lׅ/mu;

    .line 12
    .line 13
    invoke-virtual {v1}, Lׅ/mu;->А()V

    .line 14
    .line 15
    .line 16
    iput-boolean v0, v1, Lׅ/mu;->у:Z

    .line 17
    .line 18
    iget-object v1, p0, Lׅ/ca2;->х:Lׅ/kv;

    .line 19
    .line 20
    iput-boolean v0, v1, Lׅ/mu;->у:Z

    .line 21
    .line 22
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "HorizontalRun "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 9
    .line 10
    iget-object v1, v1, Lׅ/hp;->E:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public final В(Lׅ/ku;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/ca2;->у:I

    .line 4
    .line 5
    invoke-static {v1}, Lׅ/fw1;->с(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x3

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eq v1, v2, :cond_26

    .line 12
    .line 13
    iget-object v1, v0, Lׅ/ca2;->х:Lׅ/kv;

    .line 14
    .line 15
    iget-boolean v4, v1, Lׅ/mu;->у:Z

    .line 16
    .line 17
    const/high16 v5, 0x3f000000    # 0.5f

    .line 18
    .line 19
    const/4 v6, 0x1

    .line 20
    iget-object v7, v0, Lׅ/ca2;->x:Lׅ/mu;

    .line 21
    .line 22
    iget-object v8, v0, Lׅ/ca2;->y:Lׅ/mu;

    .line 23
    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    iget v4, v0, Lׅ/ca2;->A:I

    .line 27
    .line 28
    if-ne v4, v2, :cond_0

    .line 29
    .line 30
    iget-object v4, v0, Lׅ/ca2;->B:Lׅ/hp;

    .line 31
    .line 32
    iget v9, v4, Lׅ/hp;->у:I

    .line 33
    .line 34
    iget-object v10, v4, Lׅ/hp;->х:Lׅ/b72;

    .line 35
    .line 36
    const/4 v11, 0x2

    .line 37
    if-eq v9, v11, :cond_1c

    .line 38
    .line 39
    if-eq v9, v2, :cond_1

    .line 40
    .line 41
    :cond_0
    :goto_0
    const/high16 p1, 0x3f000000    # 0.5f

    .line 42
    .line 43
    goto/16 :goto_a

    .line 44
    .line 45
    :cond_1
    iget v9, v4, Lׅ/hp;->К:I

    .line 46
    .line 47
    const/4 v11, -0x1

    .line 48
    if-eqz v9, :cond_6

    .line 49
    .line 50
    if-ne v9, v2, :cond_2

    .line 51
    .line 52
    goto :goto_4

    .line 53
    :cond_2
    iget v9, v4, Lׅ/hp;->n:I

    .line 54
    .line 55
    if-eq v9, v11, :cond_5

    .line 56
    .line 57
    if-eqz v9, :cond_4

    .line 58
    .line 59
    if-eq v9, v6, :cond_3

    .line 60
    .line 61
    const/4 v4, 0x0

    .line 62
    goto :goto_3

    .line 63
    :cond_3
    iget-object v9, v10, Lׅ/ca2;->х:Lׅ/kv;

    .line 64
    .line 65
    iget v9, v9, Lׅ/mu;->X:I

    .line 66
    .line 67
    int-to-float v9, v9

    .line 68
    iget v4, v4, Lׅ/hp;->m:F

    .line 69
    .line 70
    :goto_1
    mul-float v9, v9, v4

    .line 71
    .line 72
    :goto_2
    add-float/2addr v9, v5

    .line 73
    float-to-int v4, v9

    .line 74
    goto :goto_3

    .line 75
    :cond_4
    iget-object v9, v10, Lׅ/ca2;->х:Lׅ/kv;

    .line 76
    .line 77
    iget v9, v9, Lׅ/mu;->X:I

    .line 78
    .line 79
    int-to-float v9, v9

    .line 80
    iget v4, v4, Lׅ/hp;->m:F

    .line 81
    .line 82
    div-float/2addr v9, v4

    .line 83
    goto :goto_2

    .line 84
    :cond_5
    iget-object v9, v10, Lׅ/ca2;->х:Lׅ/kv;

    .line 85
    .line 86
    iget v9, v9, Lׅ/mu;->X:I

    .line 87
    .line 88
    int-to-float v9, v9

    .line 89
    iget v4, v4, Lׅ/hp;->m:F

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :goto_3
    invoke-virtual {v1, v4}, Lׅ/kv;->A(I)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_6
    :goto_4
    iget-object v9, v10, Lׅ/ca2;->x:Lׅ/mu;

    .line 97
    .line 98
    iget-object v10, v10, Lׅ/ca2;->y:Lׅ/mu;

    .line 99
    .line 100
    iget-object v12, v4, Lׅ/hp;->С:Lׅ/uo;

    .line 101
    .line 102
    iget-object v12, v12, Lׅ/uo;->A:Lׅ/uo;

    .line 103
    .line 104
    if-eqz v12, :cond_7

    .line 105
    .line 106
    const/4 v12, 0x1

    .line 107
    goto :goto_5

    .line 108
    :cond_7
    const/4 v12, 0x0

    .line 109
    :goto_5
    iget-object v13, v4, Lׅ/hp;->c:Lׅ/uo;

    .line 110
    .line 111
    iget-object v13, v13, Lׅ/uo;->A:Lׅ/uo;

    .line 112
    .line 113
    if-eqz v13, :cond_8

    .line 114
    .line 115
    const/4 v13, 0x1

    .line 116
    goto :goto_6

    .line 117
    :cond_8
    const/4 v13, 0x0

    .line 118
    :goto_6
    iget-object v14, v4, Lׅ/hp;->с:Lׅ/uo;

    .line 119
    .line 120
    iget-object v14, v14, Lׅ/uo;->A:Lׅ/uo;

    .line 121
    .line 122
    if-eqz v14, :cond_9

    .line 123
    .line 124
    const/4 v14, 0x1

    .line 125
    goto :goto_7

    .line 126
    :cond_9
    const/4 v14, 0x0

    .line 127
    :goto_7
    iget-object v15, v4, Lׅ/hp;->a:Lׅ/uo;

    .line 128
    .line 129
    iget-object v15, v15, Lׅ/uo;->A:Lׅ/uo;

    .line 130
    .line 131
    if-eqz v15, :cond_a

    .line 132
    .line 133
    const/4 v15, 0x1

    .line 134
    :goto_8
    const/high16 p1, 0x3f000000    # 0.5f

    .line 135
    .line 136
    goto :goto_9

    .line 137
    :cond_a
    const/4 v15, 0x0

    .line 138
    goto :goto_8

    .line 139
    :goto_9
    iget v5, v4, Lׅ/hp;->n:I

    .line 140
    .line 141
    if-eqz v12, :cond_10

    .line 142
    .line 143
    if-eqz v13, :cond_10

    .line 144
    .line 145
    if-eqz v14, :cond_10

    .line 146
    .line 147
    if-eqz v15, :cond_10

    .line 148
    .line 149
    iget v4, v4, Lׅ/hp;->m:F

    .line 150
    .line 151
    iget-boolean v11, v9, Lׅ/mu;->у:Z

    .line 152
    .line 153
    iget-object v12, v9, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 154
    .line 155
    sget-object v16, Lׅ/ub0;->К:[I

    .line 156
    .line 157
    if-eqz v11, :cond_c

    .line 158
    .line 159
    iget-boolean v11, v10, Lׅ/mu;->у:Z

    .line 160
    .line 161
    if-eqz v11, :cond_c

    .line 162
    .line 163
    iget-boolean v2, v7, Lׅ/mu;->А:Z

    .line 164
    .line 165
    if-eqz v2, :cond_25

    .line 166
    .line 167
    iget-boolean v2, v8, Lׅ/mu;->А:Z

    .line 168
    .line 169
    if-nez v2, :cond_b

    .line 170
    .line 171
    goto/16 :goto_c

    .line 172
    .line 173
    :cond_b
    iget-object v2, v7, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 174
    .line 175
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    check-cast v2, Lׅ/mu;

    .line 180
    .line 181
    iget v2, v2, Lׅ/mu;->X:I

    .line 182
    .line 183
    iget v7, v7, Lׅ/mu;->Х:I

    .line 184
    .line 185
    add-int v17, v2, v7

    .line 186
    .line 187
    iget-object v2, v8, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 188
    .line 189
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    check-cast v2, Lׅ/mu;

    .line 194
    .line 195
    iget v2, v2, Lׅ/mu;->X:I

    .line 196
    .line 197
    iget v7, v8, Lׅ/mu;->Х:I

    .line 198
    .line 199
    sub-int v18, v2, v7

    .line 200
    .line 201
    iget v2, v9, Lׅ/mu;->X:I

    .line 202
    .line 203
    iget v7, v9, Lׅ/mu;->Х:I

    .line 204
    .line 205
    add-int v19, v2, v7

    .line 206
    .line 207
    iget v2, v10, Lׅ/mu;->X:I

    .line 208
    .line 209
    iget v7, v10, Lׅ/mu;->Х:I

    .line 210
    .line 211
    sub-int v20, v2, v7

    .line 212
    .line 213
    move/from16 v21, v4

    .line 214
    .line 215
    move/from16 v22, v5

    .line 216
    .line 217
    invoke-static/range {v16 .. v22}, Lׅ/ub0;->Н([IIIIIFI)V

    .line 218
    .line 219
    .line 220
    aget v2, v16, v3

    .line 221
    .line 222
    invoke-virtual {v1, v2}, Lׅ/kv;->A(I)V

    .line 223
    .line 224
    .line 225
    iget-object v1, v0, Lׅ/ca2;->B:Lׅ/hp;

    .line 226
    .line 227
    iget-object v1, v1, Lׅ/hp;->х:Lׅ/b72;

    .line 228
    .line 229
    iget-object v1, v1, Lׅ/ca2;->х:Lׅ/kv;

    .line 230
    .line 231
    aget v2, v16, v6

    .line 232
    .line 233
    invoke-virtual {v1, v2}, Lׅ/kv;->A(I)V

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :cond_c
    move/from16 v21, v4

    .line 238
    .line 239
    move/from16 v22, v5

    .line 240
    .line 241
    iget-boolean v4, v7, Lׅ/mu;->у:Z

    .line 242
    .line 243
    if-eqz v4, :cond_e

    .line 244
    .line 245
    iget-boolean v4, v8, Lׅ/mu;->у:Z

    .line 246
    .line 247
    if-eqz v4, :cond_e

    .line 248
    .line 249
    iget-boolean v4, v9, Lׅ/mu;->А:Z

    .line 250
    .line 251
    if-eqz v4, :cond_25

    .line 252
    .line 253
    iget-boolean v4, v10, Lׅ/mu;->А:Z

    .line 254
    .line 255
    if-nez v4, :cond_d

    .line 256
    .line 257
    goto/16 :goto_c

    .line 258
    .line 259
    :cond_d
    iget v4, v7, Lׅ/mu;->X:I

    .line 260
    .line 261
    iget v5, v7, Lׅ/mu;->Х:I

    .line 262
    .line 263
    add-int v17, v4, v5

    .line 264
    .line 265
    iget v4, v8, Lׅ/mu;->X:I

    .line 266
    .line 267
    iget v5, v8, Lׅ/mu;->Х:I

    .line 268
    .line 269
    sub-int v18, v4, v5

    .line 270
    .line 271
    invoke-virtual {v12, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    check-cast v4, Lׅ/mu;

    .line 276
    .line 277
    iget v4, v4, Lׅ/mu;->X:I

    .line 278
    .line 279
    iget v5, v9, Lׅ/mu;->Х:I

    .line 280
    .line 281
    add-int v19, v4, v5

    .line 282
    .line 283
    iget-object v4, v10, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 284
    .line 285
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v4

    .line 289
    check-cast v4, Lׅ/mu;

    .line 290
    .line 291
    iget v4, v4, Lׅ/mu;->X:I

    .line 292
    .line 293
    iget v5, v10, Lׅ/mu;->Х:I

    .line 294
    .line 295
    sub-int v20, v4, v5

    .line 296
    .line 297
    invoke-static/range {v16 .. v22}, Lׅ/ub0;->Н([IIIIIFI)V

    .line 298
    .line 299
    .line 300
    aget v4, v16, v3

    .line 301
    .line 302
    invoke-virtual {v1, v4}, Lׅ/kv;->A(I)V

    .line 303
    .line 304
    .line 305
    iget-object v4, v0, Lׅ/ca2;->B:Lׅ/hp;

    .line 306
    .line 307
    iget-object v4, v4, Lׅ/hp;->х:Lׅ/b72;

    .line 308
    .line 309
    iget-object v4, v4, Lׅ/ca2;->х:Lׅ/kv;

    .line 310
    .line 311
    aget v5, v16, v6

    .line 312
    .line 313
    invoke-virtual {v4, v5}, Lׅ/kv;->A(I)V

    .line 314
    .line 315
    .line 316
    :cond_e
    iget-boolean v4, v7, Lׅ/mu;->А:Z

    .line 317
    .line 318
    if-eqz v4, :cond_25

    .line 319
    .line 320
    iget-boolean v4, v8, Lׅ/mu;->А:Z

    .line 321
    .line 322
    if-eqz v4, :cond_25

    .line 323
    .line 324
    iget-boolean v4, v9, Lׅ/mu;->А:Z

    .line 325
    .line 326
    if-eqz v4, :cond_25

    .line 327
    .line 328
    iget-boolean v4, v10, Lׅ/mu;->А:Z

    .line 329
    .line 330
    if-nez v4, :cond_f

    .line 331
    .line 332
    goto/16 :goto_c

    .line 333
    .line 334
    :cond_f
    iget-object v4, v7, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 335
    .line 336
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    check-cast v4, Lׅ/mu;

    .line 341
    .line 342
    iget v4, v4, Lׅ/mu;->X:I

    .line 343
    .line 344
    iget v5, v7, Lׅ/mu;->Х:I

    .line 345
    .line 346
    add-int v17, v4, v5

    .line 347
    .line 348
    iget-object v4, v8, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 349
    .line 350
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v4

    .line 354
    check-cast v4, Lׅ/mu;

    .line 355
    .line 356
    iget v4, v4, Lׅ/mu;->X:I

    .line 357
    .line 358
    iget v5, v8, Lׅ/mu;->Х:I

    .line 359
    .line 360
    sub-int v18, v4, v5

    .line 361
    .line 362
    invoke-virtual {v12, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v4

    .line 366
    check-cast v4, Lׅ/mu;

    .line 367
    .line 368
    iget v4, v4, Lׅ/mu;->X:I

    .line 369
    .line 370
    iget v5, v9, Lׅ/mu;->Х:I

    .line 371
    .line 372
    add-int v19, v4, v5

    .line 373
    .line 374
    iget-object v4, v10, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 375
    .line 376
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v4

    .line 380
    check-cast v4, Lׅ/mu;

    .line 381
    .line 382
    iget v4, v4, Lׅ/mu;->X:I

    .line 383
    .line 384
    iget v5, v10, Lׅ/mu;->Х:I

    .line 385
    .line 386
    sub-int v20, v4, v5

    .line 387
    .line 388
    invoke-static/range {v16 .. v22}, Lׅ/ub0;->Н([IIIIIFI)V

    .line 389
    .line 390
    .line 391
    aget v4, v16, v3

    .line 392
    .line 393
    invoke-virtual {v1, v4}, Lׅ/kv;->A(I)V

    .line 394
    .line 395
    .line 396
    iget-object v4, v0, Lׅ/ca2;->B:Lׅ/hp;

    .line 397
    .line 398
    iget-object v4, v4, Lׅ/hp;->х:Lׅ/b72;

    .line 399
    .line 400
    iget-object v4, v4, Lׅ/ca2;->х:Lׅ/kv;

    .line 401
    .line 402
    aget v5, v16, v6

    .line 403
    .line 404
    invoke-virtual {v4, v5}, Lׅ/kv;->A(I)V

    .line 405
    .line 406
    .line 407
    goto/16 :goto_a

    .line 408
    .line 409
    :cond_10
    if-eqz v12, :cond_16

    .line 410
    .line 411
    if-eqz v14, :cond_16

    .line 412
    .line 413
    iget-boolean v9, v7, Lׅ/mu;->А:Z

    .line 414
    .line 415
    if-eqz v9, :cond_25

    .line 416
    .line 417
    iget-boolean v9, v8, Lׅ/mu;->А:Z

    .line 418
    .line 419
    if-nez v9, :cond_11

    .line 420
    .line 421
    goto/16 :goto_c

    .line 422
    .line 423
    :cond_11
    iget v4, v4, Lׅ/hp;->m:F

    .line 424
    .line 425
    iget-object v9, v7, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 426
    .line 427
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v9

    .line 431
    check-cast v9, Lׅ/mu;

    .line 432
    .line 433
    iget v9, v9, Lׅ/mu;->X:I

    .line 434
    .line 435
    iget v10, v7, Lׅ/mu;->Х:I

    .line 436
    .line 437
    add-int/2addr v9, v10

    .line 438
    iget-object v10, v8, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 439
    .line 440
    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v10

    .line 444
    check-cast v10, Lׅ/mu;

    .line 445
    .line 446
    iget v10, v10, Lׅ/mu;->X:I

    .line 447
    .line 448
    iget v12, v8, Lׅ/mu;->Х:I

    .line 449
    .line 450
    sub-int/2addr v10, v12

    .line 451
    if-eq v5, v11, :cond_14

    .line 452
    .line 453
    if-eqz v5, :cond_14

    .line 454
    .line 455
    if-eq v5, v6, :cond_12

    .line 456
    .line 457
    goto/16 :goto_a

    .line 458
    .line 459
    :cond_12
    sub-int/2addr v10, v9

    .line 460
    invoke-virtual {v0, v10, v3}, Lׅ/ca2;->X(II)I

    .line 461
    .line 462
    .line 463
    move-result v5

    .line 464
    int-to-float v9, v5

    .line 465
    div-float/2addr v9, v4

    .line 466
    add-float v9, v9, p1

    .line 467
    .line 468
    float-to-int v9, v9

    .line 469
    invoke-virtual {v0, v9, v6}, Lׅ/ca2;->X(II)I

    .line 470
    .line 471
    .line 472
    move-result v10

    .line 473
    if-eq v9, v10, :cond_13

    .line 474
    .line 475
    int-to-float v5, v10

    .line 476
    mul-float v5, v5, v4

    .line 477
    .line 478
    add-float v5, v5, p1

    .line 479
    .line 480
    float-to-int v5, v5

    .line 481
    :cond_13
    invoke-virtual {v1, v5}, Lׅ/kv;->A(I)V

    .line 482
    .line 483
    .line 484
    iget-object v4, v0, Lׅ/ca2;->B:Lׅ/hp;

    .line 485
    .line 486
    iget-object v4, v4, Lׅ/hp;->х:Lׅ/b72;

    .line 487
    .line 488
    iget-object v4, v4, Lׅ/ca2;->х:Lׅ/kv;

    .line 489
    .line 490
    invoke-virtual {v4, v10}, Lׅ/kv;->A(I)V

    .line 491
    .line 492
    .line 493
    goto/16 :goto_a

    .line 494
    .line 495
    :cond_14
    sub-int/2addr v10, v9

    .line 496
    invoke-virtual {v0, v10, v3}, Lׅ/ca2;->X(II)I

    .line 497
    .line 498
    .line 499
    move-result v5

    .line 500
    int-to-float v9, v5

    .line 501
    mul-float v9, v9, v4

    .line 502
    .line 503
    add-float v9, v9, p1

    .line 504
    .line 505
    float-to-int v9, v9

    .line 506
    invoke-virtual {v0, v9, v6}, Lׅ/ca2;->X(II)I

    .line 507
    .line 508
    .line 509
    move-result v10

    .line 510
    if-eq v9, v10, :cond_15

    .line 511
    .line 512
    int-to-float v5, v10

    .line 513
    div-float/2addr v5, v4

    .line 514
    add-float v5, v5, p1

    .line 515
    .line 516
    float-to-int v5, v5

    .line 517
    :cond_15
    invoke-virtual {v1, v5}, Lׅ/kv;->A(I)V

    .line 518
    .line 519
    .line 520
    iget-object v4, v0, Lׅ/ca2;->B:Lׅ/hp;

    .line 521
    .line 522
    iget-object v4, v4, Lׅ/hp;->х:Lׅ/b72;

    .line 523
    .line 524
    iget-object v4, v4, Lׅ/ca2;->х:Lׅ/kv;

    .line 525
    .line 526
    invoke-virtual {v4, v10}, Lׅ/kv;->A(I)V

    .line 527
    .line 528
    .line 529
    goto/16 :goto_a

    .line 530
    .line 531
    :cond_16
    if-eqz v13, :cond_1d

    .line 532
    .line 533
    if-eqz v15, :cond_1d

    .line 534
    .line 535
    iget-boolean v12, v9, Lׅ/mu;->А:Z

    .line 536
    .line 537
    if-eqz v12, :cond_25

    .line 538
    .line 539
    iget-boolean v12, v10, Lׅ/mu;->А:Z

    .line 540
    .line 541
    if-nez v12, :cond_17

    .line 542
    .line 543
    goto/16 :goto_c

    .line 544
    .line 545
    :cond_17
    iget v4, v4, Lׅ/hp;->m:F

    .line 546
    .line 547
    iget-object v12, v9, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 548
    .line 549
    invoke-virtual {v12, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v12

    .line 553
    check-cast v12, Lׅ/mu;

    .line 554
    .line 555
    iget v12, v12, Lׅ/mu;->X:I

    .line 556
    .line 557
    iget v9, v9, Lׅ/mu;->Х:I

    .line 558
    .line 559
    add-int/2addr v12, v9

    .line 560
    iget-object v9, v10, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 561
    .line 562
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v9

    .line 566
    check-cast v9, Lׅ/mu;

    .line 567
    .line 568
    iget v9, v9, Lׅ/mu;->X:I

    .line 569
    .line 570
    iget v10, v10, Lׅ/mu;->Х:I

    .line 571
    .line 572
    sub-int/2addr v9, v10

    .line 573
    if-eq v5, v11, :cond_1a

    .line 574
    .line 575
    if-eqz v5, :cond_18

    .line 576
    .line 577
    if-eq v5, v6, :cond_1a

    .line 578
    .line 579
    goto :goto_a

    .line 580
    :cond_18
    sub-int/2addr v9, v12

    .line 581
    invoke-virtual {v0, v9, v6}, Lׅ/ca2;->X(II)I

    .line 582
    .line 583
    .line 584
    move-result v5

    .line 585
    int-to-float v9, v5

    .line 586
    mul-float v9, v9, v4

    .line 587
    .line 588
    add-float v9, v9, p1

    .line 589
    .line 590
    float-to-int v9, v9

    .line 591
    invoke-virtual {v0, v9, v3}, Lׅ/ca2;->X(II)I

    .line 592
    .line 593
    .line 594
    move-result v10

    .line 595
    if-eq v9, v10, :cond_19

    .line 596
    .line 597
    int-to-float v5, v10

    .line 598
    div-float/2addr v5, v4

    .line 599
    add-float v5, v5, p1

    .line 600
    .line 601
    float-to-int v5, v5

    .line 602
    :cond_19
    invoke-virtual {v1, v10}, Lׅ/kv;->A(I)V

    .line 603
    .line 604
    .line 605
    iget-object v4, v0, Lׅ/ca2;->B:Lׅ/hp;

    .line 606
    .line 607
    iget-object v4, v4, Lׅ/hp;->х:Lׅ/b72;

    .line 608
    .line 609
    iget-object v4, v4, Lׅ/ca2;->х:Lׅ/kv;

    .line 610
    .line 611
    invoke-virtual {v4, v5}, Lׅ/kv;->A(I)V

    .line 612
    .line 613
    .line 614
    goto :goto_a

    .line 615
    :cond_1a
    sub-int/2addr v9, v12

    .line 616
    invoke-virtual {v0, v9, v6}, Lׅ/ca2;->X(II)I

    .line 617
    .line 618
    .line 619
    move-result v5

    .line 620
    int-to-float v9, v5

    .line 621
    div-float/2addr v9, v4

    .line 622
    add-float v9, v9, p1

    .line 623
    .line 624
    float-to-int v9, v9

    .line 625
    invoke-virtual {v0, v9, v3}, Lׅ/ca2;->X(II)I

    .line 626
    .line 627
    .line 628
    move-result v10

    .line 629
    if-eq v9, v10, :cond_1b

    .line 630
    .line 631
    int-to-float v5, v10

    .line 632
    mul-float v5, v5, v4

    .line 633
    .line 634
    add-float v5, v5, p1

    .line 635
    .line 636
    float-to-int v5, v5

    .line 637
    :cond_1b
    invoke-virtual {v1, v10}, Lׅ/kv;->A(I)V

    .line 638
    .line 639
    .line 640
    iget-object v4, v0, Lׅ/ca2;->B:Lׅ/hp;

    .line 641
    .line 642
    iget-object v4, v4, Lׅ/hp;->х:Lׅ/b72;

    .line 643
    .line 644
    iget-object v4, v4, Lׅ/ca2;->х:Lׅ/kv;

    .line 645
    .line 646
    invoke-virtual {v4, v5}, Lׅ/kv;->A(I)V

    .line 647
    .line 648
    .line 649
    goto :goto_a

    .line 650
    :cond_1c
    const/high16 p1, 0x3f000000    # 0.5f

    .line 651
    .line 652
    iget-object v5, v4, Lׅ/hp;->j:Lׅ/hp;

    .line 653
    .line 654
    if-eqz v5, :cond_1d

    .line 655
    .line 656
    iget-object v5, v5, Lׅ/hp;->A:Lׅ/ub0;

    .line 657
    .line 658
    iget-object v5, v5, Lׅ/ca2;->х:Lׅ/kv;

    .line 659
    .line 660
    iget-boolean v9, v5, Lׅ/mu;->у:Z

    .line 661
    .line 662
    if-eqz v9, :cond_1d

    .line 663
    .line 664
    iget v4, v4, Lׅ/hp;->Р:F

    .line 665
    .line 666
    iget v5, v5, Lׅ/mu;->X:I

    .line 667
    .line 668
    int-to-float v5, v5

    .line 669
    mul-float v5, v5, v4

    .line 670
    .line 671
    add-float v5, v5, p1

    .line 672
    .line 673
    float-to-int v4, v5

    .line 674
    invoke-virtual {v1, v4}, Lׅ/kv;->A(I)V

    .line 675
    .line 676
    .line 677
    :cond_1d
    :goto_a
    iget-boolean v4, v7, Lׅ/mu;->А:Z

    .line 678
    .line 679
    iget-object v5, v7, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 680
    .line 681
    if-eqz v4, :cond_25

    .line 682
    .line 683
    iget-boolean v4, v8, Lׅ/mu;->А:Z

    .line 684
    .line 685
    iget-object v9, v8, Lׅ/mu;->K:Ljava/util/ArrayList;

    .line 686
    .line 687
    if-nez v4, :cond_1e

    .line 688
    .line 689
    goto/16 :goto_c

    .line 690
    .line 691
    :cond_1e
    iget-boolean v4, v7, Lׅ/mu;->у:Z

    .line 692
    .line 693
    if-eqz v4, :cond_1f

    .line 694
    .line 695
    iget-boolean v4, v8, Lׅ/mu;->у:Z

    .line 696
    .line 697
    if-eqz v4, :cond_1f

    .line 698
    .line 699
    iget-boolean v4, v1, Lׅ/mu;->у:Z

    .line 700
    .line 701
    if-eqz v4, :cond_1f

    .line 702
    .line 703
    goto/16 :goto_c

    .line 704
    .line 705
    :cond_1f
    iget-boolean v4, v1, Lׅ/mu;->у:Z

    .line 706
    .line 707
    if-nez v4, :cond_20

    .line 708
    .line 709
    iget v4, v0, Lׅ/ca2;->A:I

    .line 710
    .line 711
    if-ne v4, v2, :cond_20

    .line 712
    .line 713
    iget-object v4, v0, Lׅ/ca2;->B:Lׅ/hp;

    .line 714
    .line 715
    iget v10, v4, Lׅ/hp;->у:I

    .line 716
    .line 717
    if-nez v10, :cond_20

    .line 718
    .line 719
    invoke-virtual {v4}, Lׅ/hp;->Р()Z

    .line 720
    .line 721
    .line 722
    move-result v4

    .line 723
    if-nez v4, :cond_20

    .line 724
    .line 725
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 726
    .line 727
    .line 728
    move-result-object v2

    .line 729
    check-cast v2, Lׅ/mu;

    .line 730
    .line 731
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 732
    .line 733
    .line 734
    move-result-object v3

    .line 735
    check-cast v3, Lׅ/mu;

    .line 736
    .line 737
    iget v2, v2, Lׅ/mu;->X:I

    .line 738
    .line 739
    iget v4, v7, Lׅ/mu;->Х:I

    .line 740
    .line 741
    add-int/2addr v2, v4

    .line 742
    iget v3, v3, Lׅ/mu;->X:I

    .line 743
    .line 744
    iget v4, v8, Lׅ/mu;->Х:I

    .line 745
    .line 746
    add-int/2addr v3, v4

    .line 747
    sub-int v4, v3, v2

    .line 748
    .line 749
    invoke-virtual {v7, v2}, Lׅ/mu;->A(I)V

    .line 750
    .line 751
    .line 752
    invoke-virtual {v8, v3}, Lׅ/mu;->A(I)V

    .line 753
    .line 754
    .line 755
    invoke-virtual {v1, v4}, Lׅ/kv;->A(I)V

    .line 756
    .line 757
    .line 758
    return-void

    .line 759
    :cond_20
    iget-boolean v4, v1, Lׅ/mu;->у:Z

    .line 760
    .line 761
    if-nez v4, :cond_22

    .line 762
    .line 763
    iget v4, v0, Lׅ/ca2;->A:I

    .line 764
    .line 765
    if-ne v4, v2, :cond_22

    .line 766
    .line 767
    iget v2, v0, Lׅ/ca2;->В:I

    .line 768
    .line 769
    if-ne v2, v6, :cond_22

    .line 770
    .line 771
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 772
    .line 773
    .line 774
    move-result v2

    .line 775
    if-lez v2, :cond_22

    .line 776
    .line 777
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 778
    .line 779
    .line 780
    move-result v2

    .line 781
    if-lez v2, :cond_22

    .line 782
    .line 783
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v2

    .line 787
    check-cast v2, Lׅ/mu;

    .line 788
    .line 789
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v4

    .line 793
    check-cast v4, Lׅ/mu;

    .line 794
    .line 795
    iget v2, v2, Lׅ/mu;->X:I

    .line 796
    .line 797
    iget v6, v7, Lׅ/mu;->Х:I

    .line 798
    .line 799
    add-int/2addr v2, v6

    .line 800
    iget v4, v4, Lׅ/mu;->X:I

    .line 801
    .line 802
    iget v6, v8, Lׅ/mu;->Х:I

    .line 803
    .line 804
    add-int/2addr v4, v6

    .line 805
    sub-int/2addr v4, v2

    .line 806
    iget v2, v1, Lׅ/kv;->Н:I

    .line 807
    .line 808
    invoke-static {v4, v2}, Ljava/lang/Math;->min(II)I

    .line 809
    .line 810
    .line 811
    move-result v2

    .line 812
    iget-object v4, v0, Lׅ/ca2;->B:Lׅ/hp;

    .line 813
    .line 814
    iget v6, v4, Lׅ/hp;->H:I

    .line 815
    .line 816
    iget v4, v4, Lׅ/hp;->Н:I

    .line 817
    .line 818
    invoke-static {v4, v2}, Ljava/lang/Math;->max(II)I

    .line 819
    .line 820
    .line 821
    move-result v2

    .line 822
    if-lez v6, :cond_21

    .line 823
    .line 824
    invoke-static {v6, v2}, Ljava/lang/Math;->min(II)I

    .line 825
    .line 826
    .line 827
    move-result v2

    .line 828
    :cond_21
    invoke-virtual {v1, v2}, Lׅ/kv;->A(I)V

    .line 829
    .line 830
    .line 831
    :cond_22
    iget-boolean v2, v1, Lׅ/mu;->у:Z

    .line 832
    .line 833
    if-nez v2, :cond_23

    .line 834
    .line 835
    goto :goto_c

    .line 836
    :cond_23
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 837
    .line 838
    .line 839
    move-result-object v2

    .line 840
    check-cast v2, Lׅ/mu;

    .line 841
    .line 842
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 843
    .line 844
    .line 845
    move-result-object v3

    .line 846
    check-cast v3, Lׅ/mu;

    .line 847
    .line 848
    iget v4, v2, Lׅ/mu;->X:I

    .line 849
    .line 850
    iget v5, v7, Lׅ/mu;->Х:I

    .line 851
    .line 852
    add-int/2addr v5, v4

    .line 853
    iget v6, v3, Lׅ/mu;->X:I

    .line 854
    .line 855
    iget v9, v8, Lׅ/mu;->Х:I

    .line 856
    .line 857
    add-int/2addr v9, v6

    .line 858
    iget-object v10, v0, Lׅ/ca2;->B:Lׅ/hp;

    .line 859
    .line 860
    iget v10, v10, Lׅ/hp;->v:F

    .line 861
    .line 862
    if-ne v2, v3, :cond_24

    .line 863
    .line 864
    const/high16 v10, 0x3f000000    # 0.5f

    .line 865
    .line 866
    goto :goto_b

    .line 867
    :cond_24
    move v4, v5

    .line 868
    move v6, v9

    .line 869
    :goto_b
    sub-int/2addr v6, v4

    .line 870
    iget v2, v1, Lׅ/mu;->X:I

    .line 871
    .line 872
    sub-int/2addr v6, v2

    .line 873
    int-to-float v2, v4

    .line 874
    add-float v2, v2, p1

    .line 875
    .line 876
    int-to-float v3, v6

    .line 877
    mul-float v3, v3, v10

    .line 878
    .line 879
    add-float/2addr v3, v2

    .line 880
    float-to-int v2, v3

    .line 881
    invoke-virtual {v7, v2}, Lׅ/mu;->A(I)V

    .line 882
    .line 883
    .line 884
    iget v2, v7, Lׅ/mu;->X:I

    .line 885
    .line 886
    iget v1, v1, Lׅ/mu;->X:I

    .line 887
    .line 888
    add-int/2addr v2, v1

    .line 889
    invoke-virtual {v8, v2}, Lׅ/mu;->A(I)V

    .line 890
    .line 891
    .line 892
    :cond_25
    :goto_c
    return-void

    .line 893
    :cond_26
    iget-object v1, v0, Lׅ/ca2;->B:Lׅ/hp;

    .line 894
    .line 895
    iget-object v2, v1, Lׅ/hp;->С:Lׅ/uo;

    .line 896
    .line 897
    iget-object v1, v1, Lׅ/hp;->с:Lׅ/uo;

    .line 898
    .line 899
    invoke-virtual {v0, v2, v1, v3}, Lׅ/ca2;->K(Lׅ/uo;Lׅ/uo;I)V

    .line 900
    .line 901
    .line 902
    return-void
.end method

.method public final К()Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ca2;->A:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 7
    .line 8
    iget v0, v0, Lׅ/hp;->у:I

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 16
    return v0
.end method

.method public final Х()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/ca2;->А:Lׅ/ol1;

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/ca2;->x:Lׅ/mu;

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/mu;->А()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lׅ/ca2;->y:Lׅ/mu;

    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/mu;->А()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/ca2;->х:Lׅ/kv;

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/mu;->А()V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Lׅ/ca2;->X:Z

    .line 21
    .line 22
    return-void
.end method

.method public final х()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ca2;->x:Lׅ/mu;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/mu;->у:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/ca2;->B:Lׅ/hp;

    .line 8
    .line 9
    iget v0, v0, Lׅ/mu;->X:I

    .line 10
    .line 11
    iput v0, v1, Lׅ/hp;->q:I

    .line 12
    .line 13
    :cond_0
    return-void
.end method
