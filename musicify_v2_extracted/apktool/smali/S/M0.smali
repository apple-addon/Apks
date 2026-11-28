.class public final synthetic LS/M0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LS/M0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS/M0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "$this$graphicsLayer"

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/16 v3, 0x8

    .line 7
    .line 8
    const/4 v4, 0x5

    .line 9
    const/4 v5, 0x1

    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v7, 0x0

    .line 12
    iget-object v8, v0, LS/M0;->b:Ljava/lang/Object;

    .line 13
    .line 14
    iget v0, v0, LS/M0;->a:I

    .line 15
    .line 16
    packed-switch v0, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    move-object/from16 v0, p1

    .line 20
    .line 21
    check-cast v0, LX0/e;

    .line 22
    .line 23
    const-string v1, "$this$record"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast v8, LX0/c;

    .line 29
    .line 30
    invoke-interface {v8}, LX0/c;->Z1()V

    .line 31
    .line 32
    .line 33
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object v0

    .line 36
    :pswitch_0
    move-object/from16 v0, p1

    .line 37
    .line 38
    check-cast v0, Lab/c;

    .line 39
    .line 40
    const-string v1, "data"

    .line 41
    .line 42
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sget v1, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 46
    .line 47
    check-cast v8, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 48
    .line 49
    sget-object v1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_SELF:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 50
    .line 51
    iget-object v2, v0, Lab/c;->e:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 52
    .line 53
    if-ne v2, v1, :cond_0

    .line 54
    .line 55
    move v1, v5

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    move v1, v7

    .line 58
    :goto_0
    sget-object v9, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_BLOCKED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 59
    .line 60
    if-ne v2, v9, :cond_1

    .line 61
    .line 62
    move v9, v5

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    move v9, v7

    .line 65
    :goto_1
    sget-object v10, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 66
    .line 67
    if-eq v2, v10, :cond_3

    .line 68
    .line 69
    sget-object v10, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 70
    .line 71
    if-ne v2, v10, :cond_2

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_2
    move v5, v7

    .line 75
    :cond_3
    :goto_2
    new-instance v10, Lcom/apple/android/music/ui/modal/Z;

    .line 76
    .line 77
    const v2, 0x7f0804d5

    .line 78
    .line 79
    .line 80
    invoke-static {v8, v2}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->w1(Lcom/apple/android/music/social/fragments/SocialProfileFragment;I)Lcom/apple/android/music/ui/modal/X;

    .line 81
    .line 82
    .line 83
    move-result-object v12

    .line 84
    new-instance v13, Lcom/apple/android/music/ui/modal/c0;

    .line 85
    .line 86
    const v2, 0x7f1409b0

    .line 87
    .line 88
    .line 89
    invoke-virtual {v8, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v15

    .line 93
    const/16 v18, 0x0

    .line 94
    .line 95
    const/16 v19, 0x0

    .line 96
    .line 97
    const/4 v14, 0x0

    .line 98
    const-wide/16 v16, 0x0

    .line 99
    .line 100
    const/16 v20, 0x7d

    .line 101
    .line 102
    invoke-direct/range {v13 .. v20}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 103
    .line 104
    .line 105
    new-instance v14, LK/L0;

    .line 106
    .line 107
    invoke-direct {v14, v8, v4}, LK/L0;-><init>(Ljava/lang/Object;I)V

    .line 108
    .line 109
    .line 110
    const/4 v15, 0x0

    .line 111
    const-string v11, "share"

    .line 112
    .line 113
    invoke-direct/range {v10 .. v15}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 114
    .line 115
    .line 116
    const v2, 0x7f080330

    .line 117
    .line 118
    .line 119
    if-eqz v1, :cond_4

    .line 120
    .line 121
    new-instance v11, Lcom/apple/android/music/ui/modal/Z;

    .line 122
    .line 123
    invoke-static {v8, v2}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->w1(Lcom/apple/android/music/social/fragments/SocialProfileFragment;I)Lcom/apple/android/music/ui/modal/X;

    .line 124
    .line 125
    .line 126
    move-result-object v13

    .line 127
    new-instance v14, Lcom/apple/android/music/ui/modal/c0;

    .line 128
    .line 129
    const v1, 0x7f140831

    .line 130
    .line 131
    .line 132
    invoke-virtual {v8, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v16

    .line 136
    const/16 v19, 0x0

    .line 137
    .line 138
    const/16 v20, 0x0

    .line 139
    .line 140
    const/4 v15, 0x0

    .line 141
    const-wide/16 v17, 0x0

    .line 142
    .line 143
    const/16 v21, 0x7d

    .line 144
    .line 145
    invoke-direct/range {v14 .. v21}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 146
    .line 147
    .line 148
    new-instance v15, LF7/j;

    .line 149
    .line 150
    invoke-direct {v15, v8, v3}, LF7/j;-><init>(Ljava/lang/Object;I)V

    .line 151
    .line 152
    .line 153
    const/16 v16, 0x0

    .line 154
    .line 155
    const-string v12, "edit"

    .line 156
    .line 157
    invoke-direct/range {v11 .. v16}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 158
    .line 159
    .line 160
    filled-new-array {v10, v11}, [Lcom/apple/android/music/ui/modal/Z;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    :goto_3
    move-object v10, v1

    .line 169
    goto/16 :goto_5

    .line 170
    .line 171
    :cond_4
    if-eqz v9, :cond_5

    .line 172
    .line 173
    new-instance v11, Lcom/apple/android/music/ui/modal/Z;

    .line 174
    .line 175
    const v1, 0x7f080345

    .line 176
    .line 177
    .line 178
    invoke-static {v8, v1}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->w1(Lcom/apple/android/music/social/fragments/SocialProfileFragment;I)Lcom/apple/android/music/ui/modal/X;

    .line 179
    .line 180
    .line 181
    move-result-object v13

    .line 182
    new-instance v14, Lcom/apple/android/music/ui/modal/c0;

    .line 183
    .line 184
    const v1, 0x7f140b6b

    .line 185
    .line 186
    .line 187
    invoke-virtual {v8, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v16

    .line 191
    const/16 v19, 0x0

    .line 192
    .line 193
    const/16 v20, 0x0

    .line 194
    .line 195
    const/4 v15, 0x0

    .line 196
    const-wide/16 v17, 0x0

    .line 197
    .line 198
    const/16 v21, 0x7d

    .line 199
    .line 200
    invoke-direct/range {v14 .. v21}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 201
    .line 202
    .line 203
    new-instance v15, LBa/i;

    .line 204
    .line 205
    const/4 v1, 0x6

    .line 206
    invoke-direct {v15, v8, v1}, LBa/i;-><init>(Ljava/lang/Object;I)V

    .line 207
    .line 208
    .line 209
    const/16 v16, 0x0

    .line 210
    .line 211
    const-string v12, "unblock"

    .line 212
    .line 213
    invoke-direct/range {v11 .. v16}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 214
    .line 215
    .line 216
    filled-new-array {v10, v11}, [Lcom/apple/android/music/ui/modal/Z;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    goto :goto_3

    .line 225
    :cond_5
    new-instance v11, Lcom/apple/android/music/ui/modal/Z;

    .line 226
    .line 227
    if-eqz v5, :cond_6

    .line 228
    .line 229
    const v2, 0x7f080346

    .line 230
    .line 231
    .line 232
    :cond_6
    invoke-static {v8, v2}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->w1(Lcom/apple/android/music/social/fragments/SocialProfileFragment;I)Lcom/apple/android/music/ui/modal/X;

    .line 233
    .line 234
    .line 235
    move-result-object v13

    .line 236
    new-instance v14, Lcom/apple/android/music/ui/modal/c0;

    .line 237
    .line 238
    if-eqz v5, :cond_7

    .line 239
    .line 240
    const v1, 0x7f140b75

    .line 241
    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_7
    const v1, 0x7f14056c

    .line 245
    .line 246
    .line 247
    :goto_4
    invoke-virtual {v8, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v16

    .line 251
    const/16 v19, 0x0

    .line 252
    .line 253
    const/16 v20, 0x0

    .line 254
    .line 255
    const/4 v15, 0x0

    .line 256
    const-wide/16 v17, 0x0

    .line 257
    .line 258
    const/16 v21, 0x7d

    .line 259
    .line 260
    invoke-direct/range {v14 .. v21}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 261
    .line 262
    .line 263
    new-instance v15, LO4/u;

    .line 264
    .line 265
    invoke-direct {v15, v8, v4}, LO4/u;-><init>(Ljava/lang/Object;I)V

    .line 266
    .line 267
    .line 268
    const/16 v16, 0x0

    .line 269
    .line 270
    const-string v12, "follow"

    .line 271
    .line 272
    invoke-direct/range {v11 .. v16}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 273
    .line 274
    .line 275
    new-instance v12, Lcom/apple/android/music/ui/modal/Z;

    .line 276
    .line 277
    const v1, 0x7f080328

    .line 278
    .line 279
    .line 280
    invoke-static {v8, v1}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->w1(Lcom/apple/android/music/social/fragments/SocialProfileFragment;I)Lcom/apple/android/music/ui/modal/X;

    .line 281
    .line 282
    .line 283
    move-result-object v14

    .line 284
    new-instance v15, Lcom/apple/android/music/ui/modal/c0;

    .line 285
    .line 286
    const v1, 0x7f14026a

    .line 287
    .line 288
    .line 289
    invoke-virtual {v8, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v17

    .line 293
    const/16 v20, 0x0

    .line 294
    .line 295
    const/16 v21, 0x0

    .line 296
    .line 297
    const/16 v16, 0x0

    .line 298
    .line 299
    const-wide/16 v18, 0x0

    .line 300
    .line 301
    const/16 v22, 0x7d

    .line 302
    .line 303
    invoke-direct/range {v15 .. v22}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 304
    .line 305
    .line 306
    new-instance v1, LF7/c;

    .line 307
    .line 308
    invoke-direct {v1, v8, v3}, LF7/c;-><init>(Ljava/lang/Object;I)V

    .line 309
    .line 310
    .line 311
    const/16 v17, 0x0

    .line 312
    .line 313
    const-string v13, "block"

    .line 314
    .line 315
    move-object/from16 v16, v1

    .line 316
    .line 317
    invoke-direct/range {v12 .. v17}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 318
    .line 319
    .line 320
    new-instance v13, Lcom/apple/android/music/ui/modal/Z;

    .line 321
    .line 322
    const v1, 0x7f08033f

    .line 323
    .line 324
    .line 325
    invoke-static {v8, v1}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->w1(Lcom/apple/android/music/social/fragments/SocialProfileFragment;I)Lcom/apple/android/music/ui/modal/X;

    .line 326
    .line 327
    .line 328
    move-result-object v15

    .line 329
    new-instance v16, Lcom/apple/android/music/ui/modal/c0;

    .line 330
    .line 331
    const v1, 0x7f140836

    .line 332
    .line 333
    .line 334
    invoke-virtual {v8, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v18

    .line 338
    const/16 v21, 0x0

    .line 339
    .line 340
    const/16 v22, 0x0

    .line 341
    .line 342
    const/16 v17, 0x0

    .line 343
    .line 344
    const-wide/16 v19, 0x0

    .line 345
    .line 346
    const/16 v23, 0x7d

    .line 347
    .line 348
    invoke-direct/range {v16 .. v23}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 349
    .line 350
    .line 351
    new-instance v1, LI/A0;

    .line 352
    .line 353
    const/16 v2, 0xc

    .line 354
    .line 355
    invoke-direct {v1, v8, v2}, LI/A0;-><init>(Ljava/lang/Object;I)V

    .line 356
    .line 357
    .line 358
    const/16 v18, 0x0

    .line 359
    .line 360
    const-string v14, "report"

    .line 361
    .line 362
    move-object/from16 v17, v1

    .line 363
    .line 364
    invoke-direct/range {v13 .. v18}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 365
    .line 366
    .line 367
    filled-new-array {v11, v10, v12, v13}, [Lcom/apple/android/music/ui/modal/Z;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    goto/16 :goto_3

    .line 376
    .line 377
    :goto_5
    iget-object v13, v0, Lab/c;->d:Ljava/lang/String;

    .line 378
    .line 379
    if-eqz v13, :cond_8

    .line 380
    .line 381
    new-instance v11, Lcom/apple/android/music/ui/modal/X;

    .line 382
    .line 383
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 384
    .line 385
    sget-object v2, La0/h;->a:La0/g;

    .line 386
    .line 387
    invoke-static {v1, v2}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 388
    .line 389
    .line 390
    move-result-object v15

    .line 391
    const/16 v24, 0x0

    .line 392
    .line 393
    const/16 v25, 0x0

    .line 394
    .line 395
    const/4 v12, 0x0

    .line 396
    const/4 v14, 0x0

    .line 397
    const-wide/16 v16, 0x0

    .line 398
    .line 399
    const/16 v18, 0x0

    .line 400
    .line 401
    const/16 v19, 0x0

    .line 402
    .line 403
    const/16 v20, 0x0

    .line 404
    .line 405
    const/16 v21, 0x0

    .line 406
    .line 407
    const/16 v22, 0x0

    .line 408
    .line 409
    const/16 v23, 0x0

    .line 410
    .line 411
    const v26, 0xffff5

    .line 412
    .line 413
    .line 414
    invoke-direct/range {v11 .. v26}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 415
    .line 416
    .line 417
    move-object v2, v11

    .line 418
    goto :goto_6

    .line 419
    :cond_8
    move-object v2, v6

    .line 420
    :goto_6
    new-instance v3, Lcom/apple/android/music/ui/modal/c0;

    .line 421
    .line 422
    iget-object v13, v0, Lab/c;->b:Ljava/lang/String;

    .line 423
    .line 424
    const/16 v16, 0x0

    .line 425
    .line 426
    const/16 v17, 0x0

    .line 427
    .line 428
    const/4 v12, 0x0

    .line 429
    const-wide/16 v14, 0x0

    .line 430
    .line 431
    const/16 v18, 0x7d

    .line 432
    .line 433
    move-object v11, v3

    .line 434
    invoke-direct/range {v11 .. v18}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 435
    .line 436
    .line 437
    new-instance v1, Lcom/apple/android/music/ui/modal/b1;

    .line 438
    .line 439
    const/4 v4, 0x0

    .line 440
    const/16 v7, 0x14

    .line 441
    .line 442
    const/4 v5, 0x0

    .line 443
    const/4 v6, 0x0

    .line 444
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/ui/modal/b1;-><init>(Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 445
    .line 446
    .line 447
    new-instance v9, Lcom/apple/android/music/ui/modal/O0;

    .line 448
    .line 449
    const/4 v11, 0x0

    .line 450
    const/16 v14, 0x16

    .line 451
    .line 452
    move-object v13, v1

    .line 453
    invoke-direct/range {v9 .. v14}, Lcom/apple/android/music/ui/modal/O0;-><init>(Ljava/util/List;Lcom/apple/android/music/ui/modal/y0;LO0/i;Lcom/apple/android/music/ui/modal/b1;I)V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v8, v9}, LYb/f;->showModalBottomSheet(Lcom/apple/android/music/ui/modal/O0;)V

    .line 457
    .line 458
    .line 459
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 460
    .line 461
    return-object v0

    .line 462
    :pswitch_1
    move-object/from16 v0, p1

    .line 463
    .line 464
    check-cast v0, Ljava/lang/Boolean;

    .line 465
    .line 466
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 467
    .line 468
    .line 469
    sget v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 470
    .line 471
    check-cast v8, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 472
    .line 473
    iget-object v0, v8, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->c:Landroidx/lifecycle/d0;

    .line 474
    .line 475
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    check-cast v0, Lcom/apple/android/music/settings2/model/PinViewModel;

    .line 480
    .line 481
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/model/PinViewModel;->open()V

    .line 482
    .line 483
    .line 484
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 485
    .line 486
    return-object v0

    .line 487
    :pswitch_2
    move-object/from16 v0, p1

    .line 488
    .line 489
    check-cast v0, Ljava/lang/String;

    .line 490
    .line 491
    :try_start_0
    sget-object v1, LD8/f;->a:LD8/f;

    .line 492
    .line 493
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 494
    .line 495
    .line 496
    invoke-static {}, LD8/f;->c()Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v1

    .line 500
    invoke-static {v0, v1}, Lx8/a;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 504
    return-object v0

    .line 505
    :catch_0
    move-exception v0

    .line 506
    invoke-static {}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    sget-object v1, LD8/f;->a:LD8/f;

    .line 513
    .line 514
    check-cast v8, Lcom/apple/android/music/model/PlaybackItem;

    .line 515
    .line 516
    invoke-interface {v8}, Lcom/apple/android/music/model/PlaybackItem;->offlineLyricsFilePath()Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v2

    .line 520
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 521
    .line 522
    .line 523
    invoke-static {v2}, LD8/f;->d(Ljava/lang/String;)V

    .line 524
    .line 525
    .line 526
    throw v0

    .line 527
    :pswitch_3
    move-object/from16 v0, p1

    .line 528
    .line 529
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;

    .line 530
    .line 531
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 532
    .line 533
    check-cast v8, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 534
    .line 535
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$q;->b:[I

    .line 536
    .line 537
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 538
    .line 539
    .line 540
    move-result v0

    .line 541
    aget v0, v1, v0

    .line 542
    .line 543
    if-eq v0, v5, :cond_b

    .line 544
    .line 545
    const/4 v1, 0x2

    .line 546
    if-eq v0, v1, :cond_a

    .line 547
    .line 548
    if-eq v0, v2, :cond_9

    .line 549
    .line 550
    goto :goto_7

    .line 551
    :cond_9
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->s2()V

    .line 552
    .line 553
    .line 554
    goto :goto_7

    .line 555
    :cond_a
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 556
    .line 557
    new-instance v1, Lcom/apple/android/music/player/fragment/E;

    .line 558
    .line 559
    invoke-direct {v1, v8}, Lcom/apple/android/music/player/fragment/E;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 560
    .line 561
    .line 562
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 563
    .line 564
    .line 565
    goto :goto_7

    .line 566
    :cond_b
    iget-object v0, v8, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 567
    .line 568
    new-instance v1, Lcom/apple/android/music/player/fragment/D;

    .line 569
    .line 570
    invoke-direct {v1, v8}, Lcom/apple/android/music/player/fragment/D;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 574
    .line 575
    .line 576
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 577
    .line 578
    return-object v0

    .line 579
    :pswitch_4
    move-object/from16 v0, p1

    .line 580
    .line 581
    check-cast v0, Ljava/lang/Throwable;

    .line 582
    .line 583
    check-cast v8, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 584
    .line 585
    iput-object v6, v8, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->y:LNj/J0;

    .line 586
    .line 587
    if-nez v0, :cond_d

    .line 588
    .line 589
    invoke-virtual {v8}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v0

    .line 597
    check-cast v0, Landroidx/lifecycle/C;

    .line 598
    .line 599
    if-nez v0, :cond_c

    .line 600
    .line 601
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 602
    .line 603
    goto :goto_9

    .line 604
    :cond_c
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 605
    .line 606
    .line 607
    move-result-object v0

    .line 608
    new-instance v1, Lcom/apple/android/music/library3/E;

    .line 609
    .line 610
    invoke-direct {v1, v8, v6}, Lcom/apple/android/music/library3/E;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 611
    .line 612
    .line 613
    invoke-static {v0, v6, v6, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 614
    .line 615
    .line 616
    goto :goto_8

    .line 617
    :cond_d
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 621
    .line 622
    :goto_9
    return-object v0

    .line 623
    :pswitch_5
    move-object/from16 v0, p1

    .line 624
    .line 625
    check-cast v0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 626
    .line 627
    check-cast v8, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;

    .line 628
    .line 629
    invoke-virtual {v8, v0}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 630
    .line 631
    .line 632
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 633
    .line 634
    return-object v0

    .line 635
    :pswitch_6
    move-object/from16 v0, p1

    .line 636
    .line 637
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 638
    .line 639
    sget-object v1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 640
    .line 641
    const-string v1, "result"

    .line 642
    .line 643
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 644
    .line 645
    .line 646
    sget-object v1, Lcom/apple/android/music/common/U0;->CONFIRMATION_REQUIRED:Lcom/apple/android/music/common/U0;

    .line 647
    .line 648
    iget-object v2, v0, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 649
    .line 650
    if-ne v2, v1, :cond_f

    .line 651
    .line 652
    new-instance v1, Lcom/apple/android/music/common/actionsheet/lyrics/f;

    .line 653
    .line 654
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/actionsheet/lyrics/f;-><init>(Lcom/apple/android/music/common/T0;)V

    .line 655
    .line 656
    .line 657
    check-cast v8, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 658
    .line 659
    invoke-virtual {v8}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 660
    .line 661
    .line 662
    move-result-object v0

    .line 663
    if-eqz v0, :cond_e

    .line 664
    .line 665
    new-instance v2, Landroidx/appcompat/app/d$a;

    .line 666
    .line 667
    invoke-direct {v2, v0}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 668
    .line 669
    .line 670
    iget-object v0, v2, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 671
    .line 672
    iget-object v3, v0, Landroidx/appcompat/app/AlertController$b;->a:Landroid/view/ContextThemeWrapper;

    .line 673
    .line 674
    const v4, 0x7f14088c

    .line 675
    .line 676
    .line 677
    invoke-virtual {v3, v4}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 678
    .line 679
    .line 680
    move-result-object v3

    .line 681
    iput-object v3, v0, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 682
    .line 683
    const v0, 0x7f14088b

    .line 684
    .line 685
    .line 686
    invoke-virtual {v2, v0}, Landroidx/appcompat/app/d$a;->a(I)V

    .line 687
    .line 688
    .line 689
    const v0, 0x7f14088a

    .line 690
    .line 691
    .line 692
    invoke-virtual {v2, v0, v1}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 693
    .line 694
    .line 695
    move-result-object v0

    .line 696
    const v2, 0x7f140295

    .line 697
    .line 698
    .line 699
    invoke-virtual {v0, v2, v1}, Landroidx/appcompat/app/d$a;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 700
    .line 701
    .line 702
    move-result-object v0

    .line 703
    invoke-virtual {v0}, Landroidx/appcompat/app/d$a;->d()Landroidx/appcompat/app/d;

    .line 704
    .line 705
    .line 706
    goto :goto_a

    .line 707
    :cond_e
    const/4 v0, -0x1

    .line 708
    invoke-virtual {v1, v6, v0}, Lcom/apple/android/music/common/actionsheet/lyrics/f;->onClick(Landroid/content/DialogInterface;I)V

    .line 709
    .line 710
    .line 711
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 712
    .line 713
    :cond_f
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 714
    .line 715
    return-object v0

    .line 716
    :pswitch_7
    check-cast v8, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 717
    .line 718
    move-object/from16 v0, p1

    .line 719
    .line 720
    check-cast v0, Ljava/lang/Integer;

    .line 721
    .line 722
    invoke-static {v8, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->g1(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Integer;)Lkotlin/Unit;

    .line 723
    .line 724
    .line 725
    move-result-object v0

    .line 726
    return-object v0

    .line 727
    :pswitch_8
    move-object/from16 v0, p1

    .line 728
    .line 729
    check-cast v0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 730
    .line 731
    check-cast v8, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 732
    .line 733
    invoke-virtual {v8}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 734
    .line 735
    .line 736
    move-result-object v1

    .line 737
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 738
    .line 739
    .line 740
    invoke-virtual {v1, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->setData(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V

    .line 741
    .line 742
    .line 743
    invoke-virtual {v8, v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->p1(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V

    .line 744
    .line 745
    .line 746
    iget-object v1, v8, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->T:Lcom/apple/android/music/common/views/CustomTextView;

    .line 747
    .line 748
    if-eqz v1, :cond_10

    .line 749
    .line 750
    new-instance v2, Lcom/apple/android/music/commerce/fragments/g;

    .line 751
    .line 752
    invoke-direct {v2, v8, v7, v0}, Lcom/apple/android/music/commerce/fragments/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 753
    .line 754
    .line 755
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 756
    .line 757
    .line 758
    :cond_10
    iget-object v1, v8, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->Q:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 759
    .line 760
    if-eqz v1, :cond_11

    .line 761
    .line 762
    new-instance v2, Lcom/apple/android/music/commerce/fragments/h;

    .line 763
    .line 764
    invoke-direct {v2, v8, v0}, Lcom/apple/android/music/commerce/fragments/h;-><init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V

    .line 765
    .line 766
    .line 767
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 768
    .line 769
    .line 770
    :cond_11
    invoke-virtual {v8}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 771
    .line 772
    .line 773
    move-result-object v1

    .line 774
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getContinuePurchaseAfterAuth()Z

    .line 775
    .line 776
    .line 777
    move-result v1

    .line 778
    if-eqz v1, :cond_12

    .line 779
    .line 780
    invoke-virtual {v8}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 781
    .line 782
    .line 783
    move-result-object v1

    .line 784
    invoke-virtual {v1, v7}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->setContinuePurchaseAfterAuth(Z)V

    .line 785
    .line 786
    .line 787
    invoke-virtual {v8}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 788
    .line 789
    .line 790
    move-result-object v1

    .line 791
    invoke-virtual {v1, v7}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->setNoLongerStudentFlow(Z)V

    .line 792
    .line 793
    .line 794
    invoke-virtual {v8, v0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->s1(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V

    .line 795
    .line 796
    .line 797
    :cond_12
    invoke-virtual {v8, v7, v7}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 798
    .line 799
    .line 800
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 801
    .line 802
    invoke-static {v8, v6}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 803
    .line 804
    .line 805
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 806
    .line 807
    return-object v0

    .line 808
    :pswitch_9
    move-object/from16 v0, p1

    .line 809
    .line 810
    check-cast v0, LV0/M;

    .line 811
    .line 812
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 813
    .line 814
    .line 815
    check-cast v8, Loi/a;

    .line 816
    .line 817
    invoke-interface {v8}, Loi/a;->invoke()Ljava/lang/Object;

    .line 818
    .line 819
    .line 820
    move-result-object v1

    .line 821
    check-cast v1, Ljava/lang/Number;

    .line 822
    .line 823
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 824
    .line 825
    .line 826
    move-result v1

    .line 827
    invoke-interface {v0, v1}, LV0/M;->r0(F)V

    .line 828
    .line 829
    .line 830
    invoke-interface {v0, v1}, LV0/M;->f1(F)V

    .line 831
    .line 832
    .line 833
    invoke-interface {v0, v1}, LV0/M;->r(F)V

    .line 834
    .line 835
    .line 836
    const/high16 v1, 0x3f000000    # 0.5f

    .line 837
    .line 838
    invoke-static {v1, v1}, LV0/q;->a(FF)J

    .line 839
    .line 840
    .line 841
    move-result-wide v1

    .line 842
    invoke-interface {v0, v1, v2}, LV0/M;->y0(J)V

    .line 843
    .line 844
    .line 845
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 846
    .line 847
    return-object v0

    .line 848
    :pswitch_a
    move-object/from16 v0, p1

    .line 849
    .line 850
    check-cast v0, LV0/M;

    .line 851
    .line 852
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 853
    .line 854
    .line 855
    check-cast v8, LV0/n;

    .line 856
    .line 857
    invoke-interface {v0, v8}, LV0/M;->L(LV0/b0;)V

    .line 858
    .line 859
    .line 860
    invoke-interface {v0, v7}, LV0/M;->v0(Z)V

    .line 861
    .line 862
    .line 863
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 864
    .line 865
    return-object v0

    .line 866
    :pswitch_b
    move-object/from16 v0, p1

    .line 867
    .line 868
    check-cast v0, Lz0/S;

    .line 869
    .line 870
    const-string v1, "$this$DisposableEffect"

    .line 871
    .line 872
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 873
    .line 874
    .line 875
    new-instance v0, LUa/a0;

    .line 876
    .line 877
    check-cast v8, Lz0/t0;

    .line 878
    .line 879
    invoke-direct {v0, v8}, LUa/a0;-><init>(Lz0/t0;)V

    .line 880
    .line 881
    .line 882
    return-object v0

    .line 883
    :pswitch_c
    move-object/from16 v9, p1

    .line 884
    .line 885
    check-cast v9, LX0/e;

    .line 886
    .line 887
    const-string v0, "$this$drawBehind"

    .line 888
    .line 889
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 890
    .line 891
    .line 892
    invoke-interface {v9}, LX0/e;->c()J

    .line 893
    .line 894
    .line 895
    move-result-wide v0

    .line 896
    invoke-static {v0, v1}, LU0/f;->c(J)F

    .line 897
    .line 898
    .line 899
    move-result v0

    .line 900
    const/high16 v1, 0x40000000    # 2.0f

    .line 901
    .line 902
    div-float v12, v0, v1

    .line 903
    .line 904
    invoke-interface {v9}, LX0/e;->c()J

    .line 905
    .line 906
    .line 907
    move-result-wide v2

    .line 908
    const/16 v0, 0x20

    .line 909
    .line 910
    shr-long/2addr v2, v0

    .line 911
    long-to-int v2, v2

    .line 912
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 913
    .line 914
    .line 915
    move-result v2

    .line 916
    div-float/2addr v2, v1

    .line 917
    invoke-interface {v9}, LX0/e;->c()J

    .line 918
    .line 919
    .line 920
    move-result-wide v3

    .line 921
    const-wide v5, 0xffffffffL

    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    and-long/2addr v3, v5

    .line 927
    long-to-int v3, v3

    .line 928
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 929
    .line 930
    .line 931
    move-result v3

    .line 932
    div-float/2addr v3, v1

    .line 933
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 934
    .line 935
    .line 936
    move-result v1

    .line 937
    int-to-long v1, v1

    .line 938
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 939
    .line 940
    .line 941
    move-result v3

    .line 942
    int-to-long v3, v3

    .line 943
    shl-long v0, v1, v0

    .line 944
    .line 945
    and-long v2, v3, v5

    .line 946
    .line 947
    or-long v13, v0, v2

    .line 948
    .line 949
    check-cast v8, LSb/g4;

    .line 950
    .line 951
    const/16 v16, 0x0

    .line 952
    .line 953
    const/16 v17, 0x0

    .line 954
    .line 955
    iget-wide v10, v8, LSb/g4;->c:J

    .line 956
    .line 957
    const/4 v15, 0x0

    .line 958
    const/16 v18, 0x78

    .line 959
    .line 960
    invoke-static/range {v9 .. v18}, LX0/e;->k1(LX0/e;JFJLX0/f;LV0/B;II)V

    .line 961
    .line 962
    .line 963
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 964
    .line 965
    return-object v0

    .line 966
    :pswitch_d
    move-object/from16 v0, p1

    .line 967
    .line 968
    check-cast v0, Ljava/lang/Boolean;

    .line 969
    .line 970
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 971
    .line 972
    .line 973
    move-result v0

    .line 974
    check-cast v8, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 975
    .line 976
    invoke-static {v8, v0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->f(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;

    .line 977
    .line 978
    .line 979
    move-result-object v0

    .line 980
    return-object v0

    .line 981
    :pswitch_e
    move-object/from16 v0, p1

    .line 982
    .line 983
    check-cast v0, Lp1/I0;

    .line 984
    .line 985
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 986
    .line 987
    .line 988
    const-string v1, "paddingValues"

    .line 989
    .line 990
    iget-object v0, v0, Lp1/I0;->a:Lbi/u;

    .line 991
    .line 992
    check-cast v8, LS/R0;

    .line 993
    .line 994
    invoke-virtual {v0, v1, v8}, Lbi/u;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 995
    .line 996
    .line 997
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 998
    .line 999
    return-object v0

    .line 1000
    nop

    .line 1001
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
