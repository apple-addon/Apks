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
    return-void

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    check-cast v5, Lkotlin/jvm/functions/Function0;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    .line 24
    invoke-interface {v5}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_1
    return-void

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_2
    check-cast v5, Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 35
    .line 36
    sget-object v2, Lcom/auris/audioplayer/preference/SettingsActivity;->С:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    const v2, 0x7f0d0582

    .line 46
    .line 47
    .line 48
    if-ne v1, v2, :cond_0

    .line 49
    .line 50
    invoke-virtual {v5}, Lcom/auris/audioplayer/preference/SettingsActivity;->В()V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const v2, 0x7f0d0583

    .line 55
    .line 56
    .line 57
    if-ne v1, v2, :cond_3

    .line 58
    .line 59
    iget-object v1, v5, Lcom/auris/audioplayer/preference/SettingsActivity;->о:Lׅ/sp1;

    .line 60
    .line 61
    if-nez v1, :cond_1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iget-object v1, v1, Lׅ/sp1;->B:Lcom/auris/audioplayer/preference/SettingsSearchLayout;

    .line 65
    .line 66
    iget-object v1, v1, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->G:Lcom/auris/widget/base/EditText;

    .line 67
    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-lez v2, :cond_2

    .line 79
    .line 80
    const-string v2, ""

    .line 81
    .line 82
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    invoke-virtual {v5}, Lcom/auris/audioplayer/preference/SettingsActivity;->В()V

    .line 87
    .line 88
    .line 89
    :cond_3
    :goto_0
    return-void

    .line 90
    :pswitch_3
    return-void

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :pswitch_4
    check-cast v5, Lׅ/tw0;

    .line 97
    .line 98
    iget-object v2, v5, Lׅ/tw0;->К:Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;

    .line 99
    .line 100
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    move-object v7, v3

    .line 105
    :goto_1
    instance-of v8, v6, Landroid/view/View;

    .line 106
    .line 107
    if-eqz v8, :cond_4

    .line 108
    .line 109
    move-object v7, v6

    .line 110
    check-cast v7, Landroid/view/View;

    .line 111
    .line 112
    invoke-virtual {v7}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    instance-of v8, v7, Lׅ/sw0;

    .line 117
    .line 118
    if-nez v8, :cond_4

    .line 119
    .line 120
    invoke-interface {v6}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    goto :goto_1

    .line 125
    :cond_4
    const-class v6, Landroid/widget/AdapterView;

    .line 126
    .line 127
    invoke-static {v1, v6, v3}, Lcom/auris/utils/AUtils;->O(Landroid/view/View;Ljava/lang/Class;Landroid/view/ViewGroup;)Landroid/view/ViewGroup;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    const/4 v8, 0x1

    .line 132
    if-eqz v6, :cond_5

    .line 133
    .line 134
    invoke-virtual {v6}, Landroid/view/View;->isEnabled()Z

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    if-nez v6, :cond_5

    .line 139
    .line 140
    const/4 v6, 0x1

    .line 141
    goto :goto_2

    .line 142
    :cond_5
    const/4 v6, 0x0

    .line 143
    :goto_2
    instance-of v9, v7, Lׅ/sw0;

    .line 144
    .line 145
    if-eqz v9, :cond_15

    .line 146
    .line 147
    check-cast v7, Lׅ/sw0;

    .line 148
    .line 149
    iget-object v7, v7, Lׅ/sw0;->x:Lׅ/x50;

    .line 150
    .line 151
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 152
    .line 153
    .line 154
    move-result v9

    .line 155
    const v10, 0x7f0d01f0

    .line 156
    .line 157
    .line 158
    if-ne v9, v10, :cond_e

    .line 159
    .line 160
    check-cast v1, Landroid/widget/CheckBox;

    .line 161
    .line 162
    if-eqz v6, :cond_6

    .line 163
    .line 164
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->toggle()V

    .line 165
    .line 166
    .line 167
    goto/16 :goto_9

    .line 168
    .line 169
    :cond_6
    if-eqz v2, :cond_d

    .line 170
    .line 171
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    iget-object v3, v2, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 176
    .line 177
    iget-object v6, v2, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/jf0;

    .line 178
    .line 179
    iget-object v9, v7, Lׅ/x50;->X:Ljava/lang/String;

    .line 180
    .line 181
    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 182
    .line 183
    invoke-virtual {v9, v10}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v6, v7}, Lׅ/jf0;->Х(Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v10

    .line 190
    move-object v15, v10

    .line 191
    check-cast v15, Lׅ/x50;

    .line 192
    .line 193
    iget-boolean v10, v7, Lׅ/x50;->р:Z

    .line 194
    .line 195
    if-eq v1, v10, :cond_d

    .line 196
    .line 197
    invoke-virtual {v2, v7, v1}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->v1(Lׅ/x50;Z)V

    .line 198
    .line 199
    .line 200
    if-eqz v1, :cond_7

    .line 201
    .line 202
    invoke-virtual {v2, v9}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->t1(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    :goto_3
    if-eqz v15, :cond_d

    .line 206
    .line 207
    iget-boolean v1, v15, Lׅ/x50;->р:Z

    .line 208
    .line 209
    if-nez v1, :cond_d

    .line 210
    .line 211
    iput-boolean v8, v15, Lׅ/x50;->P:Z

    .line 212
    .line 213
    invoke-virtual {v6, v15}, Lׅ/jf0;->Х(Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    move-object v15, v1

    .line 218
    check-cast v15, Lׅ/x50;

    .line 219
    .line 220
    goto :goto_3

    .line 221
    :cond_7
    invoke-virtual {v3}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    :cond_8
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 226
    .line 227
    .line 228
    move-result v10

    .line 229
    if-eqz v10, :cond_9

    .line 230
    .line 231
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v10

    .line 235
    move-object v12, v10

    .line 236
    check-cast v12, Ljava/lang/String;

    .line 237
    .line 238
    const/4 v13, 0x0

    .line 239
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 240
    .line 241
    .line 242
    move-result v14

    .line 243
    const/4 v10, 0x0

    .line 244
    const/4 v11, 0x0

    .line 245
    invoke-virtual/range {v9 .. v14}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 246
    .line 247
    .line 248
    move-result v10

    .line 249
    if-eqz v10, :cond_8

    .line 250
    .line 251
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 252
    .line 253
    .line 254
    goto :goto_4

    .line 255
    :cond_9
    move-object v1, v7

    .line 256
    move-object v7, v15

    .line 257
    :goto_5
    if-eqz v7, :cond_d

    .line 258
    .line 259
    iget-boolean v9, v7, Lׅ/x50;->р:Z

    .line 260
    .line 261
    if-eqz v9, :cond_b

    .line 262
    .line 263
    iput-boolean v4, v7, Lׅ/x50;->р:Z

    .line 264
    .line 265
    invoke-virtual {v6, v7}, Lׅ/jf0;->A(Ljava/lang/Object;)Lׅ/if0;

    .line 266
    .line 267
    .line 268
    move-result-object v9

    .line 269
    iget-object v9, v9, Lׅ/if0;->y:Ljava/util/LinkedList;

    .line 270
    .line 271
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 272
    .line 273
    .line 274
    move-result-object v9

    .line 275
    :cond_a
    :goto_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 276
    .line 277
    .line 278
    move-result v10

    .line 279
    if-eqz v10, :cond_b

    .line 280
    .line 281
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v10

    .line 285
    check-cast v10, Lׅ/if0;

    .line 286
    .line 287
    iget-object v10, v10, Lׅ/if0;->B:Ljava/lang/Object;

    .line 288
    .line 289
    check-cast v10, Lׅ/x50;

    .line 290
    .line 291
    if-eq v10, v1, :cond_a

    .line 292
    .line 293
    iget-object v10, v10, Lׅ/x50;->X:Ljava/lang/String;

    .line 294
    .line 295
    invoke-virtual {v2, v10}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->t1(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    iput-boolean v8, v7, Lׅ/x50;->P:Z

    .line 299
    .line 300
    goto :goto_6

    .line 301
    :cond_b
    iget-object v1, v7, Lׅ/x50;->X:Ljava/lang/String;

    .line 302
    .line 303
    invoke-static {v1, v3}, Lׅ/yu0;->p(Ljava/lang/String;Ljava/util/Set;)I

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    const/4 v9, -0x1

    .line 308
    if-ne v1, v9, :cond_c

    .line 309
    .line 310
    const/4 v1, 0x1

    .line 311
    goto :goto_7

    .line 312
    :cond_c
    const/4 v1, 0x0

    .line 313
    :goto_7
    iput-boolean v1, v7, Lׅ/x50;->P:Z

    .line 314
    .line 315
    invoke-virtual {v6, v7}, Lׅ/jf0;->Х(Ljava/lang/Object;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    check-cast v1, Lׅ/x50;

    .line 320
    .line 321
    move-object/from16 v26, v7

    .line 322
    .line 323
    move-object v7, v1

    .line 324
    move-object/from16 v1, v26

    .line 325
    .line 326
    goto :goto_5

    .line 327
    :cond_d
    iget-object v1, v5, Lׅ/tw0;->В:Lׅ/jf0;

    .line 328
    .line 329
    invoke-virtual {v1}, Lׅ/jf0;->x()V

    .line 330
    .line 331
    .line 332
    goto/16 :goto_9

    .line 333
    .line 334
    :cond_e
    const v1, 0x7f0d0265

    .line 335
    .line 336
    .line 337
    if-eq v9, v1, :cond_12

    .line 338
    .line 339
    const v1, 0x7f0d0641

    .line 340
    .line 341
    .line 342
    if-ne v9, v1, :cond_f

    .line 343
    .line 344
    goto/16 :goto_8

    .line 345
    .line 346
    :cond_f
    const v1, 0x7f0d0640

    .line 347
    .line 348
    .line 349
    if-ne v9, v1, :cond_15

    .line 350
    .line 351
    if-nez v6, :cond_15

    .line 352
    .line 353
    if-eqz v2, :cond_15

    .line 354
    .line 355
    instance-of v1, v7, Lׅ/w50;

    .line 356
    .line 357
    const v4, 0x7f0800f9

    .line 358
    .line 359
    .line 360
    const v5, 0x7f010475

    .line 361
    .line 362
    .line 363
    const v6, 0x7f0807cd

    .line 364
    .line 365
    .line 366
    if-eqz v1, :cond_10

    .line 367
    .line 368
    move-object v1, v7

    .line 369
    check-cast v1, Lׅ/w50;

    .line 370
    .line 371
    iget-boolean v8, v1, Lׅ/w50;->C:Z

    .line 372
    .line 373
    if-eqz v8, :cond_10

    .line 374
    .line 375
    new-instance v7, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 376
    .line 377
    invoke-virtual {v2}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1()Lcom/auris/audioplayer/BaseDialogActivity;

    .line 378
    .line 379
    .line 380
    move-result-object v8

    .line 381
    invoke-direct {v7, v8}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v7, v6}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 385
    .line 386
    .line 387
    move-result-object v7

    .line 388
    const v8, 0x7f0807d1

    .line 389
    .line 390
    .line 391
    invoke-virtual {v7, v8}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 392
    .line 393
    .line 394
    move-result-object v7

    .line 395
    invoke-virtual {v7, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setIconAttribute(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 396
    .line 397
    .line 398
    move-result-object v5

    .line 399
    new-instance v7, Lׅ/c3;

    .line 400
    .line 401
    const/16 v8, 0x9

    .line 402
    .line 403
    invoke-direct {v7, v2, v8, v1}, Lׅ/c3;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v5, v6, v7}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    invoke-virtual {v1, v4, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    invoke-virtual {v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 415
    .line 416
    .line 417
    goto/16 :goto_9

    .line 418
    .line 419
    :cond_10
    iget-object v1, v7, Lׅ/x50;->X:Ljava/lang/String;

    .line 420
    .line 421
    invoke-static {v1}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 422
    .line 423
    .line 424
    move-result v1

    .line 425
    if-nez v1, :cond_11

    .line 426
    .line 427
    goto/16 :goto_9

    .line 428
    .line 429
    :cond_11
    new-instance v1, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 430
    .line 431
    invoke-virtual {v2}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1()Lcom/auris/audioplayer/BaseDialogActivity;

    .line 432
    .line 433
    .line 434
    move-result-object v8

    .line 435
    invoke-direct {v1, v8}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 436
    .line 437
    .line 438
    const v8, 0x7f0807cf

    .line 439
    .line 440
    .line 441
    invoke-virtual {v1, v8}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 442
    .line 443
    .line 444
    move-result-object v1

    .line 445
    const v8, 0x7f0807d0

    .line 446
    .line 447
    .line 448
    invoke-virtual {v1, v8}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 449
    .line 450
    .line 451
    move-result-object v1

    .line 452
    invoke-virtual {v1, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setIconAttribute(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    new-instance v5, Lׅ/c3;

    .line 457
    .line 458
    const/16 v8, 0xa

    .line 459
    .line 460
    invoke-direct {v5, v2, v8, v7}, Lׅ/c3;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v1, v6, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 464
    .line 465
    .line 466
    move-result-object v1

    .line 467
    invoke-virtual {v1, v4, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 468
    .line 469
    .line 470
    move-result-object v1

    .line 471
    invoke-virtual {v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 472
    .line 473
    .line 474
    goto/16 :goto_9

    .line 475
    .line 476
    :cond_12
    :goto_8
    if-nez v6, :cond_15

    .line 477
    .line 478
    if-eqz v2, :cond_15

    .line 479
    .line 480
    instance-of v1, v7, Lׅ/w50;

    .line 481
    .line 482
    if-eqz v1, :cond_15

    .line 483
    .line 484
    move-object v1, v7

    .line 485
    check-cast v1, Lׅ/w50;

    .line 486
    .line 487
    iget-boolean v1, v1, Lׅ/w50;->о:Z

    .line 488
    .line 489
    if-eqz v1, :cond_15

    .line 490
    .line 491
    iget-object v15, v7, Lׅ/x50;->X:Ljava/lang/String;

    .line 492
    .line 493
    iput-object v15, v2, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->J:Ljava/lang/String;

    .line 494
    .line 495
    invoke-virtual {v2}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1()Lcom/auris/audioplayer/BaseDialogActivity;

    .line 496
    .line 497
    .line 498
    move-result-object v1

    .line 499
    const/16 v3, 0x4e22

    .line 500
    .line 501
    invoke-virtual {v1, v3}, Lcom/auris/audioplayer/common/BaseActivity;->ignoreNextActivityResultForPermission(I)V

    .line 502
    .line 503
    .line 504
    invoke-static {v15}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 505
    .line 506
    .line 507
    move-result v1

    .line 508
    const v3, 0x7f0d0042

    .line 509
    .line 510
    .line 511
    const v5, 0x7f0d015c

    .line 512
    .line 513
    .line 514
    if-eqz v1, :cond_13

    .line 515
    .line 516
    iget-object v1, v2, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->F:Lׅ/sl1;

    .line 517
    .line 518
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 519
    .line 520
    .line 521
    move-result-object v6

    .line 522
    invoke-virtual {v1, v6, v15}, Lׅ/sl1;->Х(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 523
    .line 524
    .line 525
    move-result-object v19

    .line 526
    iput-boolean v8, v2, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 527
    .line 528
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 529
    .line 530
    .line 531
    move-result-object v1

    .line 532
    invoke-static {v1, v5}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 533
    .line 534
    .line 535
    move-result-object v1

    .line 536
    new-instance v16, Lׅ/j41;

    .line 537
    .line 538
    const/16 v24, 0x0

    .line 539
    .line 540
    const/16 v25, 0x1

    .line 541
    .line 542
    const/16 v17, 0x1

    .line 543
    .line 544
    const/16 v18, 0x0

    .line 545
    .line 546
    const/16 v20, 0x0

    .line 547
    .line 548
    const/16 v21, 0x0

    .line 549
    .line 550
    const-string v22, ""

    .line 551
    .line 552
    const-string v23, ""

    .line 553
    .line 554
    invoke-direct/range {v16 .. v25}, Lׅ/j41;-><init>(ZZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 555
    .line 556
    .line 557
    move-object/from16 v2, v16

    .line 558
    .line 559
    invoke-interface {v1, v3, v4, v4, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 560
    .line 561
    .line 562
    goto :goto_9

    .line 563
    :cond_13
    invoke-static {v15}, Lׅ/rl1;->b(Ljava/lang/String;)Z

    .line 564
    .line 565
    .line 566
    move-result v1

    .line 567
    if-eqz v1, :cond_14

    .line 568
    .line 569
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 570
    .line 571
    .line 572
    move-result-object v1

    .line 573
    invoke-static {v1}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 574
    .line 575
    .line 576
    move-result-object v1

    .line 577
    invoke-static {v1, v4}, Lׅ/wp0;->х(Landroid/app/Activity;Z)Z

    .line 578
    .line 579
    .line 580
    move-result v1

    .line 581
    iput-boolean v1, v2, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->V:Z

    .line 582
    .line 583
    goto :goto_9

    .line 584
    :cond_14
    invoke-static {v15}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 585
    .line 586
    .line 587
    move-result v1

    .line 588
    if-eqz v1, :cond_15

    .line 589
    .line 590
    iput-boolean v4, v2, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 591
    .line 592
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 593
    .line 594
    .line 595
    move-result-object v1

    .line 596
    invoke-static {v1, v5}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 597
    .line 598
    .line 599
    move-result-object v1

    .line 600
    new-instance v9, Lׅ/j41;

    .line 601
    .line 602
    const/16 v17, 0x0

    .line 603
    .line 604
    const/16 v18, 0x1

    .line 605
    .line 606
    const/4 v10, 0x0

    .line 607
    const/4 v11, 0x1

    .line 608
    const/4 v12, 0x0

    .line 609
    const/4 v13, 0x0

    .line 610
    const/4 v14, 0x0

    .line 611
    const/16 v16, 0x0

    .line 612
    .line 613
    invoke-direct/range {v9 .. v18}, Lׅ/j41;-><init>(ZZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 614
    .line 615
    .line 616
    invoke-interface {v1, v3, v4, v4, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 617
    .line 618
    .line 619
    :cond_15
    :goto_9
    return-void

    .line 620
    :pswitch_5
    check-cast v5, Lׅ/cd;

    .line 621
    .line 622
    iget-object v1, v5, Lׅ/e4;->P:Ljava/lang/Object;

    .line 623
    .line 624
    check-cast v1, Landroid/content/Context;

    .line 625
    .line 626
    const v2, 0x7f0d015d

    .line 627
    .line 628
    .line 629
    invoke-static {v1, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 630
    .line 631
    .line 632
    move-result-object v1

    .line 633
    const v2, 0x7f0d005a

    .line 634
    .line 635
    .line 636
    invoke-interface {v1, v2, v4, v4, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 637
    .line 638
    .line 639
    return-void

    .line 640
    nop

    .line 641
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
