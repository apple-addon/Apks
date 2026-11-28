.class public final LRe/c;
.super LRe/d;
.source "MusicApp"


# instance fields
.field public final g:Lcom/google/android/gms/internal/measurement/m1;

.field public final synthetic h:LRe/s4;


# direct methods
.method public constructor <init>(LRe/s4;Ljava/lang/String;ILcom/google/android/gms/internal/measurement/m1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRe/c;->h:LRe/s4;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, LRe/d;-><init>(Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    iput-object p4, p0, LRe/c;->g:Lcom/google/android/gms/internal/measurement/m1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget-object p0, p0, LRe/c;->g:Lcom/google/android/gms/internal/measurement/m1;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/m1;->t()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final f()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final g()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final h(Ljava/lang/Long;Ljava/lang/Long;Lcom/google/android/gms/internal/measurement/T1;Z)Z
    .locals 14

    .line 1
    invoke-static {}, Lcom/google/android/gms/internal/measurement/Z4;->a()Z

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LRe/c;->h:LRe/s4;

    .line 5
    .line 6
    iget-object v1, v0, LRe/u1;->a:LRe/R0;

    .line 7
    .line 8
    iget-object v1, v1, LRe/R0;->g:LRe/j;

    .line 9
    .line 10
    iget-object v2, p0, LRe/d;->a:Ljava/lang/String;

    .line 11
    .line 12
    sget-object v3, LRe/I;->B0:LRe/S;

    .line 13
    .line 14
    invoke-virtual {v1, v2, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iget-object v2, p0, LRe/c;->g:Lcom/google/android/gms/internal/measurement/m1;

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/m1;->z()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/m1;->A()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/m1;->B()Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x1

    .line 34
    if-nez v3, :cond_1

    .line 35
    .line 36
    if-nez v4, :cond_1

    .line 37
    .line 38
    if-eqz v5, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move v3, v6

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    :goto_0
    move v3, v7

    .line 44
    :goto_1
    const/4 v4, 0x0

    .line 45
    if-eqz p4, :cond_3

    .line 46
    .line 47
    if-nez v3, :cond_3

    .line 48
    .line 49
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget p0, p0, LRe/d;->b:I

    .line 54
    .line 55
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/m1;->C()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/m1;->t()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    :cond_2
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 74
    .line 75
    const-string v1, "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID"

    .line 76
    .line 77
    invoke-virtual {v0, v1, p0, v4}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    return v7

    .line 81
    :cond_3
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/m1;->v()Lcom/google/android/gms/internal/measurement/k1;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/k1;->z()Z

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->L()Z

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    if-eqz v10, :cond_5

    .line 94
    .line 95
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/k1;->B()Z

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    if-nez v10, :cond_4

    .line 100
    .line 101
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    iget-object v9, v0, LRe/u1;->a:LRe/R0;

    .line 106
    .line 107
    iget-object v9, v9, LRe/R0;->y:LRe/f0;

    .line 108
    .line 109
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v10

    .line 113
    invoke-virtual {v9, v10}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    iget-object v8, v8, LRe/m0;->j:LRe/o0;

    .line 118
    .line 119
    const-string v10, "No number filter for long property. property"

    .line 120
    .line 121
    invoke-virtual {v8, v9, v10}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    goto/16 :goto_3

    .line 125
    .line 126
    :cond_4
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->C()J

    .line 127
    .line 128
    .line 129
    move-result-wide v10

    .line 130
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/k1;->w()Lcom/google/android/gms/internal/measurement/l1;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-static {v10, v11, v4}, LRe/d;->b(JLcom/google/android/gms/internal/measurement/l1;)Ljava/lang/Boolean;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    invoke-static {v4, v9}, LRe/d;->c(Ljava/lang/Boolean;Z)Ljava/lang/Boolean;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    goto/16 :goto_3

    .line 143
    .line 144
    :cond_5
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->J()Z

    .line 145
    .line 146
    .line 147
    move-result v10

    .line 148
    if-eqz v10, :cond_7

    .line 149
    .line 150
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/k1;->B()Z

    .line 151
    .line 152
    .line 153
    move-result v10

    .line 154
    if-nez v10, :cond_6

    .line 155
    .line 156
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 157
    .line 158
    .line 159
    move-result-object v8

    .line 160
    iget-object v9, v0, LRe/u1;->a:LRe/R0;

    .line 161
    .line 162
    iget-object v9, v9, LRe/R0;->y:LRe/f0;

    .line 163
    .line 164
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    invoke-virtual {v9, v10}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v9

    .line 172
    iget-object v8, v8, LRe/m0;->j:LRe/o0;

    .line 173
    .line 174
    const-string v10, "No number filter for double property. property"

    .line 175
    .line 176
    invoke-virtual {v8, v9, v10}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    goto/16 :goto_3

    .line 180
    .line 181
    :cond_6
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->t()D

    .line 182
    .line 183
    .line 184
    move-result-wide v10

    .line 185
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/k1;->w()Lcom/google/android/gms/internal/measurement/l1;

    .line 186
    .line 187
    .line 188
    move-result-object v8

    .line 189
    :try_start_0
    new-instance v12, Ljava/math/BigDecimal;

    .line 190
    .line 191
    invoke-direct {v12, v10, v11}, Ljava/math/BigDecimal;-><init>(D)V

    .line 192
    .line 193
    .line 194
    invoke-static {v10, v11}, Ljava/lang/Math;->ulp(D)D

    .line 195
    .line 196
    .line 197
    move-result-wide v10

    .line 198
    invoke-static {v12, v8, v10, v11}, LRe/d;->e(Ljava/math/BigDecimal;Lcom/google/android/gms/internal/measurement/l1;D)Ljava/lang/Boolean;

    .line 199
    .line 200
    .line 201
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 202
    :catch_0
    invoke-static {v4, v9}, LRe/d;->c(Ljava/lang/Boolean;Z)Ljava/lang/Boolean;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    goto/16 :goto_3

    .line 207
    .line 208
    :cond_7
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->N()Z

    .line 209
    .line 210
    .line 211
    move-result v10

    .line 212
    if-eqz v10, :cond_c

    .line 213
    .line 214
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/k1;->D()Z

    .line 215
    .line 216
    .line 217
    move-result v10

    .line 218
    if-nez v10, :cond_b

    .line 219
    .line 220
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/k1;->B()Z

    .line 221
    .line 222
    .line 223
    move-result v10

    .line 224
    if-nez v10, :cond_8

    .line 225
    .line 226
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 227
    .line 228
    .line 229
    move-result-object v8

    .line 230
    iget-object v9, v0, LRe/u1;->a:LRe/R0;

    .line 231
    .line 232
    iget-object v9, v9, LRe/R0;->y:LRe/f0;

    .line 233
    .line 234
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v10

    .line 238
    invoke-virtual {v9, v10}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v9

    .line 242
    iget-object v8, v8, LRe/m0;->j:LRe/o0;

    .line 243
    .line 244
    const-string v10, "No string or number filter defined. property"

    .line 245
    .line 246
    invoke-virtual {v8, v9, v10}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    goto :goto_3

    .line 250
    :cond_8
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->I()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v10

    .line 254
    invoke-static {v10}, LRe/j4;->S(Ljava/lang/String;)Z

    .line 255
    .line 256
    .line 257
    move-result v10

    .line 258
    if-eqz v10, :cond_a

    .line 259
    .line 260
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->I()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v10

    .line 264
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/k1;->w()Lcom/google/android/gms/internal/measurement/l1;

    .line 265
    .line 266
    .line 267
    move-result-object v8

    .line 268
    invoke-static {v10}, LRe/j4;->S(Ljava/lang/String;)Z

    .line 269
    .line 270
    .line 271
    move-result v11

    .line 272
    if-nez v11, :cond_9

    .line 273
    .line 274
    goto :goto_2

    .line 275
    :cond_9
    :try_start_1
    new-instance v11, Ljava/math/BigDecimal;

    .line 276
    .line 277
    invoke-direct {v11, v10}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    const-wide/16 v12, 0x0

    .line 281
    .line 282
    invoke-static {v11, v8, v12, v13}, LRe/d;->e(Ljava/math/BigDecimal;Lcom/google/android/gms/internal/measurement/l1;D)Ljava/lang/Boolean;

    .line 283
    .line 284
    .line 285
    move-result-object v4
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 286
    :catch_1
    :goto_2
    invoke-static {v4, v9}, LRe/d;->c(Ljava/lang/Boolean;Z)Ljava/lang/Boolean;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    goto :goto_3

    .line 291
    :cond_a
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    iget-object v9, v0, LRe/u1;->a:LRe/R0;

    .line 296
    .line 297
    iget-object v9, v9, LRe/R0;->y:LRe/f0;

    .line 298
    .line 299
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v10

    .line 303
    invoke-virtual {v9, v10}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v9

    .line 307
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->I()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v10

    .line 311
    iget-object v8, v8, LRe/m0;->j:LRe/o0;

    .line 312
    .line 313
    const-string v11, "Invalid user property value for Numeric number filter. property, value"

    .line 314
    .line 315
    invoke-virtual {v8, v11, v9, v10}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    goto :goto_3

    .line 319
    :cond_b
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->I()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/k1;->x()Lcom/google/android/gms/internal/measurement/n1;

    .line 324
    .line 325
    .line 326
    move-result-object v8

    .line 327
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 328
    .line 329
    .line 330
    move-result-object v10

    .line 331
    invoke-static {v4, v8, v10}, LRe/d;->d(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/n1;LRe/m0;)Ljava/lang/Boolean;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    invoke-static {v4, v9}, LRe/d;->c(Ljava/lang/Boolean;Z)Ljava/lang/Boolean;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    goto :goto_3

    .line 340
    :cond_c
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 341
    .line 342
    .line 343
    move-result-object v8

    .line 344
    iget-object v9, v0, LRe/u1;->a:LRe/R0;

    .line 345
    .line 346
    iget-object v9, v9, LRe/R0;->y:LRe/f0;

    .line 347
    .line 348
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v10

    .line 352
    invoke-virtual {v9, v10}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v9

    .line 356
    iget-object v8, v8, LRe/m0;->j:LRe/o0;

    .line 357
    .line 358
    const-string v10, "User property has no value, property"

    .line 359
    .line 360
    invoke-virtual {v8, v9, v10}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    :goto_3
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    if-nez v4, :cond_d

    .line 368
    .line 369
    const-string v8, "null"

    .line 370
    .line 371
    goto :goto_4

    .line 372
    :cond_d
    move-object v8, v4

    .line 373
    :goto_4
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 374
    .line 375
    const-string v9, "Property filter result"

    .line 376
    .line 377
    invoke-virtual {v0, v8, v9}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    if-nez v4, :cond_e

    .line 381
    .line 382
    return v6

    .line 383
    :cond_e
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 384
    .line 385
    iput-object v0, p0, LRe/d;->c:Ljava/lang/Boolean;

    .line 386
    .line 387
    if-eqz v5, :cond_f

    .line 388
    .line 389
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    if-nez v0, :cond_f

    .line 394
    .line 395
    goto :goto_5

    .line 396
    :cond_f
    if-eqz p4, :cond_10

    .line 397
    .line 398
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/m1;->z()Z

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    if-eqz v0, :cond_11

    .line 403
    .line 404
    :cond_10
    iput-object v4, p0, LRe/d;->d:Ljava/lang/Boolean;

    .line 405
    .line 406
    :cond_11
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 407
    .line 408
    .line 409
    move-result v0

    .line 410
    if-eqz v0, :cond_15

    .line 411
    .line 412
    if-eqz v3, :cond_15

    .line 413
    .line 414
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->M()Z

    .line 415
    .line 416
    .line 417
    move-result v0

    .line 418
    if-eqz v0, :cond_15

    .line 419
    .line 420
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/T1;->E()J

    .line 421
    .line 422
    .line 423
    move-result-wide v3

    .line 424
    if-eqz p1, :cond_12

    .line 425
    .line 426
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 427
    .line 428
    .line 429
    move-result-wide v3

    .line 430
    :cond_12
    if-eqz v1, :cond_13

    .line 431
    .line 432
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/m1;->z()Z

    .line 433
    .line 434
    .line 435
    move-result v0

    .line 436
    if-eqz v0, :cond_13

    .line 437
    .line 438
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/m1;->A()Z

    .line 439
    .line 440
    .line 441
    move-result v0

    .line 442
    if-nez v0, :cond_13

    .line 443
    .line 444
    if-eqz p2, :cond_13

    .line 445
    .line 446
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Long;->longValue()J

    .line 447
    .line 448
    .line 449
    move-result-wide v3

    .line 450
    :cond_13
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/m1;->A()Z

    .line 451
    .line 452
    .line 453
    move-result v0

    .line 454
    if-eqz v0, :cond_14

    .line 455
    .line 456
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    iput-object v0, p0, LRe/d;->f:Ljava/lang/Long;

    .line 461
    .line 462
    goto :goto_5

    .line 463
    :cond_14
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    iput-object v0, p0, LRe/d;->e:Ljava/lang/Long;

    .line 468
    .line 469
    :cond_15
    :goto_5
    return v7
.end method
