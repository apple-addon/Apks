.class public final synthetic Lׅ/m;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/m;->B:I

    iput-object p1, p0, Lׅ/m;->A:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/m;->X:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/m;->x:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/ot;Lׅ/ob;Lׅ/qx0;Lׅ/fb;)V
    .locals 0

    .line 2
    const/4 p3, 0x2

    iput p3, p0, Lׅ/m;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/m;->A:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/m;->X:Ljava/lang/Object;

    iput-object p4, p0, Lׅ/m;->x:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>([Landroid/os/ParcelFileDescriptor;Landroid/net/Uri;Lkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 1

    .line 3
    const/16 v0, 0xb

    iput v0, p0, Lׅ/m;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/m;->X:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/m;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/m;->x:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/m;->B:I

    .line 4
    .line 5
    const v2, 0x7f0803e3

    .line 6
    .line 7
    .line 8
    const v3, 0x7f010564

    .line 9
    .line 10
    .line 11
    const/16 v4, 0x7d0

    .line 12
    .line 13
    const/4 v5, 0x2

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v7, 0x1

    .line 16
    const/4 v8, 0x0

    .line 17
    packed-switch v0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lru/rustore/sdk/imaging/model/ImageRequest;

    .line 23
    .line 24
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, Lru/rustore/sdk/imaging/internal/i;

    .line 27
    .line 28
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v3, Landroid/graphics/Bitmap;

    .line 31
    .line 32
    invoke-static {v0, v2, v3}, Lru/rustore/sdk/imaging/internal/i;->a(Lru/rustore/sdk/imaging/model/ImageRequest;Lru/rustore/sdk/imaging/internal/i;Landroid/graphics/Bitmap;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_0
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lru/rustore/sdk/imaging/internal/h;

    .line 39
    .line 40
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v2, Lru/rustore/sdk/imaging/model/ImageRequest;

    .line 43
    .line 44
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v3, Lru/rustore/sdk/imaging/internal/a;

    .line 47
    .line 48
    invoke-static {v0, v2, v3}, Lru/rustore/sdk/imaging/internal/h;->a(Lru/rustore/sdk/imaging/internal/h;Lru/rustore/sdk/imaging/model/ImageRequest;Lru/rustore/sdk/imaging/internal/a;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :pswitch_1
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Landroid/view/ViewGroup;

    .line 55
    .line 56
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v2, Landroid/view/animation/DecelerateInterpolator;

    .line 59
    .line 60
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v3, Lcom/auris/audioplayer/preference/UberLevelPref;

    .line 63
    .line 64
    sget v4, Lcom/auris/audioplayer/preference/UberLevelPref;->l:I

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_3

    .line 71
    .line 72
    const v4, 0x1020010

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-eqz v0, :cond_3

    .line 80
    .line 81
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    instance-of v5, v4, Landroid/view/ViewGroup;

    .line 86
    .line 87
    if-eqz v5, :cond_0

    .line 88
    .line 89
    check-cast v4, Landroid/view/ViewGroup;

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    move-object v4, v6

    .line 93
    :goto_0
    if-eqz v4, :cond_2

    .line 94
    .line 95
    invoke-virtual {v4, v8}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v4, v8}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    instance-of v5, v4, Landroid/view/ViewGroup;

    .line 106
    .line 107
    if-eqz v5, :cond_1

    .line 108
    .line 109
    move-object v6, v4

    .line 110
    check-cast v6, Landroid/view/ViewGroup;

    .line 111
    .line 112
    :cond_1
    if-eqz v6, :cond_2

    .line 113
    .line 114
    invoke-virtual {v6, v8}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v6, v8}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 118
    .line 119
    .line 120
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-virtual {v4}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    const-wide/16 v5, 0x1c2

    .line 132
    .line 133
    invoke-virtual {v4, v5, v6}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    const/high16 v5, 0x3fa00000    # 1.25f

    .line 138
    .line 139
    invoke-virtual {v4, v5}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    invoke-virtual {v4, v5}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-virtual {v4, v2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    new-instance v5, Lׅ/t42;

    .line 152
    .line 153
    invoke-direct {v5, v3, v0, v2}, Lׅ/t42;-><init>(Lcom/auris/audioplayer/preference/UberLevelPref;Landroid/view/View;Landroid/view/animation/DecelerateInterpolator;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v4, v5}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 161
    .line 162
    .line 163
    :cond_3
    return-void

    .line 164
    :pswitch_2
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v0, Lׅ/vr1;

    .line 167
    .line 168
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast v2, Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 171
    .line 172
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v3, Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 175
    .line 176
    iget-boolean v4, v0, Lׅ/js1;->С:Z

    .line 177
    .line 178
    if-eqz v4, :cond_4

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_4
    invoke-virtual {v2, v8}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v2, v7}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3, v7}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v3, v8}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 191
    .line 192
    .line 193
    iget-object v2, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 194
    .line 195
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    const-string v3, "__DataAPI"

    .line 200
    .line 201
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    check-cast v2, Lׅ/fs;

    .line 206
    .line 207
    invoke-virtual {v2}, Lׅ/fs;->В()Lׅ/oc;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    new-instance v4, Lׅ/t8;

    .line 212
    .line 213
    const/16 v5, 0x9

    .line 214
    .line 215
    invoke-direct {v4, v5, v0}, Lׅ/t8;-><init>(ILjava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v3, v4}, Lׅ/j01;->А(Lׅ/j01;)V

    .line 219
    .line 220
    .line 221
    iget-object v0, v2, Lׅ/fs;->А:Lׅ/p20;

    .line 222
    .line 223
    iget-object v0, v0, Lׅ/p20;->В:Lׅ/gd;

    .line 224
    .line 225
    invoke-virtual {v4, v0}, Lׅ/j01;->y(Lׅ/l20;)V

    .line 226
    .line 227
    .line 228
    new-instance v7, Lׅ/em0;

    .line 229
    .line 230
    sget-object v0, Lׅ/rs2;->А:Landroid/net/Uri;

    .line 231
    .line 232
    if-eqz v0, :cond_5

    .line 233
    .line 234
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    const-string v2, "milk_presets"

    .line 239
    .line 240
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    const-string v2, "stats"

    .line 245
    .line 246
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    const/4 v13, -0x1

    .line 255
    const/4 v11, -0x1

    .line 256
    const/4 v8, 0x0

    .line 257
    const/4 v10, 0x0

    .line 258
    const/4 v12, 0x0

    .line 259
    invoke-direct/range {v7 .. v13}, Lׅ/em0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v4, v7}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 263
    .line 264
    .line 265
    :goto_1
    return-void

    .line 266
    :cond_5
    const-string v0, "rootUri"

    .line 267
    .line 268
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    throw v6

    .line 272
    :pswitch_3
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast v0, Lׅ/nt1;

    .line 275
    .line 276
    iget-object v6, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 277
    .line 278
    check-cast v6, [I

    .line 279
    .line 280
    iget-object v9, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 281
    .line 282
    check-cast v9, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 283
    .line 284
    iget-object v10, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 285
    .line 286
    if-eqz v6, :cond_8

    .line 287
    .line 288
    const v2, 0x7f08021e

    .line 289
    .line 290
    .line 291
    invoke-virtual {v10, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    const v3, 0x7f080215

    .line 296
    .line 297
    .line 298
    invoke-virtual {v10, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    new-instance v11, Ljava/lang/StringBuilder;

    .line 303
    .line 304
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 305
    .line 306
    .line 307
    const v12, 0x7f0803b6

    .line 308
    .line 309
    .line 310
    invoke-virtual {v10, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v13

    .line 314
    aget v14, v6, v8

    .line 315
    .line 316
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 317
    .line 318
    .line 319
    move-result-object v14

    .line 320
    new-array v15, v5, [Ljava/lang/Object;

    .line 321
    .line 322
    aput-object v2, v15, v8

    .line 323
    .line 324
    aput-object v14, v15, v7

    .line 325
    .line 326
    invoke-static {v13, v15}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    const-string v2, ", "

    .line 334
    .line 335
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    invoke-virtual {v10, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    aget v12, v6, v7

    .line 343
    .line 344
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 345
    .line 346
    .line 347
    move-result-object v12

    .line 348
    new-array v5, v5, [Ljava/lang/Object;

    .line 349
    .line 350
    aput-object v3, v5, v8

    .line 351
    .line 352
    aput-object v12, v5, v7

    .line 353
    .line 354
    invoke-static {v2, v5}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    aget v3, v6, v8

    .line 366
    .line 367
    const v5, 0x7f0801b7

    .line 368
    .line 369
    .line 370
    if-gtz v3, :cond_7

    .line 371
    .line 372
    aget v3, v6, v7

    .line 373
    .line 374
    if-lez v3, :cond_6

    .line 375
    .line 376
    goto :goto_2

    .line 377
    :cond_6
    invoke-virtual {v10, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    invoke-virtual {v9, v8, v0, v2, v4}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 382
    .line 383
    .line 384
    goto :goto_3

    .line 385
    :cond_7
    :goto_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 386
    .line 387
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v10, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v5

    .line 394
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    const-string v5, " - "

    .line 398
    .line 399
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    const v3, 0x7f0804a8

    .line 410
    .line 411
    .line 412
    invoke-virtual {v10, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v3

    .line 416
    invoke-virtual {v9, v8, v2, v3, v4}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 417
    .line 418
    .line 419
    invoke-virtual {v0, v8}, Lׅ/js1;->h(Z)V

    .line 420
    .line 421
    .line 422
    goto :goto_3

    .line 423
    :cond_8
    invoke-virtual {v10}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    invoke-static {v0, v3}, Lcom/auris/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 428
    .line 429
    .line 430
    move-result v0

    .line 431
    invoke-virtual {v9, v0, v2, v8, v4}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(IIII)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 432
    .line 433
    .line 434
    :goto_3
    return-void

    .line 435
    :pswitch_4
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 436
    .line 437
    check-cast v0, Lׅ/yp1;

    .line 438
    .line 439
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 440
    .line 441
    check-cast v2, Landroid/preference/Preference;

    .line 442
    .line 443
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 444
    .line 445
    iget-object v4, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 446
    .line 447
    invoke-virtual {v2}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v5

    .line 451
    invoke-virtual {v4, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 452
    .line 453
    .line 454
    move-result-object v4

    .line 455
    check-cast v4, Lcom/auris/audioplayer/preference/ListPreference;

    .line 456
    .line 457
    check-cast v3, Ljava/lang/String;

    .line 458
    .line 459
    invoke-virtual {v4, v3}, Lcom/auris/audioplayer/preference/ListPreference;->setValue(Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    invoke-static {v3}, Lׅ/zk;->В(Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    iget-object v5, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 466
    .line 467
    invoke-virtual {v2}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v6

    .line 471
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 472
    .line 473
    const/4 v7, 0x0

    .line 474
    const/4 v8, 0x0

    .line 475
    const/4 v9, 0x1

    .line 476
    const/4 v10, 0x0

    .line 477
    const/4 v11, 0x0

    .line 478
    const/4 v12, 0x0

    .line 479
    const/4 v13, 0x0

    .line 480
    const/4 v14, 0x1

    .line 481
    invoke-static/range {v5 .. v14}, Lׅ/rs2;->о(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 482
    .line 483
    .line 484
    return-void

    .line 485
    :pswitch_5
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 486
    .line 487
    move-object v9, v0

    .line 488
    check-cast v9, Lׅ/yp1;

    .line 489
    .line 490
    iget-object v0, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 491
    .line 492
    check-cast v0, Ljava/lang/String;

    .line 493
    .line 494
    iget-object v2, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 495
    .line 496
    check-cast v2, Landroid/preference/Preference;

    .line 497
    .line 498
    invoke-virtual {v2}, Landroid/preference/Preference;->getSharedPreferences()Landroid/content/SharedPreferences;

    .line 499
    .line 500
    .line 501
    move-result-object v3

    .line 502
    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 503
    .line 504
    .line 505
    move-result-object v3

    .line 506
    invoke-virtual {v2}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v4

    .line 510
    invoke-interface {v3, v4, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 515
    .line 516
    .line 517
    iget-object v0, v9, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 518
    .line 519
    const v3, 0x7f080539

    .line 520
    .line 521
    .line 522
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v10

    .line 526
    const v3, 0x7f08054b

    .line 527
    .line 528
    .line 529
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v11

    .line 533
    const v3, 0x7f080825

    .line 534
    .line 535
    .line 536
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v12

    .line 540
    const v3, 0x7f08062e

    .line 541
    .line 542
    .line 543
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v13

    .line 547
    new-instance v14, Lׅ/et1;

    .line 548
    .line 549
    invoke-direct {v14, v9, v2, v8}, Lׅ/et1;-><init>(Lׅ/yp1;Landroid/preference/Preference;I)V

    .line 550
    .line 551
    .line 552
    const v2, 0x7f080578

    .line 553
    .line 554
    .line 555
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object v15

    .line 559
    invoke-virtual/range {v9 .. v15}, Lׅ/js1;->z(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 560
    .line 561
    .line 562
    return-void

    .line 563
    :pswitch_6
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 564
    .line 565
    check-cast v0, Lׅ/ct1;

    .line 566
    .line 567
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 568
    .line 569
    check-cast v2, [I

    .line 570
    .line 571
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 572
    .line 573
    check-cast v3, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 574
    .line 575
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 576
    .line 577
    if-eqz v2, :cond_9

    .line 578
    .line 579
    aget v2, v2, v8

    .line 580
    .line 581
    goto :goto_4

    .line 582
    :cond_9
    const/4 v2, 0x0

    .line 583
    :goto_4
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 584
    .line 585
    .line 586
    move-result-object v2

    .line 587
    new-array v4, v7, [Ljava/lang/Object;

    .line 588
    .line 589
    aput-object v2, v4, v8

    .line 590
    .line 591
    const v2, 0x7f0805ff

    .line 592
    .line 593
    .line 594
    invoke-virtual {v0, v2, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v0

    .line 598
    invoke-virtual {v3, v0}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 599
    .line 600
    .line 601
    return-void

    .line 602
    :pswitch_7
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 603
    .line 604
    check-cast v0, Lׅ/bq1;

    .line 605
    .line 606
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 607
    .line 608
    check-cast v2, Lׅ/aq1;

    .line 609
    .line 610
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 611
    .line 612
    check-cast v3, Landroid/widget/ListView;

    .line 613
    .line 614
    invoke-virtual {v0, v2}, Lׅ/bq1;->L(Lׅ/aq1;)V

    .line 615
    .line 616
    .line 617
    new-instance v4, Lׅ/ka;

    .line 618
    .line 619
    const/16 v5, 0x16

    .line 620
    .line 621
    invoke-direct {v4, v0, v5, v2}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v3, v4}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 625
    .line 626
    .line 627
    return-void

    .line 628
    :pswitch_8
    iget-object v0, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 629
    .line 630
    move-object v2, v0

    .line 631
    check-cast v2, [Landroid/os/ParcelFileDescriptor;

    .line 632
    .line 633
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 634
    .line 635
    move-object v3, v0

    .line 636
    check-cast v3, Landroid/net/Uri;

    .line 637
    .line 638
    iget-object v0, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 639
    .line 640
    check-cast v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 641
    .line 642
    const-string v4, "FAIL to write uri="

    .line 643
    .line 644
    :try_start_0
    new-instance v5, Ljava/io/FileOutputStream;

    .line 645
    .line 646
    aget-object v6, v2, v7

    .line 647
    .line 648
    invoke-virtual {v6}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 649
    .line 650
    .line 651
    move-result-object v6

    .line 652
    invoke-direct {v5, v6}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 653
    .line 654
    .line 655
    :try_start_1
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 656
    .line 657
    check-cast v0, [B

    .line 658
    .line 659
    invoke-virtual {v5, v0}, Ljava/io/FileOutputStream;->write([B)V

    .line 660
    .line 661
    .line 662
    invoke-virtual {v5}, Ljava/io/OutputStream;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 663
    .line 664
    .line 665
    :try_start_2
    invoke-virtual {v5}, Ljava/io/FileOutputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 666
    .line 667
    .line 668
    aget-object v0, v2, v7

    .line 669
    .line 670
    :goto_5
    invoke-static {v0}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 671
    .line 672
    .line 673
    goto :goto_7

    .line 674
    :catchall_0
    move-exception v0

    .line 675
    goto :goto_6

    .line 676
    :catchall_1
    move-exception v0

    .line 677
    move-object v6, v0

    .line 678
    :try_start_3
    throw v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 679
    :catchall_2
    move-exception v0

    .line 680
    :try_start_4
    invoke-static {v5, v6}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 681
    .line 682
    .line 683
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 684
    :goto_6
    :try_start_5
    const-string v5, "RestEqPresets"

    .line 685
    .line 686
    new-instance v6, Ljava/lang/StringBuilder;

    .line 687
    .line 688
    invoke-direct {v6, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 689
    .line 690
    .line 691
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 692
    .line 693
    .line 694
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 695
    .line 696
    .line 697
    move-result-object v3

    .line 698
    invoke-static {v5, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 699
    .line 700
    .line 701
    aget-object v0, v2, v7

    .line 702
    .line 703
    goto :goto_5

    .line 704
    :goto_7
    return-void

    .line 705
    :catchall_3
    move-exception v0

    .line 706
    aget-object v2, v2, v7

    .line 707
    .line 708
    invoke-static {v2}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 709
    .line 710
    .line 711
    throw v0

    .line 712
    :pswitch_9
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 713
    .line 714
    move-object v2, v0

    .line 715
    check-cast v2, Lׅ/ft0;

    .line 716
    .line 717
    iget-object v0, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 718
    .line 719
    move-object v3, v0

    .line 720
    check-cast v3, Lׅ/o11;

    .line 721
    .line 722
    iget-object v0, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 723
    .line 724
    move-object v4, v0

    .line 725
    check-cast v4, Lׅ/p11;

    .line 726
    .line 727
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 728
    .line 729
    const/16 v5, 0x1a

    .line 730
    .line 731
    if-gt v5, v0, :cond_b

    .line 732
    .line 733
    const/16 v5, 0x1c

    .line 734
    .line 735
    if-ge v0, v5, :cond_b

    .line 736
    .line 737
    :try_start_6
    iget-object v0, v2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 738
    .line 739
    check-cast v0, Lׅ/zs0;

    .line 740
    .line 741
    iget-object v0, v0, Lׅ/zs0;->В:Landroid/media/session/MediaSession;

    .line 742
    .line 743
    if-eqz v0, :cond_b

    .line 744
    .line 745
    sget-object v5, Lׅ/p11;->р:Ljava/lang/reflect/Field;

    .line 746
    .line 747
    if-nez v5, :cond_a

    .line 748
    .line 749
    const-class v5, Landroid/media/session/MediaSession;

    .line 750
    .line 751
    const-string v8, "mCallback"

    .line 752
    .line 753
    invoke-virtual {v5, v8}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 754
    .line 755
    .line 756
    move-result-object v5

    .line 757
    sput-object v5, Lׅ/p11;->р:Ljava/lang/reflect/Field;

    .line 758
    .line 759
    goto :goto_8

    .line 760
    :catchall_4
    move-exception v0

    .line 761
    goto :goto_9

    .line 762
    :cond_a
    :goto_8
    invoke-virtual {v5, v7}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 763
    .line 764
    .line 765
    invoke-virtual {v5, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 766
    .line 767
    .line 768
    move-result-object v0

    .line 769
    instance-of v5, v0, Landroid/os/Handler;

    .line 770
    .line 771
    if-eqz v5, :cond_b

    .line 772
    .line 773
    check-cast v0, Landroid/os/Handler;

    .line 774
    .line 775
    invoke-virtual {v0, v6}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 776
    .line 777
    .line 778
    goto :goto_a

    .line 779
    :goto_9
    const-string v5, "PSMediaSessionHelper"

    .line 780
    .line 781
    const-string v6, ""

    .line 782
    .line 783
    invoke-static {v5, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 784
    .line 785
    .line 786
    :cond_b
    :goto_a
    iget-object v0, v4, Lׅ/p11;->А:Lׅ/y01;

    .line 787
    .line 788
    invoke-virtual {v2, v3, v0}, Lׅ/ft0;->E(Lׅ/ys0;Landroid/os/Handler;)V

    .line 789
    .line 790
    .line 791
    return-void

    .line 792
    :pswitch_a
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 793
    .line 794
    check-cast v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;

    .line 795
    .line 796
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 797
    .line 798
    check-cast v2, Lׅ/an;

    .line 799
    .line 800
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 801
    .line 802
    check-cast v3, Lׅ/vw0;

    .line 803
    .line 804
    sget-boolean v4, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->W:Z

    .line 805
    .line 806
    iget-boolean v3, v3, Lׅ/vw0;->х:Z

    .line 807
    .line 808
    iget-object v4, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 809
    .line 810
    if-eqz v3, :cond_c

    .line 811
    .line 812
    goto :goto_e

    .line 813
    :cond_c
    iget-boolean v3, v2, Lׅ/an;->А:Z

    .line 814
    .line 815
    if-eqz v3, :cond_d

    .line 816
    .line 817
    goto :goto_e

    .line 818
    :cond_d
    iget-object v3, v2, Lׅ/an;->х:Ljava/lang/Object;

    .line 819
    .line 820
    check-cast v3, Lׅ/x50;

    .line 821
    .line 822
    if-nez v3, :cond_e

    .line 823
    .line 824
    goto :goto_b

    .line 825
    :cond_e
    const/4 v7, 0x0

    .line 826
    :goto_b
    if-eqz v3, :cond_f

    .line 827
    .line 828
    iput-boolean v8, v3, Lׅ/x50;->Р:Z

    .line 829
    .line 830
    iget-object v5, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

    .line 831
    .line 832
    invoke-virtual {v5, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 833
    .line 834
    .line 835
    :cond_f
    :try_start_7
    iget-object v3, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/jf0;

    .line 836
    .line 837
    if-eqz v3, :cond_10

    .line 838
    .line 839
    invoke-virtual {v2, v3}, Lׅ/an;->А(Lׅ/jf0;)V

    .line 840
    .line 841
    .line 842
    goto :goto_c

    .line 843
    :catchall_5
    move-exception v0

    .line 844
    goto :goto_d

    .line 845
    :cond_10
    :goto_c
    if-eqz v7, :cond_11

    .line 846
    .line 847
    invoke-virtual {v4}, Ljava/util/TreeSet;->clear()V

    .line 848
    .line 849
    .line 850
    iget-object v2, v2, Lׅ/an;->X:Ljava/lang/Object;

    .line 851
    .line 852
    check-cast v2, Ljava/util/TreeSet;

    .line 853
    .line 854
    invoke-virtual {v4, v2}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z

    .line 855
    .line 856
    .line 857
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->A1()V

    .line 858
    .line 859
    .line 860
    iput-object v6, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->D:Lׅ/vw0;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 861
    .line 862
    goto :goto_e

    .line 863
    :goto_d
    const-string v2, "MusicFoldersLayout"

    .line 864
    .line 865
    const-string v3, ""

    .line 866
    .line 867
    invoke-static {v2, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 868
    .line 869
    .line 870
    :cond_11
    :goto_e
    return-void

    .line 871
    :pswitch_b
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 872
    .line 873
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 874
    .line 875
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 876
    .line 877
    check-cast v2, Ljava/util/ArrayList;

    .line 878
    .line 879
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 880
    .line 881
    check-cast v3, Lׅ/mo0;

    .line 882
    .line 883
    new-instance v7, Lׅ/jo0;

    .line 884
    .line 885
    invoke-direct {v7}, Lׅ/jo0;-><init>()V

    .line 886
    .line 887
    .line 888
    new-instance v9, Lׅ/sl1;

    .line 889
    .line 890
    invoke-direct {v9}, Lׅ/sl1;-><init>()V

    .line 891
    .line 892
    .line 893
    :goto_f
    :try_start_8
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 894
    .line 895
    .line 896
    move-result-object v4

    .line 897
    invoke-virtual {v4}, Ljava/lang/Thread;->isInterrupted()Z

    .line 898
    .line 899
    .line 900
    move-result v4

    .line 901
    if-nez v4, :cond_12

    .line 902
    .line 903
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 904
    .line 905
    .line 906
    move-result v4

    .line 907
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 908
    .line 909
    .line 910
    move-result v5

    .line 911
    if-ge v4, v5, :cond_12

    .line 912
    .line 913
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 914
    .line 915
    .line 916
    move-result-object v4

    .line 917
    check-cast v4, Lׅ/eo0;

    .line 918
    .line 919
    iget-object v8, v3, Lׅ/mo0;->В:Landroid/content/Context;

    .line 920
    .line 921
    iget-object v10, v4, Lׅ/eo0;->B:Ljava/lang/String;

    .line 922
    .line 923
    iget-boolean v11, v4, Lׅ/eo0;->A:Z

    .line 924
    .line 925
    const/4 v12, 0x1

    .line 926
    const/4 v13, 0x0

    .line 927
    invoke-virtual/range {v7 .. v13}, Lׅ/jo0;->А(Landroid/content/Context;Lׅ/sl1;Ljava/lang/String;ZZZ)Lׅ/io0;

    .line 928
    .line 929
    .line 930
    move-result-object v5

    .line 931
    iput-object v5, v4, Lׅ/eo0;->х:Lׅ/io0;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 932
    .line 933
    goto :goto_f

    .line 934
    :catchall_6
    move-exception v0

    .line 935
    move-object v2, v0

    .line 936
    goto :goto_10

    .line 937
    :cond_12
    invoke-static {v9, v6}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 938
    .line 939
    .line 940
    return-void

    .line 941
    :goto_10
    :try_start_9
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 942
    :catchall_7
    move-exception v0

    .line 943
    invoke-static {v9, v2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 944
    .line 945
    .line 946
    throw v0

    .line 947
    :pswitch_c
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 948
    .line 949
    check-cast v0, Lׅ/f30;

    .line 950
    .line 951
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 952
    .line 953
    check-cast v2, Ljava/lang/String;

    .line 954
    .line 955
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 956
    .line 957
    check-cast v3, Ljava/lang/String;

    .line 958
    .line 959
    iget-object v0, v0, Lׅ/f30;->В:Lkotlin/jvm/functions/Function0;

    .line 960
    .line 961
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 962
    .line 963
    .line 964
    move-result-object v0

    .line 965
    check-cast v0, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 966
    .line 967
    if-eqz v0, :cond_13

    .line 968
    .line 969
    invoke-virtual {v0, v8, v2, v3, v4}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 970
    .line 971
    .line 972
    :cond_13
    return-void

    .line 973
    :pswitch_d
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 974
    .line 975
    check-cast v0, Landroid/content/Context;

    .line 976
    .line 977
    iget-object v5, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 978
    .line 979
    check-cast v5, Lׅ/f30;

    .line 980
    .line 981
    iget-object v6, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 982
    .line 983
    check-cast v6, Ljava/lang/String;

    .line 984
    .line 985
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 986
    .line 987
    .line 988
    move-result-object v7

    .line 989
    invoke-static {v7, v3}, Lcom/auris/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 990
    .line 991
    .line 992
    move-result v3

    .line 993
    iget-object v5, v5, Lׅ/f30;->В:Lkotlin/jvm/functions/Function0;

    .line 994
    .line 995
    invoke-interface {v5}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 996
    .line 997
    .line 998
    move-result-object v5

    .line 999
    check-cast v5, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 1000
    .line 1001
    if-eqz v5, :cond_14

    .line 1002
    .line 1003
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v0

    .line 1007
    invoke-virtual {v5, v3, v0, v6, v4}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 1008
    .line 1009
    .line 1010
    :cond_14
    return-void

    .line 1011
    :pswitch_e
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1012
    .line 1013
    check-cast v0, Lׅ/y20;

    .line 1014
    .line 1015
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1016
    .line 1017
    check-cast v2, Landroid/net/Uri;

    .line 1018
    .line 1019
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1020
    .line 1021
    check-cast v3, Lׅ/s;

    .line 1022
    .line 1023
    iget-object v4, v0, Lׅ/y20;->p:Lׅ/c30;

    .line 1024
    .line 1025
    const-string v9, "ExporterImpl"

    .line 1026
    .line 1027
    const-string v10, ""

    .line 1028
    .line 1029
    iget-object v0, v4, Lׅ/d30;->B:Landroid/content/Context;

    .line 1030
    .line 1031
    const-string v11, "null cannot be cast to non-null type com.auris.widget.StateBusHost"

    .line 1032
    .line 1033
    invoke-static {v0, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1034
    .line 1035
    .line 1036
    check-cast v0, Lׅ/ix1;

    .line 1037
    .line 1038
    const v11, 0x7f0d015b

    .line 1039
    .line 1040
    .line 1041
    invoke-interface {v0, v11}, Lׅ/ix1;->B(I)Lcom/auris/widget/StateBus;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v0

    .line 1045
    const v11, 0x7f0d03f8

    .line 1046
    .line 1047
    .line 1048
    invoke-interface {v0, v11}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 1049
    .line 1050
    .line 1051
    move-result v0

    .line 1052
    if-eqz v0, :cond_15

    .line 1053
    .line 1054
    const-string v0, "skipping service run, device is shutting down"

    .line 1055
    .line 1056
    invoke-static {v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1057
    .line 1058
    .line 1059
    goto/16 :goto_1e

    .line 1060
    .line 1061
    :cond_15
    iget-boolean v0, v4, Lׅ/d30;->A:Z

    .line 1062
    .line 1063
    if-eqz v0, :cond_16

    .line 1064
    .line 1065
    goto/16 :goto_1e

    .line 1066
    .line 1067
    :cond_16
    invoke-virtual {v3}, Lׅ/s;->A()Z

    .line 1068
    .line 1069
    .line 1070
    move-result v0

    .line 1071
    if-nez v0, :cond_17

    .line 1072
    .line 1073
    goto/16 :goto_1e

    .line 1074
    .line 1075
    :cond_17
    iget-object v0, v4, Lׅ/d30;->B:Landroid/content/Context;

    .line 1076
    .line 1077
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v0

    .line 1081
    const-string v11, "__DbAPI"

    .line 1082
    .line 1083
    invoke-virtual {v0, v11}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v0

    .line 1087
    const-string v11, "null cannot be cast to non-null type com.auris.audioplayer.data.DbAPI"

    .line 1088
    .line 1089
    invoke-static {v0, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1090
    .line 1091
    .line 1092
    check-cast v0, Lׅ/qs;

    .line 1093
    .line 1094
    invoke-interface {v0}, Lׅ/qs;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v0

    .line 1098
    :try_start_a
    iget-object v11, v4, Lׅ/d30;->B:Landroid/content/Context;

    .line 1099
    .line 1100
    invoke-virtual {v11}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v11

    .line 1104
    const-string v12, "w"

    .line 1105
    .line 1106
    invoke-virtual {v11, v2, v12}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v11
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_b

    .line 1110
    if-nez v11, :cond_18

    .line 1111
    .line 1112
    :try_start_b
    iget-object v0, v4, Lׅ/d30;->В:Lׅ/f30;

    .line 1113
    .line 1114
    iget-object v3, v4, Lׅ/d30;->B:Landroid/content/Context;

    .line 1115
    .line 1116
    invoke-virtual {v4, v2}, Lׅ/d30;->В(Landroid/net/Uri;)Ljava/lang/String;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v5

    .line 1120
    invoke-virtual {v0, v3, v5}, Lׅ/f30;->В(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_9

    .line 1121
    .line 1122
    .line 1123
    :try_start_c
    invoke-static {v11, v6}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    .line 1124
    .line 1125
    .line 1126
    goto/16 :goto_1e

    .line 1127
    .line 1128
    :catchall_8
    move-exception v0

    .line 1129
    goto/16 :goto_1b

    .line 1130
    .line 1131
    :catchall_9
    move-exception v0

    .line 1132
    move-object v3, v0

    .line 1133
    goto/16 :goto_1a

    .line 1134
    .line 1135
    :cond_18
    :try_start_d
    iget-object v12, v4, Lׅ/d30;->В:Lׅ/f30;

    .line 1136
    .line 1137
    iget-object v13, v4, Lׅ/d30;->B:Landroid/content/Context;

    .line 1138
    .line 1139
    const v14, 0x7f0809cd

    .line 1140
    .line 1141
    .line 1142
    invoke-virtual {v13, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v13

    .line 1146
    invoke-virtual {v12, v13}, Lׅ/f30;->B(Ljava/lang/String;)V

    .line 1147
    .line 1148
    .line 1149
    iget-object v12, v4, Lׅ/d30;->B:Landroid/content/Context;

    .line 1150
    .line 1151
    const-string v13, "__prefs"

    .line 1152
    .line 1153
    invoke-virtual {v12, v13}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v12

    .line 1157
    const-string v13, "null cannot be cast to non-null type com.auris.preference.fastprefs.AggregatingSharedPreferences"

    .line 1158
    .line 1159
    invoke-static {v12, v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1160
    .line 1161
    .line 1162
    check-cast v12, Lׅ/n3;

    .line 1163
    .line 1164
    invoke-virtual {v12}, Lׅ/n3;->В()V

    .line 1165
    .line 1166
    .line 1167
    invoke-virtual {v3}, Lׅ/s;->Н()Z

    .line 1168
    .line 1169
    .line 1170
    move-result v12

    .line 1171
    if-eqz v12, :cond_1f

    .line 1172
    .line 1173
    const-string v12, "settings-export"

    .line 1174
    .line 1175
    invoke-virtual {v4, v12}, Lׅ/c30;->A(Ljava/lang/String;)Landroid/database/sqlite/SQLiteDatabase;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v12
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_c

    .line 1179
    :try_start_e
    invoke-static {v12}, Lׅ/c30;->X(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 1180
    .line 1181
    .line 1182
    iget-object v13, v3, Lׅ/s;->х:Ljava/lang/Object;

    .line 1183
    .line 1184
    check-cast v13, Lׅ/w20;

    .line 1185
    .line 1186
    iget-boolean v13, v13, Lׅ/w20;->A:Z

    .line 1187
    .line 1188
    if-eqz v13, :cond_19

    .line 1189
    .line 1190
    sget-object v13, Lׅ/b40;->K:Lׅ/b40;

    .line 1191
    .line 1192
    new-instance v14, Lׅ/ug;

    .line 1193
    .line 1194
    const/16 v15, 0xb

    .line 1195
    .line 1196
    invoke-direct {v14, v15}, Lׅ/ug;-><init>(I)V

    .line 1197
    .line 1198
    .line 1199
    invoke-static {v12, v7, v13, v14}, Lׅ/c30;->P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 1200
    .line 1201
    .line 1202
    sget-object v13, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 1203
    .line 1204
    invoke-static {v12, v7, v13, v6}, Lׅ/c30;->P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 1205
    .line 1206
    .line 1207
    sget-object v13, Lׅ/m30;->K:Lׅ/m30;

    .line 1208
    .line 1209
    new-instance v14, Lׅ/a30;

    .line 1210
    .line 1211
    invoke-direct {v14, v3, v8, v4}, Lׅ/a30;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1212
    .line 1213
    .line 1214
    invoke-static {v12, v7, v13, v14}, Lׅ/c30;->P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 1215
    .line 1216
    .line 1217
    iget-object v13, v3, Lׅ/s;->у:Ljava/lang/Object;

    .line 1218
    .line 1219
    check-cast v13, Lׅ/w20;

    .line 1220
    .line 1221
    invoke-virtual {v13}, Lׅ/w20;->В()Z

    .line 1222
    .line 1223
    .line 1224
    move-result v13

    .line 1225
    invoke-virtual {v4, v12, v13}, Lׅ/c30;->К(Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 1226
    .line 1227
    .line 1228
    goto :goto_11

    .line 1229
    :catchall_a
    move-exception v0

    .line 1230
    move-object v3, v0

    .line 1231
    goto/16 :goto_16

    .line 1232
    .line 1233
    :cond_19
    iget-object v13, v3, Lׅ/s;->Х:Ljava/lang/Object;

    .line 1234
    .line 1235
    check-cast v13, Lׅ/w20;

    .line 1236
    .line 1237
    invoke-virtual {v13}, Lׅ/w20;->В()Z

    .line 1238
    .line 1239
    .line 1240
    move-result v13

    .line 1241
    if-eqz v13, :cond_1a

    .line 1242
    .line 1243
    sget-object v13, Lׅ/m30;->K:Lׅ/m30;

    .line 1244
    .line 1245
    new-instance v14, Lׅ/X;

    .line 1246
    .line 1247
    const/4 v15, 0x5

    .line 1248
    invoke-direct {v14, v15, v4}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 1249
    .line 1250
    .line 1251
    invoke-static {v12, v7, v13, v14}, Lׅ/c30;->P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 1252
    .line 1253
    .line 1254
    :cond_1a
    :goto_11
    iget-object v13, v3, Lׅ/s;->y:Ljava/lang/Object;

    .line 1255
    .line 1256
    check-cast v13, Lׅ/w20;

    .line 1257
    .line 1258
    invoke-virtual {v13}, Lׅ/w20;->В()Z

    .line 1259
    .line 1260
    .line 1261
    move-result v13

    .line 1262
    if-eqz v13, :cond_1b

    .line 1263
    .line 1264
    sget-object v13, Lׅ/l30;->K:Lׅ/l30;

    .line 1265
    .line 1266
    new-instance v14, Lׅ/ug;

    .line 1267
    .line 1268
    const/16 v15, 0xc

    .line 1269
    .line 1270
    invoke-direct {v14, v15}, Lׅ/ug;-><init>(I)V

    .line 1271
    .line 1272
    .line 1273
    invoke-static {v12, v7, v13, v14}, Lׅ/c30;->P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 1274
    .line 1275
    .line 1276
    invoke-static {v7}, Lׅ/u01;->х(Z)Ljava/util/ArrayList;

    .line 1277
    .line 1278
    .line 1279
    move-result-object v13

    .line 1280
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 1281
    .line 1282
    .line 1283
    move-result v14

    .line 1284
    const/4 v15, 0x0

    .line 1285
    :goto_12
    if-ge v15, v14, :cond_1b

    .line 1286
    .line 1287
    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v16

    .line 1291
    add-int/lit8 v15, v15, 0x1

    .line 1292
    .line 1293
    move-object/from16 v6, v16

    .line 1294
    .line 1295
    check-cast v6, Ljava/lang/String;

    .line 1296
    .line 1297
    invoke-static {v6}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 1298
    .line 1299
    .line 1300
    move-result-object v7

    .line 1301
    new-instance v8, Lׅ/z20;

    .line 1302
    .line 1303
    invoke-direct {v8, v6, v5}, Lׅ/z20;-><init>(Ljava/lang/String;I)V

    .line 1304
    .line 1305
    .line 1306
    const/4 v6, 0x0

    .line 1307
    invoke-virtual {v7, v6}, Lׅ/y40;->К(Z)Ljava/util/LinkedHashMap;

    .line 1308
    .line 1309
    .line 1310
    move-result-object v7

    .line 1311
    const/4 v6, 0x1

    .line 1312
    invoke-static {v12, v6, v7, v8}, Lׅ/c30;->Р(Landroid/database/sqlite/SQLiteDatabase;ILjava/util/HashMap;Lׅ/m50;)V

    .line 1313
    .line 1314
    .line 1315
    const/4 v6, 0x0

    .line 1316
    const/4 v7, 0x1

    .line 1317
    const/4 v8, 0x0

    .line 1318
    goto :goto_12

    .line 1319
    :cond_1b
    iget-object v6, v3, Lׅ/s;->x:Ljava/lang/Object;

    .line 1320
    .line 1321
    check-cast v6, Lׅ/w20;

    .line 1322
    .line 1323
    invoke-virtual {v6}, Lׅ/w20;->В()Z

    .line 1324
    .line 1325
    .line 1326
    move-result v6

    .line 1327
    if-eqz v6, :cond_1c

    .line 1328
    .line 1329
    sget-object v6, Lׅ/rr;->K:Lׅ/rr;

    .line 1330
    .line 1331
    const/4 v7, 0x0

    .line 1332
    invoke-static {v12, v5, v6, v7}, Lׅ/c30;->P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V

    .line 1333
    .line 1334
    .line 1335
    goto :goto_13

    .line 1336
    :cond_1c
    const/4 v7, 0x0

    .line 1337
    :goto_13
    iget-object v5, v3, Lׅ/s;->А:Ljava/lang/Object;

    .line 1338
    .line 1339
    check-cast v5, Lׅ/w20;

    .line 1340
    .line 1341
    invoke-virtual {v5}, Lׅ/w20;->В()Z

    .line 1342
    .line 1343
    .line 1344
    move-result v5

    .line 1345
    invoke-virtual {v4, v12, v0, v5}, Lׅ/c30;->K(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 1346
    .line 1347
    .line 1348
    iget-object v0, v3, Lׅ/s;->X:Ljava/lang/Object;

    .line 1349
    .line 1350
    check-cast v0, Lׅ/w20;

    .line 1351
    .line 1352
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 1353
    .line 1354
    .line 1355
    move-result v0

    .line 1356
    invoke-virtual {v4, v12, v0}, Lׅ/c30;->p(Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 1357
    .line 1358
    .line 1359
    iget-boolean v0, v4, Lׅ/d30;->A:Z
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_a

    .line 1360
    .line 1361
    if-eqz v0, :cond_1e

    .line 1362
    .line 1363
    :try_start_f
    invoke-interface {v12}, Ljava/io/Closeable;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_c

    .line 1364
    .line 1365
    .line 1366
    :cond_1d
    :goto_14
    :try_start_10
    invoke-interface {v11}, Ljava/io/Closeable;->close()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_b

    .line 1367
    .line 1368
    .line 1369
    goto/16 :goto_1e

    .line 1370
    .line 1371
    :catchall_b
    move-exception v0

    .line 1372
    const/4 v8, 0x0

    .line 1373
    goto/16 :goto_1b

    .line 1374
    .line 1375
    :catchall_c
    move-exception v0

    .line 1376
    move-object v3, v0

    .line 1377
    const/4 v8, 0x0

    .line 1378
    goto :goto_1a

    .line 1379
    :cond_1e
    :try_start_11
    const-string v0, "VACUUM"

    .line 1380
    .line 1381
    invoke-virtual {v12, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_11
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_11 .. :try_end_11} :catch_0
    .catchall {:try_start_11 .. :try_end_11} :catchall_a

    .line 1382
    .line 1383
    .line 1384
    goto :goto_15

    .line 1385
    :catch_0
    move-exception v0

    .line 1386
    :try_start_12
    invoke-static {v9, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_a

    .line 1387
    .line 1388
    .line 1389
    :goto_15
    :try_start_13
    invoke-interface {v12}, Ljava/io/Closeable;->close()V

    .line 1390
    .line 1391
    .line 1392
    new-instance v0, Ljava/io/File;

    .line 1393
    .line 1394
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->getPath()Ljava/lang/String;

    .line 1395
    .line 1396
    .line 1397
    move-result-object v5

    .line 1398
    invoke-direct {v0, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_c

    .line 1399
    .line 1400
    .line 1401
    goto :goto_17

    .line 1402
    :goto_16
    :try_start_14
    throw v3
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_d

    .line 1403
    :catchall_d
    move-exception v0

    .line 1404
    :try_start_15
    invoke-static {v12, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1405
    .line 1406
    .line 1407
    throw v0

    .line 1408
    :cond_1f
    move-object v7, v6

    .line 1409
    move-object v0, v7

    .line 1410
    :goto_17
    iget-boolean v5, v4, Lׅ/d30;->A:Z

    .line 1411
    .line 1412
    if-eqz v5, :cond_20

    .line 1413
    .line 1414
    goto :goto_14

    .line 1415
    :cond_20
    invoke-virtual {v3}, Lׅ/s;->O()Z

    .line 1416
    .line 1417
    .line 1418
    move-result v5

    .line 1419
    if-eqz v5, :cond_21

    .line 1420
    .line 1421
    if-eqz v0, :cond_1d

    .line 1422
    .line 1423
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v3

    .line 1427
    invoke-static {v3, v11}, Lׅ/c30;->А(Ljava/lang/String;Landroid/os/ParcelFileDescriptor;)V

    .line 1428
    .line 1429
    .line 1430
    goto :goto_18

    .line 1431
    :cond_21
    invoke-virtual {v4, v0, v11, v3}, Lׅ/c30;->х(Ljava/io/File;Landroid/os/ParcelFileDescriptor;Lׅ/s;)V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_c

    .line 1432
    .line 1433
    .line 1434
    :goto_18
    if-eqz v0, :cond_22

    .line 1435
    .line 1436
    :try_start_16
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 1437
    .line 1438
    .line 1439
    goto :goto_19

    .line 1440
    :catchall_e
    move-exception v0

    .line 1441
    move-object v3, v0

    .line 1442
    const/4 v8, 0x1

    .line 1443
    goto :goto_1a

    .line 1444
    :cond_22
    :goto_19
    iget-boolean v0, v4, Lׅ/d30;->A:Z
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_e

    .line 1445
    .line 1446
    if-eqz v0, :cond_23

    .line 1447
    .line 1448
    :try_start_17
    invoke-interface {v11}, Ljava/io/Closeable;->close()V

    .line 1449
    .line 1450
    .line 1451
    goto :goto_1e

    .line 1452
    :catchall_f
    move-exception v0

    .line 1453
    const/4 v8, 0x1

    .line 1454
    goto :goto_1b

    .line 1455
    :cond_23
    invoke-interface {v11}, Ljava/io/Closeable;->close()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_f

    .line 1456
    .line 1457
    .line 1458
    move-object v0, v7

    .line 1459
    move-object v3, v0

    .line 1460
    const/4 v6, 0x1

    .line 1461
    const/16 v16, 0x1

    .line 1462
    .line 1463
    const/16 v17, 0x0

    .line 1464
    .line 1465
    goto :goto_1c

    .line 1466
    :goto_1a
    :try_start_18
    throw v3
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_10

    .line 1467
    :catchall_10
    move-exception v0

    .line 1468
    :try_start_19
    invoke-static {v11, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1469
    .line 1470
    .line 1471
    throw v0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_8

    .line 1472
    :goto_1b
    invoke-static {v9, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1473
    .line 1474
    .line 1475
    iget-object v3, v4, Lׅ/d30;->B:Landroid/content/Context;

    .line 1476
    .line 1477
    const/4 v6, 0x1

    .line 1478
    new-array v5, v6, [Ljava/lang/Object;

    .line 1479
    .line 1480
    const/16 v17, 0x0

    .line 1481
    .line 1482
    aput-object v10, v5, v17

    .line 1483
    .line 1484
    const v7, 0x7f080203

    .line 1485
    .line 1486
    .line 1487
    invoke-virtual {v3, v7, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v3

    .line 1491
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1492
    .line 1493
    .line 1494
    move-result-object v0

    .line 1495
    move/from16 v16, v8

    .line 1496
    .line 1497
    :goto_1c
    if-nez v3, :cond_24

    .line 1498
    .line 1499
    iget-object v0, v4, Lׅ/d30;->B:Landroid/content/Context;

    .line 1500
    .line 1501
    new-array v3, v6, [Ljava/lang/Object;

    .line 1502
    .line 1503
    aput-object v10, v3, v17

    .line 1504
    .line 1505
    const v5, 0x7f080823

    .line 1506
    .line 1507
    .line 1508
    invoke-virtual {v0, v5, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 1509
    .line 1510
    .line 1511
    move-result-object v3

    .line 1512
    invoke-virtual {v4, v2}, Lׅ/d30;->В(Landroid/net/Uri;)Ljava/lang/String;

    .line 1513
    .line 1514
    .line 1515
    move-result-object v0

    .line 1516
    :cond_24
    if-eqz v16, :cond_25

    .line 1517
    .line 1518
    iget-object v2, v4, Lׅ/d30;->В:Lׅ/f30;

    .line 1519
    .line 1520
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1521
    .line 1522
    .line 1523
    sget-object v4, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 1524
    .line 1525
    new-instance v5, Lׅ/m;

    .line 1526
    .line 1527
    const/4 v6, 0x7

    .line 1528
    invoke-direct {v5, v2, v3, v0, v6}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1529
    .line 1530
    .line 1531
    invoke-virtual {v4, v5}, Lׅ/eb0;->В(Ljava/lang/Runnable;)V

    .line 1532
    .line 1533
    .line 1534
    goto :goto_1e

    .line 1535
    :cond_25
    iget-object v2, v4, Lׅ/d30;->В:Lׅ/f30;

    .line 1536
    .line 1537
    iget-object v3, v4, Lׅ/d30;->B:Landroid/content/Context;

    .line 1538
    .line 1539
    if-nez v0, :cond_26

    .line 1540
    .line 1541
    goto :goto_1d

    .line 1542
    :cond_26
    move-object v10, v0

    .line 1543
    :goto_1d
    invoke-virtual {v2, v3, v10}, Lׅ/f30;->В(Landroid/content/Context;Ljava/lang/String;)V

    .line 1544
    .line 1545
    .line 1546
    :goto_1e
    return-void

    .line 1547
    :pswitch_f
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1548
    .line 1549
    check-cast v0, Lׅ/ds;

    .line 1550
    .line 1551
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1552
    .line 1553
    check-cast v2, Lׅ/cy0;

    .line 1554
    .line 1555
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1556
    .line 1557
    check-cast v3, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 1558
    .line 1559
    :try_start_1a
    iget-object v0, v0, Lׅ/ds;->B:Landroid/content/Context;

    .line 1560
    .line 1561
    invoke-static {v0}, Lׅ/yu0;->x(Landroid/content/Context;)Lׅ/r60;

    .line 1562
    .line 1563
    .line 1564
    move-result-object v0

    .line 1565
    if-eqz v0, :cond_27

    .line 1566
    .line 1567
    iget-object v4, v0, Lׅ/rz;->B:Ljava/lang/Object;

    .line 1568
    .line 1569
    check-cast v4, Lׅ/vz;

    .line 1570
    .line 1571
    check-cast v4, Lׅ/q60;

    .line 1572
    .line 1573
    iget-object v5, v4, Lׅ/q60;->x:Ljava/lang/Object;

    .line 1574
    .line 1575
    monitor-enter v5
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_11

    .line 1576
    :try_start_1b
    iput-object v3, v4, Lׅ/q60;->K:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 1577
    .line 1578
    monitor-exit v5
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_12

    .line 1579
    :try_start_1c
    iget-object v0, v0, Lׅ/rz;->B:Ljava/lang/Object;

    .line 1580
    .line 1581
    check-cast v0, Lׅ/vz;

    .line 1582
    .line 1583
    new-instance v4, Lׅ/yz;

    .line 1584
    .line 1585
    invoke-direct {v4, v2, v3}, Lׅ/yz;-><init>(Lׅ/cy0;Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 1586
    .line 1587
    .line 1588
    invoke-interface {v0, v4}, Lׅ/vz;->B(Lׅ/cy0;)V
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_11

    .line 1589
    .line 1590
    .line 1591
    goto :goto_20

    .line 1592
    :catchall_11
    move-exception v0

    .line 1593
    goto :goto_1f

    .line 1594
    :catchall_12
    move-exception v0

    .line 1595
    :try_start_1d
    monitor-exit v5
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_12

    .line 1596
    :try_start_1e
    throw v0

    .line 1597
    :cond_27
    new-instance v0, Ljava/lang/RuntimeException;

    .line 1598
    .line 1599
    const-string v4, "EmojiCompat font provider not available on this device."

    .line 1600
    .line 1601
    invoke-direct {v0, v4}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 1602
    .line 1603
    .line 1604
    throw v0
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_11

    .line 1605
    :goto_1f
    invoke-virtual {v2, v0}, Lׅ/cy0;->h(Ljava/lang/Throwable;)V

    .line 1606
    .line 1607
    .line 1608
    invoke-virtual {v3}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    .line 1609
    .line 1610
    .line 1611
    :goto_20
    return-void

    .line 1612
    :pswitch_10
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1613
    .line 1614
    check-cast v0, Landroid/view/ViewGroup;

    .line 1615
    .line 1616
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1617
    .line 1618
    check-cast v2, Landroid/view/View;

    .line 1619
    .line 1620
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1621
    .line 1622
    check-cast v3, Lׅ/tt;

    .line 1623
    .line 1624
    const-string v4, "$container"

    .line 1625
    .line 1626
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1627
    .line 1628
    .line 1629
    const-string v4, "this$0"

    .line 1630
    .line 1631
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1632
    .line 1633
    .line 1634
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    .line 1635
    .line 1636
    .line 1637
    iget-object v0, v3, Lׅ/tt;->А:Lׅ/ut;

    .line 1638
    .line 1639
    iget-object v0, v0, Lׅ/zt;->В:Ljava/lang/Object;

    .line 1640
    .line 1641
    check-cast v0, Lׅ/ow1;

    .line 1642
    .line 1643
    invoke-virtual {v0, v3}, Lׅ/ow1;->А(Lׅ/nw1;)V

    .line 1644
    .line 1645
    .line 1646
    return-void

    .line 1647
    :pswitch_11
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1648
    .line 1649
    check-cast v0, Lׅ/ot;

    .line 1650
    .line 1651
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1652
    .line 1653
    check-cast v2, Lׅ/ob;

    .line 1654
    .line 1655
    iget-object v3, v2, Lׅ/ob;->В:Ljava/lang/String;

    .line 1656
    .line 1657
    iget-object v4, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1658
    .line 1659
    check-cast v4, Lׅ/fb;

    .line 1660
    .line 1661
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1662
    .line 1663
    .line 1664
    sget-object v5, Lׅ/ot;->Х:Ljava/util/logging/Logger;

    .line 1665
    .line 1666
    const-string v6, "Transport backend \'"

    .line 1667
    .line 1668
    :try_start_1f
    iget-object v7, v0, Lׅ/ot;->А:Lׅ/ou0;

    .line 1669
    .line 1670
    invoke-virtual {v7, v3}, Lׅ/ou0;->В(Ljava/lang/String;)Lׅ/c42;

    .line 1671
    .line 1672
    .line 1673
    move-result-object v7

    .line 1674
    if-nez v7, :cond_28

    .line 1675
    .line 1676
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1677
    .line 1678
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1679
    .line 1680
    .line 1681
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1682
    .line 1683
    .line 1684
    const-string v2, "\' is not registered"

    .line 1685
    .line 1686
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1687
    .line 1688
    .line 1689
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1690
    .line 1691
    .line 1692
    move-result-object v0

    .line 1693
    invoke-virtual {v5, v0}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 1694
    .line 1695
    .line 1696
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 1697
    .line 1698
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1699
    .line 1700
    .line 1701
    goto :goto_22

    .line 1702
    :catch_1
    move-exception v0

    .line 1703
    goto :goto_21

    .line 1704
    :cond_28
    check-cast v7, Lׅ/nk;

    .line 1705
    .line 1706
    invoke-virtual {v7, v4}, Lׅ/nk;->В(Lׅ/fb;)Lׅ/fb;

    .line 1707
    .line 1708
    .line 1709
    move-result-object v3

    .line 1710
    iget-object v4, v0, Lׅ/ot;->х:Lׅ/zy1;

    .line 1711
    .line 1712
    new-instance v6, Lׅ/mt;

    .line 1713
    .line 1714
    const/4 v7, 0x0

    .line 1715
    invoke-direct {v6, v0, v2, v3, v7}, Lׅ/mt;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1716
    .line 1717
    .line 1718
    check-cast v4, Lׅ/zl1;

    .line 1719
    .line 1720
    invoke-virtual {v4, v6}, Lׅ/zl1;->Х(Lׅ/yy1;)Ljava/lang/Object;
    :try_end_1f
    .catch Ljava/lang/Exception; {:try_start_1f .. :try_end_1f} :catch_1

    .line 1721
    .line 1722
    .line 1723
    goto :goto_22

    .line 1724
    :goto_21
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1725
    .line 1726
    const-string v3, "Error scheduling event "

    .line 1727
    .line 1728
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1729
    .line 1730
    .line 1731
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1732
    .line 1733
    .line 1734
    move-result-object v0

    .line 1735
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1736
    .line 1737
    .line 1738
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1739
    .line 1740
    .line 1741
    move-result-object v0

    .line 1742
    invoke-virtual {v5, v0}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 1743
    .line 1744
    .line 1745
    :goto_22
    return-void

    .line 1746
    :pswitch_12
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1747
    .line 1748
    check-cast v0, Landroid/content/Intent;

    .line 1749
    .line 1750
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1751
    .line 1752
    check-cast v2, Landroid/content/Context;

    .line 1753
    .line 1754
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1755
    .line 1756
    check-cast v3, Ljava/lang/String;

    .line 1757
    .line 1758
    const-string v4, "AppUtils"

    .line 1759
    .line 1760
    if-eqz v0, :cond_29

    .line 1761
    .line 1762
    :try_start_20
    invoke-virtual {v2, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_13

    .line 1763
    .line 1764
    .line 1765
    goto :goto_23

    .line 1766
    :catchall_13
    move-exception v0

    .line 1767
    const-string v2, ""

    .line 1768
    .line 1769
    invoke-static {v4, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1770
    .line 1771
    .line 1772
    :cond_29
    :goto_23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1773
    .line 1774
    const-string v2, "Restarting auraudio due to cause="

    .line 1775
    .line 1776
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1777
    .line 1778
    .line 1779
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1780
    .line 1781
    .line 1782
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1783
    .line 1784
    .line 1785
    move-result-object v0

    .line 1786
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1787
    .line 1788
    .line 1789
    const/16 v17, 0x0

    .line 1790
    .line 1791
    invoke-static/range {v17 .. v17}, Ljava/lang/System;->exit(I)V

    .line 1792
    .line 1793
    .line 1794
    return-void

    .line 1795
    :pswitch_13
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1796
    .line 1797
    check-cast v0, Lׅ/r;

    .line 1798
    .line 1799
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1800
    .line 1801
    check-cast v2, [Landroid/os/ParcelFileDescriptor;

    .line 1802
    .line 1803
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1804
    .line 1805
    const/16 v16, 0x1

    .line 1806
    .line 1807
    aget-object v4, v2, v16

    .line 1808
    .line 1809
    invoke-interface {v0, v4, v3}, Lׅ/r;->B(Landroid/os/ParcelFileDescriptor;Ljava/lang/Object;)V

    .line 1810
    .line 1811
    .line 1812
    :try_start_21
    aget-object v0, v2, v16

    .line 1813
    .line 1814
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_21
    .catch Ljava/io/IOException; {:try_start_21 .. :try_end_21} :catch_2

    .line 1815
    .line 1816
    .line 1817
    goto :goto_24

    .line 1818
    :catch_2
    move-exception v0

    .line 1819
    const-string v2, "AAResolver"

    .line 1820
    .line 1821
    const-string v3, "Failure closing pipe"

    .line 1822
    .line 1823
    invoke-static {v2, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1824
    .line 1825
    .line 1826
    :goto_24
    return-void

    .line 1827
    :pswitch_data_0
    .packed-switch 0x0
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
