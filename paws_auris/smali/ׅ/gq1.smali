.class public final Lׅ/gq1;
.super Lׅ/rq1;
.source "_"

# interfaces
.implements Lׅ/r20;


# instance fields
.field public D:Lcom/auris/audioplayer/preference/RawTextPreference;

.field public E:Lcom/auris/audioplayer/preference/RawTextPreference;

.field public F:Lcom/auris/audioplayer/preference/RawTextPreference;

.field public final G:Lׅ/cq1;

.field public final synthetic v:Lׅ/eq1;

.field public final w:Lcom/auris/audioplayer/plugin/NativePluginManager;

.field public z:Lcom/auris/audioplayer/preference/RawTextPreference;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/tp1;I)V
    .locals 1

    .line 1
    const v0, 0x7f160003

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, Lׅ/rq1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/tp1;II)V

    .line 5
    .line 6
    .line 7
    sget-object p1, Lׅ/fq1;->B:Lׅ/eq1;

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/gq1;->v:Lׅ/eq1;

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string p2, "__NativePluginManager"

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string p2, "null cannot be cast to non-null type com.auris.audioplayer.plugin.NativePluginManager"

    .line 24
    .line 25
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast p1, Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 29
    .line 30
    iput-object p1, p0, Lׅ/gq1;->w:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 31
    .line 32
    new-instance p1, Lׅ/cq1;

    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    invoke-direct {p1, p0, p2}, Lׅ/cq1;-><init>(Lׅ/gq1;I)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lׅ/gq1;->G:Lׅ/cq1;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final B(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gq1;->v:Lׅ/eq1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sput p1, Lׅ/fq1;->A:I

    .line 7
    .line 8
    return-void
.end method

.method public final M()V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v9, Lׅ/qq0;->C:[Ljava/lang/Integer;

    .line 4
    .line 5
    iget-boolean v1, v0, Lׅ/bq1;->k:Z

    .line 6
    .line 7
    iget-object v10, v0, Lׅ/gq1;->G:Lׅ/cq1;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const-string v1, "global_pipeline64"

    .line 12
    .line 13
    iget-object v2, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/auris/audioplayer/preference/MultilineSwitchPreference;

    .line 20
    .line 21
    invoke-virtual {v1, v10}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "pipeline64_opts"

    .line 25
    .line 26
    iget-object v2, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 33
    .line 34
    iput-object v1, v0, Lׅ/gq1;->z:Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 35
    .line 36
    :cond_0
    iget-object v11, v0, Lׅ/gq1;->z:Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 37
    .line 38
    const-string v12, "   "

    .line 39
    .line 40
    iget-object v13, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 41
    .line 42
    const-string v14, "\n"

    .line 43
    .line 44
    const/16 v16, 0x0

    .line 45
    .line 46
    if-nez v11, :cond_1

    .line 47
    .line 48
    move-object/from16 v20, v9

    .line 49
    .line 50
    goto/16 :goto_3

    .line 51
    .line 52
    :cond_1
    new-instance v1, Lׅ/lw1;

    .line 53
    .line 54
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Lׅ/gq1;->В()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    sget-object v3, Lׅ/fq1;->X:Lׅ/fq1;

    .line 62
    .line 63
    invoke-static {v3, v2}, Lׅ/fw1;->B(Lׅ/q20;I)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    sget-object v2, Lׅ/qq0;->О:[Ljava/lang/Integer;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    sget-object v2, Lׅ/qq0;->о:[Ljava/lang/Integer;

    .line 73
    .line 74
    :goto_0
    array-length v4, v2

    .line 75
    const/4 v5, 0x0

    .line 76
    const/4 v6, 0x1

    .line 77
    :goto_1
    if-ge v5, v4, :cond_4

    .line 78
    .line 79
    aget-object v7, v2, v5

    .line 80
    .line 81
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    move v8, v4

    .line 86
    invoke-static {v7}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    if-eqz v6, :cond_3

    .line 91
    .line 92
    const/16 v17, 0x0

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_3
    invoke-virtual {v1, v14}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    move/from16 v17, v6

    .line 99
    .line 100
    :goto_2
    invoke-static {v13, v7}, Lׅ/i21;->К(Landroid/content/Context;I)I

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    invoke-static {v1, v13, v6}, Lׅ/e0;->В(Lׅ/lw1;Landroid/content/Context;I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v12}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 108
    .line 109
    .line 110
    move v6, v8

    .line 111
    new-instance v8, Lׅ/kn;

    .line 112
    .line 113
    const/4 v15, 0x5

    .line 114
    invoke-direct {v8, v15}, Lׅ/kn;-><init>(I)V

    .line 115
    .line 116
    .line 117
    move-object v15, v2

    .line 118
    iget-object v2, v0, Lׅ/gq1;->w:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 119
    .line 120
    move/from16 v18, v5

    .line 121
    .line 122
    const v5, 0x7f0800b8

    .line 123
    .line 124
    .line 125
    move/from16 v19, v6

    .line 126
    .line 127
    const/4 v6, 0x0

    .line 128
    move-object/from16 v20, v3

    .line 129
    .line 130
    move v3, v7

    .line 131
    const-string v7, "pipeline64"

    .line 132
    .line 133
    move-object/from16 v21, v20

    .line 134
    .line 135
    move-object/from16 v20, v9

    .line 136
    .line 137
    move-object/from16 v9, v21

    .line 138
    .line 139
    invoke-virtual/range {v0 .. v8}, Lׅ/rq1;->U(Lׅ/lw1;Lcom/auris/audioplayer/plugin/NativePluginManager;ILjava/lang/String;IILjava/lang/String;Lkotlin/jvm/functions/Function2;)V

    .line 140
    .line 141
    .line 142
    add-int/lit8 v5, v18, 0x1

    .line 143
    .line 144
    move-object v3, v9

    .line 145
    move-object v2, v15

    .line 146
    move/from16 v6, v17

    .line 147
    .line 148
    move/from16 v4, v19

    .line 149
    .line 150
    move-object/from16 v9, v20

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_4
    move-object/from16 v20, v9

    .line 154
    .line 155
    move-object v9, v3

    .line 156
    invoke-virtual {v0, v1, v9}, Lׅ/rq1;->T(Lׅ/lw1;Lׅ/q20;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v11, v1}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v11}, Lcom/auris/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 163
    .line 164
    .line 165
    :goto_3
    iget-boolean v1, v0, Lׅ/bq1;->k:Z

    .line 166
    .line 167
    if-nez v1, :cond_5

    .line 168
    .line 169
    const-string v1, "global_follow_sr"

    .line 170
    .line 171
    iget-object v2, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 172
    .line 173
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    check-cast v1, Lcom/auris/audioplayer/preference/MultilineSwitchPreference;

    .line 178
    .line 179
    new-instance v2, Lׅ/cq1;

    .line 180
    .line 181
    const/4 v3, 0x1

    .line 182
    invoke-direct {v2, v0, v3}, Lׅ/cq1;-><init>(Lׅ/gq1;I)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 186
    .line 187
    .line 188
    const-string v1, "follow_sr_opts"

    .line 189
    .line 190
    iget-object v2, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 191
    .line 192
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    check-cast v1, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 197
    .line 198
    iput-object v1, v0, Lׅ/gq1;->D:Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 199
    .line 200
    :cond_5
    iget-object v9, v0, Lׅ/gq1;->D:Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 201
    .line 202
    if-nez v9, :cond_6

    .line 203
    .line 204
    goto/16 :goto_8

    .line 205
    .line 206
    :cond_6
    new-instance v1, Lׅ/lw1;

    .line 207
    .line 208
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0}, Lׅ/gq1;->В()I

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    sget-object v11, Lׅ/fq1;->x:Lׅ/fq1;

    .line 216
    .line 217
    invoke-static {v11, v2}, Lׅ/fw1;->B(Lׅ/q20;I)Z

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    if-eqz v2, :cond_7

    .line 222
    .line 223
    sget-object v2, Lׅ/qq0;->O:[Ljava/lang/Integer;

    .line 224
    .line 225
    :goto_4
    move-object v15, v2

    .line 226
    goto :goto_5

    .line 227
    :cond_7
    sget-object v2, Lׅ/qq0;->o:[Ljava/lang/Integer;

    .line 228
    .line 229
    goto :goto_4

    .line 230
    :goto_5
    array-length v2, v15

    .line 231
    const/4 v3, 0x0

    .line 232
    const/4 v4, 0x1

    .line 233
    :goto_6
    if-ge v3, v2, :cond_9

    .line 234
    .line 235
    aget-object v5, v15, v3

    .line 236
    .line 237
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    move v6, v4

    .line 242
    invoke-static {v5}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v4

    .line 246
    if-eqz v6, :cond_8

    .line 247
    .line 248
    const/16 v17, 0x0

    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_8
    invoke-virtual {v1, v14}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 252
    .line 253
    .line 254
    move/from16 v17, v6

    .line 255
    .line 256
    :goto_7
    invoke-static {v13, v5}, Lׅ/i21;->К(Landroid/content/Context;I)I

    .line 257
    .line 258
    .line 259
    move-result v6

    .line 260
    invoke-static {v1, v13, v6}, Lׅ/e0;->В(Lׅ/lw1;Landroid/content/Context;I)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v1, v12}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 264
    .line 265
    .line 266
    new-instance v8, Lׅ/kn;

    .line 267
    .line 268
    const/4 v6, 0x6

    .line 269
    invoke-direct {v8, v6}, Lׅ/kn;-><init>(I)V

    .line 270
    .line 271
    .line 272
    move v6, v2

    .line 273
    iget-object v2, v0, Lׅ/gq1;->w:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 274
    .line 275
    move v7, v3

    .line 276
    move v3, v5

    .line 277
    const v5, 0x7f080222

    .line 278
    .line 279
    .line 280
    move/from16 v18, v6

    .line 281
    .line 282
    const/4 v6, 0x0

    .line 283
    move/from16 v19, v7

    .line 284
    .line 285
    const-string v7, "sample_rate"

    .line 286
    .line 287
    invoke-virtual/range {v0 .. v8}, Lׅ/rq1;->U(Lׅ/lw1;Lcom/auris/audioplayer/plugin/NativePluginManager;ILjava/lang/String;IILjava/lang/String;Lkotlin/jvm/functions/Function2;)V

    .line 288
    .line 289
    .line 290
    add-int/lit8 v3, v19, 0x1

    .line 291
    .line 292
    move/from16 v4, v17

    .line 293
    .line 294
    move/from16 v2, v18

    .line 295
    .line 296
    goto :goto_6

    .line 297
    :cond_9
    invoke-virtual {v0, v1, v11}, Lׅ/rq1;->T(Lׅ/lw1;Lׅ/q20;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v9, v1}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v9}, Lcom/auris/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 304
    .line 305
    .line 306
    :goto_8
    iget-boolean v1, v0, Lׅ/bq1;->k:Z

    .line 307
    .line 308
    if-nez v1, :cond_a

    .line 309
    .line 310
    const-string v1, "global_dsd_remaster"

    .line 311
    .line 312
    iget-object v2, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 313
    .line 314
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    check-cast v1, Lcom/auris/audioplayer/preference/MultilineSwitchPreference;

    .line 319
    .line 320
    invoke-virtual {v1, v10}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 321
    .line 322
    .line 323
    const-string v1, "dsd_remaster_opts"

    .line 324
    .line 325
    iget-object v2, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 326
    .line 327
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    check-cast v1, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 332
    .line 333
    iput-object v1, v0, Lׅ/gq1;->E:Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 334
    .line 335
    :cond_a
    iget-object v9, v0, Lׅ/gq1;->E:Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 336
    .line 337
    const/4 v10, 0x2

    .line 338
    if-nez v9, :cond_b

    .line 339
    .line 340
    goto :goto_b

    .line 341
    :cond_b
    new-instance v1, Lׅ/lw1;

    .line 342
    .line 343
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 344
    .line 345
    .line 346
    const/4 v2, 0x1

    .line 347
    const/4 v11, 0x0

    .line 348
    :goto_9
    if-ge v11, v10, :cond_d

    .line 349
    .line 350
    aget-object v3, v20, v11

    .line 351
    .line 352
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 353
    .line 354
    .line 355
    move-result v3

    .line 356
    invoke-static {v3}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v4

    .line 360
    if-eqz v2, :cond_c

    .line 361
    .line 362
    const/4 v15, 0x0

    .line 363
    goto :goto_a

    .line 364
    :cond_c
    invoke-virtual {v1, v14}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 365
    .line 366
    .line 367
    move v15, v2

    .line 368
    :goto_a
    invoke-static {v13, v3}, Lׅ/i21;->К(Landroid/content/Context;I)I

    .line 369
    .line 370
    .line 371
    move-result v2

    .line 372
    invoke-static {v1, v13, v2}, Lׅ/e0;->В(Lׅ/lw1;Landroid/content/Context;I)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v1, v12}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 376
    .line 377
    .line 378
    new-instance v8, Lׅ/kn;

    .line 379
    .line 380
    const/4 v2, 0x3

    .line 381
    invoke-direct {v8, v2}, Lׅ/kn;-><init>(I)V

    .line 382
    .line 383
    .line 384
    iget-object v2, v0, Lׅ/gq1;->w:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 385
    .line 386
    const v5, 0x7f0801c2

    .line 387
    .line 388
    .line 389
    const/4 v6, 0x0

    .line 390
    const-string v7, "dsd_remaster"

    .line 391
    .line 392
    invoke-virtual/range {v0 .. v8}, Lׅ/rq1;->U(Lׅ/lw1;Lcom/auris/audioplayer/plugin/NativePluginManager;ILjava/lang/String;IILjava/lang/String;Lkotlin/jvm/functions/Function2;)V

    .line 393
    .line 394
    .line 395
    add-int/lit8 v11, v11, 0x1

    .line 396
    .line 397
    move v2, v15

    .line 398
    goto :goto_9

    .line 399
    :cond_d
    invoke-virtual {v9, v1}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v9}, Lcom/auris/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 403
    .line 404
    .line 405
    :goto_b
    iget-boolean v1, v0, Lׅ/bq1;->k:Z

    .line 406
    .line 407
    if-nez v1, :cond_e

    .line 408
    .line 409
    const-string v1, "global_perfect_bit_perfect"

    .line 410
    .line 411
    iget-object v2, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 412
    .line 413
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    check-cast v1, Lcom/auris/audioplayer/preference/MultilineSwitchPreference;

    .line 418
    .line 419
    new-instance v2, Lׅ/cq1;

    .line 420
    .line 421
    const/4 v3, 0x2

    .line 422
    invoke-direct {v2, v0, v3}, Lׅ/cq1;-><init>(Lׅ/gq1;I)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 426
    .line 427
    .line 428
    const-string v1, "perfect_bit_perfect_opts"

    .line 429
    .line 430
    iget-object v2, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 431
    .line 432
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    check-cast v1, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 437
    .line 438
    iput-object v1, v0, Lׅ/gq1;->F:Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 439
    .line 440
    :cond_e
    iget-object v9, v0, Lׅ/gq1;->F:Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 441
    .line 442
    if-nez v9, :cond_f

    .line 443
    .line 444
    goto :goto_e

    .line 445
    :cond_f
    new-instance v1, Lׅ/lw1;

    .line 446
    .line 447
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 448
    .line 449
    .line 450
    const/4 v11, 0x0

    .line 451
    const/4 v15, 0x1

    .line 452
    :goto_c
    if-ge v11, v10, :cond_11

    .line 453
    .line 454
    aget-object v2, v20, v11

    .line 455
    .line 456
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 457
    .line 458
    .line 459
    move-result v3

    .line 460
    invoke-static {v3}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v4

    .line 464
    if-eqz v15, :cond_10

    .line 465
    .line 466
    const/4 v15, 0x0

    .line 467
    goto :goto_d

    .line 468
    :cond_10
    invoke-virtual {v1, v14}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 469
    .line 470
    .line 471
    :goto_d
    invoke-static {v13, v3}, Lׅ/i21;->К(Landroid/content/Context;I)I

    .line 472
    .line 473
    .line 474
    move-result v2

    .line 475
    invoke-static {v1, v13, v2}, Lׅ/e0;->В(Lׅ/lw1;Landroid/content/Context;I)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v1, v12}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 479
    .line 480
    .line 481
    new-instance v8, Lׅ/kn;

    .line 482
    .line 483
    const/4 v2, 0x4

    .line 484
    invoke-direct {v8, v2}, Lׅ/kn;-><init>(I)V

    .line 485
    .line 486
    .line 487
    iget-object v2, v0, Lׅ/gq1;->w:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 488
    .line 489
    const v5, 0x7f080474

    .line 490
    .line 491
    .line 492
    const/4 v6, 0x0

    .line 493
    const-string v7, "perfect_bit_perfect"

    .line 494
    .line 495
    invoke-virtual/range {v0 .. v8}, Lׅ/rq1;->U(Lׅ/lw1;Lcom/auris/audioplayer/plugin/NativePluginManager;ILjava/lang/String;IILjava/lang/String;Lkotlin/jvm/functions/Function2;)V

    .line 496
    .line 497
    .line 498
    add-int/lit8 v11, v11, 0x1

    .line 499
    .line 500
    goto :goto_c

    .line 501
    :cond_11
    invoke-virtual {v9, v1}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v9}, Lcom/auris/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 505
    .line 506
    .line 507
    :goto_e
    const-string v1, "restore_defaults"

    .line 508
    .line 509
    iget-object v2, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 510
    .line 511
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 512
    .line 513
    .line 514
    move-result-object v1

    .line 515
    new-instance v2, Lׅ/bk1;

    .line 516
    .line 517
    const/4 v3, 0x3

    .line 518
    invoke-direct {v2, v3, v0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 522
    .line 523
    .line 524
    return-void
.end method

.method public final А(Ljava/lang/String;)Lׅ/q20;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gq1;->v:Lׅ/eq1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lׅ/fq1;->valueOf(Ljava/lang/String;)Lׅ/fq1;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final В()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gq1;->v:Lׅ/eq1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget v0, Lׅ/fq1;->A:I

    .line 7
    .line 8
    return v0
.end method
