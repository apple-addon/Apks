.class public final synthetic LL0/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LL0/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LL0/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LL0/g;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LL0/g;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, LU/E;

    .line 10
    .line 11
    const-string p0, "$this$LazyColumn"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v1, Lcom/apple/android/music/widget/charts/a;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/widget/charts/a;->g1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getChartSections()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Ljava/lang/Iterable;

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const/4 v2, 0x0

    .line 33
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    add-int/lit8 v4, v2, 0x1

    .line 44
    .line 45
    if-ltz v2, :cond_1

    .line 46
    .line 47
    check-cast v3, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;

    .line 48
    .line 49
    if-lez v2, :cond_0

    .line 50
    .line 51
    const-string v5, "spacer_"

    .line 52
    .line 53
    invoke-static {v2, v5}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    sget-object v6, Lnc/n;->a:LH0/h;

    .line 58
    .line 59
    const/4 v7, 0x2

    .line 60
    invoke-static {p1, v5, v6, v7}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 61
    .line 62
    .line 63
    :cond_0
    const-string v5, "header_"

    .line 64
    .line 65
    invoke-static {v2, v5}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    new-instance v6, Lcom/apple/android/music/widget/charts/a$b;

    .line 70
    .line 71
    invoke-direct {v6, v3, v1}, Lcom/apple/android/music/widget/charts/a$b;-><init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;Lcom/apple/android/music/widget/charts/a;)V

    .line 72
    .line 73
    .line 74
    new-instance v7, LH0/h;

    .line 75
    .line 76
    const v8, -0x3d4e68e9

    .line 77
    .line 78
    .line 79
    invoke-direct {v7, v8, v6, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p1, v5, v7}, LU/E;->e(Ljava/lang/String;LH0/h;)V

    .line 83
    .line 84
    .line 85
    iget-object v5, v3, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;->c:Ljava/util/ArrayList;

    .line 86
    .line 87
    new-instance v6, Lcom/apple/mediaservices/amsuikit/pageview/controls/j;

    .line 88
    .line 89
    invoke-direct {v6, v2, v0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/j;-><init>(II)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    new-instance v7, Lcom/apple/android/music/widget/charts/a$d;

    .line 97
    .line 98
    invoke-direct {v7, v6, v5}, Lcom/apple/android/music/widget/charts/a$d;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/controls/j;Ljava/util/ArrayList;)V

    .line 99
    .line 100
    .line 101
    new-instance v6, Lcom/apple/android/music/widget/charts/a$e;

    .line 102
    .line 103
    invoke-direct {v6, v5}, Lcom/apple/android/music/widget/charts/a$e;-><init>(Ljava/util/ArrayList;)V

    .line 104
    .line 105
    .line 106
    new-instance v8, Lcom/apple/android/music/widget/charts/a$f;

    .line 107
    .line 108
    invoke-direct {v8, v5, v3, v1}, Lcom/apple/android/music/widget/charts/a$f;-><init>(Ljava/util/ArrayList;Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;Lcom/apple/android/music/widget/charts/a;)V

    .line 109
    .line 110
    .line 111
    new-instance v3, LH0/h;

    .line 112
    .line 113
    const v5, 0x799532c4

    .line 114
    .line 115
    .line 116
    invoke-direct {v3, v5, v8, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 117
    .line 118
    .line 119
    invoke-interface {p1, v2, v7, v6, v3}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 120
    .line 121
    .line 122
    move v2, v4

    .line 123
    goto :goto_0

    .line 124
    :cond_1
    invoke-static {}, Lbi/o;->z()V

    .line 125
    .line 126
    .line 127
    const/4 p0, 0x0

    .line 128
    throw p0

    .line 129
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0

    .line 132
    :pswitch_0
    check-cast v1, Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 133
    .line 134
    check-cast p1, Ljava/lang/Throwable;

    .line 135
    .line 136
    invoke-static {v1, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->h(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :pswitch_1
    check-cast p1, Ljava/lang/Integer;

    .line 142
    .line 143
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 144
    .line 145
    .line 146
    move-result p0

    .line 147
    sget v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 148
    .line 149
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/player/O;->a()Lhi/a;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    check-cast p0, Lcom/apple/android/music/player/O;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :catchall_0
    move-exception v0

    .line 161
    move-object p0, v0

    .line 162
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    :goto_1
    sget-object v0, Lcom/apple/android/music/player/O;->LYRICS:Lcom/apple/android/music/player/O;

    .line 167
    .line 168
    instance-of v2, p0, Lai/q$a;

    .line 169
    .line 170
    if-eqz v2, :cond_3

    .line 171
    .line 172
    move-object p0, v0

    .line 173
    :cond_3
    check-cast p0, Lcom/apple/android/music/player/O;

    .line 174
    .line 175
    invoke-static {p0}, Lja/i0;->k(Lcom/apple/android/music/player/O;)V

    .line 176
    .line 177
    .line 178
    check-cast v1, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 179
    .line 180
    invoke-static {v1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    const p0, 0x7f140977

    .line 185
    .line 186
    .line 187
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    new-instance v3, Lkotlin/Pair;

    .line 192
    .line 193
    const-string v0, "title"

    .line 194
    .line 195
    invoke-direct {v3, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    sget p0, Lja/i0;->j:I

    .line 199
    .line 200
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    new-instance v4, Lkotlin/Pair;

    .line 205
    .line 206
    const-string v0, "default_value"

    .line 207
    .line 208
    invoke-direct {v4, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    new-instance v5, Lkotlin/Pair;

    .line 212
    .line 213
    const-string p0, "selected_value"

    .line 214
    .line 215
    invoke-direct {v5, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    new-instance v6, Lkotlin/Pair;

    .line 219
    .line 220
    const-string p0, "preference_key"

    .line 221
    .line 222
    const-string p1, "key_player_lyrics_larger_text_option_int"

    .line 223
    .line 224
    invoke-direct {v6, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getLyricsOptions()[LSa/Q;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    new-instance v7, Lkotlin/Pair;

    .line 236
    .line 237
    const-string p1, "entries"

    .line 238
    .line 239
    invoke-direct {v7, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    const p0, 0x7f140978

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    new-instance v8, Lkotlin/Pair;

    .line 250
    .line 251
    const-string p1, "preference_description"

    .line 252
    .line 253
    invoke-direct {v8, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    filled-new-array/range {v3 .. v8}, [Lkotlin/Pair;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    iget-object v5, v1, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->d:LO4/L;

    .line 265
    .line 266
    const/4 v6, 0x0

    .line 267
    const v3, 0x7f0a09bd

    .line 268
    .line 269
    .line 270
    const/16 v7, 0x8

    .line 271
    .line 272
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 273
    .line 274
    .line 275
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 276
    .line 277
    return-object p0

    .line 278
    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    .line 279
    .line 280
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 281
    .line 282
    .line 283
    move-result p0

    .line 284
    if-eqz p0, :cond_4

    .line 285
    .line 286
    check-cast v1, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 287
    .line 288
    invoke-virtual {v1}, Landroidx/fragment/app/DialogFragment;->dismiss()V

    .line 289
    .line 290
    .line 291
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 292
    .line 293
    return-object p0

    .line 294
    :pswitch_3
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 295
    .line 296
    check-cast p1, Ljava/lang/Throwable;

    .line 297
    .line 298
    invoke-static {v1, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->a(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/n;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    return-object p0

    .line 303
    :pswitch_4
    check-cast v1, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 304
    .line 305
    check-cast p1, Ljava/lang/Integer;

    .line 306
    .line 307
    invoke-static {v1, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->a(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/Integer;)Lkotlin/Unit;

    .line 308
    .line 309
    .line 310
    move-result-object p0

    .line 311
    return-object p0

    .line 312
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 313
    .line 314
    sget p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->c:I

    .line 315
    .line 316
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;

    .line 317
    .line 318
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 319
    .line 320
    .line 321
    if-nez p1, :cond_5

    .line 322
    .line 323
    goto :goto_2

    .line 324
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 325
    .line 326
    .line 327
    move-result p0

    .line 328
    if-ne p0, v0, :cond_6

    .line 329
    .line 330
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 331
    .line 332
    .line 333
    goto :goto_3

    .line 334
    :cond_6
    :goto_2
    if-nez p1, :cond_7

    .line 335
    .line 336
    goto :goto_3

    .line 337
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 338
    .line 339
    .line 340
    move-result p0

    .line 341
    const/16 p1, 0x8

    .line 342
    .line 343
    if-ne p0, p1, :cond_8

    .line 344
    .line 345
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->r1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 346
    .line 347
    .line 348
    move-result-object p0

    .line 349
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollaboratorsListReadOnly()V

    .line 350
    .line 351
    .line 352
    :cond_8
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 353
    .line 354
    return-object p0

    .line 355
    :pswitch_6
    check-cast p1, Lz1/Q;

    .line 356
    .line 357
    const-string p0, "it"

    .line 358
    .line 359
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    check-cast v1, Lz0/t0;

    .line 363
    .line 364
    invoke-interface {v1, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 365
    .line 366
    .line 367
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 368
    .line 369
    return-object p0

    .line 370
    :pswitch_7
    check-cast p1, Ljava/lang/Integer;

    .line 371
    .line 372
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 373
    .line 374
    .line 375
    check-cast v1, Lcom/apple/android/music/settings2/model/b$b;

    .line 376
    .line 377
    check-cast v1, Lcom/apple/android/music/settings2/model/b$b$d;

    .line 378
    .line 379
    iget-object p0, v1, Lcom/apple/android/music/settings2/model/b$b$d;->g:Lkotlin/jvm/internal/k;

    .line 380
    .line 381
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 385
    .line 386
    return-object p0

    .line 387
    :pswitch_8
    check-cast v1, LL0/l;

    .line 388
    .line 389
    iget-object p0, v1, LL0/l;->c:LL0/n;

    .line 390
    .line 391
    if-eqz p0, :cond_9

    .line 392
    .line 393
    invoke-interface {p0, p1}, LL0/n;->a(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v0

    .line 397
    :cond_9
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 398
    .line 399
    .line 400
    move-result-object p0

    .line 401
    return-object p0

    .line 402
    nop

    .line 403
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
