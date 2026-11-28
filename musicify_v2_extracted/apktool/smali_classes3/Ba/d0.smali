.class public final synthetic LBa/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lz0/t0;)V
    .locals 1

    .line 1
    const/4 v0, 0x5

    iput v0, p0, LBa/d0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBa/d0;->c:Ljava/lang/Object;

    iput-object p2, p0, LBa/d0;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p2, p0, LBa/d0;->a:I

    iput-object p1, p0, LBa/d0;->b:Ljava/lang/Object;

    iput-object p3, p0, LBa/d0;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x3

    .line 2
    iget-object v1, p0, LBa/d0;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LBa/d0;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LBa/d0;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, LT0/G;

    .line 12
    .line 13
    new-instance p0, Lx0/I;

    .line 14
    .line 15
    check-cast v2, Lw0/i6;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {p0, p1, v2, v3}, Lx0/I;-><init>(LT0/G;Lw0/i6;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    check-cast v1, LNj/G;

    .line 22
    .line 23
    invoke-static {v1, v3, v3, p0, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-eqz p0, :cond_0

    .line 36
    .line 37
    check-cast v2, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;->invoke()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    .line 45
    check-cast v1, Lz0/t0;

    .line 46
    .line 47
    invoke-interface {v1, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_1
    check-cast v2, LPe/a;

    .line 54
    .line 55
    check-cast p1, Landroid/location/Location;

    .line 56
    .line 57
    check-cast v1, Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 58
    .line 59
    invoke-static {v1, v2, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->a(Lcom/apple/android/music/concerts/ConcertHubViewModel;LPe/a;Landroid/location/Location;)Lkotlin/Unit;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :pswitch_2
    check-cast p1, LU/E;

    .line 65
    .line 66
    const-string p0, "$this$LazyColumnBottomSheet"

    .line 67
    .line 68
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    check-cast v1, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 72
    .line 73
    invoke-virtual {v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getBottomSheetMenuId()I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    invoke-virtual {v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getLanguageTracks()Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSubtitleTracks()Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const v4, -0x6402ccfe

    .line 86
    .line 87
    .line 88
    const/4 v5, 0x1

    .line 89
    const/4 v6, 0x4

    .line 90
    check-cast v2, Loi/p;

    .line 91
    .line 92
    sparse-switch p0, :sswitch_data_0

    .line 93
    .line 94
    .line 95
    goto/16 :goto_1

    .line 96
    .line 97
    :sswitch_0
    const-string p0, "onItemSelected"

    .line 98
    .line 99
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    sget-object p0, Lcom/apple/android/music/player2/p;->Companion:Lcom/apple/android/music/player2/p$a;

    .line 103
    .line 104
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 105
    .line 106
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    sget-object p0, Lcom/apple/android/music/player2/p;->ON:Lcom/apple/android/music/player2/p;

    .line 114
    .line 115
    sget-object v1, Lcom/apple/android/music/player2/p;->OFF:Lcom/apple/android/music/player2/p;

    .line 116
    .line 117
    sget-object v3, Lcom/apple/android/music/player2/p;->LANGUAGE:Lcom/apple/android/music/player2/p;

    .line 118
    .line 119
    filled-new-array {p0, v1, v3}, [Lcom/apple/android/music/player2/p;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-static {p0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    new-instance v1, Landroid/content/Intent;

    .line 128
    .line 129
    const-string v3, "android.settings.CAPTIONING_SETTINGS"

    .line 130
    .line 131
    invoke-direct {v1, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {v1, v0}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    if-eqz v0, :cond_1

    .line 143
    .line 144
    sget-object v0, Lcom/apple/android/music/player2/p;->STYLE:Lcom/apple/android/music/player2/p;

    .line 145
    .line 146
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    :cond_1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    new-instance v1, LGj/l;

    .line 154
    .line 155
    const/16 v3, 0x8

    .line 156
    .line 157
    invoke-direct {v1, p0, v3}, LGj/l;-><init>(Ljava/lang/Object;I)V

    .line 158
    .line 159
    .line 160
    new-instance v3, Lcom/apple/android/music/player2/r;

    .line 161
    .line 162
    invoke-direct {v3, p0, v2}, Lcom/apple/android/music/player2/r;-><init>(Ljava/util/ArrayList;Loi/p;)V

    .line 163
    .line 164
    .line 165
    new-instance p0, LH0/h;

    .line 166
    .line 167
    const v2, -0xf75920a

    .line 168
    .line 169
    .line 170
    invoke-direct {p0, v2, v3, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 171
    .line 172
    .line 173
    invoke-static {p1, v0, v1, p0, v6}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 174
    .line 175
    .line 176
    goto :goto_1

    .line 177
    :sswitch_1
    if-eqz v1, :cond_2

    .line 178
    .line 179
    sget-object p0, Lcom/apple/android/music/player2/m;->SUBTITLES:Lcom/apple/android/music/player2/m;

    .line 180
    .line 181
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    new-instance v7, LK/F;

    .line 186
    .line 187
    invoke-direct {v7, v1, v0}, LK/F;-><init>(Ljava/lang/Object;I)V

    .line 188
    .line 189
    .line 190
    new-instance v0, Lcom/apple/android/music/player2/y;

    .line 191
    .line 192
    invoke-direct {v0, v1, v2, p0}, Lcom/apple/android/music/player2/y;-><init>(Ljava/util/List;Loi/p;Lcom/apple/android/music/player2/m;)V

    .line 193
    .line 194
    .line 195
    new-instance p0, LH0/h;

    .line 196
    .line 197
    invoke-direct {p0, v4, v0, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 198
    .line 199
    .line 200
    invoke-static {p1, v3, v7, p0, v6}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 201
    .line 202
    .line 203
    goto :goto_1

    .line 204
    :sswitch_2
    sget-object p0, Lcom/apple/android/music/player2/m;->LANGUAGES:Lcom/apple/android/music/player2/m;

    .line 205
    .line 206
    sget-object v1, Lcom/apple/android/music/player2/m;->SUBTITLES:Lcom/apple/android/music/player2/m;

    .line 207
    .line 208
    filled-new-array {p0, v1}, [Lcom/apple/android/music/player2/m;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    new-instance v1, LCk/W;

    .line 213
    .line 214
    invoke-direct {v1, p0, v0}, LCk/W;-><init>(Ljava/lang/Object;I)V

    .line 215
    .line 216
    .line 217
    new-instance v0, Lcom/apple/android/music/player2/w;

    .line 218
    .line 219
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/player2/w;-><init>([Lcom/apple/android/music/player2/m;Loi/p;)V

    .line 220
    .line 221
    .line 222
    new-instance p0, LH0/h;

    .line 223
    .line 224
    const v2, 0x37ab550b

    .line 225
    .line 226
    .line 227
    invoke-direct {p0, v2, v0, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 228
    .line 229
    .line 230
    const/4 v0, 0x2

    .line 231
    invoke-static {p1, v0, v1, p0, v6}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 232
    .line 233
    .line 234
    goto :goto_1

    .line 235
    :sswitch_3
    if-eqz v3, :cond_2

    .line 236
    .line 237
    sget-object p0, Lcom/apple/android/music/player2/m;->LANGUAGES:Lcom/apple/android/music/player2/m;

    .line 238
    .line 239
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    new-instance v7, LK/F;

    .line 244
    .line 245
    invoke-direct {v7, v3, v0}, LK/F;-><init>(Ljava/lang/Object;I)V

    .line 246
    .line 247
    .line 248
    new-instance v0, Lcom/apple/android/music/player2/y;

    .line 249
    .line 250
    invoke-direct {v0, v3, v2, p0}, Lcom/apple/android/music/player2/y;-><init>(Ljava/util/List;Loi/p;Lcom/apple/android/music/player2/m;)V

    .line 251
    .line 252
    .line 253
    new-instance p0, LH0/h;

    .line 254
    .line 255
    invoke-direct {p0, v4, v0, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 256
    .line 257
    .line 258
    invoke-static {p1, v1, v7, p0, v6}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 259
    .line 260
    .line 261
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 262
    .line 263
    return-object p0

    .line 264
    :pswitch_3
    check-cast p1, Landroidx/lifecycle/C;

    .line 265
    .line 266
    sget-object p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 267
    .line 268
    if-eqz p1, :cond_3

    .line 269
    .line 270
    check-cast v1, Landroidx/fragment/app/o;

    .line 271
    .line 272
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    if-eqz p0, :cond_3

    .line 277
    .line 278
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 279
    .line 280
    check-cast v2, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 281
    .line 282
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-direct {p1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    const v0, 0x7f0a0823

    .line 290
    .line 291
    .line 292
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 296
    .line 297
    return-object p0

    .line 298
    :pswitch_4
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 299
    .line 300
    const-string p0, "it"

    .line 301
    .line 302
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    new-instance p0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 306
    .line 307
    check-cast v1, Ljava/lang/Exception;

    .line 308
    .line 309
    const/16 v0, 0xc

    .line 310
    .line 311
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 312
    .line 313
    .line 314
    check-cast v2, LY9/f;

    .line 315
    .line 316
    invoke-interface {p1, v2, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V

    .line 317
    .line 318
    .line 319
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 320
    .line 321
    return-object p0

    .line 322
    :pswitch_5
    check-cast p1, Lz0/S;

    .line 323
    .line 324
    const-string p0, "$this$DisposableEffect"

    .line 325
    .line 326
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    check-cast v1, Lz0/t0;

    .line 330
    .line 331
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object p0

    .line 335
    check-cast p0, Loi/l;

    .line 336
    .line 337
    check-cast v2, Lz0/t0;

    .line 338
    .line 339
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    check-cast p1, Ljava/lang/Boolean;

    .line 344
    .line 345
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 346
    .line 347
    .line 348
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    new-instance p0, LBa/j0$b;

    .line 352
    .line 353
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 354
    .line 355
    .line 356
    return-object p0

    .line 357
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    :sswitch_data_0
    .sparse-switch
        0x7f0a08c0 -> :sswitch_3
        0x7f0a08c2 -> :sswitch_2
        0x7f0a08c8 -> :sswitch_1
        0x7f0a08c9 -> :sswitch_0
    .end sparse-switch
.end method
