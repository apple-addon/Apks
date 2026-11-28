.class public final La2/i;
.super La2/d;
.source "MusicApp"


# virtual methods
.method public final apply()V
    .locals 10

    .line 1
    iget-object v0, p0, LZ1/d;->m0:Ljava/util/ArrayList;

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
    iget-object v3, p0, LZ1/d;->k0:LZ1/f;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v3, v2}, LZ1/f;->b(Ljava/lang/Object;)LZ1/a;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, LZ1/a;->g()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x0

    .line 32
    move-object v2, v1

    .line 33
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    const/4 v5, 0x0

    .line 38
    if-eqz v4, :cond_9

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v3, v4}, LZ1/f;->b(Ljava/lang/Object;)LZ1/a;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    if-nez v2, :cond_5

    .line 49
    .line 50
    iget-object v2, p0, LZ1/a;->N:Ljava/lang/Object;

    .line 51
    .line 52
    if-eqz v2, :cond_1

    .line 53
    .line 54
    invoke-virtual {v6, v2}, LZ1/a;->o(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget v2, p0, LZ1/a;->l:I

    .line 58
    .line 59
    invoke-virtual {v6, v2}, LZ1/a;->k(I)LZ1/a;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    iget v5, p0, LZ1/a;->r:I

    .line 64
    .line 65
    invoke-virtual {v2, v5}, LZ1/a;->m(I)V

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_1
    iget-object v2, p0, LZ1/a;->O:Ljava/lang/Object;

    .line 70
    .line 71
    if-eqz v2, :cond_2

    .line 72
    .line 73
    sget-object v5, LZ1/f$b;->START_TO_END:LZ1/f$b;

    .line 74
    .line 75
    iput-object v5, v6, LZ1/a;->d0:LZ1/f$b;

    .line 76
    .line 77
    iput-object v2, v6, LZ1/a;->O:Ljava/lang/Object;

    .line 78
    .line 79
    iget v2, p0, LZ1/a;->l:I

    .line 80
    .line 81
    invoke-virtual {v6, v2}, LZ1/a;->k(I)LZ1/a;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    iget v5, p0, LZ1/a;->r:I

    .line 86
    .line 87
    invoke-virtual {v2, v5}, LZ1/a;->m(I)V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    iget-object v2, p0, LZ1/a;->J:Ljava/lang/Object;

    .line 92
    .line 93
    if-eqz v2, :cond_3

    .line 94
    .line 95
    invoke-virtual {v6, v2}, LZ1/a;->o(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget v2, p0, LZ1/a;->j:I

    .line 99
    .line 100
    invoke-virtual {v6, v2}, LZ1/a;->k(I)LZ1/a;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    iget v5, p0, LZ1/a;->p:I

    .line 105
    .line 106
    invoke-virtual {v2, v5}, LZ1/a;->m(I)V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_3
    iget-object v2, p0, LZ1/a;->K:Ljava/lang/Object;

    .line 111
    .line 112
    if-eqz v2, :cond_4

    .line 113
    .line 114
    sget-object v5, LZ1/f$b;->START_TO_END:LZ1/f$b;

    .line 115
    .line 116
    iput-object v5, v6, LZ1/a;->d0:LZ1/f$b;

    .line 117
    .line 118
    iput-object v2, v6, LZ1/a;->O:Ljava/lang/Object;

    .line 119
    .line 120
    iget v2, p0, LZ1/a;->j:I

    .line 121
    .line 122
    invoke-virtual {v6, v2}, LZ1/a;->k(I)LZ1/a;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    iget v5, p0, LZ1/a;->p:I

    .line 127
    .line 128
    invoke-virtual {v2, v5}, LZ1/a;->m(I)V

    .line 129
    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_4
    iget-object v2, v6, LZ1/a;->a:Ljava/lang/Object;

    .line 133
    .line 134
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    invoke-virtual {v6, v5}, LZ1/a;->o(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v2}, La2/d;->w(Ljava/lang/String;)F

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    invoke-virtual {v6, v5}, LZ1/a;->l(Ljava/lang/Float;)LZ1/a;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    invoke-virtual {p0, v2}, La2/d;->v(Ljava/lang/String;)F

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    invoke-virtual {v5, v2}, LZ1/a;->n(Ljava/lang/Float;)V

    .line 166
    .line 167
    .line 168
    :goto_2
    move-object v2, v6

    .line 169
    :cond_5
    if-eqz v1, :cond_6

    .line 170
    .line 171
    iget-object v5, v1, LZ1/a;->a:Ljava/lang/Object;

    .line 172
    .line 173
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    iget-object v7, v6, LZ1/a;->a:Ljava/lang/Object;

    .line 178
    .line 179
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    iget-object v8, v6, LZ1/a;->a:Ljava/lang/Object;

    .line 184
    .line 185
    sget-object v9, LZ1/f$b;->END_TO_START:LZ1/f$b;

    .line 186
    .line 187
    iput-object v9, v1, LZ1/a;->d0:LZ1/f$b;

    .line 188
    .line 189
    iput-object v8, v1, LZ1/a;->P:Ljava/lang/Object;

    .line 190
    .line 191
    invoke-virtual {p0, v5}, La2/d;->u(Ljava/lang/String;)F

    .line 192
    .line 193
    .line 194
    move-result v8

    .line 195
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 196
    .line 197
    .line 198
    move-result-object v8

    .line 199
    invoke-virtual {v1, v8}, LZ1/a;->l(Ljava/lang/Float;)LZ1/a;

    .line 200
    .line 201
    .line 202
    move-result-object v8

    .line 203
    invoke-virtual {p0, v5}, La2/d;->t(Ljava/lang/String;)F

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    invoke-virtual {v8, v5}, LZ1/a;->n(Ljava/lang/Float;)V

    .line 212
    .line 213
    .line 214
    iget-object v1, v1, LZ1/a;->a:Ljava/lang/Object;

    .line 215
    .line 216
    sget-object v5, LZ1/f$b;->START_TO_END:LZ1/f$b;

    .line 217
    .line 218
    iput-object v5, v6, LZ1/a;->d0:LZ1/f$b;

    .line 219
    .line 220
    iput-object v1, v6, LZ1/a;->O:Ljava/lang/Object;

    .line 221
    .line 222
    invoke-virtual {p0, v7}, La2/d;->w(Ljava/lang/String;)F

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-virtual {v6, v1}, LZ1/a;->l(Ljava/lang/Float;)LZ1/a;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    invoke-virtual {p0, v7}, La2/d;->v(Ljava/lang/String;)F

    .line 235
    .line 236
    .line 237
    move-result v5

    .line 238
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    invoke-virtual {v1, v5}, LZ1/a;->n(Ljava/lang/Float;)V

    .line 243
    .line 244
    .line 245
    :cond_6
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    iget-object v4, p0, La2/d;->o0:Ljava/util/HashMap;

    .line 250
    .line 251
    invoke-virtual {v4, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v5

    .line 255
    const/high16 v7, -0x40800000    # -1.0f

    .line 256
    .line 257
    if-eqz v5, :cond_7

    .line 258
    .line 259
    invoke-virtual {v4, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    check-cast v1, Ljava/lang/Float;

    .line 264
    .line 265
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    goto :goto_3

    .line 270
    :cond_7
    move v1, v7

    .line 271
    :goto_3
    cmpl-float v4, v1, v7

    .line 272
    .line 273
    if-eqz v4, :cond_8

    .line 274
    .line 275
    iput v1, v6, LZ1/a;->f:F

    .line 276
    .line 277
    :cond_8
    move-object v1, v6

    .line 278
    goto/16 :goto_1

    .line 279
    .line 280
    :cond_9
    if-eqz v1, :cond_e

    .line 281
    .line 282
    iget-object v0, p0, LZ1/a;->P:Ljava/lang/Object;

    .line 283
    .line 284
    if-eqz v0, :cond_a

    .line 285
    .line 286
    sget-object v3, LZ1/f$b;->END_TO_START:LZ1/f$b;

    .line 287
    .line 288
    iput-object v3, v1, LZ1/a;->d0:LZ1/f$b;

    .line 289
    .line 290
    iput-object v0, v1, LZ1/a;->P:Ljava/lang/Object;

    .line 291
    .line 292
    iget v0, p0, LZ1/a;->m:I

    .line 293
    .line 294
    invoke-virtual {v1, v0}, LZ1/a;->k(I)LZ1/a;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    iget v1, p0, LZ1/a;->s:I

    .line 299
    .line 300
    invoke-virtual {v0, v1}, LZ1/a;->m(I)V

    .line 301
    .line 302
    .line 303
    goto :goto_4

    .line 304
    :cond_a
    iget-object v0, p0, LZ1/a;->Q:Ljava/lang/Object;

    .line 305
    .line 306
    if-eqz v0, :cond_b

    .line 307
    .line 308
    invoke-virtual {v1, v0}, LZ1/a;->i(Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    iget v0, p0, LZ1/a;->m:I

    .line 312
    .line 313
    invoke-virtual {v1, v0}, LZ1/a;->k(I)LZ1/a;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    iget v1, p0, LZ1/a;->s:I

    .line 318
    .line 319
    invoke-virtual {v0, v1}, LZ1/a;->m(I)V

    .line 320
    .line 321
    .line 322
    goto :goto_4

    .line 323
    :cond_b
    iget-object v0, p0, LZ1/a;->L:Ljava/lang/Object;

    .line 324
    .line 325
    if-eqz v0, :cond_c

    .line 326
    .line 327
    sget-object v3, LZ1/f$b;->END_TO_START:LZ1/f$b;

    .line 328
    .line 329
    iput-object v3, v1, LZ1/a;->d0:LZ1/f$b;

    .line 330
    .line 331
    iput-object v0, v1, LZ1/a;->P:Ljava/lang/Object;

    .line 332
    .line 333
    iget v0, p0, LZ1/a;->k:I

    .line 334
    .line 335
    invoke-virtual {v1, v0}, LZ1/a;->k(I)LZ1/a;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    iget v1, p0, LZ1/a;->q:I

    .line 340
    .line 341
    invoke-virtual {v0, v1}, LZ1/a;->m(I)V

    .line 342
    .line 343
    .line 344
    goto :goto_4

    .line 345
    :cond_c
    iget-object v0, p0, LZ1/a;->M:Ljava/lang/Object;

    .line 346
    .line 347
    if-eqz v0, :cond_d

    .line 348
    .line 349
    invoke-virtual {v1, v0}, LZ1/a;->i(Ljava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    iget v0, p0, LZ1/a;->k:I

    .line 353
    .line 354
    invoke-virtual {v1, v0}, LZ1/a;->k(I)LZ1/a;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    iget v1, p0, LZ1/a;->q:I

    .line 359
    .line 360
    invoke-virtual {v0, v1}, LZ1/a;->m(I)V

    .line 361
    .line 362
    .line 363
    goto :goto_4

    .line 364
    :cond_d
    iget-object v0, v1, LZ1/a;->a:Ljava/lang/Object;

    .line 365
    .line 366
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    invoke-virtual {v1, v3}, LZ1/a;->i(Ljava/lang/Object;)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {p0, v0}, La2/d;->u(Ljava/lang/String;)F

    .line 378
    .line 379
    .line 380
    move-result v3

    .line 381
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 382
    .line 383
    .line 384
    move-result-object v3

    .line 385
    invoke-virtual {v1, v3}, LZ1/a;->l(Ljava/lang/Float;)LZ1/a;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    invoke-virtual {p0, v0}, La2/d;->t(Ljava/lang/String;)F

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-virtual {v1, v0}, LZ1/a;->n(Ljava/lang/Float;)V

    .line 398
    .line 399
    .line 400
    :cond_e
    :goto_4
    if-nez v2, :cond_f

    .line 401
    .line 402
    goto :goto_5

    .line 403
    :cond_f
    iget v0, p0, La2/d;->n0:F

    .line 404
    .line 405
    const/high16 v1, 0x3f000000    # 0.5f

    .line 406
    .line 407
    cmpl-float v1, v0, v1

    .line 408
    .line 409
    if-eqz v1, :cond_10

    .line 410
    .line 411
    iput v0, v2, LZ1/a;->h:F

    .line 412
    .line 413
    :cond_10
    sget-object v0, La2/i$a;->a:[I

    .line 414
    .line 415
    iget-object p0, p0, La2/d;->t0:LZ1/f$a;

    .line 416
    .line 417
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 418
    .line 419
    .line 420
    move-result p0

    .line 421
    aget p0, v0, p0

    .line 422
    .line 423
    const/4 v0, 0x1

    .line 424
    if-eq p0, v0, :cond_13

    .line 425
    .line 426
    const/4 v1, 0x2

    .line 427
    if-eq p0, v1, :cond_12

    .line 428
    .line 429
    const/4 v0, 0x3

    .line 430
    if-eq p0, v0, :cond_11

    .line 431
    .line 432
    :goto_5
    return-void

    .line 433
    :cond_11
    iput v1, v2, LZ1/a;->d:I

    .line 434
    .line 435
    return-void

    .line 436
    :cond_12
    iput v0, v2, LZ1/a;->d:I

    .line 437
    .line 438
    return-void

    .line 439
    :cond_13
    iput v5, v2, LZ1/a;->d:I

    .line 440
    .line 441
    return-void
.end method
