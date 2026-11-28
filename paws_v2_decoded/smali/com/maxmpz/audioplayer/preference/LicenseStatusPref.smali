.class public final Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;
.super Lcom/maxmpz/audioplayer/preference/ProgressPreference;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static final Companion:Lׅ/oj0;

.field public static l:Z


# instance fields
.field public final i:Landroid/os/Handler;

.field public final j:Z

.field public final k:Lׅ/nj0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/oj0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->Companion:Lׅ/oj0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 3
    .line 4
    .line 5
    new-instance v1, Landroid/os/Handler;

    .line 6
    .line 7
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->i:Landroid/os/Handler;

    .line 15
    .line 16
    sget-object v1, Lׅ/m91;->r0:[I

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {p1, p2, v1, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1, v2, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->j:Z

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 30
    .line 31
    .line 32
    const-string p1, "license_status"

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setKey(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIconAlignedTop(I)V

    .line 38
    .line 39
    .line 40
    new-instance p1, Lׅ/nj0;

    .line 41
    .line 42
    invoke-direct {p1, p0, v2}, Lׅ/nj0;-><init>(Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->k:Lׅ/nj0;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->i:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->B()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final X()V
    .locals 15

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v2, Lׅ/ji0;->р:Lׅ/yf0;

    .line 10
    .line 11
    iget v2, v2, Lׅ/zf0;->А:I

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    const/4 v4, 0x0

    .line 15
    if-lez v2, :cond_0

    .line 16
    .line 17
    int-to-long v5, v2

    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v7

    .line 22
    const/16 v2, 0x3e8

    .line 23
    .line 24
    int-to-long v9, v2

    .line 25
    div-long/2addr v7, v9

    .line 26
    cmp-long v2, v5, v7

    .line 27
    .line 28
    if-lez v2, :cond_0

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v2, 0x0

    .line 33
    :goto_0
    sget-object v5, Lׅ/ji0;->p:Lׅ/gh;

    .line 34
    .line 35
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 36
    .line 37
    const/4 v14, 0x0

    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    if-eqz v5, :cond_1

    .line 41
    .line 42
    const v2, 0x7f080369

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const v2, 0x7f08010e

    .line 47
    .line 48
    .line 49
    :goto_1
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    if-eqz v5, :cond_2

    .line 54
    .line 55
    const v5, 0x7f08036a

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const v5, 0x7f080368

    .line 60
    .line 61
    .line 62
    :goto_2
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    goto :goto_3

    .line 67
    :cond_3
    sget-object v0, Lׅ/ji0;->o:Lׅ/yx1;

    .line 68
    .line 69
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 70
    .line 71
    if-nez v0, :cond_4

    .line 72
    .line 73
    const-string v0, ""

    .line 74
    .line 75
    :cond_4
    move-object v2, v14

    .line 76
    :goto_3
    const/4 v5, 0x2

    .line 77
    if-eqz v2, :cond_7

    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    if-nez v6, :cond_5

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_5
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {p0, v2}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 95
    .line 96
    .line 97
    const v2, 0x7f02028c

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-lez v2, :cond_6

    .line 108
    .line 109
    const v2, 0x7f0806a1

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 117
    .line 118
    .line 119
    new-instance v2, Lׅ/je;

    .line 120
    .line 121
    invoke-direct {v2, v3, v5, v0}, Lׅ/je;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 125
    .line 126
    .line 127
    :cond_6
    return-void

    .line 128
    :cond_7
    :goto_4
    const/4 v2, 0x3

    .line 129
    :try_start_0
    sget-object v6, Lׅ/ty1;->В:Ljava/lang/Class;

    .line 130
    .line 131
    monitor-enter v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 132
    :try_start_1
    const-string v0, "ps"

    .line 133
    .line 134
    invoke-static {v0}, Lׅ/ty1;->B(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v2, v14}, Lׅ/ty1;->В(ILjava/lang/Object;)I

    .line 138
    .line 139
    .line 140
    const/4 v0, -0x1

    .line 141
    invoke-static {v0}, Lׅ/fxC6;->Z(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 145
    const/4 v0, -0x2

    .line 146
    :try_start_2
    invoke-static {v0}, Lׅ/fxC6;->Z(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 150
    const/4 v0, -0x3

    .line 151
    :try_start_3
    invoke-static {v0}, Lׅ/fxC6;->Z(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v5}, Lׅ/fxC6;->E(I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 159
    .line 160
    .line 161
    :try_start_4
    monitor-exit v6

    .line 162
    goto :goto_6

    .line 163
    :catchall_0
    nop

    .line 164
    goto :goto_6

    .line 165
    :catchall_1
    move-exception v0

    .line 166
    goto :goto_5

    .line 167
    :catchall_2
    move-exception v0

    .line 168
    move-object v8, v14

    .line 169
    goto :goto_5

    .line 170
    :catchall_3
    move-exception v0

    .line 171
    move-object v7, v14

    .line 172
    move-object v8, v7

    .line 173
    :goto_5
    monitor-exit v6

    .line 174
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 175
    :catchall_4
    nop

    .line 176
    move-object v7, v14

    .line 177
    move-object v8, v7

    .line 178
    :goto_6
    sget-object v0, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 179
    .line 180
    iget v6, v0, Lׅ/zf0;->А:I

    .line 181
    .line 182
    const/16 v9, 0xe5

    .line 183
    .line 184
    if-lt v6, v9, :cond_12

    .line 185
    .line 186
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    sget-object v6, Lׅ/ji0;->P:Lׅ/yf0;

    .line 191
    .line 192
    iget v10, v6, Lׅ/zf0;->А:I

    .line 193
    .line 194
    const v11, 0x7f0802c4

    .line 195
    .line 196
    .line 197
    if-eq v10, v3, :cond_c

    .line 198
    .line 199
    if-eq v10, v5, :cond_b

    .line 200
    .line 201
    const/4 v3, 0x7

    .line 202
    if-eq v10, v3, :cond_a

    .line 203
    .line 204
    const/16 v3, 0x8

    .line 205
    .line 206
    if-eq v10, v3, :cond_9

    .line 207
    .line 208
    const/16 v3, 0x9

    .line 209
    .line 210
    if-eq v10, v3, :cond_8

    .line 211
    .line 212
    move-object v3, v8

    .line 213
    move-object v2, v14

    .line 214
    goto :goto_8

    .line 215
    :cond_8
    invoke-virtual {v2, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    :goto_7
    move-object v3, v8

    .line 220
    goto :goto_8

    .line 221
    :cond_9
    const v3, 0x7f0808b4

    .line 222
    .line 223
    .line 224
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    goto :goto_7

    .line 229
    :cond_a
    const v3, 0x7f08030d

    .line 230
    .line 231
    .line 232
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    goto :goto_7

    .line 237
    :cond_b
    const v3, 0x7f080531

    .line 238
    .line 239
    .line 240
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    goto :goto_7

    .line 245
    :cond_c
    invoke-virtual {v2, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    goto :goto_7

    .line 250
    :goto_8
    new-instance v8, Lׅ/dw1;

    .line 251
    .line 252
    invoke-direct {v8}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 253
    .line 254
    .line 255
    iget v6, v6, Lׅ/zf0;->А:I

    .line 256
    .line 257
    if-ne v6, v5, :cond_f

    .line 258
    .line 259
    iget v0, v0, Lׅ/zf0;->А:I

    .line 260
    .line 261
    if-lt v0, v9, :cond_d

    .line 262
    .line 263
    sget-object v0, Lׅ/ji0;->O:Lׅ/yx1;

    .line 264
    .line 265
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 266
    .line 267
    goto :goto_9

    .line 268
    :cond_d
    move-object v0, v14

    .line 269
    :goto_9
    if-eqz v0, :cond_f

    .line 270
    .line 271
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 272
    .line 273
    .line 274
    move-result v6

    .line 275
    const/4 v9, 0x6

    .line 276
    if-le v6, v9, :cond_f

    .line 277
    .line 278
    invoke-virtual {v8}, Landroid/text/SpannableStringBuilder;->length()I

    .line 279
    .line 280
    .line 281
    move-result v6

    .line 282
    if-lez v6, :cond_e

    .line 283
    .line 284
    const-string v6, "\n"

    .line 285
    .line 286
    invoke-virtual {v8, v6}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 287
    .line 288
    .line 289
    :cond_e
    invoke-virtual {v0, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v4

    .line 293
    invoke-virtual {v8, v4}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 294
    .line 295
    .line 296
    const-string v4, "****"

    .line 297
    .line 298
    invoke-virtual {v8, v4}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v0, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    invoke-virtual {v8, v0}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 306
    .line 307
    .line 308
    :cond_f
    if-eqz v2, :cond_11

    .line 309
    .line 310
    invoke-virtual {v8}, Landroid/text/SpannableStringBuilder;->length()I

    .line 311
    .line 312
    .line 313
    move-result v0

    .line 314
    if-lez v0, :cond_10

    .line 315
    .line 316
    const-string v0, "\n"

    .line 317
    .line 318
    invoke-virtual {v8, v0}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 319
    .line 320
    .line 321
    :cond_10
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-static {v0}, Lׅ/qf0;->Х(Landroid/content/Context;)Lׅ/jz1;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    invoke-virtual {v8, v2, v0}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    :cond_11
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    const v2, 0x7f080a30

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v6

    .line 343
    const/16 v12, 0x380

    .line 344
    .line 345
    const/4 v13, 0x0

    .line 346
    const/4 v2, 0x1

    .line 347
    move-object v4, v3

    .line 348
    const/4 v3, 0x0

    .line 349
    move-object v5, v7

    .line 350
    const/4 v7, 0x0

    .line 351
    const/4 v9, 0x0

    .line 352
    const/4 v10, 0x0

    .line 353
    const/4 v11, 0x0

    .line 354
    move-object v1, p0

    .line 355
    invoke-static/range {v1 .. v13}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setLines$default(Lcom/maxmpz/audioplayer/preference/RawTextPreference;ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    const v0, 0x7f02006f

    .line 359
    .line 360
    .line 361
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 362
    .line 363
    .line 364
    goto :goto_e

    .line 365
    :cond_12
    invoke-virtual {p0, v4}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 369
    .line 370
    .line 371
    move-result-object v3

    .line 372
    instance-of v3, v3, Landroid/preference/PreferenceCategory;

    .line 373
    .line 374
    if-nez v3, :cond_13

    .line 375
    .line 376
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 377
    .line 378
    .line 379
    move-result-object v3

    .line 380
    const v4, 0x7f0801e5

    .line 381
    .line 382
    .line 383
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    move-object v4, v3

    .line 388
    goto :goto_a

    .line 389
    :cond_13
    move-object v4, v14

    .line 390
    :goto_a
    iget v0, v0, Lׅ/zf0;->А:I

    .line 391
    .line 392
    if-ne v0, v5, :cond_14

    .line 393
    .line 394
    move-object v6, v14

    .line 395
    goto :goto_d

    .line 396
    :cond_14
    if-eq v0, v5, :cond_16

    .line 397
    .line 398
    if-ne v0, v2, :cond_15

    .line 399
    .line 400
    goto :goto_b

    .line 401
    :cond_15
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    const v2, 0x7f080056

    .line 406
    .line 407
    .line 408
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    goto :goto_c

    .line 413
    :cond_16
    :goto_b
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    const v2, 0x7f0800ca

    .line 418
    .line 419
    .line 420
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    :goto_c
    const-string v2, "\u2022 "

    .line 425
    .line 426
    invoke-static {v2, v0}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    move-object v6, v0

    .line 431
    :goto_d
    const/16 v12, 0x3e0

    .line 432
    .line 433
    const/4 v13, 0x0

    .line 434
    const/4 v2, 0x1

    .line 435
    const/4 v3, 0x0

    .line 436
    const/4 v5, 0x0

    .line 437
    const/4 v7, 0x0

    .line 438
    const/4 v8, 0x0

    .line 439
    const/4 v9, 0x0

    .line 440
    const/4 v10, 0x0

    .line 441
    const/4 v11, 0x0

    .line 442
    move-object v1, p0

    .line 443
    invoke-static/range {v1 .. v13}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setLines$default(Lcom/maxmpz/audioplayer/preference/RawTextPreference;ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Object;)V

    .line 444
    .line 445
    .line 446
    const v0, 0x7f020562

    .line 447
    .line 448
    .line 449
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 450
    .line 451
    .line 452
    :goto_e
    invoke-virtual {p0, v14}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 453
    .line 454
    .line 455
    return-void
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/hw1;->В(Lׅ/gv;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final getUpdateRunnable()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->k:Lׅ/nj0;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic onActivityResume()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0xf0d0154

    .line 2
    .line 3
    .line 4
    if-eq p2, p1, :cond_1

    .line 5
    .line 6
    const p1, 0x7f0d0669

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
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->i:Landroid/os/Handler;

    .line 14
    .line 15
    iget-object p2, p0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->k:Lׅ/nj0;

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 p3, 0x64

    .line 21
    .line 22
    invoke-virtual {p1, p2, p3, p4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final В()V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->j:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    sget-object v0, Lׅ/ji0;->о:Lׅ/yx1;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 9
    .line 10
    sget-object v2, Lׅ/ji0;->р:Lׅ/yf0;

    .line 11
    .line 12
    iget v2, v2, Lׅ/zf0;->А:I

    .line 13
    .line 14
    if-lez v2, :cond_0

    .line 15
    .line 16
    int-to-long v2, v2

    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    const/16 v6, 0x3e8

    .line 22
    .line 23
    int-to-long v6, v6

    .line 24
    div-long/2addr v4, v6

    .line 25
    cmp-long v6, v2, v4

    .line 26
    .line 27
    if-lez v6, :cond_0

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v2, 0x0

    .line 32
    :goto_0
    sget-object v3, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 33
    .line 34
    iget v4, v3, Lׅ/zf0;->А:I

    .line 35
    .line 36
    const/16 v5, 0x110

    .line 37
    .line 38
    if-lt v4, v5, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    if-nez v2, :cond_5

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_5

    .line 50
    .line 51
    :cond_2
    iget v0, v3, Lׅ/zf0;->А:I

    .line 52
    .line 53
    const/4 v2, 0x2

    .line 54
    if-eq v0, v2, :cond_5

    .line 55
    .line 56
    const/4 v2, 0x3

    .line 57
    if-ne v0, v2, :cond_3

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-eqz v0, :cond_4

    .line 65
    .line 66
    invoke-virtual {v0, p0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 67
    .line 68
    .line 69
    :cond_4
    return-void

    .line 70
    :cond_5
    :goto_2
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->В()V

    .line 71
    .line 72
    .line 73
    sget-object v0, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 74
    .line 75
    iget v0, v0, Lׅ/zf0;->А:I

    .line 76
    .line 77
    const/16 v2, 0xe5

    .line 78
    .line 79
    if-lt v0, v2, :cond_6

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_6
    sget-boolean v0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->l:Z

    .line 83
    .line 84
    if-nez v0, :cond_7

    .line 85
    .line 86
    sput-boolean v1, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->l:Z

    .line 87
    .line 88
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Lׅ/nj0;

    .line 92
    .line 93
    const/4 v1, 0x1

    .line 94
    invoke-direct {v0, p0, v1}, Lׅ/nj0;-><init>(Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;I)V

    .line 95
    .line 96
    .line 97
    const-wide/16 v1, 0x3e8

    .line 98
    .line 99
    iget-object v3, p0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->i:Landroid/os/Handler;

    .line 100
    .line 101
    invoke-virtual {v3, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 102
    .line 103
    .line 104
    :cond_7
    :goto_3
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->X()V

    .line 105
    .line 106
    .line 107
    return-void
.end method
