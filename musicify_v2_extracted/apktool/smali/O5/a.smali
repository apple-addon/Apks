.class public final LO5/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public synthetic b:Ljava/lang/Object;

.field public synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LO5/a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;Z)V
    .locals 0

    .line 2
    iput p1, p0, LO5/a;->a:I

    iput-object p2, p0, LO5/a;->b:Ljava/lang/Object;

    iput-object p3, p0, LO5/a;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 3
    iput p2, p0, LO5/a;->a:I

    iput-object p1, p0, LO5/a;->c:Ljava/lang/Object;

    iput-object p3, p0, LO5/a;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, LO5/a;->a:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LO5/a;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lle/h;

    .line 11
    .line 12
    iget-object p0, p0, LO5/a;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lle/h$b;

    .line 15
    .line 16
    iget-object v0, v0, Lle/h;->b:Ljava/lang/Object;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p0, v0}, Lle/h$b;->a(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void

    .line 25
    :pswitch_0
    iget-object v2, p0, LO5/a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Lbe/P;

    .line 28
    .line 29
    iget-object v2, v2, Lbe/P;->f:Lbe/Q;

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, LO5/a;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p0, Lge/f;

    .line 37
    .line 38
    iget-object v3, p0, Lge/f;->d:Lbe/d;

    .line 39
    .line 40
    iget-object v4, v2, Lbe/Q;->u:Lbe/d;

    .line 41
    .line 42
    invoke-static {v3, v4}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    iget-object v5, v2, Lbe/Q;->E:Lce/W;

    .line 47
    .line 48
    if-nez v4, :cond_1

    .line 49
    .line 50
    iput-object v3, v2, Lbe/Q;->u:Lbe/d;

    .line 51
    .line 52
    invoke-virtual {v5, v3}, Lce/W;->onApplicationMetadataChanged(Lbe/d;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-wide v3, p0, Lge/f;->a:D

    .line 56
    .line 57
    invoke-static {v3, v4}, Ljava/lang/Double;->isNaN(D)Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-nez v6, :cond_2

    .line 62
    .line 63
    iget-wide v6, v2, Lbe/Q;->w:D

    .line 64
    .line 65
    sub-double v6, v3, v6

    .line 66
    .line 67
    invoke-static {v6, v7}, Ljava/lang/Math;->abs(D)D

    .line 68
    .line 69
    .line 70
    move-result-wide v6

    .line 71
    const-wide v8, 0x3e7ad7f29abcaf48L    # 1.0E-7

    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    cmpl-double v6, v6, v8

    .line 77
    .line 78
    if-lez v6, :cond_2

    .line 79
    .line 80
    iput-wide v3, v2, Lbe/Q;->w:D

    .line 81
    .line 82
    move v3, v1

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    move v3, v0

    .line 85
    :goto_1
    iget-boolean v4, v2, Lbe/Q;->x:Z

    .line 86
    .line 87
    iget-boolean v6, p0, Lge/f;->b:Z

    .line 88
    .line 89
    if-eq v6, v4, :cond_3

    .line 90
    .line 91
    iput-boolean v6, v2, Lbe/Q;->x:Z

    .line 92
    .line 93
    move v3, v1

    .line 94
    :cond_3
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    iget-boolean v6, v2, Lbe/Q;->n:Z

    .line 99
    .line 100
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    filled-new-array {v4, v6}, [Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    sget-object v6, Lbe/Q;->H:Lge/b;

    .line 109
    .line 110
    const-string v7, "hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 111
    .line 112
    invoke-virtual {v6, v7, v4}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    if-eqz v5, :cond_5

    .line 116
    .line 117
    if-nez v3, :cond_4

    .line 118
    .line 119
    iget-boolean v3, v2, Lbe/Q;->n:Z

    .line 120
    .line 121
    if-eqz v3, :cond_5

    .line 122
    .line 123
    :cond_4
    invoke-virtual {v5}, Lce/W;->onVolumeChanged()V

    .line 124
    .line 125
    .line 126
    :cond_5
    iget-wide v3, p0, Lge/f;->g:D

    .line 127
    .line 128
    invoke-static {v3, v4}, Ljava/lang/Double;->isNaN(D)Z

    .line 129
    .line 130
    .line 131
    iget v3, v2, Lbe/Q;->y:I

    .line 132
    .line 133
    iget v4, p0, Lge/f;->c:I

    .line 134
    .line 135
    if-eq v4, v3, :cond_6

    .line 136
    .line 137
    iput v4, v2, Lbe/Q;->y:I

    .line 138
    .line 139
    move v3, v1

    .line 140
    goto :goto_2

    .line 141
    :cond_6
    move v3, v0

    .line 142
    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    iget-boolean v7, v2, Lbe/Q;->n:Z

    .line 147
    .line 148
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    filled-new-array {v4, v7}, [Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    const-string v7, "hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 157
    .line 158
    invoke-virtual {v6, v7, v4}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    if-eqz v5, :cond_8

    .line 162
    .line 163
    if-nez v3, :cond_7

    .line 164
    .line 165
    iget-boolean v3, v2, Lbe/Q;->n:Z

    .line 166
    .line 167
    if-eqz v3, :cond_8

    .line 168
    .line 169
    :cond_7
    iget v3, v2, Lbe/Q;->y:I

    .line 170
    .line 171
    invoke-virtual {v5, v3}, Lce/W;->onActiveInputStateChanged(I)V

    .line 172
    .line 173
    .line 174
    :cond_8
    iget v3, v2, Lbe/Q;->z:I

    .line 175
    .line 176
    iget v4, p0, Lge/f;->e:I

    .line 177
    .line 178
    if-eq v4, v3, :cond_9

    .line 179
    .line 180
    iput v4, v2, Lbe/Q;->z:I

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_9
    move v1, v0

    .line 184
    :goto_3
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    iget-boolean v4, v2, Lbe/Q;->n:Z

    .line 189
    .line 190
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    filled-new-array {v3, v4}, [Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    const-string v4, "hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 199
    .line 200
    invoke-virtual {v6, v4, v3}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    if-eqz v5, :cond_b

    .line 204
    .line 205
    if-nez v1, :cond_a

    .line 206
    .line 207
    iget-boolean v1, v2, Lbe/Q;->n:Z

    .line 208
    .line 209
    if-eqz v1, :cond_b

    .line 210
    .line 211
    :cond_a
    iget v1, v2, Lbe/Q;->z:I

    .line 212
    .line 213
    invoke-virtual {v5, v1}, Lce/W;->onStandbyStateChanged(I)V

    .line 214
    .line 215
    .line 216
    :cond_b
    iget-object v1, v2, Lbe/Q;->A:Lbe/y;

    .line 217
    .line 218
    iget-object p0, p0, Lge/f;->f:Lbe/y;

    .line 219
    .line 220
    invoke-static {v1, p0}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    if-nez v1, :cond_c

    .line 225
    .line 226
    iput-object p0, v2, Lbe/Q;->A:Lbe/y;

    .line 227
    .line 228
    :cond_c
    iput-boolean v0, v2, Lbe/Q;->n:Z

    .line 229
    .line 230
    return-void

    .line 231
    :pswitch_1
    iget-object v2, p0, LO5/a;->c:Ljava/lang/Object;

    .line 232
    .line 233
    check-cast v2, LRe/I1;

    .line 234
    .line 235
    invoke-virtual {v2}, LRe/u1;->d()LRe/x0;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-virtual {v3}, LRe/u1;->g()V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v3}, LRe/u1;->g()V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v3}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    const/4 v5, 0x0

    .line 250
    const-string v6, "dma_consent_settings"

    .line 251
    .line 252
    invoke-interface {v4, v6, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v4

    .line 256
    invoke-static {v4}, LRe/y;->b(Ljava/lang/String;)LRe/y;

    .line 257
    .line 258
    .line 259
    move-result-object v4

    .line 260
    iget-object p0, p0, LO5/a;->b:Ljava/lang/Object;

    .line 261
    .line 262
    check-cast p0, LRe/y;

    .line 263
    .line 264
    iget v4, v4, LRe/y;->a:I

    .line 265
    .line 266
    iget v5, p0, LRe/y;->a:I

    .line 267
    .line 268
    invoke-static {v5, v4}, LRe/y1;->h(II)Z

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    if-eqz v4, :cond_f

    .line 273
    .line 274
    invoke-virtual {v3}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 279
    .line 280
    .line 281
    move-result-object v3

    .line 282
    iget-object v4, p0, LRe/y;->b:Ljava/lang/String;

    .line 283
    .line 284
    invoke-interface {v3, v6, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 285
    .line 286
    .line 287
    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    const-string v4, "Setting DMA consent(FE)"

    .line 295
    .line 296
    iget-object v3, v3, LRe/m0;->H:LRe/o0;

    .line 297
    .line 298
    invoke-virtual {v3, p0, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    iget-object p0, v2, LRe/u1;->a:LRe/R0;

    .line 302
    .line 303
    invoke-static {p0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    invoke-virtual {v2}, LRe/K2;->y()Z

    .line 308
    .line 309
    .line 310
    move-result v3

    .line 311
    if-nez v3, :cond_d

    .line 312
    .line 313
    goto :goto_4

    .line 314
    :cond_d
    invoke-virtual {v2}, LRe/u1;->e()LRe/o4;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    invoke-virtual {v2}, LRe/o4;->n0()I

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    const v3, 0x3ae30

    .line 323
    .line 324
    .line 325
    if-lt v2, v3, :cond_e

    .line 326
    .line 327
    :goto_4
    invoke-static {p0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 328
    .line 329
    .line 330
    move-result-object p0

    .line 331
    new-instance v0, LRe/M2;

    .line 332
    .line 333
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 334
    .line 335
    .line 336
    iput-object p0, v0, LRe/M2;->a:LRe/K2;

    .line 337
    .line 338
    invoke-virtual {p0, v0}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 339
    .line 340
    .line 341
    goto :goto_5

    .line 342
    :cond_e
    invoke-static {p0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 343
    .line 344
    .line 345
    move-result-object p0

    .line 346
    invoke-virtual {p0}, LRe/K2;->x()Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-eqz v2, :cond_10

    .line 351
    .line 352
    invoke-virtual {p0, v0}, LRe/K2;->B(Z)LRe/k4;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    new-instance v2, LRe/N1;

    .line 357
    .line 358
    invoke-direct {v2, p0, v1, v0}, LRe/N1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {p0, v2}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 362
    .line 363
    .line 364
    goto :goto_5

    .line 365
    :cond_f
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 366
    .line 367
    .line 368
    move-result-object p0

    .line 369
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    iget-object p0, p0, LRe/m0;->x:LRe/o0;

    .line 374
    .line 375
    const-string v1, "Lower precedence consent source ignored, proposed source"

    .line 376
    .line 377
    invoke-virtual {p0, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    :cond_10
    :goto_5
    return-void

    .line 381
    :pswitch_2
    iget-object v0, p0, LO5/a;->b:Ljava/lang/Object;

    .line 382
    .line 383
    check-cast v0, LRe/V0;

    .line 384
    .line 385
    iget-object v1, v0, LRe/V0;->f:LRe/c4;

    .line 386
    .line 387
    invoke-virtual {v1}, LRe/c4;->i0()V

    .line 388
    .line 389
    .line 390
    iget-object v0, v0, LRe/V0;->f:LRe/c4;

    .line 391
    .line 392
    iget-object p0, p0, LO5/a;->c:Ljava/lang/Object;

    .line 393
    .line 394
    check-cast p0, LRe/k4;

    .line 395
    .line 396
    invoke-virtual {v0, p0}, LRe/c4;->c0(LRe/k4;)V

    .line 397
    .line 398
    .line 399
    return-void

    .line 400
    :pswitch_3
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    sget v1, LO5/b;->e:I

    .line 405
    .line 406
    iget-object v1, p0, LO5/a;->b:Ljava/lang/Object;

    .line 407
    .line 408
    check-cast v1, LU5/z;

    .line 409
    .line 410
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 411
    .line 412
    .line 413
    iget-object p0, p0, LO5/a;->c:Ljava/lang/Object;

    .line 414
    .line 415
    check-cast p0, LO5/b;

    .line 416
    .line 417
    iget-object p0, p0, LO5/b;->a:LO5/c;

    .line 418
    .line 419
    filled-new-array {v1}, [LU5/z;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    invoke-virtual {p0, v0}, LO5/c;->b([LU5/z;)V

    .line 424
    .line 425
    .line 426
    return-void

    .line 427
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
