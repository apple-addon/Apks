.class public final Lw7/i;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Loi/l;Lxh/Q;Lq7/j;Loi/l;Lz0/n;II)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Lxh/Q<",
            "Lcom/apple/android/music/ui/modal/u0;",
            ">;",
            "Lq7/j;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move/from16 v10, p6

    .line 6
    .line 7
    const-string v0, "bottomSheetState"

    .line 8
    .line 9
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "playlistAudioPreviewState"

    .line 13
    .line 14
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, -0x4c1d716e

    .line 18
    .line 19
    .line 20
    move-object/from16 v1, p5

    .line 21
    .line 22
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    and-int/lit8 v0, v10, 0x6

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v8, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    const/4 v0, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v0, 0x2

    .line 39
    :goto_0
    or-int/2addr v0, v10

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v0, v10

    .line 42
    :goto_1
    invoke-virtual {v8, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    const/16 v1, 0x20

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v1, 0x10

    .line 52
    .line 53
    :goto_2
    or-int/2addr v0, v1

    .line 54
    invoke-virtual {v8, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    const/16 v1, 0x100

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/16 v1, 0x80

    .line 64
    .line 65
    :goto_3
    or-int/2addr v0, v1

    .line 66
    invoke-virtual {v8, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_4

    .line 71
    .line 72
    const/16 v1, 0x800

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_4
    const/16 v1, 0x400

    .line 76
    .line 77
    :goto_4
    or-int/2addr v0, v1

    .line 78
    and-int/lit8 v1, p7, 0x10

    .line 79
    .line 80
    if-eqz v1, :cond_6

    .line 81
    .line 82
    or-int/lit16 v0, v0, 0x6000

    .line 83
    .line 84
    :cond_5
    move-object/from16 v5, p4

    .line 85
    .line 86
    goto :goto_6

    .line 87
    :cond_6
    and-int/lit16 v5, v10, 0x6000

    .line 88
    .line 89
    if-nez v5, :cond_5

    .line 90
    .line 91
    move-object/from16 v5, p4

    .line 92
    .line 93
    invoke-virtual {v8, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-eqz v6, :cond_7

    .line 98
    .line 99
    const/16 v6, 0x4000

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_7
    const/16 v6, 0x2000

    .line 103
    .line 104
    :goto_5
    or-int/2addr v0, v6

    .line 105
    :goto_6
    and-int/lit16 v6, v0, 0x2493

    .line 106
    .line 107
    const/16 v7, 0x2492

    .line 108
    .line 109
    if-ne v6, v7, :cond_9

    .line 110
    .line 111
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    if-nez v6, :cond_8

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_8
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 119
    .line 120
    .line 121
    goto/16 :goto_a

    .line 122
    .line 123
    :cond_9
    :goto_7
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 124
    .line 125
    const/4 v7, 0x0

    .line 126
    if-eqz v1, :cond_b

    .line 127
    .line 128
    const v1, -0x4a6e0294

    .line 129
    .line 130
    .line 131
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    if-ne v1, v6, :cond_a

    .line 139
    .line 140
    new-instance v1, LK/p;

    .line 141
    .line 142
    const/4 v5, 0x5

    .line 143
    invoke-direct {v1, v5}, LK/p;-><init>(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v8, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :cond_a
    check-cast v1, Loi/l;

    .line 150
    .line 151
    invoke-virtual {v8, v7}, Lz0/q;->Y(Z)V

    .line 152
    .line 153
    .line 154
    goto :goto_8

    .line 155
    :cond_b
    move-object v1, v5

    .line 156
    :goto_8
    invoke-static {v8}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    if-eqz v5, :cond_14

    .line 161
    .line 162
    instance-of v9, v5, Landroidx/lifecycle/q;

    .line 163
    .line 164
    if-eqz v9, :cond_c

    .line 165
    .line 166
    move-object v9, v5

    .line 167
    check-cast v9, Landroidx/lifecycle/q;

    .line 168
    .line 169
    invoke-interface {v9}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 170
    .line 171
    .line 172
    move-result-object v9

    .line 173
    goto :goto_9

    .line 174
    :cond_c
    sget-object v9, Ls3/a$a;->b:Ls3/a$a;

    .line 175
    .line 176
    :goto_9
    sget-object v11, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 177
    .line 178
    const-class v12, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 179
    .line 180
    invoke-virtual {v11, v12}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 181
    .line 182
    .line 183
    move-result-object v11

    .line 184
    invoke-static {v11, v5, v9, v8}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    check-cast v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 189
    .line 190
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getEditState()LQj/x0;

    .line 191
    .line 192
    .line 193
    move-result-object v9

    .line 194
    invoke-static {v9, v8}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 195
    .line 196
    .line 197
    move-result-object v9

    .line 198
    invoke-virtual {v5, v8, v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isEmptyState(Lz0/n;I)Z

    .line 199
    .line 200
    .line 201
    move-result v11

    .line 202
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v12

    .line 206
    check-cast v12, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 207
    .line 208
    const v13, -0x4a6de64b

    .line 209
    .line 210
    .line 211
    invoke-virtual {v8, v13}, Lz0/q;->P(I)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v8, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v12

    .line 218
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v13

    .line 222
    if-nez v12, :cond_d

    .line 223
    .line 224
    if-ne v13, v6, :cond_e

    .line 225
    .line 226
    :cond_d
    new-instance v13, LK/q;

    .line 227
    .line 228
    invoke-direct {v13, v11, v5, v9}, LK/q;-><init>(ZLcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lz0/t0;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v8, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    :cond_e
    check-cast v13, Loi/l;

    .line 235
    .line 236
    invoke-virtual {v8, v7}, Lz0/q;->Y(Z)V

    .line 237
    .line 238
    .line 239
    const v9, -0x4a6d9f8b

    .line 240
    .line 241
    .line 242
    invoke-virtual {v8, v9}, Lz0/q;->P(I)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v8, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v9

    .line 249
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v11

    .line 253
    if-nez v9, :cond_f

    .line 254
    .line 255
    if-ne v11, v6, :cond_10

    .line 256
    .line 257
    :cond_f
    new-instance v11, LBa/c0;

    .line 258
    .line 259
    const/16 v9, 0xb

    .line 260
    .line 261
    invoke-direct {v11, v5, v9}, LBa/c0;-><init>(Ljava/lang/Object;I)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v8, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    :cond_10
    check-cast v11, Loi/l;

    .line 268
    .line 269
    invoke-virtual {v8, v7}, Lz0/q;->Y(Z)V

    .line 270
    .line 271
    .line 272
    const v9, -0x4a6d8930

    .line 273
    .line 274
    .line 275
    invoke-virtual {v8, v9}, Lz0/q;->P(I)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v8, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v9

    .line 282
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v12

    .line 286
    if-nez v9, :cond_11

    .line 287
    .line 288
    if-ne v12, v6, :cond_12

    .line 289
    .line 290
    :cond_11
    new-instance v12, LSb/J4;

    .line 291
    .line 292
    const/4 v6, 0x5

    .line 293
    invoke-direct {v12, v5, v6}, LSb/J4;-><init>(Ljava/lang/Object;I)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v8, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    :cond_12
    move-object v6, v12

    .line 300
    check-cast v6, Loi/l;

    .line 301
    .line 302
    invoke-virtual {v8, v7}, Lz0/q;->Y(Z)V

    .line 303
    .line 304
    .line 305
    and-int/lit16 v5, v0, 0x1c0e

    .line 306
    .line 307
    shl-int/lit8 v0, v0, 0x9

    .line 308
    .line 309
    const v7, 0xe000

    .line 310
    .line 311
    .line 312
    and-int/2addr v7, v0

    .line 313
    or-int/2addr v5, v7

    .line 314
    const/high16 v7, 0x70000

    .line 315
    .line 316
    and-int/2addr v7, v0

    .line 317
    or-int/2addr v5, v7

    .line 318
    const/high16 v7, 0x1c00000

    .line 319
    .line 320
    and-int/2addr v0, v7

    .line 321
    or-int v9, v5, v0

    .line 322
    .line 323
    move-object v0, p0

    .line 324
    move-object v7, v1

    .line 325
    move-object v5, v3

    .line 326
    move-object v3, v4

    .line 327
    move-object v2, v11

    .line 328
    move-object v1, v13

    .line 329
    move-object v4, p1

    .line 330
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/ui/modal/AnthemBottomSheetKt;->a(LO0/i;Loi/l;Loi/l;Lq7/j;Loi/l;Lxh/Q;Loi/l;Loi/l;Lz0/n;I)V

    .line 331
    .line 332
    .line 333
    move-object v5, v7

    .line 334
    :goto_a
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 335
    .line 336
    .line 337
    move-result-object v8

    .line 338
    if-eqz v8, :cond_13

    .line 339
    .line 340
    new-instance v0, Lw7/h;

    .line 341
    .line 342
    move-object v1, p0

    .line 343
    move-object v2, p1

    .line 344
    move-object/from16 v3, p2

    .line 345
    .line 346
    move-object/from16 v4, p3

    .line 347
    .line 348
    move/from16 v7, p7

    .line 349
    .line 350
    move v6, v10

    .line 351
    invoke-direct/range {v0 .. v7}, Lw7/h;-><init>(LO0/i;Loi/l;Lxh/Q;Lq7/j;Loi/l;II)V

    .line 352
    .line 353
    .line 354
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 355
    .line 356
    :cond_13
    return-void

    .line 357
    :cond_14
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 358
    .line 359
    const-string v0, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 360
    .line 361
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    throw p0
.end method
