.class public final synthetic Lׅ/bd;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/bd;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/bd;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lׅ/bd;->B:I

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    iget-object v5, v0, Lׅ/bd;->A:Ljava/lang/Object;

    .line 10
    .line 11
    packed-switch v2, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast v5, Lru/rustore/sdk/pay/internal/wr;

    .line 15
    .line 16
    invoke-static {v5, v1}, Lru/rustore/sdk/pay/internal/wr;->a(Lru/rustore/sdk/pay/internal/wr;Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    check-cast v5, Lru/rustore/sdk/pay/internal/l2;

    .line 21
    .line 22
    invoke-static {v5, v1}, Lru/rustore/sdk/pay/internal/l2;->a(Lru/rustore/sdk/pay/internal/l2;Landroid/view/View;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    check-cast v5, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 27
    .line 28
    sget-object v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->c:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const v2, 0x7f0d0582

    .line 38
    .line 39
    .line 40
    if-ne v1, v2, :cond_0

    .line 41
    .line 42
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->В()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const v2, 0x7f0d0583

    .line 47
    .line 48
    .line 49
    if-ne v1, v2, :cond_3

    .line 50
    .line 51
    iget-object v1, v5, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->o:Lׅ/fo1;

    .line 52
    .line 53
    if-nez v1, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-object v1, v1, Lׅ/fo1;->B:Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;

    .line 57
    .line 58
    iget-object v1, v1, Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;->G:Lcom/maxmpz/widget/base/EditText;

    .line 59
    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-lez v2, :cond_2

    .line 71
    .line 72
    const-string v2, ""

    .line 73
    .line 74
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->В()V

    .line 79
    .line 80
    .line 81
    :cond_3
    :goto_0
    return-void

    .line 82
    :pswitch_2
    check-cast v5, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    .line 83
    .line 84
    invoke-static {v5, v1}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->a(Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;Landroid/view/View;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :pswitch_3
    check-cast v5, Lׅ/mv0;

    .line 89
    .line 90
    iget-object v2, v5, Lׅ/mv0;->К:Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;

    .line 91
    .line 92
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    move-object v7, v3

    .line 97
    :goto_1
    instance-of v8, v6, Landroid/view/View;

    .line 98
    .line 99
    if-eqz v8, :cond_4

    .line 100
    .line 101
    move-object v7, v6

    .line 102
    check-cast v7, Landroid/view/View;

    .line 103
    .line 104
    invoke-virtual {v7}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    instance-of v8, v7, Lׅ/lv0;

    .line 109
    .line 110
    if-nez v8, :cond_4

    .line 111
    .line 112
    invoke-interface {v6}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    goto :goto_1

    .line 117
    :cond_4
    const-class v6, Landroid/widget/AdapterView;

    .line 118
    .line 119
    invoke-static {v1, v6, v3}, Lcom/maxmpz/utils/AUtils;->O(Landroid/view/View;Ljava/lang/Class;Landroid/view/ViewGroup;)Landroid/view/ViewGroup;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    const/4 v8, 0x1

    .line 124
    if-eqz v6, :cond_5

    .line 125
    .line 126
    invoke-virtual {v6}, Landroid/view/View;->isEnabled()Z

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    if-nez v6, :cond_5

    .line 131
    .line 132
    const/4 v6, 0x1

    .line 133
    goto :goto_2

    .line 134
    :cond_5
    const/4 v6, 0x0

    .line 135
    :goto_2
    instance-of v9, v7, Lׅ/lv0;

    .line 136
    .line 137
    if-eqz v9, :cond_15

    .line 138
    .line 139
    check-cast v7, Lׅ/lv0;

    .line 140
    .line 141
    iget-object v7, v7, Lׅ/lv0;->x:Lׅ/m40;

    .line 142
    .line 143
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    const v10, 0x7f0d01f0

    .line 148
    .line 149
    .line 150
    if-ne v9, v10, :cond_e

    .line 151
    .line 152
    check-cast v1, Landroid/widget/CheckBox;

    .line 153
    .line 154
    if-eqz v6, :cond_6

    .line 155
    .line 156
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->toggle()V

    .line 157
    .line 158
    .line 159
    goto/16 :goto_9

    .line 160
    .line 161
    :cond_6
    if-eqz v2, :cond_d

    .line 162
    .line 163
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    iget-object v3, v2, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 168
    .line 169
    iget-object v6, v2, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/ue0;

    .line 170
    .line 171
    iget-object v9, v7, Lׅ/m40;->X:Ljava/lang/String;

    .line 172
    .line 173
    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 174
    .line 175
    invoke-virtual {v9, v10}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v6, v7}, Lׅ/ue0;->Х(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v10

    .line 182
    move-object v15, v10

    .line 183
    check-cast v15, Lׅ/m40;

    .line 184
    .line 185
    iget-boolean v10, v7, Lׅ/m40;->р:Z

    .line 186
    .line 187
    if-eq v1, v10, :cond_d

    .line 188
    .line 189
    invoke-virtual {v2, v7, v1}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->w1(Lׅ/m40;Z)V

    .line 190
    .line 191
    .line 192
    if-eqz v1, :cond_7

    .line 193
    .line 194
    invoke-virtual {v2, v9}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->u1(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    :goto_3
    if-eqz v15, :cond_d

    .line 198
    .line 199
    iget-boolean v1, v15, Lׅ/m40;->р:Z

    .line 200
    .line 201
    if-nez v1, :cond_d

    .line 202
    .line 203
    iput-boolean v8, v15, Lׅ/m40;->P:Z

    .line 204
    .line 205
    invoke-virtual {v6, v15}, Lׅ/ue0;->Х(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    move-object v15, v1

    .line 210
    check-cast v15, Lׅ/m40;

    .line 211
    .line 212
    goto :goto_3

    .line 213
    :cond_7
    invoke-virtual {v3}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    :cond_8
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 218
    .line 219
    .line 220
    move-result v10

    .line 221
    if-eqz v10, :cond_9

    .line 222
    .line 223
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v10

    .line 227
    move-object v12, v10

    .line 228
    check-cast v12, Ljava/lang/String;

    .line 229
    .line 230
    const/4 v13, 0x0

    .line 231
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 232
    .line 233
    .line 234
    move-result v14

    .line 235
    const/4 v10, 0x0

    .line 236
    const/4 v11, 0x0

    .line 237
    invoke-virtual/range {v9 .. v14}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 238
    .line 239
    .line 240
    move-result v10

    .line 241
    if-eqz v10, :cond_8

    .line 242
    .line 243
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 244
    .line 245
    .line 246
    goto :goto_4

    .line 247
    :cond_9
    move-object v1, v7

    .line 248
    move-object v7, v15

    .line 249
    :goto_5
    if-eqz v7, :cond_d

    .line 250
    .line 251
    iget-boolean v9, v7, Lׅ/m40;->р:Z

    .line 252
    .line 253
    if-eqz v9, :cond_b

    .line 254
    .line 255
    iput-boolean v4, v7, Lׅ/m40;->р:Z

    .line 256
    .line 257
    invoke-virtual {v6, v7}, Lׅ/ue0;->A(Ljava/lang/Object;)Lׅ/te0;

    .line 258
    .line 259
    .line 260
    move-result-object v9

    .line 261
    iget-object v9, v9, Lׅ/te0;->y:Ljava/util/LinkedList;

    .line 262
    .line 263
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 264
    .line 265
    .line 266
    move-result-object v9

    .line 267
    :cond_a
    :goto_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 268
    .line 269
    .line 270
    move-result v10

    .line 271
    if-eqz v10, :cond_b

    .line 272
    .line 273
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v10

    .line 277
    check-cast v10, Lׅ/te0;

    .line 278
    .line 279
    iget-object v10, v10, Lׅ/te0;->B:Ljava/lang/Object;

    .line 280
    .line 281
    check-cast v10, Lׅ/m40;

    .line 282
    .line 283
    if-eq v10, v1, :cond_a

    .line 284
    .line 285
    iget-object v10, v10, Lׅ/m40;->X:Ljava/lang/String;

    .line 286
    .line 287
    invoke-virtual {v2, v10}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->u1(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    iput-boolean v8, v7, Lׅ/m40;->P:Z

    .line 291
    .line 292
    goto :goto_6

    .line 293
    :cond_b
    iget-object v1, v7, Lׅ/m40;->X:Ljava/lang/String;

    .line 294
    .line 295
    invoke-static {v1, v3}, Lׅ/s21;->о(Ljava/lang/String;Ljava/util/Set;)I

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    const/4 v9, -0x1

    .line 300
    if-ne v1, v9, :cond_c

    .line 301
    .line 302
    const/4 v1, 0x1

    .line 303
    goto :goto_7

    .line 304
    :cond_c
    const/4 v1, 0x0

    .line 305
    :goto_7
    iput-boolean v1, v7, Lׅ/m40;->P:Z

    .line 306
    .line 307
    invoke-virtual {v6, v7}, Lׅ/ue0;->Х(Ljava/lang/Object;)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    check-cast v1, Lׅ/m40;

    .line 312
    .line 313
    move-object/from16 v26, v7

    .line 314
    .line 315
    move-object v7, v1

    .line 316
    move-object/from16 v1, v26

    .line 317
    .line 318
    goto :goto_5

    .line 319
    :cond_d
    iget-object v1, v5, Lׅ/mv0;->В:Lׅ/ue0;

    .line 320
    .line 321
    invoke-virtual {v1}, Lׅ/ue0;->x()V

    .line 322
    .line 323
    .line 324
    goto/16 :goto_9

    .line 325
    .line 326
    :cond_e
    const v1, 0x7f0d0265

    .line 327
    .line 328
    .line 329
    if-eq v9, v1, :cond_12

    .line 330
    .line 331
    const v1, 0x7f0d0641

    .line 332
    .line 333
    .line 334
    if-ne v9, v1, :cond_f

    .line 335
    .line 336
    goto/16 :goto_8

    .line 337
    .line 338
    :cond_f
    const v1, 0x7f0d0640

    .line 339
    .line 340
    .line 341
    if-ne v9, v1, :cond_15

    .line 342
    .line 343
    if-nez v6, :cond_15

    .line 344
    .line 345
    if-eqz v2, :cond_15

    .line 346
    .line 347
    instance-of v1, v7, Lׅ/l40;

    .line 348
    .line 349
    const v4, 0x7f080169

    .line 350
    .line 351
    .line 352
    const v5, 0x7f010475

    .line 353
    .line 354
    .line 355
    const v6, 0x7f080862

    .line 356
    .line 357
    .line 358
    if-eqz v1, :cond_10

    .line 359
    .line 360
    move-object v1, v7

    .line 361
    check-cast v1, Lׅ/l40;

    .line 362
    .line 363
    iget-boolean v8, v1, Lׅ/l40;->C:Z

    .line 364
    .line 365
    if-eqz v8, :cond_10

    .line 366
    .line 367
    new-instance v7, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 368
    .line 369
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 370
    .line 371
    .line 372
    move-result-object v8

    .line 373
    invoke-direct {v7, v8}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v7, v6}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 377
    .line 378
    .line 379
    move-result-object v7

    .line 380
    const v8, 0x7f080866

    .line 381
    .line 382
    .line 383
    invoke-virtual {v7, v8}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 384
    .line 385
    .line 386
    move-result-object v7

    .line 387
    invoke-virtual {v7, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIconAttribute(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 388
    .line 389
    .line 390
    move-result-object v5

    .line 391
    new-instance v7, Lׅ/z2;

    .line 392
    .line 393
    const/16 v8, 0x9

    .line 394
    .line 395
    invoke-direct {v7, v2, v8, v1}, Lׅ/z2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v5, v6, v7}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 399
    .line 400
    .line 401
    move-result-object v1

    .line 402
    invoke-virtual {v1, v4, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 403
    .line 404
    .line 405
    move-result-object v1

    .line 406
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 407
    .line 408
    .line 409
    goto/16 :goto_9

    .line 410
    .line 411
    :cond_10
    iget-object v1, v7, Lׅ/m40;->X:Ljava/lang/String;

    .line 412
    .line 413
    invoke-static {v1}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 414
    .line 415
    .line 416
    move-result v1

    .line 417
    if-nez v1, :cond_11

    .line 418
    .line 419
    goto/16 :goto_9

    .line 420
    .line 421
    :cond_11
    new-instance v1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 422
    .line 423
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 424
    .line 425
    .line 426
    move-result-object v8

    .line 427
    invoke-direct {v1, v8}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 428
    .line 429
    .line 430
    const v8, 0x7f080864

    .line 431
    .line 432
    .line 433
    invoke-virtual {v1, v8}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    const v8, 0x7f080865

    .line 438
    .line 439
    .line 440
    invoke-virtual {v1, v8}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 441
    .line 442
    .line 443
    move-result-object v1

    .line 444
    invoke-virtual {v1, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIconAttribute(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    new-instance v5, Lׅ/z2;

    .line 449
    .line 450
    const/16 v8, 0xa

    .line 451
    .line 452
    invoke-direct {v5, v2, v8, v7}, Lׅ/z2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v1, v6, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 456
    .line 457
    .line 458
    move-result-object v1

    .line 459
    invoke-virtual {v1, v4, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 464
    .line 465
    .line 466
    goto/16 :goto_9

    .line 467
    .line 468
    :cond_12
    :goto_8
    if-nez v6, :cond_15

    .line 469
    .line 470
    if-eqz v2, :cond_15

    .line 471
    .line 472
    instance-of v1, v7, Lׅ/l40;

    .line 473
    .line 474
    if-eqz v1, :cond_15

    .line 475
    .line 476
    move-object v1, v7

    .line 477
    check-cast v1, Lׅ/l40;

    .line 478
    .line 479
    iget-boolean v1, v1, Lׅ/l40;->о:Z

    .line 480
    .line 481
    if-eqz v1, :cond_15

    .line 482
    .line 483
    iget-object v15, v7, Lׅ/m40;->X:Ljava/lang/String;

    .line 484
    .line 485
    iput-object v15, v2, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->J:Ljava/lang/String;

    .line 486
    .line 487
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 488
    .line 489
    .line 490
    move-result-object v1

    .line 491
    const/16 v3, 0x4e22

    .line 492
    .line 493
    invoke-virtual {v1, v3}, Lcom/maxmpz/audioplayer/common/BaseActivity;->ignoreNextActivityResultForPermission(I)V

    .line 494
    .line 495
    .line 496
    invoke-static {v15}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 497
    .line 498
    .line 499
    move-result v1

    .line 500
    const v3, 0x7f0d0042

    .line 501
    .line 502
    .line 503
    const v5, 0x7f0d015c

    .line 504
    .line 505
    .line 506
    if-eqz v1, :cond_13

    .line 507
    .line 508
    iget-object v1, v2, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->F:Lׅ/gk1;

    .line 509
    .line 510
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 511
    .line 512
    .line 513
    move-result-object v6

    .line 514
    invoke-virtual {v1, v6, v15}, Lׅ/gk1;->X(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 515
    .line 516
    .line 517
    move-result-object v19

    .line 518
    iput-boolean v8, v2, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 519
    .line 520
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 521
    .line 522
    .line 523
    move-result-object v1

    .line 524
    invoke-static {v1, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 525
    .line 526
    .line 527
    move-result-object v1

    .line 528
    new-instance v16, Lׅ/h31;

    .line 529
    .line 530
    const/16 v24, 0x0

    .line 531
    .line 532
    const/16 v25, 0x1

    .line 533
    .line 534
    const/16 v17, 0x1

    .line 535
    .line 536
    const/16 v18, 0x0

    .line 537
    .line 538
    const/16 v20, 0x0

    .line 539
    .line 540
    const/16 v21, 0x0

    .line 541
    .line 542
    const-string v22, ""

    .line 543
    .line 544
    const-string v23, ""

    .line 545
    .line 546
    invoke-direct/range {v16 .. v25}, Lׅ/h31;-><init>(ZZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 547
    .line 548
    .line 549
    move-object/from16 v2, v16

    .line 550
    .line 551
    invoke-interface {v1, v3, v4, v4, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 552
    .line 553
    .line 554
    goto :goto_9

    .line 555
    :cond_13
    invoke-static {v15}, Lׅ/fk1;->o(Ljava/lang/String;)Z

    .line 556
    .line 557
    .line 558
    move-result v1

    .line 559
    if-eqz v1, :cond_14

    .line 560
    .line 561
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 562
    .line 563
    .line 564
    move-result-object v1

    .line 565
    invoke-static {v1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 566
    .line 567
    .line 568
    move-result-object v1

    .line 569
    invoke-static {v1, v4}, Lׅ/ip0;->х(Landroid/app/Activity;Z)Z

    .line 570
    .line 571
    .line 572
    move-result v1

    .line 573
    iput-boolean v1, v2, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->V:Z

    .line 574
    .line 575
    goto :goto_9

    .line 576
    :cond_14
    invoke-static {v15}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 577
    .line 578
    .line 579
    move-result v1

    .line 580
    if-eqz v1, :cond_15

    .line 581
    .line 582
    iput-boolean v4, v2, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 583
    .line 584
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 585
    .line 586
    .line 587
    move-result-object v1

    .line 588
    invoke-static {v1, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 589
    .line 590
    .line 591
    move-result-object v1

    .line 592
    new-instance v9, Lׅ/h31;

    .line 593
    .line 594
    const/16 v17, 0x0

    .line 595
    .line 596
    const/16 v18, 0x1

    .line 597
    .line 598
    const/4 v10, 0x0

    .line 599
    const/4 v11, 0x1

    .line 600
    const/4 v12, 0x0

    .line 601
    const/4 v13, 0x0

    .line 602
    const/4 v14, 0x0

    .line 603
    const/16 v16, 0x0

    .line 604
    .line 605
    invoke-direct/range {v9 .. v18}, Lׅ/h31;-><init>(ZZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 606
    .line 607
    .line 608
    invoke-interface {v1, v3, v4, v4, v9}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 609
    .line 610
    .line 611
    :cond_15
    :goto_9
    return-void

    .line 612
    :pswitch_4
    check-cast v5, Lׅ/cd;

    .line 613
    .line 614
    iget-object v1, v5, Lׅ/c4;->P:Ljava/lang/Object;

    .line 615
    .line 616
    check-cast v1, Landroid/content/Context;

    .line 617
    .line 618
    const v2, 0x7f0d015d

    .line 619
    .line 620
    .line 621
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 622
    .line 623
    .line 624
    move-result-object v1

    .line 625
    const v2, 0x7f0d005a

    .line 626
    .line 627
    .line 628
    invoke-interface {v1, v2, v4, v4, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 629
    .line 630
    .line 631
    return-void

    .line 632
    nop

    .line 633
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
