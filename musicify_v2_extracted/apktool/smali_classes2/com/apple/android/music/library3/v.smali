.class public final Lcom/apple/android/music/library3/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LCk/q;",
        "Ljava/lang/Boolean;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic c:LSb/F5;

.field public final synthetic d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Z

.field public final synthetic f:I

.field public final synthetic g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library3/LibraryComposeContentFragment;LSb/F5;Loi/a;ZILjava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/v;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/v;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/v;->c:LSb/F5;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/v;->d:Loi/a;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/android/music/library3/v;->e:Z

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/android/music/library3/v;->f:I

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/library3/v;->g:Ljava/util/List;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x3

    .line 2
    move-object v1, p1

    .line 3
    check-cast v1, LCk/q;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-object v8, p3

    .line 11
    check-cast v8, Lz0/n;

    .line 12
    .line 13
    check-cast p4, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const-string p2, "$this$ReorderableItem"

    .line 20
    .line 21
    invoke-static {v1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 p2, p1, 0x6

    .line 25
    .line 26
    if-nez p2, :cond_1

    .line 27
    .line 28
    invoke-interface {v8, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_0

    .line 33
    .line 34
    const/4 p2, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p2, 0x2

    .line 37
    :goto_0
    or-int/2addr p1, p2

    .line 38
    :cond_1
    and-int/lit16 p2, p1, 0x83

    .line 39
    .line 40
    const/16 p3, 0x82

    .line 41
    .line 42
    if-ne p2, p3, :cond_3

    .line 43
    .line 44
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-nez p2, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {v8}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_6

    .line 55
    .line 56
    :cond_3
    :goto_1
    iget-object v2, p0, Lcom/apple/android/music/library3/v;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 57
    .line 58
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    const p3, 0x29f3e954

    .line 67
    .line 68
    .line 69
    invoke-interface {v8, p3}, Lz0/n;->P(I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    sget-object p4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 77
    .line 78
    if-ne p3, p4, :cond_4

    .line 79
    .line 80
    sget-object p3, Lcom/apple/android/music/library3/u;->a:Lcom/apple/android/music/library3/u;

    .line 81
    .line 82
    invoke-interface {v8, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_4
    check-cast p3, Loi/a;

    .line 86
    .line 87
    invoke-interface {v8}, Lz0/n;->J()V

    .line 88
    .line 89
    .line 90
    const/16 v3, 0x30

    .line 91
    .line 92
    invoke-static {p2, p3, v8, v3}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    check-cast p2, Lz0/t0;

    .line 97
    .line 98
    sget-object p3, LO0/i$a;->a:LO0/i$a;

    .line 99
    .line 100
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 101
    .line 102
    const/4 v4, 0x0

    .line 103
    invoke-static {v3, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-interface {v8}, Lz0/n;->m()J

    .line 108
    .line 109
    .line 110
    move-result-wide v4

    .line 111
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-static {p3, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 120
    .line 121
    .line 122
    move-result-object p3

    .line 123
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 124
    .line 125
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 129
    .line 130
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    if-eqz v7, :cond_f

    .line 135
    .line 136
    invoke-interface {v8}, Lz0/n;->G()V

    .line 137
    .line 138
    .line 139
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    if-eqz v7, :cond_5

    .line 144
    .line 145
    invoke-interface {v8, v6}, Lz0/n;->H(Loi/a;)V

    .line 146
    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_5
    invoke-interface {v8}, Lz0/n;->r()V

    .line 150
    .line 151
    .line 152
    :goto_2
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 153
    .line 154
    invoke-static {v3, v6, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 155
    .line 156
    .line 157
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 158
    .line 159
    invoke-static {v5, v3, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 167
    .line 168
    invoke-static {v8, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 169
    .line 170
    .line 171
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 172
    .line 173
    invoke-static {v8, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 174
    .line 175
    .line 176
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 177
    .line 178
    invoke-static {p3, v3, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 179
    .line 180
    .line 181
    const p3, -0x50b8b907

    .line 182
    .line 183
    .line 184
    invoke-interface {v8, p3}, Lz0/n;->P(I)V

    .line 185
    .line 186
    .line 187
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p3

    .line 191
    check-cast p3, Ljava/lang/Boolean;

    .line 192
    .line 193
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 194
    .line 195
    .line 196
    move-result p3

    .line 197
    iget-object v6, p0, Lcom/apple/android/music/library3/v;->c:LSb/F5;

    .line 198
    .line 199
    iget-object v5, p0, Lcom/apple/android/music/library3/v;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 200
    .line 201
    if-eqz p3, :cond_a

    .line 202
    .line 203
    invoke-virtual {v5}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    iget-object v4, v5, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->M:Lcom/apple/android/music/common/t0;

    .line 208
    .line 209
    const p3, -0x50b8930d

    .line 210
    .line 211
    .line 212
    invoke-interface {v8, p3}, Lz0/n;->P(I)V

    .line 213
    .line 214
    .line 215
    invoke-interface {v8, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result p3

    .line 219
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    if-nez p3, :cond_6

    .line 224
    .line 225
    if-ne v7, p4, :cond_7

    .line 226
    .line 227
    :cond_6
    new-instance v7, LHi/G;

    .line 228
    .line 229
    invoke-direct {v7, v5, v0}, LHi/G;-><init>(Ljava/lang/Object;I)V

    .line 230
    .line 231
    .line 232
    invoke-interface {v8, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    :cond_7
    check-cast v7, Loi/a;

    .line 236
    .line 237
    invoke-interface {v8}, Lz0/n;->J()V

    .line 238
    .line 239
    .line 240
    const p3, -0x50b87af6

    .line 241
    .line 242
    .line 243
    invoke-interface {v8, p3}, Lz0/n;->P(I)V

    .line 244
    .line 245
    .line 246
    invoke-interface {v8, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result p3

    .line 250
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    if-nez p3, :cond_8

    .line 255
    .line 256
    if-ne v9, p4, :cond_9

    .line 257
    .line 258
    :cond_8
    new-instance v9, LRi/F;

    .line 259
    .line 260
    invoke-direct {v9, v5, v0}, LRi/F;-><init>(Ljava/lang/Object;I)V

    .line 261
    .line 262
    .line 263
    invoke-interface {v8, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    :cond_9
    check-cast v9, Loi/l;

    .line 267
    .line 268
    invoke-interface {v8}, Lz0/n;->J()V

    .line 269
    .line 270
    .line 271
    move-object v10, v8

    .line 272
    move-object v8, v5

    .line 273
    move-object v5, v7

    .line 274
    move-object v7, v9

    .line 275
    move-object v9, v10

    .line 276
    invoke-static/range {v2 .. v9}, Lcom/apple/android/music/library3/librarypin/k;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/common/t0;Loi/a;Loi/l;Loi/l;LN8/q;Lz0/n;)Lcom/apple/android/music/ui/modal/O0;

    .line 277
    .line 278
    .line 279
    move-result-object p3

    .line 280
    move-object v0, v6

    .line 281
    move-object v5, v8

    .line 282
    move-object v8, v9

    .line 283
    invoke-virtual {v5, p3}, LYb/f;->showModalBottomSheet(Lcom/apple/android/music/ui/modal/O0;)V

    .line 284
    .line 285
    .line 286
    sget-object p3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 287
    .line 288
    invoke-interface {p2, p3}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    goto :goto_3

    .line 292
    :cond_a
    move-object v0, v6

    .line 293
    :goto_3
    invoke-interface {v8}, Lz0/n;->J()V

    .line 294
    .line 295
    .line 296
    sget p3, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 297
    .line 298
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getFetchableArtworkToken()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    const p3, -0x50b81490

    .line 305
    .line 306
    .line 307
    invoke-interface {v8, p3}, Lz0/n;->P(I)V

    .line 308
    .line 309
    .line 310
    invoke-interface {v8, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result p3

    .line 314
    iget-boolean v4, p0, Lcom/apple/android/music/library3/v;->e:Z

    .line 315
    .line 316
    invoke-interface {v8, v4}, Lz0/n;->c(Z)Z

    .line 317
    .line 318
    .line 319
    move-result v3

    .line 320
    or-int/2addr p3, v3

    .line 321
    invoke-interface {v8, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v3

    .line 325
    or-int/2addr p3, v3

    .line 326
    iget v6, p0, Lcom/apple/android/music/library3/v;->f:I

    .line 327
    .line 328
    invoke-interface {v8, v6}, Lz0/n;->e(I)Z

    .line 329
    .line 330
    .line 331
    move-result v3

    .line 332
    or-int/2addr p3, v3

    .line 333
    iget-object v7, p0, Lcom/apple/android/music/library3/v;->g:Ljava/util/List;

    .line 334
    .line 335
    invoke-interface {v8, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v3

    .line 339
    or-int/2addr p3, v3

    .line 340
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    if-nez p3, :cond_b

    .line 345
    .line 346
    if-ne v3, p4, :cond_c

    .line 347
    .line 348
    :cond_b
    move-object v3, v2

    .line 349
    goto :goto_4

    .line 350
    :cond_c
    move-object v10, v3

    .line 351
    move-object v3, v2

    .line 352
    move-object v2, v10

    .line 353
    goto :goto_5

    .line 354
    :goto_4
    new-instance v2, Lcom/apple/android/music/library3/s;

    .line 355
    .line 356
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/library3/s;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLcom/apple/android/music/library3/LibraryComposeContentFragment;ILjava/util/List;)V

    .line 357
    .line 358
    .line 359
    invoke-interface {v8, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 360
    .line 361
    .line 362
    :goto_5
    check-cast v2, Loi/a;

    .line 363
    .line 364
    invoke-interface {v8}, Lz0/n;->J()V

    .line 365
    .line 366
    .line 367
    const p3, -0x50b7aa4e

    .line 368
    .line 369
    .line 370
    invoke-interface {v8, p3}, Lz0/n;->P(I)V

    .line 371
    .line 372
    .line 373
    invoke-interface {v8, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result p3

    .line 377
    invoke-interface {v8, v4}, Lz0/n;->c(Z)Z

    .line 378
    .line 379
    .line 380
    move-result v6

    .line 381
    or-int/2addr p3, v6

    .line 382
    invoke-interface {v8, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v6

    .line 386
    or-int/2addr p3, v6

    .line 387
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v6

    .line 391
    if-nez p3, :cond_d

    .line 392
    .line 393
    if-ne v6, p4, :cond_e

    .line 394
    .line 395
    :cond_d
    new-instance v6, Lcom/apple/android/music/library3/t;

    .line 396
    .line 397
    invoke-direct {v6, v5, p2, v4}, Lcom/apple/android/music/library3/t;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;Z)V

    .line 398
    .line 399
    .line 400
    invoke-interface {v8, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 401
    .line 402
    .line 403
    :cond_e
    move-object v5, v6

    .line 404
    check-cast v5, Loi/a;

    .line 405
    .line 406
    invoke-interface {v8}, Lz0/n;->J()V

    .line 407
    .line 408
    .line 409
    and-int/lit8 v9, p1, 0xe

    .line 410
    .line 411
    iget-object p0, p0, Lcom/apple/android/music/library3/v;->d:Loi/a;

    .line 412
    .line 413
    move-object v7, v0

    .line 414
    move v6, v4

    .line 415
    move-object v4, v2

    .line 416
    move-object v2, v3

    .line 417
    move-object v3, p0

    .line 418
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->b(LCk/q;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Loi/a;ZLoi/l;Lz0/n;I)V

    .line 419
    .line 420
    .line 421
    invoke-interface {v8}, Lz0/n;->u()V

    .line 422
    .line 423
    .line 424
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 425
    .line 426
    return-object p0

    .line 427
    :cond_f
    invoke-static {}, LNj/K;->g()V

    .line 428
    .line 429
    .line 430
    const/4 p0, 0x0

    .line 431
    throw p0
.end method
