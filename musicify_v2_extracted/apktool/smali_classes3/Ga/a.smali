.class public final LGa/a;
.super LGa/e;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/S0;


# static fields
.field public static final synthetic a0:I


# instance fields
.field public final W:Z

.field public final X:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

.field public Y:Ljava/lang/String;

.field public Z:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(ZLcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p1}, LGa/e;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Z)V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LGa/a;->W:Z

    .line 5
    .line 6
    iput-object p2, p0, LGa/a;->X:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 7
    .line 8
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
    .locals 17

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
    sget-object v4, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->navigate:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :goto_1
    iget-boolean v4, v0, LGa/a;->W:Z

    .line 83
    .line 84
    if-eqz v9, :cond_e

    .line 85
    .line 86
    sget-object v10, Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;->ContentListItem:Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    new-instance v13, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    .line 97
    new-instance v5, Ljava/util/HashMap;

    .line 98
    .line 99
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    const-string v12, "id"

    .line 107
    .line 108
    invoke-virtual {v5, v12, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    const-string v8, "searchResultItem"

    .line 112
    .line 113
    const-string v14, "locationType"

    .line 114
    .line 115
    invoke-virtual {v5, v14, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    const-string v15, "locationPosition"

    .line 123
    .line 124
    invoke-virtual {v5, v15, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    const-string v8, "libraryItem"

    .line 128
    .line 129
    const-string v7, "kind"

    .line 130
    .line 131
    const-string v6, "name"

    .line 132
    .line 133
    if-eqz v4, :cond_2

    .line 134
    .line 135
    invoke-virtual {v5, v12, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v5, v6, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v5, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    const-string v6, "description"

    .line 145
    .line 146
    invoke-virtual {v5, v6, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-object/from16 v16, v9

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_2
    move-object/from16 v16, v9

    .line 153
    .line 154
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v9

    .line 158
    invoke-virtual {v5, v6, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    sget-object v6, LN8/c;->Companion:LN8/c$c;

    .line 162
    .line 163
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 164
    .line 165
    .line 166
    move-result v9

    .line 167
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    .line 169
    .line 170
    invoke-static {v9}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    invoke-virtual {v5, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    :goto_2
    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    new-instance v5, Ljava/util/HashMap;

    .line 181
    .line 182
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 183
    .line 184
    .line 185
    iget-object v6, v0, LGa/a;->Y:Ljava/lang/String;

    .line 186
    .line 187
    if-eqz v6, :cond_3

    .line 188
    .line 189
    invoke-virtual {v5, v12, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    :cond_3
    const-string v6, "filter"

    .line 193
    .line 194
    invoke-virtual {v5, v14, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    iget-object v6, v0, LGa/a;->Z:Ljava/lang/Integer;

    .line 198
    .line 199
    if-eqz v6, :cond_4

    .line 200
    .line 201
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 202
    .line 203
    .line 204
    move-result v6

    .line 205
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    invoke-virtual {v5, v15, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    :cond_4
    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    new-instance v14, Ljava/util/HashMap;

    .line 216
    .line 217
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 218
    .line 219
    .line 220
    const-string v5, "playType"

    .line 221
    .line 222
    const-string v6, "artistName"

    .line 223
    .line 224
    const-string v9, "lyricSnippet"

    .line 225
    .line 226
    if-eqz v4, :cond_5

    .line 227
    .line 228
    invoke-virtual {v14, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v14, v6, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v14, v9, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    sget-object v6, LN8/c;->Companion:LN8/c$c;

    .line 238
    .line 239
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 240
    .line 241
    .line 242
    invoke-static {v1}, LN8/c$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 243
    .line 244
    .line 245
    move-result v6

    .line 246
    if-eqz v6, :cond_d

    .line 247
    .line 248
    invoke-virtual {v14, v5, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    goto/16 :goto_6

    .line 252
    .line 253
    :cond_5
    sget-object v8, LN8/c;->Companion:LN8/c$c;

    .line 254
    .line 255
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 256
    .line 257
    .line 258
    move-result v12

    .line 259
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    invoke-static {v12}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v8

    .line 266
    invoke-virtual {v14, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    invoke-static {v1}, LN8/c$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 270
    .line 271
    .line 272
    move-result v7

    .line 273
    if-eqz v7, :cond_6

    .line 274
    .line 275
    const-string v7, "trackSelection"

    .line 276
    .line 277
    invoke-virtual {v14, v5, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    :cond_6
    invoke-static {v1}, LN8/c$c;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v5

    .line 284
    const-string v7, ""

    .line 285
    .line 286
    if-nez v5, :cond_7

    .line 287
    .line 288
    move-object v5, v7

    .line 289
    :cond_7
    invoke-virtual {v14, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 293
    .line 294
    .line 295
    move-result-object v5

    .line 296
    if-eqz v5, :cond_8

    .line 297
    .line 298
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getSnippets()Ljava/util/List;

    .line 299
    .line 300
    .line 301
    move-result-object v5

    .line 302
    goto :goto_3

    .line 303
    :cond_8
    const/4 v5, 0x0

    .line 304
    :goto_3
    move-object v6, v5

    .line 305
    check-cast v6, Ljava/util/Collection;

    .line 306
    .line 307
    if-eqz v6, :cond_c

    .line 308
    .line 309
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 310
    .line 311
    .line 312
    move-result v6

    .line 313
    if-eqz v6, :cond_9

    .line 314
    .line 315
    goto :goto_5

    .line 316
    :cond_9
    const/4 v6, 0x0

    .line 317
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v8

    .line 321
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    .line 322
    .line 323
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v8

    .line 327
    if-eqz v8, :cond_c

    .line 328
    .line 329
    invoke-static {v8}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 330
    .line 331
    .line 332
    move-result v8

    .line 333
    if-eqz v8, :cond_a

    .line 334
    .line 335
    goto :goto_5

    .line 336
    :cond_a
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v5

    .line 340
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    .line 341
    .line 342
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    if-nez v5, :cond_b

    .line 347
    .line 348
    goto :goto_4

    .line 349
    :cond_b
    move-object v7, v5

    .line 350
    :goto_4
    invoke-virtual {v14, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    goto :goto_6

    .line 354
    :cond_c
    :goto_5
    invoke-virtual {v14, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    :cond_d
    :goto_6
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v15

    .line 361
    iget-object v8, v0, LGa/a;->X:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 362
    .line 363
    const/4 v12, 0x0

    .line 364
    move-object/from16 v9, v16

    .line 365
    .line 366
    invoke-static/range {v8 .. v15}, Lcom/apple/android/music/metrics/b;->I(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    :cond_e
    instance-of v5, v2, Landroidx/appcompat/widget/SearchView;

    .line 370
    .line 371
    if-eqz v5, :cond_f

    .line 372
    .line 373
    new-instance v8, Landroid/os/Bundle;

    .line 374
    .line 375
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 376
    .line 377
    .line 378
    const-string v0, "key_show_keyboard_automatically"

    .line 379
    .line 380
    const/4 v1, 0x1

    .line 381
    invoke-virtual {v8, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 382
    .line 383
    .line 384
    invoke-static {v2, v8}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->e(Landroid/view/View;Landroid/os/Bundle;)V

    .line 385
    .line 386
    .line 387
    invoke-static {v2}, LO4/Q;->a(Landroid/view/View;)LO4/w;

    .line 388
    .line 389
    .line 390
    move-result-object v6

    .line 391
    const/4 v9, 0x0

    .line 392
    const/4 v10, 0x0

    .line 393
    const v7, 0x7f0a0666

    .line 394
    .line 395
    .line 396
    const/16 v11, 0xc

    .line 397
    .line 398
    invoke-static/range {v6 .. v11}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 399
    .line 400
    .line 401
    return-void

    .line 402
    :cond_f
    instance-of v5, v1, Lcom/apple/android/music/mediaapi/models/EditorialItem;

    .line 403
    .line 404
    if-eqz v5, :cond_10

    .line 405
    .line 406
    invoke-virtual/range {p0 .. p1}, LGa/e;->x0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 407
    .line 408
    .line 409
    return-void

    .line 410
    :cond_10
    new-instance v5, LGa/f$a;

    .line 411
    .line 412
    invoke-direct {v5}, LGa/f$a;-><init>()V

    .line 413
    .line 414
    .line 415
    iput-boolean v4, v5, LGa/f$a;->a:Z

    .line 416
    .line 417
    new-instance v5, LGa/f;

    .line 418
    .line 419
    invoke-direct {v5, v4}, LGa/f;-><init>(Z)V

    .line 420
    .line 421
    .line 422
    const/4 v4, 0x0

    .line 423
    invoke-virtual {v1, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    invoke-virtual {v0, v1, v2, v3, v5}, LGa/e;->y0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILGa/f;)V

    .line 428
    .line 429
    .line 430
    return-void

    .line 431
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_1
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    :pswitch_data_1
    .packed-switch 0x8
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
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
