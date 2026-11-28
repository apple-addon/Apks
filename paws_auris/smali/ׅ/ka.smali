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

.method public synthetic constructor <init>(Lׅ/js1;ILjava/lang/Runnable;)V
    .locals 0

    .line 3
    const/16 p2, 0x18

    iput p2, p0, Lׅ/ka;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/ka;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/ka;->X:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/ow1;Lׅ/ow1;Lׅ/bu;)V
    .locals 0

    .line 4
    const/4 p3, 0x7

    iput p3, p0, Lׅ/ka;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/ka;->A:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/ka;->X:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/u80;Landroid/view/View;Landroid/graphics/Rect;)V
    .locals 0

    .line 2
    const/16 p1, 0x8

    iput p1, p0, Lׅ/ka;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lׅ/ka;->A:Ljava/lang/Object;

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
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x1

    .line 9
    const/4 v6, 0x0

    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lׅ/qs1;

    .line 16
    .line 17
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 20
    .line 21
    const v3, 0x7f0d0034

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v2, Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const v3, 0x7f0d048b

    .line 35
    .line 36
    .line 37
    invoke-interface {v0, v3, v2, v6, v4}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_0
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lׅ/ks1;

    .line 44
    .line 45
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v2, Lcom/auris/audioplayer/preference/LargeRawTextPreference;

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Lׅ/js1;->m(Landroid/preference/Preference;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :pswitch_1
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lׅ/js1;

    .line 56
    .line 57
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v2, Landroid/preference/Preference;

    .line 60
    .line 61
    iget-boolean v3, v0, Lׅ/js1;->С:Z

    .line 62
    .line 63
    if-eqz v3, :cond_0

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    :try_start_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    const-string v4, "performClick"

    .line 71
    .line 72
    iget-object v7, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 73
    .line 74
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    new-array v8, v5, [Ljava/lang/Class;

    .line 79
    .line 80
    aput-object v7, v8, v6

    .line 81
    .line 82
    invoke-virtual {v3, v4, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iget-object v0, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 87
    .line 88
    new-array v4, v5, [Ljava/lang/Object;

    .line 89
    .line 90
    aput-object v0, v4, v6

    .line 91
    .line 92
    invoke-virtual {v3, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :catchall_0
    move-exception v0

    .line 97
    const-string v2, "SettingsHelperBase"

    .line 98
    .line 99
    const-string v3, ""

    .line 100
    .line 101
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 102
    .line 103
    .line 104
    :goto_0
    return-void

    .line 105
    :pswitch_2
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v0, Landroid/content/DialogInterface;

    .line 108
    .line 109
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v2, Ljava/lang/String;

    .line 112
    .line 113
    check-cast v0, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 114
    .line 115
    invoke-virtual {v0, v2}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :pswitch_3
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v0, Lׅ/js1;

    .line 122
    .line 123
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v2, Landroid/graphics/drawable/TransitionDrawable;

    .line 126
    .line 127
    iget-boolean v0, v0, Lׅ/js1;->С:Z

    .line 128
    .line 129
    if-eqz v0, :cond_1

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_1
    const/16 v0, 0xfa

    .line 133
    .line 134
    invoke-virtual {v2, v0}, Landroid/graphics/drawable/TransitionDrawable;->reverseTransition(I)V

    .line 135
    .line 136
    .line 137
    :goto_1
    return-void

    .line 138
    :pswitch_4
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v0, Lׅ/js1;

    .line 141
    .line 142
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v2, Ljava/lang/Runnable;

    .line 145
    .line 146
    iget-object v3, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 147
    .line 148
    invoke-virtual {v3}, Landroid/preference/Preference;->getSharedPreferences()Landroid/content/SharedPreferences;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    instance-of v4, v3, Lׅ/n3;

    .line 153
    .line 154
    if-eqz v4, :cond_2

    .line 155
    .line 156
    check-cast v3, Lׅ/n3;

    .line 157
    .line 158
    iget-object v0, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 159
    .line 160
    invoke-static {v0, v3}, Lׅ/js1;->l(Landroid/preference/PreferenceGroup;Lׅ/n3;)V

    .line 161
    .line 162
    .line 163
    iget-object v0, v3, Lׅ/n3;->B:Lׅ/o3;

    .line 164
    .line 165
    invoke-virtual {v0}, Lׅ/o3;->В()V

    .line 166
    .line 167
    .line 168
    :cond_2
    if-eqz v2, :cond_3

    .line 169
    .line 170
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    .line 171
    .line 172
    .line 173
    :cond_3
    return-void

    .line 174
    :pswitch_5
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 177
    .line 178
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 179
    .line 180
    move-object v3, v2

    .line 181
    check-cast v3, Lׅ/qr1;

    .line 182
    .line 183
    iget-boolean v0, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 184
    .line 185
    if-eqz v0, :cond_4

    .line 186
    .line 187
    const/4 v0, 0x7

    .line 188
    invoke-static {v3, v0}, Lׅ/bq1;->Q(Lׅ/bq1;I)V

    .line 189
    .line 190
    .line 191
    const/4 v9, 0x0

    .line 192
    const/4 v10, 0x0

    .line 193
    const-string v4, "SettingsHelperAudioOutputs2"

    .line 194
    .line 195
    const/4 v5, 0x0

    .line 196
    const/16 v6, 0xff

    .line 197
    .line 198
    const/4 v7, 0x0

    .line 199
    const/4 v8, 0x0

    .line 200
    invoke-virtual/range {v3 .. v10}, Lׅ/rq1;->V(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 201
    .line 202
    .line 203
    :cond_4
    return-void

    .line 204
    :pswitch_6
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v0, Lׅ/bq1;

    .line 207
    .line 208
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v2, Lׅ/aq1;

    .line 211
    .line 212
    invoke-virtual {v0, v2}, Lׅ/bq1;->L(Lׅ/aq1;)V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :pswitch_7
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 219
    .line 220
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast v2, Lׅ/dp1;

    .line 223
    .line 224
    sget v3, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->F:I

    .line 225
    .line 226
    invoke-virtual {v0}, Lcom/auris/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    if-eqz v3, :cond_5

    .line 231
    .line 232
    goto :goto_2

    .line 233
    :cond_5
    iget-object v3, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->f:Lׅ/oa0;

    .line 234
    .line 235
    if-nez v3, :cond_6

    .line 236
    .line 237
    goto :goto_2

    .line 238
    :cond_6
    iget-boolean v4, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->l:Z

    .line 239
    .line 240
    iget-object v5, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->k:Lׅ/wg;

    .line 241
    .line 242
    iget-object v0, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->E:Lׅ/x8;

    .line 243
    .line 244
    invoke-virtual {v3, v2, v4, v5, v0}, Lׅ/oa0;->X(Lׅ/q;ZLׅ/wg;Landroid/os/Handler;)V

    .line 245
    .line 246
    .line 247
    :goto_2
    return-void

    .line 248
    :pswitch_8
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 249
    .line 250
    check-cast v0, Lׅ/cy0;

    .line 251
    .line 252
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast v2, Landroid/graphics/Typeface;

    .line 255
    .line 256
    invoke-virtual {v0, v2}, Lׅ/cy0;->j(Landroid/graphics/Typeface;)V

    .line 257
    .line 258
    .line 259
    return-void

    .line 260
    :pswitch_9
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 261
    .line 262
    check-cast v0, Landroid/view/View;

    .line 263
    .line 264
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast v2, Landroid/graphics/drawable/Drawable;

    .line 267
    .line 268
    invoke-virtual {v0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 269
    .line 270
    .line 271
    return-void

    .line 272
    :pswitch_a
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast v0, Lׅ/p31;

    .line 275
    .line 276
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 277
    .line 278
    check-cast v2, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 279
    .line 280
    iget-object v0, v0, Lׅ/p31;->B:Landroid/content/Context;

    .line 281
    .line 282
    const v3, 0x7f0d0037

    .line 283
    .line 284
    .line 285
    invoke-static {v0, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    const v3, 0x7f0d0069

    .line 290
    .line 291
    .line 292
    invoke-interface {v0, v3, v5, v6, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    return-void

    .line 296
    :pswitch_b
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 297
    .line 298
    check-cast v0, Lcom/auris/audioplayer/widget/NavExtSettingsTags;

    .line 299
    .line 300
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 301
    .line 302
    check-cast v2, Ljava/lang/String;

    .line 303
    .line 304
    sget v3, Lcom/auris/audioplayer/widget/NavExtSettingsTags;->S:I

    .line 305
    .line 306
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    const v3, 0x7f0d015c

    .line 311
    .line 312
    .line 313
    invoke-static {v0, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    const v3, 0x7f0d03be

    .line 318
    .line 319
    .line 320
    invoke-interface {v0, v3, v6, v6, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 321
    .line 322
    .line 323
    return-void

    .line 324
    :pswitch_c
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 325
    .line 326
    check-cast v0, Lׅ/tr0;

    .line 327
    .line 328
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 329
    .line 330
    check-cast v2, Landroid/graphics/drawable/Drawable;

    .line 331
    .line 332
    iget-boolean v3, v0, Lׅ/tr0;->А:Z

    .line 333
    .line 334
    if-eqz v3, :cond_7

    .line 335
    .line 336
    goto :goto_3

    .line 337
    :cond_7
    iget-boolean v3, v0, Lׅ/tr0;->А:Z

    .line 338
    .line 339
    if-eqz v3, :cond_8

    .line 340
    .line 341
    goto :goto_3

    .line 342
    :cond_8
    if-eqz v2, :cond_9

    .line 343
    .line 344
    sget-object v3, Lcom/auris/audioplayer/widget/MediaRouteButton;->P0:Landroid/util/SparseArray;

    .line 345
    .line 346
    iget v5, v0, Lׅ/tr0;->В:I

    .line 347
    .line 348
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 349
    .line 350
    .line 351
    move-result-object v7

    .line 352
    invoke-virtual {v3, v5, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    :cond_9
    iget-object v0, v0, Lׅ/tr0;->A:Lcom/auris/audioplayer/widget/MediaRouteButton;

    .line 356
    .line 357
    iput-object v4, v0, Lcom/auris/audioplayer/widget/MediaRouteButton;->C0:Lׅ/tr0;

    .line 358
    .line 359
    iput-object v2, v0, Lcom/auris/audioplayer/widget/MediaRouteButton;->D0:Landroid/graphics/drawable/Drawable;

    .line 360
    .line 361
    invoke-virtual {v0, v2, v6}, Lcom/auris/widget/base/FastTextView;->z(Landroid/graphics/drawable/Drawable;I)V

    .line 362
    .line 363
    .line 364
    if-eqz v2, :cond_a

    .line 365
    .line 366
    invoke-virtual {v0, v2}, Lcom/auris/audioplayer/widget/MediaRouteButton;->e0(Landroid/graphics/drawable/Drawable;)V

    .line 367
    .line 368
    .line 369
    :cond_a
    :goto_3
    return-void

    .line 370
    :pswitch_d
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 371
    .line 372
    check-cast v0, Lׅ/vd1;

    .line 373
    .line 374
    iget-object v7, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 375
    .line 376
    move-object v8, v7

    .line 377
    check-cast v8, Lcom/auris/audioplayer/preference/ManageAppWarnPref;

    .line 378
    .line 379
    sget v7, Lcom/auris/audioplayer/preference/ManageAppWarnPref;->m:I

    .line 380
    .line 381
    invoke-virtual {v0}, Lׅ/c1;->get()Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    check-cast v0, Ljava/lang/Integer;

    .line 386
    .line 387
    const v7, 0x240c8400

    .line 388
    .line 389
    .line 390
    if-nez v0, :cond_b

    .line 391
    .line 392
    goto :goto_4

    .line 393
    :cond_b
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 394
    .line 395
    .line 396
    move-result v9

    .line 397
    if-nez v9, :cond_c

    .line 398
    .line 399
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 400
    .line 401
    .line 402
    move-result-wide v2

    .line 403
    int-to-long v6, v7

    .line 404
    add-long/2addr v2, v6

    .line 405
    sget-object v0, Lׅ/b40;->y2:Lׅ/yn0;

    .line 406
    .line 407
    invoke-virtual {v0, v2, v3}, Lׅ/zn0;->у(J)V

    .line 408
    .line 409
    .line 410
    sput-boolean v5, Lׅ/u31;->O:Z

    .line 411
    .line 412
    invoke-virtual {v8}, Lcom/auris/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    if-eqz v0, :cond_17

    .line 417
    .line 418
    invoke-virtual {v0, v8}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 419
    .line 420
    .line 421
    goto/16 :goto_a

    .line 422
    .line 423
    :cond_c
    :goto_4
    if-nez v0, :cond_d

    .line 424
    .line 425
    goto :goto_5

    .line 426
    :cond_d
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 427
    .line 428
    .line 429
    move-result v9

    .line 430
    if-ne v9, v5, :cond_e

    .line 431
    .line 432
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 433
    .line 434
    .line 435
    move-result-wide v2

    .line 436
    int-to-long v6, v7

    .line 437
    add-long/2addr v2, v6

    .line 438
    sget-object v0, Lׅ/b40;->y2:Lׅ/yn0;

    .line 439
    .line 440
    invoke-virtual {v0, v2, v3}, Lׅ/zn0;->у(J)V

    .line 441
    .line 442
    .line 443
    sput-boolean v5, Lׅ/u31;->O:Z

    .line 444
    .line 445
    invoke-virtual {v8}, Lcom/auris/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    if-eqz v0, :cond_17

    .line 450
    .line 451
    invoke-virtual {v0, v8}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 452
    .line 453
    .line 454
    goto/16 :goto_a

    .line 455
    .line 456
    :cond_e
    :goto_5
    if-nez v0, :cond_f

    .line 457
    .line 458
    goto :goto_6

    .line 459
    :cond_f
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 460
    .line 461
    .line 462
    move-result v9

    .line 463
    if-ne v9, v3, :cond_10

    .line 464
    .line 465
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 466
    .line 467
    .line 468
    move-result-wide v2

    .line 469
    int-to-long v6, v7

    .line 470
    add-long/2addr v2, v6

    .line 471
    sget-object v0, Lׅ/b40;->y2:Lׅ/yn0;

    .line 472
    .line 473
    invoke-virtual {v0, v2, v3}, Lׅ/zn0;->у(J)V

    .line 474
    .line 475
    .line 476
    sput-boolean v5, Lׅ/u31;->O:Z

    .line 477
    .line 478
    invoke-virtual {v8}, Lcom/auris/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    if-eqz v0, :cond_17

    .line 483
    .line 484
    invoke-virtual {v0, v8}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 485
    .line 486
    .line 487
    goto/16 :goto_a

    .line 488
    .line 489
    :cond_10
    :goto_6
    if-nez v0, :cond_11

    .line 490
    .line 491
    goto :goto_7

    .line 492
    :cond_11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 493
    .line 494
    .line 495
    move-result v3

    .line 496
    const/4 v7, 0x3

    .line 497
    if-eq v3, v7, :cond_14

    .line 498
    .line 499
    :goto_7
    if-nez v0, :cond_12

    .line 500
    .line 501
    goto :goto_8

    .line 502
    :cond_12
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 503
    .line 504
    .line 505
    move-result v3

    .line 506
    if-eq v3, v2, :cond_14

    .line 507
    .line 508
    :goto_8
    if-nez v0, :cond_13

    .line 509
    .line 510
    goto/16 :goto_a

    .line 511
    .line 512
    :cond_13
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    const/4 v2, 0x5

    .line 517
    if-ne v0, v2, :cond_17

    .line 518
    .line 519
    :cond_14
    :try_start_1
    invoke-virtual {v8}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    const-string v2, "com.auris.audioplayer.unlock"

    .line 528
    .line 529
    invoke-virtual {v0, v2, v6}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 530
    .line 531
    .line 532
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 533
    if-eqz v0, :cond_15

    .line 534
    .line 535
    const/4 v6, 0x1

    .line 536
    goto :goto_9

    .line 537
    :catchall_1
    nop

    .line 538
    :cond_15
    :goto_9
    iput-boolean v5, v8, Lcom/auris/audioplayer/preference/ManageAppWarnPref;->j:Z

    .line 539
    .line 540
    invoke-virtual {v8}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    const v2, 0x7f020535

    .line 545
    .line 546
    .line 547
    invoke-virtual {v0, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    invoke-virtual {v8, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 552
    .line 553
    .line 554
    invoke-virtual {v8}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 555
    .line 556
    .line 557
    move-result-object v0

    .line 558
    const v2, 0x7f020380

    .line 559
    .line 560
    .line 561
    invoke-virtual {v0, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 562
    .line 563
    .line 564
    move-result-object v0

    .line 565
    invoke-virtual {v8, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 566
    .line 567
    .line 568
    const v0, 0x7f080034

    .line 569
    .line 570
    .line 571
    invoke-virtual {v8, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 572
    .line 573
    .line 574
    invoke-virtual {v8}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 575
    .line 576
    .line 577
    move-result-object v0

    .line 578
    const v2, 0x7f0801b1

    .line 579
    .line 580
    .line 581
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 582
    .line 583
    .line 584
    move-result-object v11

    .line 585
    if-eqz v6, :cond_16

    .line 586
    .line 587
    invoke-virtual {v8}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    const v2, 0x7f08005c

    .line 592
    .line 593
    .line 594
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v4

    .line 598
    :cond_16
    move-object v13, v4

    .line 599
    invoke-virtual {v8}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 600
    .line 601
    .line 602
    move-result-object v0

    .line 603
    const v2, 0x7f0801b2

    .line 604
    .line 605
    .line 606
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v14

    .line 610
    invoke-virtual {v8}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    const v2, 0x7f0807b4

    .line 615
    .line 616
    .line 617
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object v15

    .line 621
    const/16 v19, 0x380

    .line 622
    .line 623
    const/16 v20, 0x0

    .line 624
    .line 625
    const/4 v9, 0x0

    .line 626
    const/4 v10, 0x0

    .line 627
    const/4 v12, 0x0

    .line 628
    const/16 v16, 0x0

    .line 629
    .line 630
    const/16 v17, 0x0

    .line 631
    .line 632
    const/16 v18, 0x0

    .line 633
    .line 634
    invoke-static/range {v8 .. v20}, Lcom/auris/audioplayer/preference/RawTextPreference;->setLines$default(Lcom/auris/audioplayer/preference/RawTextPreference;ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Object;)V

    .line 635
    .line 636
    .line 637
    new-instance v0, Lׅ/vp0;

    .line 638
    .line 639
    invoke-direct {v0, v8, v6}, Lׅ/vp0;-><init>(Lcom/auris/audioplayer/preference/ManageAppWarnPref;Z)V

    .line 640
    .line 641
    .line 642
    invoke-virtual {v8, v0}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 643
    .line 644
    .line 645
    :cond_17
    :goto_a
    return-void

    .line 646
    :pswitch_e
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 647
    .line 648
    check-cast v0, Lcom/auris/widget/player/LoadableDraggableButtonsBehavior;

    .line 649
    .line 650
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 651
    .line 652
    check-cast v2, Lcom/auris/widget/base/Shim;

    .line 653
    .line 654
    iget-object v0, v0, Lcom/auris/widget/player/LoadableDraggableButtonsBehavior;->о:Lcom/auris/widget/base/SceneFastLayout;

    .line 655
    .line 656
    if-eqz v0, :cond_18

    .line 657
    .line 658
    iget-object v0, v0, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 659
    .line 660
    if-eqz v0, :cond_18

    .line 661
    .line 662
    const/high16 v3, 0x3e800000    # 0.25f

    .line 663
    .line 664
    invoke-static {v3, v5}, Lcom/auris/widget/player/AnimTimeHelper;->calcAnimTime(FZ)F

    .line 665
    .line 666
    .line 667
    move-result v3

    .line 668
    const v5, 0x7f0d0726

    .line 669
    .line 670
    .line 671
    invoke-virtual {v0, v5, v3, v6, v4}, Lׅ/do1;->X(IFZLׅ/sn1;)Z

    .line 672
    .line 673
    .line 674
    :cond_18
    new-instance v0, Lׅ/i4;

    .line 675
    .line 676
    const/high16 v3, 0x3f800000    # 1.0f

    .line 677
    .line 678
    invoke-direct {v0, v2, v3, v4}, Lׅ/i4;-><init>(Landroid/view/View;FLkotlin/jvm/functions/Function0;)V

    .line 679
    .line 680
    .line 681
    const-wide/16 v2, 0xfa

    .line 682
    .line 683
    long-to-int v3, v2

    .line 684
    invoke-static {v3}, Lcom/auris/widget/player/AnimTimeHelper;->В(I)I

    .line 685
    .line 686
    .line 687
    move-result v2

    .line 688
    int-to-long v2, v2

    .line 689
    invoke-virtual {v0, v2, v3}, Lׅ/h5;->X(J)V

    .line 690
    .line 691
    .line 692
    return-void

    .line 693
    :pswitch_f
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 694
    .line 695
    check-cast v0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;

    .line 696
    .line 697
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 698
    .line 699
    check-cast v2, Landroid/app/job/JobParameters;

    .line 700
    .line 701
    sget v3, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;->B:I

    .line 702
    .line 703
    invoke-virtual {v0, v2, v6}, Landroid/app/job/JobService;->jobFinished(Landroid/app/job/JobParameters;Z)V

    .line 704
    .line 705
    .line 706
    return-void

    .line 707
    :pswitch_10
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 708
    .line 709
    move-object v3, v0

    .line 710
    check-cast v3, Lׅ/cf0;

    .line 711
    .line 712
    iget-object v0, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 713
    .line 714
    move-object v8, v0

    .line 715
    check-cast v8, Landroid/net/Uri;

    .line 716
    .line 717
    iget-object v7, v3, Lׅ/cf0;->x:Lׅ/hf0;

    .line 718
    .line 719
    iget-object v9, v3, Lׅ/cf0;->y:Landroid/os/Handler;

    .line 720
    .line 721
    iget-object v10, v7, Lׅ/d30;->В:Lׅ/f30;

    .line 722
    .line 723
    iget-object v11, v7, Lׅ/d30;->B:Landroid/content/Context;

    .line 724
    .line 725
    sget-object v0, Lׅ/aj0;->H:Lׅ/pg0;

    .line 726
    .line 727
    iget v0, v0, Lׅ/qg0;->А:I

    .line 728
    .line 729
    const/16 v12, 0x110

    .line 730
    .line 731
    const-string v13, "ImporterImpl"

    .line 732
    .line 733
    if-eq v0, v12, :cond_19

    .line 734
    .line 735
    const/16 v12, 0x111

    .line 736
    .line 737
    if-eq v0, v12, :cond_19

    .line 738
    .line 739
    const v0, 0x7f080239

    .line 740
    .line 741
    .line 742
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 743
    .line 744
    .line 745
    move-result-object v6

    .line 746
    invoke-virtual {v10, v11, v6}, Lׅ/f30;->В(Landroid/content/Context;Ljava/lang/String;)V

    .line 747
    .line 748
    .line 749
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 750
    .line 751
    .line 752
    move-result-object v0

    .line 753
    invoke-static {v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 754
    .line 755
    .line 756
    move-object/from16 v16, v3

    .line 757
    .line 758
    move-object/from16 v20, v9

    .line 759
    .line 760
    goto/16 :goto_13

    .line 761
    .line 762
    :cond_19
    :try_start_2
    new-instance v0, Lׅ/s;

    .line 763
    .line 764
    invoke-direct {v0}, Lׅ/s;-><init>()V

    .line 765
    .line 766
    .line 767
    invoke-virtual {v0, v6}, Lׅ/s;->m(Z)V

    .line 768
    .line 769
    .line 770
    new-instance v14, Lkotlin/jvm/internal/Ref$IntRef;

    .line 771
    .line 772
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 773
    .line 774
    .line 775
    new-instance v15, Lkotlin/jvm/internal/Ref$IntRef;

    .line 776
    .line 777
    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    .line 778
    .line 779
    .line 780
    new-instance v17, Lkotlin/jvm/internal/Ref$IntRef;

    .line 781
    .line 782
    invoke-direct/range {v17 .. v17}, Ljava/lang/Object;-><init>()V

    .line 783
    .line 784
    .line 785
    new-instance v16, Lkotlin/jvm/internal/Ref$IntRef;

    .line 786
    .line 787
    invoke-direct/range {v16 .. v16}, Ljava/lang/Object;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_d

    .line 788
    .line 789
    .line 790
    move-object v6, v10

    .line 791
    :try_start_3
    new-instance v10, Lkotlin/jvm/internal/Ref$IntRef;

    .line 792
    .line 793
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_c

    .line 794
    .line 795
    .line 796
    move-object v12, v11

    .line 797
    :try_start_4
    new-instance v11, Lkotlin/jvm/internal/Ref$IntRef;

    .line 798
    .line 799
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_b

    .line 800
    .line 801
    .line 802
    move-object/from16 v18, v12

    .line 803
    .line 804
    :try_start_5
    new-instance v12, Lkotlin/jvm/internal/Ref$IntRef;

    .line 805
    .line 806
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_a

    .line 807
    .line 808
    .line 809
    move-object/from16 v19, v18

    .line 810
    .line 811
    :try_start_6
    new-instance v18, Lkotlin/jvm/internal/Ref$IntRef;

    .line 812
    .line 813
    invoke-direct/range {v18 .. v18}, Ljava/lang/Object;-><init>()V

    .line 814
    .line 815
    .line 816
    new-instance v21, Lkotlin/jvm/internal/Ref$IntRef;

    .line 817
    .line 818
    invoke-direct/range {v21 .. v21}, Ljava/lang/Object;-><init>()V

    .line 819
    .line 820
    .line 821
    new-instance v22, Lkotlin/jvm/internal/Ref$IntRef;

    .line 822
    .line 823
    invoke-direct/range {v22 .. v22}, Ljava/lang/Object;-><init>()V

    .line 824
    .line 825
    .line 826
    new-instance v23, Lkotlin/jvm/internal/Ref$IntRef;

    .line 827
    .line 828
    invoke-direct/range {v23 .. v23}, Ljava/lang/Object;-><init>()V

    .line 829
    .line 830
    .line 831
    new-instance v24, Lkotlin/jvm/internal/Ref$IntRef;

    .line 832
    .line 833
    invoke-direct/range {v24 .. v24}, Ljava/lang/Object;-><init>()V

    .line 834
    .line 835
    .line 836
    new-instance v25, Lkotlin/jvm/internal/Ref$IntRef;

    .line 837
    .line 838
    invoke-direct/range {v25 .. v25}, Ljava/lang/Object;-><init>()V

    .line 839
    .line 840
    .line 841
    new-instance v4, Lkotlin/jvm/internal/Ref$IntRef;

    .line 842
    .line 843
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_9

    .line 844
    .line 845
    .line 846
    move-object/from16 v20, v9

    .line 847
    .line 848
    :try_start_7
    new-instance v9, Lׅ/df0;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_8

    .line 849
    .line 850
    move-object/from16 v26, v13

    .line 851
    .line 852
    move-object/from16 v2, v19

    .line 853
    .line 854
    move-object v13, v7

    .line 855
    move-object v7, v6

    .line 856
    move-object/from16 v6, v20

    .line 857
    .line 858
    :try_start_8
    invoke-direct/range {v9 .. v18}, Lׅ/df0;-><init>(Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lׅ/hf0;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;)V

    .line 859
    .line 860
    .line 861
    move-object/from16 v14, v17

    .line 862
    .line 863
    new-instance v20, Lׅ/ef0;

    .line 864
    .line 865
    invoke-direct/range {v20 .. v25}, Lׅ/ef0;-><init>(Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    .line 866
    .line 867
    .line 868
    move-object/from16 v27, v21

    .line 869
    .line 870
    move-object/from16 v28, v22

    .line 871
    .line 872
    move-object/from16 v29, v23

    .line 873
    .line 874
    move-object/from16 v30, v24

    .line 875
    .line 876
    move-object/from16 v31, v25

    .line 877
    .line 878
    move-object/from16 v17, v7

    .line 879
    .line 880
    :try_start_9
    new-instance v7, Lׅ/jn;

    .line 881
    .line 882
    invoke-direct {v7, v13, v5, v4}, Lׅ/jn;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 883
    .line 884
    .line 885
    move-object/from16 v21, v11

    .line 886
    .line 887
    move-object v11, v9

    .line 888
    const/4 v9, 0x0

    .line 889
    move-object/from16 v22, v10

    .line 890
    .line 891
    const/4 v10, 0x0

    .line 892
    move-object v1, v13

    .line 893
    move-object v13, v7

    .line 894
    move-object v7, v1

    .line 895
    move-object/from16 v1, v16

    .line 896
    .line 897
    move-object/from16 v5, v18

    .line 898
    .line 899
    move-object/from16 v18, v2

    .line 900
    .line 901
    move-object/from16 v16, v3

    .line 902
    .line 903
    move-object v2, v12

    .line 904
    move-object/from16 v12, v20

    .line 905
    .line 906
    move-object/from16 v3, v21

    .line 907
    .line 908
    move-object/from16 v20, v6

    .line 909
    .line 910
    move-object/from16 v6, v22

    .line 911
    .line 912
    :try_start_a
    invoke-virtual/range {v7 .. v13}, Lׅ/hf0;->X(Landroid/net/Uri;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 913
    .line 914
    .line 915
    move-object v13, v7

    .line 916
    :try_start_b
    iget-object v7, v0, Lׅ/s;->х:Ljava/lang/Object;

    .line 917
    .line 918
    check-cast v7, Lׅ/w20;

    .line 919
    .line 920
    iget v1, v1, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 921
    .line 922
    invoke-virtual {v7, v1}, Lׅ/w20;->B(I)V

    .line 923
    .line 924
    .line 925
    iget-object v1, v0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 926
    .line 927
    check-cast v1, Lׅ/w20;

    .line 928
    .line 929
    iget v5, v5, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 930
    .line 931
    invoke-virtual {v1, v5}, Lׅ/w20;->B(I)V

    .line 932
    .line 933
    .line 934
    iget-object v1, v0, Lׅ/s;->y:Ljava/lang/Object;

    .line 935
    .line 936
    check-cast v1, Lׅ/w20;

    .line 937
    .line 938
    iget v5, v15, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 939
    .line 940
    invoke-virtual {v1, v5}, Lׅ/w20;->B(I)V

    .line 941
    .line 942
    .line 943
    iget-object v1, v0, Lׅ/s;->x:Ljava/lang/Object;

    .line 944
    .line 945
    check-cast v1, Lׅ/w20;

    .line 946
    .line 947
    iget v5, v6, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 948
    .line 949
    invoke-virtual {v1, v5}, Lׅ/w20;->B(I)V

    .line 950
    .line 951
    .line 952
    iget-object v1, v0, Lׅ/s;->у:Ljava/lang/Object;

    .line 953
    .line 954
    check-cast v1, Lׅ/w20;

    .line 955
    .line 956
    iget v5, v14, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 957
    .line 958
    invoke-virtual {v1, v5}, Lׅ/w20;->B(I)V

    .line 959
    .line 960
    .line 961
    iget-object v1, v0, Lׅ/s;->А:Ljava/lang/Object;

    .line 962
    .line 963
    check-cast v1, Lׅ/w20;

    .line 964
    .line 965
    iget v3, v3, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 966
    .line 967
    invoke-virtual {v1, v3}, Lׅ/w20;->B(I)V

    .line 968
    .line 969
    .line 970
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 971
    .line 972
    check-cast v1, Lׅ/w20;

    .line 973
    .line 974
    iget v2, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 975
    .line 976
    invoke-virtual {v1, v2}, Lׅ/w20;->B(I)V

    .line 977
    .line 978
    .line 979
    iget-object v1, v0, Lׅ/s;->К:Ljava/lang/Object;

    .line 980
    .line 981
    check-cast v1, Lׅ/w20;

    .line 982
    .line 983
    iget v2, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 984
    .line 985
    invoke-virtual {v1, v2}, Lׅ/w20;->B(I)V

    .line 986
    .line 987
    .line 988
    iget-object v1, v0, Lׅ/s;->K:Ljava/lang/Object;

    .line 989
    .line 990
    check-cast v1, Lׅ/w20;

    .line 991
    .line 992
    move-object/from16 v2, v27

    .line 993
    .line 994
    iget v2, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 995
    .line 996
    invoke-virtual {v1, v2}, Lׅ/w20;->B(I)V

    .line 997
    .line 998
    .line 999
    iget-object v1, v0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 1000
    .line 1001
    check-cast v1, Lׅ/w20;

    .line 1002
    .line 1003
    move-object/from16 v2, v28

    .line 1004
    .line 1005
    iget v2, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 1006
    .line 1007
    invoke-virtual {v1, v2}, Lׅ/w20;->B(I)V

    .line 1008
    .line 1009
    .line 1010
    iget-object v1, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 1011
    .line 1012
    check-cast v1, Lׅ/w20;

    .line 1013
    .line 1014
    move-object/from16 v2, v29

    .line 1015
    .line 1016
    iget v2, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 1017
    .line 1018
    invoke-virtual {v1, v2}, Lׅ/w20;->B(I)V

    .line 1019
    .line 1020
    .line 1021
    iget-object v1, v0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 1022
    .line 1023
    check-cast v1, Lׅ/w20;

    .line 1024
    .line 1025
    move-object/from16 v2, v30

    .line 1026
    .line 1027
    iget v2, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 1028
    .line 1029
    invoke-virtual {v1, v2}, Lׅ/w20;->B(I)V

    .line 1030
    .line 1031
    .line 1032
    iget-object v1, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 1033
    .line 1034
    check-cast v1, Lׅ/w20;

    .line 1035
    .line 1036
    move-object/from16 v2, v31

    .line 1037
    .line 1038
    iget v2, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 1039
    .line 1040
    invoke-virtual {v1, v2}, Lׅ/w20;->B(I)V

    .line 1041
    .line 1042
    .line 1043
    invoke-virtual {v0}, Lׅ/s;->A()Z

    .line 1044
    .line 1045
    .line 1046
    move-result v1

    .line 1047
    if-nez v1, :cond_1a

    .line 1048
    .line 1049
    const-string v0, "FAIL step1 !options"
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 1050
    .line 1051
    move-object/from16 v1, v26

    .line 1052
    .line 1053
    :try_start_c
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1054
    .line 1055
    .line 1056
    invoke-virtual {v13, v8}, Lׅ/d30;->В(Landroid/net/Uri;)Ljava/lang/String;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 1060
    move-object/from16 v6, v17

    .line 1061
    .line 1062
    move-object/from16 v2, v18

    .line 1063
    .line 1064
    :try_start_d
    invoke-virtual {v6, v2, v0}, Lׅ/f30;->В(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 1065
    .line 1066
    .line 1067
    :goto_b
    const/4 v4, 0x0

    .line 1068
    goto/16 :goto_13

    .line 1069
    .line 1070
    :catchall_2
    move-exception v0

    .line 1071
    goto/16 :goto_12

    .line 1072
    .line 1073
    :catchall_3
    move-exception v0

    .line 1074
    move-object/from16 v6, v17

    .line 1075
    .line 1076
    move-object/from16 v2, v18

    .line 1077
    .line 1078
    goto/16 :goto_12

    .line 1079
    .line 1080
    :catchall_4
    move-exception v0

    .line 1081
    :goto_c
    move-object/from16 v6, v17

    .line 1082
    .line 1083
    move-object/from16 v2, v18

    .line 1084
    .line 1085
    :goto_d
    move-object/from16 v1, v26

    .line 1086
    .line 1087
    goto :goto_12

    .line 1088
    :cond_1a
    move-object v4, v0

    .line 1089
    goto/16 :goto_13

    .line 1090
    .line 1091
    :catchall_5
    move-exception v0

    .line 1092
    move-object v13, v7

    .line 1093
    goto :goto_c

    .line 1094
    :catchall_6
    move-exception v0

    .line 1095
    move-object/from16 v16, v3

    .line 1096
    .line 1097
    move-object/from16 v20, v6

    .line 1098
    .line 1099
    move-object/from16 v6, v17

    .line 1100
    .line 1101
    goto :goto_d

    .line 1102
    :catchall_7
    move-exception v0

    .line 1103
    move-object/from16 v16, v3

    .line 1104
    .line 1105
    move-object/from16 v20, v6

    .line 1106
    .line 1107
    move-object v6, v7

    .line 1108
    goto :goto_d

    .line 1109
    :catchall_8
    move-exception v0

    .line 1110
    move-object/from16 v16, v3

    .line 1111
    .line 1112
    :goto_e
    move-object v1, v13

    .line 1113
    move-object/from16 v2, v19

    .line 1114
    .line 1115
    :goto_f
    move-object v13, v7

    .line 1116
    goto :goto_12

    .line 1117
    :catchall_9
    move-exception v0

    .line 1118
    move-object/from16 v16, v3

    .line 1119
    .line 1120
    move-object/from16 v20, v9

    .line 1121
    .line 1122
    goto :goto_e

    .line 1123
    :catchall_a
    move-exception v0

    .line 1124
    move-object/from16 v16, v3

    .line 1125
    .line 1126
    move-object/from16 v20, v9

    .line 1127
    .line 1128
    move-object v1, v13

    .line 1129
    move-object/from16 v2, v18

    .line 1130
    .line 1131
    goto :goto_f

    .line 1132
    :catchall_b
    move-exception v0

    .line 1133
    move-object/from16 v16, v3

    .line 1134
    .line 1135
    move-object/from16 v20, v9

    .line 1136
    .line 1137
    move-object v2, v12

    .line 1138
    :goto_10
    move-object v1, v13

    .line 1139
    goto :goto_f

    .line 1140
    :catchall_c
    move-exception v0

    .line 1141
    move-object/from16 v16, v3

    .line 1142
    .line 1143
    move-object/from16 v20, v9

    .line 1144
    .line 1145
    :goto_11
    move-object v2, v11

    .line 1146
    goto :goto_10

    .line 1147
    :catchall_d
    move-exception v0

    .line 1148
    move-object/from16 v16, v3

    .line 1149
    .line 1150
    move-object/from16 v20, v9

    .line 1151
    .line 1152
    move-object v6, v10

    .line 1153
    goto :goto_11

    .line 1154
    :goto_12
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v3

    .line 1158
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1159
    .line 1160
    const-string v5, "FAIL step1 due to "

    .line 1161
    .line 1162
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1163
    .line 1164
    .line 1165
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1166
    .line 1167
    .line 1168
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v3

    .line 1172
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1173
    .line 1174
    .line 1175
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v0

    .line 1179
    if-nez v0, :cond_1b

    .line 1180
    .line 1181
    invoke-virtual {v13, v8}, Lׅ/d30;->В(Landroid/net/Uri;)Ljava/lang/String;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v0

    .line 1185
    :cond_1b
    invoke-virtual {v6, v2, v0}, Lׅ/f30;->В(Landroid/content/Context;Ljava/lang/String;)V

    .line 1186
    .line 1187
    .line 1188
    goto :goto_b

    .line 1189
    :goto_13
    if-eqz v4, :cond_1c

    .line 1190
    .line 1191
    new-instance v0, Lׅ/ze0;

    .line 1192
    .line 1193
    move-object/from16 v1, v16

    .line 1194
    .line 1195
    const/4 v2, 0x1

    .line 1196
    invoke-direct {v0, v1, v8, v4, v2}, Lׅ/ze0;-><init>(Lׅ/cf0;Landroid/net/Uri;Lׅ/s;I)V

    .line 1197
    .line 1198
    .line 1199
    move-object/from16 v6, v20

    .line 1200
    .line 1201
    invoke-virtual {v6, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1202
    .line 1203
    .line 1204
    new-instance v0, Lׅ/u70;

    .line 1205
    .line 1206
    const/4 v2, 0x4

    .line 1207
    invoke-direct {v0, v2, v1}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 1208
    .line 1209
    .line 1210
    const-wide/16 v1, 0xc8

    .line 1211
    .line 1212
    invoke-virtual {v6, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1213
    .line 1214
    .line 1215
    :cond_1c
    return-void

    .line 1216
    :pswitch_11
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1217
    .line 1218
    check-cast v0, Lׅ/ke0;

    .line 1219
    .line 1220
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1221
    .line 1222
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 1223
    .line 1224
    iget-boolean v3, v0, Lׅ/ke0;->A:Z

    .line 1225
    .line 1226
    if-nez v3, :cond_1d

    .line 1227
    .line 1228
    iget-object v0, v0, Lׅ/ke0;->А:Landroid/os/IBinder;

    .line 1229
    .line 1230
    if-eqz v0, :cond_1d

    .line 1231
    .line 1232
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1233
    .line 1234
    .line 1235
    :cond_1d
    return-void

    .line 1236
    :pswitch_12
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1237
    .line 1238
    check-cast v0, Lׅ/f30;

    .line 1239
    .line 1240
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1241
    .line 1242
    check-cast v2, Ljava/lang/String;

    .line 1243
    .line 1244
    iget-object v0, v0, Lׅ/f30;->В:Lkotlin/jvm/functions/Function0;

    .line 1245
    .line 1246
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1247
    .line 1248
    .line 1249
    move-result-object v0

    .line 1250
    check-cast v0, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 1251
    .line 1252
    if-eqz v0, :cond_1e

    .line 1253
    .line 1254
    invoke-virtual {v0, v2}, Lcom/auris/widget/app/PseudoAlertDialog;->toProgress(Ljava/lang/String;)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 1255
    .line 1256
    .line 1257
    :cond_1e
    return-void

    .line 1258
    :pswitch_13
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1259
    .line 1260
    check-cast v0, Lcom/auris/audioplayer/preference/EditableButtonsRestorePrefBase;

    .line 1261
    .line 1262
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1263
    .line 1264
    check-cast v2, Landroid/content/DialogInterface;

    .line 1265
    .line 1266
    sget v3, Lcom/auris/audioplayer/preference/EditableButtonsRestorePrefBase;->h:I

    .line 1267
    .line 1268
    sget-object v3, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 1269
    .line 1270
    invoke-virtual {v3}, Lׅ/y40;->H()Ljava/util/LinkedHashMap;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v4

    .line 1274
    invoke-virtual {v0, v4}, Lcom/auris/audioplayer/preference/EditableButtonsRestorePrefBase;->restore(Ljava/util/Map;)V

    .line 1275
    .line 1276
    .line 1277
    invoke-virtual {v3, v6}, Lׅ/y40;->С(Z)V

    .line 1278
    .line 1279
    .line 1280
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 1281
    .line 1282
    .line 1283
    move-result-object v0

    .line 1284
    invoke-static {v0}, Lׅ/y02;->В(Landroid/content/Context;)Lׅ/y02;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v0

    .line 1288
    invoke-virtual {v0}, Lׅ/y02;->х()V

    .line 1289
    .line 1290
    .line 1291
    const-string v0, "null cannot be cast to non-null type com.auris.widget.app.PseudoAlertDialog"

    .line 1292
    .line 1293
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1294
    .line 1295
    .line 1296
    check-cast v2, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 1297
    .line 1298
    const v0, 0x7f0801b7

    .line 1299
    .line 1300
    .line 1301
    invoke-virtual {v2, v0}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(I)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 1302
    .line 1303
    .line 1304
    return-void

    .line 1305
    :pswitch_14
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1306
    .line 1307
    check-cast v0, Landroid/view/View;

    .line 1308
    .line 1309
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1310
    .line 1311
    check-cast v2, Landroid/graphics/Rect;

    .line 1312
    .line 1313
    invoke-static {v2, v0}, Lׅ/u80;->X(Landroid/graphics/Rect;Landroid/view/View;)V

    .line 1314
    .line 1315
    .line 1316
    return-void

    .line 1317
    :pswitch_15
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1318
    .line 1319
    check-cast v0, Lׅ/ow1;

    .line 1320
    .line 1321
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1322
    .line 1323
    check-cast v2, Lׅ/ow1;

    .line 1324
    .line 1325
    iget-object v0, v0, Lׅ/ow1;->А:Landroidx/fragment/app/B;

    .line 1326
    .line 1327
    iget-object v2, v2, Lׅ/ow1;->А:Landroidx/fragment/app/B;

    .line 1328
    .line 1329
    sget-object v3, Lׅ/n80;->В:Lׅ/s80;

    .line 1330
    .line 1331
    const-string v3, "inFragment"

    .line 1332
    .line 1333
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1334
    .line 1335
    .line 1336
    const-string v0, "outFragment"

    .line 1337
    .line 1338
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1339
    .line 1340
    .line 1341
    return-void

    .line 1342
    :pswitch_16
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1343
    .line 1344
    check-cast v0, Lׅ/ow1;

    .line 1345
    .line 1346
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1347
    .line 1348
    check-cast v2, Lׅ/bu;

    .line 1349
    .line 1350
    const-string v4, "$operation"

    .line 1351
    .line 1352
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1353
    .line 1354
    .line 1355
    const-string v4, "this$0"

    .line 1356
    .line 1357
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1358
    .line 1359
    .line 1360
    invoke-static {v3}, Landroidx/fragment/app/A;->l(I)Z

    .line 1361
    .line 1362
    .line 1363
    move-result v3

    .line 1364
    if-eqz v3, :cond_1f

    .line 1365
    .line 1366
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1367
    .line 1368
    const-string v4, "Transition for operation "

    .line 1369
    .line 1370
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1371
    .line 1372
    .line 1373
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1374
    .line 1375
    .line 1376
    const-string v4, " has completed"

    .line 1377
    .line 1378
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1379
    .line 1380
    .line 1381
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v3

    .line 1385
    const-string v4, "FragmentManager"

    .line 1386
    .line 1387
    invoke-static {v4, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1388
    .line 1389
    .line 1390
    :cond_1f
    invoke-virtual {v0, v2}, Lׅ/ow1;->А(Lׅ/nw1;)V

    .line 1391
    .line 1392
    .line 1393
    return-void

    .line 1394
    :pswitch_17
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1395
    .line 1396
    check-cast v0, Lׅ/yn1;

    .line 1397
    .line 1398
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1399
    .line 1400
    check-cast v2, Lcom/auris/audioplayer/preference/BuyPrefBase;

    .line 1401
    .line 1402
    sget v3, Lcom/auris/audioplayer/preference/BuyPrefBase;->v:I

    .line 1403
    .line 1404
    move-object v3, v0

    .line 1405
    check-cast v3, Lׅ/do1;

    .line 1406
    .line 1407
    iget-object v4, v3, Lׅ/do1;->P:Landroid/view/ViewGroup;

    .line 1408
    .line 1409
    invoke-virtual {v4}, Landroid/view/View;->isAttachedToWindow()Z

    .line 1410
    .line 1411
    .line 1412
    move-result v4

    .line 1413
    if-eqz v4, :cond_20

    .line 1414
    .line 1415
    iput-boolean v6, v2, Lcom/auris/audioplayer/preference/BuyPrefBase;->l:Z

    .line 1416
    .line 1417
    const v2, 0x7f0d03a4

    .line 1418
    .line 1419
    .line 1420
    filled-new-array {v2}, [I

    .line 1421
    .line 1422
    .line 1423
    move-result-object v2

    .line 1424
    new-instance v4, Lׅ/X;

    .line 1425
    .line 1426
    const/4 v5, 0x1

    .line 1427
    invoke-direct {v4, v5, v0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 1428
    .line 1429
    .line 1430
    const v0, 0x3f0ccccd    # 0.55f

    .line 1431
    .line 1432
    .line 1433
    invoke-virtual {v3, v2, v0, v4}, Lׅ/do1;->y([IFLׅ/X;)V

    .line 1434
    .line 1435
    .line 1436
    :cond_20
    return-void

    .line 1437
    :pswitch_18
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1438
    .line 1439
    check-cast v0, Landroid/content/Context;

    .line 1440
    .line 1441
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1442
    .line 1443
    check-cast v2, Ljava/lang/String;

    .line 1444
    .line 1445
    const v3, 0x7f0d015d

    .line 1446
    .line 1447
    .line 1448
    invoke-static {v0, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1449
    .line 1450
    .line 1451
    move-result-object v0

    .line 1452
    const v3, 0x7f0d0056

    .line 1453
    .line 1454
    .line 1455
    invoke-interface {v0, v3, v6, v6, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1456
    .line 1457
    .line 1458
    return-void

    .line 1459
    :pswitch_19
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1460
    .line 1461
    check-cast v0, Lׅ/tq0;

    .line 1462
    .line 1463
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1464
    .line 1465
    check-cast v2, Ljava/util/ArrayList;

    .line 1466
    .line 1467
    invoke-virtual {v0, v2}, Lׅ/ar0;->A(Ljava/lang/Object;)V

    .line 1468
    .line 1469
    .line 1470
    return-void

    .line 1471
    :pswitch_1a
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1472
    .line 1473
    check-cast v0, Lcom/auris/audioplayer/data/external/BrowserService;

    .line 1474
    .line 1475
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1476
    .line 1477
    check-cast v2, Lׅ/ar0;

    .line 1478
    .line 1479
    iget-object v3, v0, Lcom/auris/audioplayer/data/external/BrowserService;->b:Lׅ/ar0;

    .line 1480
    .line 1481
    if-eqz v3, :cond_21

    .line 1482
    .line 1483
    const/4 v3, 0x0

    .line 1484
    invoke-virtual {v0, v2, v3}, Lcom/auris/audioplayer/data/external/BrowserService;->K(Lׅ/ar0;Lׅ/z22;)V

    .line 1485
    .line 1486
    .line 1487
    iput-object v3, v0, Lcom/auris/audioplayer/data/external/BrowserService;->b:Lׅ/ar0;

    .line 1488
    .line 1489
    :cond_21
    return-void

    .line 1490
    :pswitch_1b
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1491
    .line 1492
    check-cast v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 1493
    .line 1494
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1495
    .line 1496
    check-cast v2, Landroid/content/Intent;

    .line 1497
    .line 1498
    sget v3, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m0:I

    .line 1499
    .line 1500
    invoke-virtual {v0, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 1501
    .line 1502
    .line 1503
    return-void

    .line 1504
    :pswitch_1c
    iget-object v0, v1, Lׅ/ka;->A:Ljava/lang/Object;

    .line 1505
    .line 1506
    check-cast v0, Lׅ/ma;

    .line 1507
    .line 1508
    iget-object v2, v1, Lׅ/ka;->X:Ljava/lang/Object;

    .line 1509
    .line 1510
    check-cast v2, Landroid/net/Uri;

    .line 1511
    .line 1512
    invoke-static {v0, v2}, Lׅ/ma;->A(Lׅ/ma;Landroid/net/Uri;)V

    .line 1513
    .line 1514
    .line 1515
    return-void

    .line 1516
    nop

    .line 1517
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
