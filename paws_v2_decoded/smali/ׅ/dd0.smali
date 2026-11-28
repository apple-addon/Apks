.class public final Lׅ/dd0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/io/File;

.field public final B:Landroid/net/Uri;

.field public final А:Ljava/io/File;

.field public final В:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

.field public final х:[B


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/dd0;->В:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 5
    .line 6
    const-string v0, "content://com.maxmpz.audioplayer.huawei.migration"

    .line 7
    .line 8
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lׅ/dd0;->B:Landroid/net/Uri;

    .line 13
    .line 14
    new-instance v0, Ljava/io/File;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v1, "migration"

    .line 21
    .line 22
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lׅ/dd0;->А:Ljava/io/File;

    .line 26
    .line 27
    new-instance p1, Ljava/io/File;

    .line 28
    .line 29
    const-string v1, "staging"

    .line 30
    .line 31
    invoke-direct {p1, v0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lׅ/dd0;->A:Ljava/io/File;

    .line 35
    .line 36
    const/high16 p1, 0x40000

    .line 37
    .line 38
    new-array p1, p1, [B

    .line 39
    .line 40
    iput-object p1, p0, Lׅ/dd0;->х:[B

    .line 41
    .line 42
    return-void
.end method

.method public static А(Lׅ/ed0;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ed0;->B:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ed0;->A:Ljava/io/File;

    .line 4
    .line 5
    const-string v2, "databases"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/io/File;->isFile()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    iget-wide v2, p0, Lׅ/ed0;->А:J

    .line 24
    .line 25
    cmp-long p0, v0, v2

    .line 26
    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public static В(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "/"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-static {p0, v0}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method


# virtual methods
.method public final B()Lׅ/sc0;
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lׅ/dd0;->B:Landroid/net/Uri;

    .line 4
    .line 5
    const-string v2, "com.maxmpz.audioplayer.huawei"

    .line 6
    .line 7
    iget-object v3, v1, Lׅ/dd0;->В:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 8
    .line 9
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    const v5, 0x7f080319

    .line 14
    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    :try_start_0
    invoke-virtual {v4, v2, v6}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    .line 19
    .line 20
    .line 21
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v8

    .line 25
    invoke-virtual {v4, v8, v2}, Landroid/content/pm/PackageManager;->checkSignatures(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v8

    .line 29
    if-nez v8, :cond_2d

    .line 30
    .line 31
    const-string v8, "com.maxmpz.audioplayer.huawei.migration"

    .line 32
    .line 33
    invoke-virtual {v4, v8, v6}, Landroid/content/pm/PackageManager;->resolveContentProvider(Ljava/lang/String;I)Landroid/content/pm/ProviderInfo;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    iget-object v4, v4, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object v4, v7

    .line 43
    :goto_0
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2c

    .line 48
    .line 49
    :try_start_1
    invoke-virtual {v3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const-string v4, "inspect"

    .line 54
    .line 55
    invoke-virtual {v2, v0, v4, v7, v7}, Landroid/content/ContentResolver;->call(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 56
    .line 57
    .line 58
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 59
    if-eqz v2, :cond_2b

    .line 60
    .line 61
    const-string v5, "protocol"

    .line 62
    .line 63
    invoke-virtual {v2, v5, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    const/4 v8, 0x1

    .line 68
    if-ne v5, v8, :cond_2a

    .line 69
    .line 70
    const-string v5, "has_data"

    .line 71
    .line 72
    invoke-virtual {v2, v5, v6}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_29

    .line 77
    .line 78
    const-string v5, "db_user_version"

    .line 79
    .line 80
    const/4 v9, -0x1

    .line 81
    invoke-virtual {v2, v5, v9}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    sget v9, Lׅ/ir;->X:I

    .line 86
    .line 87
    const/16 v9, 0xfb

    .line 88
    .line 89
    if-gt v5, v9, :cond_28

    .line 90
    .line 91
    const-string v5, "inventory_serial"

    .line 92
    .line 93
    const-wide/16 v9, 0x0

    .line 94
    .line 95
    invoke-virtual {v2, v5, v9, v10}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 96
    .line 97
    .line 98
    move-result-wide v15

    .line 99
    const-string v5, "source_version_code"

    .line 100
    .line 101
    invoke-virtual {v2, v5, v9, v10}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 102
    .line 103
    .line 104
    const-string v5, "volumes"

    .line 105
    .line 106
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    if-nez v5, :cond_1

    .line 111
    .line 112
    new-array v5, v6, [Ljava/lang/String;

    .line 113
    .line 114
    :cond_1
    const-string v11, "legacy_dir"

    .line 115
    .line 116
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    new-instance v11, Ljava/util/HashMap;

    .line 121
    .line 122
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 123
    .line 124
    .line 125
    new-instance v12, Ljava/util/ArrayList;

    .line 126
    .line 127
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 128
    .line 129
    .line 130
    new-instance v13, Ljava/util/ArrayList;

    .line 131
    .line 132
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v3, v7}, Landroid/content/Context;->getExternalFilesDirs(Ljava/lang/String;)[Ljava/io/File;

    .line 136
    .line 137
    .line 138
    move-result-object v14

    .line 139
    move-wide/from16 v17, v9

    .line 140
    .line 141
    array-length v9, v5

    .line 142
    move-object/from16 v19, v7

    .line 143
    .line 144
    const/4 v10, 0x0

    .line 145
    :goto_1
    const-string v4, ".migration_staging"

    .line 146
    .line 147
    const-string v7, "files"

    .line 148
    .line 149
    if-ge v10, v9, :cond_b

    .line 150
    .line 151
    aget-object v8, v5, v10

    .line 152
    .line 153
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 154
    .line 155
    .line 156
    move-result v22

    .line 157
    if-nez v22, :cond_2

    .line 158
    .line 159
    move-object/from16 v23, v0

    .line 160
    .line 161
    move-object/from16 v24, v2

    .line 162
    .line 163
    goto/16 :goto_6

    .line 164
    .line 165
    :cond_2
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    move-object/from16 v23, v0

    .line 170
    .line 171
    new-instance v0, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    move-object/from16 v24, v2

    .line 174
    .line 175
    const-string v2, "/Android/data/"

    .line 176
    .line 177
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    const-string v2, "/Android/data/com.maxmpz.audioplayer.huawei"

    .line 188
    .line 189
    invoke-static {v8, v2, v0}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    array-length v2, v14

    .line 194
    const/4 v6, 0x0

    .line 195
    :goto_2
    if-ge v6, v2, :cond_6

    .line 196
    .line 197
    aget-object v25, v14, v6

    .line 198
    .line 199
    if-eqz v25, :cond_3

    .line 200
    .line 201
    invoke-virtual/range {v25 .. v25}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 202
    .line 203
    .line 204
    move-result-object v25

    .line 205
    if-nez v25, :cond_4

    .line 206
    .line 207
    :cond_3
    move/from16 v26, v2

    .line 208
    .line 209
    goto :goto_3

    .line 210
    :cond_4
    move/from16 v26, v2

    .line 211
    .line 212
    invoke-virtual/range {v25 .. v25}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-eqz v2, :cond_5

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_5
    :goto_3
    add-int/lit8 v6, v6, 0x1

    .line 224
    .line 225
    move/from16 v2, v26

    .line 226
    .line 227
    goto :goto_2

    .line 228
    :cond_6
    const/16 v25, 0x0

    .line 229
    .line 230
    :goto_4
    if-nez v25, :cond_8

    .line 231
    .line 232
    if-nez v10, :cond_8

    .line 233
    .line 234
    const/4 v2, 0x0

    .line 235
    invoke-static {v2, v14}, Lkotlin/collections/ArraysKt;->р(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    check-cast v0, Ljava/io/File;

    .line 240
    .line 241
    if-eqz v0, :cond_7

    .line 242
    .line 243
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    goto :goto_5

    .line 248
    :cond_7
    const/4 v0, 0x0

    .line 249
    goto :goto_5

    .line 250
    :cond_8
    move-object/from16 v0, v25

    .line 251
    .line 252
    :goto_5
    if-eqz v0, :cond_a

    .line 253
    .line 254
    if-nez v10, :cond_9

    .line 255
    .line 256
    move-object/from16 v19, v0

    .line 257
    .line 258
    :cond_9
    new-instance v2, Ljava/io/File;

    .line 259
    .line 260
    new-instance v6, Ljava/io/File;

    .line 261
    .line 262
    invoke-direct {v6, v0, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    invoke-direct {v2, v6, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    const-string v4, "ext"

    .line 269
    .line 270
    invoke-static {v10, v4}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    new-instance v6, Lׅ/cd0;

    .line 275
    .line 276
    invoke-direct {v6, v2, v10}, Lׅ/cd0;-><init>(Ljava/io/File;I)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v11, v4, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    new-instance v4, Lׅ/qc0;

    .line 283
    .line 284
    invoke-direct {v4, v2, v0}, Lׅ/qc0;-><init>(Ljava/io/File;Ljava/io/File;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    new-instance v2, Lkotlin/Pair;

    .line 291
    .line 292
    invoke-static {v8}, Lׅ/dd0;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v4

    .line 296
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    invoke-static {v0}, Lׅ/dd0;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-direct {v2, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    :goto_6
    add-int/lit8 v10, v10, 0x1

    .line 311
    .line 312
    move-object/from16 v0, v23

    .line 313
    .line 314
    move-object/from16 v2, v24

    .line 315
    .line 316
    const/4 v6, 0x0

    .line 317
    const/4 v7, 0x0

    .line 318
    const/4 v8, 0x1

    .line 319
    goto/16 :goto_1

    .line 320
    .line 321
    :cond_a
    new-instance v0, Lׅ/bd0;

    .line 322
    .line 323
    const/4 v2, 0x1

    .line 324
    new-array v2, v2, [Ljava/lang/Object;

    .line 325
    .line 326
    const/16 v22, 0x0

    .line 327
    .line 328
    aput-object v8, v2, v22

    .line 329
    .line 330
    const v4, 0x7f08031f

    .line 331
    .line 332
    .line 333
    invoke-virtual {v3, v4, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    const/4 v3, 0x0

    .line 338
    invoke-direct {v0, v2, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 339
    .line 340
    .line 341
    throw v0

    .line 342
    :cond_b
    move-object/from16 v23, v0

    .line 343
    .line 344
    move-object/from16 v24, v2

    .line 345
    .line 346
    if-eqz v24, :cond_11

    .line 347
    .line 348
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 349
    .line 350
    const/16 v2, 0x1d

    .line 351
    .line 352
    const-string v5, "legacy"

    .line 353
    .line 354
    if-ge v0, v2, :cond_d

    .line 355
    .line 356
    new-instance v2, Ljava/io/File;

    .line 357
    .line 358
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 359
    .line 360
    .line 361
    move-result-object v6

    .line 362
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v8

    .line 366
    const-string v9, "Android/data/_"

    .line 367
    .line 368
    invoke-static {v9, v8}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v8

    .line 372
    invoke-direct {v2, v6, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    const/16 v6, 0x17

    .line 376
    .line 377
    if-lt v0, v6, :cond_c

    .line 378
    .line 379
    const-string v0, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 380
    .line 381
    invoke-virtual {v3, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 382
    .line 383
    .line 384
    move-result v0

    .line 385
    if-eqz v0, :cond_c

    .line 386
    .line 387
    const/4 v0, 0x1

    .line 388
    goto :goto_7

    .line 389
    :cond_c
    const/4 v0, 0x0

    .line 390
    :goto_7
    new-instance v6, Ljava/io/File;

    .line 391
    .line 392
    invoke-direct {v6, v2, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    new-instance v4, Lׅ/cd0;

    .line 396
    .line 397
    const/4 v8, 0x0

    .line 398
    invoke-direct {v4, v6, v8}, Lׅ/cd0;-><init>(Ljava/io/File;I)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v11, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    new-instance v4, Lׅ/qc0;

    .line 405
    .line 406
    invoke-direct {v4, v6, v2}, Lׅ/qc0;-><init>(Ljava/io/File;Ljava/io/File;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    new-instance v4, Lkotlin/Pair;

    .line 413
    .line 414
    invoke-static/range {v24 .. v24}, Lׅ/dd0;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v5

    .line 418
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v2

    .line 422
    invoke-static {v2}, Lׅ/dd0;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v2

    .line 426
    invoke-direct {v4, v5, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    goto/16 :goto_a

    .line 433
    .line 434
    :cond_d
    const/4 v2, 0x0

    .line 435
    if-nez v19, :cond_f

    .line 436
    .line 437
    invoke-static {v2, v14}, Lkotlin/collections/ArraysKt;->р(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    check-cast v0, Ljava/io/File;

    .line 442
    .line 443
    if-eqz v0, :cond_e

    .line 444
    .line 445
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    move-object/from16 v19, v0

    .line 450
    .line 451
    goto :goto_8

    .line 452
    :cond_e
    const/16 v19, 0x0

    .line 453
    .line 454
    :goto_8
    if-eqz v19, :cond_10

    .line 455
    .line 456
    :cond_f
    move-object/from16 v0, v19

    .line 457
    .line 458
    goto :goto_9

    .line 459
    :cond_10
    new-instance v0, Lׅ/bd0;

    .line 460
    .line 461
    const/4 v4, 0x1

    .line 462
    new-array v4, v4, [Ljava/lang/Object;

    .line 463
    .line 464
    aput-object v24, v4, v2

    .line 465
    .line 466
    const v2, 0x7f08031f

    .line 467
    .line 468
    .line 469
    invoke-virtual {v3, v2, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v2

    .line 473
    const/4 v3, 0x0

    .line 474
    invoke-direct {v0, v2, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 475
    .line 476
    .line 477
    throw v0

    .line 478
    :goto_9
    new-instance v4, Ljava/io/File;

    .line 479
    .line 480
    invoke-direct {v4, v0, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    new-instance v6, Ljava/io/File;

    .line 484
    .line 485
    const-string v8, ".migration_staging_legacy"

    .line 486
    .line 487
    invoke-direct {v6, v4, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    new-instance v8, Lׅ/cd0;

    .line 491
    .line 492
    invoke-direct {v8, v6, v2}, Lׅ/cd0;-><init>(Ljava/io/File;I)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {v11, v5, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    new-instance v2, Lׅ/qc0;

    .line 499
    .line 500
    new-instance v5, Ljava/io/File;

    .line 501
    .line 502
    const-string v8, "milk_presets"

    .line 503
    .line 504
    invoke-direct {v5, v6, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    new-instance v9, Ljava/io/File;

    .line 508
    .line 509
    invoke-direct {v9, v0, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    invoke-direct {v2, v5, v9}, Lׅ/qc0;-><init>(Ljava/io/File;Ljava/io/File;)V

    .line 513
    .line 514
    .line 515
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    new-instance v2, Lׅ/qc0;

    .line 519
    .line 520
    invoke-direct {v2, v6, v4}, Lׅ/qc0;-><init>(Ljava/io/File;Ljava/io/File;)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    new-instance v2, Lkotlin/Pair;

    .line 527
    .line 528
    invoke-static/range {v24 .. v24}, Lׅ/dd0;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v5

    .line 532
    const-string v6, "milk_presets/"

    .line 533
    .line 534
    invoke-static {v5, v6}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v5

    .line 538
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 539
    .line 540
    .line 541
    move-result-object v0

    .line 542
    invoke-static {v0}, Lׅ/dd0;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v0

    .line 546
    invoke-static {v0, v6}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    invoke-direct {v2, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 554
    .line 555
    .line 556
    new-instance v0, Lkotlin/Pair;

    .line 557
    .line 558
    invoke-static/range {v24 .. v24}, Lׅ/dd0;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v2

    .line 562
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object v4

    .line 566
    invoke-static {v4}, Lׅ/dd0;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object v4

    .line 570
    invoke-direct {v0, v2, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    const/4 v0, 0x0

    .line 577
    :goto_a
    move/from16 v20, v0

    .line 578
    .line 579
    :goto_b
    const v0, 0x7f08031c

    .line 580
    .line 581
    .line 582
    goto :goto_c

    .line 583
    :cond_11
    const/16 v20, 0x0

    .line 584
    .line 585
    goto :goto_b

    .line 586
    :goto_c
    new-instance v2, Lׅ/cd0;

    .line 587
    .line 588
    new-instance v4, Ljava/io/File;

    .line 589
    .line 590
    iget-object v5, v1, Lׅ/dd0;->A:Ljava/io/File;

    .line 591
    .line 592
    const-string v6, "databases"

    .line 593
    .line 594
    invoke-direct {v4, v5, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 595
    .line 596
    .line 597
    const/4 v8, 0x0

    .line 598
    invoke-direct {v2, v4, v8}, Lׅ/cd0;-><init>(Ljava/io/File;I)V

    .line 599
    .line 600
    .line 601
    invoke-virtual {v11, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 602
    .line 603
    .line 604
    new-instance v2, Lׅ/cd0;

    .line 605
    .line 606
    new-instance v4, Ljava/io/File;

    .line 607
    .line 608
    invoke-direct {v4, v5, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 609
    .line 610
    .line 611
    invoke-direct {v2, v4, v8}, Lׅ/cd0;-><init>(Ljava/io/File;I)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v11, v7, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    new-instance v2, Lׅ/cd0;

    .line 618
    .line 619
    new-instance v4, Ljava/io/File;

    .line 620
    .line 621
    const-string v6, "no_backup"

    .line 622
    .line 623
    invoke-direct {v4, v5, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    invoke-direct {v2, v4, v8}, Lׅ/cd0;-><init>(Ljava/io/File;I)V

    .line 627
    .line 628
    .line 629
    invoke-virtual {v11, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 630
    .line 631
    .line 632
    new-instance v2, Lׅ/cd0;

    .line 633
    .line 634
    new-instance v4, Ljava/io/File;

    .line 635
    .line 636
    const-string v7, "shared_prefs"

    .line 637
    .line 638
    invoke-direct {v4, v5, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 639
    .line 640
    .line 641
    invoke-direct {v2, v4, v8}, Lׅ/cd0;-><init>(Ljava/io/File;I)V

    .line 642
    .line 643
    .line 644
    invoke-virtual {v11, v7, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    new-instance v2, Ljava/util/ArrayList;

    .line 648
    .line 649
    const/16 v4, 0x400

    .line 650
    .line 651
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 652
    .line 653
    .line 654
    invoke-virtual/range {v23 .. v23}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 655
    .line 656
    .line 657
    move-result-object v4

    .line 658
    const-string v5, "inventory"

    .line 659
    .line 660
    invoke-virtual {v4, v5}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 661
    .line 662
    .line 663
    move-result-object v4

    .line 664
    invoke-virtual {v4}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 665
    .line 666
    .line 667
    move-result-object v4

    .line 668
    invoke-virtual {v3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 669
    .line 670
    .line 671
    move-result-object v5

    .line 672
    const-string v7, "r"

    .line 673
    .line 674
    invoke-virtual {v5, v4, v7}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 675
    .line 676
    .line 677
    move-result-object v4

    .line 678
    if-eqz v4, :cond_27

    .line 679
    .line 680
    new-instance v5, Ljava/io/InputStreamReader;

    .line 681
    .line 682
    new-instance v7, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;

    .line 683
    .line 684
    invoke-direct {v7, v4}, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;-><init>(Landroid/os/ParcelFileDescriptor;)V

    .line 685
    .line 686
    .line 687
    sget-object v4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 688
    .line 689
    invoke-direct {v5, v7, v4}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 690
    .line 691
    .line 692
    new-instance v4, Ljava/io/BufferedReader;

    .line 693
    .line 694
    const/16 v7, 0x2000

    .line 695
    .line 696
    invoke-direct {v4, v5, v7}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V

    .line 697
    .line 698
    .line 699
    :goto_d
    :try_start_2
    invoke-virtual {v4}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 703
    if-nez v5, :cond_1d

    .line 704
    .line 705
    invoke-interface {v4}, Ljava/io/Closeable;->close()V

    .line 706
    .line 707
    .line 708
    const/4 v8, 0x0

    .line 709
    new-array v0, v8, [Lׅ/ed0;

    .line 710
    .line 711
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    move-object v2, v0

    .line 716
    check-cast v2, [Lׅ/ed0;

    .line 717
    .line 718
    array-length v0, v2

    .line 719
    move-wide/from16 v8, v17

    .line 720
    .line 721
    const/4 v4, 0x0

    .line 722
    move-object/from16 v18, v13

    .line 723
    .line 724
    move-wide v13, v8

    .line 725
    :goto_e
    if-ge v4, v0, :cond_12

    .line 726
    .line 727
    aget-object v5, v2, v4

    .line 728
    .line 729
    iget-wide v5, v5, Lׅ/ed0;->А:J

    .line 730
    .line 731
    add-long/2addr v13, v5

    .line 732
    add-int/lit8 v4, v4, 0x1

    .line 733
    .line 734
    goto :goto_e

    .line 735
    :cond_12
    new-instance v4, Landroid/util/SparseLongArray;

    .line 736
    .line 737
    invoke-direct {v4}, Landroid/util/SparseLongArray;-><init>()V

    .line 738
    .line 739
    .line 740
    new-instance v5, Landroid/util/SparseArray;

    .line 741
    .line 742
    invoke-direct {v5}, Landroid/util/SparseArray;-><init>()V

    .line 743
    .line 744
    .line 745
    array-length v0, v2

    .line 746
    const/4 v6, 0x0

    .line 747
    :goto_f
    if-ge v6, v0, :cond_16

    .line 748
    .line 749
    aget-object v10, v2, v6

    .line 750
    .line 751
    invoke-static {v10}, Lׅ/dd0;->А(Lׅ/ed0;)Z

    .line 752
    .line 753
    .line 754
    move-result v11

    .line 755
    move-wide/from16 v23, v8

    .line 756
    .line 757
    iget v8, v10, Lׅ/ed0;->х:I

    .line 758
    .line 759
    if-nez v11, :cond_14

    .line 760
    .line 761
    invoke-virtual {v4, v8}, Landroid/util/SparseLongArray;->get(I)J

    .line 762
    .line 763
    .line 764
    move-result-wide v25

    .line 765
    move v9, v0

    .line 766
    iget-wide v0, v10, Lׅ/ed0;->А:J

    .line 767
    .line 768
    add-long v0, v25, v0

    .line 769
    .line 770
    invoke-virtual {v4, v8, v0, v1}, Landroid/util/SparseLongArray;->put(IJ)V

    .line 771
    .line 772
    .line 773
    invoke-virtual {v5, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 774
    .line 775
    .line 776
    move-result-object v0

    .line 777
    if-nez v0, :cond_15

    .line 778
    .line 779
    iget-object v0, v10, Lׅ/ed0;->A:Ljava/io/File;

    .line 780
    .line 781
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 782
    .line 783
    .line 784
    move-result-object v0

    .line 785
    :goto_10
    if-eqz v0, :cond_13

    .line 786
    .line 787
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 788
    .line 789
    .line 790
    move-result v1

    .line 791
    if-nez v1, :cond_13

    .line 792
    .line 793
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 794
    .line 795
    .line 796
    move-result-object v0

    .line 797
    goto :goto_10

    .line 798
    :cond_13
    if-eqz v0, :cond_15

    .line 799
    .line 800
    invoke-virtual {v5, v8, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 801
    .line 802
    .line 803
    goto :goto_11

    .line 804
    :cond_14
    move v9, v0

    .line 805
    :cond_15
    :goto_11
    add-int/lit8 v6, v6, 0x1

    .line 806
    .line 807
    move-object/from16 v1, p0

    .line 808
    .line 809
    move v0, v9

    .line 810
    move-wide/from16 v8, v23

    .line 811
    .line 812
    goto :goto_f

    .line 813
    :cond_16
    move-wide/from16 v23, v8

    .line 814
    .line 815
    invoke-virtual {v4}, Landroid/util/SparseLongArray;->size()I

    .line 816
    .line 817
    .line 818
    move-result v1

    .line 819
    const/4 v6, 0x0

    .line 820
    :goto_12
    const-string v8, "HuaweiMigrationPuller"

    .line 821
    .line 822
    if-ge v6, v1, :cond_19

    .line 823
    .line 824
    invoke-virtual {v4, v6}, Landroid/util/SparseLongArray;->keyAt(I)I

    .line 825
    .line 826
    .line 827
    move-result v0

    .line 828
    invoke-virtual {v5, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 829
    .line 830
    .line 831
    move-result-object v0

    .line 832
    move-object v9, v0

    .line 833
    check-cast v9, Ljava/io/File;

    .line 834
    .line 835
    if-nez v9, :cond_17

    .line 836
    .line 837
    goto :goto_13

    .line 838
    :cond_17
    invoke-virtual {v4, v6}, Landroid/util/SparseLongArray;->valueAt(I)J

    .line 839
    .line 840
    .line 841
    move-result-wide v10

    .line 842
    :try_start_3
    new-instance v0, Landroid/os/StatFs;

    .line 843
    .line 844
    invoke-virtual {v9}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 845
    .line 846
    .line 847
    move-result-object v7

    .line 848
    invoke-direct {v0, v7}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 849
    .line 850
    .line 851
    invoke-virtual {v0}, Landroid/os/StatFs;->getAvailableBytes()J

    .line 852
    .line 853
    .line 854
    move-result-wide v7
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 855
    const-wide/32 v25, 0x4000000

    .line 856
    .line 857
    .line 858
    add-long v10, v10, v25

    .line 859
    .line 860
    cmp-long v0, v7, v10

    .line 861
    .line 862
    if-ltz v0, :cond_18

    .line 863
    .line 864
    goto :goto_13

    .line 865
    :cond_18
    sub-long/2addr v10, v7

    .line 866
    new-instance v0, Lׅ/bd0;

    .line 867
    .line 868
    invoke-virtual {v9}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v1

    .line 872
    invoke-static {v3, v10, v11}, Landroid/text/format/Formatter;->formatShortFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 873
    .line 874
    .line 875
    move-result-object v2

    .line 876
    const/4 v4, 0x2

    .line 877
    new-array v4, v4, [Ljava/lang/Object;

    .line 878
    .line 879
    const/16 v22, 0x0

    .line 880
    .line 881
    aput-object v1, v4, v22

    .line 882
    .line 883
    const/16 v21, 0x1

    .line 884
    .line 885
    aput-object v2, v4, v21

    .line 886
    .line 887
    const v1, 0x7f08031e

    .line 888
    .line 889
    .line 890
    invoke-virtual {v3, v1, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 891
    .line 892
    .line 893
    move-result-object v1

    .line 894
    const/4 v3, 0x0

    .line 895
    invoke-direct {v0, v1, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 896
    .line 897
    .line 898
    throw v0

    .line 899
    :catch_0
    move-exception v0

    .line 900
    new-instance v7, Ljava/lang/StringBuilder;

    .line 901
    .line 902
    const-string v10, "checkFreeSpace vol="

    .line 903
    .line 904
    invoke-direct {v7, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 905
    .line 906
    .line 907
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 908
    .line 909
    .line 910
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 911
    .line 912
    .line 913
    move-result-object v7

    .line 914
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 915
    .line 916
    .line 917
    :goto_13
    add-int/lit8 v6, v6, 0x1

    .line 918
    .line 919
    goto :goto_12

    .line 920
    :cond_19
    const-class v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 921
    .line 922
    invoke-static {v3, v0}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 923
    .line 924
    .line 925
    move-result-object v0

    .line 926
    move-object v1, v0

    .line 927
    check-cast v1, Lcom/maxmpz/app/base/BaseApplication;

    .line 928
    .line 929
    new-instance v11, Lׅ/sc0;

    .line 930
    .line 931
    :try_start_4
    const-string v0, "__DbAPI"

    .line 932
    .line 933
    invoke-virtual {v1, v0}, Lcom/maxmpz/app/base/BaseApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 934
    .line 935
    .line 936
    move-result-object v0

    .line 937
    const-string v3, "null cannot be cast to non-null type com.maxmpz.audioplayer.data.DbAPI"

    .line 938
    .line 939
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 940
    .line 941
    .line 942
    check-cast v0, Lׅ/hr;

    .line 943
    .line 944
    invoke-interface {v0}, Lׅ/hr;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 945
    .line 946
    .line 947
    move-result-object v0

    .line 948
    const-string v3, "folder_files"

    .line 949
    .line 950
    invoke-static {v0, v3}, Landroid/database/DatabaseUtils;->queryNumEntries(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;)J

    .line 951
    .line 952
    .line 953
    move-result-wide v3

    .line 954
    cmp-long v5, v3, v23

    .line 955
    .line 956
    if-gtz v5, :cond_1b

    .line 957
    .line 958
    const-string v3, "playlists"

    .line 959
    .line 960
    invoke-static {v0, v3}, Landroid/database/DatabaseUtils;->queryNumEntries(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;)J

    .line 961
    .line 962
    .line 963
    move-result-wide v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 964
    cmp-long v3, v0, v23

    .line 965
    .line 966
    if-lez v3, :cond_1a

    .line 967
    .line 968
    goto :goto_15

    .line 969
    :cond_1a
    move-object/from16 v17, v12

    .line 970
    .line 971
    const/16 v19, 0x0

    .line 972
    .line 973
    :goto_14
    move-object v12, v2

    .line 974
    goto :goto_18

    .line 975
    :catchall_0
    move-exception v0

    .line 976
    goto :goto_16

    .line 977
    :cond_1b
    :goto_15
    move-object/from16 v17, v12

    .line 978
    .line 979
    const/16 v19, 0x1

    .line 980
    .line 981
    goto :goto_14

    .line 982
    :goto_16
    const-string v3, ""

    .line 983
    .line 984
    invoke-static {v8, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 985
    .line 986
    .line 987
    invoke-virtual {v1}, Lcom/maxmpz/app/base/BaseApplication;->O()I

    .line 988
    .line 989
    .line 990
    move-result v0

    .line 991
    if-ltz v0, :cond_1c

    .line 992
    .line 993
    const/4 v6, 0x1

    .line 994
    goto :goto_17

    .line 995
    :cond_1c
    const/4 v6, 0x0

    .line 996
    :goto_17
    move/from16 v19, v6

    .line 997
    .line 998
    move-object/from16 v17, v12

    .line 999
    .line 1000
    goto :goto_14

    .line 1001
    :goto_18
    invoke-direct/range {v11 .. v20}, Lׅ/sc0;-><init>([Lׅ/ed0;JJLjava/util/ArrayList;Ljava/util/ArrayList;ZZ)V

    .line 1002
    .line 1003
    .line 1004
    return-object v11

    .line 1005
    :cond_1d
    move-object v1, v12

    .line 1006
    move-wide/from16 v23, v17

    .line 1007
    .line 1008
    move-object/from16 v18, v13

    .line 1009
    .line 1010
    :try_start_5
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 1011
    .line 1012
    .line 1013
    move-result v7

    .line 1014
    if-nez v7, :cond_1e

    .line 1015
    .line 1016
    move-object v12, v1

    .line 1017
    move-object/from16 v13, v18

    .line 1018
    .line 1019
    move-wide/from16 v17, v23

    .line 1020
    .line 1021
    :goto_19
    move-object/from16 v1, p0

    .line 1022
    .line 1023
    goto/16 :goto_d

    .line 1024
    .line 1025
    :cond_1e
    const/4 v7, 0x1

    .line 1026
    new-array v8, v7, [C

    .line 1027
    .line 1028
    const/16 v7, 0x9

    .line 1029
    .line 1030
    const/4 v9, 0x0

    .line 1031
    aput-char v7, v8, v9

    .line 1032
    .line 1033
    invoke-static {v5, v8}, Lkotlin/text/StringsKt;->g(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 1034
    .line 1035
    .line 1036
    move-result-object v5

    .line 1037
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1038
    .line 1039
    .line 1040
    move-result v7

    .line 1041
    const/4 v8, 0x5

    .line 1042
    if-lt v7, v8, :cond_26

    .line 1043
    .line 1044
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v7

    .line 1048
    check-cast v7, Ljava/lang/String;

    .line 1049
    .line 1050
    invoke-static {v7}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v7

    .line 1054
    const/4 v8, 0x1

    .line 1055
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v9

    .line 1059
    check-cast v9, Ljava/lang/String;

    .line 1060
    .line 1061
    const/4 v10, 0x2

    .line 1062
    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1063
    .line 1064
    .line 1065
    move-result-object v12

    .line 1066
    check-cast v12, Ljava/lang/String;

    .line 1067
    .line 1068
    const/4 v10, 0x3

    .line 1069
    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v5

    .line 1073
    check-cast v5, Ljava/lang/String;

    .line 1074
    .line 1075
    invoke-static {v5}, Lkotlin/text/StringsKt;->toLongOrNull(Ljava/lang/String;)Ljava/lang/Long;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v5

    .line 1079
    if-eqz v7, :cond_25

    .line 1080
    .line 1081
    if-eqz v5, :cond_25

    .line 1082
    .line 1083
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 1084
    .line 1085
    .line 1086
    move-result-wide v13

    .line 1087
    cmp-long v10, v13, v23

    .line 1088
    .line 1089
    if-ltz v10, :cond_25

    .line 1090
    .line 1091
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 1092
    .line 1093
    .line 1094
    move-result v10

    .line 1095
    if-eqz v10, :cond_25

    .line 1096
    .line 1097
    const/4 v10, 0x0

    .line 1098
    invoke-virtual {v12, v10}, Ljava/lang/String;->charAt(I)C

    .line 1099
    .line 1100
    .line 1101
    move-result v13

    .line 1102
    const/16 v14, 0x2f

    .line 1103
    .line 1104
    if-eq v13, v14, :cond_25

    .line 1105
    .line 1106
    const/4 v13, 0x6

    .line 1107
    invoke-static {v12, v10, v10, v13}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 1108
    .line 1109
    .line 1110
    move-result v13

    .line 1111
    if-gez v13, :cond_25

    .line 1112
    .line 1113
    const/4 v13, 0x0

    .line 1114
    :goto_1a
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 1115
    .line 1116
    .line 1117
    move-result v0

    .line 1118
    if-gt v13, v0, :cond_21

    .line 1119
    .line 1120
    const/4 v0, 0x4

    .line 1121
    invoke-static {v12, v14, v13, v0}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 1122
    .line 1123
    .line 1124
    move-result v0

    .line 1125
    if-gez v0, :cond_1f

    .line 1126
    .line 1127
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 1128
    .line 1129
    .line 1130
    move-result v0

    .line 1131
    :cond_1f
    sub-int v8, v0, v13

    .line 1132
    .line 1133
    if-eqz v8, :cond_25

    .line 1134
    .line 1135
    const/4 v10, 0x2

    .line 1136
    if-ne v8, v10, :cond_20

    .line 1137
    .line 1138
    invoke-virtual {v12, v13}, Ljava/lang/String;->charAt(I)C

    .line 1139
    .line 1140
    .line 1141
    move-result v8

    .line 1142
    const/16 v10, 0x2e

    .line 1143
    .line 1144
    if-ne v8, v10, :cond_20

    .line 1145
    .line 1146
    add-int/lit8 v13, v13, 0x1

    .line 1147
    .line 1148
    invoke-virtual {v12, v13}, Ljava/lang/String;->charAt(I)C

    .line 1149
    .line 1150
    .line 1151
    move-result v8

    .line 1152
    if-eq v8, v10, :cond_25

    .line 1153
    .line 1154
    :cond_20
    add-int/lit8 v13, v0, 0x1

    .line 1155
    .line 1156
    const/4 v8, 0x1

    .line 1157
    const/4 v10, 0x0

    .line 1158
    goto :goto_1a

    .line 1159
    :cond_21
    invoke-static {v9, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1160
    .line 1161
    .line 1162
    move-result v0

    .line 1163
    if-eqz v0, :cond_23

    .line 1164
    .line 1165
    const-string v0, "migration"

    .line 1166
    .line 1167
    invoke-virtual {v12, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1168
    .line 1169
    .line 1170
    move-result v0

    .line 1171
    if-nez v0, :cond_22

    .line 1172
    .line 1173
    const-string v0, "migration/"

    .line 1174
    .line 1175
    invoke-static {v12, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1176
    .line 1177
    .line 1178
    move-result v0

    .line 1179
    if-eqz v0, :cond_23

    .line 1180
    .line 1181
    :cond_22
    :goto_1b
    move-object v12, v1

    .line 1182
    move-object/from16 v13, v18

    .line 1183
    .line 1184
    move-wide/from16 v17, v23

    .line 1185
    .line 1186
    const v0, 0x7f08031c

    .line 1187
    .line 1188
    .line 1189
    goto/16 :goto_19

    .line 1190
    .line 1191
    :catchall_1
    move-exception v0

    .line 1192
    move-object v1, v0

    .line 1193
    goto :goto_1c

    .line 1194
    :cond_23
    invoke-virtual {v11, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v0

    .line 1198
    check-cast v0, Lׅ/cd0;

    .line 1199
    .line 1200
    if-eqz v0, :cond_24

    .line 1201
    .line 1202
    new-instance v25, Lׅ/ed0;

    .line 1203
    .line 1204
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 1205
    .line 1206
    .line 1207
    move-result v26

    .line 1208
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 1209
    .line 1210
    .line 1211
    move-result-wide v28

    .line 1212
    new-instance v5, Ljava/io/File;

    .line 1213
    .line 1214
    iget-object v7, v0, Lׅ/cd0;->В:Ljava/io/File;

    .line 1215
    .line 1216
    invoke-direct {v5, v7, v12}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1217
    .line 1218
    .line 1219
    iget v0, v0, Lׅ/cd0;->B:I

    .line 1220
    .line 1221
    move/from16 v31, v0

    .line 1222
    .line 1223
    move-object/from16 v30, v5

    .line 1224
    .line 1225
    move-object/from16 v27, v9

    .line 1226
    .line 1227
    invoke-direct/range {v25 .. v31}, Lׅ/ed0;-><init>(ILjava/lang/String;JLjava/io/File;I)V

    .line 1228
    .line 1229
    .line 1230
    move-object/from16 v0, v25

    .line 1231
    .line 1232
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1233
    .line 1234
    .line 1235
    goto :goto_1b

    .line 1236
    :cond_24
    new-instance v0, Lׅ/bd0;

    .line 1237
    .line 1238
    const v1, 0x7f08031c

    .line 1239
    .line 1240
    .line 1241
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1242
    .line 1243
    .line 1244
    move-result-object v1

    .line 1245
    const/4 v3, 0x0

    .line 1246
    invoke-direct {v0, v1, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1247
    .line 1248
    .line 1249
    throw v0

    .line 1250
    :cond_25
    new-instance v0, Lׅ/bd0;

    .line 1251
    .line 1252
    const v1, 0x7f08031c

    .line 1253
    .line 1254
    .line 1255
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1256
    .line 1257
    .line 1258
    move-result-object v1

    .line 1259
    const/4 v3, 0x0

    .line 1260
    invoke-direct {v0, v1, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1261
    .line 1262
    .line 1263
    throw v0

    .line 1264
    :cond_26
    new-instance v0, Lׅ/bd0;

    .line 1265
    .line 1266
    const v1, 0x7f08031c

    .line 1267
    .line 1268
    .line 1269
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v1

    .line 1273
    const/4 v3, 0x0

    .line 1274
    invoke-direct {v0, v1, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1275
    .line 1276
    .line 1277
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 1278
    :goto_1c
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 1279
    :catchall_2
    move-exception v0

    .line 1280
    invoke-static {v4, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1281
    .line 1282
    .line 1283
    throw v0

    .line 1284
    :cond_27
    new-instance v0, Lׅ/bd0;

    .line 1285
    .line 1286
    const v1, 0x7f08031c

    .line 1287
    .line 1288
    .line 1289
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1290
    .line 1291
    .line 1292
    move-result-object v1

    .line 1293
    const/4 v2, 0x0

    .line 1294
    invoke-direct {v0, v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1295
    .line 1296
    .line 1297
    throw v0

    .line 1298
    :cond_28
    move-object v2, v7

    .line 1299
    new-instance v0, Lׅ/bd0;

    .line 1300
    .line 1301
    const v1, 0x7f080318

    .line 1302
    .line 1303
    .line 1304
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1305
    .line 1306
    .line 1307
    move-result-object v1

    .line 1308
    invoke-direct {v0, v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1309
    .line 1310
    .line 1311
    throw v0

    .line 1312
    :cond_29
    move-object v2, v7

    .line 1313
    new-instance v0, Lׅ/bd0;

    .line 1314
    .line 1315
    const v1, 0x7f08031a

    .line 1316
    .line 1317
    .line 1318
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v1

    .line 1322
    invoke-direct {v0, v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1323
    .line 1324
    .line 1325
    throw v0

    .line 1326
    :cond_2a
    move-object v2, v7

    .line 1327
    new-instance v0, Lׅ/bd0;

    .line 1328
    .line 1329
    const v1, 0x7f08031c

    .line 1330
    .line 1331
    .line 1332
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1333
    .line 1334
    .line 1335
    move-result-object v1

    .line 1336
    invoke-direct {v0, v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1337
    .line 1338
    .line 1339
    throw v0

    .line 1340
    :cond_2b
    move-object v2, v7

    .line 1341
    const v1, 0x7f08031c

    .line 1342
    .line 1343
    .line 1344
    new-instance v0, Lׅ/bd0;

    .line 1345
    .line 1346
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v1

    .line 1350
    invoke-direct {v0, v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1351
    .line 1352
    .line 1353
    throw v0

    .line 1354
    :catchall_3
    move-exception v0

    .line 1355
    new-instance v1, Lׅ/bd0;

    .line 1356
    .line 1357
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v2

    .line 1361
    invoke-direct {v1, v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1362
    .line 1363
    .line 1364
    throw v1

    .line 1365
    :cond_2c
    new-instance v0, Lׅ/bd0;

    .line 1366
    .line 1367
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1368
    .line 1369
    .line 1370
    move-result-object v1

    .line 1371
    const/4 v2, 0x0

    .line 1372
    invoke-direct {v0, v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1373
    .line 1374
    .line 1375
    throw v0

    .line 1376
    :cond_2d
    move-object v2, v7

    .line 1377
    new-instance v0, Lׅ/bd0;

    .line 1378
    .line 1379
    const v1, 0x7f08031d

    .line 1380
    .line 1381
    .line 1382
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1383
    .line 1384
    .line 1385
    move-result-object v1

    .line 1386
    invoke-direct {v0, v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1387
    .line 1388
    .line 1389
    throw v0

    .line 1390
    :catch_1
    move-object v2, v7

    .line 1391
    new-instance v0, Lׅ/bd0;

    .line 1392
    .line 1393
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1394
    .line 1395
    .line 1396
    move-result-object v1

    .line 1397
    invoke-direct {v0, v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1398
    .line 1399
    .line 1400
    throw v0
.end method
