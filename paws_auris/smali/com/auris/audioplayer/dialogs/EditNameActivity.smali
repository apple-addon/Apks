.class public Lcom/auris/audioplayer/dialogs/EditNameActivity;
.super Lcom/auris/audioplayer/BaseDialogActivity;
.source "_"

# interfaces
.implements Landroid/text/TextWatcher;


# static fields
.field public static final synthetic r:I


# instance fields
.field public f:Z

.field public g:Z

.field public h:Lcom/auris/widget/base/EditText;

.field public i:Lcom/auris/widget/base/FastButton;

.field public j:Ljava/lang/String;

.field public k:Lcom/auris/audioplayer/rest/library/UriAndIds;

.field public l:Lׅ/bz;

.field public final m:[Ljava/lang/String;

.field public n:Ljava/util/regex/Pattern;

.field public q:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auris/audioplayer/BaseDialogActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "COUNT(_id)"

    .line 5
    .line 6
    filled-new-array {v0}, [Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->m:[Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 13

    .line 1
    invoke-super {p0, p1}, Lcom/auris/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_6

    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "obj"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v2, "__debug"

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-virtual {p1, v2, v3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const-string v2, "dialog_ok_button"

    .line 34
    .line 35
    const-string v4, "dialog_default_text_versioning"

    .line 36
    .line 37
    const-string v5, "dialog_check_exists"

    .line 38
    .line 39
    const-string v6, "dialog_text_regex"

    .line 40
    .line 41
    const-string v7, "dialog_default_text"

    .line 42
    .line 43
    const-string v8, "dialog_edit_field"

    .line 44
    .line 45
    const-string v9, "dialog_title"

    .line 46
    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    new-instance p1, Landroid/os/Bundle;

    .line 50
    .line 51
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 52
    .line 53
    .line 54
    new-instance v0, Landroid/content/ContentValues;

    .line 55
    .line 56
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 57
    .line 58
    .line 59
    const v10, 0x7f080042

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v10

    .line 66
    invoke-virtual {p1, v9, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string v10, "file_name"

    .line 70
    .line 71
    invoke-static {v10}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    invoke-virtual {p1, v8, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v10, "http://"

    .line 79
    .line 80
    invoke-virtual {p1, v7, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const-string v10, "^http[s]?://[\\w\\d.-]{6,}.*"

    .line 84
    .line 85
    invoke-virtual {p1, v6, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v5, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v4, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 92
    .line 93
    .line 94
    const v10, 0x7f080036

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v10

    .line 101
    invoke-virtual {p1, v2, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    new-instance v10, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 105
    .line 106
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 107
    .line 108
    .line 109
    move-result-object v11

    .line 110
    const-string v12, "RestLibrary"

    .line 111
    .line 112
    invoke-virtual {v11, v12}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v11

    .line 116
    check-cast v11, Lׅ/mg1;

    .line 117
    .line 118
    if-eqz v11, :cond_1

    .line 119
    .line 120
    invoke-virtual {v11}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 121
    .line 122
    .line 123
    move-result-object v11

    .line 124
    invoke-virtual {v11}, Lׅ/ri1;->Z0()Lׅ/si1;

    .line 125
    .line 126
    .line 127
    move-result-object v11

    .line 128
    invoke-virtual {v11}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 129
    .line 130
    .line 131
    move-result-object v11

    .line 132
    new-array v12, v3, [J

    .line 133
    .line 134
    invoke-direct {v10, v11, v12, v0, p1}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;)V

    .line 135
    .line 136
    .line 137
    move-object v0, v10

    .line 138
    goto :goto_0

    .line 139
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 140
    .line 141
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 142
    .line 143
    .line 144
    throw p1

    .line 145
    :cond_2
    :goto_0
    instance-of p1, v0, Landroid/os/Bundle;

    .line 146
    .line 147
    if-eqz p1, :cond_3

    .line 148
    .line 149
    check-cast v0, Landroid/os/Bundle;

    .line 150
    .line 151
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    :cond_3
    instance-of p1, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 156
    .line 157
    if-eqz p1, :cond_4

    .line 158
    .line 159
    check-cast v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 160
    .line 161
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->k:Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 162
    .line 163
    iget-object p1, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_4
    const/4 v0, 0x0

    .line 167
    move-object p1, v0

    .line 168
    :goto_1
    if-eqz v0, :cond_10

    .line 169
    .line 170
    if-nez p1, :cond_5

    .line 171
    .line 172
    goto/16 :goto_7

    .line 173
    .line 174
    :cond_5
    invoke-virtual {p1, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->j:Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {p1, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    const-string v1, "dialog_edit_label"

    .line 185
    .line 186
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {p1, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    const-string v8, "dialog_edit_mode"

    .line 195
    .line 196
    invoke-virtual {p1, v8, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 197
    .line 198
    .line 199
    move-result v8

    .line 200
    iput-boolean v8, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->f:Z

    .line 201
    .line 202
    const/4 v8, 0x1

    .line 203
    invoke-virtual {p1, v4, v8}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    iput-boolean v4, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->g:Z

    .line 208
    .line 209
    invoke-virtual {p1, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    invoke-static {v4}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    if-nez v6, :cond_6

    .line 218
    .line 219
    const/4 v6, 0x2

    .line 220
    :try_start_0
    invoke-static {v4, v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    iput-object v4, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->n:Ljava/util/regex/Pattern;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 225
    .line 226
    goto :goto_2

    .line 227
    :catchall_0
    move-exception v4

    .line 228
    const-string v6, "EditNameActivity"

    .line 229
    .line 230
    const-string v9, ""

    .line 231
    .line 232
    invoke-static {v6, v9, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 233
    .line 234
    .line 235
    :cond_6
    :goto_2
    invoke-virtual {p1, v5, v8}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 236
    .line 237
    .line 238
    move-result v4

    .line 239
    iput-boolean v4, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->q:Z

    .line 240
    .line 241
    invoke-static {v7}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 242
    .line 243
    .line 244
    move-result v4

    .line 245
    if-nez v4, :cond_7

    .line 246
    .line 247
    invoke-virtual {p0, v7}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 248
    .line 249
    .line 250
    goto :goto_3

    .line 251
    :cond_7
    const v4, 0x7f0807d2

    .line 252
    .line 253
    .line 254
    invoke-virtual {p0, v4}, Lcom/auris/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 255
    .line 256
    .line 257
    :goto_3
    const v4, 0x7f0d0234

    .line 258
    .line 259
    .line 260
    invoke-virtual {p0, v4}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    check-cast v4, Lcom/auris/widget/base/FastButton;

    .line 265
    .line 266
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    invoke-static {v2}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 271
    .line 272
    .line 273
    move-result v5

    .line 274
    if-eqz v5, :cond_8

    .line 275
    .line 276
    invoke-virtual {v4, v2}, Lcom/auris/widget/base/FastTextView;->Q(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    goto :goto_4

    .line 280
    :cond_8
    const v2, 0x7f080001

    .line 281
    .line 282
    .line 283
    invoke-virtual {v4, v2}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 284
    .line 285
    .line 286
    :goto_4
    invoke-virtual {v4, v3}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 287
    .line 288
    .line 289
    new-instance v2, Lׅ/zy;

    .line 290
    .line 291
    const/4 v5, 0x0

    .line 292
    invoke-direct {v2, p0, v5}, Lׅ/zy;-><init>(Lcom/auris/audioplayer/dialogs/EditNameActivity;I)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v4, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 296
    .line 297
    .line 298
    iput-object v4, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->i:Lcom/auris/widget/base/FastButton;

    .line 299
    .line 300
    const v2, 0x7f0d0233

    .line 301
    .line 302
    .line 303
    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    check-cast v2, Lcom/auris/widget/base/FastButton;

    .line 308
    .line 309
    const v4, 0x7f0800f9

    .line 310
    .line 311
    .line 312
    invoke-virtual {v2, v4}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 316
    .line 317
    .line 318
    new-instance v4, Lׅ/zy;

    .line 319
    .line 320
    const/4 v5, 0x1

    .line 321
    invoke-direct {v4, p0, v5}, Lׅ/zy;-><init>(Lcom/auris/audioplayer/dialogs/EditNameActivity;I)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v2, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 325
    .line 326
    .line 327
    const v2, 0x7f0d0232

    .line 328
    .line 329
    .line 330
    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    const/16 v4, 0x8

    .line 335
    .line 336
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 337
    .line 338
    .line 339
    const v2, 0x7f0d0235

    .line 340
    .line 341
    .line 342
    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 343
    .line 344
    .line 345
    move-result-object v2

    .line 346
    check-cast v2, Lcom/auris/widget/base/EditText;

    .line 347
    .line 348
    iput-object v2, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->h:Lcom/auris/widget/base/EditText;

    .line 349
    .line 350
    const-string v4, "dialog_input_type"

    .line 351
    .line 352
    const/16 v5, 0x4000

    .line 353
    .line 354
    invoke-virtual {p1, v4, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 355
    .line 356
    .line 357
    move-result v4

    .line 358
    invoke-static {v0}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 359
    .line 360
    .line 361
    move-result v5

    .line 362
    if-eqz v5, :cond_9

    .line 363
    .line 364
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 365
    .line 366
    .line 367
    move-result v5

    .line 368
    invoke-static {v5}, Ljava/lang/Character;->isLowerCase(C)Z

    .line 369
    .line 370
    .line 371
    move-result v5

    .line 372
    if-eqz v5, :cond_9

    .line 373
    .line 374
    or-int/lit8 v4, v4, 0x1

    .line 375
    .line 376
    :cond_9
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setInputType(I)V

    .line 377
    .line 378
    .line 379
    iget-boolean v4, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->f:Z

    .line 380
    .line 381
    if-eqz v4, :cond_a

    .line 382
    .line 383
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v2}, Landroid/widget/EditText;->selectAll()V

    .line 387
    .line 388
    .line 389
    goto :goto_5

    .line 390
    :cond_a
    invoke-static {v0}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 391
    .line 392
    .line 393
    move-result v4

    .line 394
    if-eqz v4, :cond_d

    .line 395
    .line 396
    iget-boolean v4, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->q:Z

    .line 397
    .line 398
    if-eqz v4, :cond_c

    .line 399
    .line 400
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 401
    .line 402
    .line 403
    move-result-object v4

    .line 404
    const-string v5, "__DataAPI"

    .line 405
    .line 406
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v4

    .line 410
    check-cast v4, Lׅ/fs;

    .line 411
    .line 412
    iget-object v5, v4, Lׅ/fs;->А:Lׅ/p20;

    .line 413
    .line 414
    new-instance v6, Lׅ/dz;

    .line 415
    .line 416
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 417
    .line 418
    .line 419
    iput-object v0, v6, Lׅ/dz;->B:Ljava/lang/String;

    .line 420
    .line 421
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->k:Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 422
    .line 423
    if-nez v0, :cond_b

    .line 424
    .line 425
    goto :goto_5

    .line 426
    :cond_b
    iget-object v0, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 427
    .line 428
    iput-object v0, v6, Lׅ/dz;->А:Landroid/net/Uri;

    .line 429
    .line 430
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->j:Ljava/lang/String;

    .line 431
    .line 432
    iput-object v0, v6, Lׅ/dz;->В:Ljava/lang/String;

    .line 433
    .line 434
    new-instance v0, Lׅ/az;

    .line 435
    .line 436
    const/4 v7, 0x0

    .line 437
    invoke-direct {v0, p0, v4, v7}, Lׅ/az;-><init>(Lcom/auris/audioplayer/dialogs/EditNameActivity;Lׅ/fs;I)V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v5}, Lׅ/p20;->B()Lׅ/hd;

    .line 441
    .line 442
    .line 443
    move-result-object v4

    .line 444
    iput-object v4, v0, Lׅ/j01;->X:Lׅ/l20;

    .line 445
    .line 446
    new-instance v4, Lׅ/bz;

    .line 447
    .line 448
    invoke-direct {v4, p0, v7}, Lׅ/bz;-><init>(Lcom/auris/audioplayer/dialogs/EditNameActivity;I)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v0, v4}, Lׅ/j01;->А(Lׅ/j01;)V

    .line 452
    .line 453
    .line 454
    iget-object v0, v5, Lׅ/p20;->В:Lׅ/gd;

    .line 455
    .line 456
    invoke-virtual {v4, v0}, Lׅ/j01;->y(Lׅ/l20;)V

    .line 457
    .line 458
    .line 459
    invoke-virtual {v4, v6}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 460
    .line 461
    .line 462
    goto :goto_5

    .line 463
    :cond_c
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v2}, Landroid/widget/EditText;->selectAll()V

    .line 467
    .line 468
    .line 469
    :cond_d
    :goto_5
    const-string v0, "dialog_text_hint"

    .line 470
    .line 471
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v2, p0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 479
    .line 480
    .line 481
    const-string v0, "dialog_message"

    .line 482
    .line 483
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object p1

    .line 487
    invoke-static {p1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 488
    .line 489
    .line 490
    move-result v0

    .line 491
    if-nez v0, :cond_e

    .line 492
    .line 493
    const v0, 0x7f0d0590

    .line 494
    .line 495
    .line 496
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 497
    .line 498
    .line 499
    move-result-object v0

    .line 500
    check-cast v0, Landroid/widget/TextView;

    .line 501
    .line 502
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 506
    .line 507
    .line 508
    :cond_e
    invoke-static {v1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 509
    .line 510
    .line 511
    move-result p1

    .line 512
    if-nez p1, :cond_f

    .line 513
    .line 514
    const p1, 0x7f0d0277

    .line 515
    .line 516
    .line 517
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 518
    .line 519
    .line 520
    move-result-object p1

    .line 521
    check-cast p1, Landroid/widget/TextView;

    .line 522
    .line 523
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 527
    .line 528
    .line 529
    :cond_f
    :goto_6
    return-void

    .line 530
    :cond_10
    :goto_7
    invoke-virtual {p0, v3}, Landroid/app/Activity;->setResult(I)V

    .line 531
    .line 532
    .line 533
    invoke-virtual {p0}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 534
    .line 535
    .line 536
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->h:Lcom/auris/widget/base/EditText;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->i:Lcom/auris/widget/base/FastButton;

    .line 4
    .line 5
    if-eqz p1, :cond_6

    .line 6
    .line 7
    if-eqz p2, :cond_6

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-virtual {p3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result p4

    .line 25
    const/4 v0, 0x0

    .line 26
    if-nez p4, :cond_0

    .line 27
    .line 28
    invoke-virtual {p2, v0}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget-object p4, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->n:Ljava/util/regex/Pattern;

    .line 33
    .line 34
    if-eqz p4, :cond_2

    .line 35
    .line 36
    invoke-virtual {p4, p3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 37
    .line 38
    .line 39
    move-result-object p4

    .line 40
    invoke-virtual {p4}, Ljava/util/regex/Matcher;->matches()Z

    .line 41
    .line 42
    .line 43
    move-result p4

    .line 44
    if-nez p4, :cond_1

    .line 45
    .line 46
    invoke-virtual {p2, v0}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 47
    .line 48
    .line 49
    const p2, 0x7f0802c4

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    const/4 p4, 0x0

    .line 61
    invoke-virtual {p1, p4}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    iget-boolean p1, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->q:Z

    .line 65
    .line 66
    if-eqz p1, :cond_5

    .line 67
    .line 68
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const-string p2, "__DataAPI"

    .line 73
    .line 74
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Lׅ/fs;

    .line 79
    .line 80
    iget-object p2, p1, Lׅ/fs;->А:Lׅ/p20;

    .line 81
    .line 82
    new-instance p4, Lׅ/dz;

    .line 83
    .line 84
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 85
    .line 86
    .line 87
    iput-object p3, p4, Lׅ/dz;->B:Ljava/lang/String;

    .line 88
    .line 89
    iget-object p3, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->k:Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 90
    .line 91
    if-nez p3, :cond_3

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    iget-object p3, p3, Lcom/auris/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 95
    .line 96
    iput-object p3, p4, Lׅ/dz;->А:Landroid/net/Uri;

    .line 97
    .line 98
    iget-object p3, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->j:Ljava/lang/String;

    .line 99
    .line 100
    iput-object p3, p4, Lׅ/dz;->В:Ljava/lang/String;

    .line 101
    .line 102
    iget-object p3, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->l:Lׅ/bz;

    .line 103
    .line 104
    if-nez p3, :cond_4

    .line 105
    .line 106
    new-instance p3, Lׅ/az;

    .line 107
    .line 108
    const/4 v0, 0x1

    .line 109
    invoke-direct {p3, p0, p1, v0}, Lׅ/az;-><init>(Lcom/auris/audioplayer/dialogs/EditNameActivity;Lׅ/fs;I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p2}, Lׅ/p20;->B()Lׅ/hd;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    iput-object p1, p3, Lׅ/j01;->X:Lׅ/l20;

    .line 117
    .line 118
    new-instance p1, Lׅ/bz;

    .line 119
    .line 120
    invoke-direct {p1, p0, v0}, Lׅ/bz;-><init>(Lcom/auris/audioplayer/dialogs/EditNameActivity;I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p3, p1}, Lׅ/j01;->А(Lׅ/j01;)V

    .line 124
    .line 125
    .line 126
    iget-object p2, p2, Lׅ/p20;->В:Lׅ/gd;

    .line 127
    .line 128
    invoke-virtual {p1, p2}, Lׅ/j01;->y(Lׅ/l20;)V

    .line 129
    .line 130
    .line 131
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->l:Lׅ/bz;

    .line 132
    .line 133
    move-object p3, p1

    .line 134
    goto :goto_0

    .line 135
    :cond_4
    invoke-virtual {p3}, Lׅ/j01;->В()V

    .line 136
    .line 137
    .line 138
    :goto_0
    invoke-virtual {p3, p4}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_5
    const/4 p1, 0x1

    .line 143
    invoke-virtual {p2, p1}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 144
    .line 145
    .line 146
    :cond_6
    :goto_1
    return-void
.end method
