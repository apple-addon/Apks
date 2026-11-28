.class public final Lׅ/nn1;
.super Lׅ/ez0;
.source "_"


# instance fields
.field public final synthetic H:Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

.field public final synthetic K:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/nn1;->K:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/nn1;->H:Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Lׅ/ez0;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)Z
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/nn1;->K:I

    .line 4
    .line 5
    const-string v3, "SelectAlbumArtActivity"

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v7, 0x1

    .line 9
    packed-switch v1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p1

    .line 13
    .line 14
    check-cast v1, Lׅ/qn1;

    .line 15
    .line 16
    iget-object v9, v1, Lׅ/qn1;->A:Lׅ/gf1;

    .line 17
    .line 18
    iget-wide v10, v1, Lׅ/qn1;->А:J

    .line 19
    .line 20
    iget-object v13, v1, Lׅ/qn1;->x:Ljava/lang/String;

    .line 21
    .line 22
    iget v14, v1, Lׅ/qn1;->y:I

    .line 23
    .line 24
    iget-object v8, v1, Lׅ/qn1;->у:Ljava/lang/String;

    .line 25
    .line 26
    move-wide v15, v10

    .line 27
    iget-object v11, v1, Lׅ/qn1;->К:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v12, v1, Lׅ/qn1;->K:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v10, v1, Lׅ/qn1;->H:Lׅ/gf1;

    .line 32
    .line 33
    const-wide/16 v17, 0x0

    .line 34
    .line 35
    iget-wide v5, v1, Lׅ/qn1;->Р:J

    .line 36
    .line 37
    iget-object v2, v1, Lׅ/qn1;->Н:Ljava/lang/String;

    .line 38
    .line 39
    move-object/from16 v19, v8

    .line 40
    .line 41
    iget-object v8, v0, Lׅ/nn1;->H:Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 42
    .line 43
    invoke-virtual {v8}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 44
    .line 45
    .line 46
    move-result v20

    .line 47
    if-eqz v20, :cond_0

    .line 48
    .line 49
    :goto_0
    const/4 v1, 0x1

    .line 50
    goto/16 :goto_6

    .line 51
    .line 52
    :cond_0
    invoke-static {v13}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v20

    .line 56
    if-nez v20, :cond_1

    .line 57
    .line 58
    cmp-long v20, v15, v17

    .line 59
    .line 60
    if-nez v20, :cond_2

    .line 61
    .line 62
    :cond_1
    move-wide v1, v15

    .line 63
    goto/16 :goto_5

    .line 64
    .line 65
    :cond_2
    iget-boolean v3, v8, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->l:Z

    .line 66
    .line 67
    iput-boolean v7, v8, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->t:Z

    .line 68
    .line 69
    iget-object v7, v8, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->v:Landroid/widget/CheckBox;

    .line 70
    .line 71
    invoke-virtual {v7, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 72
    .line 73
    .line 74
    iget-object v3, v8, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->v:Landroid/widget/CheckBox;

    .line 75
    .line 76
    invoke-virtual {v3}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 77
    .line 78
    .line 79
    iput-boolean v4, v8, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->t:Z

    .line 80
    .line 81
    invoke-virtual {v8}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->Н()V

    .line 82
    .line 83
    .line 84
    iget-object v3, v8, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/sn1;

    .line 85
    .line 86
    if-eqz v3, :cond_6

    .line 87
    .line 88
    iget-object v4, v1, Lׅ/qn1;->P:Landroid/graphics/Bitmap;

    .line 89
    .line 90
    const-string v7, ""

    .line 91
    .line 92
    move-wide/from16 v21, v5

    .line 93
    .line 94
    if-eqz v4, :cond_4

    .line 95
    .line 96
    iget-object v5, v1, Lׅ/qn1;->р:Ljava/lang/String;

    .line 97
    .line 98
    if-eqz v5, :cond_3

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_3
    move-object v5, v7

    .line 102
    :goto_1
    iget-boolean v6, v1, Lׅ/qn1;->p:Z

    .line 103
    .line 104
    invoke-virtual {v3, v4, v5, v6}, Lׅ/sn1;->С(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    .line 105
    .line 106
    .line 107
    :cond_4
    iget-object v4, v1, Lׅ/qn1;->О:Landroid/graphics/Bitmap;

    .line 108
    .line 109
    if-eqz v4, :cond_7

    .line 110
    .line 111
    iget-object v5, v1, Lׅ/qn1;->O:Ljava/lang/String;

    .line 112
    .line 113
    if-eqz v5, :cond_5

    .line 114
    .line 115
    move-object v7, v5

    .line 116
    :cond_5
    iget-boolean v1, v1, Lׅ/qn1;->о:Z

    .line 117
    .line 118
    invoke-virtual {v3, v4, v7, v1}, Lׅ/sn1;->С(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_6
    move-wide/from16 v21, v5

    .line 123
    .line 124
    :cond_7
    :goto_2
    if-eqz v10, :cond_8

    .line 125
    .line 126
    cmp-long v1, v21, v17

    .line 127
    .line 128
    if-eqz v1, :cond_8

    .line 129
    .line 130
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-eqz v1, :cond_8

    .line 135
    .line 136
    invoke-virtual {v8}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-interface {v10}, Lׅ/ae1;->р()I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    const/4 v4, 0x1

    .line 145
    invoke-virtual {v1, v3, v4}, Landroid/content/res/Resources;->getQuantityString(II)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    iget-object v3, v8, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->w:Landroid/widget/CheckBox;

    .line 150
    .line 151
    const v4, 0x7f080060

    .line 152
    .line 153
    .line 154
    invoke-virtual {v8, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    new-instance v5, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v6, " ("

    .line 167
    .line 168
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    const-string v1, ")"

    .line 175
    .line 176
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-static {v1, v4}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 188
    .line 189
    .line 190
    :cond_8
    invoke-static/range {v19 .. v19}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-eqz v1, :cond_9

    .line 195
    .line 196
    invoke-static {v13}, Lׅ/vp0;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    move-object/from16 v17, v10

    .line 201
    .line 202
    move-object v10, v1

    .line 203
    :goto_3
    move-object/from16 v18, v2

    .line 204
    .line 205
    goto :goto_4

    .line 206
    :cond_9
    move-object/from16 v17, v10

    .line 207
    .line 208
    move-object/from16 v10, v19

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :goto_4
    invoke-virtual/range {v8 .. v18}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->mayBeDownloadAlbumArt(Lׅ/gf1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLׅ/ff1;Ljava/lang/String;)Z

    .line 212
    .line 213
    .line 214
    goto/16 :goto_0

    .line 215
    .line 216
    :goto_5
    new-instance v4, Ljava/lang/StringBuilder;

    .line 217
    .line 218
    const-string v5, "showForTrackImpl FAIL id="

    .line 219
    .line 220
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v4, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    const-string v1, " path="

    .line 227
    .line 228
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 239
    .line 240
    .line 241
    const v1, 0x7f0801f1

    .line 242
    .line 243
    .line 244
    invoke-virtual {v8, v1}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->H(I)V

    .line 245
    .line 246
    .line 247
    goto/16 :goto_0

    .line 248
    .line 249
    :goto_6
    return v1

    .line 250
    :pswitch_0
    const/4 v1, 0x1

    .line 251
    const-wide/16 v17, 0x0

    .line 252
    .line 253
    move-object/from16 v2, p1

    .line 254
    .line 255
    check-cast v2, Lׅ/qn1;

    .line 256
    .line 257
    iget-object v5, v2, Lׅ/qn1;->B:Landroid/database/Cursor;

    .line 258
    .line 259
    iget-object v7, v2, Lׅ/qn1;->A:Lׅ/gf1;

    .line 260
    .line 261
    const/4 v2, 0x0

    .line 262
    if-eqz v5, :cond_b

    .line 263
    .line 264
    invoke-interface {v5}, Landroid/database/Cursor;->moveToFirst()Z

    .line 265
    .line 266
    .line 267
    move-result v6

    .line 268
    if-eqz v6, :cond_a

    .line 269
    .line 270
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 271
    .line 272
    .line 273
    move-result-wide v8

    .line 274
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v6

    .line 278
    const/4 v1, 0x2

    .line 279
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    goto :goto_7

    .line 284
    :cond_a
    move-object v1, v2

    .line 285
    move-object v6, v1

    .line 286
    move-wide/from16 v8, v17

    .line 287
    .line 288
    :goto_7
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 289
    .line 290
    .line 291
    move-wide v13, v8

    .line 292
    goto :goto_8

    .line 293
    :cond_b
    move-object v1, v2

    .line 294
    move-object v6, v1

    .line 295
    move-wide/from16 v13, v17

    .line 296
    .line 297
    :goto_8
    const-wide/16 v8, 0x3e8

    .line 298
    .line 299
    cmp-long v5, v13, v8

    .line 300
    .line 301
    if-nez v5, :cond_c

    .line 302
    .line 303
    invoke-interface {v7}, Lׅ/ff1;->n0()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v6

    .line 307
    move-object v9, v2

    .line 308
    :goto_9
    move-object v10, v6

    .line 309
    goto :goto_a

    .line 310
    :cond_c
    move-object v9, v1

    .line 311
    goto :goto_9

    .line 312
    :goto_a
    iget-object v6, v0, Lׅ/nn1;->H:Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 313
    .line 314
    invoke-virtual {v6}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 315
    .line 316
    .line 317
    move-result v1

    .line 318
    if-eqz v1, :cond_d

    .line 319
    .line 320
    goto :goto_b

    .line 321
    :cond_d
    iget-boolean v1, v6, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->l:Z

    .line 322
    .line 323
    const/4 v2, 0x1

    .line 324
    iput-boolean v2, v6, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->t:Z

    .line 325
    .line 326
    iget-object v2, v6, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->v:Landroid/widget/CheckBox;

    .line 327
    .line 328
    invoke-virtual {v2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 329
    .line 330
    .line 331
    iget-object v1, v6, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->v:Landroid/widget/CheckBox;

    .line 332
    .line 333
    invoke-virtual {v1}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 334
    .line 335
    .line 336
    iput-boolean v4, v6, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->t:Z

    .line 337
    .line 338
    invoke-virtual {v6}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->Н()V

    .line 339
    .line 340
    .line 341
    instance-of v1, v7, Lׅ/gh1;

    .line 342
    .line 343
    if-eqz v1, :cond_e

    .line 344
    .line 345
    iget-object v1, v6, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->D:Landroid/widget/TextView;

    .line 346
    .line 347
    const v2, 0x7f080525

    .line 348
    .line 349
    .line 350
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 351
    .line 352
    .line 353
    iget-object v1, v6, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->D:Landroid/widget/TextView;

    .line 354
    .line 355
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 356
    .line 357
    .line 358
    :cond_e
    cmp-long v1, v13, v17

    .line 359
    .line 360
    if-eqz v1, :cond_f

    .line 361
    .line 362
    const/4 v15, 0x0

    .line 363
    const/16 v16, 0x0

    .line 364
    .line 365
    const/4 v8, 0x0

    .line 366
    const/4 v11, 0x0

    .line 367
    const/4 v12, -0x1

    .line 368
    invoke-virtual/range {v6 .. v16}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->mayBeDownloadAlbumArt(Lׅ/gf1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLׅ/ff1;Ljava/lang/String;)Z

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    if-eqz v1, :cond_f

    .line 373
    .line 374
    :goto_b
    const/16 v20, 0x1

    .line 375
    .line 376
    goto :goto_c

    .line 377
    :cond_f
    new-instance v1, Ljava/lang/StringBuilder;

    .line 378
    .line 379
    const-string v2, "showForEntityImpl FAIL id="

    .line 380
    .line 381
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v1, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    const-string v2, " album="

    .line 388
    .line 389
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 390
    .line 391
    .line 392
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    const-string v2, " nameOrArtist="

    .line 396
    .line 397
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    const-string v2, " entity="

    .line 404
    .line 405
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 406
    .line 407
    .line 408
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 409
    .line 410
    .line 411
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 416
    .line 417
    .line 418
    const v1, 0x7f0801f1

    .line 419
    .line 420
    .line 421
    invoke-virtual {v6, v1}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->H(I)V

    .line 422
    .line 423
    .line 424
    goto :goto_b

    .line 425
    :goto_c
    return v20

    .line 426
    nop

    .line 427
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
