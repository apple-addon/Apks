.class public final Landroidx/profileinstaller/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/profileinstaller/c$c;
    }
.end annotation


# static fields
.field public static final a:Landroidx/profileinstaller/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroidx/profileinstaller/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/profileinstaller/c;->a:Landroidx/profileinstaller/c$a;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Landroid/content/pm/PackageInfo;Ljava/io/File;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    const-string v1, "profileinstaller_profileWrittenFor_lastUpdateTime.dat"

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    new-instance p1, Ljava/io/DataOutputStream;

    .line 9
    .line 10
    new-instance v1, Ljava/io/FileOutputStream;

    .line 11
    .line 12
    invoke-direct {v1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p1, v1}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    :try_start_1
    iget-wide v0, p0, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 19
    .line 20
    invoke-virtual {p1, v0, v1}, Ljava/io/DataOutputStream;->writeLong(J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    .line 23
    :try_start_2
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    :try_start_3
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_1
    move-exception p1

    .line 33
    :try_start_4
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    throw p0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 37
    :catch_0
    return-void
.end method

.method public static b(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/profileinstaller/c$c;Z)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v5, p2

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    new-instance v0, Ljava/io/File;

    .line 22
    .line 23
    iget-object v3, v3, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 24
    .line 25
    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v8, 0x7

    .line 37
    const/4 v9, 0x0

    .line 38
    :try_start_0
    invoke-virtual {v0, v2, v9}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 39
    .line 40
    .line 41
    move-result-object v10
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_12

    .line 42
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 43
    .line 44
    .line 45
    move-result-object v11

    .line 46
    const/4 v12, 0x0

    .line 47
    if-nez p3, :cond_4

    .line 48
    .line 49
    new-instance v0, Ljava/io/File;

    .line 50
    .line 51
    const-string v3, "profileinstaller_profileWrittenFor_lastUpdateTime.dat"

    .line 52
    .line 53
    invoke-direct {v0, v11, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-nez v3, :cond_0

    .line 61
    .line 62
    :catch_0
    move v0, v9

    .line 63
    goto :goto_2

    .line 64
    :cond_0
    :try_start_1
    new-instance v3, Ljava/io/DataInputStream;

    .line 65
    .line 66
    new-instance v7, Ljava/io/FileInputStream;

    .line 67
    .line 68
    invoke-direct {v7, v0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 69
    .line 70
    .line 71
    invoke-direct {v3, v7}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 72
    .line 73
    .line 74
    :try_start_2
    invoke-virtual {v3}, Ljava/io/DataInputStream;->readLong()J

    .line 75
    .line 76
    .line 77
    move-result-wide v14
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 78
    :try_start_3
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 79
    .line 80
    .line 81
    move-wide/from16 v16, v14

    .line 82
    .line 83
    iget-wide v13, v10, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 84
    .line 85
    cmp-long v0, v16, v13

    .line 86
    .line 87
    if-nez v0, :cond_1

    .line 88
    .line 89
    const/4 v0, 0x1

    .line 90
    goto :goto_0

    .line 91
    :cond_1
    move v0, v9

    .line 92
    :goto_0
    if-eqz v0, :cond_2

    .line 93
    .line 94
    const/4 v3, 0x2

    .line 95
    invoke-interface {v5, v3, v12}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    move-object v7, v0

    .line 101
    :try_start_4
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :catchall_1
    move-exception v0

    .line 106
    :try_start_5
    invoke-virtual {v7, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    :goto_1
    throw v7
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0

    .line 110
    :cond_2
    :goto_2
    if-nez v0, :cond_3

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_3
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    invoke-static {v1, v9}, Landroidx/profileinstaller/d;->c(Landroid/content/Context;Z)V

    .line 117
    .line 118
    .line 119
    goto/16 :goto_36

    .line 120
    .line 121
    :cond_4
    :goto_3
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    new-instance v7, Ljava/io/File;

    .line 125
    .line 126
    new-instance v0, Ljava/io/File;

    .line 127
    .line 128
    const-string v3, "/data/misc/profiles/cur/0"

    .line 129
    .line 130
    invoke-direct {v0, v3, v2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    const-string v2, "primary.prof"

    .line 134
    .line 135
    invoke-direct {v7, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    new-instance v2, Landroidx/profileinstaller/b;

    .line 139
    .line 140
    const-string v0, "dexopt/baseline.prof"

    .line 141
    .line 142
    move-object v3, v4

    .line 143
    move-object/from16 v4, p1

    .line 144
    .line 145
    invoke-direct/range {v2 .. v7}, Landroidx/profileinstaller/b;-><init>(Landroid/content/res/AssetManager;Ljava/util/concurrent/Executor;Landroidx/profileinstaller/c$c;Ljava/lang/String;Ljava/io/File;)V

    .line 146
    .line 147
    .line 148
    iget-object v4, v2, Landroidx/profileinstaller/b;->c:[B

    .line 149
    .line 150
    if-nez v4, :cond_5

    .line 151
    .line 152
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 153
    .line 154
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    const/4 v3, 0x3

    .line 159
    invoke-virtual {v2, v3, v0}, Landroidx/profileinstaller/b;->b(ILjava/io/Serializable;)V

    .line 160
    .line 161
    .line 162
    :goto_4
    const/4 v7, 0x1

    .line 163
    goto/16 :goto_33

    .line 164
    .line 165
    :cond_5
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    const/4 v13, 0x4

    .line 170
    if-eqz v6, :cond_7

    .line 171
    .line 172
    invoke-virtual {v7}, Ljava/io/File;->canWrite()Z

    .line 173
    .line 174
    .line 175
    move-result v6

    .line 176
    if-nez v6, :cond_6

    .line 177
    .line 178
    invoke-virtual {v2, v13, v12}, Landroidx/profileinstaller/b;->b(ILjava/io/Serializable;)V

    .line 179
    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_6
    const/4 v6, 0x1

    .line 183
    goto :goto_5

    .line 184
    :cond_7
    :try_start_6
    invoke-virtual {v7}, Ljava/io/File;->createNewFile()Z

    .line 185
    .line 186
    .line 187
    move-result v6

    .line 188
    if-nez v6, :cond_6

    .line 189
    .line 190
    invoke-virtual {v2, v13, v12}, Landroidx/profileinstaller/b;->b(ILjava/io/Serializable;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1

    .line 191
    .line 192
    .line 193
    goto :goto_4

    .line 194
    :catch_1
    const/4 v7, 0x1

    .line 195
    goto/16 :goto_32

    .line 196
    .line 197
    :goto_5
    iput-boolean v6, v2, Landroidx/profileinstaller/b;->f:Z

    .line 198
    .line 199
    sget-object v6, Lb5/f;->a:[B

    .line 200
    .line 201
    const/4 v7, 0x6

    .line 202
    :try_start_7
    invoke-virtual {v2, v3, v0}, Landroidx/profileinstaller/b;->a(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/io/FileInputStream;

    .line 203
    .line 204
    .line 205
    move-result-object v0
    :try_end_7
    .catch Ljava/io/FileNotFoundException; {:try_start_7 .. :try_end_7} :catch_3
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2

    .line 206
    move-object v14, v0

    .line 207
    goto :goto_7

    .line 208
    :catch_2
    move-exception v0

    .line 209
    invoke-interface {v5, v8, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 210
    .line 211
    .line 212
    goto :goto_6

    .line 213
    :catch_3
    move-exception v0

    .line 214
    invoke-interface {v5, v7, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 215
    .line 216
    .line 217
    :goto_6
    move-object v14, v12

    .line 218
    :goto_7
    const-string v15, "Invalid magic"

    .line 219
    .line 220
    const/16 v7, 0x8

    .line 221
    .line 222
    if-eqz v14, :cond_9

    .line 223
    .line 224
    :try_start_8
    invoke-static {v13, v14}, Lb5/c;->b(ILjava/io/InputStream;)[B

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-static {v6, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_8

    .line 233
    .line 234
    invoke-static {v13, v14}, Lb5/c;->b(ILjava/io/InputStream;)[B

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    iget-object v9, v2, Landroidx/profileinstaller/b;->e:Ljava/lang/String;

    .line 239
    .line 240
    invoke-static {v14, v0, v9}, Lb5/f;->g(Ljava/io/FileInputStream;[BLjava/lang/String;)[Lb5/b;

    .line 241
    .line 242
    .line 243
    move-result-object v9
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_6
    .catch Ljava/lang/IllegalStateException; {:try_start_8 .. :try_end_8} :catch_5
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 244
    :try_start_9
    invoke-virtual {v14}, Ljava/io/InputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_4

    .line 245
    .line 246
    .line 247
    goto :goto_c

    .line 248
    :catch_4
    move-exception v0

    .line 249
    invoke-interface {v5, v8, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 250
    .line 251
    .line 252
    goto :goto_c

    .line 253
    :goto_8
    move-object v1, v0

    .line 254
    goto :goto_d

    .line 255
    :catchall_2
    move-exception v0

    .line 256
    goto :goto_8

    .line 257
    :catch_5
    move-exception v0

    .line 258
    goto :goto_9

    .line 259
    :catch_6
    move-exception v0

    .line 260
    goto :goto_a

    .line 261
    :cond_8
    :try_start_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 262
    .line 263
    invoke-direct {v0, v15}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    throw v0
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_6
    .catch Ljava/lang/IllegalStateException; {:try_start_a .. :try_end_a} :catch_5
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 267
    :goto_9
    :try_start_b
    invoke-interface {v5, v7, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 268
    .line 269
    .line 270
    :try_start_c
    invoke-virtual {v14}, Ljava/io/InputStream;->close()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_7

    .line 271
    .line 272
    .line 273
    goto :goto_b

    .line 274
    :catch_7
    move-exception v0

    .line 275
    invoke-interface {v5, v8, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 276
    .line 277
    .line 278
    goto :goto_b

    .line 279
    :goto_a
    :try_start_d
    invoke-interface {v5, v8, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 280
    .line 281
    .line 282
    :try_start_e
    invoke-virtual {v14}, Ljava/io/InputStream;->close()V
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_7

    .line 283
    .line 284
    .line 285
    :goto_b
    move-object v9, v12

    .line 286
    :goto_c
    iput-object v9, v2, Landroidx/profileinstaller/b;->g:[Lb5/b;

    .line 287
    .line 288
    goto :goto_f

    .line 289
    :goto_d
    :try_start_f
    invoke-virtual {v14}, Ljava/io/InputStream;->close()V
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_8

    .line 290
    .line 291
    .line 292
    goto :goto_e

    .line 293
    :catch_8
    move-exception v0

    .line 294
    invoke-interface {v5, v8, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 295
    .line 296
    .line 297
    :goto_e
    throw v1

    .line 298
    :cond_9
    :goto_f
    iget-object v0, v2, Landroidx/profileinstaller/b;->g:[Lb5/b;

    .line 299
    .line 300
    if-eqz v0, :cond_d

    .line 301
    .line 302
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 303
    .line 304
    const/16 v14, 0x1f

    .line 305
    .line 306
    if-lt v9, v14, :cond_d

    .line 307
    .line 308
    :try_start_10
    const-string v9, "dexopt/baseline.profm"

    .line 309
    .line 310
    invoke-virtual {v2, v3, v9}, Landroidx/profileinstaller/b;->a(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/io/FileInputStream;

    .line 311
    .line 312
    .line 313
    move-result-object v3
    :try_end_10
    .catch Ljava/io/FileNotFoundException; {:try_start_10 .. :try_end_10} :catch_b
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_a
    .catch Ljava/lang/IllegalStateException; {:try_start_10 .. :try_end_10} :catch_9

    .line 314
    if-eqz v3, :cond_b

    .line 315
    .line 316
    :try_start_11
    sget-object v9, Lb5/f;->b:[B

    .line 317
    .line 318
    invoke-static {v13, v3}, Lb5/c;->b(ILjava/io/InputStream;)[B

    .line 319
    .line 320
    .line 321
    move-result-object v14

    .line 322
    invoke-static {v9, v14}, Ljava/util/Arrays;->equals([B[B)Z

    .line 323
    .line 324
    .line 325
    move-result v9

    .line 326
    if-eqz v9, :cond_a

    .line 327
    .line 328
    invoke-static {v13, v3}, Lb5/c;->b(ILjava/io/InputStream;)[B

    .line 329
    .line 330
    .line 331
    move-result-object v9

    .line 332
    invoke-static {v3, v9, v4, v0}, Lb5/f;->d(Ljava/io/FileInputStream;[B[B[Lb5/b;)[Lb5/b;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    iput-object v0, v2, Landroidx/profileinstaller/b;->g:[Lb5/b;
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_3

    .line 337
    .line 338
    :try_start_12
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_12
    .catch Ljava/io/FileNotFoundException; {:try_start_12 .. :try_end_12} :catch_b
    .catch Ljava/io/IOException; {:try_start_12 .. :try_end_12} :catch_a
    .catch Ljava/lang/IllegalStateException; {:try_start_12 .. :try_end_12} :catch_9

    .line 339
    .line 340
    .line 341
    move-object v0, v2

    .line 342
    goto :goto_16

    .line 343
    :catch_9
    move-exception v0

    .line 344
    goto :goto_12

    .line 345
    :catch_a
    move-exception v0

    .line 346
    goto :goto_13

    .line 347
    :catch_b
    move-exception v0

    .line 348
    goto :goto_14

    .line 349
    :catchall_3
    move-exception v0

    .line 350
    move-object v4, v0

    .line 351
    goto :goto_10

    .line 352
    :cond_a
    :try_start_13
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 353
    .line 354
    invoke-direct {v0, v15}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    throw v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_3

    .line 358
    :goto_10
    :try_start_14
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_4

    .line 359
    .line 360
    .line 361
    goto :goto_11

    .line 362
    :catchall_4
    move-exception v0

    .line 363
    :try_start_15
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 364
    .line 365
    .line 366
    :goto_11
    throw v4

    .line 367
    :cond_b
    if-eqz v3, :cond_c

    .line 368
    .line 369
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_15
    .catch Ljava/io/FileNotFoundException; {:try_start_15 .. :try_end_15} :catch_b
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_15} :catch_a
    .catch Ljava/lang/IllegalStateException; {:try_start_15 .. :try_end_15} :catch_9

    .line 370
    .line 371
    .line 372
    goto :goto_15

    .line 373
    :goto_12
    iput-object v12, v2, Landroidx/profileinstaller/b;->g:[Lb5/b;

    .line 374
    .line 375
    invoke-interface {v5, v7, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 376
    .line 377
    .line 378
    goto :goto_15

    .line 379
    :goto_13
    invoke-interface {v5, v8, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 380
    .line 381
    .line 382
    goto :goto_15

    .line 383
    :goto_14
    const/16 v3, 0x9

    .line 384
    .line 385
    invoke-interface {v5, v3, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 386
    .line 387
    .line 388
    :cond_c
    :goto_15
    move-object v0, v12

    .line 389
    :goto_16
    if-eqz v0, :cond_d

    .line 390
    .line 391
    move-object v2, v0

    .line 392
    :cond_d
    iget-object v3, v2, Landroidx/profileinstaller/b;->b:Landroidx/profileinstaller/c$c;

    .line 393
    .line 394
    iget-object v0, v2, Landroidx/profileinstaller/b;->g:[Lb5/b;

    .line 395
    .line 396
    const-string v4, "This device doesn\'t support aot. Did you call deviceSupportsAotProfile()?"

    .line 397
    .line 398
    if-eqz v0, :cond_11

    .line 399
    .line 400
    iget-object v5, v2, Landroidx/profileinstaller/b;->c:[B

    .line 401
    .line 402
    if-nez v5, :cond_e

    .line 403
    .line 404
    goto :goto_1c

    .line 405
    :cond_e
    iget-boolean v9, v2, Landroidx/profileinstaller/b;->f:Z

    .line 406
    .line 407
    if-eqz v9, :cond_10

    .line 408
    .line 409
    :try_start_16
    new-instance v9, Ljava/io/ByteArrayOutputStream;

    .line 410
    .line 411
    invoke-direct {v9}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_16
    .catch Ljava/io/IOException; {:try_start_16 .. :try_end_16} :catch_d
    .catch Ljava/lang/IllegalStateException; {:try_start_16 .. :try_end_16} :catch_c

    .line 412
    .line 413
    .line 414
    :try_start_17
    invoke-virtual {v9, v6}, Ljava/io/OutputStream;->write([B)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v9, v5}, Ljava/io/OutputStream;->write([B)V

    .line 418
    .line 419
    .line 420
    invoke-static {v9, v5, v0}, Lb5/f;->i(Ljava/io/ByteArrayOutputStream;[B[Lb5/b;)Z

    .line 421
    .line 422
    .line 423
    move-result v0

    .line 424
    if-nez v0, :cond_f

    .line 425
    .line 426
    const/4 v0, 0x5

    .line 427
    invoke-interface {v3, v0, v12}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 428
    .line 429
    .line 430
    iput-object v12, v2, Landroidx/profileinstaller/b;->g:[Lb5/b;
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_5

    .line 431
    .line 432
    :try_start_18
    invoke-virtual {v9}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_18
    .catch Ljava/io/IOException; {:try_start_18 .. :try_end_18} :catch_d
    .catch Ljava/lang/IllegalStateException; {:try_start_18 .. :try_end_18} :catch_c

    .line 433
    .line 434
    .line 435
    goto :goto_1c

    .line 436
    :catch_c
    move-exception v0

    .line 437
    goto :goto_19

    .line 438
    :catch_d
    move-exception v0

    .line 439
    goto :goto_1a

    .line 440
    :catchall_5
    move-exception v0

    .line 441
    move-object v5, v0

    .line 442
    goto :goto_17

    .line 443
    :cond_f
    :try_start_19
    invoke-virtual {v9}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    iput-object v0, v2, Landroidx/profileinstaller/b;->h:[B
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_5

    .line 448
    .line 449
    :try_start_1a
    invoke-virtual {v9}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_1a
    .catch Ljava/io/IOException; {:try_start_1a .. :try_end_1a} :catch_d
    .catch Ljava/lang/IllegalStateException; {:try_start_1a .. :try_end_1a} :catch_c

    .line 450
    .line 451
    .line 452
    goto :goto_1b

    .line 453
    :goto_17
    :try_start_1b
    invoke-virtual {v9}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_6

    .line 454
    .line 455
    .line 456
    goto :goto_18

    .line 457
    :catchall_6
    move-exception v0

    .line 458
    :try_start_1c
    invoke-virtual {v5, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 459
    .line 460
    .line 461
    :goto_18
    throw v5
    :try_end_1c
    .catch Ljava/io/IOException; {:try_start_1c .. :try_end_1c} :catch_d
    .catch Ljava/lang/IllegalStateException; {:try_start_1c .. :try_end_1c} :catch_c

    .line 462
    :goto_19
    invoke-interface {v3, v7, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 463
    .line 464
    .line 465
    goto :goto_1b

    .line 466
    :goto_1a
    invoke-interface {v3, v8, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 467
    .line 468
    .line 469
    :goto_1b
    iput-object v12, v2, Landroidx/profileinstaller/b;->g:[Lb5/b;

    .line 470
    .line 471
    goto :goto_1c

    .line 472
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 473
    .line 474
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 475
    .line 476
    .line 477
    throw v0

    .line 478
    :cond_11
    :goto_1c
    iget-object v0, v2, Landroidx/profileinstaller/b;->h:[B

    .line 479
    .line 480
    if-nez v0, :cond_12

    .line 481
    .line 482
    const/4 v6, 0x0

    .line 483
    const/4 v7, 0x1

    .line 484
    goto/16 :goto_30

    .line 485
    .line 486
    :cond_12
    iget-boolean v3, v2, Landroidx/profileinstaller/b;->f:Z

    .line 487
    .line 488
    if-eqz v3, :cond_18

    .line 489
    .line 490
    :try_start_1d
    new-instance v3, Ljava/io/ByteArrayInputStream;

    .line 491
    .line 492
    invoke-direct {v3, v0}, Ljava/io/ByteArrayInputStream;-><init>([B)V
    :try_end_1d
    .catch Ljava/io/FileNotFoundException; {:try_start_1d .. :try_end_1d} :catch_11
    .catch Ljava/io/IOException; {:try_start_1d .. :try_end_1d} :catch_10
    .catchall {:try_start_1d .. :try_end_1d} :catchall_7

    .line 493
    .line 494
    .line 495
    :try_start_1e
    new-instance v4, Ljava/io/FileOutputStream;

    .line 496
    .line 497
    iget-object v0, v2, Landroidx/profileinstaller/b;->d:Ljava/io/File;

    .line 498
    .line 499
    invoke-direct {v4, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_12

    .line 500
    .line 501
    .line 502
    :try_start_1f
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 503
    .line 504
    .line 505
    move-result-object v5
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_10

    .line 506
    :try_start_20
    invoke-virtual {v5}, Ljava/nio/channels/FileChannel;->tryLock()Ljava/nio/channels/FileLock;

    .line 507
    .line 508
    .line 509
    move-result-object v6
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_e

    .line 510
    if-eqz v6, :cond_14

    .line 511
    .line 512
    :try_start_21
    invoke-virtual {v6}, Ljava/nio/channels/FileLock;->isValid()Z

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    if-eqz v0, :cond_14

    .line 517
    .line 518
    const/16 v0, 0x200

    .line 519
    .line 520
    new-array v0, v0, [B

    .line 521
    .line 522
    :goto_1d
    invoke-virtual {v3, v0}, Ljava/io/InputStream;->read([B)I

    .line 523
    .line 524
    .line 525
    move-result v7

    .line 526
    if-lez v7, :cond_13

    .line 527
    .line 528
    const/4 v9, 0x0

    .line 529
    invoke-virtual {v4, v0, v9, v7}, Ljava/io/OutputStream;->write([BII)V
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_c

    .line 530
    .line 531
    .line 532
    goto :goto_1d

    .line 533
    :cond_13
    const/4 v7, 0x1

    .line 534
    :try_start_22
    invoke-virtual {v2, v7, v12}, Landroidx/profileinstaller/b;->b(ILjava/io/Serializable;)V
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_b

    .line 535
    .line 536
    .line 537
    :try_start_23
    invoke-virtual {v6}, Ljava/nio/channels/FileLock;->close()V
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_a

    .line 538
    .line 539
    .line 540
    :try_start_24
    invoke-virtual {v5}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_9

    .line 541
    .line 542
    .line 543
    :try_start_25
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->close()V
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_8

    .line 544
    .line 545
    .line 546
    :try_start_26
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_26
    .catch Ljava/io/FileNotFoundException; {:try_start_26 .. :try_end_26} :catch_f
    .catch Ljava/io/IOException; {:try_start_26 .. :try_end_26} :catch_e
    .catchall {:try_start_26 .. :try_end_26} :catchall_7

    .line 547
    .line 548
    .line 549
    iput-object v12, v2, Landroidx/profileinstaller/b;->h:[B

    .line 550
    .line 551
    iput-object v12, v2, Landroidx/profileinstaller/b;->g:[Lb5/b;

    .line 552
    .line 553
    move v6, v7

    .line 554
    goto/16 :goto_30

    .line 555
    .line 556
    :catchall_7
    move-exception v0

    .line 557
    goto/16 :goto_31

    .line 558
    .line 559
    :catch_e
    move-exception v0

    .line 560
    goto/16 :goto_2c

    .line 561
    .line 562
    :catch_f
    move-exception v0

    .line 563
    :goto_1e
    const/4 v3, 0x6

    .line 564
    goto/16 :goto_2e

    .line 565
    .line 566
    :catchall_8
    move-exception v0

    .line 567
    :goto_1f
    move-object v4, v0

    .line 568
    goto :goto_2a

    .line 569
    :catchall_9
    move-exception v0

    .line 570
    :goto_20
    move-object v5, v0

    .line 571
    goto :goto_28

    .line 572
    :catchall_a
    move-exception v0

    .line 573
    :goto_21
    move-object v6, v0

    .line 574
    goto :goto_26

    .line 575
    :catchall_b
    move-exception v0

    .line 576
    :goto_22
    move-object v9, v0

    .line 577
    goto :goto_24

    .line 578
    :cond_14
    const/4 v7, 0x1

    .line 579
    goto :goto_23

    .line 580
    :catchall_c
    move-exception v0

    .line 581
    const/4 v7, 0x1

    .line 582
    goto :goto_22

    .line 583
    :goto_23
    :try_start_27
    new-instance v0, Ljava/io/IOException;

    .line 584
    .line 585
    const-string v9, "Unable to acquire a lock on the underlying file channel."

    .line 586
    .line 587
    invoke-direct {v0, v9}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    throw v0
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_b

    .line 591
    :goto_24
    if-eqz v6, :cond_15

    .line 592
    .line 593
    :try_start_28
    invoke-virtual {v6}, Ljava/nio/channels/FileLock;->close()V
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_d

    .line 594
    .line 595
    .line 596
    goto :goto_25

    .line 597
    :catchall_d
    move-exception v0

    .line 598
    :try_start_29
    invoke-virtual {v9, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 599
    .line 600
    .line 601
    :cond_15
    :goto_25
    throw v9
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_a

    .line 602
    :catchall_e
    move-exception v0

    .line 603
    const/4 v7, 0x1

    .line 604
    goto :goto_21

    .line 605
    :goto_26
    if-eqz v5, :cond_16

    .line 606
    .line 607
    :try_start_2a
    invoke-virtual {v5}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_f

    .line 608
    .line 609
    .line 610
    goto :goto_27

    .line 611
    :catchall_f
    move-exception v0

    .line 612
    :try_start_2b
    invoke-virtual {v6, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 613
    .line 614
    .line 615
    :cond_16
    :goto_27
    throw v6
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_9

    .line 616
    :catchall_10
    move-exception v0

    .line 617
    const/4 v7, 0x1

    .line 618
    goto :goto_20

    .line 619
    :goto_28
    :try_start_2c
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->close()V
    :try_end_2c
    .catchall {:try_start_2c .. :try_end_2c} :catchall_11

    .line 620
    .line 621
    .line 622
    goto :goto_29

    .line 623
    :catchall_11
    move-exception v0

    .line 624
    :try_start_2d
    invoke-virtual {v5, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 625
    .line 626
    .line 627
    :goto_29
    throw v5
    :try_end_2d
    .catchall {:try_start_2d .. :try_end_2d} :catchall_8

    .line 628
    :catchall_12
    move-exception v0

    .line 629
    const/4 v7, 0x1

    .line 630
    goto :goto_1f

    .line 631
    :goto_2a
    :try_start_2e
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_2e
    .catchall {:try_start_2e .. :try_end_2e} :catchall_13

    .line 632
    .line 633
    .line 634
    goto :goto_2b

    .line 635
    :catchall_13
    move-exception v0

    .line 636
    :try_start_2f
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 637
    .line 638
    .line 639
    :goto_2b
    throw v4
    :try_end_2f
    .catch Ljava/io/FileNotFoundException; {:try_start_2f .. :try_end_2f} :catch_f
    .catch Ljava/io/IOException; {:try_start_2f .. :try_end_2f} :catch_e
    .catchall {:try_start_2f .. :try_end_2f} :catchall_7

    .line 640
    :catch_10
    move-exception v0

    .line 641
    const/4 v7, 0x1

    .line 642
    goto :goto_2c

    .line 643
    :catch_11
    move-exception v0

    .line 644
    const/4 v7, 0x1

    .line 645
    goto :goto_1e

    .line 646
    :goto_2c
    :try_start_30
    invoke-virtual {v2, v8, v0}, Landroidx/profileinstaller/b;->b(ILjava/io/Serializable;)V
    :try_end_30
    .catchall {:try_start_30 .. :try_end_30} :catchall_7

    .line 647
    .line 648
    .line 649
    :goto_2d
    iput-object v12, v2, Landroidx/profileinstaller/b;->h:[B

    .line 650
    .line 651
    iput-object v12, v2, Landroidx/profileinstaller/b;->g:[Lb5/b;

    .line 652
    .line 653
    goto :goto_2f

    .line 654
    :goto_2e
    :try_start_31
    invoke-virtual {v2, v3, v0}, Landroidx/profileinstaller/b;->b(ILjava/io/Serializable;)V
    :try_end_31
    .catchall {:try_start_31 .. :try_end_31} :catchall_7

    .line 655
    .line 656
    .line 657
    goto :goto_2d

    .line 658
    :goto_2f
    const/4 v6, 0x0

    .line 659
    :goto_30
    if-eqz v6, :cond_17

    .line 660
    .line 661
    invoke-static {v10, v11}, Landroidx/profileinstaller/c;->a(Landroid/content/pm/PackageInfo;Ljava/io/File;)V

    .line 662
    .line 663
    .line 664
    :cond_17
    move v9, v6

    .line 665
    goto :goto_34

    .line 666
    :goto_31
    iput-object v12, v2, Landroidx/profileinstaller/b;->h:[B

    .line 667
    .line 668
    iput-object v12, v2, Landroidx/profileinstaller/b;->g:[Lb5/b;

    .line 669
    .line 670
    throw v0

    .line 671
    :cond_18
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 672
    .line 673
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 674
    .line 675
    .line 676
    throw v0

    .line 677
    :goto_32
    invoke-virtual {v2, v13, v12}, Landroidx/profileinstaller/b;->b(ILjava/io/Serializable;)V

    .line 678
    .line 679
    .line 680
    :goto_33
    const/4 v9, 0x0

    .line 681
    :goto_34
    if-eqz v9, :cond_19

    .line 682
    .line 683
    if-eqz p3, :cond_19

    .line 684
    .line 685
    move v9, v7

    .line 686
    goto :goto_35

    .line 687
    :cond_19
    const/4 v9, 0x0

    .line 688
    :goto_35
    invoke-static {v1, v9}, Landroidx/profileinstaller/d;->c(Landroid/content/Context;Z)V

    .line 689
    .line 690
    .line 691
    :goto_36
    return-void

    .line 692
    :catch_12
    move-exception v0

    .line 693
    invoke-interface {v5, v8, v0}, Landroidx/profileinstaller/c$c;->a(ILjava/io/Serializable;)V

    .line 694
    .line 695
    .line 696
    const/4 v9, 0x0

    .line 697
    invoke-static {v1, v9}, Landroidx/profileinstaller/d;->c(Landroid/content/Context;Z)V

    .line 698
    .line 699
    .line 700
    return-void
.end method
