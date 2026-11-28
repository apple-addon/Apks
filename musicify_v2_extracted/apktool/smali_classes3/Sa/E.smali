.class public final synthetic LSa/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LSa/E;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/AppleMusicApplication;)V
    .locals 0

    .line 2
    const/4 p1, 0x1

    iput p1, p0, LSa/E;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x4

    .line 5
    iget p0, p0, LSa/E;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const-string p0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"

    .line 11
    .line 12
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p1, Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const/4 v2, 0x0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    check-cast p0, Lz1/h;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object p0, v2

    .line 28
    :goto_0
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    check-cast v1, Ljava/lang/Integer;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move-object v1, v2

    .line 41
    :goto_1
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    check-cast v0, Ljava/lang/Integer;

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    move-object v0, v2

    .line 58
    :goto_2
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    if-eqz v3, :cond_3

    .line 70
    .line 71
    check-cast v3, Ljava/lang/String;

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    move-object v3, v2

    .line 75
    :goto_3
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    sget-object v4, Lz1/H$c;->a:[I

    .line 79
    .line 80
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    aget p0, v4, p0

    .line 85
    .line 86
    const/4 v4, 0x1

    .line 87
    packed-switch p0, :pswitch_data_1

    .line 88
    .line 89
    .line 90
    new-instance p0, Lai/n;

    .line 91
    .line 92
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 93
    .line 94
    .line 95
    throw p0

    .line 96
    :pswitch_0
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-eqz p0, :cond_4

    .line 101
    .line 102
    move-object v2, p0

    .line 103
    check-cast v2, Ljava/lang/String;

    .line 104
    .line 105
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    new-instance p0, Lz1/c$d;

    .line 109
    .line 110
    new-instance p1, Lz1/N;

    .line 111
    .line 112
    invoke-direct {p1, v2}, Lz1/N;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-direct {p0, p1, v1, v0, v3}, Lz1/c$d;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 116
    .line 117
    .line 118
    goto/16 :goto_a

    .line 119
    .line 120
    :pswitch_1
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    sget-object p1, Lz1/H;->g:LL0/u;

    .line 125
    .line 126
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 127
    .line 128
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    if-eqz v4, :cond_5

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_5
    if-eqz p0, :cond_6

    .line 136
    .line 137
    iget-object p1, p1, LL0/u;->b:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast p1, Loi/l;

    .line 140
    .line 141
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    move-object v2, p0

    .line 146
    check-cast v2, Lz1/o$a;

    .line 147
    .line 148
    :cond_6
    :goto_4
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    new-instance p0, Lz1/c$d;

    .line 152
    .line 153
    invoke-direct {p0, v2, v1, v0, v3}, Lz1/c$d;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 154
    .line 155
    .line 156
    goto/16 :goto_a

    .line 157
    .line 158
    :pswitch_2
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    sget-object p1, Lz1/H;->f:LL0/u;

    .line 163
    .line 164
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 165
    .line 166
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    if-eqz v4, :cond_7

    .line 171
    .line 172
    goto :goto_5

    .line 173
    :cond_7
    if-eqz p0, :cond_8

    .line 174
    .line 175
    iget-object p1, p1, LL0/u;->b:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast p1, Loi/l;

    .line 178
    .line 179
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    move-object v2, p0

    .line 184
    check-cast v2, Lz1/o$b;

    .line 185
    .line 186
    :cond_8
    :goto_5
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    new-instance p0, Lz1/c$d;

    .line 190
    .line 191
    invoke-direct {p0, v2, v1, v0, v3}, Lz1/c$d;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 192
    .line 193
    .line 194
    goto/16 :goto_a

    .line 195
    .line 196
    :pswitch_3
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    sget-object p1, Lz1/H;->e:LL0/u;

    .line 201
    .line 202
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 203
    .line 204
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    if-eqz v4, :cond_9

    .line 209
    .line 210
    goto :goto_6

    .line 211
    :cond_9
    if-eqz p0, :cond_a

    .line 212
    .line 213
    iget-object p1, p1, LL0/u;->b:Ljava/lang/Object;

    .line 214
    .line 215
    check-cast p1, Loi/l;

    .line 216
    .line 217
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    move-object v2, p0

    .line 222
    check-cast v2, Lz1/a0;

    .line 223
    .line 224
    :cond_a
    :goto_6
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    new-instance p0, Lz1/c$d;

    .line 228
    .line 229
    invoke-direct {p0, v2, v1, v0, v3}, Lz1/c$d;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 230
    .line 231
    .line 232
    goto/16 :goto_a

    .line 233
    .line 234
    :pswitch_4
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    sget-object p1, Lz1/H;->d:LL0/u;

    .line 239
    .line 240
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 241
    .line 242
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v4

    .line 246
    if-eqz v4, :cond_b

    .line 247
    .line 248
    goto :goto_7

    .line 249
    :cond_b
    if-eqz p0, :cond_c

    .line 250
    .line 251
    iget-object p1, p1, LL0/u;->b:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast p1, Loi/l;

    .line 254
    .line 255
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    move-object v2, p0

    .line 260
    check-cast v2, Lz1/b0;

    .line 261
    .line 262
    :cond_c
    :goto_7
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    new-instance p0, Lz1/c$d;

    .line 266
    .line 267
    invoke-direct {p0, v2, v1, v0, v3}, Lz1/c$d;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 268
    .line 269
    .line 270
    goto :goto_a

    .line 271
    :pswitch_5
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    sget-object p1, Lz1/H;->i:LL0/u;

    .line 276
    .line 277
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 278
    .line 279
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v4

    .line 283
    if-eqz v4, :cond_d

    .line 284
    .line 285
    goto :goto_8

    .line 286
    :cond_d
    if-eqz p0, :cond_e

    .line 287
    .line 288
    iget-object p1, p1, LL0/u;->b:Ljava/lang/Object;

    .line 289
    .line 290
    check-cast p1, Loi/l;

    .line 291
    .line 292
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    move-object v2, p0

    .line 297
    check-cast v2, Lz1/L;

    .line 298
    .line 299
    :cond_e
    :goto_8
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    new-instance p0, Lz1/c$d;

    .line 303
    .line 304
    invoke-direct {p0, v2, v1, v0, v3}, Lz1/c$d;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 305
    .line 306
    .line 307
    goto :goto_a

    .line 308
    :pswitch_6
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object p0

    .line 312
    sget-object p1, Lz1/H;->h:LL0/u;

    .line 313
    .line 314
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 315
    .line 316
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v4

    .line 320
    if-eqz v4, :cond_f

    .line 321
    .line 322
    goto :goto_9

    .line 323
    :cond_f
    if-eqz p0, :cond_10

    .line 324
    .line 325
    iget-object p1, p1, LL0/u;->b:Ljava/lang/Object;

    .line 326
    .line 327
    check-cast p1, Loi/l;

    .line 328
    .line 329
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object p0

    .line 333
    move-object v2, p0

    .line 334
    check-cast v2, Lz1/y;

    .line 335
    .line 336
    :cond_10
    :goto_9
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    new-instance p0, Lz1/c$d;

    .line 340
    .line 341
    invoke-direct {p0, v2, v1, v0, v3}, Lz1/c$d;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 342
    .line 343
    .line 344
    :goto_a
    return-object p0

    .line 345
    :pswitch_7
    check-cast p1, Lz1/Q;

    .line 346
    .line 347
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 348
    .line 349
    return-object p0

    .line 350
    :pswitch_8
    check-cast p1, Lw1/L;

    .line 351
    .line 352
    new-instance p0, Lw1/n;

    .line 353
    .line 354
    new-instance v0, LN0/l;

    .line 355
    .line 356
    invoke-direct {v0, v3}, LN0/l;-><init>(I)V

    .line 357
    .line 358
    .line 359
    new-instance v1, LN0/l;

    .line 360
    .line 361
    invoke-direct {v1, v3}, LN0/l;-><init>(I)V

    .line 362
    .line 363
    .line 364
    invoke-direct {p0, v0, v1}, Lw1/n;-><init>(Loi/a;Loi/a;)V

    .line 365
    .line 366
    .line 367
    sget-object v0, Lw1/H;->a:[Lvi/l;

    .line 368
    .line 369
    sget-object v0, Lw1/D;->v:Lw1/K;

    .line 370
    .line 371
    sget-object v1, Lw1/H;->a:[Lvi/l;

    .line 372
    .line 373
    const/16 v2, 0xd

    .line 374
    .line 375
    aget-object v1, v1, v2

    .line 376
    .line 377
    invoke-interface {p1, v0, p0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 378
    .line 379
    .line 380
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 381
    .line 382
    return-object p0

    .line 383
    :pswitch_9
    check-cast p1, LI/X$b;

    .line 384
    .line 385
    const/16 p0, 0x534

    .line 386
    .line 387
    iput p0, p1, LI/Y;->a:I

    .line 388
    .line 389
    const/4 p0, 0x0

    .line 390
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 391
    .line 392
    .line 393
    move-result-object p0

    .line 394
    const/16 v0, 0x29a

    .line 395
    .line 396
    invoke-virtual {p1, v0, p0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 397
    .line 398
    .line 399
    move-result-object p0

    .line 400
    sget-object v0, Lq0/o0;->b:LI/w;

    .line 401
    .line 402
    iput-object v0, p0, LAj/C;->b:Ljava/lang/Object;

    .line 403
    .line 404
    const/high16 p0, 0x43910000    # 290.0f

    .line 405
    .line 406
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 407
    .line 408
    .line 409
    move-result-object p0

    .line 410
    iget v0, p1, LI/Y;->a:I

    .line 411
    .line 412
    invoke-virtual {p1, v0, p0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 413
    .line 414
    .line 415
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 416
    .line 417
    return-object p0

    .line 418
    :pswitch_a
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;

    .line 419
    .line 420
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->a(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)Lcom/apple/mediaservices/amskit/webcontainers/RunnableIWebAction;

    .line 421
    .line 422
    .line 423
    move-result-object p0

    .line 424
    return-object p0

    .line 425
    :pswitch_b
    check-cast p1, Ljava/lang/Boolean;

    .line 426
    .line 427
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 428
    .line 429
    .line 430
    move-result p0

    .line 431
    sget p1, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 432
    .line 433
    invoke-static {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/proxy/SVProxyLogger$SVProxyLoggerNative;->setLoggerEnabled(Z)V

    .line 434
    .line 435
    .line 436
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 437
    .line 438
    return-object p0

    .line 439
    :pswitch_c
    check-cast p1, Lgk/g;

    .line 440
    .line 441
    invoke-static {p1}, Lcom/apple/android/music/model/notifications/NotificationSerializer;->a(Lgk/g;)Lkotlin/Unit;

    .line 442
    .line 443
    .line 444
    move-result-object p0

    .line 445
    return-object p0

    .line 446
    :pswitch_d
    check-cast p1, Lcom/apple/android/music/common/y;

    .line 447
    .line 448
    const-string p0, "it"

    .line 449
    .line 450
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    iget-object p0, p1, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 454
    .line 455
    if-eqz p0, :cond_11

    .line 456
    .line 457
    invoke-virtual {p0}, Lcom/apple/android/music/common/z;->p()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object p0

    .line 461
    goto :goto_b

    .line 462
    :cond_11
    const-string p0, "null"

    .line 463
    .line 464
    :goto_b
    return-object p0

    .line 465
    :pswitch_e
    check-cast p1, LKf/g;

    .line 466
    .line 467
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 468
    .line 469
    if-nez p1, :cond_12

    .line 470
    .line 471
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 472
    .line 473
    goto/16 :goto_10

    .line 474
    .line 475
    :cond_12
    invoke-virtual {p1}, LKf/g;->d()Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object p0

    .line 479
    invoke-virtual {p1}, LKf/g;->f()Ljava/lang/Integer;

    .line 480
    .line 481
    .line 482
    move-result-object v3

    .line 483
    if-eqz v3, :cond_13

    .line 484
    .line 485
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 486
    .line 487
    .line 488
    move-result v3

    .line 489
    goto :goto_c

    .line 490
    :cond_13
    move v3, v2

    .line 491
    :goto_c
    invoke-virtual {p1}, LKf/g;->a()Ljava/lang/Integer;

    .line 492
    .line 493
    .line 494
    move-result-object v4

    .line 495
    sget-object v5, Lja/b;->a:Lja/b;

    .line 496
    .line 497
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 498
    .line 499
    .line 500
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 501
    .line 502
    .line 503
    move-result-object v5

    .line 504
    const/4 v6, -0x1

    .line 505
    if-eqz v4, :cond_14

    .line 506
    .line 507
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 508
    .line 509
    .line 510
    move-result v4

    .line 511
    goto :goto_d

    .line 512
    :cond_14
    move v4, v6

    .line 513
    :goto_d
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 514
    .line 515
    .line 516
    move-result-object v4

    .line 517
    sget-object v7, Lja/b;->b:LO2/e$a;

    .line 518
    .line 519
    invoke-virtual {v5, v7, v4}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 520
    .line 521
    .line 522
    invoke-virtual {p1}, LKf/g;->c()Ljava/lang/Integer;

    .line 523
    .line 524
    .line 525
    move-result-object v4

    .line 526
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 527
    .line 528
    .line 529
    move-result-object v5

    .line 530
    if-eqz v4, :cond_15

    .line 531
    .line 532
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 533
    .line 534
    .line 535
    move-result v6

    .line 536
    :cond_15
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 537
    .line 538
    .line 539
    move-result-object v4

    .line 540
    sget-object v6, Lja/b;->c:LO2/e$a;

    .line 541
    .line 542
    invoke-virtual {v5, v6, v4}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {p1}, LKf/g;->b()Ljava/lang/Integer;

    .line 546
    .line 547
    .line 548
    move-result-object p1

    .line 549
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 550
    .line 551
    .line 552
    move-result-object v4

    .line 553
    if-eqz p1, :cond_16

    .line 554
    .line 555
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 556
    .line 557
    .line 558
    move-result v2

    .line 559
    :cond_16
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 560
    .line 561
    .line 562
    move-result-object p1

    .line 563
    sget-object v2, Lja/b;->h:LO2/e$a;

    .line 564
    .line 565
    invoke-virtual {v4, v2, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 566
    .line 567
    .line 568
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 569
    .line 570
    .line 571
    move-result-object p1

    .line 572
    if-nez p0, :cond_17

    .line 573
    .line 574
    const-string v2, ""

    .line 575
    .line 576
    goto :goto_e

    .line 577
    :cond_17
    move-object v2, p0

    .line 578
    :goto_e
    sget-object v4, Lja/b;->d:LO2/e$a;

    .line 579
    .line 580
    invoke-virtual {p1, v4, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 581
    .line 582
    .line 583
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 584
    .line 585
    .line 586
    move-result-object p1

    .line 587
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 588
    .line 589
    .line 590
    move-result-object v2

    .line 591
    sget-object v4, Lja/b;->g:LO2/e$a;

    .line 592
    .line 593
    invoke-virtual {p1, v4, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 594
    .line 595
    .line 596
    if-eq v3, v1, :cond_18

    .line 597
    .line 598
    if-eq v3, v0, :cond_18

    .line 599
    .line 600
    goto :goto_f

    .line 601
    :cond_18
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->b()Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;

    .line 602
    .line 603
    .line 604
    move-result-object p1

    .line 605
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;->get()Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterNative;

    .line 606
    .line 607
    .line 608
    move-result-object p1

    .line 609
    new-instance v0, Ljava/lang/StringBuilder;

    .line 610
    .line 611
    const-string v1, "Google Play Age Signals significant change status: "

    .line 612
    .line 613
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 614
    .line 615
    .line 616
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 617
    .line 618
    .line 619
    const-string v1, " installId "

    .line 620
    .line 621
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 622
    .line 623
    .line 624
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 625
    .line 626
    .line 627
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object p0

    .line 631
    invoke-virtual {p1, p0}, Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterNative;->logError(Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    :goto_f
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 635
    .line 636
    :goto_10
    return-object p0

    .line 637
    :pswitch_f
    check-cast p1, Ljava/lang/Boolean;

    .line 638
    .line 639
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 640
    .line 641
    .line 642
    move-result p0

    .line 643
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->B(Z)Lkotlin/Unit;

    .line 644
    .line 645
    .line 646
    move-result-object p0

    .line 647
    return-object p0

    .line 648
    nop

    .line 649
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch

    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
