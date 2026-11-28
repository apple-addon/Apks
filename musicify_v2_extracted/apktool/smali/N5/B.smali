.class public final synthetic LN5/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LN5/B;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LN5/B;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LN5/B;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LN5/B;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lz0/q0;

    .line 11
    .line 12
    invoke-interface {v2}, Lz0/W;->a()F

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_0
    check-cast v2, LU/L;

    .line 22
    .line 23
    invoke-virtual {v2}, LU/L;->j()LU/w;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p0}, LU/w;->k()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :pswitch_1
    sget-object p0, Lq0/q0;->a:Lz0/T;

    .line 37
    .line 38
    check-cast v2, Lq0/I;

    .line 39
    .line 40
    invoke-static {v2, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lq0/p0;

    .line 45
    .line 46
    if-nez p0, :cond_1

    .line 47
    .line 48
    iget-object p0, v2, Lq0/I;->W:Lv0/a;

    .line 49
    .line 50
    if-eqz p0, :cond_0

    .line 51
    .line 52
    invoke-virtual {v2, p0}, Lo1/m;->s2(Lo1/j;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    iput-object v1, v2, Lq0/I;->W:Lv0/a;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-object p0, v2, Lq0/I;->W:Lv0/a;

    .line 59
    .line 60
    if-nez p0, :cond_2

    .line 61
    .line 62
    new-instance v7, Lq0/H;

    .line 63
    .line 64
    invoke-direct {v7, v2}, Lq0/H;-><init>(Lq0/I;)V

    .line 65
    .line 66
    .line 67
    new-instance v8, LSa/t;

    .line 68
    .line 69
    const/4 p0, 0x7

    .line 70
    invoke-direct {v8, v2, p0}, LSa/t;-><init>(Ljava/lang/Object;I)V

    .line 71
    .line 72
    .line 73
    sget-object p0, Lv0/g;->a:LI/R0;

    .line 74
    .line 75
    new-instance v3, Lv0/a;

    .line 76
    .line 77
    iget-object v4, v2, Lq0/I;->Q:LQ/k;

    .line 78
    .line 79
    iget-boolean v5, v2, Lq0/I;->T:Z

    .line 80
    .line 81
    iget v6, v2, Lq0/I;->U:F

    .line 82
    .line 83
    invoke-direct/range {v3 .. v8}, Lv0/h;-><init>(LQ/k;ZFLV0/C;Loi/a;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v3}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 87
    .line 88
    .line 89
    iput-object v3, v2, Lq0/I;->W:Lv0/a;

    .line 90
    .line 91
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0

    .line 94
    :pswitch_2
    sget p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment;->b:I

    .line 95
    .line 96
    check-cast v2, Lcom/apple/android/music/profiles2/ArtistInfoFragment;

    .line 97
    .line 98
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isAdded()Z

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    if-eqz p0, :cond_3

    .line 103
    .line 104
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 109
    .line 110
    .line 111
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :pswitch_3
    sget p0, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 115
    .line 116
    check-cast v2, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 117
    .line 118
    invoke-virtual {v2}, Lcom/apple/android/music/profiles2/ArtistFragment;->reload()V

    .line 119
    .line 120
    .line 121
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    return-object p0

    .line 124
    :pswitch_4
    check-cast v2, Ll0/B;

    .line 125
    .line 126
    invoke-virtual {v2}, Ll0/B;->a()Landroid/view/inputmethod/CursorAnchorInfo;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :pswitch_5
    check-cast v2, Li0/h;

    .line 132
    .line 133
    invoke-interface {v2}, Li0/h;->Y()Le0/c;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    return-object p0

    .line 138
    :pswitch_6
    check-cast v2, Loi/a;

    .line 139
    .line 140
    invoke-static {v2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->a(Loi/a;)Lkotlin/Unit;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    return-object p0

    .line 145
    :pswitch_7
    check-cast v2, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 146
    .line 147
    invoke-static {v2}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->i(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    return-object p0

    .line 152
    :pswitch_8
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;

    .line 153
    .line 154
    invoke-virtual {v2}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->deleteProfile()V

    .line 159
    .line 160
    .line 161
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 162
    .line 163
    return-object p0

    .line 164
    :pswitch_9
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 165
    .line 166
    check-cast v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 167
    .line 168
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    const/16 v3, 0x3c

    .line 173
    .line 174
    if-eqz p0, :cond_4

    .line 175
    .line 176
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    const/16 v5, 0xd

    .line 181
    .line 182
    invoke-virtual {v4, v5, v3}, Ljava/util/Calendar;->add(II)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v4}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 186
    .line 187
    .line 188
    move-result-wide v4

    .line 189
    iget v6, v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->k0:I

    .line 190
    .line 191
    add-int/2addr v6, v0

    .line 192
    iput v6, v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->k0:I

    .line 193
    .line 194
    sget-object v0, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->Browse:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 195
    .line 196
    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->getLocation()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    const-string v2, "{\"payloadType\":\"mercury:inapp\",\"payloadVersion\":1,\"payload\":{\"serialNumber\":\""

    .line 201
    .line 202
    const-string v7, "\",\"bundleId\":\"com.apple.Music\",\"commandType\":\"ADD\",\"bannerId\":\""

    .line 203
    .line 204
    const-string v8, "\",\"bannerSetId\":\"8952\",\"bannerTarget\":\""

    .line 205
    .line 206
    invoke-static {v2, v6, v7, v6, v8}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    const-string v0, "\",\"payload\":{\"type\":\"PRIORITY\",\"notBefore\":\"0\",\"notAfter\":\""

    .line 214
    .line 215
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    const-string v0, "\",\"maxUsage\":2,\"priority\":2,\"template\":{\"parameters\":[{\"name\":\"compactText\",\"value\":\"radio 5262020 Co\"},{\"name\":\"text\",\"value\":\"Browse Banner "

    .line 222
    .line 223
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    const-string v0, "\"},{\"name\":\"actionType\",\"value\":\"FINANCE\"},{\"name\":\"actionUrl\",\"value\":\"https://finance-app.itunes.apple.com/subscribe?itsct=test-reshmy&itscg=50200\"},{\"name\":\"style\",\"value\":\"DEFAULT\"},{\"name\":\"type\",\"value\":\"BANNER\"}]}}}}"

    .line 230
    .line 231
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    invoke-static {v0}, Lcom/apple/android/music/utils/B0;->o(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappPayloadAps;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    if-eqz v0, :cond_4

    .line 243
    .line 244
    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/InappPayloadAps;->getPayload()Lcom/apple/android/music/model/notifications/InappPayload;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    goto :goto_1

    .line 249
    :cond_4
    move-object v0, v1

    .line 250
    :goto_1
    if-eqz p0, :cond_5

    .line 251
    .line 252
    if-eqz v0, :cond_5

    .line 253
    .line 254
    invoke-static {p0}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/model/notifications/NotificationsDB;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    invoke-interface {v2, v0}, Lcom/apple/android/music/model/notifications/NotificationsDB;->handleInappNotification(Lcom/apple/android/music/model/notifications/InappPayload;)V

    .line 259
    .line 260
    .line 261
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    const/4 v2, 0x2

    .line 266
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    sget-object v3, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->Browse:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 271
    .line 272
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    filled-new-array {v0, v2, v3}, [Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    const-string v2, "Return to {2} tab to see the banner. Banner will expire {0} seconds from now, OR after being viewed {1} times."

    .line 281
    .line 282
    invoke-static {v2, v0}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    new-instance v2, Landroid/app/AlertDialog$Builder;

    .line 287
    .line 288
    invoke-direct {v2, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v2, v0}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    const v0, 0x7f1407a7

    .line 296
    .line 297
    .line 298
    invoke-virtual {p0, v0, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 303
    .line 304
    .line 305
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 306
    .line 307
    return-object p0

    .line 308
    :pswitch_a
    check-cast v2, Lcom/apple/android/music/common/I;

    .line 309
    .line 310
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireParentFragment()Landroidx/fragment/app/o;

    .line 311
    .line 312
    .line 313
    move-result-object p0

    .line 314
    const-string v0, "requireParentFragment(...)"

    .line 315
    .line 316
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    return-object p0

    .line 320
    :pswitch_b
    check-cast v2, Landroidx/room/j;

    .line 321
    .line 322
    iget-object p0, v2, Landroidx/room/j;->a:Landroidx/room/w;

    .line 323
    .line 324
    invoke-virtual {p0}, Landroidx/room/w;->inCompatibilityMode$room_runtime_release()Z

    .line 325
    .line 326
    .line 327
    move-result p0

    .line 328
    if-eqz p0, :cond_7

    .line 329
    .line 330
    iget-object p0, v2, Landroidx/room/j;->a:Landroidx/room/w;

    .line 331
    .line 332
    invoke-virtual {p0}, Landroidx/room/w;->isOpenInternal()Z

    .line 333
    .line 334
    .line 335
    move-result p0

    .line 336
    if-eqz p0, :cond_6

    .line 337
    .line 338
    goto :goto_2

    .line 339
    :cond_6
    const/4 v0, 0x0

    .line 340
    :cond_7
    :goto_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 341
    .line 342
    .line 343
    move-result-object p0

    .line 344
    return-object p0

    .line 345
    :pswitch_c
    check-cast v2, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 346
    .line 347
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->u(Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;

    .line 348
    .line 349
    .line 350
    move-result-object p0

    .line 351
    return-object p0

    .line 352
    :pswitch_d
    check-cast v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 353
    .line 354
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->h(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;

    .line 355
    .line 356
    .line 357
    move-result-object p0

    .line 358
    return-object p0

    .line 359
    :pswitch_e
    sget p0, Lcom/apple/android/music/newtab/NewTabFragment;->c:I

    .line 360
    .line 361
    check-cast v2, Lcom/apple/android/music/newtab/NewTabFragment;

    .line 362
    .line 363
    invoke-virtual {v2}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 364
    .line 365
    .line 366
    move-result-object p0

    .line 367
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabViewModel;->reload()V

    .line 368
    .line 369
    .line 370
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 371
    .line 372
    return-object p0

    .line 373
    :pswitch_f
    check-cast v2, LN5/C;

    .line 374
    .line 375
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 376
    .line 377
    .line 378
    invoke-static {v2}, Landroidx/work/impl/utils/d;->a(LN5/C;)V

    .line 379
    .line 380
    .line 381
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 382
    .line 383
    return-object p0

    .line 384
    nop

    .line 385
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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
