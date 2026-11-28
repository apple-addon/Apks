.class public final Lwa/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILjava/util/List;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Loi/l;Ljava/lang/String;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Lcom/apple/android/music/mediaapi/models/MusicSummaries;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lwa/s;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lwa/s;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/s;->c:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 9
    .line 10
    iput-object p4, p0, Lwa/s;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Lwa/s;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lwa/s;->f:Loi/a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 28
    .line 29
    const/high16 p1, 0x3f800000    # 1.0f

    .line 30
    .line 31
    invoke-static {v6, p1}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-static {v0, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v5}, Lz0/n;->m()J

    .line 43
    .line 44
    .line 45
    move-result-wide v3

    .line 46
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-static {p2, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 59
    .line 60
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 64
    .line 65
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    if-eqz v8, :cond_a

    .line 70
    .line 71
    invoke-interface {v5}, Lz0/n;->G()V

    .line 72
    .line 73
    .line 74
    invoke-interface {v5}, Lz0/n;->g()Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_2

    .line 79
    .line 80
    invoke-interface {v5, v7}, Lz0/n;->H(Loi/a;)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-interface {v5}, Lz0/n;->r()V

    .line 85
    .line 86
    .line 87
    :goto_1
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 88
    .line 89
    invoke-static {v2, v7, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 90
    .line 91
    .line 92
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 93
    .line 94
    invoke-static {v4, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 102
    .line 103
    invoke-static {v5, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 104
    .line 105
    .line 106
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 107
    .line 108
    invoke-static {v5, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 109
    .line 110
    .line 111
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 112
    .line 113
    invoke-static {p2, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 114
    .line 115
    .line 116
    sget-object p2, LS/q;->a:LS/q;

    .line 117
    .line 118
    invoke-static {v6, p1}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iget-object v2, p0, Lwa/s;->b:Ljava/util/List;

    .line 123
    .line 124
    const/4 v3, 0x6

    .line 125
    iget v4, p0, Lwa/s;->a:I

    .line 126
    .line 127
    invoke-static {p1, v4, v2, v5, v3}, Lwa/o;->a(LO0/i;ILjava/util/List;Lz0/n;I)V

    .line 128
    .line 129
    .line 130
    sget v9, Lwa/w;->a:F

    .line 131
    .line 132
    const/4 v7, 0x0

    .line 133
    const/16 v11, 0xb

    .line 134
    .line 135
    const/4 v8, 0x0

    .line 136
    const/4 v10, 0x0

    .line 137
    invoke-static/range {v6 .. v11}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    move v2, v9

    .line 142
    invoke-virtual {p2, p1, v0}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    iget-object v0, p0, Lwa/s;->c:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 147
    .line 148
    iget-object v3, p0, Lwa/s;->d:Loi/l;

    .line 149
    .line 150
    invoke-static {p1, v0, v3, v5, v1}, Lwa/v;->b(LO0/i;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Loi/l;Lz0/n;I)V

    .line 151
    .line 152
    .line 153
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->ARTIST_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 154
    .line 155
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iget-object v0, p0, Lwa/s;->e:Ljava/lang/String;

    .line 160
    .line 161
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    if-eqz p1, :cond_3

    .line 166
    .line 167
    const p1, -0x77ba30db

    .line 168
    .line 169
    .line 170
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 171
    .line 172
    .line 173
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    const v0, 0x7f1408a2

    .line 182
    .line 183
    .line 184
    invoke-static {v0, p1, v5}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-interface {v5}, Lz0/n;->J()V

    .line 189
    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_3
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->SONG_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 193
    .line 194
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    if-eqz p1, :cond_4

    .line 203
    .line 204
    const p1, -0x77ba1d5d

    .line 205
    .line 206
    .line 207
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 208
    .line 209
    .line 210
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    const v0, 0x7f1408a4

    .line 219
    .line 220
    .line 221
    invoke-static {v0, p1, v5}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    invoke-interface {v5}, Lz0/n;->J()V

    .line 226
    .line 227
    .line 228
    goto :goto_2

    .line 229
    :cond_4
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->ALBUM_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 230
    .line 231
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result p1

    .line 239
    if-eqz p1, :cond_5

    .line 240
    .line 241
    const p1, -0x77ba09fc

    .line 242
    .line 243
    .line 244
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 245
    .line 246
    .line 247
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    const v0, 0x7f1408a1

    .line 256
    .line 257
    .line 258
    invoke-static {v0, p1, v5}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    invoke-interface {v5}, Lz0/n;->J()V

    .line 263
    .line 264
    .line 265
    goto :goto_2

    .line 266
    :cond_5
    const p1, -0x77b9fa3d

    .line 267
    .line 268
    .line 269
    const v0, 0x7f1409a4

    .line 270
    .line 271
    .line 272
    invoke-static {v5, p1, v0, v5}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    :goto_2
    sget v9, Lwa/w;->b:F

    .line 277
    .line 278
    const/4 v8, 0x0

    .line 279
    const/4 v11, 0x3

    .line 280
    const/4 v7, 0x0

    .line 281
    move v10, v9

    .line 282
    invoke-static/range {v6 .. v11}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-static {v0, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    sget-object v2, LO0/c$a;->i:LO0/e;

    .line 291
    .line 292
    invoke-virtual {p2, v0, v2}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 293
    .line 294
    .line 295
    move-result-object v6

    .line 296
    const p2, -0x77b9bacd

    .line 297
    .line 298
    .line 299
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 300
    .line 301
    .line 302
    iget-object p0, p0, Lwa/s;->f:Loi/a;

    .line 303
    .line 304
    invoke-interface {v5, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result p2

    .line 308
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 313
    .line 314
    if-nez p2, :cond_6

    .line 315
    .line 316
    if-ne v0, v2, :cond_7

    .line 317
    .line 318
    :cond_6
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/controls/g;

    .line 319
    .line 320
    const/4 p2, 0x2

    .line 321
    invoke-direct {v0, p2, p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/g;-><init>(ILoi/a;)V

    .line 322
    .line 323
    .line 324
    invoke-interface {v5, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    :cond_7
    move-object v10, v0

    .line 328
    check-cast v10, Loi/a;

    .line 329
    .line 330
    invoke-interface {v5}, Lz0/n;->J()V

    .line 331
    .line 332
    .line 333
    const/4 v8, 0x0

    .line 334
    const/16 v11, 0xf

    .line 335
    .line 336
    const/4 v7, 0x0

    .line 337
    const/4 v9, 0x0

    .line 338
    invoke-static/range {v6 .. v11}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 339
    .line 340
    .line 341
    move-result-object p0

    .line 342
    const p2, -0x77b9ac4d

    .line 343
    .line 344
    .line 345
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 346
    .line 347
    .line 348
    invoke-interface {v5, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    move-result p2

    .line 352
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    if-nez p2, :cond_8

    .line 357
    .line 358
    if-ne v0, v2, :cond_9

    .line 359
    .line 360
    :cond_8
    new-instance v0, Lw0/L0;

    .line 361
    .line 362
    const/4 p2, 0x2

    .line 363
    invoke-direct {v0, p1, p2}, Lw0/L0;-><init>(Ljava/lang/String;I)V

    .line 364
    .line 365
    .line 366
    invoke-interface {v5, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    :cond_9
    check-cast v0, Loi/l;

    .line 370
    .line 371
    invoke-interface {v5}, Lz0/n;->J()V

    .line 372
    .line 373
    .line 374
    invoke-static {p0, v1, v0}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    const p0, 0x7f0804d5

    .line 379
    .line 380
    .line 381
    const/16 p1, 0x36

    .line 382
    .line 383
    invoke-static {p0, v5, p1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    sget-object p0, LRb/n;->d:Lz0/E1;

    .line 388
    .line 389
    invoke-interface {v5, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object p0

    .line 393
    check-cast p0, Lbc/a;

    .line 394
    .line 395
    iget-wide v3, p0, Lbc/a;->z:J

    .line 396
    .line 397
    const/4 v1, 0x0

    .line 398
    const/16 v6, 0x30

    .line 399
    .line 400
    const/4 v7, 0x0

    .line 401
    invoke-static/range {v0 .. v7}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 402
    .line 403
    .line 404
    invoke-interface {v5}, Lz0/n;->u()V

    .line 405
    .line 406
    .line 407
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 408
    .line 409
    return-object p0

    .line 410
    :cond_a
    invoke-static {}, LNj/K;->g()V

    .line 411
    .line 412
    .line 413
    const/4 p0, 0x0

    .line 414
    throw p0
.end method
