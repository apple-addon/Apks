.class public final synthetic LT1/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LTf/e;


# direct methods
.method public static a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Landroid/os/Bundle;

    .line 2
    .line 3
    sget-object p0, Lz3/r;->X:Lz3/r;

    .line 4
    .line 5
    new-instance p0, Lz3/r$a;

    .line 6
    .line 7
    invoke-direct {p0}, Lz3/r$a;-><init>()V

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const-class v0, LC3/h;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget v1, LC3/d0;->a:I

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    sget-object v0, Lz3/r;->Y:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget-object v1, Lz3/r;->X:Lz3/r;

    .line 30
    .line 31
    iget-object v2, v1, Lz3/r;->a:Ljava/lang/String;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-object v0, v2

    .line 37
    :goto_0
    iput-object v0, p0, Lz3/r$a;->a:Ljava/lang/String;

    .line 38
    .line 39
    sget-object v0, Lz3/r;->Z:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget-object v0, v1, Lz3/r;->b:Ljava/lang/String;

    .line 49
    .line 50
    :goto_1
    iput-object v0, p0, Lz3/r$a;->b:Ljava/lang/String;

    .line 51
    .line 52
    sget-object v0, Lz3/r;->D0:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const/4 v2, 0x0

    .line 59
    if-nez v0, :cond_3

    .line 60
    .line 61
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    sget-object v3, LUf/E;->b:LUf/E$b;

    .line 65
    .line 66
    new-instance v3, LUf/E$a;

    .line 67
    .line 68
    invoke-direct {v3}, LUf/E$a;-><init>()V

    .line 69
    .line 70
    .line 71
    move v4, v2

    .line 72
    :goto_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-ge v4, v5, :cond_4

    .line 77
    .line 78
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    check-cast v5, Landroid/os/Bundle;

    .line 83
    .line 84
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    new-instance v6, Lz3/v;

    .line 88
    .line 89
    sget-object v7, Lz3/v;->c:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v5, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    sget-object v8, Lz3/v;->d:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v5, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    invoke-direct {v6, v7, v5}, Lz3/v;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v3, v6}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    add-int/lit8 v4, v4, 0x1

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    invoke-virtual {v3}, LUf/E$a;->g()LUf/l0;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    :goto_3
    invoke-static {v0}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    iput-object v0, p0, Lz3/r$a;->c:LUf/E;

    .line 122
    .line 123
    sget-object v0, Lz3/r;->a0:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-eqz v0, :cond_5

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_5
    iget-object v0, v1, Lz3/r;->d:Ljava/lang/String;

    .line 133
    .line 134
    :goto_4
    iput-object v0, p0, Lz3/r$a;->d:Ljava/lang/String;

    .line 135
    .line 136
    sget-object v0, Lz3/r;->b0:Ljava/lang/String;

    .line 137
    .line 138
    iget v3, v1, Lz3/r;->e:I

    .line 139
    .line 140
    invoke-virtual {p1, v0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    iput v0, p0, Lz3/r$a;->e:I

    .line 145
    .line 146
    sget-object v0, Lz3/r;->c0:Ljava/lang/String;

    .line 147
    .line 148
    iget v3, v1, Lz3/r;->f:I

    .line 149
    .line 150
    invoke-virtual {p1, v0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    iput v0, p0, Lz3/r$a;->f:I

    .line 155
    .line 156
    sget-object v0, Lz3/r;->E0:Ljava/lang/String;

    .line 157
    .line 158
    iget v3, v1, Lz3/r;->g:I

    .line 159
    .line 160
    invoke-virtual {p1, v0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    iput v0, p0, Lz3/r$a;->g:I

    .line 165
    .line 166
    sget-object v0, Lz3/r;->d0:Ljava/lang/String;

    .line 167
    .line 168
    iget v3, v1, Lz3/r;->h:I

    .line 169
    .line 170
    invoke-virtual {p1, v0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    iput v0, p0, Lz3/r$a;->h:I

    .line 175
    .line 176
    sget-object v0, Lz3/r;->e0:Ljava/lang/String;

    .line 177
    .line 178
    iget v3, v1, Lz3/r;->i:I

    .line 179
    .line 180
    invoke-virtual {p1, v0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    iput v0, p0, Lz3/r$a;->i:I

    .line 185
    .line 186
    sget-object v0, Lz3/r;->f0:Ljava/lang/String;

    .line 187
    .line 188
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    if-eqz v0, :cond_6

    .line 193
    .line 194
    goto :goto_5

    .line 195
    :cond_6
    iget-object v0, v1, Lz3/r;->k:Ljava/lang/String;

    .line 196
    .line 197
    :goto_5
    iput-object v0, p0, Lz3/r$a;->j:Ljava/lang/String;

    .line 198
    .line 199
    sget-object v0, Lz3/r;->I0:Ljava/lang/String;

    .line 200
    .line 201
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    if-eqz v0, :cond_7

    .line 206
    .line 207
    goto :goto_6

    .line 208
    :cond_7
    iget-object v0, v1, Lz3/r;->m:Ljava/lang/String;

    .line 209
    .line 210
    :goto_6
    iput-object v0, p0, Lz3/r$a;->l:Ljava/lang/String;

    .line 211
    .line 212
    sget-object v0, Lz3/r;->g0:Ljava/lang/String;

    .line 213
    .line 214
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    if-eqz v0, :cond_8

    .line 219
    .line 220
    goto :goto_7

    .line 221
    :cond_8
    iget-object v0, v1, Lz3/r;->n:Ljava/lang/String;

    .line 222
    .line 223
    :goto_7
    invoke-static {v0}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    iput-object v0, p0, Lz3/r$a;->m:Ljava/lang/String;

    .line 228
    .line 229
    sget-object v0, Lz3/r;->h0:Ljava/lang/String;

    .line 230
    .line 231
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    if-eqz v0, :cond_9

    .line 236
    .line 237
    goto :goto_8

    .line 238
    :cond_9
    iget-object v0, v1, Lz3/r;->o:Ljava/lang/String;

    .line 239
    .line 240
    :goto_8
    invoke-static {v0}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    iput-object v0, p0, Lz3/r$a;->n:Ljava/lang/String;

    .line 245
    .line 246
    sget-object v0, Lz3/r;->i0:Ljava/lang/String;

    .line 247
    .line 248
    iget v3, v1, Lz3/r;->p:I

    .line 249
    .line 250
    invoke-virtual {p1, v0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    iput v0, p0, Lz3/r$a;->o:I

    .line 255
    .line 256
    new-instance v0, Ljava/util/ArrayList;

    .line 257
    .line 258
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 259
    .line 260
    .line 261
    :goto_9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 262
    .line 263
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 264
    .line 265
    .line 266
    sget-object v4, Lz3/r;->j0:Ljava/lang/String;

    .line 267
    .line 268
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    const-string v4, "_"

    .line 272
    .line 273
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    const/16 v4, 0x24

    .line 277
    .line 278
    invoke-static {v2, v4}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    invoke-virtual {p1, v3}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    if-nez v3, :cond_b

    .line 294
    .line 295
    iput-object v0, p0, Lz3/r$a;->q:Ljava/util/List;

    .line 296
    .line 297
    sget-object v0, Lz3/r;->k0:Ljava/lang/String;

    .line 298
    .line 299
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    check-cast v0, Lz3/p;

    .line 304
    .line 305
    iput-object v0, p0, Lz3/r$a;->r:Lz3/p;

    .line 306
    .line 307
    sget-object v0, Lz3/r;->l0:Ljava/lang/String;

    .line 308
    .line 309
    iget-wide v2, v1, Lz3/r;->t:J

    .line 310
    .line 311
    invoke-virtual {p1, v0, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 312
    .line 313
    .line 314
    move-result-wide v2

    .line 315
    iput-wide v2, p0, Lz3/r$a;->s:J

    .line 316
    .line 317
    sget-object v0, Lz3/r;->m0:Ljava/lang/String;

    .line 318
    .line 319
    iget v2, v1, Lz3/r;->v:I

    .line 320
    .line 321
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    iput v0, p0, Lz3/r$a;->u:I

    .line 326
    .line 327
    sget-object v0, Lz3/r;->n0:Ljava/lang/String;

    .line 328
    .line 329
    iget v2, v1, Lz3/r;->w:I

    .line 330
    .line 331
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    iput v0, p0, Lz3/r$a;->v:I

    .line 336
    .line 337
    sget-object v0, Lz3/r;->G0:Ljava/lang/String;

    .line 338
    .line 339
    iget v2, v1, Lz3/r;->x:I

    .line 340
    .line 341
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 342
    .line 343
    .line 344
    move-result v0

    .line 345
    iput v0, p0, Lz3/r$a;->w:I

    .line 346
    .line 347
    sget-object v0, Lz3/r;->H0:Ljava/lang/String;

    .line 348
    .line 349
    iget v2, v1, Lz3/r;->y:I

    .line 350
    .line 351
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    iput v0, p0, Lz3/r$a;->x:I

    .line 356
    .line 357
    sget-object v0, Lz3/r;->o0:Ljava/lang/String;

    .line 358
    .line 359
    iget v2, v1, Lz3/r;->z:F

    .line 360
    .line 361
    invoke-virtual {p1, v0, v2}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;F)F

    .line 362
    .line 363
    .line 364
    move-result v0

    .line 365
    iput v0, p0, Lz3/r$a;->y:F

    .line 366
    .line 367
    sget-object v0, Lz3/r;->p0:Ljava/lang/String;

    .line 368
    .line 369
    iget v2, v1, Lz3/r;->A:I

    .line 370
    .line 371
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    iput v0, p0, Lz3/r$a;->z:I

    .line 376
    .line 377
    sget-object v0, Lz3/r;->q0:Ljava/lang/String;

    .line 378
    .line 379
    iget v2, v1, Lz3/r;->B:F

    .line 380
    .line 381
    invoke-virtual {p1, v0, v2}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;F)F

    .line 382
    .line 383
    .line 384
    move-result v0

    .line 385
    iput v0, p0, Lz3/r$a;->A:F

    .line 386
    .line 387
    sget-object v0, Lz3/r;->r0:Ljava/lang/String;

    .line 388
    .line 389
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    iput-object v0, p0, Lz3/r$a;->B:[B

    .line 394
    .line 395
    sget-object v0, Lz3/r;->s0:Ljava/lang/String;

    .line 396
    .line 397
    iget v2, v1, Lz3/r;->D:I

    .line 398
    .line 399
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 400
    .line 401
    .line 402
    move-result v0

    .line 403
    iput v0, p0, Lz3/r$a;->C:I

    .line 404
    .line 405
    sget-object v0, Lz3/r;->F0:Ljava/lang/String;

    .line 406
    .line 407
    iget v2, v1, Lz3/r;->F:I

    .line 408
    .line 409
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 410
    .line 411
    .line 412
    move-result v0

    .line 413
    iput v0, p0, Lz3/r$a;->E:I

    .line 414
    .line 415
    sget-object v0, Lz3/r;->t0:Ljava/lang/String;

    .line 416
    .line 417
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    if-eqz v0, :cond_a

    .line 422
    .line 423
    new-instance v2, Lz3/l;

    .line 424
    .line 425
    sget-object v3, Lz3/l;->i:Ljava/lang/String;

    .line 426
    .line 427
    const/4 v4, -0x1

    .line 428
    invoke-virtual {v0, v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 429
    .line 430
    .line 431
    move-result v3

    .line 432
    sget-object v5, Lz3/l;->j:Ljava/lang/String;

    .line 433
    .line 434
    invoke-virtual {v0, v5, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 435
    .line 436
    .line 437
    move-result v5

    .line 438
    sget-object v6, Lz3/l;->k:Ljava/lang/String;

    .line 439
    .line 440
    invoke-virtual {v0, v6, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 441
    .line 442
    .line 443
    move-result v6

    .line 444
    sget-object v7, Lz3/l;->l:Ljava/lang/String;

    .line 445
    .line 446
    invoke-virtual {v0, v7}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 447
    .line 448
    .line 449
    move-result-object v8

    .line 450
    sget-object v7, Lz3/l;->m:Ljava/lang/String;

    .line 451
    .line 452
    invoke-virtual {v0, v7, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 453
    .line 454
    .line 455
    move-result v7

    .line 456
    sget-object v9, Lz3/l;->n:Ljava/lang/String;

    .line 457
    .line 458
    invoke-virtual {v0, v9, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 459
    .line 460
    .line 461
    move-result v0

    .line 462
    move v4, v5

    .line 463
    move v5, v6

    .line 464
    move v6, v7

    .line 465
    move v7, v0

    .line 466
    invoke-direct/range {v2 .. v8}, Lz3/l;-><init>(IIIII[B)V

    .line 467
    .line 468
    .line 469
    iput-object v2, p0, Lz3/r$a;->D:Lz3/l;

    .line 470
    .line 471
    :cond_a
    sget-object v0, Lz3/r;->u0:Ljava/lang/String;

    .line 472
    .line 473
    iget v2, v1, Lz3/r;->G:I

    .line 474
    .line 475
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 476
    .line 477
    .line 478
    move-result v0

    .line 479
    iput v0, p0, Lz3/r$a;->F:I

    .line 480
    .line 481
    sget-object v0, Lz3/r;->v0:Ljava/lang/String;

    .line 482
    .line 483
    iget v2, v1, Lz3/r;->H:I

    .line 484
    .line 485
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 486
    .line 487
    .line 488
    move-result v0

    .line 489
    iput v0, p0, Lz3/r$a;->G:I

    .line 490
    .line 491
    sget-object v0, Lz3/r;->w0:Ljava/lang/String;

    .line 492
    .line 493
    iget v2, v1, Lz3/r;->I:I

    .line 494
    .line 495
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 496
    .line 497
    .line 498
    move-result v0

    .line 499
    iput v0, p0, Lz3/r$a;->H:I

    .line 500
    .line 501
    sget-object v0, Lz3/r;->x0:Ljava/lang/String;

    .line 502
    .line 503
    iget v2, v1, Lz3/r;->J:I

    .line 504
    .line 505
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 506
    .line 507
    .line 508
    move-result v0

    .line 509
    iput v0, p0, Lz3/r$a;->I:I

    .line 510
    .line 511
    sget-object v0, Lz3/r;->y0:Ljava/lang/String;

    .line 512
    .line 513
    iget v2, v1, Lz3/r;->K:I

    .line 514
    .line 515
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 516
    .line 517
    .line 518
    move-result v0

    .line 519
    iput v0, p0, Lz3/r$a;->J:I

    .line 520
    .line 521
    sget-object v0, Lz3/r;->z0:Ljava/lang/String;

    .line 522
    .line 523
    iget v2, v1, Lz3/r;->L:I

    .line 524
    .line 525
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 526
    .line 527
    .line 528
    move-result v0

    .line 529
    iput v0, p0, Lz3/r$a;->K:I

    .line 530
    .line 531
    sget-object v0, Lz3/r;->B0:Ljava/lang/String;

    .line 532
    .line 533
    iget v2, v1, Lz3/r;->N:I

    .line 534
    .line 535
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 536
    .line 537
    .line 538
    move-result v0

    .line 539
    iput v0, p0, Lz3/r$a;->M:I

    .line 540
    .line 541
    sget-object v0, Lz3/r;->C0:Ljava/lang/String;

    .line 542
    .line 543
    iget v2, v1, Lz3/r;->O:I

    .line 544
    .line 545
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 546
    .line 547
    .line 548
    move-result v0

    .line 549
    iput v0, p0, Lz3/r$a;->N:I

    .line 550
    .line 551
    sget-object v0, Lz3/r;->A0:Ljava/lang/String;

    .line 552
    .line 553
    iget v1, v1, Lz3/r;->P:I

    .line 554
    .line 555
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 556
    .line 557
    .line 558
    move-result v0

    .line 559
    iput v0, p0, Lz3/r$a;->O:I

    .line 560
    .line 561
    sget-object v0, Lz3/r;->J0:Ljava/lang/String;

    .line 562
    .line 563
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    iput-object v0, p0, Lz3/r$a;->R:Ljava/lang/String;

    .line 568
    .line 569
    sget-object v0, Lz3/r;->K0:Ljava/lang/String;

    .line 570
    .line 571
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    iput-object v0, p0, Lz3/r$a;->Q:Ljava/lang/String;

    .line 576
    .line 577
    sget-object v0, Lz3/r;->L0:Ljava/lang/String;

    .line 578
    .line 579
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    iput-object v0, p0, Lz3/r$a;->P:Ljava/lang/String;

    .line 584
    .line 585
    sget-object v0, Lz3/r;->M0:Ljava/lang/String;

    .line 586
    .line 587
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 588
    .line 589
    .line 590
    move-result v0

    .line 591
    iput v0, p0, Lz3/r$a;->S:I

    .line 592
    .line 593
    sget-object v0, Lz3/r;->N0:Ljava/lang/String;

    .line 594
    .line 595
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v0

    .line 599
    iput-object v0, p0, Lz3/r$a;->T:Ljava/lang/String;

    .line 600
    .line 601
    sget-object v0, Lz3/r;->O0:Ljava/lang/String;

    .line 602
    .line 603
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 604
    .line 605
    .line 606
    move-result p1

    .line 607
    iput-boolean p1, p0, Lz3/r$a;->U:Z

    .line 608
    .line 609
    new-instance p1, Lz3/r;

    .line 610
    .line 611
    invoke-direct {p1, p0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 612
    .line 613
    .line 614
    return-object p1

    .line 615
    :cond_b
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 616
    .line 617
    .line 618
    add-int/lit8 v2, v2, 0x1

    .line 619
    .line 620
    goto/16 :goto_9
.end method
