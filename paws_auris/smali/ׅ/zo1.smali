.class public final Lׅ/zo1;
.super Lׅ/j01;
.source "_"


# instance fields
.field public final synthetic H:Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;

.field public final synthetic K:I


# direct methods
.method public synthetic constructor <init>(Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/zo1;->K:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/zo1;->H:Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Lׅ/j01;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)Z
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/zo1;->K:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p1

    .line 9
    .line 10
    check-cast v1, Lׅ/cp1;

    .line 11
    .line 12
    iget-object v3, v1, Lׅ/cp1;->A:Lׅ/rg1;

    .line 13
    .line 14
    iget-wide v9, v1, Lׅ/cp1;->А:J

    .line 15
    .line 16
    iget-object v7, v1, Lׅ/cp1;->x:Ljava/lang/String;

    .line 17
    .line 18
    iget v8, v1, Lׅ/cp1;->y:I

    .line 19
    .line 20
    iget-object v2, v1, Lׅ/cp1;->у:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v5, v1, Lׅ/cp1;->К:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v6, v1, Lׅ/cp1;->K:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v11, v1, Lׅ/cp1;->H:Lׅ/rg1;

    .line 27
    .line 28
    iget-wide v12, v1, Lׅ/cp1;->Р:J

    .line 29
    .line 30
    move-wide v13, v12

    .line 31
    iget-object v12, v1, Lׅ/cp1;->Н:Ljava/lang/String;

    .line 32
    .line 33
    move-object v4, v2

    .line 34
    iget-object v2, v0, Lׅ/zo1;->H:Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/auris/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 37
    .line 38
    .line 39
    move-result v15

    .line 40
    move-wide/from16 v16, v13

    .line 41
    .line 42
    const/4 v13, 0x1

    .line 43
    if-eqz v15, :cond_0

    .line 44
    .line 45
    goto/16 :goto_7

    .line 46
    .line 47
    :cond_0
    invoke-static {v7}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v14

    .line 51
    if-nez v14, :cond_9

    .line 52
    .line 53
    const-wide/16 v14, 0x0

    .line 54
    .line 55
    cmp-long v18, v9, v14

    .line 56
    .line 57
    if-nez v18, :cond_1

    .line 58
    .line 59
    goto/16 :goto_6

    .line 60
    .line 61
    :cond_1
    move-wide/from16 v18, v14

    .line 62
    .line 63
    iget-boolean v14, v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->l:Z

    .line 64
    .line 65
    iput-boolean v13, v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->t:Z

    .line 66
    .line 67
    iget-object v15, v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->v:Landroid/widget/CheckBox;

    .line 68
    .line 69
    invoke-virtual {v15, v14}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 70
    .line 71
    .line 72
    iget-object v14, v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->v:Landroid/widget/CheckBox;

    .line 73
    .line 74
    invoke-virtual {v14}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 75
    .line 76
    .line 77
    const/4 v14, 0x0

    .line 78
    iput-boolean v14, v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->t:Z

    .line 79
    .line 80
    invoke-virtual {v2}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->К()V

    .line 81
    .line 82
    .line 83
    iget-object v14, v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/ep1;

    .line 84
    .line 85
    if-eqz v14, :cond_5

    .line 86
    .line 87
    iget-object v15, v1, Lׅ/cp1;->P:Landroid/graphics/Bitmap;

    .line 88
    .line 89
    const-string v20, ""

    .line 90
    .line 91
    if-eqz v15, :cond_3

    .line 92
    .line 93
    iget-object v13, v1, Lׅ/cp1;->р:Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v13, :cond_2

    .line 96
    .line 97
    :goto_0
    move-object/from16 v21, v3

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    move-object/from16 v13, v20

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :goto_1
    iget-boolean v3, v1, Lׅ/cp1;->p:Z

    .line 104
    .line 105
    invoke-virtual {v14, v15, v13, v3}, Lׅ/ep1;->С(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_3
    move-object/from16 v21, v3

    .line 110
    .line 111
    :goto_2
    iget-object v3, v1, Lׅ/cp1;->О:Landroid/graphics/Bitmap;

    .line 112
    .line 113
    if-eqz v3, :cond_6

    .line 114
    .line 115
    iget-object v13, v1, Lׅ/cp1;->O:Ljava/lang/String;

    .line 116
    .line 117
    if-eqz v13, :cond_4

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_4
    move-object/from16 v13, v20

    .line 121
    .line 122
    :goto_3
    iget-boolean v1, v1, Lׅ/cp1;->о:Z

    .line 123
    .line 124
    invoke-virtual {v14, v3, v13, v1}, Lׅ/ep1;->С(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    .line 125
    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_5
    move-object/from16 v21, v3

    .line 129
    .line 130
    :cond_6
    :goto_4
    if-eqz v11, :cond_7

    .line 131
    .line 132
    cmp-long v1, v16, v18

    .line 133
    .line 134
    if-eqz v1, :cond_7

    .line 135
    .line 136
    invoke-static {v12}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_7

    .line 141
    .line 142
    invoke-virtual {v2}, Lcom/auris/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-interface {v11}, Lׅ/lf1;->P()I

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    const/4 v13, 0x1

    .line 151
    invoke-virtual {v1, v3, v13}, Landroid/content/res/Resources;->getQuantityString(II)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    iget-object v3, v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->w:Landroid/widget/CheckBox;

    .line 156
    .line 157
    const v13, 0x7f08005f

    .line 158
    .line 159
    .line 160
    invoke-virtual {v2, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v13

    .line 164
    new-instance v14, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    const-string v15, " ("

    .line 173
    .line 174
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    const-string v1, ")"

    .line 181
    .line 182
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-static {v1, v13}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 194
    .line 195
    .line 196
    :cond_7
    invoke-static {v4}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_8

    .line 201
    .line 202
    invoke-static {v7}, Lׅ/uh;->v(Ljava/lang/String;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    move-object v4, v1

    .line 207
    :cond_8
    move-object/from16 v3, v21

    .line 208
    .line 209
    invoke-virtual/range {v2 .. v12}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->mayBeDownloadAlbumArt(Lׅ/rg1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLׅ/qg1;Ljava/lang/String;)Z

    .line 210
    .line 211
    .line 212
    :goto_5
    const/4 v13, 0x1

    .line 213
    goto :goto_7

    .line 214
    :cond_9
    :goto_6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    const-string v3, "showForTrackImpl FAIL id="

    .line 217
    .line 218
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v1, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string v3, " path="

    .line 225
    .line 226
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    const-string v3, "SelectAlbumArtActivity"

    .line 237
    .line 238
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 239
    .line 240
    .line 241
    const v1, 0x7f08018b

    .line 242
    .line 243
    .line 244
    invoke-virtual {v2, v1}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->K(I)V

    .line 245
    .line 246
    .line 247
    goto :goto_5

    .line 248
    :goto_7
    return v13

    .line 249
    :pswitch_0
    move-object/from16 v1, p1

    .line 250
    .line 251
    check-cast v1, Lׅ/cp1;

    .line 252
    .line 253
    iget-object v2, v1, Lׅ/cp1;->B:Landroid/database/Cursor;

    .line 254
    .line 255
    iget-object v4, v1, Lׅ/cp1;->A:Lׅ/rg1;

    .line 256
    .line 257
    const/4 v1, 0x1

    .line 258
    const/4 v3, 0x0

    .line 259
    const/4 v5, 0x0

    .line 260
    const-wide/16 v6, 0x0

    .line 261
    .line 262
    if-eqz v2, :cond_b

    .line 263
    .line 264
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 265
    .line 266
    .line 267
    move-result v8

    .line 268
    if-eqz v8, :cond_a

    .line 269
    .line 270
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 271
    .line 272
    .line 273
    move-result-wide v8

    .line 274
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v10

    .line 278
    const/4 v11, 0x2

    .line 279
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v11

    .line 283
    goto :goto_8

    .line 284
    :cond_a
    move-object v10, v5

    .line 285
    move-object v11, v10

    .line 286
    move-wide v8, v6

    .line 287
    :goto_8
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 288
    .line 289
    .line 290
    move-object v2, v10

    .line 291
    move-wide/from16 v22, v8

    .line 292
    .line 293
    move-object v8, v11

    .line 294
    move-wide/from16 v10, v22

    .line 295
    .line 296
    goto :goto_9

    .line 297
    :cond_b
    move-object v2, v5

    .line 298
    move-object v8, v2

    .line 299
    move-wide v10, v6

    .line 300
    :goto_9
    const-wide/16 v12, 0x3e8

    .line 301
    .line 302
    cmp-long v9, v10, v12

    .line 303
    .line 304
    if-nez v9, :cond_c

    .line 305
    .line 306
    invoke-interface {v4}, Lׅ/qg1;->o0()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    goto :goto_a

    .line 311
    :cond_c
    move-object v5, v8

    .line 312
    :goto_a
    iget-object v8, v0, Lׅ/zo1;->H:Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 313
    .line 314
    invoke-virtual {v8}, Lcom/auris/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 315
    .line 316
    .line 317
    move-result v9

    .line 318
    if-eqz v9, :cond_d

    .line 319
    .line 320
    goto :goto_b

    .line 321
    :cond_d
    iget-boolean v9, v8, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->l:Z

    .line 322
    .line 323
    iput-boolean v1, v8, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->t:Z

    .line 324
    .line 325
    iget-object v12, v8, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->v:Landroid/widget/CheckBox;

    .line 326
    .line 327
    invoke-virtual {v12, v9}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 328
    .line 329
    .line 330
    iget-object v9, v8, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->v:Landroid/widget/CheckBox;

    .line 331
    .line 332
    invoke-virtual {v9}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 333
    .line 334
    .line 335
    iput-boolean v3, v8, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->t:Z

    .line 336
    .line 337
    invoke-virtual {v8}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->К()V

    .line 338
    .line 339
    .line 340
    instance-of v9, v4, Lׅ/ri1;

    .line 341
    .line 342
    if-eqz v9, :cond_e

    .line 343
    .line 344
    iget-object v9, v8, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->D:Landroid/widget/TextView;

    .line 345
    .line 346
    const v12, 0x7f08049b

    .line 347
    .line 348
    .line 349
    invoke-virtual {v9, v12}, Landroid/widget/TextView;->setText(I)V

    .line 350
    .line 351
    .line 352
    iget-object v9, v8, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->D:Landroid/widget/TextView;

    .line 353
    .line 354
    invoke-virtual {v9, v3}, Landroid/view/View;->setVisibility(I)V

    .line 355
    .line 356
    .line 357
    :cond_e
    cmp-long v3, v10, v6

    .line 358
    .line 359
    if-eqz v3, :cond_f

    .line 360
    .line 361
    const/4 v12, 0x0

    .line 362
    const/4 v13, 0x0

    .line 363
    move-object v6, v5

    .line 364
    const/4 v5, 0x0

    .line 365
    move-object v3, v8

    .line 366
    const/4 v8, 0x0

    .line 367
    const/4 v9, -0x1

    .line 368
    move-object v7, v2

    .line 369
    invoke-virtual/range {v3 .. v13}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->mayBeDownloadAlbumArt(Lׅ/rg1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLׅ/qg1;Ljava/lang/String;)Z

    .line 370
    .line 371
    .line 372
    move-result v2

    .line 373
    if-eqz v2, :cond_10

    .line 374
    .line 375
    goto :goto_b

    .line 376
    :cond_f
    move-object v7, v2

    .line 377
    move-object v6, v5

    .line 378
    move-object v3, v8

    .line 379
    :cond_10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 380
    .line 381
    const-string v5, "showForEntityImpl FAIL id="

    .line 382
    .line 383
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v2, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    const-string v5, " album="

    .line 390
    .line 391
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    const-string v5, " nameOrArtist="

    .line 398
    .line 399
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    const-string v5, " entity="

    .line 406
    .line 407
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    const-string v4, "SelectAlbumArtActivity"

    .line 418
    .line 419
    invoke-static {v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 420
    .line 421
    .line 422
    const v2, 0x7f08018b

    .line 423
    .line 424
    .line 425
    invoke-virtual {v3, v2}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->K(I)V

    .line 426
    .line 427
    .line 428
    :goto_b
    return v1

    .line 429
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
