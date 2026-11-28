.class public final Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\t\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u0018\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;",
        "state",
        "",
        "",
        "artworkUrls",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic b:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$e;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$e;-><init>(Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$f;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$f;-><init>(Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$e;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$g;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$g;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$h;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$h;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$i;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$i;-><init>(Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 24

    .line 1
    move-object/from16 v9, p1

    .line 2
    .line 3
    const v0, -0x559d8c58

    .line 4
    .line 5
    .line 6
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->s1()Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->getState()LQj/x0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0, v9}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 18
    .line 19
    .line 20
    move-result-object v12

    .line 21
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->s1()Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->getArtworkUrls()LQj/x0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0, v9}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const v1, 0x7f140487

    .line 34
    .line 35
    .line 36
    invoke-static {v9, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    const v1, -0x5cdd0f1e

    .line 41
    .line 42
    .line 43
    invoke-interface {v9, v1}, Lz0/n;->P(I)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 51
    .line 52
    iget-object v1, v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a:Ljava/util/List;

    .line 53
    .line 54
    const/4 v13, 0x1

    .line 55
    const/4 v8, 0x0

    .line 56
    const/4 v14, 0x0

    .line 57
    if-nez v1, :cond_0

    .line 58
    .line 59
    invoke-static {v14, v9, v8, v13}, LSb/E1;->b(LO0/i;Lz0/n;II)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v9}, Lz0/n;->J()V

    .line 63
    .line 64
    .line 65
    invoke-interface {v9}, Lz0/n;->J()V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_0
    invoke-interface {v9}, Lz0/n;->J()V

    .line 70
    .line 71
    .line 72
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 77
    .line 78
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Ljava/util/Map;

    .line 83
    .line 84
    const v3, -0x5cdceb01

    .line 85
    .line 86
    .line 87
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v9, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-interface {v9, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    or-int/2addr v1, v2

    .line 99
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 104
    .line 105
    if-nez v1, :cond_2

    .line 106
    .line 107
    if-ne v2, v15, :cond_1

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_1
    move-object/from16 v0, p0

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_2
    :goto_0
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->s1()Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 114
    .line 115
    .line 116
    move-result-object v10

    .line 117
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    move-object v11, v1

    .line 122
    check-cast v11, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 123
    .line 124
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Ljava/util/Map;

    .line 129
    .line 130
    move-object v1, v0

    .line 131
    new-instance v0, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$d;

    .line 132
    .line 133
    const-string v5, "navigateToChildPage(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$DownloadedItem;)V"

    .line 134
    .line 135
    const/4 v6, 0x0

    .line 136
    move-object v2, v1

    .line 137
    const/4 v1, 0x1

    .line 138
    const-class v3, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;

    .line 139
    .line 140
    const-string v4, "navigateToChildPage"

    .line 141
    .line 142
    move-object v8, v2

    .line 143
    move-object/from16 v2, p0

    .line 144
    .line 145
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 146
    .line 147
    .line 148
    move-object v1, v0

    .line 149
    move-object v0, v2

    .line 150
    invoke-virtual {v10, v11, v8, v1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->getPreferenceItems(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/Map;Loi/l;)Ljava/util/List;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-interface {v9, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :goto_1
    check-cast v2, Ljava/util/List;

    .line 158
    .line 159
    invoke-interface {v9}, Lz0/n;->J()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->s1()Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->getSettingsManager()Lja/E0;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->s1()Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    invoke-virtual {v3}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->getPageTitle()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    if-nez v3, :cond_3

    .line 179
    .line 180
    move-object v4, v7

    .line 181
    goto :goto_2

    .line 182
    :cond_3
    move-object v4, v3

    .line 183
    :goto_2
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    check-cast v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 188
    .line 189
    const v5, 0x1ca48059

    .line 190
    .line 191
    .line 192
    invoke-interface {v9, v5}, Lz0/n;->P(I)V

    .line 193
    .line 194
    .line 195
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 196
    .line 197
    invoke-interface {v9, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    check-cast v5, Landroid/content/res/Resources;

    .line 202
    .line 203
    iget-object v6, v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a:Ljava/util/List;

    .line 204
    .line 205
    check-cast v6, Ljava/util/Collection;

    .line 206
    .line 207
    if-eqz v6, :cond_5

    .line 208
    .line 209
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 210
    .line 211
    .line 212
    move-result v6

    .line 213
    if-eqz v6, :cond_4

    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_4
    const/4 v6, 0x0

    .line 217
    goto :goto_4

    .line 218
    :cond_5
    :goto_3
    move v6, v13

    .line 219
    :goto_4
    xor-int/lit8 v7, v6, 0x1

    .line 220
    .line 221
    iget-object v8, v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 222
    .line 223
    check-cast v8, Ljava/util/Collection;

    .line 224
    .line 225
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 226
    .line 227
    .line 228
    move-result v8

    .line 229
    if-nez v8, :cond_6

    .line 230
    .line 231
    iget-boolean v8, v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->e:Z

    .line 232
    .line 233
    if-nez v8, :cond_6

    .line 234
    .line 235
    move v8, v13

    .line 236
    goto :goto_5

    .line 237
    :cond_6
    const/4 v8, 0x0

    .line 238
    :goto_5
    const v10, 0x1f526140

    .line 239
    .line 240
    .line 241
    invoke-interface {v9, v10}, Lz0/n;->P(I)V

    .line 242
    .line 243
    .line 244
    invoke-interface {v9, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v10

    .line 248
    invoke-interface {v9, v7}, Lz0/n;->c(Z)Z

    .line 249
    .line 250
    .line 251
    move-result v7

    .line 252
    or-int/2addr v7, v10

    .line 253
    iget-boolean v3, v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->b:Z

    .line 254
    .line 255
    invoke-interface {v9, v3}, Lz0/n;->c(Z)Z

    .line 256
    .line 257
    .line 258
    move-result v10

    .line 259
    or-int/2addr v7, v10

    .line 260
    invoke-interface {v9, v8}, Lz0/n;->c(Z)Z

    .line 261
    .line 262
    .line 263
    move-result v10

    .line 264
    or-int/2addr v7, v10

    .line 265
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v10

    .line 269
    if-nez v7, :cond_7

    .line 270
    .line 271
    if-ne v10, v15, :cond_b

    .line 272
    .line 273
    :cond_7
    if-eqz v6, :cond_8

    .line 274
    .line 275
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 276
    .line 277
    :goto_6
    move-object v10, v3

    .line 278
    goto/16 :goto_7

    .line 279
    .line 280
    :cond_8
    const-string v6, "getString(...)"

    .line 281
    .line 282
    if-nez v3, :cond_9

    .line 283
    .line 284
    new-instance v16, LBa/C$d;

    .line 285
    .line 286
    const v3, 0x7f1407fe

    .line 287
    .line 288
    .line 289
    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    new-instance v5, LCk/C;

    .line 297
    .line 298
    const/4 v6, 0x5

    .line 299
    invoke-direct {v5, v0, v6}, LCk/C;-><init>(Ljava/lang/Object;I)V

    .line 300
    .line 301
    .line 302
    const v18, 0x7f080790

    .line 303
    .line 304
    .line 305
    const/16 v22, 0xc

    .line 306
    .line 307
    const/16 v19, 0x0

    .line 308
    .line 309
    const/16 v20, 0x0

    .line 310
    .line 311
    move-object/from16 v17, v3

    .line 312
    .line 313
    move-object/from16 v21, v5

    .line 314
    .line 315
    invoke-direct/range {v16 .. v22}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 316
    .line 317
    .line 318
    invoke-static/range {v16 .. v16}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 319
    .line 320
    .line 321
    move-result-object v3

    .line 322
    goto :goto_6

    .line 323
    :cond_9
    new-instance v16, LBa/C$d;

    .line 324
    .line 325
    const v3, 0x7f14046c

    .line 326
    .line 327
    .line 328
    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    sget-wide v10, LV0/y;->i:J

    .line 336
    .line 337
    new-instance v7, LV0/y;

    .line 338
    .line 339
    invoke-direct {v7, v10, v11}, LV0/y;-><init>(J)V

    .line 340
    .line 341
    .line 342
    new-instance v10, LCk/D;

    .line 343
    .line 344
    const/4 v11, 0x3

    .line 345
    invoke-direct {v10, v0, v11}, LCk/D;-><init>(Ljava/lang/Object;I)V

    .line 346
    .line 347
    .line 348
    const/16 v20, 0x0

    .line 349
    .line 350
    const/16 v22, 0x8

    .line 351
    .line 352
    const v18, 0x7f0804f0

    .line 353
    .line 354
    .line 355
    move-object/from16 v17, v3

    .line 356
    .line 357
    move-object/from16 v19, v7

    .line 358
    .line 359
    move-object/from16 v21, v10

    .line 360
    .line 361
    invoke-direct/range {v16 .. v22}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 362
    .line 363
    .line 364
    move-object/from16 v3, v16

    .line 365
    .line 366
    if-nez v8, :cond_a

    .line 367
    .line 368
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 369
    .line 370
    .line 371
    move-result-object v3

    .line 372
    goto :goto_6

    .line 373
    :cond_a
    new-instance v16, LBa/C$d;

    .line 374
    .line 375
    const v7, 0x7f1407fd

    .line 376
    .line 377
    .line 378
    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v5

    .line 382
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    new-instance v17, Lcom/apple/android/music/settings2/fragment/y;

    .line 386
    .line 387
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->s1()Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 388
    .line 389
    .line 390
    move-result-object v19

    .line 391
    const-string v22, "deleteSelected()V"

    .line 392
    .line 393
    const/16 v23, 0x0

    .line 394
    .line 395
    const/16 v18, 0x0

    .line 396
    .line 397
    const-class v20, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 398
    .line 399
    const-string v21, "deleteSelected"

    .line 400
    .line 401
    invoke-direct/range {v17 .. v23}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 402
    .line 403
    .line 404
    const v18, 0x7f08063f

    .line 405
    .line 406
    .line 407
    const/16 v22, 0xc

    .line 408
    .line 409
    const/16 v19, 0x0

    .line 410
    .line 411
    const/16 v20, 0x0

    .line 412
    .line 413
    move-object/from16 v21, v17

    .line 414
    .line 415
    move-object/from16 v17, v5

    .line 416
    .line 417
    invoke-direct/range {v16 .. v22}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 418
    .line 419
    .line 420
    move-object/from16 v5, v16

    .line 421
    .line 422
    filled-new-array {v5, v3}, [LBa/C$d;

    .line 423
    .line 424
    .line 425
    move-result-object v3

    .line 426
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 427
    .line 428
    .line 429
    move-result-object v3

    .line 430
    goto/16 :goto_6

    .line 431
    .line 432
    :goto_7
    invoke-interface {v9, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 433
    .line 434
    .line 435
    :cond_b
    move-object v6, v10

    .line 436
    check-cast v6, Ljava/util/List;

    .line 437
    .line 438
    invoke-interface {v9}, Lz0/n;->J()V

    .line 439
    .line 440
    .line 441
    invoke-interface {v9}, Lz0/n;->J()V

    .line 442
    .line 443
    .line 444
    const/4 v7, 0x0

    .line 445
    const/4 v8, 0x0

    .line 446
    move-object v0, v2

    .line 447
    const/4 v2, 0x0

    .line 448
    const/4 v3, 0x0

    .line 449
    const/4 v5, 0x0

    .line 450
    const/4 v10, 0x0

    .line 451
    const/16 v11, 0x1ac

    .line 452
    .line 453
    move-object/from16 v14, p0

    .line 454
    .line 455
    invoke-static/range {v0 .. v11}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 456
    .line 457
    .line 458
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    move-result-object v0

    .line 462
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 463
    .line 464
    iget-boolean v0, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->f:Z

    .line 465
    .line 466
    if-eqz v0, :cond_e

    .line 467
    .line 468
    const v0, -0x3eb86686

    .line 469
    .line 470
    .line 471
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 472
    .line 473
    .line 474
    const v0, -0x5cdc9720

    .line 475
    .line 476
    .line 477
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 478
    .line 479
    .line 480
    invoke-interface {v9, v14}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    move-result v0

    .line 484
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    if-nez v0, :cond_d

    .line 489
    .line 490
    if-ne v1, v15, :cond_c

    .line 491
    .line 492
    goto :goto_8

    .line 493
    :cond_c
    move-object v2, v14

    .line 494
    goto :goto_9

    .line 495
    :cond_d
    :goto_8
    new-instance v0, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$a;

    .line 496
    .line 497
    const-string v5, "navigateUp()V"

    .line 498
    .line 499
    const/4 v6, 0x0

    .line 500
    const/4 v1, 0x0

    .line 501
    const-class v3, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;

    .line 502
    .line 503
    const-string v4, "navigateUp"

    .line 504
    .line 505
    move-object v2, v14

    .line 506
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 507
    .line 508
    .line 509
    invoke-interface {v9, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 510
    .line 511
    .line 512
    move-object v1, v0

    .line 513
    :goto_9
    check-cast v1, Lvi/g;

    .line 514
    .line 515
    invoke-interface {v9}, Lz0/n;->J()V

    .line 516
    .line 517
    .line 518
    move-object v0, v1

    .line 519
    check-cast v0, Loi/a;

    .line 520
    .line 521
    new-instance v1, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$b;

    .line 522
    .line 523
    invoke-direct {v1, v2}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$b;-><init>(Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;)V

    .line 524
    .line 525
    .line 526
    const v2, -0x742c8ec2

    .line 527
    .line 528
    .line 529
    invoke-static {v2, v13, v1, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 530
    .line 531
    .line 532
    move-result-object v1

    .line 533
    sget-object v4, Lcom/apple/android/music/settings2/fragment/s;->a:LH0/h;

    .line 534
    .line 535
    sget-object v5, Lcom/apple/android/music/settings2/fragment/s;->b:LH0/h;

    .line 536
    .line 537
    const/4 v2, 0x0

    .line 538
    const/4 v3, 0x0

    .line 539
    const v7, 0x36030

    .line 540
    .line 541
    .line 542
    const/16 v8, 0xc

    .line 543
    .line 544
    move-object v6, v9

    .line 545
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/ui/modal/p;->a(Loi/a;LH0/h;LO0/i;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 546
    .line 547
    .line 548
    invoke-interface {v9}, Lz0/n;->J()V

    .line 549
    .line 550
    .line 551
    goto :goto_a

    .line 552
    :cond_e
    move-object v2, v14

    .line 553
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 558
    .line 559
    iget-boolean v0, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->g:Z

    .line 560
    .line 561
    if-eqz v0, :cond_11

    .line 562
    .line 563
    const v0, -0x3eae9a6e

    .line 564
    .line 565
    .line 566
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 567
    .line 568
    .line 569
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 570
    .line 571
    const v1, -0x5cdc309c

    .line 572
    .line 573
    .line 574
    invoke-interface {v9, v1}, Lz0/n;->P(I)V

    .line 575
    .line 576
    .line 577
    invoke-interface {v9, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    move-result v1

    .line 581
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v3

    .line 585
    if-nez v1, :cond_f

    .line 586
    .line 587
    if-ne v3, v15, :cond_10

    .line 588
    .line 589
    :cond_f
    new-instance v3, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$c;

    .line 590
    .line 591
    const/4 v1, 0x0

    .line 592
    invoke-direct {v3, v2, v1}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$c;-><init>(Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;Lkotlin/coroutines/Continuation;)V

    .line 593
    .line 594
    .line 595
    invoke-interface {v9, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 596
    .line 597
    .line 598
    :cond_10
    check-cast v3, Loi/p;

    .line 599
    .line 600
    invoke-interface {v9}, Lz0/n;->J()V

    .line 601
    .line 602
    .line 603
    invoke-static {v0, v3, v9}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 604
    .line 605
    .line 606
    invoke-interface {v9}, Lz0/n;->J()V

    .line 607
    .line 608
    .line 609
    goto :goto_a

    .line 610
    :cond_11
    const v0, -0x3ea98012

    .line 611
    .line 612
    .line 613
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 614
    .line 615
    .line 616
    invoke-interface {v9}, Lz0/n;->J()V

    .line 617
    .line 618
    .line 619
    :goto_a
    invoke-interface {v9}, Lz0/n;->J()V

    .line 620
    .line 621
    .line 622
    return-void
.end method

.method public final onBackPressed()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->s1()Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->getState()LQj/x0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 14
    .line 15
    iget-boolean v0, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->b:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->s1()Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->setEditMode(Z)V

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBackPressed()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method

.method public final onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->s1()Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->refresh()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s1()Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 8
    .line 9
    return-object p0
.end method
