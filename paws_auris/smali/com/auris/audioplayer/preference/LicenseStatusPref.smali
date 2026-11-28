.class public final Lcom/auris/audioplayer/preference/LicenseStatusPref;
.super Lcom/auris/audioplayer/preference/ProgressPreference;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;


# static fields
.field public static final Companion:Lׅ/fk0;

.field public static l:Z


# instance fields
.field public final i:Landroid/os/Handler;

.field public final j:Z

.field public final k:Lׅ/ek0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/fk0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auris/audioplayer/preference/LicenseStatusPref;->Companion:Lׅ/fk0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auris/audioplayer/preference/ProgressPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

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
    iput-object v1, p0, Lcom/auris/audioplayer/preference/LicenseStatusPref;->i:Landroid/os/Handler;

    .line 15
    .line 16
    sget-object v1, Lׅ/wa1;->p0:[I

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
    iput-boolean p2, p0, Lcom/auris/audioplayer/preference/LicenseStatusPref;->j:Z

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
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;->setIconAlignedTop(I)V

    .line 38
    .line 39
    .line 40
    new-instance p1, Lׅ/ek0;

    .line 41
    .line 42
    const/4 p2, 0x0

    .line 43
    invoke-direct {p1, p0, p2}, Lׅ/ek0;-><init>(Lcom/auris/audioplayer/preference/LicenseStatusPref;I)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lcom/auris/audioplayer/preference/LicenseStatusPref;->k:Lׅ/ek0;

    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/LicenseStatusPref;->i:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, Lcom/auris/audioplayer/preference/PrefBase;->B()V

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
    sget-object v2, Lׅ/aj0;->P:Lׅ/pg0;

    .line 10
    .line 11
    iget v2, v2, Lׅ/qg0;->А:I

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
    sget-object v5, Lׅ/aj0;->р:Lׅ/hh;

    .line 34
    .line 35
    iget-boolean v5, v5, Lׅ/ih;->А:Z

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
    const v2, 0x7f0802da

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
    const v5, 0x7f0802db

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const v5, 0x7f0802d9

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
    sget-object v0, Lׅ/aj0;->о:Lׅ/ey1;

    .line 68
    .line 69
    iget-object v0, v0, Lׅ/fy1;->А:Ljava/lang/String;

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
    if-eqz v2, :cond_7

    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-nez v5, :cond_5

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_5
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {p0, v2}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 94
    .line 95
    .line 96
    const v2, 0x7f02028c

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v2}, Lcom/auris/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-lez v2, :cond_6

    .line 107
    .line 108
    const v2, 0x7f08060f

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {p0, v2}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 116
    .line 117
    .line 118
    new-instance v2, Lׅ/je;

    .line 119
    .line 120
    const/4 v4, 0x2

    .line 121
    invoke-direct {v2, v3, v4, v0}, Lׅ/je;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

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
    const/4 v5, 0x2

    .line 130
    :try_start_0
    const-class v6, Lcom/auris/audioplayer/Sync;

    .line 131
    .line 132
    monitor-enter v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 133
    :try_start_1
    const-string v0, "ps"

    .line 134
    .line 135
    invoke-static {v0}, Lcom/auris/audioplayer/Sync;->B(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-static {v2, v14}, Lcom/auris/audioplayer/Sync;->В(ILjava/lang/Object;)I

    .line 139
    .line 140
    .line 141
    const/4 v0, -0x1

    .line 142
    invoke-static {v0}, Lcom/auris/audioplayer/Sync;->native_lock(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 146
    const/4 v0, -0x2

    .line 147
    :try_start_2
    invoke-static {v0}, Lcom/auris/audioplayer/Sync;->native_lock(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 151
    const/4 v0, -0x3

    .line 152
    :try_start_3
    invoke-static {v0}, Lcom/auris/audioplayer/Sync;->native_lock(I)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 157
    .line 158
    .line 159
    invoke-static {v5}, Lcom/auris/audioplayer/Sync;->native_close(I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 160
    .line 161
    .line 162
    :try_start_4
    monitor-exit v6

    .line 163
    goto :goto_6

    .line 164
    :catchall_0
    nop

    .line 165
    goto :goto_6

    .line 166
    :catchall_1
    move-exception v0

    .line 167
    goto :goto_5

    .line 168
    :catchall_2
    move-exception v0

    .line 169
    move-object v8, v14

    .line 170
    goto :goto_5

    .line 171
    :catchall_3
    move-exception v0

    .line 172
    move-object v7, v14

    .line 173
    move-object v8, v7

    .line 174
    :goto_5
    monitor-exit v6

    .line 175
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 176
    :catchall_4
    nop

    .line 177
    move-object v7, v14

    .line 178
    move-object v8, v7

    .line 179
    :goto_6
    sget-object v0, Lׅ/aj0;->H:Lׅ/pg0;

    .line 180
    .line 181
    iget v6, v0, Lׅ/qg0;->А:I

    .line 182
    .line 183
    const/16 v9, 0xe5

    .line 184
    .line 185
    if-lt v6, v9, :cond_12

    .line 186
    .line 187
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    sget-object v6, Lׅ/aj0;->Р:Lׅ/pg0;

    .line 192
    .line 193
    iget v10, v6, Lׅ/qg0;->А:I

    .line 194
    .line 195
    const v11, 0x7f080256

    .line 196
    .line 197
    .line 198
    if-eq v10, v3, :cond_c

    .line 199
    .line 200
    if-eq v10, v5, :cond_b

    .line 201
    .line 202
    const/4 v3, 0x7

    .line 203
    if-eq v10, v3, :cond_a

    .line 204
    .line 205
    const/16 v3, 0x8

    .line 206
    .line 207
    if-eq v10, v3, :cond_9

    .line 208
    .line 209
    const/16 v3, 0x9

    .line 210
    .line 211
    if-eq v10, v3, :cond_8

    .line 212
    .line 213
    move-object v3, v8

    .line 214
    move-object v2, v14

    .line 215
    goto :goto_8

    .line 216
    :cond_8
    invoke-virtual {v2, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    :goto_7
    move-object v3, v8

    .line 221
    goto :goto_8

    .line 222
    :cond_9
    const v3, 0x7f080816

    .line 223
    .line 224
    .line 225
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    goto :goto_7

    .line 230
    :cond_a
    const v3, 0x7f08029b

    .line 231
    .line 232
    .line 233
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    goto :goto_7

    .line 238
    :cond_b
    const v3, 0x7f0804a7

    .line 239
    .line 240
    .line 241
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    goto :goto_7

    .line 246
    :cond_c
    invoke-virtual {v2, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    goto :goto_7

    .line 251
    :goto_8
    new-instance v8, Lׅ/lw1;

    .line 252
    .line 253
    invoke-direct {v8}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 254
    .line 255
    .line 256
    iget v6, v6, Lׅ/qg0;->А:I

    .line 257
    .line 258
    if-ne v6, v5, :cond_f

    .line 259
    .line 260
    iget v0, v0, Lׅ/qg0;->А:I

    .line 261
    .line 262
    if-lt v0, v9, :cond_d

    .line 263
    .line 264
    sget-object v0, Lׅ/aj0;->О:Lׅ/ey1;

    .line 265
    .line 266
    iget-object v0, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 267
    .line 268
    goto :goto_9

    .line 269
    :cond_d
    move-object v0, v14

    .line 270
    :goto_9
    if-eqz v0, :cond_f

    .line 271
    .line 272
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 273
    .line 274
    .line 275
    move-result v6

    .line 276
    const/4 v9, 0x6

    .line 277
    if-le v6, v9, :cond_f

    .line 278
    .line 279
    invoke-virtual {v8}, Landroid/text/SpannableStringBuilder;->length()I

    .line 280
    .line 281
    .line 282
    move-result v6

    .line 283
    if-lez v6, :cond_e

    .line 284
    .line 285
    const-string v6, "\n"

    .line 286
    .line 287
    invoke-virtual {v8, v6}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 288
    .line 289
    .line 290
    :cond_e
    invoke-virtual {v0, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v4

    .line 294
    invoke-virtual {v8, v4}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 295
    .line 296
    .line 297
    const-string v4, "****"

    .line 298
    .line 299
    invoke-virtual {v8, v4}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-virtual {v8, v0}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 307
    .line 308
    .line 309
    :cond_f
    if-eqz v2, :cond_11

    .line 310
    .line 311
    invoke-virtual {v8}, Landroid/text/SpannableStringBuilder;->length()I

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    if-lez v0, :cond_10

    .line 316
    .line 317
    const-string v0, "\n"

    .line 318
    .line 319
    invoke-virtual {v8, v0}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 320
    .line 321
    .line 322
    :cond_10
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    invoke-static {v0}, Lׅ/hg0;->Х(Landroid/content/Context;)Lׅ/iz1;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    invoke-virtual {v8, v2, v0}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    :cond_11
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    const v2, 0x7f08096a

    .line 338
    .line 339
    .line 340
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v6

    .line 344
    const/16 v12, 0x380

    .line 345
    .line 346
    const/4 v13, 0x0

    .line 347
    const/4 v2, 0x1

    .line 348
    move-object v4, v3

    .line 349
    const/4 v3, 0x0

    .line 350
    move-object v5, v7

    .line 351
    const/4 v7, 0x0

    .line 352
    const/4 v9, 0x0

    .line 353
    const/4 v10, 0x0

    .line 354
    const/4 v11, 0x0

    .line 355
    move-object v1, p0

    .line 356
    invoke-static/range {v1 .. v13}, Lcom/auris/audioplayer/preference/RawTextPreference;->setLines$default(Lcom/auris/audioplayer/preference/RawTextPreference;ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    const v0, 0x7f02006f

    .line 360
    .line 361
    .line 362
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 363
    .line 364
    .line 365
    goto :goto_e

    .line 366
    :cond_12
    invoke-virtual {p0, v4}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    instance-of v3, v3, Landroid/preference/PreferenceCategory;

    .line 374
    .line 375
    if-nez v3, :cond_13

    .line 376
    .line 377
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    const v4, 0x7f08017f

    .line 382
    .line 383
    .line 384
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v3

    .line 388
    move-object v4, v3

    .line 389
    goto :goto_a

    .line 390
    :cond_13
    move-object v4, v14

    .line 391
    :goto_a
    iget v0, v0, Lׅ/qg0;->А:I

    .line 392
    .line 393
    if-ne v0, v5, :cond_14

    .line 394
    .line 395
    move-object v6, v14

    .line 396
    goto :goto_d

    .line 397
    :cond_14
    if-eq v0, v5, :cond_16

    .line 398
    .line 399
    if-ne v0, v2, :cond_15

    .line 400
    .line 401
    goto :goto_b

    .line 402
    :cond_15
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    const v2, 0x7f080055

    .line 407
    .line 408
    .line 409
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    goto :goto_c

    .line 414
    :cond_16
    :goto_b
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    const v2, 0x7f08006a

    .line 419
    .line 420
    .line 421
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    :goto_c
    const-string v2, "\u2022 "

    .line 426
    .line 427
    invoke-static {v2, v0}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    move-object v6, v0

    .line 432
    :goto_d
    const/16 v12, 0x3e0

    .line 433
    .line 434
    const/4 v13, 0x0

    .line 435
    const/4 v2, 0x1

    .line 436
    const/4 v3, 0x0

    .line 437
    const/4 v5, 0x0

    .line 438
    const/4 v7, 0x0

    .line 439
    const/4 v8, 0x0

    .line 440
    const/4 v9, 0x0

    .line 441
    const/4 v10, 0x0

    .line 442
    const/4 v11, 0x0

    .line 443
    move-object v1, p0

    .line 444
    invoke-static/range {v1 .. v13}, Lcom/auris/audioplayer/preference/RawTextPreference;->setLines$default(Lcom/auris/audioplayer/preference/RawTextPreference;ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Object;)V

    .line 445
    .line 446
    .line 447
    const v0, 0x7f020562

    .line 448
    .line 449
    .line 450
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 451
    .line 452
    .line 453
    :goto_e
    invoke-virtual {p0, v14}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 454
    .line 455
    .line 456
    return-void
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/fw1;->В(Lׅ/sw;I)I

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
    iget-object v0, p0, Lcom/auris/audioplayer/preference/LicenseStatusPref;->k:Lׅ/ek0;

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

.method public onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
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
    iget-object p1, p0, Lcom/auris/audioplayer/preference/LicenseStatusPref;->i:Landroid/os/Handler;

    .line 14
    .line 15
    iget-object p2, p0, Lcom/auris/audioplayer/preference/LicenseStatusPref;->k:Lׅ/ek0;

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
    iget-boolean v0, p0, Lcom/auris/audioplayer/preference/LicenseStatusPref;->j:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    sget-object v0, Lׅ/aj0;->O:Lׅ/ey1;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 9
    .line 10
    sget-object v2, Lׅ/aj0;->P:Lׅ/pg0;

    .line 11
    .line 12
    iget v2, v2, Lׅ/qg0;->А:I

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
    sget-object v3, Lׅ/aj0;->H:Lׅ/pg0;

    .line 33
    .line 34
    iget v4, v3, Lׅ/qg0;->А:I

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
    iget v0, v3, Lׅ/qg0;->А:I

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
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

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
    invoke-super {p0}, Lcom/auris/audioplayer/preference/PrefBase;->В()V

    .line 71
    .line 72
    .line 73
    sget-object v0, Lׅ/aj0;->H:Lׅ/pg0;

    .line 74
    .line 75
    iget v0, v0, Lׅ/qg0;->А:I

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
    sget-boolean v0, Lcom/auris/audioplayer/preference/LicenseStatusPref;->l:Z

    .line 83
    .line 84
    if-nez v0, :cond_7

    .line 85
    .line 86
    sput-boolean v1, Lcom/auris/audioplayer/preference/LicenseStatusPref;->l:Z

    .line 87
    .line 88
    invoke-virtual {p0, v1}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Lׅ/ek0;

    .line 92
    .line 93
    const/4 v1, 0x1

    .line 94
    invoke-direct {v0, p0, v1}, Lׅ/ek0;-><init>(Lcom/auris/audioplayer/preference/LicenseStatusPref;I)V

    .line 95
    .line 96
    .line 97
    const-wide/16 v1, 0x3e8

    .line 98
    .line 99
    iget-object v3, p0, Lcom/auris/audioplayer/preference/LicenseStatusPref;->i:Landroid/os/Handler;

    .line 100
    .line 101
    invoke-virtual {v3, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 102
    .line 103
    .line 104
    :cond_7
    :goto_3
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/LicenseStatusPref;->X()V

    .line 105
    .line 106
    .line 107
    return-void
.end method
