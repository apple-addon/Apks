.class public Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/jg;
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static final O:[Ljava/lang/String;


# instance fields
.field public final A:Lcom/maxmpz/widget/StateBus;

.field public final B:Lcom/maxmpz/widget/MsgBus;

.field public final H:[Lcom/maxmpz/widget/base/FastLayout;

.field public final K:[Lcom/maxmpz/widget/base/CheckBox;

.field public final P:Lׅ/m22;

.field public final X:Landroid/view/View;

.field public p:Z

.field public x:Lׅ/ez0;

.field public y:J

.field public О:Z

.field public final Р:[Lׅ/ce1;

.field public final р:Lׅ/bx;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "device_name"

    .line 2
    .line 3
    const-string v1, "device_address"

    .line 4
    .line 5
    const-string v2, "DISTINCT eq_preset_devices._id"

    .line 6
    .line 7
    const-string v3, "device"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->O:[Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v3, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 11
    .line 12
    iput-object v3, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->B:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    sget-object v3, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 15
    .line 16
    iput-object v3, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->A:Lcom/maxmpz/widget/StateBus;

    .line 17
    .line 18
    const-wide/16 v3, 0x0

    .line 19
    .line 20
    iput-wide v3, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->y:J

    .line 21
    .line 22
    new-instance v3, Lׅ/bx;

    .line 23
    .line 24
    const-class v4, Lcom/maxmpz/widget/base/CheckBox;

    .line 25
    .line 26
    invoke-direct {v3, v4}, Lׅ/bx;-><init>(Ljava/lang/Class;)V

    .line 27
    .line 28
    .line 29
    iput-object v3, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->р:Lׅ/bx;

    .line 30
    .line 31
    iput-object v2, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->X:Landroid/view/View;

    .line 32
    .line 33
    const v3, 0x10100d0

    .line 34
    .line 35
    .line 36
    filled-new-array {v3}, [I

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    move-object/from16 v4, p2

    .line 41
    .line 42
    move/from16 v5, p3

    .line 43
    .line 44
    move/from16 v6, p4

    .line 45
    .line 46
    invoke-virtual {v0, v4, v3, v5, v6}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const/4 v4, 0x0

    .line 51
    const/4 v5, -0x1

    .line 52
    invoke-virtual {v3, v4, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    .line 57
    .line 58
    .line 59
    if-ne v6, v5, :cond_0

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    invoke-virtual {v2, v6}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v6, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    const/4 v5, 0x1

    .line 81
    if-eqz v3, :cond_4

    .line 82
    .line 83
    const-string v6, "obj"

    .line 84
    .line 85
    invoke-virtual {v3, v6}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    instance-of v7, v3, Landroid/os/Bundle;

    .line 90
    .line 91
    if-eqz v7, :cond_1

    .line 92
    .line 93
    check-cast v3, Landroid/os/Bundle;

    .line 94
    .line 95
    invoke-virtual {v3, v6}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    :cond_1
    instance-of v6, v3, Ljava/lang/Long;

    .line 100
    .line 101
    if-eqz v6, :cond_2

    .line 102
    .line 103
    check-cast v3, Ljava/lang/Long;

    .line 104
    .line 105
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 106
    .line 107
    .line 108
    move-result-wide v6

    .line 109
    iput-wide v6, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->y:J

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_2
    instance-of v6, v3, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 113
    .line 114
    if-eqz v6, :cond_4

    .line 115
    .line 116
    check-cast v3, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 117
    .line 118
    iget-object v6, v3, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 119
    .line 120
    array-length v7, v6

    .line 121
    if-ne v7, v5, :cond_3

    .line 122
    .line 123
    aget-wide v7, v6, v4

    .line 124
    .line 125
    iput-wide v7, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->y:J

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_3
    iget-object v3, v3, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 129
    .line 130
    invoke-static {v3}, Lׅ/yy1;->Х(Landroid/net/Uri;)J

    .line 131
    .line 132
    .line 133
    move-result-wide v6

    .line 134
    iput-wide v6, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->y:J

    .line 135
    .line 136
    :cond_4
    :goto_1
    invoke-virtual {v2, v1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 137
    .line 138
    .line 139
    const v3, 0x7f0d0033

    .line 140
    .line 141
    .line 142
    invoke-static {v0, v3}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    iput-object v0, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->A:Lcom/maxmpz/widget/StateBus;

    .line 147
    .line 148
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    iput-object v3, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->B:Lcom/maxmpz/widget/MsgBus;

    .line 153
    .line 154
    move-object v3, v2

    .line 155
    check-cast v3, Lcom/maxmpz/widget/base/FastLayout;

    .line 156
    .line 157
    invoke-static {}, Lׅ/s21;->d()[Lׅ/ce1;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    iput-object v6, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->Р:[Lׅ/ce1;

    .line 162
    .line 163
    const/16 v7, 0x8

    .line 164
    .line 165
    new-array v8, v7, [Lcom/maxmpz/widget/base/CheckBox;

    .line 166
    .line 167
    iput-object v8, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->K:[Lcom/maxmpz/widget/base/CheckBox;

    .line 168
    .line 169
    new-array v8, v7, [Lcom/maxmpz/widget/base/FastLayout;

    .line 170
    .line 171
    iput-object v8, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->H:[Lcom/maxmpz/widget/base/FastLayout;

    .line 172
    .line 173
    const v8, 0x7f0d00a2

    .line 174
    .line 175
    .line 176
    invoke-interface {v0, v8}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    move-object v8, v0

    .line 181
    check-cast v8, Lׅ/m22;

    .line 182
    .line 183
    const v9, 0x7f0d0613

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    check-cast v0, Lcom/maxmpz/widget/base/CheckBox;

    .line 191
    .line 192
    const v10, 0x7f0d0614

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 196
    .line 197
    .line 198
    move-result-object v10

    .line 199
    check-cast v10, Lcom/maxmpz/widget/base/CheckBox;

    .line 200
    .line 201
    const v11, 0x7f0d045b

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 205
    .line 206
    .line 207
    move-result-object v11

    .line 208
    check-cast v11, Lcom/maxmpz/widget/base/FastTextView;

    .line 209
    .line 210
    if-eqz v8, :cond_7

    .line 211
    .line 212
    iget v12, v8, Lׅ/m22;->H:I

    .line 213
    .line 214
    iget-object v13, v8, Lׅ/m22;->Y:Lׅ/rg1;

    .line 215
    .line 216
    invoke-virtual {v8}, Lׅ/m22;->P()Z

    .line 217
    .line 218
    .line 219
    move-result v14

    .line 220
    if-eqz v14, :cond_7

    .line 221
    .line 222
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 223
    .line 224
    .line 225
    move-result-object v14

    .line 226
    const v15, 0x7f0809d6

    .line 227
    .line 228
    .line 229
    invoke-virtual {v14, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v15

    .line 233
    sget-object v4, Lׅ/a20;->a:Lׅ/mt1;

    .line 234
    .line 235
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 236
    .line 237
    const-string v9, ""

    .line 238
    .line 239
    invoke-virtual {v8, v9, v4}, Lׅ/m22;->К(Ljava/lang/String;Z)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    invoke-static {v4, v15}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v4

    .line 247
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 248
    .line 249
    .line 250
    instance-of v0, v13, Lׅ/ig1;

    .line 251
    .line 252
    if-eqz v0, :cond_5

    .line 253
    .line 254
    invoke-interface {v13}, Lׅ/ae1;->E0()I

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    invoke-virtual {v14, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    goto :goto_2

    .line 263
    :cond_5
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    invoke-interface {v13}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    invoke-interface {v2}, Lׅ/ae1;->р()I

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    invoke-virtual {v0, v2, v5}, Landroid/content/res/Resources;->getQuantityText(II)Ljava/lang/CharSequence;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    :goto_2
    instance-of v2, v13, Lׅ/he1;

    .line 280
    .line 281
    if-eqz v2, :cond_6

    .line 282
    .line 283
    invoke-virtual {v10, v7}, Landroid/view/View;->setVisibility(I)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v11, v7}, Landroid/view/View;->setVisibility(I)V

    .line 287
    .line 288
    .line 289
    goto :goto_3

    .line 290
    :cond_6
    invoke-virtual {v10, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 291
    .line 292
    .line 293
    :try_start_0
    invoke-virtual {v11, v12}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 294
    .line 295
    .line 296
    goto :goto_3

    .line 297
    :catchall_0
    move-exception v0

    .line 298
    new-instance v2, Ljava/lang/StringBuilder;

    .line 299
    .line 300
    const-string v4, "track.catMicroIconRes=0x"

    .line 301
    .line 302
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    invoke-static {v12}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v4

    .line 309
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    const-string v4, "EqPresetsBehavior"

    .line 317
    .line 318
    invoke-static {v4, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 319
    .line 320
    .line 321
    goto :goto_3

    .line 322
    :cond_7
    const v4, 0x7f0d0459

    .line 323
    .line 324
    .line 325
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    invoke-virtual {v4, v7}, Landroid/view/View;->setVisibility(I)V

    .line 330
    .line 331
    .line 332
    const v4, 0x7f0d06e1

    .line 333
    .line 334
    .line 335
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    invoke-virtual {v4, v7}, Landroid/view/View;->setVisibility(I)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v10, v7}, Landroid/view/View;->setVisibility(I)V

    .line 346
    .line 347
    .line 348
    const v0, 0x7f0d0287

    .line 349
    .line 350
    .line 351
    invoke-virtual {v2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v11, v7}, Landroid/view/View;->setVisibility(I)V

    .line 359
    .line 360
    .line 361
    const/4 v8, 0x0

    .line 362
    :goto_3
    iput-object v8, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->P:Lׅ/m22;

    .line 363
    .line 364
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    const v2, 0x7f0d0613

    .line 369
    .line 370
    .line 371
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getResourcePackageName(I)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v2

    .line 375
    const/4 v4, 0x0

    .line 376
    :goto_4
    if-ge v4, v7, :cond_c

    .line 377
    .line 378
    aget-object v5, v6, v4

    .line 379
    .line 380
    iget-object v8, v5, Lׅ/ce1;->В:Ljava/lang/String;

    .line 381
    .line 382
    const-string v9, "id"

    .line 383
    .line 384
    invoke-virtual {v0, v8, v9, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 385
    .line 386
    .line 387
    move-result v10

    .line 388
    if-eqz v10, :cond_b

    .line 389
    .line 390
    iget-object v11, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->K:[Lcom/maxmpz/widget/base/CheckBox;

    .line 391
    .line 392
    invoke-virtual {v3, v10}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 393
    .line 394
    .line 395
    move-result-object v10

    .line 396
    check-cast v10, Lcom/maxmpz/widget/base/CheckBox;

    .line 397
    .line 398
    aput-object v10, v11, v4

    .line 399
    .line 400
    if-eqz v10, :cond_8

    .line 401
    .line 402
    invoke-virtual {v10, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 403
    .line 404
    .line 405
    :cond_8
    iget-boolean v10, v5, Lׅ/ce1;->А:Z

    .line 406
    .line 407
    if-eqz v10, :cond_a

    .line 408
    .line 409
    const-string v10, "_cont"

    .line 410
    .line 411
    invoke-virtual {v8, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v10

    .line 415
    invoke-virtual {v0, v10, v9, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 416
    .line 417
    .line 418
    move-result v9

    .line 419
    if-eqz v9, :cond_9

    .line 420
    .line 421
    iget-object v8, v1, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->H:[Lcom/maxmpz/widget/base/FastLayout;

    .line 422
    .line 423
    invoke-virtual {v3, v9}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 424
    .line 425
    .line 426
    move-result-object v9

    .line 427
    check-cast v9, Lcom/maxmpz/widget/base/FastLayout;

    .line 428
    .line 429
    aput-object v9, v8, v4

    .line 430
    .line 431
    if-eqz v9, :cond_a

    .line 432
    .line 433
    invoke-virtual {v9, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 434
    .line 435
    .line 436
    goto :goto_5

    .line 437
    :cond_9
    new-instance v0, Ljava/lang/AssertionError;

    .line 438
    .line 439
    invoke-direct {v0, v8}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 440
    .line 441
    .line 442
    throw v0

    .line 443
    :cond_a
    :goto_5
    add-int/lit8 v4, v4, 0x1

    .line 444
    .line 445
    goto :goto_4

    .line 446
    :cond_b
    new-instance v0, Ljava/lang/AssertionError;

    .line 447
    .line 448
    invoke-direct {v0, v8}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 449
    .line 450
    .line 451
    throw v0

    .line 452
    :cond_c
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/ContentValues;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->K:[Lcom/maxmpz/widget/base/CheckBox;

    .line 4
    .line 5
    array-length v3, v2

    .line 6
    if-ge v1, v3, :cond_1

    .line 7
    .line 8
    aget-object v2, v2, v1

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {v2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    check-cast v3, Lׅ/ce1;

    .line 17
    .line 18
    iget-object v3, v3, Lׅ/ce1;->В:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v2}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {p1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v1, 0x0

    .line 35
    const/4 v2, 0x0

    .line 36
    :goto_1
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->р:Lׅ/bx;

    .line 37
    .line 38
    iget v4, v3, Lׅ/bx;->A:I

    .line 39
    .line 40
    if-ge v1, v4, :cond_3

    .line 41
    .line 42
    iget-object v3, v3, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v3, [Lcom/maxmpz/widget/base/CheckBox;

    .line 45
    .line 46
    aget-object v3, v3, v1

    .line 47
    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    invoke-virtual {v3}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Lׅ/f00;

    .line 55
    .line 56
    const-string v5, "__bind_to_device_"

    .line 57
    .line 58
    invoke-static {v2, v5}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-virtual {v3}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {p1, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 71
    .line 72
    .line 73
    new-instance v3, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    const-string v5, "__device_"

    .line 76
    .line 77
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    iget v5, v4, Lׅ/f00;->A:I

    .line 88
    .line 89
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-virtual {p1, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 94
    .line 95
    .line 96
    new-instance v3, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    const-string v5, "__device_name_"

    .line 99
    .line 100
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    iget-object v5, v4, Lׅ/f00;->А:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {p1, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    new-instance v3, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    const-string v5, "__device_address_"

    .line 118
    .line 119
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    iget-object v4, v4, Lׅ/f00;->B:Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {p1, v3, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    add-int/lit8 v2, v2, 0x1

    .line 135
    .line 136
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_3
    if-lez v2, :cond_4

    .line 140
    .line 141
    const-string v1, "__num_bind_devices"

    .line 142
    .line 143
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {p1, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 148
    .line 149
    .line 150
    :cond_4
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->P:Lׅ/m22;

    .line 151
    .line 152
    if-eqz v1, :cond_7

    .line 153
    .line 154
    iget-wide v2, v1, Lׅ/m22;->В:J

    .line 155
    .line 156
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    const-string v3, "__bound_track_id"

    .line 161
    .line 162
    invoke-virtual {p1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 163
    .line 164
    .line 165
    iget-object v1, v1, Lׅ/m22;->i:Landroid/net/Uri;

    .line 166
    .line 167
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    const-string v2, "__bound_cat_uri"

    .line 172
    .line 173
    invoke-virtual {p1, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    const-string v1, "__bind_to_cat"

    .line 177
    .line 178
    invoke-virtual {p1, v1}, Landroid/content/ContentValues;->getAsBoolean(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    const-string v2, "__bind_to_track"

    .line 183
    .line 184
    invoke-virtual {p1, v2}, Landroid/content/ContentValues;->getAsBoolean(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->О:Z

    .line 189
    .line 190
    const/4 v3, 0x1

    .line 191
    if-eqz p1, :cond_5

    .line 192
    .line 193
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 194
    .line 195
    .line 196
    move-result p1

    .line 197
    if-eqz p1, :cond_5

    .line 198
    .line 199
    const/4 p1, 0x1

    .line 200
    goto :goto_2

    .line 201
    :cond_5
    const/4 p1, 0x0

    .line 202
    :goto_2
    if-ne v2, p1, :cond_6

    .line 203
    .line 204
    if-eqz v1, :cond_7

    .line 205
    .line 206
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 207
    .line 208
    .line 209
    move-result p1

    .line 210
    if-eqz p1, :cond_7

    .line 211
    .line 212
    :cond_6
    return v3

    .line 213
    :cond_7
    return v0
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0092

    .line 2
    .line 3
    .line 4
    if-eq p2, p1, :cond_1

    .line 5
    .line 6
    const p1, 0x7f0d02c8

    .line 7
    .line 8
    .line 9
    if-ne p2, p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->А()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->B:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->А()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->B:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final А()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->x:Lׅ/ez0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/ez0;->В()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->x:Lׅ/ez0;

    .line 10
    .line 11
    :cond_0
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->y:J

    .line 12
    .line 13
    const-wide/16 v4, 0x0

    .line 14
    .line 15
    cmp-long v0, v2, v4

    .line 16
    .line 17
    if-eqz v0, :cond_5

    .line 18
    .line 19
    if-eqz v0, :cond_4

    .line 20
    .line 21
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->X:Landroid/view/View;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "__DataAPI"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lׅ/yq;

    .line 38
    .line 39
    iget-object v2, v1, Lׅ/yq;->А:Lׅ/e10;

    .line 40
    .line 41
    instance-of v3, v0, Landroid/app/Application;

    .line 42
    .line 43
    if-nez v3, :cond_1

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :cond_1
    const-string v3, "RestLibrary"

    .line 50
    .line 51
    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lׅ/bf1;

    .line 56
    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    new-instance v3, Lׅ/g00;

    .line 60
    .line 61
    iget-wide v6, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->y:J

    .line 62
    .line 63
    iget-object v8, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->P:Lׅ/m22;

    .line 64
    .line 65
    if-eqz v8, :cond_2

    .line 66
    .line 67
    iget-wide v4, v8, Lׅ/m22;->В:J

    .line 68
    .line 69
    :cond_2
    invoke-direct {v3, v6, v7, v4, v5}, Lׅ/g00;-><init>(JJ)V

    .line 70
    .line 71
    .line 72
    new-instance v4, Lׅ/e00;

    .line 73
    .line 74
    invoke-direct {v4, p0, v1, v0}, Lׅ/e00;-><init>(Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;Lׅ/yq;Lׅ/bf1;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2}, Lׅ/e10;->B()Lׅ/hd;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, v4, Lׅ/ez0;->X:Lׅ/a10;

    .line 82
    .line 83
    new-instance v0, Lׅ/r8;

    .line 84
    .line 85
    const/4 v1, 0x4

    .line 86
    invoke-direct {v0, v1, p0}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4, v0}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 90
    .line 91
    .line 92
    iget-object v1, v2, Lׅ/e10;->В:Lׅ/gd;

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v3}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 98
    .line 99
    .line 100
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->x:Lׅ/ez0;

    .line 101
    .line 102
    return-void

    .line 103
    :cond_3
    new-instance v0, Ljava/lang/AssertionError;

    .line 104
    .line 105
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 106
    .line 107
    .line 108
    throw v0

    .line 109
    :cond_4
    new-instance v0, Ljava/lang/AssertionError;

    .line 110
    .line 111
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 112
    .line 113
    .line 114
    throw v0

    .line 115
    :cond_5
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->В(Lׅ/g00;)V

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method public final В(Lׅ/g00;)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->X:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const v4, 0x7f0d0033

    .line 12
    .line 13
    .line 14
    invoke-static {v3, v4}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    const v5, 0x7f0d00bd

    .line 19
    .line 20
    .line 21
    invoke-interface {v4, v5}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v9

    .line 25
    const v5, 0x7f0d00bb

    .line 26
    .line 27
    .line 28
    invoke-interface {v4, v5}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 29
    .line 30
    .line 31
    move-result v11

    .line 32
    new-instance v4, Lׅ/xf0;

    .line 33
    .line 34
    invoke-direct {v4}, Lׅ/xf0;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-static {v9}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    const-class v13, Lׅ/f00;

    .line 42
    .line 43
    const/4 v14, 0x3

    .line 44
    const/4 v15, 0x2

    .line 45
    const/4 v6, 0x0

    .line 46
    if-nez v5, :cond_2

    .line 47
    .line 48
    invoke-static {v9}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-nez v5, :cond_2

    .line 53
    .line 54
    if-eqz v11, :cond_0

    .line 55
    .line 56
    const/4 v5, 0x5

    .line 57
    if-eq v11, v5, :cond_0

    .line 58
    .line 59
    if-eq v11, v15, :cond_0

    .line 60
    .line 61
    if-eq v11, v14, :cond_0

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    invoke-virtual {v4, v11}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    check-cast v5, Lׅ/bx;

    .line 69
    .line 70
    if-nez v5, :cond_1

    .line 71
    .line 72
    new-instance v5, Lׅ/bx;

    .line 73
    .line 74
    invoke-direct {v5, v13}, Lׅ/bx;-><init>(Ljava/lang/Class;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4, v11, v5}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    :cond_1
    move-object v7, v6

    .line 81
    new-instance v6, Lׅ/f00;

    .line 82
    .line 83
    move-object v10, v7

    .line 84
    const-wide/16 v7, 0x0

    .line 85
    .line 86
    const/4 v12, 0x0

    .line 87
    move-object/from16 v16, v10

    .line 88
    .line 89
    move-object v10, v9

    .line 90
    invoke-direct/range {v6 .. v12}, Lׅ/f00;-><init>(JLjava/lang/String;Ljava/lang/String;IZ)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v5, v6}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    :goto_0
    const/4 v6, 0x0

    .line 98
    :goto_1
    iget-object v5, v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->Р:[Lׅ/ce1;

    .line 99
    .line 100
    const/4 v7, 0x0

    .line 101
    if-eqz v1, :cond_d

    .line 102
    .line 103
    iget-object v8, v1, Lׅ/g00;->А:Landroid/database/Cursor;

    .line 104
    .line 105
    const/4 v9, 0x1

    .line 106
    if-eqz v8, :cond_6

    .line 107
    .line 108
    :goto_2
    invoke-interface {v8}, Landroid/database/Cursor;->moveToNext()Z

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    if-eqz v10, :cond_5

    .line 113
    .line 114
    invoke-interface {v8, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 115
    .line 116
    .line 117
    move-result-wide v10

    .line 118
    invoke-interface {v8, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 119
    .line 120
    .line 121
    move-result v12

    .line 122
    invoke-interface {v8, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v22

    .line 126
    invoke-interface {v8, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v15

    .line 130
    if-eqz v6, :cond_3

    .line 131
    .line 132
    iget v14, v6, Lׅ/f00;->A:I

    .line 133
    .line 134
    if-ne v14, v12, :cond_3

    .line 135
    .line 136
    iget-object v14, v6, Lׅ/f00;->B:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v14

    .line 142
    if-eqz v14, :cond_3

    .line 143
    .line 144
    iput-wide v10, v6, Lׅ/f00;->В:J

    .line 145
    .line 146
    iput-boolean v9, v6, Lׅ/f00;->х:Z

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_3
    invoke-virtual {v4, v12}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v14

    .line 153
    check-cast v14, Lׅ/bx;

    .line 154
    .line 155
    if-nez v14, :cond_4

    .line 156
    .line 157
    new-instance v14, Lׅ/bx;

    .line 158
    .line 159
    invoke-direct {v14, v13}, Lׅ/bx;-><init>(Ljava/lang/Class;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v4, v12, v14}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    :cond_4
    new-instance v18, Lׅ/f00;

    .line 166
    .line 167
    const/16 v24, 0x1

    .line 168
    .line 169
    move-wide/from16 v19, v10

    .line 170
    .line 171
    move/from16 v23, v12

    .line 172
    .line 173
    move-object/from16 v21, v15

    .line 174
    .line 175
    invoke-direct/range {v18 .. v24}, Lׅ/f00;-><init>(JLjava/lang/String;Ljava/lang/String;IZ)V

    .line 176
    .line 177
    .line 178
    move-object/from16 v10, v18

    .line 179
    .line 180
    invoke-virtual {v14, v10}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    :goto_3
    const/4 v14, 0x3

    .line 184
    const/4 v15, 0x2

    .line 185
    goto :goto_2

    .line 186
    :cond_5
    invoke-interface {v8}, Landroid/database/Cursor;->close()V

    .line 187
    .line 188
    .line 189
    :cond_6
    iget-boolean v6, v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->p:Z

    .line 190
    .line 191
    if-nez v6, :cond_d

    .line 192
    .line 193
    iget-object v1, v1, Lׅ/g00;->A:Landroid/database/Cursor;

    .line 194
    .line 195
    if-eqz v1, :cond_c

    .line 196
    .line 197
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 198
    .line 199
    .line 200
    move-result v6

    .line 201
    if-eqz v6, :cond_b

    .line 202
    .line 203
    const/4 v6, 0x0

    .line 204
    const/4 v8, 0x0

    .line 205
    :goto_4
    array-length v10, v5

    .line 206
    if-ge v6, v10, :cond_b

    .line 207
    .line 208
    aget-object v10, v5, v6

    .line 209
    .line 210
    iget-boolean v11, v10, Lׅ/ce1;->A:Z

    .line 211
    .line 212
    const-wide/16 v12, 0x0

    .line 213
    .line 214
    if-eqz v11, :cond_8

    .line 215
    .line 216
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 217
    .line 218
    .line 219
    move-result-wide v10

    .line 220
    cmp-long v14, v10, v12

    .line 221
    .line 222
    if-eqz v14, :cond_7

    .line 223
    .line 224
    const/4 v10, 0x1

    .line 225
    goto :goto_5

    .line 226
    :cond_7
    const/4 v10, 0x0

    .line 227
    :goto_5
    add-int/lit8 v8, v8, 0x1

    .line 228
    .line 229
    goto :goto_7

    .line 230
    :cond_8
    iget-object v10, v10, Lׅ/ce1;->В:Ljava/lang/String;

    .line 231
    .line 232
    const-string v11, "__bind_to_track"

    .line 233
    .line 234
    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v10

    .line 238
    if-eqz v10, :cond_a

    .line 239
    .line 240
    invoke-interface {v1}, Landroid/database/Cursor;->getColumnCount()I

    .line 241
    .line 242
    .line 243
    move-result v10

    .line 244
    sub-int/2addr v10, v9

    .line 245
    invoke-interface {v1, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 246
    .line 247
    .line 248
    move-result-wide v10

    .line 249
    cmp-long v14, v10, v12

    .line 250
    .line 251
    if-eqz v14, :cond_9

    .line 252
    .line 253
    const/4 v10, 0x1

    .line 254
    goto :goto_6

    .line 255
    :cond_9
    const/4 v10, 0x0

    .line 256
    :goto_6
    iput-boolean v10, v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->О:Z

    .line 257
    .line 258
    :goto_7
    iget-object v11, v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->K:[Lcom/maxmpz/widget/base/CheckBox;

    .line 259
    .line 260
    aget-object v11, v11, v6

    .line 261
    .line 262
    if-eqz v11, :cond_a

    .line 263
    .line 264
    invoke-virtual {v11, v10}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v11}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 268
    .line 269
    .line 270
    :cond_a
    add-int/lit8 v6, v6, 0x1

    .line 271
    .line 272
    goto :goto_4

    .line 273
    :cond_b
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 274
    .line 275
    .line 276
    :cond_c
    iput-boolean v9, v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->p:Z

    .line 277
    .line 278
    :cond_d
    const v1, 0x7f0803b6

    .line 279
    .line 280
    .line 281
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    const/4 v1, 0x0

    .line 285
    :goto_8
    iget-object v6, v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->H:[Lcom/maxmpz/widget/base/FastLayout;

    .line 286
    .line 287
    array-length v8, v6

    .line 288
    if-ge v1, v8, :cond_12

    .line 289
    .line 290
    aget-object v6, v6, v1

    .line 291
    .line 292
    if-eqz v6, :cond_11

    .line 293
    .line 294
    invoke-virtual {v6}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 295
    .line 296
    .line 297
    aget-object v8, v5, v1

    .line 298
    .line 299
    iget v9, v8, Lׅ/ce1;->B:I

    .line 300
    .line 301
    invoke-virtual {v4, v9}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v9

    .line 305
    check-cast v9, Lׅ/bx;

    .line 306
    .line 307
    iget v8, v8, Lׅ/ce1;->B:I

    .line 308
    .line 309
    invoke-static {v3, v8}, Lׅ/f11;->К(Landroid/content/Context;I)I

    .line 310
    .line 311
    .line 312
    move-result v8

    .line 313
    if-nez v9, :cond_e

    .line 314
    .line 315
    goto/16 :goto_c

    .line 316
    .line 317
    :cond_e
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 318
    .line 319
    .line 320
    move-result-object v10

    .line 321
    const/4 v11, 0x0

    .line 322
    :goto_9
    iget v12, v9, Lׅ/bx;->A:I

    .line 323
    .line 324
    if-ge v11, v12, :cond_11

    .line 325
    .line 326
    iget-object v12, v9, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 327
    .line 328
    check-cast v12, [Lׅ/f00;

    .line 329
    .line 330
    aget-object v12, v12, v11

    .line 331
    .line 332
    invoke-virtual {v6, v12}, Landroid/view/View;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    .line 333
    .line 334
    .line 335
    move-result-object v13

    .line 336
    check-cast v13, Lcom/maxmpz/widget/base/CheckBox;

    .line 337
    .line 338
    if-eqz v13, :cond_f

    .line 339
    .line 340
    invoke-virtual {v13, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 341
    .line 342
    .line 343
    move/from16 v16, v1

    .line 344
    .line 345
    move-object/from16 v17, v2

    .line 346
    .line 347
    const/4 v15, 0x0

    .line 348
    goto :goto_b

    .line 349
    :cond_f
    new-instance v13, Lcom/maxmpz/widget/base/FastTextView;

    .line 350
    .line 351
    const v14, 0x7f010793

    .line 352
    .line 353
    .line 354
    const/4 v15, 0x0

    .line 355
    invoke-direct {v13, v10, v15, v14, v7}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v13, v8}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 359
    .line 360
    .line 361
    move/from16 v16, v1

    .line 362
    .line 363
    new-instance v1, Lׅ/f30;

    .line 364
    .line 365
    invoke-direct {v1, v10, v15, v14, v7}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v6, v13, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 369
    .line 370
    .line 371
    new-instance v1, Lcom/maxmpz/widget/base/CheckBox;

    .line 372
    .line 373
    const v13, 0x7f010794

    .line 374
    .line 375
    .line 376
    invoke-direct {v1, v10, v15, v13, v7}, Landroid/widget/CheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 377
    .line 378
    .line 379
    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 380
    .line 381
    move-object/from16 v17, v2

    .line 382
    .line 383
    const/16 v2, 0x1a

    .line 384
    .line 385
    if-ge v14, v2, :cond_10

    .line 386
    .line 387
    invoke-static {v1, v10, v15, v13, v7}, Lׅ/t02;->В(Landroid/widget/TextView;Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 388
    .line 389
    .line 390
    goto :goto_a

    .line 391
    :cond_10
    invoke-static {v1, v10, v15, v13, v7}, Lׅ/t02;->B(Landroid/widget/TextView;Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 392
    .line 393
    .line 394
    :goto_a
    iget-boolean v2, v12, Lׅ/f00;->х:Z

    .line 395
    .line 396
    invoke-virtual {v1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v1}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 403
    .line 404
    .line 405
    iget-object v2, v12, Lׅ/f00;->А:Ljava/lang/String;

    .line 406
    .line 407
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 408
    .line 409
    .line 410
    new-instance v2, Lׅ/f30;

    .line 411
    .line 412
    invoke-direct {v2, v10, v15, v13, v7}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v6, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 416
    .line 417
    .line 418
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->р:Lׅ/bx;

    .line 419
    .line 420
    invoke-virtual {v2, v1}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 421
    .line 422
    .line 423
    :goto_b
    add-int/lit8 v11, v11, 0x1

    .line 424
    .line 425
    move/from16 v1, v16

    .line 426
    .line 427
    move-object/from16 v2, v17

    .line 428
    .line 429
    goto :goto_9

    .line 430
    :cond_11
    :goto_c
    move/from16 v16, v1

    .line 431
    .line 432
    move-object/from16 v17, v2

    .line 433
    .line 434
    const/4 v15, 0x0

    .line 435
    add-int/lit8 v1, v16, 0x1

    .line 436
    .line 437
    move-object/from16 v2, v17

    .line 438
    .line 439
    goto/16 :goto_8

    .line 440
    .line 441
    :cond_12
    return-void
.end method
