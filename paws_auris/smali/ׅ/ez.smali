.class public final synthetic Lׅ/ez;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic A:Lcom/auris/audioplayer/dialogs/EditTagActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/auris/audioplayer/dialogs/EditTagActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ez;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ez;->A:Lcom/auris/audioplayer/dialogs/EditTagActivity;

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
    .locals 11

    .line 1
    iget p1, p0, Lׅ/ez;->B:I

    .line 2
    .line 3
    const v0, 0x7f0d0253

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/ez;->A:Lcom/auris/audioplayer/dialogs/EditTagActivity;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget p1, Lcom/auris/audioplayer/dialogs/EditTagActivity;->n:I

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/auris/widget/base/EditText;

    .line 19
    .line 20
    invoke-virtual {p1, v2}, Landroid/widget/EditText;->setSelection(I)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    sget p1, Lcom/auris/audioplayer/dialogs/EditTagActivity;->n:I

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_1
    sget p1, Lcom/auris/audioplayer/dialogs/EditTagActivity;->n:I

    .line 31
    .line 32
    const p1, 0x7f0d024d

    .line 33
    .line 34
    .line 35
    iget-object v4, p0, Lׅ/ez;->A:Lcom/auris/audioplayer/dialogs/EditTagActivity;

    .line 36
    .line 37
    invoke-virtual {v4, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/auris/widget/base/EditText;

    .line 42
    .line 43
    const v1, 0x7f0d0258

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Lcom/auris/widget/base/EditText;

    .line 51
    .line 52
    const v3, 0x7f0d0256

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Lcom/auris/widget/base/EditText;

    .line 60
    .line 61
    const v5, 0x7f0d025a

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    check-cast v5, Lcom/auris/widget/base/EditText;

    .line 69
    .line 70
    const v6, 0x7f0d024e

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4, v6}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    check-cast v6, Lcom/auris/widget/base/EditText;

    .line 78
    .line 79
    const v7, 0x7f0d0252

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4, v7}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    check-cast v7, Lcom/auris/widget/base/EditText;

    .line 87
    .line 88
    invoke-virtual {v4, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Lcom/auris/widget/base/EditText;

    .line 93
    .line 94
    const v8, 0x7f0d0260

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4, v8}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    check-cast v8, Lcom/auris/widget/base/EditText;

    .line 102
    .line 103
    const v9, 0x7f0d0264

    .line 104
    .line 105
    .line 106
    invoke-virtual {v4, v9}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    check-cast v9, Lcom/auris/widget/base/EditText;

    .line 111
    .line 112
    new-instance v10, Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 113
    .line 114
    invoke-direct {v10}, Lcom/auris/audioplayer/scanner/TagAndMeta;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    iput-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    iput-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iput-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 146
    .line 147
    invoke-virtual {v5}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iput-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 156
    .line 157
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    iput-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {v8}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-static {p1}, Lcom/auris/audioplayer/dialogs/EditTagActivity;->H(Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    iput-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->composer:Ljava/lang/String;

    .line 180
    .line 181
    invoke-virtual {v9}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-static {p1}, Lcom/auris/audioplayer/dialogs/EditTagActivity;->H(Ljava/lang/String;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    iput-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->comment:Ljava/lang/String;

    .line 194
    .line 195
    iget-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 196
    .line 197
    invoke-static {p1}, Lcom/auris/audioplayer/dialogs/EditTagActivity;->H(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    iput-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 202
    .line 203
    iget-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 204
    .line 205
    invoke-static {p1}, Lcom/auris/audioplayer/dialogs/EditTagActivity;->H(Ljava/lang/String;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    iput-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 210
    .line 211
    iget-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 212
    .line 213
    invoke-static {p1}, Lcom/auris/audioplayer/dialogs/EditTagActivity;->H(Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    iput-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 218
    .line 219
    iget-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 220
    .line 221
    invoke-static {p1}, Lcom/auris/audioplayer/dialogs/EditTagActivity;->H(Ljava/lang/String;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    iput-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 226
    .line 227
    iget-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 228
    .line 229
    invoke-static {p1}, Lcom/auris/audioplayer/dialogs/EditTagActivity;->H(Ljava/lang/String;)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    iput-object p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 234
    .line 235
    :try_start_0
    invoke-virtual {v7}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    iput p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->year:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 248
    .line 249
    goto :goto_0

    .line 250
    :catch_0
    iput v2, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->year:I

    .line 251
    .line 252
    :goto_0
    :try_start_1
    invoke-virtual {v6}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 261
    .line 262
    .line 263
    move-result p1

    .line 264
    iput p1, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->track:I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 265
    .line 266
    goto :goto_1

    .line 267
    :catch_1
    iput v2, v10, Lcom/auris/audioplayer/scanner/TagAndMeta;->track:I

    .line 268
    .line 269
    :goto_1
    iput-boolean v2, v4, Lcom/auris/audioplayer/dialogs/EditTagActivity;->m:Z

    .line 270
    .line 271
    iget-object p1, v4, Lcom/auris/audioplayer/common/BaseActivity;->o:Lcom/auris/widget/StateBus;

    .line 272
    .line 273
    const v0, 0x7f0d00a2

    .line 274
    .line 275
    .line 276
    invoke-interface {p1, v0}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    check-cast p1, Lׅ/z22;

    .line 281
    .line 282
    if-eqz p1, :cond_2

    .line 283
    .line 284
    iget-object p1, p1, Lׅ/z22;->у:Ljava/lang/String;

    .line 285
    .line 286
    iget-object v0, v4, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 287
    .line 288
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 289
    .line 290
    .line 291
    move-result p1

    .line 292
    if-eqz p1, :cond_2

    .line 293
    .line 294
    iget-object p1, v4, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 295
    .line 296
    invoke-static {p1}, Lׅ/u31;->Р(Ljava/lang/String;)I

    .line 297
    .line 298
    .line 299
    move-result p1

    .line 300
    const/4 v0, 0x4

    .line 301
    if-eq p1, v0, :cond_0

    .line 302
    .line 303
    const/4 v0, 0x7

    .line 304
    if-ne p1, v0, :cond_2

    .line 305
    .line 306
    :cond_0
    iget-object p1, v4, Lcom/auris/audioplayer/common/BaseActivity;->o:Lcom/auris/widget/StateBus;

    .line 307
    .line 308
    const v0, 0x7f0d00a7

    .line 309
    .line 310
    .line 311
    invoke-interface {p1, v0}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 312
    .line 313
    .line 314
    move-result p1

    .line 315
    const/4 v0, 0x1

    .line 316
    if-ne p1, v0, :cond_1

    .line 317
    .line 318
    goto :goto_2

    .line 319
    :cond_1
    const/4 v0, 0x0

    .line 320
    :goto_2
    iput-boolean v0, v4, Lcom/auris/audioplayer/dialogs/EditTagActivity;->m:Z

    .line 321
    .line 322
    if-eqz v0, :cond_2

    .line 323
    .line 324
    const p1, 0x7f0d0034

    .line 325
    .line 326
    .line 327
    invoke-static {v4, p1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    const/4 v7, 0x0

    .line 332
    const-string v8, "EditTagActivity"

    .line 333
    .line 334
    const v5, 0x7f0d00cc

    .line 335
    .line 336
    .line 337
    const/4 v6, 0x0

    .line 338
    invoke-interface/range {v3 .. v8}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    :cond_2
    invoke-static {v4}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    iget-object v0, p1, Lׅ/ac;->B:Landroid/app/Activity;

    .line 346
    .line 347
    const v1, 0x7f0809cd

    .line 348
    .line 349
    .line 350
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    invoke-virtual {p1}, Lcom/auris/widget/base/DialogBehavior;->К()V

    .line 355
    .line 356
    .line 357
    iput-object v0, p1, Lcom/auris/widget/base/DialogBehavior;->j:Ljava/lang/String;

    .line 358
    .line 359
    iget-object v0, p1, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 360
    .line 361
    if-nez v0, :cond_3

    .line 362
    .line 363
    new-instance v0, Landroid/os/Handler;

    .line 364
    .line 365
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 370
    .line 371
    .line 372
    iput-object v0, p1, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 373
    .line 374
    :cond_3
    iget-object p1, p1, Lcom/auris/widget/base/DialogBehavior;->m:Lׅ/wu;

    .line 375
    .line 376
    const/16 v1, 0x1f4

    .line 377
    .line 378
    int-to-long v5, v1

    .line 379
    invoke-virtual {v0, p1, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 380
    .line 381
    .line 382
    new-instance p1, Ljava/lang/Thread;

    .line 383
    .line 384
    new-instance v0, Lׅ/kk2;

    .line 385
    .line 386
    const/16 v1, 0xb

    .line 387
    .line 388
    invoke-direct {v0, v4, v10, v1, v2}, Lׅ/kk2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 389
    .line 390
    .line 391
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 395
    .line 396
    .line 397
    return-void

    .line 398
    nop

    .line 399
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
