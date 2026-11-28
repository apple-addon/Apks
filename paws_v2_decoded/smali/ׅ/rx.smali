.class public final synthetic Lׅ/rx;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/rx;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/rx;->A:Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;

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
    .locals 14

    .line 1
    iget p1, p0, Lׅ/rx;->B:I

    .line 2
    .line 3
    const v0, 0x7f0d0253

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/rx;->A:Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget p1, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->s:I

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/maxmpz/widget/base/EditText;

    .line 19
    .line 20
    invoke-virtual {p1, v2}, Landroid/widget/EditText;->setSelection(I)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    sget p1, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->s:I

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_1
    iget-object v4, p0, Lׅ/rx;->A:Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;

    .line 31
    .line 32
    iget-boolean p1, v4, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->m:Z

    .line 33
    .line 34
    if-eqz p1, :cond_8

    .line 35
    .line 36
    iget-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->j:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 37
    .line 38
    if-eqz p1, :cond_8

    .line 39
    .line 40
    iget-boolean p1, v4, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->n:Z

    .line 41
    .line 42
    if-nez p1, :cond_8

    .line 43
    .line 44
    invoke-virtual {v4}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    goto/16 :goto_4

    .line 51
    .line 52
    :cond_0
    const p1, 0x7f0d024d

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Lcom/maxmpz/widget/base/EditText;

    .line 60
    .line 61
    const v1, 0x7f0d0258

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Lcom/maxmpz/widget/base/EditText;

    .line 69
    .line 70
    const v3, 0x7f0d0256

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Lcom/maxmpz/widget/base/EditText;

    .line 78
    .line 79
    const v5, 0x7f0d025a

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    check-cast v5, Lcom/maxmpz/widget/base/EditText;

    .line 87
    .line 88
    const v6, 0x7f0d024e

    .line 89
    .line 90
    .line 91
    invoke-virtual {v4, v6}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    check-cast v6, Lcom/maxmpz/widget/base/EditText;

    .line 96
    .line 97
    const v7, 0x7f0d0252

    .line 98
    .line 99
    .line 100
    invoke-virtual {v4, v7}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    check-cast v7, Lcom/maxmpz/widget/base/EditText;

    .line 105
    .line 106
    invoke-virtual {v4, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Lcom/maxmpz/widget/base/EditText;

    .line 111
    .line 112
    const v8, 0x7f0d0260

    .line 113
    .line 114
    .line 115
    invoke-virtual {v4, v8}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    check-cast v8, Lcom/maxmpz/widget/base/EditText;

    .line 120
    .line 121
    const v9, 0x7f0d0264

    .line 122
    .line 123
    .line 124
    invoke-virtual {v4, v9}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    check-cast v9, Lcom/maxmpz/widget/base/EditText;

    .line 129
    .line 130
    invoke-virtual {v9}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    iget-object v10, v4, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->j:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 139
    .line 140
    iget-object v10, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->comment:Ljava/lang/String;

    .line 141
    .line 142
    if-nez v10, :cond_1

    .line 143
    .line 144
    const-string v10, ""

    .line 145
    .line 146
    :cond_1
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v10

    .line 150
    const/4 v11, 0x1

    .line 151
    if-nez v10, :cond_2

    .line 152
    .line 153
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 154
    .line 155
    .line 156
    move-result v12

    .line 157
    const/high16 v13, 0x10000

    .line 158
    .line 159
    if-le v12, v13, :cond_2

    .line 160
    .line 161
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    new-array v0, v11, [Ljava/lang/Object;

    .line 166
    .line 167
    aput-object p1, v0, v2

    .line 168
    .line 169
    const p1, 0x7f08023d

    .line 170
    .line 171
    .line 172
    invoke-virtual {v4, p1, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {v4, p1}, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->p(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    goto/16 :goto_4

    .line 180
    .line 181
    :cond_2
    new-instance v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 182
    .line 183
    invoke-direct {v12}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;-><init>()V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    iput-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    iput-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 205
    .line 206
    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    iput-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {v5}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    iput-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    iput-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 235
    .line 236
    invoke-virtual {v8}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    invoke-static {p1}, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->р(Ljava/lang/String;)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    iput-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->composer:Ljava/lang/String;

    .line 249
    .line 250
    if-nez v10, :cond_3

    .line 251
    .line 252
    goto :goto_0

    .line 253
    :cond_3
    const/4 v9, 0x0

    .line 254
    :goto_0
    iput-object v9, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->comment:Ljava/lang/String;

    .line 255
    .line 256
    iget-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 257
    .line 258
    invoke-static {p1}, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->р(Ljava/lang/String;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    iput-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 263
    .line 264
    iget-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 265
    .line 266
    invoke-static {p1}, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->р(Ljava/lang/String;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    iput-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 271
    .line 272
    iget-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 273
    .line 274
    invoke-static {p1}, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->р(Ljava/lang/String;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    iput-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 279
    .line 280
    iget-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 281
    .line 282
    invoke-static {p1}, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->р(Ljava/lang/String;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    iput-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 287
    .line 288
    iget-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 289
    .line 290
    invoke-static {p1}, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->р(Ljava/lang/String;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    iput-object p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 295
    .line 296
    :try_start_0
    invoke-virtual {v7}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 305
    .line 306
    .line 307
    move-result p1

    .line 308
    iput p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->year:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 309
    .line 310
    goto :goto_1

    .line 311
    :catch_0
    iput v2, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->year:I

    .line 312
    .line 313
    :goto_1
    :try_start_1
    invoke-virtual {v6}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object p1

    .line 321
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 322
    .line 323
    .line 324
    move-result p1

    .line 325
    iput p1, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->track:I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 326
    .line 327
    goto :goto_2

    .line 328
    :catch_1
    iput v2, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->track:I

    .line 329
    .line 330
    :goto_2
    iput-boolean v2, v4, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->r:Z

    .line 331
    .line 332
    iget-object p1, v4, Lcom/maxmpz/audioplayer/common/BaseActivity;->o:Lcom/maxmpz/widget/StateBus;

    .line 333
    .line 334
    const v0, 0x7f0d00a2

    .line 335
    .line 336
    .line 337
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object p1

    .line 341
    check-cast p1, Lׅ/m22;

    .line 342
    .line 343
    if-eqz p1, :cond_6

    .line 344
    .line 345
    iget-object p1, p1, Lׅ/m22;->у:Ljava/lang/String;

    .line 346
    .line 347
    iget-object v0, v4, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 348
    .line 349
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 350
    .line 351
    .line 352
    move-result p1

    .line 353
    if-eqz p1, :cond_6

    .line 354
    .line 355
    iget-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 356
    .line 357
    invoke-static {p1}, Lׅ/ww0;->O(Ljava/lang/String;)I

    .line 358
    .line 359
    .line 360
    move-result p1

    .line 361
    const/4 v0, 0x4

    .line 362
    if-eq p1, v0, :cond_4

    .line 363
    .line 364
    const/4 v0, 0x7

    .line 365
    if-ne p1, v0, :cond_6

    .line 366
    .line 367
    :cond_4
    iget-object p1, v4, Lcom/maxmpz/audioplayer/common/BaseActivity;->o:Lcom/maxmpz/widget/StateBus;

    .line 368
    .line 369
    const v0, 0x7f0d00a7

    .line 370
    .line 371
    .line 372
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 373
    .line 374
    .line 375
    move-result p1

    .line 376
    if-ne p1, v11, :cond_5

    .line 377
    .line 378
    const/4 p1, 0x1

    .line 379
    goto :goto_3

    .line 380
    :cond_5
    const/4 p1, 0x0

    .line 381
    :goto_3
    iput-boolean p1, v4, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->r:Z

    .line 382
    .line 383
    if-eqz p1, :cond_6

    .line 384
    .line 385
    const p1, 0x7f0d0034

    .line 386
    .line 387
    .line 388
    invoke-static {v4, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    const/4 v7, 0x0

    .line 393
    const-string v8, "EditTagActivity"

    .line 394
    .line 395
    const v5, 0x7f0d00cc

    .line 396
    .line 397
    .line 398
    const/4 v6, 0x0

    .line 399
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 400
    .line 401
    .line 402
    :cond_6
    iput-boolean v11, v4, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->n:Z

    .line 403
    .line 404
    const p1, 0x7f0d0234

    .line 405
    .line 406
    .line 407
    invoke-virtual {v4, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 408
    .line 409
    .line 410
    move-result-object p1

    .line 411
    invoke-virtual {p1, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 412
    .line 413
    .line 414
    invoke-static {v4}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 415
    .line 416
    .line 417
    move-result-object p1

    .line 418
    iget-object v0, p1, Lׅ/zb;->B:Landroid/app/Activity;

    .line 419
    .line 420
    const v1, 0x7f080a97

    .line 421
    .line 422
    .line 423
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    invoke-virtual {p1}, Lcom/maxmpz/widget/base/DialogBehavior;->К()V

    .line 428
    .line 429
    .line 430
    iput-object v0, p1, Lcom/maxmpz/widget/base/DialogBehavior;->j:Ljava/lang/String;

    .line 431
    .line 432
    iget-object v0, p1, Lcom/maxmpz/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 433
    .line 434
    if-nez v0, :cond_7

    .line 435
    .line 436
    new-instance v0, Landroid/os/Handler;

    .line 437
    .line 438
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 439
    .line 440
    .line 441
    move-result-object v1

    .line 442
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 443
    .line 444
    .line 445
    iput-object v0, p1, Lcom/maxmpz/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 446
    .line 447
    :cond_7
    iget-object p1, p1, Lcom/maxmpz/widget/base/DialogBehavior;->m:Lׅ/ht;

    .line 448
    .line 449
    const/16 v1, 0x1f4

    .line 450
    .line 451
    int-to-long v5, v1

    .line 452
    invoke-virtual {v0, p1, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 453
    .line 454
    .line 455
    new-instance p1, Ljava/lang/Thread;

    .line 456
    .line 457
    new-instance v0, Lׅ/xj2;

    .line 458
    .line 459
    const/16 v1, 0x9

    .line 460
    .line 461
    invoke-direct {v0, v4, v12, v1, v2}, Lׅ/xj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 462
    .line 463
    .line 464
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 468
    .line 469
    .line 470
    :cond_8
    :goto_4
    return-void

    .line 471
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
