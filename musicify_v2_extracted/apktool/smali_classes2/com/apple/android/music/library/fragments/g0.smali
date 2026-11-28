.class public abstract Lcom/apple/android/music/library/fragments/g0;
.super Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/apple/android/music/library/LibrarySortOptionsViewModel;",
        ">",
        "Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;"
    }
.end annotation


# static fields
.field public static final synthetic H:I


# instance fields
.field public x:La8/a;

.field public y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A1()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->GENRES:Lcom/apple/android/music/library/model/LibrarySections;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 19
    .line 20
    if-eq v0, v3, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 29
    .line 30
    if-ne v0, v3, :cond_1

    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    return v2

    .line 41
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 48
    .line 49
    if-eq v0, v3, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eq v0, v1, :cond_2

    .line 58
    .line 59
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 66
    .line 67
    if-eq v0, v1, :cond_2

    .line 68
    .line 69
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 76
    .line 77
    if-eq p0, v0, :cond_2

    .line 78
    .line 79
    return v2

    .line 80
    :cond_2
    const/4 p0, 0x0

    .line 81
    return p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 12

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/g0;->A1()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    const p0, 0x7f0f000b

    .line 26
    .line 27
    .line 28
    return p0

    .line 29
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    sget-object v2, Lcom/apple/android/music/library/fragments/g0$a;->a:[I

    .line 35
    .line 36
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 37
    .line 38
    invoke-virtual {v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    aget v3, v2, v3

    .line 47
    .line 48
    const v4, 0x7f140ac5

    .line 49
    .line 50
    .line 51
    const v5, 0x7f140ac1

    .line 52
    .line 53
    .line 54
    const v6, 0x7f140ac4

    .line 55
    .line 56
    .line 57
    const v7, 0x7f140abe

    .line 58
    .line 59
    .line 60
    const v8, 0x7f140ac0

    .line 61
    .line 62
    .line 63
    const v9, 0x7f140abf

    .line 64
    .line 65
    .line 66
    const v10, 0x7f140ac2

    .line 67
    .line 68
    .line 69
    const v11, 0x7f140ac6

    .line 70
    .line 71
    .line 72
    packed-switch v3, :pswitch_data_0

    .line 73
    .line 74
    .line 75
    goto/16 :goto_0

    .line 76
    .line 77
    :pswitch_0
    new-instance v2, La8/a;

    .line 78
    .line 79
    sget-object v3, LOa/d;->BY_TITLE:LOa/d;

    .line 80
    .line 81
    invoke-virtual {v3}, LOa/d;->getPosition()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    invoke-direct {v2, v3, v11, v1}, La8/a;-><init>(III)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    new-instance v1, La8/a;

    .line 92
    .line 93
    sget-object v2, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 94
    .line 95
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    invoke-direct {v1, v2, v10}, La8/a;-><init>(II)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    new-instance v1, La8/a;

    .line 106
    .line 107
    sget-object v2, LOa/d;->BY_NEWEST_FIRST:LOa/d;

    .line 108
    .line 109
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    invoke-direct {v1, v2, v9}, La8/a;-><init>(II)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    new-instance v1, La8/a;

    .line 120
    .line 121
    sget-object v2, LOa/d;->BY_OLDEST_FIRST:LOa/d;

    .line 122
    .line 123
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    invoke-direct {v1, v2, v8}, La8/a;-><init>(II)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    goto/16 :goto_0

    .line 134
    .line 135
    :pswitch_1
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 136
    .line 137
    invoke-virtual {v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType()Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-eqz v3, :cond_3

    .line 142
    .line 143
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 144
    .line 145
    invoke-virtual {v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    aget v2, v2, v3

    .line 154
    .line 155
    const/4 v3, 0x1

    .line 156
    if-eq v2, v3, :cond_2

    .line 157
    .line 158
    const/4 v3, 0x2

    .line 159
    if-eq v2, v3, :cond_2

    .line 160
    .line 161
    const/4 v3, 0x3

    .line 162
    if-eq v2, v3, :cond_2

    .line 163
    .line 164
    new-instance v2, La8/a;

    .line 165
    .line 166
    sget-object v3, LOa/d;->BY_TITLE:LOa/d;

    .line 167
    .line 168
    invoke-virtual {v3}, LOa/d;->getPosition()I

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    invoke-direct {v2, v3, v11, v1}, La8/a;-><init>(III)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    new-instance v1, La8/a;

    .line 179
    .line 180
    sget-object v2, LOa/d;->BY_ARTIST:LOa/d;

    .line 181
    .line 182
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    invoke-direct {v1, v2, v7}, La8/a;-><init>(II)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    goto/16 :goto_0

    .line 193
    .line 194
    :cond_2
    new-instance v2, La8/a;

    .line 195
    .line 196
    sget-object v3, LOa/d;->BY_TITLE:LOa/d;

    .line 197
    .line 198
    invoke-virtual {v3}, LOa/d;->getPosition()I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    invoke-direct {v2, v3, v11, v1}, La8/a;-><init>(III)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    new-instance v1, La8/a;

    .line 209
    .line 210
    sget-object v2, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 211
    .line 212
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    invoke-direct {v1, v2, v10}, La8/a;-><init>(II)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    new-instance v1, La8/a;

    .line 223
    .line 224
    sget-object v2, LOa/d;->BY_NEWEST_FIRST:LOa/d;

    .line 225
    .line 226
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    invoke-direct {v1, v2, v9}, La8/a;-><init>(II)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    new-instance v1, La8/a;

    .line 237
    .line 238
    sget-object v2, LOa/d;->BY_OLDEST_FIRST:LOa/d;

    .line 239
    .line 240
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    invoke-direct {v1, v2, v8}, La8/a;-><init>(II)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    goto/16 :goto_0

    .line 251
    .line 252
    :cond_3
    :pswitch_2
    new-instance v2, La8/a;

    .line 253
    .line 254
    sget-object v3, LOa/d;->BY_ARTIST:LOa/d;

    .line 255
    .line 256
    invoke-virtual {v3}, LOa/d;->getPosition()I

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    invoke-direct {v2, v3, v7, v1}, La8/a;-><init>(III)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    new-instance v1, La8/a;

    .line 267
    .line 268
    sget-object v2, LOa/d;->BY_TITLE:LOa/d;

    .line 269
    .line 270
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    invoke-direct {v1, v2, v11}, La8/a;-><init>(II)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    new-instance v1, La8/a;

    .line 281
    .line 282
    sget-object v2, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 283
    .line 284
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 285
    .line 286
    .line 287
    move-result v2

    .line 288
    invoke-direct {v1, v2, v10}, La8/a;-><init>(II)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    goto/16 :goto_0

    .line 295
    .line 296
    :pswitch_3
    new-instance v2, La8/a;

    .line 297
    .line 298
    sget-object v3, LOa/d;->BY_TITLE:LOa/d;

    .line 299
    .line 300
    invoke-virtual {v3}, LOa/d;->getPosition()I

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    invoke-direct {v2, v3, v11, v1}, La8/a;-><init>(III)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    new-instance v1, La8/a;

    .line 311
    .line 312
    sget-object v2, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 313
    .line 314
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    invoke-direct {v1, v2, v10}, La8/a;-><init>(II)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    new-instance v1, La8/a;

    .line 325
    .line 326
    sget-object v2, LOa/d;->BY_RECENTLY_PLAYED:LOa/d;

    .line 327
    .line 328
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 329
    .line 330
    .line 331
    move-result v2

    .line 332
    invoke-direct {v1, v2, v6}, La8/a;-><init>(II)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    new-instance v1, La8/a;

    .line 339
    .line 340
    sget-object v2, LOa/d;->BY_PLAYLIST_TYPE:LOa/d;

    .line 341
    .line 342
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 343
    .line 344
    .line 345
    move-result v2

    .line 346
    invoke-direct {v1, v2, v5}, La8/a;-><init>(II)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    new-instance v1, La8/a;

    .line 353
    .line 354
    sget-object v2, LOa/d;->BY_RECENTLY_UPDATED:LOa/d;

    .line 355
    .line 356
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    invoke-direct {v1, v2, v4}, La8/a;-><init>(II)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    goto :goto_0

    .line 367
    :pswitch_4
    new-instance v2, La8/a;

    .line 368
    .line 369
    sget-object v3, LOa/d;->BY_TITLE:LOa/d;

    .line 370
    .line 371
    invoke-virtual {v3}, LOa/d;->getPosition()I

    .line 372
    .line 373
    .line 374
    move-result v3

    .line 375
    invoke-direct {v2, v3, v11, v1}, La8/a;-><init>(III)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    new-instance v1, La8/a;

    .line 382
    .line 383
    sget-object v2, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 384
    .line 385
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 386
    .line 387
    .line 388
    move-result v2

    .line 389
    invoke-direct {v1, v2, v10}, La8/a;-><init>(II)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    new-instance v1, La8/a;

    .line 396
    .line 397
    sget-object v2, LOa/d;->BY_RECENTLY_PLAYED:LOa/d;

    .line 398
    .line 399
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 400
    .line 401
    .line 402
    move-result v2

    .line 403
    invoke-direct {v1, v2, v6}, La8/a;-><init>(II)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    new-instance v1, La8/a;

    .line 410
    .line 411
    sget-object v2, LOa/d;->BY_RECENTLY_UPDATED:LOa/d;

    .line 412
    .line 413
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 414
    .line 415
    .line 416
    move-result v2

    .line 417
    invoke-direct {v1, v2, v4}, La8/a;-><init>(II)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    new-instance v1, La8/a;

    .line 424
    .line 425
    sget-object v2, LOa/d;->BY_PLAYLIST_TYPE:LOa/d;

    .line 426
    .line 427
    invoke-virtual {v2}, LOa/d;->getPosition()I

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    invoke-direct {v1, v2, v5}, La8/a;-><init>(II)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    :goto_0
    new-instance v1, La8/a;

    .line 438
    .line 439
    const/16 v2, -0xa

    .line 440
    .line 441
    const v3, 0x7f140abd

    .line 442
    .line 443
    .line 444
    invoke-direct {v1, v2, v3}, La8/a;-><init>(II)V

    .line 445
    .line 446
    .line 447
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/g0;->x:La8/a;

    .line 448
    .line 449
    iput-object v0, v1, La8/a;->c:Ljava/util/ArrayList;

    .line 450
    .line 451
    const p0, 0x7f0f0014

    .line 452
    .line 453
    .line 454
    return p0

    .line 455
    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_4
        :pswitch_3
        :pswitch_1
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method

.method public final invalidateOptionsMenu()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->a:Lcom/apple/android/music/common/ActivityViewModel;

    .line 2
    .line 3
    const/16 v0, 0x16

    .line 4
    .line 5
    invoke-interface {p0, v0}, Lcom/apple/android/music/viewmodel/c;->notifyEvent(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lic/a;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p1, v0}, Lic/a;-><init>(Landroidx/fragment/app/t;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "store"

    .line 22
    .line 23
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v2, "defaultCreationExtras"

    .line 27
    .line 28
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Lu3/d;

    .line 32
    .line 33
    invoke-direct {v2, v0, p1, v1}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/g0;->w1()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1}, Lvi/d;->h()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v2, v0, p1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 61
    .line 62
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 66
    .line 67
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 68
    .line 69
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p0
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->x:La8/a;

    .line 5
    .line 6
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onDestroy()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 7

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    sparse-switch v0, :sswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/fragments/g0;->y1(I)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    goto/16 :goto_4

    .line 19
    .line 20
    :sswitch_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 25
    .line 26
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->popFragmentsInAddToPlaylist(Landroid/content/Context;I)V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :sswitch_1
    invoke-virtual {p0, v1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->setIsShowLibrarySectionEditMode(Z)V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :sswitch_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const v3, 0x7f0a0081

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-nez v0, :cond_0

    .line 47
    .line 48
    invoke-interface {p1}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSortOrderPosition()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    const/4 v3, -0x1

    .line 59
    if-eq p1, v3, :cond_2

    .line 60
    .line 61
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/g0;->x:La8/a;

    .line 62
    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    iget-object v3, v3, La8/a;->c:Ljava/util/ArrayList;

    .line 66
    .line 67
    move v4, v2

    .line 68
    :goto_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-ge v4, v5, :cond_2

    .line 73
    .line 74
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    check-cast v5, La8/a;

    .line 79
    .line 80
    iget v5, v5, La8/a;->e:I

    .line 81
    .line 82
    if-ne v5, p1, :cond_1

    .line 83
    .line 84
    move v5, v1

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    move v5, v2

    .line 87
    :goto_1
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    check-cast v6, La8/a;

    .line 92
    .line 93
    iput-boolean v5, v6, La8/a;->a:Z

    .line 94
    .line 95
    add-int/lit8 v4, v4, 0x1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    new-instance p1, Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 101
    .line 102
    .line 103
    new-instance v3, La8/a;

    .line 104
    .line 105
    const v4, 0x7f140938

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    const/4 v5, 0x3

    .line 113
    invoke-direct {v3, v5, v4}, La8/a;-><init>(ILjava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-virtual {v3}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-interface {v3}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    if-eqz v3, :cond_3

    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    if-nez v3, :cond_3

    .line 138
    .line 139
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 140
    .line 141
    invoke-virtual {v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSectionToDetail()I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-nez v3, :cond_3

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    if-eqz v3, :cond_3

    .line 152
    .line 153
    new-instance v3, La8/a;

    .line 154
    .line 155
    const v4, 0x7f14059e

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    const/4 v5, 0x5

    .line 163
    invoke-direct {v3, v5, v4}, La8/a;-><init>(ILjava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    :cond_3
    invoke-static {}, LA/b;->g()Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    if-eqz v3, :cond_5

    .line 174
    .line 175
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 176
    .line 177
    invoke-virtual {v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->shouldShowFavoriteMenuItemFiltersForLibrarySection()Z

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    if-eqz v3, :cond_5

    .line 182
    .line 183
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 184
    .line 185
    invoke-virtual {v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isOnlyFavoriteFilterActive()Z

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 190
    .line 191
    invoke-virtual {v4}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getAllItemsMenuItemTitle()Ljava/lang/Integer;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    new-instance v5, La8/a;

    .line 196
    .line 197
    if-eqz v4, :cond_4

    .line 198
    .line 199
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    invoke-virtual {p0, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    goto :goto_2

    .line 208
    :cond_4
    const/4 v4, 0x0

    .line 209
    :goto_2
    const/16 v6, 0x64

    .line 210
    .line 211
    invoke-direct {v5, v6, v4}, La8/a;-><init>(ILjava/lang/String;)V

    .line 212
    .line 213
    .line 214
    iput-boolean v1, v5, La8/a;->g:Z

    .line 215
    .line 216
    iput-boolean v1, v5, La8/a;->f:Z

    .line 217
    .line 218
    xor-int/lit8 v4, v3, 0x1

    .line 219
    .line 220
    iput-boolean v4, v5, La8/a;->a:Z

    .line 221
    .line 222
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 223
    .line 224
    invoke-virtual {v4}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getAllItemsMenuItemIcon()I

    .line 225
    .line 226
    .line 227
    move-result v4

    .line 228
    iput v4, v5, La8/a;->d:I

    .line 229
    .line 230
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    new-instance v4, La8/a;

    .line 234
    .line 235
    const v5, 0x7f1405f2

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0, v5}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    const/16 v6, 0x65

    .line 243
    .line 244
    invoke-direct {v4, v6, v5}, La8/a;-><init>(ILjava/lang/String;)V

    .line 245
    .line 246
    .line 247
    iput-boolean v1, v4, La8/a;->f:Z

    .line 248
    .line 249
    iput-boolean v3, v4, La8/a;->a:Z

    .line 250
    .line 251
    const v3, 0x7f080674

    .line 252
    .line 253
    .line 254
    iput v3, v4, La8/a;->d:I

    .line 255
    .line 256
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    :cond_5
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/g0;->x:La8/a;

    .line 260
    .line 261
    if-eqz v3, :cond_6

    .line 262
    .line 263
    iget-object v3, v3, La8/a;->c:Ljava/util/ArrayList;

    .line 264
    .line 265
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 270
    .line 271
    .line 272
    move-result v4

    .line 273
    if-eqz v4, :cond_6

    .line 274
    .line 275
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    check-cast v4, La8/a;

    .line 280
    .line 281
    iput-boolean v1, v4, La8/a;->f:Z

    .line 282
    .line 283
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    goto :goto_3

    .line 287
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    new-instance v3, Lcom/apple/android/music/library/fragments/f0;

    .line 292
    .line 293
    invoke-direct {v3, p0}, Lcom/apple/android/music/library/fragments/f0;-><init>(Lcom/apple/android/music/library/fragments/g0;)V

    .line 294
    .line 295
    .line 296
    invoke-static {v1, v0, p1, v3}, La8/b;->a(Landroid/content/Context;Landroid/view/View;Ljava/util/ArrayList;La8/d$a;)V

    .line 297
    .line 298
    .line 299
    return v2

    .line 300
    :sswitch_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    instance-of v3, v0, Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 305
    .line 306
    if-eqz v3, :cond_a

    .line 307
    .line 308
    check-cast v0, Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 309
    .line 310
    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 311
    .line 312
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 317
    .line 318
    if-ne v0, v3, :cond_9

    .line 319
    .line 320
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    if-eqz p0, :cond_8

    .line 325
    .line 326
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    invoke-virtual {p1}, Landroidx/fragment/app/G;->Q()Z

    .line 331
    .line 332
    .line 333
    move-result p1

    .line 334
    if-eqz p1, :cond_7

    .line 335
    .line 336
    return v2

    .line 337
    :cond_7
    invoke-virtual {p0}, Le/i;->onBackPressed()V

    .line 338
    .line 339
    .line 340
    :cond_8
    return v1

    .line 341
    :cond_9
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 342
    .line 343
    .line 344
    move-result p0

    .line 345
    return p0

    .line 346
    :cond_a
    instance-of v0, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsFragment;

    .line 347
    .line 348
    if-eqz v0, :cond_b

    .line 349
    .line 350
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 351
    .line 352
    .line 353
    move-result p0

    .line 354
    return p0

    .line 355
    :cond_b
    :goto_4
    :sswitch_4
    if-eqz v2, :cond_d

    .line 356
    .line 357
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    if-eqz v0, :cond_c

    .line 362
    .line 363
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    invoke-virtual {v0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 368
    .line 369
    .line 370
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/g0;->x1()V

    .line 371
    .line 372
    .line 373
    :cond_d
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 374
    .line 375
    .line 376
    move-result p0

    .line 377
    return p0

    .line 378
    nop

    .line 379
    :sswitch_data_0
    .sparse-switch
        0x16 -> :sswitch_4
        0x102002c -> :sswitch_3
        0x7f0a0081 -> :sswitch_2
        0x7f0a06cc -> :sswitch_1
        0x7f0a0772 -> :sswitch_0
    .end sparse-switch
.end method

.method public onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 8

    .line 1
    const v0, 0x7f0a083b

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 9
    .line 10
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    const/4 v5, 0x0

    .line 18
    if-ne v2, v3, :cond_1

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    sget-object v3, LQb/a;->a:LQb/a;

    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-static {}, LQb/a;->h()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 40
    .line 41
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_0

    .line 46
    .line 47
    move v2, v4

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move v2, v5

    .line 50
    :goto_0
    invoke-interface {v1, v2}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSortOrderPosition()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    const/4 v2, -0x1

    .line 60
    if-eq v1, v2, :cond_3

    .line 61
    .line 62
    const/16 v2, 0x16

    .line 63
    .line 64
    invoke-interface {p1, v2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    if-eqz v3, :cond_3

    .line 69
    .line 70
    invoke-interface {p1, v2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-interface {v2}, Landroid/view/MenuItem;->getSubMenu()Landroid/view/SubMenu;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    if-eqz v2, :cond_3

    .line 79
    .line 80
    move v3, v5

    .line 81
    :goto_1
    invoke-interface {v2}, Landroid/view/Menu;->size()I

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-ge v3, v6, :cond_3

    .line 86
    .line 87
    invoke-interface {v2, v3}, Landroid/view/Menu;->getItem(I)Landroid/view/MenuItem;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-interface {v6}, Landroid/view/MenuItem;->getItemId()I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-ne v7, v1, :cond_2

    .line 96
    .line 97
    invoke-interface {v6, v4}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 98
    .line 99
    .line 100
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_3
    const v1, 0x7f0a06cc

    .line 104
    .line 105
    .line 106
    invoke-interface {p1, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-static {}, LA/b;->g()Z

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-eqz v2, :cond_4

    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-nez v2, :cond_4

    .line 121
    .line 122
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSectionToDetail()I

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-nez v2, :cond_4

    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-eqz v2, :cond_4

    .line 135
    .line 136
    if-eqz v1, :cond_5

    .line 137
    .line 138
    invoke-interface {v1, v4}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_4
    if-eqz v1, :cond_5

    .line 143
    .line 144
    invoke-interface {v1, v5}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 145
    .line 146
    .line 147
    :cond_5
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 148
    .line 149
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 154
    .line 155
    const v3, 0x7f060081

    .line 156
    .line 157
    .line 158
    if-ne v1, v2, :cond_6

    .line 159
    .line 160
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    if-eqz v0, :cond_6

    .line 165
    .line 166
    invoke-interface {v0}, Landroid/view/MenuItem;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    if-eqz v0, :cond_6

    .line 171
    .line 172
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-virtual {v1, v3}, Landroid/content/Context;->getColor(I)I

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 184
    .line 185
    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 186
    .line 187
    .line 188
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 189
    .line 190
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->shouldShowFavoriteMenuItemFiltersForLibrarySection()Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-eqz v0, :cond_8

    .line 195
    .line 196
    const v0, 0x7f0a0081

    .line 197
    .line 198
    .line 199
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    if-eqz p1, :cond_8

    .line 204
    .line 205
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 210
    .line 211
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->resourceForFavoriteFilterStatus()I

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    invoke-virtual {v0, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 220
    .line 221
    .line 222
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    invoke-virtual {p0, v3}, Landroid/content/Context;->getColor(I)I

    .line 227
    .line 228
    .line 229
    move-result p0

    .line 230
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 231
    .line 232
    invoke-virtual {v0, p0, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 233
    .line 234
    .line 235
    invoke-interface {p1}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    if-eqz p0, :cond_7

    .line 240
    .line 241
    instance-of p1, p0, Landroid/widget/ImageView;

    .line 242
    .line 243
    if-eqz p1, :cond_8

    .line 244
    .line 245
    check-cast p0, Landroid/widget/ImageView;

    .line 246
    .line 247
    invoke-virtual {p0, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 248
    .line 249
    .line 250
    return-void

    .line 251
    :cond_7
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    .line 252
    .line 253
    .line 254
    :cond_8
    return-void
.end method

.method public abstract w1()Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end method

.method public x1()V
    .locals 0

    .line 1
    return-void
.end method

.method public final y1(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSortOrderPosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    if-eq p1, v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const-string v1, "section"

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 30
    .line 31
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sget-object v1, Lja/Y;->J:Ljava/util/concurrent/ConcurrentHashMap;

    .line 39
    .line 40
    invoke-virtual {v1, p0, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {p0}, Lja/Y;->z(Lcom/apple/android/music/library/model/LibrarySections;)LO2/e$a;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {v0, p0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 71
    .line 72
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sget-object v1, Lja/Y;->J:Ljava/util/concurrent/ConcurrentHashMap;

    .line 80
    .line 81
    invoke-virtual {v1, p0, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {p0}, Lja/Y;->z(Lcom/apple/android/music/library/model/LibrarySections;)LO2/e$a;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {v0, p0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :goto_0
    const/4 p0, 0x1

    .line 105
    return p0

    .line 106
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 107
    return p0
.end method

.method public z1(I)V
    .locals 3

    .line 1
    const/16 v0, 0x65

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isTopLibrarySection()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const-string v1, "section"

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v2, Lja/Y;->a:Lja/Y;

    .line 25
    .line 26
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sget-object v2, Lja/Y;->K:Ljava/util/concurrent/ConcurrentHashMap;

    .line 34
    .line 35
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    sget-object v1, Lja/Y;->a:Lja/Y;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {v0}, Lja/Y;->b(Lcom/apple/android/music/library/model/LibrarySections;)LO2/e$a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v1, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sget-object v2, Lja/Y;->a:Lja/Y;

    .line 66
    .line 67
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    sget-object v2, Lja/Y;->L:Ljava/util/concurrent/ConcurrentHashMap;

    .line 75
    .line 76
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    sget-object v1, Lja/Y;->a:Lja/Y;

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-static {v0}, Lja/Y;->c(Lcom/apple/android/music/library/model/LibrarySections;)LO2/e$a;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {v1, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-eqz p1, :cond_2

    .line 104
    .line 105
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p1}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 110
    .line 111
    .line 112
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/g0;->x1()V

    .line 113
    .line 114
    .line 115
    return-void
.end method
