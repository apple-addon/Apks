.class public final Lׅ/so1;
.super Lׅ/dp1;
.source "_"

# interfaces
.implements Lׅ/g10;


# instance fields
.field public final D:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

.field public E:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

.field public F:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

.field public G:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

.field public I:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

.field public final J:Lׅ/oo1;

.field public final synthetic z:Lׅ/qo1;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V
    .locals 1

    .line 1
    const v0, 0x7f160003

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, Lׅ/dp1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V

    .line 5
    .line 6
    .line 7
    sget-object p1, Lׅ/ro1;->B:Lׅ/qo1;

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/so1;->z:Lׅ/qo1;

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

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
    const-string p2, "null cannot be cast to non-null type com.maxmpz.audioplayer.plugin.NativePluginManager"

    .line 24
    .line 25
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast p1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 29
    .line 30
    iput-object p1, p0, Lׅ/so1;->D:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 31
    .line 32
    new-instance p1, Lׅ/oo1;

    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    invoke-direct {p1, p0, p2}, Lׅ/oo1;-><init>(Lׅ/so1;I)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lׅ/so1;->J:Lׅ/oo1;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final B(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/so1;->z:Lׅ/qo1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sput p1, Lׅ/ro1;->A:I

    .line 7
    .line 8
    return-void
.end method

.method public final S()V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v9, Lׅ/vp0;->P:[Ljava/lang/Integer;

    .line 4
    .line 5
    iget-boolean v1, v0, Lׅ/no1;->m:Z

    .line 6
    .line 7
    iget-object v10, v0, Lׅ/so1;->J:Lׅ/oo1;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const-string v1, "global_pipeline64"

    .line 12
    .line 13
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;

    .line 20
    .line 21
    invoke-virtual {v1, v10}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "pipeline64_opts"

    .line 25
    .line 26
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 33
    .line 34
    iput-object v1, v0, Lׅ/so1;->E:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 35
    .line 36
    :cond_0
    iget-object v11, v0, Lׅ/so1;->E:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 37
    .line 38
    iget-object v12, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 39
    .line 40
    const-string v13, "   "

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
    move-object/from16 v21, v9

    .line 49
    .line 50
    goto/16 :goto_3

    .line 51
    .line 52
    :cond_1
    new-instance v1, Lׅ/dw1;

    .line 53
    .line 54
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Lׅ/so1;->В()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    sget-object v3, Lׅ/ro1;->X:Lׅ/ro1;

    .line 62
    .line 63
    invoke-static {v3, v2}, Lׅ/hw1;->B(Lׅ/f10;I)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    sget-object v2, Lׅ/vp0;->K:[Ljava/lang/Integer;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    sget-object v2, Lׅ/vp0;->H:[Ljava/lang/Integer;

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
    invoke-static {v7}, Lׅ/cz0;->x(I)Ljava/lang/String;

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
    invoke-virtual {v1, v14}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    move/from16 v17, v6

    .line 99
    .line 100
    :goto_2
    invoke-static {v12, v7}, Lׅ/f11;->К(Landroid/content/Context;I)I

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    invoke-static {v1, v12, v6}, Lׅ/h0;->B(Lׅ/dw1;Landroid/content/Context;I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v13}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 108
    .line 109
    .line 110
    move v6, v8

    .line 111
    new-instance v8, Lׅ/tm;

    .line 112
    .line 113
    const/4 v15, 0x6

    .line 114
    invoke-direct {v8, v15}, Lׅ/tm;-><init>(I)V

    .line 115
    .line 116
    .line 117
    move-object v15, v2

    .line 118
    iget-object v2, v0, Lׅ/so1;->D:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 119
    .line 120
    move/from16 v19, v5

    .line 121
    .line 122
    const v5, 0x7f080127

    .line 123
    .line 124
    .line 125
    move/from16 v20, v6

    .line 126
    .line 127
    const/4 v6, 0x0

    .line 128
    move-object/from16 v21, v3

    .line 129
    .line 130
    move v3, v7

    .line 131
    const-string v7, "pipeline64"

    .line 132
    .line 133
    move-object/from16 v22, v21

    .line 134
    .line 135
    move-object/from16 v21, v9

    .line 136
    .line 137
    move-object/from16 v9, v22

    .line 138
    .line 139
    invoke-virtual/range {v0 .. v8}, Lׅ/dp1;->a0(Lׅ/dw1;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;ILjava/lang/String;IILjava/lang/String;Lkotlin/jvm/functions/Function2;)V

    .line 140
    .line 141
    .line 142
    add-int/lit8 v5, v19, 0x1

    .line 143
    .line 144
    move-object v3, v9

    .line 145
    move-object v2, v15

    .line 146
    move/from16 v6, v17

    .line 147
    .line 148
    move/from16 v4, v20

    .line 149
    .line 150
    move-object/from16 v9, v21

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_4
    move-object/from16 v21, v9

    .line 154
    .line 155
    move-object v9, v3

    .line 156
    invoke-virtual {v0, v1, v9}, Lׅ/dp1;->Y(Lׅ/dw1;Lׅ/f10;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v11, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v11}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 163
    .line 164
    .line 165
    :goto_3
    iget-boolean v1, v0, Lׅ/no1;->m:Z

    .line 166
    .line 167
    if-nez v1, :cond_5

    .line 168
    .line 169
    const-string v1, "global_follow_sr"

    .line 170
    .line 171
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 172
    .line 173
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    check-cast v1, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;

    .line 178
    .line 179
    new-instance v2, Lׅ/oo1;

    .line 180
    .line 181
    const/4 v9, 0x1

    .line 182
    invoke-direct {v2, v0, v9}, Lׅ/oo1;-><init>(Lׅ/so1;I)V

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
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 191
    .line 192
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    check-cast v1, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 197
    .line 198
    iput-object v1, v0, Lׅ/so1;->F:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_5
    const/4 v9, 0x1

    .line 202
    :goto_4
    iget-object v11, v0, Lׅ/so1;->F:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 203
    .line 204
    if-nez v11, :cond_6

    .line 205
    .line 206
    goto :goto_8

    .line 207
    :cond_6
    new-instance v1, Lׅ/dw1;

    .line 208
    .line 209
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0}, Lׅ/so1;->В()I

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    sget-object v15, Lׅ/ro1;->x:Lׅ/ro1;

    .line 217
    .line 218
    invoke-static {v15, v2}, Lׅ/hw1;->B(Lׅ/f10;I)Z

    .line 219
    .line 220
    .line 221
    move-result v2

    .line 222
    if-eqz v2, :cond_7

    .line 223
    .line 224
    sget-object v2, Lׅ/vp0;->Н:[Ljava/lang/Integer;

    .line 225
    .line 226
    goto :goto_5

    .line 227
    :cond_7
    sget-object v2, Lׅ/vp0;->Р:[Ljava/lang/Integer;

    .line 228
    .line 229
    :goto_5
    array-length v3, v2

    .line 230
    const/4 v4, 0x0

    .line 231
    const/4 v5, 0x1

    .line 232
    :goto_6
    if-ge v4, v3, :cond_9

    .line 233
    .line 234
    aget-object v6, v2, v4

    .line 235
    .line 236
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 237
    .line 238
    .line 239
    move-result v6

    .line 240
    move v7, v4

    .line 241
    invoke-static {v6}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    if-eqz v5, :cond_8

    .line 246
    .line 247
    const/16 v17, 0x0

    .line 248
    .line 249
    goto :goto_7

    .line 250
    :cond_8
    invoke-virtual {v1, v14}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 251
    .line 252
    .line 253
    move/from16 v17, v5

    .line 254
    .line 255
    :goto_7
    invoke-static {v12, v6}, Lׅ/f11;->К(Landroid/content/Context;I)I

    .line 256
    .line 257
    .line 258
    move-result v5

    .line 259
    invoke-static {v1, v12, v5}, Lׅ/h0;->B(Lׅ/dw1;Landroid/content/Context;I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v1, v13}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 263
    .line 264
    .line 265
    new-instance v8, Lׅ/tm;

    .line 266
    .line 267
    const/4 v5, 0x7

    .line 268
    invoke-direct {v8, v5}, Lׅ/tm;-><init>(I)V

    .line 269
    .line 270
    .line 271
    move-object v5, v2

    .line 272
    iget-object v2, v0, Lׅ/so1;->D:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 273
    .line 274
    move-object/from16 v18, v5

    .line 275
    .line 276
    const v5, 0x7f08028f

    .line 277
    .line 278
    .line 279
    move/from16 v19, v3

    .line 280
    .line 281
    move v3, v6

    .line 282
    const/4 v6, 0x0

    .line 283
    move/from16 v20, v7

    .line 284
    .line 285
    const-string v7, "sample_rate"

    .line 286
    .line 287
    invoke-virtual/range {v0 .. v8}, Lׅ/dp1;->a0(Lׅ/dw1;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;ILjava/lang/String;IILjava/lang/String;Lkotlin/jvm/functions/Function2;)V

    .line 288
    .line 289
    .line 290
    add-int/lit8 v4, v20, 0x1

    .line 291
    .line 292
    move/from16 v5, v17

    .line 293
    .line 294
    move-object/from16 v2, v18

    .line 295
    .line 296
    move/from16 v3, v19

    .line 297
    .line 298
    goto :goto_6

    .line 299
    :cond_9
    invoke-virtual {v0, v1, v15}, Lׅ/dp1;->Y(Lׅ/dw1;Lׅ/f10;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v11, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v11}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 306
    .line 307
    .line 308
    :goto_8
    iget-boolean v1, v0, Lׅ/no1;->m:Z

    .line 309
    .line 310
    if-nez v1, :cond_a

    .line 311
    .line 312
    const-string v1, "global_dsd_remaster"

    .line 313
    .line 314
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 315
    .line 316
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    check-cast v1, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;

    .line 321
    .line 322
    invoke-virtual {v1, v10}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 323
    .line 324
    .line 325
    const-string v1, "dsd_remaster_opts"

    .line 326
    .line 327
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 328
    .line 329
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    check-cast v1, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 334
    .line 335
    iput-object v1, v0, Lׅ/so1;->G:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 336
    .line 337
    :cond_a
    iget-object v10, v0, Lׅ/so1;->G:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 338
    .line 339
    const/4 v11, 0x2

    .line 340
    if-nez v10, :cond_b

    .line 341
    .line 342
    goto :goto_b

    .line 343
    :cond_b
    new-instance v1, Lׅ/dw1;

    .line 344
    .line 345
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 346
    .line 347
    .line 348
    const/4 v2, 0x1

    .line 349
    const/4 v15, 0x0

    .line 350
    :goto_9
    if-ge v15, v11, :cond_d

    .line 351
    .line 352
    aget-object v3, v21, v15

    .line 353
    .line 354
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 355
    .line 356
    .line 357
    move-result v3

    .line 358
    invoke-static {v3}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v4

    .line 362
    if-eqz v2, :cond_c

    .line 363
    .line 364
    const/16 v17, 0x0

    .line 365
    .line 366
    goto :goto_a

    .line 367
    :cond_c
    invoke-virtual {v1, v14}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 368
    .line 369
    .line 370
    move/from16 v17, v2

    .line 371
    .line 372
    :goto_a
    invoke-static {v12, v3}, Lׅ/f11;->К(Landroid/content/Context;I)I

    .line 373
    .line 374
    .line 375
    move-result v2

    .line 376
    invoke-static {v1, v12, v2}, Lׅ/h0;->B(Lׅ/dw1;Landroid/content/Context;I)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v1, v13}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 380
    .line 381
    .line 382
    new-instance v8, Lׅ/tm;

    .line 383
    .line 384
    const/4 v2, 0x4

    .line 385
    invoke-direct {v8, v2}, Lׅ/tm;-><init>(I)V

    .line 386
    .line 387
    .line 388
    iget-object v2, v0, Lׅ/so1;->D:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 389
    .line 390
    const v5, 0x7f08022a

    .line 391
    .line 392
    .line 393
    const/4 v6, 0x0

    .line 394
    const-string v7, "dsd_remaster"

    .line 395
    .line 396
    invoke-virtual/range {v0 .. v8}, Lׅ/dp1;->a0(Lׅ/dw1;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;ILjava/lang/String;IILjava/lang/String;Lkotlin/jvm/functions/Function2;)V

    .line 397
    .line 398
    .line 399
    add-int/lit8 v15, v15, 0x1

    .line 400
    .line 401
    move/from16 v2, v17

    .line 402
    .line 403
    goto :goto_9

    .line 404
    :cond_d
    invoke-virtual {v10, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v10}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 408
    .line 409
    .line 410
    :goto_b
    iget-boolean v1, v0, Lׅ/no1;->m:Z

    .line 411
    .line 412
    if-nez v1, :cond_e

    .line 413
    .line 414
    const-string v1, "global_perfect_bit_perfect"

    .line 415
    .line 416
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 417
    .line 418
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    check-cast v1, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;

    .line 423
    .line 424
    new-instance v2, Lׅ/oo1;

    .line 425
    .line 426
    invoke-direct {v2, v0, v11}, Lׅ/oo1;-><init>(Lׅ/so1;I)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 430
    .line 431
    .line 432
    const-string v1, "perfect_bit_perfect_opts"

    .line 433
    .line 434
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 435
    .line 436
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    check-cast v1, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 441
    .line 442
    iput-object v1, v0, Lׅ/so1;->I:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 443
    .line 444
    :cond_e
    iget-object v10, v0, Lׅ/so1;->I:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 445
    .line 446
    if-nez v10, :cond_f

    .line 447
    .line 448
    goto :goto_e

    .line 449
    :cond_f
    new-instance v1, Lׅ/dw1;

    .line 450
    .line 451
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 452
    .line 453
    .line 454
    const/4 v9, 0x0

    .line 455
    const/4 v15, 0x1

    .line 456
    :goto_c
    if-ge v9, v11, :cond_11

    .line 457
    .line 458
    aget-object v2, v21, v9

    .line 459
    .line 460
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 461
    .line 462
    .line 463
    move-result v3

    .line 464
    invoke-static {v3}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v4

    .line 468
    if-eqz v15, :cond_10

    .line 469
    .line 470
    const/4 v15, 0x0

    .line 471
    goto :goto_d

    .line 472
    :cond_10
    invoke-virtual {v1, v14}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 473
    .line 474
    .line 475
    :goto_d
    invoke-static {v12, v3}, Lׅ/f11;->К(Landroid/content/Context;I)I

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    invoke-static {v1, v12, v2}, Lׅ/h0;->B(Lׅ/dw1;Landroid/content/Context;I)V

    .line 480
    .line 481
    .line 482
    invoke-virtual {v1, v13}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 483
    .line 484
    .line 485
    new-instance v8, Lׅ/tm;

    .line 486
    .line 487
    const/4 v2, 0x5

    .line 488
    invoke-direct {v8, v2}, Lׅ/tm;-><init>(I)V

    .line 489
    .line 490
    .line 491
    iget-object v2, v0, Lׅ/so1;->D:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 492
    .line 493
    const v5, 0x7f0804fe

    .line 494
    .line 495
    .line 496
    const/4 v6, 0x0

    .line 497
    const-string v7, "perfect_bit_perfect"

    .line 498
    .line 499
    invoke-virtual/range {v0 .. v8}, Lׅ/dp1;->a0(Lׅ/dw1;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;ILjava/lang/String;IILjava/lang/String;Lkotlin/jvm/functions/Function2;)V

    .line 500
    .line 501
    .line 502
    add-int/lit8 v9, v9, 0x1

    .line 503
    .line 504
    goto :goto_c

    .line 505
    :cond_11
    invoke-virtual {v10, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 506
    .line 507
    .line 508
    invoke-virtual {v10}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 509
    .line 510
    .line 511
    :goto_e
    const-string v1, "restore_defaults"

    .line 512
    .line 513
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 514
    .line 515
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 516
    .line 517
    .line 518
    move-result-object v1

    .line 519
    new-instance v2, Lׅ/si1;

    .line 520
    .line 521
    const/4 v3, 0x3

    .line 522
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 526
    .line 527
    .line 528
    return-void
.end method

.method public final А(Ljava/lang/String;)Lׅ/f10;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/so1;->z:Lׅ/qo1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lׅ/ro1;->valueOf(Ljava/lang/String;)Lׅ/ro1;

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
    iget-object v0, p0, Lׅ/so1;->z:Lׅ/qo1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget v0, Lׅ/ro1;->A:I

    .line 7
    .line 8
    return v0
.end method
