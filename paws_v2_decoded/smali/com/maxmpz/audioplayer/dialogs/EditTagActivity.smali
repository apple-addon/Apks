.class public Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;
.super Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;
.source "_"


# static fields
.field public static final synthetic s:I


# instance fields
.field public volatile l:Z

.field public m:Z

.field public n:Z

.field public q:Landroid/os/ParcelFileDescriptor;

.field public r:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static р(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x200

    .line 6
    .line 7
    if-le v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :cond_0
    return-object p0
.end method


# virtual methods
.method public final H(Ljava/lang/String;Lׅ/m22;)Lcom/maxmpz/audioplayer/scanner/TagAndMeta;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->H(Ljava/lang/String;Lׅ/m22;)Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p2, 0x0

    .line 10
    :goto_0
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->l:Z

    .line 11
    .line 12
    return-object p1
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 10

    .line 1
    const-string v0, "EditTagActivity"

    .line 2
    .line 3
    const-string v1, "can\'t write mPath="

    .line 4
    .line 5
    const-string v2, "not writeable="

    .line 6
    .line 7
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->onCreate(Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    goto/16 :goto_a

    .line 17
    .line 18
    :cond_0
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/BaseDialogActivity;->d:Z

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    const/4 v4, 0x0

    .line 22
    if-nez p1, :cond_9

    .line 23
    .line 24
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    goto/16 :goto_a

    .line 29
    .line 30
    :cond_1
    new-instance v5, Lׅ/gk1;

    .line 31
    .line 32
    invoke-direct {v5}, Lׅ/gk1;-><init>()V

    .line 33
    .line 34
    .line 35
    :try_start_0
    invoke-static {p1}, Lׅ/fk1;->О(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    const/4 v7, 0x0

    .line 40
    const-string v8, "rw"

    .line 41
    .line 42
    if-nez v6, :cond_7

    .line 43
    .line 44
    :try_start_1
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 45
    .line 46
    const/16 v9, 0x17

    .line 47
    .line 48
    if-lt v6, v9, :cond_2

    .line 49
    .line 50
    invoke-static {p1}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-eqz v6, :cond_2

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto/16 :goto_5

    .line 59
    .line 60
    :cond_2
    invoke-static {p1}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_file_writeable(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    if-eqz v6, :cond_3

    .line 65
    .line 66
    :goto_0
    const/4 p1, 0x1

    .line 67
    :goto_1
    const/4 v0, 0x0

    .line 68
    goto :goto_4

    .line 69
    :cond_3
    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    new-instance v2, Ljava/io/File;

    .line 77
    .line 78
    invoke-direct {v2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2, v3}, Ljava/io/File;->setWritable(Z)Z

    .line 82
    .line 83
    .line 84
    invoke-static {p1}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_file_writeable(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 88
    if-eqz v2, :cond_4

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_4
    :try_start_2
    invoke-virtual {v5, p0, p1}, Lׅ/gk1;->K(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 92
    .line 93
    .line 94
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 95
    if-eqz v2, :cond_5

    .line 96
    .line 97
    :try_start_3
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    invoke-virtual {v6, v2, v8}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 102
    .line 103
    .line 104
    move-result-object v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 105
    goto :goto_2

    .line 106
    :catchall_1
    move-exception v2

    .line 107
    :try_start_4
    const-string v6, "SAFUtilsContext"

    .line 108
    .line 109
    const-string v8, ""

    .line 110
    .line 111
    invoke-static {v6, v8, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 112
    .line 113
    .line 114
    :cond_5
    :goto_2
    iput-object v7, p0, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->q:Landroid/os/ParcelFileDescriptor;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 115
    .line 116
    :try_start_5
    invoke-virtual {v5}, Lׅ/gk1;->close()V

    .line 117
    .line 118
    .line 119
    iget-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->q:Landroid/os/ParcelFileDescriptor;

    .line 120
    .line 121
    if-eqz v2, :cond_6

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_6
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    const v0, 0x7f0d015c

    .line 132
    .line 133
    .line 134
    invoke-static {p0, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    new-instance v1, Lׅ/h31;

    .line 139
    .line 140
    invoke-direct {v1, p1, p1}, Lׅ/h31;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    const p1, 0x7f0d0042

    .line 144
    .line 145
    .line 146
    invoke-interface {v0, p1, v4, v4, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    const/4 p1, 0x0

    .line 150
    const/4 v0, 0x1

    .line 151
    goto :goto_4

    .line 152
    :catchall_2
    move-exception p1

    .line 153
    invoke-virtual {v5}, Lׅ/gk1;->close()V

    .line 154
    .line 155
    .line 156
    throw p1

    .line 157
    :cond_7
    :goto_3
    invoke-virtual {v5, p0, p1, v8, v7}, Lׅ/gk1;->р(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->q:Landroid/os/ParcelFileDescriptor;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 162
    .line 163
    if-eqz p1, :cond_8

    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_8
    const/4 p1, 0x0

    .line 167
    goto :goto_1

    .line 168
    :goto_4
    invoke-virtual {v5}, Lׅ/gk1;->close()V

    .line 169
    .line 170
    .line 171
    if-nez p1, :cond_a

    .line 172
    .line 173
    if-nez v0, :cond_a

    .line 174
    .line 175
    new-instance p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 176
    .line 177
    invoke-direct {p1, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 178
    .line 179
    .line 180
    const v1, 0x7f080258

    .line 181
    .line 182
    .line 183
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    const v1, 0x7f08027f

    .line 188
    .line 189
    .line 190
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    new-instance v1, Lׅ/yf;

    .line 195
    .line 196
    invoke-direct {v1, v3, p0}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    const v2, 0x7f0802c0

    .line 200
    .line 201
    .line 202
    invoke-virtual {p1, v2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 210
    .line 211
    .line 212
    goto :goto_7

    .line 213
    :goto_5
    :try_start_6
    invoke-virtual {v5}, Lׅ/gk1;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 214
    .line 215
    .line 216
    goto :goto_6

    .line 217
    :catchall_3
    move-exception v0

    .line 218
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 219
    .line 220
    .line 221
    :goto_6
    throw p1

    .line 222
    :cond_9
    const/4 v0, 0x0

    .line 223
    :cond_a
    :goto_7
    const p1, 0x7f08023c

    .line 224
    .line 225
    .line 226
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 227
    .line 228
    .line 229
    const p1, 0x7f0d0234

    .line 230
    .line 231
    .line 232
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 237
    .line 238
    const v1, 0x7f0808bc

    .line 239
    .line 240
    .line 241
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p1, v4}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 245
    .line 246
    .line 247
    const v1, 0x7f0d0264

    .line 248
    .line 249
    .line 250
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    check-cast v1, Lcom/maxmpz/widget/base/EditText;

    .line 255
    .line 256
    new-instance v2, Ljava/util/ArrayList;

    .line 257
    .line 258
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v1}, Landroid/widget/TextView;->getFilters()[Landroid/text/InputFilter;

    .line 262
    .line 263
    .line 264
    move-result-object v5

    .line 265
    array-length v6, v5

    .line 266
    const/4 v7, 0x0

    .line 267
    :goto_8
    if-ge v7, v6, :cond_c

    .line 268
    .line 269
    aget-object v8, v5, v7

    .line 270
    .line 271
    instance-of v9, v8, Landroid/text/InputFilter$LengthFilter;

    .line 272
    .line 273
    if-nez v9, :cond_b

    .line 274
    .line 275
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    :cond_b
    add-int/lit8 v7, v7, 0x1

    .line 279
    .line 280
    goto :goto_8

    .line 281
    :cond_c
    new-array v5, v4, [Landroid/text/InputFilter;

    .line 282
    .line 283
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    check-cast v2, [Landroid/text/InputFilter;

    .line 288
    .line 289
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setFilters([Landroid/text/InputFilter;)V

    .line 290
    .line 291
    .line 292
    const v1, 0x7f0d0233

    .line 293
    .line 294
    .line 295
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    check-cast v1, Lcom/maxmpz/widget/base/FastButton;

    .line 300
    .line 301
    const v2, 0x7f080169

    .line 302
    .line 303
    .line 304
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 305
    .line 306
    .line 307
    new-instance v2, Lׅ/rx;

    .line 308
    .line 309
    invoke-direct {v2, p0, v4}, Lׅ/rx;-><init>(Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;I)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 313
    .line 314
    .line 315
    new-instance p1, Lׅ/rx;

    .line 316
    .line 317
    invoke-direct {p1, p0, v3}, Lׅ/rx;-><init>(Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;I)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v1, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 321
    .line 322
    .line 323
    const p1, 0x7f0d0254

    .line 324
    .line 325
    .line 326
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    check-cast p1, Lcom/maxmpz/widget/player/GenresPopupListLayout;

    .line 331
    .line 332
    new-instance v1, Lׅ/X;

    .line 333
    .line 334
    const/4 v2, 0x4

    .line 335
    invoke-direct {v1, v2, p0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 336
    .line 337
    .line 338
    iput-object v1, p1, Lcom/maxmpz/widget/player/GenresPopupListLayout;->D0:Lׅ/X;

    .line 339
    .line 340
    new-instance v1, Lׅ/rx;

    .line 341
    .line 342
    const/4 v2, 0x2

    .line 343
    invoke-direct {v1, p0, v2}, Lׅ/rx;-><init>(Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;I)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 347
    .line 348
    .line 349
    const p1, 0x7f0d06d1

    .line 350
    .line 351
    .line 352
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 353
    .line 354
    .line 355
    move-result-object p1

    .line 356
    check-cast p1, Landroid/widget/TextView;

    .line 357
    .line 358
    if-eqz p1, :cond_e

    .line 359
    .line 360
    sget-object v1, Lׅ/p20;->X0:Lׅ/st1;

    .line 361
    .line 362
    iget-object v5, v1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 363
    .line 364
    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 365
    .line 366
    .line 367
    move-result v5

    .line 368
    if-eqz v5, :cond_d

    .line 369
    .line 370
    const/16 v1, 0x8

    .line 371
    .line 372
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 373
    .line 374
    .line 375
    goto :goto_9

    .line 376
    :cond_d
    const v5, 0x7f0805d9

    .line 377
    .line 378
    .line 379
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v5

    .line 383
    iget-object v1, v1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 384
    .line 385
    new-array v2, v2, [Ljava/lang/Object;

    .line 386
    .line 387
    aput-object v5, v2, v4

    .line 388
    .line 389
    aput-object v1, v2, v3

    .line 390
    .line 391
    const v1, 0x7f0803b6

    .line 392
    .line 393
    .line 394
    invoke-virtual {p0, v1, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v1

    .line 398
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 399
    .line 400
    .line 401
    :cond_e
    :goto_9
    if-eqz v0, :cond_f

    .line 402
    .line 403
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 404
    .line 405
    .line 406
    :cond_f
    :goto_a
    return-void
.end method

.method public final onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->q:Landroid/os/ParcelFileDescriptor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v0

    .line 10
    const-string v1, "EditTagActivity"

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 15
    .line 16
    .line 17
    :cond_0
    :goto_0
    invoke-super {p0}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->onDestroy()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final p(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 4
    .line 5
    .line 6
    const v1, 0x7f080258

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const v0, 0x104000a

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p1, v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final Н()V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/DialogBehavior;->о(Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->l:Z

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->j:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v1, 0x0

    .line 26
    :goto_0
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->m:Z

    .line 27
    .line 28
    const v0, 0x7f0d0234

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->m:Z

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 38
    .line 39
    .line 40
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->m:Z

    .line 41
    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    const v0, 0x7f08023e

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->p(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    :goto_1
    return-void
.end method

.method public final О()V
    .locals 7

    .line 1
    :try_start_0
    new-instance v0, Landroid/content/ContentValues;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "tag_status"

    .line 7
    .line 8
    invoke-static {v1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 18
    .line 19
    .line 20
    iget v1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 21
    .line 22
    const/4 v2, -0x1

    .line 23
    if-eq v1, v2, :cond_0

    .line 24
    .line 25
    const-string v1, "file_type"

    .line 26
    .line 27
    invoke-static {v1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 32
    .line 33
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    move-exception v0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    :goto_0
    const-string v1, "folder_files.updated_at"

    .line 44
    .line 45
    invoke-static {v1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 50
    .line 51
    .line 52
    move-result-wide v2

    .line 53
    const-wide/16 v4, 0x3e8

    .line 54
    .line 55
    div-long/2addr v2, v4

    .line 56
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const-string v2, "RestLibrary"

    .line 68
    .line 69
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Lׅ/bf1;

    .line 74
    .line 75
    if-eqz v1, :cond_2

    .line 76
    .line 77
    iget-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {v1}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    const-string v4, "name=? COLLATE NOCASE AND folder_id=(SELECT _id FROM folders WHERE path=? COLLATE NOCASE)"

    .line 92
    .line 93
    invoke-static {v2}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    invoke-static {v2}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-static {v2}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    filled-new-array {v5, v2}, [Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v3, v1, v0, v4, v2}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-lez v0, :cond_1

    .line 114
    .line 115
    const-string v2, "tags edited"

    .line 116
    .line 117
    const/4 v5, 0x0

    .line 118
    const/4 v6, 0x0

    .line 119
    const/4 v3, 0x0

    .line 120
    const/4 v4, 0x1

    .line 121
    move-object v1, p0

    .line 122
    invoke-static/range {v1 .. v6}, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->B(Landroid/content/Context;Ljava/lang/String;ZZZI)V

    .line 123
    .line 124
    .line 125
    :cond_1
    return-void

    .line 126
    :cond_2
    new-instance v0, Ljava/lang/AssertionError;

    .line 127
    .line 128
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 129
    .line 130
    .line 131
    throw v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 132
    :goto_1
    const-string v1, "EditTagActivity"

    .line 133
    .line 134
    const-string v2, ""

    .line 135
    .line 136
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 140
    .line 141
    .line 142
    return-void
.end method
