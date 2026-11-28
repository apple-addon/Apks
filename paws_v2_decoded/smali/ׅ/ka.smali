.class public final synthetic Lׅ/ka;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ka;->B:I

    iput-object p1, p0, Lׅ/ka;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/ka;->X:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/gw1;Lׅ/gw1;Lׅ/rs;)V
    .locals 0

    .line 4
    const/4 p3, 0x7

    iput p3, p0, Lׅ/ka;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/ka;->A:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/ka;->X:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/k70;Landroid/view/View;Landroid/graphics/Rect;)V
    .locals 0

    .line 2
    const/16 p1, 0x8

    iput p1, p0, Lׅ/ka;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lׅ/ka;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/ka;->X:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/yq1;ILjava/lang/Runnable;)V
    .locals 0

    .line 3
    const/16 p2, 0x1c

    iput p2, p0, Lׅ/ka;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/ka;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/ka;->X:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/ka;->B:I

    .line 4
    .line 5
    const-string v2, "HuaweiMigrationActivity"

    .line 6
    .line 7
    const-string v3, "ERROR"

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x5

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x1

    .line 13
    const/4 v8, 0x0

    .line 14
    packed-switch v0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lׅ/yq1;

    .line 20
    .line 21
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v2, Landroid/graphics/drawable/TransitionDrawable;

    .line 24
    .line 25
    iget-boolean v0, v0, Lׅ/yq1;->с:Z

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/16 v0, 0xfa

    .line 31
    .line 32
    invoke-virtual {v2, v0}, Landroid/graphics/drawable/TransitionDrawable;->reverseTransition(I)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void

    .line 36
    :pswitch_0
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lׅ/yq1;

    .line 39
    .line 40
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v2, Ljava/lang/Runnable;

    .line 43
    .line 44
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 45
    .line 46
    invoke-virtual {v3}, Landroid/preference/Preference;->getSharedPreferences()Landroid/content/SharedPreferences;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    instance-of v4, v3, Lׅ/l3;

    .line 51
    .line 52
    if-eqz v4, :cond_1

    .line 53
    .line 54
    check-cast v3, Lׅ/l3;

    .line 55
    .line 56
    iget-object v0, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 57
    .line 58
    invoke-static {v0, v3}, Lׅ/yq1;->q(Landroid/preference/PreferenceGroup;Lׅ/l3;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, v3, Lׅ/l3;->А:Lׅ/m3;

    .line 62
    .line 63
    invoke-virtual {v0}, Lׅ/m3;->В()V

    .line 64
    .line 65
    .line 66
    :cond_1
    if-eqz v2, :cond_2

    .line 67
    .line 68
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    .line 69
    .line 70
    .line 71
    :cond_2
    return-void

    .line 72
    :pswitch_1
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 75
    .line 76
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 77
    .line 78
    move-object v3, v2

    .line 79
    check-cast v3, Lׅ/cq1;

    .line 80
    .line 81
    iget-boolean v0, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 82
    .line 83
    if-eqz v0, :cond_3

    .line 84
    .line 85
    const/4 v0, 0x7

    .line 86
    invoke-static {v3, v0}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 87
    .line 88
    .line 89
    const/4 v9, 0x0

    .line 90
    const/4 v10, 0x0

    .line 91
    const-string v4, "SettingsHelperAudioOutputs2"

    .line 92
    .line 93
    const/4 v5, 0x0

    .line 94
    const/16 v6, 0xff

    .line 95
    .line 96
    const/4 v7, 0x0

    .line 97
    const/4 v8, 0x0

    .line 98
    invoke-virtual/range {v3 .. v10}, Lׅ/dp1;->b0(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 99
    .line 100
    .line 101
    :cond_3
    return-void

    .line 102
    :pswitch_2
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, Lׅ/zp1;

    .line 105
    .line 106
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v2, Lׅ/x10;

    .line 109
    .line 110
    iget-boolean v3, v0, Lׅ/yq1;->с:Z

    .line 111
    .line 112
    if-nez v3, :cond_5

    .line 113
    .line 114
    invoke-virtual {v0, v2, v7}, Lׅ/zp1;->p0(Lׅ/x10;Z)Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-eqz v3, :cond_5

    .line 119
    .line 120
    iget-object v2, v2, Lׅ/x10;->F:Lׅ/zh0;

    .line 121
    .line 122
    invoke-virtual {v2, v7}, Lׅ/hh;->у(Z)V

    .line 123
    .line 124
    .line 125
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 126
    .line 127
    const-string v3, "shizuku_absvol"

    .line 128
    .line 129
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    check-cast v2, Landroid/preference/TwoStatePreference;

    .line 134
    .line 135
    if-eqz v2, :cond_4

    .line 136
    .line 137
    invoke-virtual {v2, v7}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 138
    .line 139
    .line 140
    :cond_4
    invoke-static {v0, v5}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 141
    .line 142
    .line 143
    const/16 v3, 0x64

    .line 144
    .line 145
    invoke-virtual {v0, v3, v2}, Lׅ/zp1;->g0(ILandroid/preference/Preference;)V

    .line 146
    .line 147
    .line 148
    :cond_5
    return-void

    .line 149
    :pswitch_3
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v0, Lׅ/no1;

    .line 152
    .line 153
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v2, Lׅ/mo1;

    .line 156
    .line 157
    invoke-virtual {v0, v2}, Lׅ/no1;->R(Lׅ/mo1;)V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :pswitch_4
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 164
    .line 165
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v2, Lׅ/rn1;

    .line 168
    .line 169
    sget v3, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->F:I

    .line 170
    .line 171
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    if-eqz v3, :cond_6

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_6
    iget-object v3, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->f:Lׅ/e90;

    .line 179
    .line 180
    if-nez v3, :cond_7

    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_7
    iget-boolean v4, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->l:Z

    .line 184
    .line 185
    iget-object v5, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->k:Lׅ/vg;

    .line 186
    .line 187
    iget-object v0, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->E:Lׅ/v8;

    .line 188
    .line 189
    invoke-virtual {v3, v2, v4, v5, v0}, Lׅ/e90;->X(Lׅ/q;ZLׅ/vg;Landroid/os/Handler;)V

    .line 190
    .line 191
    .line 192
    :goto_1
    return-void

    .line 193
    :pswitch_5
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 194
    .line 195
    check-cast v0, Lׅ/pl2;

    .line 196
    .line 197
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 198
    .line 199
    check-cast v2, Landroid/graphics/Typeface;

    .line 200
    .line 201
    invoke-virtual {v0, v2}, Lׅ/pl2;->i(Landroid/graphics/Typeface;)V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :pswitch_6
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v0, Lׅ/n21;

    .line 208
    .line 209
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 212
    .line 213
    iget-object v0, v0, Lׅ/n21;->B:Landroid/content/Context;

    .line 214
    .line 215
    const v3, 0x7f0d0037

    .line 216
    .line 217
    .line 218
    invoke-static {v0, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    const v3, 0x7f0d0069

    .line 223
    .line 224
    .line 225
    invoke-interface {v0, v3, v7, v8, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :pswitch_7
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 230
    .line 231
    check-cast v0, Lׅ/j11;

    .line 232
    .line 233
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v2, Landroid/os/IBinder;

    .line 236
    .line 237
    iput-boolean v8, v0, Lׅ/j11;->Р:Z

    .line 238
    .line 239
    if-eqz v2, :cond_c

    .line 240
    .line 241
    invoke-interface {v2}, Landroid/os/IBinder;->pingBinder()Z

    .line 242
    .line 243
    .line 244
    move-result v3

    .line 245
    if-nez v3, :cond_8

    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_8
    sget v3, Lׅ/w0;->Х:I

    .line 249
    .line 250
    const-string v3, "com.maxmpz.audioplayer.player.absvol.IAbsVolShellService"

    .line 251
    .line 252
    invoke-interface {v2, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    if-eqz v3, :cond_9

    .line 257
    .line 258
    instance-of v4, v3, Lׅ/hd0;

    .line 259
    .line 260
    if-eqz v4, :cond_9

    .line 261
    .line 262
    check-cast v3, Lׅ/hd0;

    .line 263
    .line 264
    goto :goto_2

    .line 265
    :cond_9
    new-instance v3, Lׅ/gd0;

    .line 266
    .line 267
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 268
    .line 269
    .line 270
    iput-object v2, v3, Lׅ/gd0;->A:Landroid/os/IBinder;

    .line 271
    .line 272
    :goto_2
    iput-object v3, v0, Lׅ/j11;->H:Lׅ/hd0;

    .line 273
    .line 274
    invoke-virtual {v0}, Lׅ/j11;->X()Z

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    if-eqz v2, :cond_a

    .line 279
    .line 280
    invoke-virtual {v0, v3, v8}, Lׅ/j11;->В(Lׅ/hd0;Z)V

    .line 281
    .line 282
    .line 283
    goto :goto_4

    .line 284
    :cond_a
    iget-object v2, v0, Lׅ/j11;->x:Ljava/lang/String;

    .line 285
    .line 286
    if-eqz v2, :cond_b

    .line 287
    .line 288
    invoke-virtual {v0}, Lׅ/j11;->у()V

    .line 289
    .line 290
    .line 291
    goto :goto_4

    .line 292
    :cond_b
    invoke-virtual {v0}, Lׅ/j11;->Н()V

    .line 293
    .line 294
    .line 295
    goto :goto_4

    .line 296
    :cond_c
    :goto_3
    invoke-virtual {v0}, Lׅ/j11;->X()Z

    .line 297
    .line 298
    .line 299
    move-result v2

    .line 300
    if-eqz v2, :cond_d

    .line 301
    .line 302
    invoke-virtual {v0}, Lׅ/j11;->x()V

    .line 303
    .line 304
    .line 305
    goto :goto_4

    .line 306
    :cond_d
    iput-object v6, v0, Lׅ/j11;->x:Ljava/lang/String;

    .line 307
    .line 308
    :goto_4
    return-void

    .line 309
    :pswitch_8
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 310
    .line 311
    check-cast v0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;

    .line 312
    .line 313
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 314
    .line 315
    check-cast v2, Ljava/lang/String;

    .line 316
    .line 317
    sget v3, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->S:I

    .line 318
    .line 319
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    const v3, 0x7f0d015c

    .line 324
    .line 325
    .line 326
    invoke-static {v0, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    const v3, 0x7f0d03be

    .line 331
    .line 332
    .line 333
    invoke-interface {v0, v3, v8, v8, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    return-void

    .line 337
    :pswitch_9
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 338
    .line 339
    check-cast v0, Lׅ/zq0;

    .line 340
    .line 341
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 342
    .line 343
    check-cast v2, Landroid/graphics/drawable/Drawable;

    .line 344
    .line 345
    iget-boolean v3, v0, Lׅ/zq0;->А:Z

    .line 346
    .line 347
    if-eqz v3, :cond_e

    .line 348
    .line 349
    goto :goto_5

    .line 350
    :cond_e
    iget-boolean v3, v0, Lׅ/zq0;->А:Z

    .line 351
    .line 352
    if-eqz v3, :cond_f

    .line 353
    .line 354
    goto :goto_5

    .line 355
    :cond_f
    if-eqz v2, :cond_10

    .line 356
    .line 357
    sget-object v3, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->P0:Landroid/util/SparseArray;

    .line 358
    .line 359
    iget v4, v0, Lׅ/zq0;->В:I

    .line 360
    .line 361
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 362
    .line 363
    .line 364
    move-result-object v5

    .line 365
    invoke-virtual {v3, v4, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 366
    .line 367
    .line 368
    :cond_10
    iget-object v0, v0, Lׅ/zq0;->A:Lcom/maxmpz/audioplayer/widget/MediaRouteButton;

    .line 369
    .line 370
    iput-object v6, v0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->C0:Lׅ/zq0;

    .line 371
    .line 372
    iput-object v2, v0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->D0:Landroid/graphics/drawable/Drawable;

    .line 373
    .line 374
    invoke-virtual {v0, v2, v8}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 375
    .line 376
    .line 377
    if-eqz v2, :cond_11

    .line 378
    .line 379
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->c0(Landroid/graphics/drawable/Drawable;)V

    .line 380
    .line 381
    .line 382
    :cond_11
    :goto_5
    return-void

    .line 383
    :pswitch_a
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 384
    .line 385
    check-cast v0, Lׅ/kc1;

    .line 386
    .line 387
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 388
    .line 389
    move-object v9, v2

    .line 390
    check-cast v9, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;

    .line 391
    .line 392
    sget v2, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->m:I

    .line 393
    .line 394
    invoke-virtual {v0}, Lׅ/g1;->get()Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    check-cast v0, Ljava/lang/Integer;

    .line 399
    .line 400
    const v2, 0x240c8400

    .line 401
    .line 402
    .line 403
    if-nez v0, :cond_12

    .line 404
    .line 405
    goto :goto_6

    .line 406
    :cond_12
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 407
    .line 408
    .line 409
    move-result v3

    .line 410
    if-nez v3, :cond_13

    .line 411
    .line 412
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 413
    .line 414
    .line 415
    move-result-wide v3

    .line 416
    int-to-long v5, v2

    .line 417
    add-long/2addr v3, v5

    .line 418
    sget-object v0, Lׅ/p20;->z2:Lׅ/fn0;

    .line 419
    .line 420
    invoke-virtual {v0, v3, v4}, Lׅ/gn0;->у(J)V

    .line 421
    .line 422
    .line 423
    sput-boolean v7, Lׅ/th;->К:Z

    .line 424
    .line 425
    invoke-virtual {v9}, Lcom/maxmpz/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    if-eqz v0, :cond_1e

    .line 430
    .line 431
    invoke-virtual {v0, v9}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 432
    .line 433
    .line 434
    goto/16 :goto_c

    .line 435
    .line 436
    :cond_13
    :goto_6
    if-nez v0, :cond_14

    .line 437
    .line 438
    goto :goto_7

    .line 439
    :cond_14
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 440
    .line 441
    .line 442
    move-result v3

    .line 443
    if-ne v3, v7, :cond_15

    .line 444
    .line 445
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 446
    .line 447
    .line 448
    move-result-wide v3

    .line 449
    int-to-long v5, v2

    .line 450
    add-long/2addr v3, v5

    .line 451
    sget-object v0, Lׅ/p20;->z2:Lׅ/fn0;

    .line 452
    .line 453
    invoke-virtual {v0, v3, v4}, Lׅ/gn0;->у(J)V

    .line 454
    .line 455
    .line 456
    sput-boolean v7, Lׅ/th;->К:Z

    .line 457
    .line 458
    invoke-virtual {v9}, Lcom/maxmpz/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 459
    .line 460
    .line 461
    move-result-object v0

    .line 462
    if-eqz v0, :cond_1e

    .line 463
    .line 464
    invoke-virtual {v0, v9}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 465
    .line 466
    .line 467
    goto/16 :goto_c

    .line 468
    .line 469
    :cond_15
    :goto_7
    if-nez v0, :cond_16

    .line 470
    .line 471
    goto :goto_8

    .line 472
    :cond_16
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 473
    .line 474
    .line 475
    move-result v3

    .line 476
    if-ne v3, v4, :cond_17

    .line 477
    .line 478
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 479
    .line 480
    .line 481
    move-result-wide v3

    .line 482
    int-to-long v5, v2

    .line 483
    add-long/2addr v3, v5

    .line 484
    sget-object v0, Lׅ/p20;->z2:Lׅ/fn0;

    .line 485
    .line 486
    invoke-virtual {v0, v3, v4}, Lׅ/gn0;->у(J)V

    .line 487
    .line 488
    .line 489
    sput-boolean v7, Lׅ/th;->К:Z

    .line 490
    .line 491
    invoke-virtual {v9}, Lcom/maxmpz/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    if-eqz v0, :cond_1e

    .line 496
    .line 497
    invoke-virtual {v0, v9}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 498
    .line 499
    .line 500
    goto/16 :goto_c

    .line 501
    .line 502
    :cond_17
    :goto_8
    if-nez v0, :cond_18

    .line 503
    .line 504
    goto :goto_9

    .line 505
    :cond_18
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 506
    .line 507
    .line 508
    move-result v2

    .line 509
    const/4 v3, 0x3

    .line 510
    if-eq v2, v3, :cond_1b

    .line 511
    .line 512
    :goto_9
    if-nez v0, :cond_19

    .line 513
    .line 514
    goto :goto_a

    .line 515
    :cond_19
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 516
    .line 517
    .line 518
    move-result v2

    .line 519
    const/4 v3, 0x4

    .line 520
    if-eq v2, v3, :cond_1b

    .line 521
    .line 522
    :goto_a
    if-nez v0, :cond_1a

    .line 523
    .line 524
    goto/16 :goto_c

    .line 525
    .line 526
    :cond_1a
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    if-ne v0, v5, :cond_1e

    .line 531
    .line 532
    :cond_1b
    :try_start_0
    invoke-virtual {v9}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 533
    .line 534
    .line 535
    move-result-object v0

    .line 536
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    const-string v2, "com.maxmpz.audioplayer.unlock"

    .line 541
    .line 542
    invoke-virtual {v0, v2, v8}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 543
    .line 544
    .line 545
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 546
    if-eqz v0, :cond_1c

    .line 547
    .line 548
    const/4 v8, 0x1

    .line 549
    goto :goto_b

    .line 550
    :catchall_0
    nop

    .line 551
    :cond_1c
    :goto_b
    iput-boolean v7, v9, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->j:Z

    .line 552
    .line 553
    invoke-virtual {v9}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    const v2, 0x7f020535

    .line 558
    .line 559
    .line 560
    invoke-virtual {v0, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 561
    .line 562
    .line 563
    move-result-object v0

    .line 564
    invoke-virtual {v9, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v9}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 568
    .line 569
    .line 570
    move-result-object v0

    .line 571
    const v2, 0x7f020380

    .line 572
    .line 573
    .line 574
    invoke-virtual {v0, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 575
    .line 576
    .line 577
    move-result-object v0

    .line 578
    invoke-virtual {v9, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 579
    .line 580
    .line 581
    const v0, 0x7f080035

    .line 582
    .line 583
    .line 584
    invoke-virtual {v9, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 585
    .line 586
    .line 587
    invoke-virtual {v9}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    const v2, 0x7f080218

    .line 592
    .line 593
    .line 594
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v12

    .line 598
    if-eqz v8, :cond_1d

    .line 599
    .line 600
    invoke-virtual {v9}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 601
    .line 602
    .line 603
    move-result-object v0

    .line 604
    const v2, 0x7f08005d

    .line 605
    .line 606
    .line 607
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 608
    .line 609
    .line 610
    move-result-object v6

    .line 611
    :cond_1d
    move-object v14, v6

    .line 612
    invoke-virtual {v9}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    const v2, 0x7f080219

    .line 617
    .line 618
    .line 619
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v15

    .line 623
    invoke-virtual {v9}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 624
    .line 625
    .line 626
    move-result-object v0

    .line 627
    const v2, 0x7f080849

    .line 628
    .line 629
    .line 630
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    move-result-object v16

    .line 634
    const/16 v20, 0x380

    .line 635
    .line 636
    const/16 v21, 0x0

    .line 637
    .line 638
    const/4 v10, 0x0

    .line 639
    const/4 v11, 0x0

    .line 640
    const/4 v13, 0x0

    .line 641
    const/16 v17, 0x0

    .line 642
    .line 643
    const/16 v18, 0x0

    .line 644
    .line 645
    const/16 v19, 0x0

    .line 646
    .line 647
    invoke-static/range {v9 .. v21}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setLines$default(Lcom/maxmpz/audioplayer/preference/RawTextPreference;ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Object;)V

    .line 648
    .line 649
    .line 650
    new-instance v0, Lׅ/hp0;

    .line 651
    .line 652
    invoke-direct {v0, v9, v8}, Lׅ/hp0;-><init>(Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;Z)V

    .line 653
    .line 654
    .line 655
    invoke-virtual {v9, v0}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 656
    .line 657
    .line 658
    :cond_1e
    :goto_c
    return-void

    .line 659
    :pswitch_b
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 660
    .line 661
    check-cast v0, Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;

    .line 662
    .line 663
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 664
    .line 665
    check-cast v2, Lcom/maxmpz/widget/base/Shim;

    .line 666
    .line 667
    iget-object v0, v0, Lcom/maxmpz/widget/player/LoadableDraggableButtonsBehavior;->о:Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 668
    .line 669
    if-eqz v0, :cond_1f

    .line 670
    .line 671
    iget-object v0, v0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 672
    .line 673
    if-eqz v0, :cond_1f

    .line 674
    .line 675
    const/high16 v3, 0x3e800000    # 0.25f

    .line 676
    .line 677
    invoke-static {v3, v7}, Lcom/maxmpz/widget/player/AnimTimeHelper;->calcAnimTime(FZ)F

    .line 678
    .line 679
    .line 680
    move-result v3

    .line 681
    const v4, 0x7f0d0726

    .line 682
    .line 683
    .line 684
    invoke-virtual {v0, v4, v3, v8, v6}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 685
    .line 686
    .line 687
    :cond_1f
    new-instance v0, Lׅ/g4;

    .line 688
    .line 689
    const/high16 v3, 0x3f800000    # 1.0f

    .line 690
    .line 691
    invoke-direct {v0, v2, v3, v6}, Lׅ/g4;-><init>(Landroid/view/View;FLkotlin/jvm/functions/Function0;)V

    .line 692
    .line 693
    .line 694
    const-wide/16 v2, 0xfa

    .line 695
    .line 696
    long-to-int v3, v2

    .line 697
    invoke-static {v3}, Lcom/maxmpz/widget/player/AnimTimeHelper;->В(I)I

    .line 698
    .line 699
    .line 700
    move-result v2

    .line 701
    int-to-long v2, v2

    .line 702
    invoke-virtual {v0, v2, v3}, Lׅ/e5;->X(J)V

    .line 703
    .line 704
    .line 705
    return-void

    .line 706
    :pswitch_c
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 707
    .line 708
    check-cast v0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;

    .line 709
    .line 710
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 711
    .line 712
    check-cast v2, Landroid/app/job/JobParameters;

    .line 713
    .line 714
    sget v3, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;->B:I

    .line 715
    .line 716
    invoke-virtual {v0, v2, v8}, Landroid/app/job/JobService;->jobFinished(Landroid/app/job/JobParameters;Z)V

    .line 717
    .line 718
    .line 719
    return-void

    .line 720
    :pswitch_d
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 721
    .line 722
    move-object v2, v0

    .line 723
    check-cast v2, Lׅ/ne0;

    .line 724
    .line 725
    iget-object v0, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 726
    .line 727
    move-object v10, v0

    .line 728
    check-cast v10, Landroid/net/Uri;

    .line 729
    .line 730
    iget-object v15, v2, Lׅ/ne0;->x:Lׅ/se0;

    .line 731
    .line 732
    iget-object v3, v2, Lׅ/ne0;->y:Landroid/os/Handler;

    .line 733
    .line 734
    iget-object v4, v15, Lׅ/r10;->В:Lׅ/t10;

    .line 735
    .line 736
    iget-object v5, v15, Lׅ/r10;->B:Landroid/content/Context;

    .line 737
    .line 738
    sget-object v0, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 739
    .line 740
    iget v0, v0, Lׅ/zf0;->А:I

    .line 741
    .line 742
    const/16 v9, 0x110

    .line 743
    .line 744
    const-string v11, "ImporterImpl"

    .line 745
    .line 746
    if-eq v0, v9, :cond_20

    .line 747
    .line 748
    const/16 v9, 0x111

    .line 749
    .line 750
    if-eq v0, v9, :cond_20

    .line 751
    .line 752
    const v0, 0x7f0802a6

    .line 753
    .line 754
    .line 755
    invoke-virtual {v5, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 756
    .line 757
    .line 758
    move-result-object v8

    .line 759
    invoke-virtual {v4, v5, v8}, Lׅ/t10;->В(Landroid/content/Context;Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    invoke-virtual {v5, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v0

    .line 766
    invoke-static {v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 767
    .line 768
    .line 769
    move-object/from16 v18, v2

    .line 770
    .line 771
    move-object/from16 v17, v3

    .line 772
    .line 773
    goto/16 :goto_10

    .line 774
    .line 775
    :cond_20
    :try_start_1
    new-instance v0, Lׅ/s;

    .line 776
    .line 777
    invoke-direct {v0}, Lׅ/s;-><init>()V

    .line 778
    .line 779
    .line 780
    invoke-virtual {v0, v8}, Lׅ/s;->n(Z)V

    .line 781
    .line 782
    .line 783
    new-instance v16, Lkotlin/jvm/internal/Ref$IntRef;

    .line 784
    .line 785
    invoke-direct/range {v16 .. v16}, Ljava/lang/Object;-><init>()V

    .line 786
    .line 787
    .line 788
    new-instance v17, Lkotlin/jvm/internal/Ref$IntRef;

    .line 789
    .line 790
    invoke-direct/range {v17 .. v17}, Ljava/lang/Object;-><init>()V

    .line 791
    .line 792
    .line 793
    new-instance v19, Lkotlin/jvm/internal/Ref$IntRef;

    .line 794
    .line 795
    invoke-direct/range {v19 .. v19}, Ljava/lang/Object;-><init>()V

    .line 796
    .line 797
    .line 798
    new-instance v18, Lkotlin/jvm/internal/Ref$IntRef;

    .line 799
    .line 800
    invoke-direct/range {v18 .. v18}, Ljava/lang/Object;-><init>()V

    .line 801
    .line 802
    .line 803
    new-instance v12, Lkotlin/jvm/internal/Ref$IntRef;

    .line 804
    .line 805
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 806
    .line 807
    .line 808
    new-instance v13, Lkotlin/jvm/internal/Ref$IntRef;

    .line 809
    .line 810
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 811
    .line 812
    .line 813
    new-instance v14, Lkotlin/jvm/internal/Ref$IntRef;

    .line 814
    .line 815
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 816
    .line 817
    .line 818
    new-instance v20, Lkotlin/jvm/internal/Ref$IntRef;

    .line 819
    .line 820
    invoke-direct/range {v20 .. v20}, Ljava/lang/Object;-><init>()V

    .line 821
    .line 822
    .line 823
    new-instance v22, Lkotlin/jvm/internal/Ref$IntRef;

    .line 824
    .line 825
    invoke-direct/range {v22 .. v22}, Ljava/lang/Object;-><init>()V

    .line 826
    .line 827
    .line 828
    new-instance v23, Lkotlin/jvm/internal/Ref$IntRef;

    .line 829
    .line 830
    invoke-direct/range {v23 .. v23}, Ljava/lang/Object;-><init>()V

    .line 831
    .line 832
    .line 833
    new-instance v24, Lkotlin/jvm/internal/Ref$IntRef;

    .line 834
    .line 835
    invoke-direct/range {v24 .. v24}, Ljava/lang/Object;-><init>()V

    .line 836
    .line 837
    .line 838
    new-instance v25, Lkotlin/jvm/internal/Ref$IntRef;

    .line 839
    .line 840
    invoke-direct/range {v25 .. v25}, Ljava/lang/Object;-><init>()V

    .line 841
    .line 842
    .line 843
    new-instance v26, Lkotlin/jvm/internal/Ref$IntRef;

    .line 844
    .line 845
    invoke-direct/range {v26 .. v26}, Ljava/lang/Object;-><init>()V

    .line 846
    .line 847
    .line 848
    new-instance v8, Lkotlin/jvm/internal/Ref$IntRef;

    .line 849
    .line 850
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_7

    .line 851
    .line 852
    .line 853
    move-object v9, v11

    .line 854
    :try_start_2
    new-instance v11, Lׅ/oe0;

    .line 855
    .line 856
    invoke-direct/range {v11 .. v20}, Lׅ/oe0;-><init>(Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lׅ/se0;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;)V

    .line 857
    .line 858
    .line 859
    new-instance v21, Lׅ/pe0;

    .line 860
    .line 861
    invoke-direct/range {v21 .. v26}, Lׅ/pe0;-><init>(Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_6

    .line 862
    .line 863
    .line 864
    move-object/from16 v6, v22

    .line 865
    .line 866
    move-object/from16 v27, v23

    .line 867
    .line 868
    move-object/from16 v28, v24

    .line 869
    .line 870
    move-object/from16 v29, v25

    .line 871
    .line 872
    move-object/from16 v30, v26

    .line 873
    .line 874
    move-object/from16 v22, v9

    .line 875
    .line 876
    :try_start_3
    new-instance v9, Lׅ/sm;

    .line 877
    .line 878
    invoke-direct {v9, v15, v7, v8}, Lׅ/sm;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 879
    .line 880
    .line 881
    move-object/from16 v23, v13

    .line 882
    .line 883
    move-object v13, v11

    .line 884
    const/4 v11, 0x0

    .line 885
    move-object/from16 v24, v12

    .line 886
    .line 887
    const/4 v12, 0x0

    .line 888
    move-object v1, v15

    .line 889
    move-object v15, v9

    .line 890
    move-object v9, v1

    .line 891
    move-object/from16 v7, v17

    .line 892
    .line 893
    move-object/from16 v1, v19

    .line 894
    .line 895
    move-object/from16 v31, v22

    .line 896
    .line 897
    move-object/from16 v17, v3

    .line 898
    .line 899
    move-object/from16 v19, v4

    .line 900
    .line 901
    move-object/from16 v22, v6

    .line 902
    .line 903
    move-object/from16 v3, v18

    .line 904
    .line 905
    move-object/from16 v6, v20

    .line 906
    .line 907
    move-object/from16 v4, v23

    .line 908
    .line 909
    move-object/from16 v18, v2

    .line 910
    .line 911
    move-object/from16 v20, v5

    .line 912
    .line 913
    move-object v5, v14

    .line 914
    move-object/from16 v14, v21

    .line 915
    .line 916
    move-object/from16 v2, v24

    .line 917
    .line 918
    :try_start_4
    invoke-virtual/range {v9 .. v15}, Lׅ/se0;->X(Landroid/net/Uri;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 919
    .line 920
    .line 921
    move-object v15, v9

    .line 922
    :try_start_5
    iget-object v9, v0, Lׅ/s;->х:Ljava/lang/Object;

    .line 923
    .line 924
    check-cast v9, Lׅ/k10;

    .line 925
    .line 926
    iget v3, v3, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 927
    .line 928
    invoke-virtual {v9, v3}, Lׅ/k10;->B(I)V

    .line 929
    .line 930
    .line 931
    iget-object v3, v0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 932
    .line 933
    check-cast v3, Lׅ/k10;

    .line 934
    .line 935
    iget v6, v6, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 936
    .line 937
    invoke-virtual {v3, v6}, Lׅ/k10;->B(I)V

    .line 938
    .line 939
    .line 940
    iget-object v3, v0, Lׅ/s;->y:Ljava/lang/Object;

    .line 941
    .line 942
    check-cast v3, Lׅ/k10;

    .line 943
    .line 944
    iget v6, v7, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 945
    .line 946
    invoke-virtual {v3, v6}, Lׅ/k10;->B(I)V

    .line 947
    .line 948
    .line 949
    iget-object v3, v0, Lׅ/s;->x:Ljava/lang/Object;

    .line 950
    .line 951
    check-cast v3, Lׅ/k10;

    .line 952
    .line 953
    iget v2, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 954
    .line 955
    invoke-virtual {v3, v2}, Lׅ/k10;->B(I)V

    .line 956
    .line 957
    .line 958
    iget-object v2, v0, Lׅ/s;->у:Ljava/lang/Object;

    .line 959
    .line 960
    check-cast v2, Lׅ/k10;

    .line 961
    .line 962
    iget v1, v1, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 963
    .line 964
    invoke-virtual {v2, v1}, Lׅ/k10;->B(I)V

    .line 965
    .line 966
    .line 967
    iget-object v1, v0, Lׅ/s;->А:Ljava/lang/Object;

    .line 968
    .line 969
    check-cast v1, Lׅ/k10;

    .line 970
    .line 971
    iget v2, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 972
    .line 973
    invoke-virtual {v1, v2}, Lׅ/k10;->B(I)V

    .line 974
    .line 975
    .line 976
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 977
    .line 978
    check-cast v1, Lׅ/k10;

    .line 979
    .line 980
    iget v2, v5, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 981
    .line 982
    invoke-virtual {v1, v2}, Lׅ/k10;->B(I)V

    .line 983
    .line 984
    .line 985
    iget-object v1, v0, Lׅ/s;->К:Ljava/lang/Object;

    .line 986
    .line 987
    check-cast v1, Lׅ/k10;

    .line 988
    .line 989
    iget v2, v8, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 990
    .line 991
    invoke-virtual {v1, v2}, Lׅ/k10;->B(I)V

    .line 992
    .line 993
    .line 994
    iget-object v1, v0, Lׅ/s;->K:Ljava/lang/Object;

    .line 995
    .line 996
    check-cast v1, Lׅ/k10;

    .line 997
    .line 998
    move-object/from16 v6, v22

    .line 999
    .line 1000
    iget v2, v6, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 1001
    .line 1002
    invoke-virtual {v1, v2}, Lׅ/k10;->B(I)V

    .line 1003
    .line 1004
    .line 1005
    iget-object v1, v0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 1006
    .line 1007
    check-cast v1, Lׅ/k10;

    .line 1008
    .line 1009
    move-object/from16 v2, v27

    .line 1010
    .line 1011
    iget v2, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 1012
    .line 1013
    invoke-virtual {v1, v2}, Lׅ/k10;->B(I)V

    .line 1014
    .line 1015
    .line 1016
    iget-object v1, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 1017
    .line 1018
    check-cast v1, Lׅ/k10;

    .line 1019
    .line 1020
    move-object/from16 v2, v28

    .line 1021
    .line 1022
    iget v2, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 1023
    .line 1024
    invoke-virtual {v1, v2}, Lׅ/k10;->B(I)V

    .line 1025
    .line 1026
    .line 1027
    iget-object v1, v0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 1028
    .line 1029
    check-cast v1, Lׅ/k10;

    .line 1030
    .line 1031
    move-object/from16 v2, v29

    .line 1032
    .line 1033
    iget v2, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 1034
    .line 1035
    invoke-virtual {v1, v2}, Lׅ/k10;->B(I)V

    .line 1036
    .line 1037
    .line 1038
    iget-object v1, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 1039
    .line 1040
    check-cast v1, Lׅ/k10;

    .line 1041
    .line 1042
    move-object/from16 v2, v30

    .line 1043
    .line 1044
    iget v2, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 1045
    .line 1046
    invoke-virtual {v1, v2}, Lׅ/k10;->B(I)V

    .line 1047
    .line 1048
    .line 1049
    invoke-virtual {v0}, Lׅ/s;->A()Z

    .line 1050
    .line 1051
    .line 1052
    move-result v1

    .line 1053
    if-nez v1, :cond_21

    .line 1054
    .line 1055
    const-string v0, "FAIL step1 !options"
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 1056
    .line 1057
    move-object/from16 v9, v31

    .line 1058
    .line 1059
    :try_start_6
    invoke-static {v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1060
    .line 1061
    .line 1062
    invoke-virtual {v15, v10}, Lׅ/r10;->В(Landroid/net/Uri;)Ljava/lang/String;

    .line 1063
    .line 1064
    .line 1065
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 1066
    move-object/from16 v1, v19

    .line 1067
    .line 1068
    move-object/from16 v2, v20

    .line 1069
    .line 1070
    :try_start_7
    invoke-virtual {v1, v2, v0}, Lׅ/t10;->В(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 1071
    .line 1072
    .line 1073
    :goto_d
    const/4 v6, 0x0

    .line 1074
    goto/16 :goto_10

    .line 1075
    .line 1076
    :catchall_1
    move-exception v0

    .line 1077
    goto :goto_f

    .line 1078
    :catchall_2
    move-exception v0

    .line 1079
    move-object/from16 v1, v19

    .line 1080
    .line 1081
    move-object/from16 v2, v20

    .line 1082
    .line 1083
    goto :goto_f

    .line 1084
    :catchall_3
    move-exception v0

    .line 1085
    :goto_e
    move-object/from16 v1, v19

    .line 1086
    .line 1087
    move-object/from16 v2, v20

    .line 1088
    .line 1089
    move-object/from16 v9, v31

    .line 1090
    .line 1091
    goto :goto_f

    .line 1092
    :cond_21
    move-object v6, v0

    .line 1093
    goto :goto_10

    .line 1094
    :catchall_4
    move-exception v0

    .line 1095
    move-object v15, v9

    .line 1096
    goto :goto_e

    .line 1097
    :catchall_5
    move-exception v0

    .line 1098
    move-object/from16 v18, v2

    .line 1099
    .line 1100
    move-object/from16 v17, v3

    .line 1101
    .line 1102
    move-object v1, v4

    .line 1103
    move-object v2, v5

    .line 1104
    move-object/from16 v9, v22

    .line 1105
    .line 1106
    goto :goto_f

    .line 1107
    :catchall_6
    move-exception v0

    .line 1108
    move-object/from16 v18, v2

    .line 1109
    .line 1110
    move-object/from16 v17, v3

    .line 1111
    .line 1112
    move-object v1, v4

    .line 1113
    move-object v2, v5

    .line 1114
    goto :goto_f

    .line 1115
    :catchall_7
    move-exception v0

    .line 1116
    move-object/from16 v18, v2

    .line 1117
    .line 1118
    move-object/from16 v17, v3

    .line 1119
    .line 1120
    move-object v1, v4

    .line 1121
    move-object v2, v5

    .line 1122
    move-object v9, v11

    .line 1123
    :goto_f
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v3

    .line 1127
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1128
    .line 1129
    const-string v5, "FAIL step1 due to "

    .line 1130
    .line 1131
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1132
    .line 1133
    .line 1134
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1135
    .line 1136
    .line 1137
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v3

    .line 1141
    invoke-static {v9, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1142
    .line 1143
    .line 1144
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v0

    .line 1148
    if-nez v0, :cond_22

    .line 1149
    .line 1150
    invoke-virtual {v15, v10}, Lׅ/r10;->В(Landroid/net/Uri;)Ljava/lang/String;

    .line 1151
    .line 1152
    .line 1153
    move-result-object v0

    .line 1154
    :cond_22
    invoke-virtual {v1, v2, v0}, Lׅ/t10;->В(Landroid/content/Context;Ljava/lang/String;)V

    .line 1155
    .line 1156
    .line 1157
    goto :goto_d

    .line 1158
    :goto_10
    if-eqz v6, :cond_23

    .line 1159
    .line 1160
    new-instance v0, Lׅ/ke0;

    .line 1161
    .line 1162
    move-object/from16 v1, v18

    .line 1163
    .line 1164
    const/4 v2, 0x1

    .line 1165
    invoke-direct {v0, v1, v10, v6, v2}, Lׅ/ke0;-><init>(Lׅ/ne0;Landroid/net/Uri;Lׅ/s;I)V

    .line 1166
    .line 1167
    .line 1168
    move-object/from16 v2, v17

    .line 1169
    .line 1170
    invoke-virtual {v2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1171
    .line 1172
    .line 1173
    new-instance v0, Lׅ/f50;

    .line 1174
    .line 1175
    const/4 v3, 0x6

    .line 1176
    invoke-direct {v0, v3, v1}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 1177
    .line 1178
    .line 1179
    const-wide/16 v3, 0xc8

    .line 1180
    .line 1181
    invoke-virtual {v2, v0, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1182
    .line 1183
    .line 1184
    :cond_23
    return-void

    .line 1185
    :pswitch_e
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1186
    .line 1187
    check-cast v0, Lׅ/od0;

    .line 1188
    .line 1189
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1190
    .line 1191
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 1192
    .line 1193
    iget-boolean v3, v0, Lׅ/od0;->A:Z

    .line 1194
    .line 1195
    if-nez v3, :cond_24

    .line 1196
    .line 1197
    iget-object v0, v0, Lׅ/od0;->А:Landroid/os/IBinder;

    .line 1198
    .line 1199
    if-eqz v0, :cond_24

    .line 1200
    .line 1201
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1202
    .line 1203
    .line 1204
    :cond_24
    return-void

    .line 1205
    :pswitch_f
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1206
    .line 1207
    check-cast v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 1208
    .line 1209
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1210
    .line 1211
    check-cast v2, Ljava/lang/String;

    .line 1212
    .line 1213
    sget-object v4, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 1214
    .line 1215
    invoke-static {v0, v3, v2}, Lׅ/th;->d(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 1216
    .line 1217
    .line 1218
    return-void

    .line 1219
    :pswitch_10
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1220
    .line 1221
    move-object v4, v0

    .line 1222
    check-cast v4, Landroid/content/Context;

    .line 1223
    .line 1224
    iget-object v0, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1225
    .line 1226
    check-cast v0, Lׅ/sc0;

    .line 1227
    .line 1228
    sget-object v5, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 1229
    .line 1230
    :try_start_8
    iget-object v0, v0, Lׅ/sc0;->A:Ljava/util/ArrayList;

    .line 1231
    .line 1232
    invoke-static {v4, v0}, Lׅ/vp0;->a0(Landroid/content/Context;Ljava/util/ArrayList;)V

    .line 1233
    .line 1234
    .line 1235
    const-string v0, "COPIED"

    .line 1236
    .line 1237
    const/4 v5, 0x0

    .line 1238
    invoke-static {v4, v0, v5}, Lׅ/th;->d(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    .line 1239
    .line 1240
    .line 1241
    goto :goto_11

    .line 1242
    :catchall_8
    move-exception v0

    .line 1243
    const-string v5, "swap"

    .line 1244
    .line 1245
    invoke-static {v2, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1246
    .line 1247
    .line 1248
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v0

    .line 1252
    invoke-static {v4, v3, v0}, Lׅ/th;->d(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 1253
    .line 1254
    .line 1255
    :goto_11
    invoke-static {v8}, Ljava/lang/System;->exit(I)V

    .line 1256
    .line 1257
    .line 1258
    new-instance v0, Ljava/lang/RuntimeException;

    .line 1259
    .line 1260
    const-string v2, "System.exit returned normally, while it was supposed to halt JVM."

    .line 1261
    .line 1262
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 1263
    .line 1264
    .line 1265
    throw v0

    .line 1266
    :pswitch_11
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1267
    .line 1268
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 1269
    .line 1270
    iget-object v3, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1271
    .line 1272
    check-cast v3, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 1273
    .line 1274
    sget-object v4, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 1275
    .line 1276
    :try_start_9
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_9

    .line 1277
    .line 1278
    .line 1279
    goto :goto_13

    .line 1280
    :catchall_9
    move-exception v0

    .line 1281
    const-string v4, ""

    .line 1282
    .line 1283
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1284
    .line 1285
    .line 1286
    instance-of v2, v0, Lׅ/bd0;

    .line 1287
    .line 1288
    if-eqz v2, :cond_25

    .line 1289
    .line 1290
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v4

    .line 1294
    if-nez v4, :cond_26

    .line 1295
    .line 1296
    :cond_25
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v4

    .line 1300
    :cond_26
    if-eqz v2, :cond_27

    .line 1301
    .line 1302
    move-object v0, v4

    .line 1303
    goto :goto_12

    .line 1304
    :cond_27
    const/4 v2, 0x1

    .line 1305
    new-array v0, v2, [Ljava/lang/Object;

    .line 1306
    .line 1307
    aput-object v4, v0, v8

    .line 1308
    .line 1309
    const v2, 0x7f080317

    .line 1310
    .line 1311
    .line 1312
    invoke-virtual {v3, v2, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 1313
    .line 1314
    .line 1315
    move-result-object v0

    .line 1316
    :goto_12
    iget-object v2, v3, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 1317
    .line 1318
    new-instance v5, Lׅ/m;

    .line 1319
    .line 1320
    const/16 v6, 0x9

    .line 1321
    .line 1322
    invoke-direct {v5, v3, v0, v4, v6}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1323
    .line 1324
    .line 1325
    invoke-virtual {v2, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1326
    .line 1327
    .line 1328
    :goto_13
    return-void

    .line 1329
    :pswitch_12
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1330
    .line 1331
    check-cast v0, Lׅ/t10;

    .line 1332
    .line 1333
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1334
    .line 1335
    check-cast v2, Ljava/lang/String;

    .line 1336
    .line 1337
    iget-object v0, v0, Lׅ/t10;->В:Lkotlin/jvm/functions/Function0;

    .line 1338
    .line 1339
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1340
    .line 1341
    .line 1342
    move-result-object v0

    .line 1343
    check-cast v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 1344
    .line 1345
    if-eqz v0, :cond_28

    .line 1346
    .line 1347
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toProgress(Ljava/lang/String;)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 1348
    .line 1349
    .line 1350
    :cond_28
    return-void

    .line 1351
    :pswitch_13
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1352
    .line 1353
    check-cast v0, Lcom/maxmpz/audioplayer/preference/EditableButtonsRestorePrefBase;

    .line 1354
    .line 1355
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1356
    .line 1357
    check-cast v2, Landroid/content/DialogInterface;

    .line 1358
    .line 1359
    sget v3, Lcom/maxmpz/audioplayer/preference/EditableButtonsRestorePrefBase;->h:I

    .line 1360
    .line 1361
    sget-object v3, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 1362
    .line 1363
    invoke-virtual {v3}, Lׅ/m30;->H()Ljava/util/LinkedHashMap;

    .line 1364
    .line 1365
    .line 1366
    move-result-object v4

    .line 1367
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/preference/EditableButtonsRestorePrefBase;->restore(Ljava/util/Map;)V

    .line 1368
    .line 1369
    .line 1370
    invoke-virtual {v3, v8}, Lׅ/m30;->c(Z)V

    .line 1371
    .line 1372
    .line 1373
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 1374
    .line 1375
    .line 1376
    move-result-object v0

    .line 1377
    invoke-static {v0}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 1378
    .line 1379
    .line 1380
    move-result-object v0

    .line 1381
    invoke-virtual {v0}, Lׅ/v02;->х()V

    .line 1382
    .line 1383
    .line 1384
    const-string v0, "null cannot be cast to non-null type com.maxmpz.widget.app.PseudoAlertDialog"

    .line 1385
    .line 1386
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1387
    .line 1388
    .line 1389
    check-cast v2, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 1390
    .line 1391
    const v0, 0x7f08021e

    .line 1392
    .line 1393
    .line 1394
    invoke-virtual {v2, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 1395
    .line 1396
    .line 1397
    return-void

    .line 1398
    :pswitch_14
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1399
    .line 1400
    check-cast v0, Landroid/view/View;

    .line 1401
    .line 1402
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1403
    .line 1404
    check-cast v2, Landroid/graphics/Rect;

    .line 1405
    .line 1406
    invoke-static {v2, v0}, Lׅ/k70;->X(Landroid/graphics/Rect;Landroid/view/View;)V

    .line 1407
    .line 1408
    .line 1409
    return-void

    .line 1410
    :pswitch_15
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1411
    .line 1412
    check-cast v0, Lׅ/gw1;

    .line 1413
    .line 1414
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1415
    .line 1416
    check-cast v2, Lׅ/gw1;

    .line 1417
    .line 1418
    iget-object v0, v0, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 1419
    .line 1420
    iget-object v2, v2, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 1421
    .line 1422
    sget-object v3, Lׅ/d70;->В:Lׅ/i70;

    .line 1423
    .line 1424
    const-string v3, "inFragment"

    .line 1425
    .line 1426
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1427
    .line 1428
    .line 1429
    const-string v0, "outFragment"

    .line 1430
    .line 1431
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1432
    .line 1433
    .line 1434
    return-void

    .line 1435
    :pswitch_16
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1436
    .line 1437
    check-cast v0, Lׅ/gw1;

    .line 1438
    .line 1439
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1440
    .line 1441
    check-cast v2, Lׅ/rs;

    .line 1442
    .line 1443
    const-string v3, "$operation"

    .line 1444
    .line 1445
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1446
    .line 1447
    .line 1448
    const-string v3, "this$0"

    .line 1449
    .line 1450
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1451
    .line 1452
    .line 1453
    invoke-static {v4}, Landroidx/fragment/app/A;->l(I)Z

    .line 1454
    .line 1455
    .line 1456
    move-result v3

    .line 1457
    if-eqz v3, :cond_29

    .line 1458
    .line 1459
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1460
    .line 1461
    const-string v4, "Transition for operation "

    .line 1462
    .line 1463
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1464
    .line 1465
    .line 1466
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1467
    .line 1468
    .line 1469
    const-string v4, " has completed"

    .line 1470
    .line 1471
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1472
    .line 1473
    .line 1474
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1475
    .line 1476
    .line 1477
    move-result-object v3

    .line 1478
    const-string v4, "FragmentManager"

    .line 1479
    .line 1480
    invoke-static {v4, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1481
    .line 1482
    .line 1483
    :cond_29
    invoke-virtual {v0, v2}, Lׅ/gw1;->А(Lׅ/fw1;)V

    .line 1484
    .line 1485
    .line 1486
    return-void

    .line 1487
    :pswitch_17
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1488
    .line 1489
    check-cast v0, Lׅ/mm1;

    .line 1490
    .line 1491
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1492
    .line 1493
    check-cast v2, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;

    .line 1494
    .line 1495
    sget v3, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->w:I

    .line 1496
    .line 1497
    move-object v3, v0

    .line 1498
    check-cast v3, Lׅ/rm1;

    .line 1499
    .line 1500
    iget-object v4, v3, Lׅ/rm1;->P:Landroid/view/ViewGroup;

    .line 1501
    .line 1502
    invoke-virtual {v4}, Landroid/view/View;->isAttachedToWindow()Z

    .line 1503
    .line 1504
    .line 1505
    move-result v4

    .line 1506
    if-eqz v4, :cond_2a

    .line 1507
    .line 1508
    iput-boolean v8, v2, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->m:Z

    .line 1509
    .line 1510
    const v2, 0x7f0d03a4

    .line 1511
    .line 1512
    .line 1513
    filled-new-array {v2}, [I

    .line 1514
    .line 1515
    .line 1516
    move-result-object v2

    .line 1517
    new-instance v4, Lׅ/X;

    .line 1518
    .line 1519
    const/4 v5, 0x1

    .line 1520
    invoke-direct {v4, v5, v0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 1521
    .line 1522
    .line 1523
    const v0, 0x3f0ccccd    # 0.55f

    .line 1524
    .line 1525
    .line 1526
    invoke-virtual {v3, v2, v0, v4}, Lׅ/rm1;->y([IFLׅ/X;)V

    .line 1527
    .line 1528
    .line 1529
    :cond_2a
    return-void

    .line 1530
    :pswitch_18
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1531
    .line 1532
    check-cast v0, Landroid/content/Context;

    .line 1533
    .line 1534
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1535
    .line 1536
    check-cast v2, Ljava/lang/String;

    .line 1537
    .line 1538
    const v3, 0x7f0d015d

    .line 1539
    .line 1540
    .line 1541
    invoke-static {v0, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1542
    .line 1543
    .line 1544
    move-result-object v0

    .line 1545
    const v3, 0x7f0d0056

    .line 1546
    .line 1547
    .line 1548
    invoke-interface {v0, v3, v8, v8, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1549
    .line 1550
    .line 1551
    return-void

    .line 1552
    :pswitch_19
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1553
    .line 1554
    check-cast v0, Lׅ/yp0;

    .line 1555
    .line 1556
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1557
    .line 1558
    check-cast v2, Ljava/util/ArrayList;

    .line 1559
    .line 1560
    invoke-virtual {v0, v2}, Lׅ/fq0;->A(Ljava/lang/Object;)V

    .line 1561
    .line 1562
    .line 1563
    return-void

    .line 1564
    :pswitch_1a
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1565
    .line 1566
    check-cast v0, Lcom/maxmpz/audioplayer/data/external/BrowserService;

    .line 1567
    .line 1568
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1569
    .line 1570
    check-cast v2, Lׅ/fq0;

    .line 1571
    .line 1572
    iget-object v3, v0, Lcom/maxmpz/audioplayer/data/external/BrowserService;->b:Lׅ/fq0;

    .line 1573
    .line 1574
    if-eqz v3, :cond_2b

    .line 1575
    .line 1576
    const/4 v5, 0x0

    .line 1577
    invoke-virtual {v0, v2, v5}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->K(Lׅ/fq0;Lׅ/m22;)V

    .line 1578
    .line 1579
    .line 1580
    iput-object v5, v0, Lcom/maxmpz/audioplayer/data/external/BrowserService;->b:Lׅ/fq0;

    .line 1581
    .line 1582
    :cond_2b
    return-void

    .line 1583
    :pswitch_1b
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1584
    .line 1585
    check-cast v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 1586
    .line 1587
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1588
    .line 1589
    check-cast v2, Landroid/content/Intent;

    .line 1590
    .line 1591
    sget v3, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m0:I

    .line 1592
    .line 1593
    invoke-virtual {v0, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 1594
    .line 1595
    .line 1596
    return-void

    .line 1597
    :pswitch_1c
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1598
    .line 1599
    check-cast v0, Lׅ/ma;

    .line 1600
    .line 1601
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1602
    .line 1603
    check-cast v2, Landroid/net/Uri;

    .line 1604
    .line 1605
    invoke-static {v0, v2}, Lׅ/ma;->A(Lׅ/ma;Landroid/net/Uri;)V

    .line 1606
    .line 1607
    .line 1608
    return-void

    .line 1609
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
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
