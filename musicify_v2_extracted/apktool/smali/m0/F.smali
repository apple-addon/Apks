.class public final synthetic Lm0/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lm0/q;

.field public final synthetic b:LNj/G;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lm0/q;LNj/G;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm0/F;->a:Lm0/q;

    .line 5
    .line 6
    iput-object p2, p0, Lm0/F;->b:LNj/G;

    .line 7
    .line 8
    iput-object p3, p0, Lm0/F;->c:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Ld0/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Ld0/a;->a()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lb0/j1;->Cut:Lb0/j1;

    .line 7
    .line 8
    iget-object v1, p0, Lm0/F;->a:Lm0/q;

    .line 9
    .line 10
    iget-object v2, v1, Lm0/q;->a:Ll0/m1;

    .line 11
    .line 12
    invoke-virtual {v2}, Ll0/m1;->d()Lk0/b;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-wide v2, v2, Lk0/b;->d:J

    .line 17
    .line 18
    invoke-static {v2, v3}, Lz1/W;->d(J)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Lm0/q;->m()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    iget-boolean v2, v1, Lm0/q;->e:Z

    .line 31
    .line 32
    if-nez v2, :cond_0

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v2, 0x0

    .line 37
    :goto_0
    new-instance v3, Lm0/G;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-direct {v3, v1, v4}, Lm0/G;-><init>(Lm0/q;Lkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    new-instance v5, Lc9/b;

    .line 44
    .line 45
    iget-object v6, p0, Lm0/F;->b:LNj/G;

    .line 46
    .line 47
    invoke-direct {v5, v6, v3}, Lc9/b;-><init>(LNj/G;Loi/l;)V

    .line 48
    .line 49
    .line 50
    sget-object v3, Lm0/L;->None:Lm0/L;

    .line 51
    .line 52
    iget-object p0, p0, Lm0/F;->c:Landroid/content/Context;

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    new-instance v8, Lcom/apple/android/music/library/fragments/e;

    .line 59
    .line 60
    invoke-direct {v8, v5, v4, v1, v3}, Lcom/apple/android/music/library/fragments/e;-><init>(Loi/a;LAa/f;Lm0/q;Lm0/L;)V

    .line 61
    .line 62
    .line 63
    iget-object v5, p1, Ld0/a;->a:LF/H;

    .line 64
    .line 65
    if-eqz v2, :cond_1

    .line 66
    .line 67
    invoke-virtual {v0}, Lb0/j1;->e()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v0}, Lb0/j1;->g()I

    .line 72
    .line 73
    .line 74
    move-result v9

    .line 75
    invoke-virtual {v7, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-virtual {v0}, Lb0/j1;->a()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    new-instance v9, Le0/d;

    .line 84
    .line 85
    invoke-direct {v9, v2, v7, v0, v8}, Le0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;ILoi/l;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v5, v9}, LF/H;->g(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_1
    sget-object v0, Lb0/j1;->Copy:Lb0/j1;

    .line 92
    .line 93
    iget-object v2, v1, Lm0/q;->a:Ll0/m1;

    .line 94
    .line 95
    invoke-virtual {v2}, Ll0/m1;->d()Lk0/b;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    iget-wide v7, v2, Lk0/b;->d:J

    .line 100
    .line 101
    invoke-static {v7, v8}, Lz1/W;->d(J)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-nez v2, :cond_2

    .line 106
    .line 107
    iget-boolean v2, v1, Lm0/q;->e:Z

    .line 108
    .line 109
    if-nez v2, :cond_2

    .line 110
    .line 111
    const/4 v2, 0x1

    .line 112
    goto :goto_1

    .line 113
    :cond_2
    const/4 v2, 0x0

    .line 114
    :goto_1
    new-instance v7, Lm0/H;

    .line 115
    .line 116
    invoke-direct {v7, v1, v4}, Lm0/H;-><init>(Lm0/q;Lkotlin/coroutines/Continuation;)V

    .line 117
    .line 118
    .line 119
    new-instance v8, Lc9/b;

    .line 120
    .line 121
    invoke-direct {v8, v6, v7}, Lc9/b;-><init>(LNj/G;Loi/l;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    new-instance v9, Lcom/apple/android/music/library/fragments/e;

    .line 129
    .line 130
    invoke-direct {v9, v8, v4, v1, v3}, Lcom/apple/android/music/library/fragments/e;-><init>(Loi/a;LAa/f;Lm0/q;Lm0/L;)V

    .line 131
    .line 132
    .line 133
    if-eqz v2, :cond_3

    .line 134
    .line 135
    invoke-virtual {v0}, Lb0/j1;->e()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v0}, Lb0/j1;->g()I

    .line 140
    .line 141
    .line 142
    move-result v8

    .line 143
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    invoke-virtual {v0}, Lb0/j1;->a()I

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    new-instance v8, Le0/d;

    .line 152
    .line 153
    invoke-direct {v8, v2, v7, v0, v9}, Le0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;ILoi/l;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v5, v8}, LF/H;->g(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    :cond_3
    sget-object v0, Lb0/j1;->Paste:Lb0/j1;

    .line 160
    .line 161
    invoke-virtual {v1}, Lm0/q;->m()Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-eqz v2, :cond_6

    .line 166
    .line 167
    iget-object v2, v1, Lm0/q;->z:Lm0/a;

    .line 168
    .line 169
    iget-boolean v2, v2, Lm0/a;->c:Z

    .line 170
    .line 171
    if-eqz v2, :cond_4

    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_4
    iget-object v2, v1, Lm0/q;->n:LQ9/f;

    .line 175
    .line 176
    if-eqz v2, :cond_5

    .line 177
    .line 178
    iget-object v2, v2, LQ9/f;->b:Ljava/lang/Object;

    .line 179
    .line 180
    check-cast v2, Ll0/b1;

    .line 181
    .line 182
    invoke-static {v2}, LM/c;->a(Ln1/f;)LM/a;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    goto :goto_2

    .line 187
    :cond_5
    const/4 v2, 0x0

    .line 188
    :goto_2
    if-eqz v2, :cond_6

    .line 189
    .line 190
    iget-object v2, v1, Lm0/q;->z:Lm0/a;

    .line 191
    .line 192
    iget-boolean v2, v2, Lm0/a;->b:Z

    .line 193
    .line 194
    if-eqz v2, :cond_6

    .line 195
    .line 196
    :goto_3
    const/4 v2, 0x1

    .line 197
    goto :goto_4

    .line 198
    :cond_6
    const/4 v2, 0x0

    .line 199
    :goto_4
    new-instance v7, Lm0/I;

    .line 200
    .line 201
    invoke-direct {v7, v1, v4}, Lm0/I;-><init>(Lm0/q;Lkotlin/coroutines/Continuation;)V

    .line 202
    .line 203
    .line 204
    new-instance v8, Lc9/b;

    .line 205
    .line 206
    invoke-direct {v8, v6, v7}, Lc9/b;-><init>(LNj/G;Loi/l;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    new-instance v7, Lcom/apple/android/music/library/fragments/e;

    .line 214
    .line 215
    invoke-direct {v7, v8, v4, v1, v3}, Lcom/apple/android/music/library/fragments/e;-><init>(Loi/a;LAa/f;Lm0/q;Lm0/L;)V

    .line 216
    .line 217
    .line 218
    if-eqz v2, :cond_7

    .line 219
    .line 220
    invoke-virtual {v0}, Lb0/j1;->e()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    invoke-virtual {v0}, Lb0/j1;->g()I

    .line 225
    .line 226
    .line 227
    move-result v8

    .line 228
    invoke-virtual {v6, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    invoke-virtual {v0}, Lb0/j1;->a()I

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    new-instance v8, Le0/d;

    .line 237
    .line 238
    invoke-direct {v8, v2, v6, v0, v7}, Le0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;ILoi/l;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v5, v8}, LF/H;->g(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    :cond_7
    sget-object v0, Lb0/j1;->SelectAll:Lb0/j1;

    .line 245
    .line 246
    iget-object v2, v1, Lm0/q;->a:Ll0/m1;

    .line 247
    .line 248
    invoke-virtual {v2}, Ll0/m1;->d()Lk0/b;

    .line 249
    .line 250
    .line 251
    move-result-object v6

    .line 252
    iget-wide v6, v6, Lk0/b;->d:J

    .line 253
    .line 254
    invoke-static {v6, v7}, Lz1/W;->e(J)I

    .line 255
    .line 256
    .line 257
    move-result v6

    .line 258
    invoke-virtual {v2}, Ll0/m1;->d()Lk0/b;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    iget-object v2, v2, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 263
    .line 264
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    if-eq v6, v2, :cond_8

    .line 269
    .line 270
    const/4 v2, 0x1

    .line 271
    goto :goto_5

    .line 272
    :cond_8
    const/4 v2, 0x0

    .line 273
    :goto_5
    sget-object v6, Lm0/L;->Selection:Lm0/L;

    .line 274
    .line 275
    new-instance v7, LAa/f;

    .line 276
    .line 277
    const/16 v8, 0xe

    .line 278
    .line 279
    invoke-direct {v7, v1, v8}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 280
    .line 281
    .line 282
    new-instance v8, LBa/A;

    .line 283
    .line 284
    const/16 v9, 0xa

    .line 285
    .line 286
    invoke-direct {v8, v1, v9}, LBa/A;-><init>(Ljava/lang/Object;I)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 290
    .line 291
    .line 292
    move-result-object v9

    .line 293
    new-instance v10, Lcom/apple/android/music/library/fragments/e;

    .line 294
    .line 295
    invoke-direct {v10, v8, v7, v1, v6}, Lcom/apple/android/music/library/fragments/e;-><init>(Loi/a;LAa/f;Lm0/q;Lm0/L;)V

    .line 296
    .line 297
    .line 298
    if-eqz v2, :cond_9

    .line 299
    .line 300
    invoke-virtual {v0}, Lb0/j1;->e()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    invoke-virtual {v0}, Lb0/j1;->g()I

    .line 305
    .line 306
    .line 307
    move-result v6

    .line 308
    invoke-virtual {v9, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v6

    .line 312
    invoke-virtual {v0}, Lb0/j1;->a()I

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    new-instance v7, Le0/d;

    .line 317
    .line 318
    invoke-direct {v7, v2, v6, v0, v10}, Le0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;ILoi/l;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v5, v7}, LF/H;->g(Ljava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    :cond_9
    sget-object v0, Lb0/j1;->Autofill:Lb0/j1;

    .line 325
    .line 326
    invoke-virtual {v1}, Lm0/q;->m()Z

    .line 327
    .line 328
    .line 329
    move-result v2

    .line 330
    if-eqz v2, :cond_a

    .line 331
    .line 332
    iget-object v2, v1, Lm0/q;->a:Ll0/m1;

    .line 333
    .line 334
    invoke-virtual {v2}, Ll0/m1;->d()Lk0/b;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    iget-wide v6, v2, Lk0/b;->d:J

    .line 339
    .line 340
    invoke-static {v6, v7}, Lz1/W;->d(J)Z

    .line 341
    .line 342
    .line 343
    move-result v2

    .line 344
    if-eqz v2, :cond_a

    .line 345
    .line 346
    const/4 v2, 0x1

    .line 347
    goto :goto_6

    .line 348
    :cond_a
    const/4 v2, 0x0

    .line 349
    :goto_6
    new-instance v6, LG5/d;

    .line 350
    .line 351
    const/16 v7, 0x9

    .line 352
    .line 353
    invoke-direct {v6, v1, v7}, LG5/d;-><init>(Ljava/lang/Object;I)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 357
    .line 358
    .line 359
    move-result-object p0

    .line 360
    new-instance v7, Lcom/apple/android/music/library/fragments/e;

    .line 361
    .line 362
    invoke-direct {v7, v6, v4, v1, v3}, Lcom/apple/android/music/library/fragments/e;-><init>(Loi/a;LAa/f;Lm0/q;Lm0/L;)V

    .line 363
    .line 364
    .line 365
    if-eqz v2, :cond_b

    .line 366
    .line 367
    invoke-virtual {v0}, Lb0/j1;->e()Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    invoke-virtual {v0}, Lb0/j1;->g()I

    .line 372
    .line 373
    .line 374
    move-result v2

    .line 375
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object p0

    .line 379
    invoke-virtual {v0}, Lb0/j1;->a()I

    .line 380
    .line 381
    .line 382
    move-result v0

    .line 383
    new-instance v2, Le0/d;

    .line 384
    .line 385
    invoke-direct {v2, v1, p0, v0, v7}, Le0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;ILoi/l;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v5, v2}, LF/H;->g(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    :cond_b
    invoke-virtual {p1}, Ld0/a;->a()V

    .line 392
    .line 393
    .line 394
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 395
    .line 396
    return-object p0
.end method
