.class public final synthetic Lla/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/t;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles2/ArtistFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles2/ArtistFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/a0;->a:Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, Ljava/lang/String;

    .line 3
    .line 4
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 5
    .line 6
    check-cast p3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 7
    .line 8
    move-object v4, p4

    .line 9
    check-cast v4, Ljava/lang/String;

    .line 10
    .line 11
    check-cast p5, Ljava/lang/String;

    .line 12
    .line 13
    check-cast p6, Ljava/util/Map;

    .line 14
    .line 15
    sget p4, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 16
    .line 17
    const-string p4, "key"

    .line 18
    .line 19
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string p4, "variants"

    .line 23
    .line 24
    invoke-static {p6, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lla/a0;->a:Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 30
    .line 31
    .line 32
    move-result p4

    .line 33
    if-eqz p4, :cond_0

    .line 34
    .line 35
    goto/16 :goto_7

    .line 36
    .line 37
    :cond_0
    const-string p4, "nearby-upcoming-concerts"

    .line 38
    .line 39
    invoke-virtual {p1, p4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p4

    .line 43
    if-nez p4, :cond_12

    .line 44
    .line 45
    const-string p4, "ALL_UPCOMING_CONCERTS"

    .line 46
    .line 47
    invoke-virtual {p1, p4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p4

    .line 51
    if-eqz p4, :cond_1

    .line 52
    .line 53
    goto/16 :goto_6

    .line 54
    .line 55
    :cond_1
    if-nez p2, :cond_2

    .line 56
    .line 57
    goto/16 :goto_7

    .line 58
    .line 59
    :cond_2
    const-string p4, "albums"

    .line 60
    .line 61
    invoke-interface {p6, p4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p4

    .line 65
    check-cast p4, Ljava/util/List;

    .line 66
    .line 67
    const/4 p6, 0x0

    .line 68
    if-eqz p4, :cond_3

    .line 69
    .line 70
    const-string v1, "release-year"

    .line 71
    .line 72
    invoke-interface {p4, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p4

    .line 76
    if-ne p4, v0, :cond_3

    .line 77
    .line 78
    move p4, v0

    .line 79
    goto :goto_0

    .line 80
    :cond_3
    move p4, p6

    .line 81
    :goto_0
    const-string v1, "ESSENTIALS"

    .line 82
    .line 83
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    const/4 v2, 0x0

    .line 88
    if-eqz v1, :cond_6

    .line 89
    .line 90
    invoke-static {p2}, Lla/f0;->A(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_6

    .line 95
    .line 96
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getHref()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getHref()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-eqz p1, :cond_4

    .line 107
    .line 108
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 109
    .line 110
    .line 111
    move-result p3

    .line 112
    if-nez p3, :cond_4

    .line 113
    .line 114
    move-object v2, p1

    .line 115
    :cond_4
    if-nez v2, :cond_5

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_5
    move-object p5, v2

    .line 119
    :goto_1
    invoke-virtual {p0, p5, p2, v4, p4}, Lcom/apple/android/music/profiles2/ArtistFragment;->A1(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Z)V

    .line 120
    .line 121
    .line 122
    goto/16 :goto_7

    .line 123
    .line 124
    :cond_6
    const-string v1, "MORE_TO_HEAR"

    .line 125
    .line 126
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-eqz v1, :cond_9

    .line 131
    .line 132
    invoke-static {p2}, Lla/f0;->A(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-nez v1, :cond_9

    .line 137
    .line 138
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getHref()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    if-eqz v1, :cond_7

    .line 143
    .line 144
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    if-nez v3, :cond_7

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_7
    move-object v1, v2

    .line 152
    :goto_2
    if-nez v1, :cond_8

    .line 153
    .line 154
    move-object v1, p5

    .line 155
    :cond_8
    if-eqz v1, :cond_9

    .line 156
    .line 157
    invoke-virtual {p0, v1, p2, v4, p4}, Lcom/apple/android/music/profiles2/ArtistFragment;->A1(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Z)V

    .line 158
    .line 159
    .line 160
    goto/16 :goto_7

    .line 161
    .line 162
    :cond_9
    if-eqz p3, :cond_a

    .line 163
    .line 164
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    if-eqz v1, :cond_a

    .line 169
    .line 170
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 175
    .line 176
    if-eqz v1, :cond_a

    .line 177
    .line 178
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getHref()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    goto :goto_3

    .line 183
    :cond_a
    move-object v1, v2

    .line 184
    :goto_3
    if-eqz v1, :cond_b

    .line 185
    .line 186
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    if-nez v3, :cond_b

    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_b
    move-object v1, v2

    .line 194
    :goto_4
    if-nez v1, :cond_c

    .line 195
    .line 196
    if-eqz p5, :cond_c

    .line 197
    .line 198
    invoke-virtual {p0, p5, p2, v4, p4}, Lcom/apple/android/music/profiles2/ArtistFragment;->A1(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Z)V

    .line 199
    .line 200
    .line 201
    goto/16 :goto_7

    .line 202
    .line 203
    :cond_c
    new-instance p5, Landroid/os/Bundle;

    .line 204
    .line 205
    invoke-direct {p5}, Landroid/os/Bundle;-><init>()V

    .line 206
    .line 207
    .line 208
    const-string v1, "TOP_SONGS"

    .line 209
    .line 210
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    const-string v3, "intent_key_is_from_top_songs"

    .line 215
    .line 216
    invoke-virtual {p5, v3, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 217
    .line 218
    .line 219
    const-string v1, "albumsShowReleaseYear"

    .line 220
    .line 221
    invoke-virtual {p5, v1, p4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->x1()Lcom/apple/android/music/common/t0;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->v1()Landroid/view/View;

    .line 229
    .line 230
    .line 231
    move-result-object v7

    .line 232
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    .line 234
    .line 235
    if-eqz p3, :cond_d

    .line 236
    .line 237
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    if-eqz p0, :cond_d

    .line 242
    .line 243
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 248
    .line 249
    if-eqz p0, :cond_d

    .line 250
    .line 251
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getHref()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    goto :goto_5

    .line 256
    :cond_d
    move-object p0, v2

    .line 257
    :goto_5
    if-nez p0, :cond_e

    .line 258
    .line 259
    goto/16 :goto_7

    .line 260
    .line 261
    :cond_e
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 262
    .line 263
    .line 264
    move-result-object p3

    .line 265
    if-eqz p3, :cond_13

    .line 266
    .line 267
    invoke-static {p3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object p3

    .line 271
    check-cast p3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 272
    .line 273
    if-eqz p3, :cond_13

    .line 274
    .line 275
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 276
    .line 277
    .line 278
    new-instance v6, Landroid/os/Bundle;

    .line 279
    .line 280
    invoke-direct {v6, p5}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 281
    .line 282
    .line 283
    const-string p3, "profileViewRelationShipKey"

    .line 284
    .line 285
    invoke-virtual {v6, p3, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    iget p1, v1, Lcom/apple/android/music/common/r;->y:I

    .line 289
    .line 290
    add-int/2addr p1, v0

    .line 291
    const-string p3, "intent_key_fragments_to_pop"

    .line 292
    .line 293
    invoke-virtual {v6, p3, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 294
    .line 295
    .line 296
    const-string p1, "KEY_PAGINATION_CANVAS_PAGE"

    .line 297
    .line 298
    invoke-virtual {v6, p1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 299
    .line 300
    .line 301
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    invoke-virtual {p0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 306
    .line 307
    .line 308
    move-result-object p0

    .line 309
    const-string p1, "include"

    .line 310
    .line 311
    const-string p3, "contents"

    .line 312
    .line 313
    invoke-virtual {p0, p1, p3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 314
    .line 315
    .line 316
    move-result-object p0

    .line 317
    const-string p1, "extend"

    .line 318
    .line 319
    const-string p3, "seeAllDisplay"

    .line 320
    .line 321
    invoke-virtual {p0, p1, p3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    const-string p1, "omit[resource]"

    .line 326
    .line 327
    const-string p3, "autos"

    .line 328
    .line 329
    invoke-virtual {p0, p1, p3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 330
    .line 331
    .line 332
    move-result-object p0

    .line 333
    const-string p1, "platform"

    .line 334
    .line 335
    const-string p3, "android"

    .line 336
    .line 337
    invoke-virtual {p0, p1, p3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 338
    .line 339
    .line 340
    move-result-object p0

    .line 341
    invoke-virtual {p0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 342
    .line 343
    .line 344
    move-result-object p0

    .line 345
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object p0

    .line 349
    const-string p1, "toString(...)"

    .line 350
    .line 351
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    if-eqz p1, :cond_f

    .line 359
    .line 360
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 361
    .line 362
    .line 363
    move-result p1

    .line 364
    if-eqz p1, :cond_10

    .line 365
    .line 366
    :cond_f
    move p6, v0

    .line 367
    :cond_10
    xor-int/lit8 v3, p6, 0x1

    .line 368
    .line 369
    if-nez p6, :cond_11

    .line 370
    .line 371
    invoke-static {p2}, Lcom/apple/android/music/utils/q0;->a(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/lang/Integer;

    .line 372
    .line 373
    .line 374
    move-result-object p1

    .line 375
    if-eqz p1, :cond_11

    .line 376
    .line 377
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 378
    .line 379
    .line 380
    move-result p1

    .line 381
    const-string p3, "KEY_PAGINATION_OFFSET"

    .line 382
    .line 383
    invoke-virtual {v6, p3, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 384
    .line 385
    .line 386
    :cond_11
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/common/t0;->z0([Lcom/apple/android/music/mediaapi/models/MediaEntity;[Ljava/lang/String;Z)I

    .line 391
    .line 392
    .line 393
    move-result v5

    .line 394
    const/4 v8, 0x1

    .line 395
    move-object v2, p0

    .line 396
    invoke-virtual/range {v1 .. v8}, Lcom/apple/android/music/common/t0;->C0(Ljava/lang/String;ZLjava/lang/String;ILandroid/os/Bundle;Landroid/view/View;Z)V

    .line 397
    .line 398
    .line 399
    goto :goto_7

    .line 400
    :cond_12
    :goto_6
    const-string p1, "seeAll"

    .line 401
    .line 402
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles2/ArtistFragment;->z1(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    :cond_13
    :goto_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 406
    .line 407
    return-object p0
.end method
