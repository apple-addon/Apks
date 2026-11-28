.class public final LGa/d;
.super LGa/e;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/S0;


# static fields
.field public static final synthetic X:I


# instance fields
.field public final W:Lcom/apple/android/music/search2/RecentlySearchedFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search2/RecentlySearchedFragment;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LGa/e;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, LGa/d;->W:Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final A(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p0, "item"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final a(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    const-string v4, "item"

    .line 10
    .line 11
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v4, "view"

    .line 15
    .line 16
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    const/16 v5, 0x1a

    .line 24
    .line 25
    const/4 v6, 0x1

    .line 26
    const/4 v7, 0x0

    .line 27
    if-eq v4, v5, :cond_1

    .line 28
    .line 29
    const/16 v5, 0x1b

    .line 30
    .line 31
    if-eq v4, v5, :cond_1

    .line 32
    .line 33
    const/16 v5, 0x1e

    .line 34
    .line 35
    if-eq v4, v5, :cond_1

    .line 36
    .line 37
    const/16 v5, 0x21

    .line 38
    .line 39
    if-eq v4, v5, :cond_1

    .line 40
    .line 41
    const/16 v5, 0x25

    .line 42
    .line 43
    if-eq v4, v5, :cond_1

    .line 44
    .line 45
    const/16 v5, 0x2a

    .line 46
    .line 47
    if-eq v4, v5, :cond_0

    .line 48
    .line 49
    const/16 v5, 0x2d

    .line 50
    .line 51
    if-eq v4, v5, :cond_1

    .line 52
    .line 53
    packed-switch v4, :pswitch_data_0

    .line 54
    .line 55
    .line 56
    packed-switch v4, :pswitch_data_1

    .line 57
    .line 58
    .line 59
    packed-switch v4, :pswitch_data_2

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 63
    .line 64
    .line 65
    move-object v9, v7

    .line 66
    goto :goto_1

    .line 67
    :pswitch_0
    invoke-static {v1, v7, v6, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v0, v3, v2, v1}, LGa/e;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_0
    :pswitch_1
    sget-object v4, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->play:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 76
    .line 77
    :goto_0
    move-object v9, v4

    .line 78
    goto :goto_1

    .line 79
    :cond_1
    :pswitch_2
    iget-object v4, v0, LGa/d;->W:Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 80
    .line 81
    if-eqz v4, :cond_2

    .line 82
    .line 83
    iget-object v4, v4, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 84
    .line 85
    if-eqz v4, :cond_2

    .line 86
    .line 87
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 88
    .line 89
    invoke-virtual {v4, v5}, Lcom/apple/android/music/search/SearchViewModel;->setShowSearchKeyboardAutomatically(Ljava/lang/Boolean;)V

    .line 90
    .line 91
    .line 92
    :cond_2
    sget-object v4, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->navigate:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :goto_1
    if-eqz v9, :cond_11

    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary()Ljava/lang/Boolean;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-eqz v4, :cond_3

    .line 108
    .line 109
    sget-object v4, Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;->ForceTouch:Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;

    .line 110
    .line 111
    :goto_2
    move-object v10, v4

    .line 112
    goto :goto_3

    .line 113
    :cond_3
    sget-object v4, Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;->ContentListItem:Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :goto_3
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v11

    .line 120
    new-instance v13, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 123
    .line 124
    .line 125
    new-instance v4, Ljava/util/HashMap;

    .line 126
    .line 127
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    const-string v12, "id"

    .line 135
    .line 136
    invoke-virtual {v4, v12, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    const-string v8, "ContentListItem"

    .line 140
    .line 141
    const-string v14, "locationType"

    .line 142
    .line 143
    invoke-virtual {v4, v14, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    const-string v15, "locationPosition"

    .line 151
    .line 152
    invoke-virtual {v4, v15, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary()Ljava/lang/Boolean;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    invoke-static {v8, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v8

    .line 163
    const-string v7, "kind"

    .line 164
    .line 165
    const-string v6, "libraryItem"

    .line 166
    .line 167
    move/from16 v16, v8

    .line 168
    .line 169
    const-string v8, "name"

    .line 170
    .line 171
    if-eqz v16, :cond_4

    .line 172
    .line 173
    invoke-virtual {v4, v12, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v4, v8, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v4, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-object/from16 v16, v9

    .line 183
    .line 184
    const-string v9, "description"

    .line 185
    .line 186
    invoke-virtual {v4, v9, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    goto :goto_4

    .line 190
    :cond_4
    move-object/from16 v16, v9

    .line 191
    .line 192
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v9

    .line 196
    invoke-virtual {v4, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    sget-object v9, LN8/c;->Companion:LN8/c$c;

    .line 200
    .line 201
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 202
    .line 203
    .line 204
    move-result v17

    .line 205
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    invoke-static/range {v17 .. v17}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v9

    .line 212
    invoke-virtual {v4, v7, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    :goto_4
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary()Ljava/lang/Boolean;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v4

    .line 226
    if-eqz v4, :cond_5

    .line 227
    .line 228
    new-instance v4, Ljava/util/HashMap;

    .line 229
    .line 230
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v9

    .line 237
    invoke-virtual {v4, v12, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    const-string v9, "button"

    .line 241
    .line 242
    invoke-virtual {v4, v14, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 246
    .line 247
    .line 248
    move-result-object v9

    .line 249
    invoke-virtual {v4, v15, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    const-string v9, "addToLibrary"

    .line 253
    .line 254
    invoke-virtual {v4, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    :cond_5
    new-instance v14, Ljava/util/HashMap;

    .line 261
    .line 262
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary()Ljava/lang/Boolean;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v4

    .line 273
    const-string v8, "playType"

    .line 274
    .line 275
    const-string v9, "artistName"

    .line 276
    .line 277
    const-string v12, "lyricSnippet"

    .line 278
    .line 279
    if-eqz v4, :cond_6

    .line 280
    .line 281
    invoke-virtual {v14, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v14, v9, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v14, v12, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    sget-object v4, LN8/c;->Companion:LN8/c$c;

    .line 291
    .line 292
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 293
    .line 294
    .line 295
    invoke-static {v1}, LN8/c$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 296
    .line 297
    .line 298
    move-result v4

    .line 299
    if-eqz v4, :cond_f

    .line 300
    .line 301
    invoke-virtual {v14, v8, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    goto/16 :goto_8

    .line 305
    .line 306
    :cond_6
    sget-object v4, LN8/c;->Companion:LN8/c$c;

    .line 307
    .line 308
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 309
    .line 310
    .line 311
    move-result v15

    .line 312
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 313
    .line 314
    .line 315
    invoke-static {v15}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    if-nez v4, :cond_7

    .line 320
    .line 321
    const-string v4, "unknown"

    .line 322
    .line 323
    :cond_7
    invoke-virtual {v14, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    invoke-static {v1}, LN8/c$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 327
    .line 328
    .line 329
    move-result v4

    .line 330
    if-eqz v4, :cond_8

    .line 331
    .line 332
    const-string v4, "trackSelection"

    .line 333
    .line 334
    invoke-virtual {v14, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    :cond_8
    invoke-static {v1}, LN8/c$c;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v4

    .line 341
    const-string v7, ""

    .line 342
    .line 343
    if-nez v4, :cond_9

    .line 344
    .line 345
    move-object v4, v7

    .line 346
    :cond_9
    invoke-virtual {v14, v9, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 350
    .line 351
    .line 352
    move-result-object v4

    .line 353
    if-eqz v4, :cond_a

    .line 354
    .line 355
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getSnippets()Ljava/util/List;

    .line 356
    .line 357
    .line 358
    move-result-object v4

    .line 359
    goto :goto_5

    .line 360
    :cond_a
    const/4 v4, 0x0

    .line 361
    :goto_5
    move-object v8, v4

    .line 362
    check-cast v8, Ljava/util/Collection;

    .line 363
    .line 364
    if-eqz v8, :cond_e

    .line 365
    .line 366
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 367
    .line 368
    .line 369
    move-result v8

    .line 370
    if-eqz v8, :cond_b

    .line 371
    .line 372
    goto :goto_7

    .line 373
    :cond_b
    const/4 v8, 0x0

    .line 374
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v9

    .line 378
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    .line 379
    .line 380
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v9

    .line 384
    if-eqz v9, :cond_e

    .line 385
    .line 386
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 387
    .line 388
    .line 389
    move-result v9

    .line 390
    if-eqz v9, :cond_c

    .line 391
    .line 392
    goto :goto_7

    .line 393
    :cond_c
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v4

    .line 397
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    .line 398
    .line 399
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    if-nez v4, :cond_d

    .line 404
    .line 405
    goto :goto_6

    .line 406
    :cond_d
    move-object v7, v4

    .line 407
    :goto_6
    invoke-virtual {v14, v12, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    goto :goto_8

    .line 411
    :cond_e
    :goto_7
    invoke-virtual {v14, v12, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    :cond_f
    :goto_8
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary()Ljava/lang/Boolean;

    .line 415
    .line 416
    .line 417
    move-result-object v4

    .line 418
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    move-result v4

    .line 422
    if-eqz v4, :cond_10

    .line 423
    .line 424
    :goto_9
    move-object v15, v6

    .line 425
    goto :goto_a

    .line 426
    :cond_10
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v6

    .line 430
    goto :goto_9

    .line 431
    :goto_a
    iget-object v8, v0, LGa/d;->W:Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 432
    .line 433
    const/4 v12, 0x0

    .line 434
    move-object/from16 v9, v16

    .line 435
    .line 436
    invoke-static/range {v8 .. v15}, Lcom/apple/android/music/metrics/b;->I(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    :cond_11
    instance-of v4, v2, Landroidx/appcompat/widget/SearchView;

    .line 440
    .line 441
    if-eqz v4, :cond_12

    .line 442
    .line 443
    new-instance v7, Landroid/os/Bundle;

    .line 444
    .line 445
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 446
    .line 447
    .line 448
    const-string v0, "key_show_keyboard_automatically"

    .line 449
    .line 450
    const/4 v1, 0x1

    .line 451
    invoke-virtual {v7, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 452
    .line 453
    .line 454
    invoke-static {v2, v7}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->e(Landroid/view/View;Landroid/os/Bundle;)V

    .line 455
    .line 456
    .line 457
    invoke-static {v2}, LO4/Q;->a(Landroid/view/View;)LO4/w;

    .line 458
    .line 459
    .line 460
    move-result-object v5

    .line 461
    const/4 v8, 0x0

    .line 462
    const/4 v9, 0x0

    .line 463
    const v6, 0x7f0a0666

    .line 464
    .line 465
    .line 466
    const/16 v10, 0xc

    .line 467
    .line 468
    invoke-static/range {v5 .. v10}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 469
    .line 470
    .line 471
    return-void

    .line 472
    :cond_12
    instance-of v4, v1, Lcom/apple/android/music/mediaapi/models/EditorialItem;

    .line 473
    .line 474
    if-eqz v4, :cond_13

    .line 475
    .line 476
    invoke-virtual/range {p0 .. p1}, LGa/e;->x0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 477
    .line 478
    .line 479
    return-void

    .line 480
    :cond_13
    new-instance v4, LGa/f$a;

    .line 481
    .line 482
    invoke-direct {v4}, LGa/f$a;-><init>()V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary()Ljava/lang/Boolean;

    .line 486
    .line 487
    .line 488
    move-result-object v5

    .line 489
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 490
    .line 491
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 492
    .line 493
    .line 494
    move-result v5

    .line 495
    iput-boolean v5, v4, LGa/f$a;->a:Z

    .line 496
    .line 497
    new-instance v4, LGa/f;

    .line 498
    .line 499
    invoke-direct {v4, v5}, LGa/f;-><init>(Z)V

    .line 500
    .line 501
    .line 502
    const/4 v5, 0x0

    .line 503
    invoke-virtual {v1, v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 504
    .line 505
    .line 506
    move-result-object v1

    .line 507
    invoke-virtual {v0, v1, v2, v3, v4}, LGa/e;->y0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILGa/f;)V

    .line 508
    .line 509
    .line 510
    return-void

    .line 511
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_1
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    :pswitch_data_1
    .packed-switch 0x8
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    :pswitch_data_2
    .packed-switch 0xe
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method

.method public final p0()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 0

    .line 1
    const-string p4, "item"

    .line 2
    .line 3
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p4, "view"

    .line 7
    .line 8
    invoke-static {p2, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p4, 0x0

    .line 12
    invoke-virtual {p1, p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p3, p2, p1}, Lcom/apple/android/music/common/r;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public final u(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;I)V
    .locals 0

    .line 1
    return-void
.end method
