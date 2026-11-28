.class public final Lla/E;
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
.field public final synthetic a:Lmh/w;

.field public final synthetic b:Lla/a;

.field public final synthetic c:Lla/d;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic e:Lmh/w;

.field public final synthetic f:Lcom/apple/android/music/collection/mediaapi/controller/b;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Lcom/apple/android/music/collection/mediaapi/controller/b$a;

.field public final synthetic j:Lcom/apple/android/music/profiles2/ArtistViewModel;

.field public final synthetic k:Lla/m2;

.field public final synthetic l:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lmh/w;Lla/a;Lla/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lmh/w;Lcom/apple/android/music/collection/mediaapi/controller/b;Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/controller/b$a;Lcom/apple/android/music/profiles2/ArtistViewModel;Lla/m2;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/E;->a:Lmh/w;

    .line 5
    .line 6
    iput-object p2, p0, Lla/E;->b:Lla/a;

    .line 7
    .line 8
    iput-object p3, p0, Lla/E;->c:Lla/d;

    .line 9
    .line 10
    iput-object p4, p0, Lla/E;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    iput-object p5, p0, Lla/E;->e:Lmh/w;

    .line 13
    .line 14
    iput-object p6, p0, Lla/E;->f:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 15
    .line 16
    iput-object p7, p0, Lla/E;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lla/E;->h:Lcom/apple/android/music/collection/mediaapi/controller/b$a;

    .line 19
    .line 20
    iput-object p9, p0, Lla/E;->j:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 21
    .line 22
    iput-object p10, p0, Lla/E;->k:Lla/m2;

    .line 23
    .line 24
    iput-object p11, p0, Lla/E;->l:Ljava/lang/String;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    check-cast v6, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_15

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    const/high16 v2, 0x3f800000    # 1.0f

    .line 35
    .line 36
    invoke-static {v1, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    invoke-static {v4, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    invoke-interface {v6}, Lz0/n;->m()J

    .line 48
    .line 49
    .line 50
    move-result-wide v8

    .line 51
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    invoke-static {v3, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 64
    .line 65
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 69
    .line 70
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    const/4 v12, 0x0

    .line 75
    if-eqz v11, :cond_29

    .line 76
    .line 77
    invoke-interface {v6}, Lz0/n;->G()V

    .line 78
    .line 79
    .line 80
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    if-eqz v11, :cond_2

    .line 85
    .line 86
    invoke-interface {v6, v10}, Lz0/n;->H(Loi/a;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    invoke-interface {v6}, Lz0/n;->r()V

    .line 91
    .line 92
    .line 93
    :goto_1
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 94
    .line 95
    invoke-static {v7, v11, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 96
    .line 97
    .line 98
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 99
    .line 100
    invoke-static {v9, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 101
    .line 102
    .line 103
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 108
    .line 109
    invoke-static {v6, v8, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 110
    .line 111
    .line 112
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 113
    .line 114
    invoke-static {v6, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 115
    .line 116
    .line 117
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 118
    .line 119
    invoke-static {v3, v13, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-static {v1, v2}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    iget-object v14, v0, Lla/E;->a:Lmh/w;

    .line 131
    .line 132
    const/4 v2, 0x6

    .line 133
    const/4 v3, 0x0

    .line 134
    invoke-static {v1, v14, v3, v2}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    iget-object v2, v0, Lla/E;->b:Lla/a;

    .line 139
    .line 140
    iget v2, v2, Lm7/c;->b:I

    .line 141
    .line 142
    invoke-static {v2}, LF3/m;->c(I)J

    .line 143
    .line 144
    .line 145
    move-result-wide v2

    .line 146
    sget-object v15, LV0/a0;->a:LV0/a0$a;

    .line 147
    .line 148
    invoke-static {v1, v2, v3, v15}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-static {v4, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-interface {v6}, Lz0/n;->m()J

    .line 157
    .line 158
    .line 159
    move-result-wide v3

    .line 160
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    invoke-static {v1, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 173
    .line 174
    .line 175
    move-result-object v15

    .line 176
    if-eqz v15, :cond_28

    .line 177
    .line 178
    invoke-interface {v6}, Lz0/n;->G()V

    .line 179
    .line 180
    .line 181
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 182
    .line 183
    .line 184
    move-result v15

    .line 185
    if-eqz v15, :cond_3

    .line 186
    .line 187
    invoke-interface {v6, v10}, Lz0/n;->H(Loi/a;)V

    .line 188
    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_3
    invoke-interface {v6}, Lz0/n;->r()V

    .line 192
    .line 193
    .line 194
    :goto_2
    invoke-static {v2, v11, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 195
    .line 196
    .line 197
    invoke-static {v4, v7, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 198
    .line 199
    .line 200
    invoke-static {v3, v6, v9, v6, v8}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 201
    .line 202
    .line 203
    invoke-static {v1, v13, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 204
    .line 205
    .line 206
    iget-object v7, v0, Lla/E;->f:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 207
    .line 208
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 209
    .line 210
    .line 211
    const-string v1, "item"

    .line 212
    .line 213
    iget-object v8, v0, Lla/E;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 214
    .line 215
    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v7}, Lcom/apple/android/music/collection/mediaapi/controller/b;->q()Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    iget-boolean v2, v7, Lcom/apple/android/music/collection/mediaapi/controller/b;->f:Z

    .line 223
    .line 224
    if-eqz v1, :cond_7

    .line 225
    .line 226
    if-eqz v2, :cond_4

    .line 227
    .line 228
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->MOTION_ARTIST_WIDE_16X9:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_4
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->MOTION_ARTIST_SQUARE_1X1:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 232
    .line 233
    :goto_3
    invoke-virtual {v8, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    if-eqz v1, :cond_5

    .line 238
    .line 239
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrame()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    goto :goto_4

    .line 244
    :cond_5
    move-object v1, v12

    .line 245
    :goto_4
    if-eqz v1, :cond_7

    .line 246
    .line 247
    if-eqz v2, :cond_6

    .line 248
    .line 249
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->MOTION_ARTIST_WIDE_16X9:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 250
    .line 251
    goto :goto_5

    .line 252
    :cond_6
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->MOTION_ARTIST_SQUARE_1X1:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 253
    .line 254
    :goto_5
    invoke-virtual {v8, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    if-eqz v1, :cond_7

    .line 259
    .line 260
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    move-object v9, v1

    .line 265
    goto :goto_6

    .line 266
    :cond_7
    move-object v9, v12

    .line 267
    :goto_6
    const/4 v13, 0x1

    .line 268
    iget-object v1, v0, Lla/E;->g:Ljava/lang/String;

    .line 269
    .line 270
    if-eqz v1, :cond_8

    .line 271
    .line 272
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    if-eqz v1, :cond_9

    .line 277
    .line 278
    :cond_8
    if-eqz v9, :cond_a

    .line 279
    .line 280
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 281
    .line 282
    .line 283
    move-result v1

    .line 284
    if-eqz v1, :cond_9

    .line 285
    .line 286
    goto :goto_7

    .line 287
    :cond_9
    move v1, v13

    .line 288
    goto :goto_8

    .line 289
    :cond_a
    :goto_7
    move v1, v5

    .line 290
    :goto_8
    iget-object v3, v0, Lla/E;->h:Lcom/apple/android/music/collection/mediaapi/controller/b$a;

    .line 291
    .line 292
    if-eqz v3, :cond_c

    .line 293
    .line 294
    if-eqz v2, :cond_b

    .line 295
    .line 296
    iget-boolean v2, v3, Lcom/apple/android/music/collection/mediaapi/controller/b$a;->b:Z

    .line 297
    .line 298
    if-eqz v2, :cond_c

    .line 299
    .line 300
    :cond_b
    move v10, v13

    .line 301
    goto :goto_9

    .line 302
    :cond_c
    move v10, v5

    .line 303
    :goto_9
    sget-object v2, LRb/n;->c:Lz0/E1;

    .line 304
    .line 305
    invoke-interface {v6, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    check-cast v2, Lbc/l;

    .line 310
    .line 311
    iget-boolean v2, v2, Lbc/l;->d:Z

    .line 312
    .line 313
    const v4, 0x4f1dcb71

    .line 314
    .line 315
    .line 316
    invoke-interface {v6, v4}, Lz0/n;->P(I)V

    .line 317
    .line 318
    .line 319
    if-eqz v1, :cond_d

    .line 320
    .line 321
    if-eqz v2, :cond_13

    .line 322
    .line 323
    if-nez v10, :cond_13

    .line 324
    .line 325
    :cond_d
    if-eqz v3, :cond_e

    .line 326
    .line 327
    iget-object v2, v3, Lcom/apple/android/music/collection/mediaapi/controller/b$a;->a:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 328
    .line 329
    goto :goto_a

    .line 330
    :cond_e
    move-object v2, v12

    .line 331
    :goto_a
    if-eqz v1, :cond_f

    .line 332
    .line 333
    if-eqz v2, :cond_f

    .line 334
    .line 335
    const v1, -0x6b5e74f8

    .line 336
    .line 337
    .line 338
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v5

    .line 349
    const/4 v3, 0x0

    .line 350
    const/4 v1, 0x0

    .line 351
    const/4 v2, 0x1

    .line 352
    invoke-static/range {v1 .. v6}, Lk8/t;->a(IILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V

    .line 353
    .line 354
    .line 355
    invoke-interface {v6}, Lz0/n;->J()V

    .line 356
    .line 357
    .line 358
    goto :goto_e

    .line 359
    :cond_f
    const v1, -0x6b5a06af

    .line 360
    .line 361
    .line 362
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 363
    .line 364
    .line 365
    sget-object v1, Lla/e0;->a:Lla/e0;

    .line 366
    .line 367
    invoke-static {v8, v1}, Lla/f0;->s(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    if-eqz v1, :cond_10

    .line 372
    .line 373
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 378
    .line 379
    goto :goto_b

    .line 380
    :cond_10
    move-object v1, v12

    .line 381
    :goto_b
    if-eqz v1, :cond_11

    .line 382
    .line 383
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    move-object v4, v2

    .line 388
    goto :goto_c

    .line 389
    :cond_11
    move-object v4, v12

    .line 390
    :goto_c
    if-eqz v1, :cond_12

    .line 391
    .line 392
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    move-object v5, v1

    .line 397
    goto :goto_d

    .line 398
    :cond_12
    move-object v5, v12

    .line 399
    :goto_d
    const/4 v3, 0x0

    .line 400
    const/4 v1, 0x0

    .line 401
    const/4 v2, 0x1

    .line 402
    invoke-static/range {v1 .. v6}, Lk8/t;->a(IILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V

    .line 403
    .line 404
    .line 405
    invoke-interface {v6}, Lz0/n;->J()V

    .line 406
    .line 407
    .line 408
    :cond_13
    :goto_e
    invoke-interface {v6}, Lz0/n;->J()V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    if-eqz v1, :cond_14

    .line 416
    .line 417
    const-string v2, "canvas"

    .line 418
    .line 419
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v1

    .line 423
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 424
    .line 425
    if-eqz v1, :cond_14

    .line 426
    .line 427
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 428
    .line 429
    .line 430
    move-result-object v1

    .line 431
    goto :goto_f

    .line 432
    :cond_14
    move-object v1, v12

    .line 433
    :goto_f
    const v2, 0x4f1e94b7

    .line 434
    .line 435
    .line 436
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 437
    .line 438
    .line 439
    invoke-interface {v6, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    move-result v1

    .line 443
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 448
    .line 449
    if-nez v1, :cond_15

    .line 450
    .line 451
    if-ne v2, v15, :cond_1d

    .line 452
    .line 453
    :cond_15
    invoke-static {v8}, Lcom/apple/android/music/collection/mediaapi/controller/b;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/controller/b$b;

    .line 454
    .line 455
    .line 456
    move-result-object v1

    .line 457
    if-nez v1, :cond_16

    .line 458
    .line 459
    move-object v2, v12

    .line 460
    goto/16 :goto_14

    .line 461
    .line 462
    :cond_16
    iget-object v2, v1, Lcom/apple/android/music/collection/mediaapi/controller/b$b;->b:Lcom/apple/android/music/mediaapi/models/Concert;

    .line 463
    .line 464
    if-eqz v2, :cond_17

    .line 465
    .line 466
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Concert;->getVenue()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 467
    .line 468
    .line 469
    move-result-object v3

    .line 470
    if-eqz v3, :cond_17

    .line 471
    .line 472
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    if-eqz v3, :cond_17

    .line 477
    .line 478
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStructuredAddress()Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;

    .line 479
    .line 480
    .line 481
    move-result-object v3

    .line 482
    if-eqz v3, :cond_17

    .line 483
    .line 484
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;->getCity()Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v3

    .line 488
    goto :goto_10

    .line 489
    :cond_17
    move-object v3, v12

    .line 490
    :goto_10
    iget-object v4, v7, Lcom/apple/android/music/collection/mediaapi/controller/b;->a:Landroid/content/Context;

    .line 491
    .line 492
    iget-object v5, v1, Lcom/apple/android/music/collection/mediaapi/controller/b$b;->c:Ljava/lang/String;

    .line 493
    .line 494
    if-eqz v5, :cond_1c

    .line 495
    .line 496
    iget v1, v1, Lcom/apple/android/music/collection/mediaapi/controller/b$b;->a:I

    .line 497
    .line 498
    if-nez v1, :cond_18

    .line 499
    .line 500
    goto/16 :goto_13

    .line 501
    .line 502
    :cond_18
    if-ne v1, v13, :cond_1b

    .line 503
    .line 504
    if-eqz v2, :cond_1b

    .line 505
    .line 506
    if-eqz v3, :cond_1b

    .line 507
    .line 508
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Concert;->getZoneId()Ljava/time/ZoneId;

    .line 509
    .line 510
    .line 511
    move-result-object v5

    .line 512
    if-eqz v5, :cond_19

    .line 513
    .line 514
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Concert;->getStartLocalDateTime()Ljava/time/LocalDateTime;

    .line 515
    .line 516
    .line 517
    move-result-object v2

    .line 518
    if-eqz v2, :cond_19

    .line 519
    .line 520
    invoke-virtual {v2, v5}, Ljava/time/LocalDateTime;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    .line 521
    .line 522
    .line 523
    move-result-object v2

    .line 524
    if-eqz v2, :cond_19

    .line 525
    .line 526
    invoke-interface {v2}, Ljava/time/chrono/ChronoZonedDateTime;->toInstant()Ljava/time/Instant;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    if-eqz v2, :cond_19

    .line 531
    .line 532
    invoke-static {v2}, Ljava/util/Date;->from(Ljava/time/Instant;)Ljava/util/Date;

    .line 533
    .line 534
    .line 535
    move-result-object v2

    .line 536
    const-string v11, "from(...)"

    .line 537
    .line 538
    invoke-static {v2, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    sget-object v11, Lcom/apple/android/music/utils/J$a;->MONTH_AND_DAY:Lcom/apple/android/music/utils/J$a;

    .line 542
    .line 543
    invoke-static {v4, v2, v11, v5}, Lcom/apple/android/music/utils/J;->s(Landroid/content/Context;Ljava/util/Date;Lcom/apple/android/music/utils/J$a;Ljava/time/ZoneId;)Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v2

    .line 547
    goto :goto_11

    .line 548
    :cond_19
    move-object v2, v12

    .line 549
    :goto_11
    const-string v5, " \u2022 "

    .line 550
    .line 551
    if-eqz v2, :cond_1a

    .line 552
    .line 553
    invoke-static {v2, v5, v3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v1

    .line 557
    :goto_12
    move-object v2, v1

    .line 558
    goto :goto_14

    .line 559
    :cond_1a
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 560
    .line 561
    .line 562
    move-result-object v2

    .line 563
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 564
    .line 565
    .line 566
    move-result-object v4

    .line 567
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    move-result-object v4

    .line 571
    const v11, 0x7f12000d

    .line 572
    .line 573
    .line 574
    invoke-virtual {v2, v11, v1, v4}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 575
    .line 576
    .line 577
    move-result-object v1

    .line 578
    const-string v2, "getQuantityString(...)"

    .line 579
    .line 580
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 581
    .line 582
    .line 583
    new-instance v2, Ljava/lang/StringBuilder;

    .line 584
    .line 585
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 586
    .line 587
    .line 588
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 589
    .line 590
    .line 591
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 592
    .line 593
    .line 594
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 595
    .line 596
    .line 597
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v1

    .line 601
    goto :goto_12

    .line 602
    :cond_1b
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 603
    .line 604
    .line 605
    move-result-object v1

    .line 606
    const v2, 0x7f140373

    .line 607
    .line 608
    .line 609
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v1

    .line 613
    goto :goto_12

    .line 614
    :cond_1c
    :goto_13
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 615
    .line 616
    .line 617
    move-result-object v1

    .line 618
    const v2, 0x7f140b86

    .line 619
    .line 620
    .line 621
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v1

    .line 625
    goto :goto_12

    .line 626
    :goto_14
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 627
    .line 628
    .line 629
    :cond_1d
    check-cast v2, Ljava/lang/String;

    .line 630
    .line 631
    invoke-interface {v6}, Lz0/n;->J()V

    .line 632
    .line 633
    .line 634
    iget-object v3, v0, Lla/E;->k:Lla/m2;

    .line 635
    .line 636
    move-object v1, v7

    .line 637
    move-object v7, v2

    .line 638
    move-object v2, v8

    .line 639
    iget-object v8, v0, Lla/E;->e:Lmh/w;

    .line 640
    .line 641
    iget-object v4, v0, Lla/E;->j:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 642
    .line 643
    iget-object v5, v0, Lla/E;->l:Ljava/lang/String;

    .line 644
    .line 645
    iget-object v0, v0, Lla/E;->c:Lla/d;

    .line 646
    .line 647
    const/4 v11, 0x0

    .line 648
    move-object/from16 v16, v9

    .line 649
    .line 650
    move-object v9, v0

    .line 651
    move-object v0, v4

    .line 652
    move v4, v10

    .line 653
    move-object v10, v6

    .line 654
    move-object/from16 v6, v16

    .line 655
    .line 656
    invoke-static/range {v0 .. v11}, Lla/I;->c(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmh/w;Lla/d;Lz0/n;I)V

    .line 657
    .line 658
    .line 659
    move-object v6, v10

    .line 660
    invoke-interface {v6}, Lz0/n;->u()V

    .line 661
    .line 662
    .line 663
    const v0, -0x7f6821be

    .line 664
    .line 665
    .line 666
    invoke-interface {v6, v0}, Lz0/n;->P(I)V

    .line 667
    .line 668
    .line 669
    iget-object v0, v9, Lla/d;->n:Lcom/apple/android/music/profiles2/ArtistFragment$a;

    .line 670
    .line 671
    invoke-virtual {v0}, Lcom/apple/android/music/profiles2/ArtistFragment$a;->invoke()Ljava/lang/Object;

    .line 672
    .line 673
    .line 674
    move-result-object v0

    .line 675
    check-cast v0, Ljava/lang/Boolean;

    .line 676
    .line 677
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 678
    .line 679
    .line 680
    move-result v0

    .line 681
    if-nez v0, :cond_27

    .line 682
    .line 683
    const v0, -0x7f680a98

    .line 684
    .line 685
    .line 686
    invoke-interface {v6, v0}, Lz0/n;->P(I)V

    .line 687
    .line 688
    .line 689
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 690
    .line 691
    .line 692
    move-result-object v0

    .line 693
    if-ne v0, v15, :cond_1e

    .line 694
    .line 695
    invoke-static {v12}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 696
    .line 697
    .line 698
    move-result-object v0

    .line 699
    invoke-interface {v6, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 700
    .line 701
    .line 702
    :cond_1e
    check-cast v0, Lz0/t0;

    .line 703
    .line 704
    invoke-interface {v6}, Lz0/n;->J()V

    .line 705
    .line 706
    .line 707
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 708
    .line 709
    .line 710
    move-result-object v1

    .line 711
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 712
    .line 713
    .line 714
    move-result-object v2

    .line 715
    const v3, -0x7f67d001

    .line 716
    .line 717
    .line 718
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 719
    .line 720
    .line 721
    invoke-interface {v6, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 722
    .line 723
    .line 724
    move-result v1

    .line 725
    invoke-interface {v6, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 726
    .line 727
    .line 728
    move-result v2

    .line 729
    or-int/2addr v1, v2

    .line 730
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 731
    .line 732
    .line 733
    move-result-object v2

    .line 734
    if-nez v1, :cond_1f

    .line 735
    .line 736
    if-ne v2, v15, :cond_20

    .line 737
    .line 738
    :cond_1f
    iget-object v1, v9, Lla/d;->o:Lcom/apple/android/music/profiles2/ArtistFragment$b;

    .line 739
    .line 740
    invoke-virtual {v1}, Lcom/apple/android/music/profiles2/ArtistFragment$b;->invoke()Ljava/lang/Object;

    .line 741
    .line 742
    .line 743
    move-result-object v1

    .line 744
    move-object v2, v1

    .line 745
    check-cast v2, Ljava/lang/String;

    .line 746
    .line 747
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 748
    .line 749
    .line 750
    :cond_20
    check-cast v2, Ljava/lang/String;

    .line 751
    .line 752
    invoke-interface {v6}, Lz0/n;->J()V

    .line 753
    .line 754
    .line 755
    sget-object v1, LRb/n;->b:Lz0/E1;

    .line 756
    .line 757
    invoke-virtual {v1, v14}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 758
    .line 759
    .line 760
    move-result-object v1

    .line 761
    new-instance v3, Lla/C;

    .line 762
    .line 763
    invoke-direct {v3, v9, v2, v0}, Lla/C;-><init>(Lla/d;Ljava/lang/String;Lz0/t0;)V

    .line 764
    .line 765
    .line 766
    const v2, -0x3ee184d4

    .line 767
    .line 768
    .line 769
    invoke-static {v2, v13, v3, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 770
    .line 771
    .line 772
    move-result-object v2

    .line 773
    const/16 v3, 0x38

    .line 774
    .line 775
    invoke-static {v1, v2, v6, v3}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 776
    .line 777
    .line 778
    const v1, -0x7f67380d

    .line 779
    .line 780
    .line 781
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 782
    .line 783
    .line 784
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    move-result-object v1

    .line 788
    if-ne v1, v15, :cond_21

    .line 789
    .line 790
    iget-object v1, v9, Lla/d;->q:Lcom/apple/android/music/profiles2/ArtistFragment$c;

    .line 791
    .line 792
    invoke-virtual {v1}, Lcom/apple/android/music/profiles2/ArtistFragment$c;->invoke()Ljava/lang/Object;

    .line 793
    .line 794
    .line 795
    move-result-object v1

    .line 796
    check-cast v1, Ljava/lang/Boolean;

    .line 797
    .line 798
    invoke-interface {v6, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 799
    .line 800
    .line 801
    :cond_21
    check-cast v1, Ljava/lang/Boolean;

    .line 802
    .line 803
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 804
    .line 805
    .line 806
    move-result v1

    .line 807
    invoke-interface {v6}, Lz0/n;->J()V

    .line 808
    .line 809
    .line 810
    const v2, -0x7f672b1e

    .line 811
    .line 812
    .line 813
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 814
    .line 815
    .line 816
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 817
    .line 818
    .line 819
    move-result-object v2

    .line 820
    if-ne v2, v15, :cond_22

    .line 821
    .line 822
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 823
    .line 824
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 825
    .line 826
    .line 827
    move-result-object v2

    .line 828
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 829
    .line 830
    .line 831
    :cond_22
    check-cast v2, Lz0/t0;

    .line 832
    .line 833
    invoke-interface {v6}, Lz0/n;->J()V

    .line 834
    .line 835
    .line 836
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 837
    .line 838
    .line 839
    move-result-object v0

    .line 840
    check-cast v0, LU0/d;

    .line 841
    .line 842
    if-eqz v1, :cond_27

    .line 843
    .line 844
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 845
    .line 846
    .line 847
    move-result-object v1

    .line 848
    check-cast v1, Ljava/lang/Boolean;

    .line 849
    .line 850
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 851
    .line 852
    .line 853
    move-result v1

    .line 854
    if-nez v1, :cond_27

    .line 855
    .line 856
    if-eqz v0, :cond_27

    .line 857
    .line 858
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 859
    .line 860
    const v3, -0x7f66def9

    .line 861
    .line 862
    .line 863
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 864
    .line 865
    .line 866
    invoke-interface {v6, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 867
    .line 868
    .line 869
    move-result v3

    .line 870
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 871
    .line 872
    .line 873
    move-result-object v4

    .line 874
    if-nez v3, :cond_23

    .line 875
    .line 876
    if-ne v4, v15, :cond_24

    .line 877
    .line 878
    :cond_23
    new-instance v4, Lla/D;

    .line 879
    .line 880
    invoke-direct {v4, v9, v12}, Lla/D;-><init>(Lla/d;Lkotlin/coroutines/Continuation;)V

    .line 881
    .line 882
    .line 883
    invoke-interface {v6, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 884
    .line 885
    .line 886
    :cond_24
    check-cast v4, Loi/p;

    .line 887
    .line 888
    invoke-interface {v6}, Lz0/n;->J()V

    .line 889
    .line 890
    .line 891
    invoke-static {v1, v4, v6}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 892
    .line 893
    .line 894
    const v1, -0x7f66c509

    .line 895
    .line 896
    .line 897
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 898
    .line 899
    .line 900
    invoke-interface {v6, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 901
    .line 902
    .line 903
    move-result v1

    .line 904
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 905
    .line 906
    .line 907
    move-result-object v3

    .line 908
    if-nez v1, :cond_25

    .line 909
    .line 910
    if-ne v3, v15, :cond_26

    .line 911
    .line 912
    :cond_25
    new-instance v3, Lb9/d;

    .line 913
    .line 914
    const/4 v1, 0x3

    .line 915
    invoke-direct {v3, v9, v1, v2}, Lb9/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 916
    .line 917
    .line 918
    invoke-interface {v6, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 919
    .line 920
    .line 921
    :cond_26
    move-object v1, v3

    .line 922
    check-cast v1, Loi/a;

    .line 923
    .line 924
    invoke-interface {v6}, Lz0/n;->J()V

    .line 925
    .line 926
    .line 927
    const v2, 0x7f140b2f

    .line 928
    .line 929
    .line 930
    invoke-static {v6, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 931
    .line 932
    .line 933
    move-result-object v3

    .line 934
    const/4 v4, 0x0

    .line 935
    move-object v5, v6

    .line 936
    const/4 v6, 0x0

    .line 937
    const/16 v7, 0x10

    .line 938
    .line 939
    move-object v2, v8

    .line 940
    invoke-static/range {v0 .. v7}, Lk7/i;->a(LU0/d;Loi/a;Lmh/w;Ljava/lang/String;LO0/i;Lz0/n;II)V

    .line 941
    .line 942
    .line 943
    move-object v6, v5

    .line 944
    :cond_27
    invoke-interface {v6}, Lz0/n;->J()V

    .line 945
    .line 946
    .line 947
    invoke-interface {v6}, Lz0/n;->u()V

    .line 948
    .line 949
    .line 950
    :goto_15
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 951
    .line 952
    return-object v0

    .line 953
    :cond_28
    invoke-static {}, LNj/K;->g()V

    .line 954
    .line 955
    .line 956
    throw v12

    .line 957
    :cond_29
    invoke-static {}, LNj/K;->g()V

    .line 958
    .line 959
    .line 960
    throw v12
.end method
