.class public final Lׅ/lc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/n;


# static fields
.field public static final A:Lׅ/lc0;

.field public static final B:Lׅ/lc0;

.field public static final H:Lׅ/lc0;

.field public static final K:Lׅ/lc0;

.field public static final X:Lׅ/lc0;

.field public static final x:Lׅ/lc0;

.field public static final y:Lׅ/lc0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/lc0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/lc0;->B:Lׅ/lc0;

    .line 7
    .line 8
    new-instance v0, Lׅ/lc0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/lc0;->A:Lׅ/lc0;

    .line 14
    .line 15
    new-instance v0, Lׅ/lc0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/lc0;->X:Lׅ/lc0;

    .line 21
    .line 22
    new-instance v0, Lׅ/lc0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/lc0;->x:Lׅ/lc0;

    .line 28
    .line 29
    new-instance v0, Lׅ/lc0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/lc0;->y:Lׅ/lc0;

    .line 35
    .line 36
    new-instance v0, Lׅ/lc0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/lc0;->K:Lׅ/lc0;

    .line 42
    .line 43
    new-instance v0, Lׅ/lc0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/lc0;->H:Lׅ/lc0;

    .line 49
    .line 50
    return-void
.end method

.method public static final A(Landroid/content/Context;Lׅ/sl1;Ljava/io/File;Lׅ/i7;Landroid/database/Cursor;Ljava/lang/String;Z)Z
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move-object/from16 v6, p5

    .line 12
    .line 13
    const-string v7, "\r\n"

    .line 14
    .line 15
    if-eqz p6, :cond_0

    .line 16
    .line 17
    sget-object v0, Lׅ/zk;->B:Ljava/nio/charset/Charset;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object v0, Lׅ/zk;->В:Ljava/nio/charset/Charset;

    .line 21
    .line 22
    :goto_0
    const-string v8, "PlaylistSavingHelper"

    .line 23
    .line 24
    const-string v9, ""

    .line 25
    .line 26
    const/4 v10, 0x0

    .line 27
    if-eqz v4, :cond_1

    .line 28
    .line 29
    :try_start_0
    invoke-virtual {v4}, Lׅ/i7;->e()Landroid/os/ParcelFileDescriptor;

    .line 30
    .line 31
    .line 32
    move-result-object v12
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    goto :goto_3

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    const/4 v11, 0x0

    .line 36
    const/16 v17, 0x0

    .line 37
    .line 38
    :goto_1
    const/16 v18, 0x0

    .line 39
    .line 40
    goto/16 :goto_1b

    .line 41
    .line 42
    :catch_0
    move-exception v0

    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v11, 0x0

    .line 45
    const/16 v17, 0x0

    .line 46
    .line 47
    :goto_2
    const/16 v18, 0x0

    .line 48
    .line 49
    goto/16 :goto_19

    .line 50
    .line 51
    :cond_1
    const/4 v12, 0x0

    .line 52
    :goto_3
    if-eqz v3, :cond_2

    .line 53
    .line 54
    :try_start_1
    new-instance v13, Ljava/io/FileOutputStream;

    .line 55
    .line 56
    invoke-direct {v13, v3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 57
    .line 58
    .line 59
    goto :goto_4

    .line 60
    :catchall_1
    move-exception v0

    .line 61
    move-object/from16 v17, v12

    .line 62
    .line 63
    const/4 v11, 0x0

    .line 64
    goto :goto_1

    .line 65
    :catch_1
    move-exception v0

    .line 66
    move-object/from16 v17, v12

    .line 67
    .line 68
    const/4 v5, 0x0

    .line 69
    const/4 v11, 0x0

    .line 70
    goto :goto_2

    .line 71
    :cond_2
    new-instance v13, Ljava/io/FileOutputStream;

    .line 72
    .line 73
    invoke-static {v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v12}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 77
    .line 78
    .line 79
    move-result-object v14

    .line 80
    invoke-direct {v13, v14}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 81
    .line 82
    .line 83
    :goto_4
    :try_start_2
    new-instance v14, Ljava/io/OutputStreamWriter;

    .line 84
    .line 85
    invoke-direct {v14, v13, v0}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_b
    .catchall {:try_start_2 .. :try_end_2} :catchall_b

    .line 86
    .line 87
    .line 88
    :try_start_3
    const-string v0, "#EXTM3U"

    .line 89
    .line 90
    invoke-virtual {v14, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v14, v7}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const/4 v15, 0x0

    .line 97
    :goto_5
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_6

    .line 102
    .line 103
    invoke-interface {v5, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    if-eqz v11, :cond_3

    .line 108
    .line 109
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-nez v0, :cond_4

    .line 114
    .line 115
    :cond_3
    move-object/from16 v17, v12

    .line 116
    .line 117
    move-object/from16 v18, v13

    .line 118
    .line 119
    const/4 v5, 0x0

    .line 120
    goto/16 :goto_16

    .line 121
    .line 122
    :cond_4
    const/4 v0, 0x3

    .line 123
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    const/4 v10, 0x4

    .line 128
    invoke-interface {v5, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 129
    .line 130
    .line 131
    move-result v10

    .line 132
    move/from16 v16, v0

    .line 133
    .line 134
    const-string v0, "#EXT-X-RATING:"

    .line 135
    .line 136
    invoke-virtual {v14, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-static/range {v16 .. v16}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v14, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v14, v7}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_a
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 147
    .line 148
    .line 149
    const/16 v0, 0x17

    .line 150
    .line 151
    if-ne v10, v0, :cond_11

    .line 152
    .line 153
    :try_start_4
    invoke-static {v11}, Lׅ/u31;->с(Ljava/lang/String;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_7

    .line 158
    .line 159
    if-nez v15, :cond_7

    .line 160
    .line 161
    invoke-interface {v5}, Landroid/database/Cursor;->getCount()I

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    const/4 v10, 0x1

    .line 166
    if-ne v0, v10, :cond_7

    .line 167
    .line 168
    invoke-static {v11}, Lׅ/lc0;->у(Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    if-eqz v0, :cond_7

    .line 173
    .line 174
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 175
    .line 176
    .line 177
    move-result v10

    .line 178
    if-nez v10, :cond_5

    .line 179
    .line 180
    goto :goto_a

    .line 181
    :cond_5
    invoke-virtual {v14, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    :cond_6
    move-object/from16 v17, v12

    .line 185
    .line 186
    move-object/from16 v18, v13

    .line 187
    .line 188
    :goto_6
    const/4 v5, 0x0

    .line 189
    goto/16 :goto_17

    .line 190
    .line 191
    :catchall_2
    move-exception v0

    .line 192
    move-object/from16 v17, v12

    .line 193
    .line 194
    :goto_7
    move-object/from16 v18, v13

    .line 195
    .line 196
    :goto_8
    move-object v11, v14

    .line 197
    goto/16 :goto_1b

    .line 198
    .line 199
    :catch_2
    move-exception v0

    .line 200
    move-object/from16 v17, v12

    .line 201
    .line 202
    move-object/from16 v18, v13

    .line 203
    .line 204
    :goto_9
    move-object v11, v14

    .line 205
    const/4 v5, 0x0

    .line 206
    goto/16 :goto_19

    .line 207
    .line 208
    :cond_7
    :goto_a
    const/4 v0, 0x5

    .line 209
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    if-eqz v0, :cond_9

    .line 214
    .line 215
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 216
    .line 217
    .line 218
    move-result v10

    .line 219
    if-nez v10, :cond_8

    .line 220
    .line 221
    goto :goto_b

    .line 222
    :cond_8
    const-string v10, "#EXTINF:-1,"

    .line 223
    .line 224
    invoke-virtual {v14, v10}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v14, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v14, v7}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    :cond_9
    :goto_b
    invoke-static {v11}, Lׅ/u31;->a(Ljava/lang/String;)Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_10

    .line 238
    .line 239
    invoke-static {v11}, Lׅ/rl1;->d(Ljava/lang/String;)Z

    .line 240
    .line 241
    .line 242
    move-result v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 243
    if-nez v0, :cond_10

    .line 244
    .line 245
    const-string v10, "PlaylistHelper"

    .line 246
    .line 247
    if-nez v15, :cond_b

    .line 248
    .line 249
    :try_start_5
    invoke-interface {v5}, Landroid/database/Cursor;->getCount()I

    .line 250
    .line 251
    .line 252
    move-result v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 253
    const/4 v5, 0x1

    .line 254
    if-ne v0, v5, :cond_b

    .line 255
    .line 256
    :try_start_6
    sget-object v0, Lׅ/zk;->B:Ljava/nio/charset/Charset;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_7

    .line 257
    .line 258
    :try_start_7
    new-instance v5, Ljava/io/BufferedReader;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_5
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    .line 259
    .line 260
    move-object/from16 v17, v12

    .line 261
    .line 262
    :try_start_8
    new-instance v12, Lׅ/w42;
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 263
    .line 264
    move-object/from16 v18, v13

    .line 265
    .line 266
    :try_start_9
    invoke-virtual {v2, v1, v11}, Lׅ/sl1;->р(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;

    .line 267
    .line 268
    .line 269
    move-result-object v13

    .line 270
    invoke-direct {v12, v13, v0}, Lׅ/w42;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 271
    .line 272
    .line 273
    const/high16 v0, 0x10000

    .line 274
    .line 275
    invoke-direct {v5, v12, v0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_3
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 276
    .line 277
    .line 278
    :try_start_a
    invoke-static {v5}, Lkotlin/io/CloseableKt;->readText(Ljava/io/Reader;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 282
    :try_start_b
    invoke-virtual {v5}, Ljava/io/BufferedReader;->close()V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_3
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 283
    .line 284
    .line 285
    goto :goto_e

    .line 286
    :catch_3
    move-exception v0

    .line 287
    goto :goto_d

    .line 288
    :catchall_3
    move-exception v0

    .line 289
    move-object v12, v0

    .line 290
    :try_start_c
    throw v12
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 291
    :catchall_4
    move-exception v0

    .line 292
    :try_start_d
    invoke-static {v5, v12}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 293
    .line 294
    .line 295
    throw v0
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_3
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 296
    :catchall_5
    move-exception v0

    .line 297
    goto :goto_7

    .line 298
    :catch_4
    move-exception v0

    .line 299
    :goto_c
    move-object/from16 v18, v13

    .line 300
    .line 301
    goto :goto_d

    .line 302
    :catch_5
    move-exception v0

    .line 303
    move-object/from16 v17, v12

    .line 304
    .line 305
    goto :goto_c

    .line 306
    :goto_d
    :try_start_e
    invoke-static {v10, v9, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 307
    .line 308
    .line 309
    const/4 v0, 0x0

    .line 310
    :goto_e
    if-eqz v0, :cond_f

    .line 311
    .line 312
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 313
    .line 314
    .line 315
    move-result v5

    .line 316
    if-nez v5, :cond_a

    .line 317
    .line 318
    goto/16 :goto_12

    .line 319
    .line 320
    :cond_a
    invoke-virtual {v14, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    goto/16 :goto_6

    .line 324
    .line 325
    :catchall_6
    move-exception v0

    .line 326
    goto/16 :goto_8

    .line 327
    .line 328
    :catch_6
    move-exception v0

    .line 329
    goto :goto_9

    .line 330
    :catchall_7
    move-exception v0

    .line 331
    move-object/from16 v17, v12

    .line 332
    .line 333
    goto/16 :goto_7

    .line 334
    .line 335
    :cond_b
    move-object/from16 v17, v12

    .line 336
    .line 337
    move-object/from16 v18, v13

    .line 338
    .line 339
    sget-object v0, Lׅ/zk;->B:Ljava/nio/charset/Charset;
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_6
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    .line 340
    .line 341
    :try_start_f
    new-instance v5, Ljava/io/BufferedReader;

    .line 342
    .line 343
    new-instance v12, Lׅ/w42;

    .line 344
    .line 345
    invoke-virtual {v2, v1, v11}, Lׅ/sl1;->р(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;

    .line 346
    .line 347
    .line 348
    move-result-object v13

    .line 349
    invoke-direct {v12, v13, v0}, Lׅ/w42;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 350
    .line 351
    .line 352
    const/high16 v0, 0x10000

    .line 353
    .line 354
    invoke-direct {v5, v12, v0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_7
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    .line 355
    .line 356
    .line 357
    :try_start_10
    invoke-static {v5}, Lkotlin/io/CloseableKt;->readText(Ljava/io/Reader;)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 361
    :try_start_11
    invoke-virtual {v5}, Ljava/io/BufferedReader;->close()V
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_7
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    .line 362
    .line 363
    .line 364
    goto :goto_10

    .line 365
    :catch_7
    move-exception v0

    .line 366
    goto :goto_f

    .line 367
    :catchall_8
    move-exception v0

    .line 368
    move-object v12, v0

    .line 369
    :try_start_12
    throw v12
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 370
    :catchall_9
    move-exception v0

    .line 371
    :try_start_13
    invoke-static {v5, v12}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 372
    .line 373
    .line 374
    throw v0
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_7
    .catchall {:try_start_13 .. :try_end_13} :catchall_6

    .line 375
    :goto_f
    :try_start_14
    invoke-static {v10, v9, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 376
    .line 377
    .line 378
    const/4 v0, 0x0

    .line 379
    :goto_10
    if-eqz v0, :cond_d

    .line 380
    .line 381
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 382
    .line 383
    .line 384
    move-result v5

    .line 385
    if-nez v5, :cond_c

    .line 386
    .line 387
    goto :goto_11

    .line 388
    :cond_c
    new-instance v5, Ljava/lang/StringBuilder;

    .line 389
    .line 390
    const-string v10, "data:application/x-mpegurl;base64,"

    .line 391
    .line 392
    invoke-direct {v5, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    sget-object v10, Lׅ/zk;->B:Ljava/nio/charset/Charset;

    .line 396
    .line 397
    invoke-virtual {v0, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    const/4 v10, 0x2

    .line 402
    invoke-static {v0, v10}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    :cond_d
    :goto_11
    if-eqz v0, :cond_f

    .line 414
    .line 415
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 416
    .line 417
    .line 418
    move-result v5
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_6
    .catchall {:try_start_14 .. :try_end_14} :catchall_6

    .line 419
    if-nez v5, :cond_e

    .line 420
    .line 421
    goto :goto_12

    .line 422
    :cond_e
    move-object v11, v0

    .line 423
    :cond_f
    :goto_12
    const/4 v5, 0x0

    .line 424
    goto :goto_15

    .line 425
    :cond_10
    move-object/from16 v17, v12

    .line 426
    .line 427
    move-object/from16 v18, v13

    .line 428
    .line 429
    goto :goto_12

    .line 430
    :cond_11
    move-object/from16 v17, v12

    .line 431
    .line 432
    move-object/from16 v18, v13

    .line 433
    .line 434
    if-eqz v6, :cond_f

    .line 435
    .line 436
    :try_start_15
    invoke-static {v6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 437
    .line 438
    .line 439
    move-result v0

    .line 440
    if-eqz v0, :cond_12

    .line 441
    .line 442
    goto :goto_12

    .line 443
    :cond_12
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 444
    .line 445
    .line 446
    move-result v0
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_9
    .catchall {:try_start_15 .. :try_end_15} :catchall_6

    .line 447
    const/4 v5, 0x0

    .line 448
    :try_start_16
    invoke-static {v5, v11, v0, v6}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 449
    .line 450
    .line 451
    move-result v0

    .line 452
    if-eqz v0, :cond_13

    .line 453
    .line 454
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 455
    .line 456
    .line 457
    move-result v0

    .line 458
    invoke-virtual {v11, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v11

    .line 462
    goto :goto_15

    .line 463
    :catch_8
    move-exception v0

    .line 464
    :goto_13
    move-object v11, v14

    .line 465
    goto :goto_19

    .line 466
    :catch_9
    move-exception v0

    .line 467
    :goto_14
    const/4 v5, 0x0

    .line 468
    goto :goto_13

    .line 469
    :cond_13
    :goto_15
    invoke-virtual {v14, v11}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {v14, v7}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 473
    .line 474
    .line 475
    add-int/lit8 v15, v15, 0x1

    .line 476
    .line 477
    :goto_16
    move-object/from16 v5, p4

    .line 478
    .line 479
    move-object/from16 v12, v17

    .line 480
    .line 481
    move-object/from16 v13, v18

    .line 482
    .line 483
    const/4 v10, 0x0

    .line 484
    goto/16 :goto_5

    .line 485
    .line 486
    :catch_a
    move-exception v0

    .line 487
    move-object/from16 v17, v12

    .line 488
    .line 489
    move-object/from16 v18, v13

    .line 490
    .line 491
    goto :goto_14

    .line 492
    :goto_17
    invoke-virtual {v14}, Ljava/io/OutputStreamWriter;->flush()V
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_8
    .catchall {:try_start_16 .. :try_end_16} :catchall_6

    .line 493
    .line 494
    .line 495
    :try_start_17
    invoke-virtual/range {v18 .. v18}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    invoke-virtual {v0}, Ljava/io/FileDescriptor;->sync()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_a

    .line 500
    .line 501
    .line 502
    goto :goto_18

    .line 503
    :catchall_a
    move-exception v0

    .line 504
    :try_start_18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 505
    .line 506
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 507
    .line 508
    .line 509
    const-string v2, "pfdOpener="

    .line 510
    .line 511
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 512
    .line 513
    .line 514
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 515
    .line 516
    .line 517
    const-string v2, " file="

    .line 518
    .line 519
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 520
    .line 521
    .line 522
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 523
    .line 524
    .line 525
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    invoke-static {v8, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 530
    .line 531
    .line 532
    :goto_18
    invoke-virtual {v14}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_8
    .catchall {:try_start_18 .. :try_end_18} :catchall_6

    .line 533
    .line 534
    .line 535
    invoke-static/range {v18 .. v18}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 536
    .line 537
    .line 538
    invoke-static/range {v17 .. v17}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 539
    .line 540
    .line 541
    const/4 v10, 0x1

    .line 542
    goto :goto_1a

    .line 543
    :catchall_b
    move-exception v0

    .line 544
    move-object/from16 v17, v12

    .line 545
    .line 546
    move-object/from16 v18, v13

    .line 547
    .line 548
    const/4 v11, 0x0

    .line 549
    goto :goto_1b

    .line 550
    :catch_b
    move-exception v0

    .line 551
    move-object/from16 v17, v12

    .line 552
    .line 553
    move-object/from16 v18, v13

    .line 554
    .line 555
    const/4 v5, 0x0

    .line 556
    const/4 v11, 0x0

    .line 557
    :goto_19
    :try_start_19
    invoke-static {v8, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    .line 558
    .line 559
    .line 560
    invoke-static {v11}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 561
    .line 562
    .line 563
    invoke-static/range {v18 .. v18}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 564
    .line 565
    .line 566
    invoke-static/range {v17 .. v17}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 567
    .line 568
    .line 569
    const/4 v10, 0x0

    .line 570
    :goto_1a
    return v10

    .line 571
    :catchall_c
    move-exception v0

    .line 572
    :goto_1b
    invoke-static {v11}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 573
    .line 574
    .line 575
    invoke-static/range {v18 .. v18}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 576
    .line 577
    .line 578
    invoke-static/range {v17 .. v17}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 579
    .line 580
    .line 581
    throw v0
.end method

.method public static final B(ILjava/util/Formatter;)Ljava/lang/String;
    .locals 8

    .line 1
    const/16 v0, 0x251c

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "null cannot be cast to non-null type java.lang.StringBuilder"

    .line 6
    .line 7
    const-string v4, "%.1fK"

    .line 8
    .line 9
    const-string v5, "%.0fK"

    .line 10
    .line 11
    const/high16 v6, 0x447a0000    # 1000.0f

    .line 12
    .line 13
    if-le p0, v0, :cond_1

    .line 14
    .line 15
    int-to-float p0, p0

    .line 16
    const/high16 v0, 0x43fa0000    # 500.0f

    .line 17
    .line 18
    div-float v0, p0, v0

    .line 19
    .line 20
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    int-to-float v0, v0

    .line 25
    const/high16 v7, 0x3f000000    # 0.5f

    .line 26
    .line 27
    mul-float v0, v0, v7

    .line 28
    .line 29
    div-float/2addr p0, v6

    .line 30
    invoke-static {p0}, Lkotlin/math/MathKt;->А(F)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    int-to-float p0, p0

    .line 35
    cmpg-float p0, p0, v0

    .line 36
    .line 37
    if-nez p0, :cond_0

    .line 38
    .line 39
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    new-array v0, v1, [Ljava/lang/Object;

    .line 44
    .line 45
    aput-object p0, v0, v2

    .line 46
    .line 47
    invoke-virtual {p1, v5, v0}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    new-array v0, v1, [Ljava/lang/Object;

    .line 61
    .line 62
    aput-object p0, v0, v2

    .line 63
    .line 64
    invoke-virtual {p1, v4, v0}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {p0}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    :goto_0
    invoke-virtual {p1}, Ljava/util/Formatter;->out()Ljava/lang/Appendable;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    check-cast p1, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 82
    .line 83
    .line 84
    return-object p0

    .line 85
    :cond_1
    const/16 v0, 0x3b6

    .line 86
    .line 87
    if-le p0, v0, :cond_3

    .line 88
    .line 89
    int-to-float p0, p0

    .line 90
    const/high16 v0, 0x42c80000    # 100.0f

    .line 91
    .line 92
    div-float v0, p0, v0

    .line 93
    .line 94
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    int-to-float v0, v0

    .line 99
    const v7, 0x3dcccccd    # 0.1f

    .line 100
    .line 101
    .line 102
    mul-float v0, v0, v7

    .line 103
    .line 104
    div-float/2addr p0, v6

    .line 105
    invoke-static {p0}, Lkotlin/math/MathKt;->А(F)I

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    int-to-float p0, p0

    .line 110
    cmpg-float p0, p0, v0

    .line 111
    .line 112
    if-nez p0, :cond_2

    .line 113
    .line 114
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    new-array v0, v1, [Ljava/lang/Object;

    .line 119
    .line 120
    aput-object p0, v0, v2

    .line 121
    .line 122
    invoke-virtual {p1, v5, v0}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-virtual {p0}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    goto :goto_1

    .line 131
    :cond_2
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    new-array v0, v1, [Ljava/lang/Object;

    .line 136
    .line 137
    aput-object p0, v0, v2

    .line 138
    .line 139
    invoke-virtual {p1, v4, v0}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-virtual {p0}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    :goto_1
    invoke-virtual {p1}, Ljava/util/Formatter;->out()Ljava/lang/Appendable;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    check-cast p1, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 157
    .line 158
    .line 159
    return-object p0

    .line 160
    :cond_3
    const/16 p1, 0xc3

    .line 161
    .line 162
    if-le p0, p1, :cond_4

    .line 163
    .line 164
    int-to-float p0, p0

    .line 165
    const/high16 p1, 0x41200000    # 10.0f

    .line 166
    .line 167
    div-float/2addr p0, p1

    .line 168
    invoke-static {p0}, Lkotlin/math/MathKt;->А(F)I

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    mul-int/lit8 p0, p0, 0xa

    .line 173
    .line 174
    :cond_4
    const/16 p1, 0x5f

    .line 175
    .line 176
    if-le p0, p1, :cond_5

    .line 177
    .line 178
    int-to-float p0, p0

    .line 179
    const/high16 p1, 0x40a00000    # 5.0f

    .line 180
    .line 181
    div-float/2addr p0, p1

    .line 182
    invoke-static {p0}, Lkotlin/math/MathKt;->А(F)I

    .line 183
    .line 184
    .line 185
    move-result p0

    .line 186
    mul-int/lit8 p0, p0, 0x5

    .line 187
    .line 188
    :cond_5
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    return-object p0
.end method

.method public static final X(Landroid/database/sqlite/SQLiteDatabase;Lׅ/sg1;Lׅ/jg1;[Ljava/lang/String;I)Landroid/database/Cursor;
    .locals 15

    .line 1
    sget v0, Lׅ/jj1;->р:I

    .line 2
    .line 3
    new-instance v6, Lׅ/ng1;

    .line 4
    .line 5
    invoke-direct {v6}, Lׅ/ng1;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Lׅ/ft0;

    .line 9
    .line 10
    const/16 v0, 0x18

    .line 11
    .line 12
    invoke-direct {v2, v0}, Lׅ/ft0;-><init>(I)V

    .line 13
    .line 14
    .line 15
    new-instance v5, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v4, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    move-object/from16 v1, p1

    .line 26
    .line 27
    move-object/from16 v3, p2

    .line 28
    .line 29
    invoke-interface/range {v1 .. v6}, Lׅ/sg1;->s(Lׅ/ft0;Lׅ/jg1;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_0
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    const/4 v0, 0x0

    .line 42
    new-array v0, v0, [Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    move-object v11, v0

    .line 49
    check-cast v11, [Ljava/lang/String;

    .line 50
    .line 51
    invoke-static/range {p4 .. p4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v14

    .line 55
    iput-object v14, v6, Lׅ/ng1;->А:Ljava/lang/String;

    .line 56
    .line 57
    :try_start_0
    iget-object v12, v6, Lׅ/ng1;->В:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v13, v6, Lׅ/ng1;->B:Ljava/lang/String;

    .line 60
    .line 61
    move-object v8, p0

    .line 62
    move-object/from16 v9, p3

    .line 63
    .line 64
    move-object v7, v2

    .line 65
    invoke-static/range {v7 .. v14}, Lׅ/ft0;->s(Lׅ/ft0;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 66
    .line 67
    .line 68
    move-result-object p0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    return-object p0

    .line 70
    :catch_0
    move-exception v0

    .line 71
    move-object p0, v0

    .line 72
    const-string v0, "RestSearch"

    .line 73
    .line 74
    const-string v2, ""

    .line 75
    .line 76
    invoke-static {v0, v2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 77
    .line 78
    .line 79
    return-object v1
.end method

.method public static final x(Landroid/database/sqlite/SQLiteDatabase;Lׅ/mg1;Lׅ/jg1;Lׅ/sg1;)Z
    .locals 1

    .line 1
    sget v0, Lׅ/jj1;->р:I

    .line 2
    .line 3
    iput-object p3, p2, Lׅ/jg1;->В:Lׅ/sg1;

    .line 4
    .line 5
    invoke-virtual {p1}, Lׅ/mg1;->getSearch()Lׅ/jj1;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {p0, p2}, Lׅ/jj1;->w1(Landroid/database/sqlite/SQLiteDatabase;Lׅ/jg1;)Landroid/net/Uri$Builder;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public static y(Z[Lcom/auris/dsp/data/Band;)Lׅ/pr;
    .locals 6

    .line 1
    new-instance v0, Lׅ/pr;

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    const/4 v2, -0x1

    .line 5
    invoke-direct {v0, v1, v2, v2}, Lׅ/pr;-><init>(III)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    array-length v2, p1

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    add-int/2addr v2, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    :goto_0
    new-array v1, v2, [Lcom/auris/dsp/data/Band;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_1
    if-ge v3, v2, :cond_5

    .line 22
    .line 23
    if-eqz v3, :cond_3

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    if-eq v3, v4, :cond_2

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    add-int/lit8 v4, v3, -0x2

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    move v4, v3

    .line 34
    :goto_2
    aget-object v4, p1, v4

    .line 35
    .line 36
    goto :goto_3

    .line 37
    :cond_2
    iget-object v4, v0, Lׅ/pr;->y:Lcom/auris/dsp/data/Band;

    .line 38
    .line 39
    if-nez p0, :cond_4

    .line 40
    .line 41
    array-length v5, p1

    .line 42
    if-ge v3, v5, :cond_4

    .line 43
    .line 44
    aget-object v5, p1, v3

    .line 45
    .line 46
    iget v5, v5, Lcom/auris/dsp/data/Band;->X:F

    .line 47
    .line 48
    invoke-virtual {v4, v5}, Lcom/auris/dsp/data/Band;->у(F)Z

    .line 49
    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_3
    iget-object v4, v0, Lׅ/pr;->x:Lcom/auris/dsp/data/Band;

    .line 53
    .line 54
    if-nez p0, :cond_4

    .line 55
    .line 56
    array-length v5, p1

    .line 57
    if-ge v3, v5, :cond_4

    .line 58
    .line 59
    aget-object v5, p1, v3

    .line 60
    .line 61
    iget v5, v5, Lcom/auris/dsp/data/Band;->X:F

    .line 62
    .line 63
    invoke-virtual {v4, v5}, Lcom/auris/dsp/data/Band;->у(F)Z

    .line 64
    .line 65
    .line 66
    :cond_4
    :goto_3
    aput-object v4, v1, v3

    .line 67
    .line 68
    add-int/lit8 v3, v3, 0x1

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_5
    iput-object v1, v0, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 72
    .line 73
    return-object v0
.end method

.method public static final А(F)F
    .locals 3

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    div-float/2addr p0, v0

    .line 4
    const/high16 v0, 0x45160000    # 2400.0f

    .line 5
    .line 6
    const/high16 v1, 0x3f000000    # 0.5f

    .line 7
    .line 8
    cmpl-float v2, p0, v1

    .line 9
    .line 10
    if-ltz v2, :cond_0

    .line 11
    .line 12
    sub-float/2addr p0, v1

    .line 13
    div-float/2addr p0, v1

    .line 14
    mul-float p0, p0, v0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    :goto_0
    add-float/2addr p0, v0

    .line 18
    return p0

    .line 19
    :cond_0
    div-float/2addr p0, v1

    .line 20
    mul-float p0, p0, v0

    .line 21
    .line 22
    const/high16 v0, -0x3aea0000    # -2400.0f

    .line 23
    .line 24
    goto :goto_0
.end method

.method public static final Х(Ljava/io/File;Lׅ/i7;Landroid/database/Cursor;Ljava/lang/String;)Z
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    const-string v4, "media"

    .line 8
    .line 9
    const-string v5, "seq"

    .line 10
    .line 11
    const-string v6, "body"

    .line 12
    .line 13
    const-string v7, "meta"

    .line 14
    .line 15
    const-string v8, "head"

    .line 16
    .line 17
    const-string v9, "smil"

    .line 18
    .line 19
    sget-object v0, Lׅ/zk;->B:Ljava/nio/charset/Charset;

    .line 20
    .line 21
    invoke-static {}, Landroid/util/Xml;->newSerializer()Lorg/xmlpull/v1/XmlSerializer;

    .line 22
    .line 23
    .line 24
    move-result-object v10

    .line 25
    const-string v12, "PlaylistSavingHelper"

    .line 26
    .line 27
    const-string v13, ""

    .line 28
    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    :try_start_0
    invoke-virtual {v2}, Lׅ/i7;->e()Landroid/os/ParcelFileDescriptor;

    .line 32
    .line 33
    .line 34
    move-result-object v15
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    goto :goto_2

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    move-object v1, v0

    .line 38
    const/4 v14, 0x0

    .line 39
    const/4 v15, 0x0

    .line 40
    :goto_0
    const/16 v16, 0x0

    .line 41
    .line 42
    goto/16 :goto_f

    .line 43
    .line 44
    :catch_0
    move-exception v0

    .line 45
    const/4 v11, 0x0

    .line 46
    const/4 v14, 0x0

    .line 47
    const/4 v15, 0x0

    .line 48
    :goto_1
    const/16 v16, 0x0

    .line 49
    .line 50
    goto/16 :goto_a

    .line 51
    .line 52
    :cond_0
    const/4 v15, 0x0

    .line 53
    :goto_2
    if-eqz v1, :cond_1

    .line 54
    .line 55
    :try_start_1
    new-instance v14, Ljava/io/FileOutputStream;

    .line 56
    .line 57
    invoke-direct {v14, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 58
    .line 59
    .line 60
    goto :goto_3

    .line 61
    :catchall_1
    move-exception v0

    .line 62
    move-object v1, v0

    .line 63
    const/4 v14, 0x0

    .line 64
    goto :goto_0

    .line 65
    :catch_1
    move-exception v0

    .line 66
    const/4 v11, 0x0

    .line 67
    const/4 v14, 0x0

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    :try_start_2
    new-instance v14, Ljava/io/FileOutputStream;

    .line 70
    .line 71
    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v15}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 75
    .line 76
    .line 77
    move-result-object v11

    .line 78
    invoke-direct {v14, v11}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_8
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 79
    .line 80
    .line 81
    :goto_3
    :try_start_3
    new-instance v11, Ljava/io/OutputStreamWriter;

    .line 82
    .line 83
    invoke-direct {v11, v14, v0}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_7
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 84
    .line 85
    .line 86
    move-object/from16 v16, v14

    .line 87
    .line 88
    const/4 v14, 0x1

    .line 89
    :try_start_4
    const-string v0, "http://xmlpull.org/v1/doc/features.html#indent-output"

    .line 90
    .line 91
    invoke-interface {v10, v0, v14}, Lorg/xmlpull/v1/XmlSerializer;->setFeature(Ljava/lang/String;Z)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 92
    .line 93
    .line 94
    goto :goto_4

    .line 95
    :catchall_2
    move-exception v0

    .line 96
    move-object v1, v0

    .line 97
    move-object v14, v11

    .line 98
    goto/16 :goto_f

    .line 99
    .line 100
    :catch_2
    move-exception v0

    .line 101
    :try_start_5
    invoke-static {v12, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 102
    .line 103
    .line 104
    :goto_4
    invoke-interface {v10, v11}, Lorg/xmlpull/v1/XmlSerializer;->setOutput(Ljava/io/Writer;)V

    .line 105
    .line 106
    .line 107
    const-string v0, "UTF-8"

    .line 108
    .line 109
    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 110
    .line 111
    invoke-interface {v10, v0, v14}, Lorg/xmlpull/v1/XmlSerializer;->startDocument(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v10, v13, v9}, Lorg/xmlpull/v1/XmlSerializer;->startTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 115
    .line 116
    .line 117
    invoke-interface {v10, v13, v8}, Lorg/xmlpull/v1/XmlSerializer;->startTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 118
    .line 119
    .line 120
    invoke-interface {v10, v13, v7}, Lorg/xmlpull/v1/XmlSerializer;->startTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 121
    .line 122
    .line 123
    const-string v0, "IsNetworkFeed"

    .line 124
    .line 125
    const-string v14, "FALSE"

    .line 126
    .line 127
    invoke-interface {v10, v13, v0, v14}, Lorg/xmlpull/v1/XmlSerializer;->attribute(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 128
    .line 129
    .line 130
    invoke-interface {v10, v13, v7}, Lorg/xmlpull/v1/XmlSerializer;->endTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 131
    .line 132
    .line 133
    invoke-interface {v10, v13, v8}, Lorg/xmlpull/v1/XmlSerializer;->endTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 134
    .line 135
    .line 136
    invoke-interface {v10, v13, v6}, Lorg/xmlpull/v1/XmlSerializer;->startTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 137
    .line 138
    .line 139
    invoke-interface {v10, v13, v5}, Lorg/xmlpull/v1/XmlSerializer;->startTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 140
    .line 141
    .line 142
    :goto_5
    invoke-interface/range {p2 .. p2}, Landroid/database/Cursor;->moveToNext()Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-eqz v0, :cond_7

    .line 147
    .line 148
    move-object/from16 v7, p2

    .line 149
    .line 150
    const/4 v8, 0x0

    .line 151
    invoke-interface {v7, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_2

    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-nez v8, :cond_3

    .line 162
    .line 163
    :cond_2
    const/4 v14, 0x0

    .line 164
    goto :goto_5

    .line 165
    :cond_3
    if-eqz v3, :cond_4

    .line 166
    .line 167
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 168
    .line 169
    .line 170
    move-result v8

    .line 171
    if-eqz v8, :cond_5

    .line 172
    .line 173
    :cond_4
    const/4 v14, 0x0

    .line 174
    goto :goto_6

    .line 175
    :cond_5
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 176
    .line 177
    .line 178
    move-result v8
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 179
    const/4 v14, 0x0

    .line 180
    :try_start_6
    invoke-static {v14, v0, v8, v3}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 181
    .line 182
    .line 183
    move-result v8

    .line 184
    if-eqz v8, :cond_6

    .line 185
    .line 186
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 187
    .line 188
    .line 189
    move-result v8

    .line 190
    invoke-virtual {v0, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    goto :goto_6

    .line 195
    :catch_3
    move-exception v0

    .line 196
    goto/16 :goto_a

    .line 197
    .line 198
    :catch_4
    move-exception v0

    .line 199
    const/4 v14, 0x0

    .line 200
    goto/16 :goto_a

    .line 201
    .line 202
    :cond_6
    :goto_6
    invoke-interface {v10, v13, v4}, Lorg/xmlpull/v1/XmlSerializer;->startTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 203
    .line 204
    .line 205
    const-string v8, "src"

    .line 206
    .line 207
    invoke-interface {v10, v13, v8, v0}, Lorg/xmlpull/v1/XmlSerializer;->attribute(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 208
    .line 209
    .line 210
    invoke-interface {v10, v13, v4}, Lorg/xmlpull/v1/XmlSerializer;->endTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 211
    .line 212
    .line 213
    goto :goto_5

    .line 214
    :cond_7
    const/4 v14, 0x0

    .line 215
    invoke-interface {v10, v13, v5}, Lorg/xmlpull/v1/XmlSerializer;->endTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 216
    .line 217
    .line 218
    invoke-interface {v10, v13, v6}, Lorg/xmlpull/v1/XmlSerializer;->endTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 219
    .line 220
    .line 221
    invoke-interface {v10, v13, v9}, Lorg/xmlpull/v1/XmlSerializer;->endTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 222
    .line 223
    .line 224
    invoke-interface {v10}, Lorg/xmlpull/v1/XmlSerializer;->endDocument()V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v11}, Ljava/io/OutputStreamWriter;->flush()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 228
    .line 229
    .line 230
    :try_start_7
    invoke-virtual/range {v16 .. v16}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {v0}, Ljava/io/FileDescriptor;->sync()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 235
    .line 236
    .line 237
    goto :goto_7

    .line 238
    :catchall_3
    move-exception v0

    .line 239
    :try_start_8
    new-instance v3, Ljava/lang/StringBuilder;

    .line 240
    .line 241
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 242
    .line 243
    .line 244
    const-string v4, "pfdOpener="

    .line 245
    .line 246
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    const-string v2, " file="

    .line 253
    .line 254
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-static {v12, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 265
    .line 266
    .line 267
    :goto_7
    invoke-virtual {v11}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 268
    .line 269
    .line 270
    :try_start_9
    invoke-virtual/range {v16 .. v16}, Ljava/io/FileOutputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_5

    .line 271
    .line 272
    .line 273
    goto :goto_8

    .line 274
    :catch_5
    move-exception v0

    .line 275
    invoke-static {v12, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 276
    .line 277
    .line 278
    :goto_8
    if-eqz v15, :cond_8

    .line 279
    .line 280
    :try_start_a
    invoke-virtual {v15}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_6

    .line 281
    .line 282
    .line 283
    goto :goto_9

    .line 284
    :catch_6
    move-exception v0

    .line 285
    invoke-static {v12, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 286
    .line 287
    .line 288
    :cond_8
    :goto_9
    const/4 v11, 0x1

    .line 289
    goto :goto_e

    .line 290
    :catchall_4
    move-exception v0

    .line 291
    move-object/from16 v16, v14

    .line 292
    .line 293
    move-object v1, v0

    .line 294
    const/4 v14, 0x0

    .line 295
    goto :goto_f

    .line 296
    :catch_7
    move-exception v0

    .line 297
    move-object/from16 v16, v14

    .line 298
    .line 299
    const/4 v14, 0x0

    .line 300
    const/4 v11, 0x0

    .line 301
    goto :goto_a

    .line 302
    :catch_8
    move-exception v0

    .line 303
    const/4 v14, 0x0

    .line 304
    const/4 v11, 0x0

    .line 305
    goto/16 :goto_1

    .line 306
    .line 307
    :goto_a
    :try_start_b
    invoke-static {v12, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 308
    .line 309
    .line 310
    if-eqz v11, :cond_9

    .line 311
    .line 312
    :try_start_c
    invoke-virtual {v11}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_9

    .line 313
    .line 314
    .line 315
    goto :goto_b

    .line 316
    :catch_9
    move-exception v0

    .line 317
    invoke-static {v12, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 318
    .line 319
    .line 320
    :cond_9
    :goto_b
    if-eqz v16, :cond_a

    .line 321
    .line 322
    :try_start_d
    invoke-virtual/range {v16 .. v16}, Ljava/io/FileOutputStream;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_a

    .line 323
    .line 324
    .line 325
    goto :goto_c

    .line 326
    :catch_a
    move-exception v0

    .line 327
    invoke-static {v12, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 328
    .line 329
    .line 330
    :cond_a
    :goto_c
    if-eqz v15, :cond_b

    .line 331
    .line 332
    :try_start_e
    invoke-virtual {v15}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_b

    .line 333
    .line 334
    .line 335
    goto :goto_d

    .line 336
    :catch_b
    move-exception v0

    .line 337
    invoke-static {v12, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 338
    .line 339
    .line 340
    :cond_b
    :goto_d
    const/4 v11, 0x0

    .line 341
    :goto_e
    return v11

    .line 342
    :goto_f
    if-eqz v14, :cond_c

    .line 343
    .line 344
    :try_start_f
    invoke-virtual {v14}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_c

    .line 345
    .line 346
    .line 347
    goto :goto_10

    .line 348
    :catch_c
    move-exception v0

    .line 349
    invoke-static {v12, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 350
    .line 351
    .line 352
    :cond_c
    :goto_10
    if-eqz v16, :cond_d

    .line 353
    .line 354
    :try_start_10
    invoke-virtual/range {v16 .. v16}, Ljava/io/FileOutputStream;->close()V
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_d

    .line 355
    .line 356
    .line 357
    goto :goto_11

    .line 358
    :catch_d
    move-exception v0

    .line 359
    invoke-static {v12, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 360
    .line 361
    .line 362
    :cond_d
    :goto_11
    if-eqz v15, :cond_e

    .line 363
    .line 364
    :try_start_11
    invoke-virtual {v15}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_11
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_e

    .line 365
    .line 366
    .line 367
    goto :goto_12

    .line 368
    :catch_e
    move-exception v0

    .line 369
    invoke-static {v12, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 370
    .line 371
    .line 372
    :cond_e
    :goto_12
    throw v1
.end method

.method public static у(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x6

    .line 2
    const-string v1, "base64"

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p0, v1, v2, v0}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    add-int/lit8 v1, v0, 0x7

    .line 10
    .line 11
    if-ltz v0, :cond_1

    .line 12
    .line 13
    add-int/lit8 v0, v0, 0x8

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-lt v0, v3, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0, v2}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget-object v1, Lׅ/zk;->B:Ljava/nio/charset/Charset;

    .line 33
    .line 34
    invoke-direct {v0, p0, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 39
    return-object p0
.end method

.method public static final х(Ljava/io/File;Lׅ/i7;Landroid/database/Cursor;Ljava/lang/String;)Z
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    const-string v4, "="

    .line 10
    .line 11
    sget-object v5, Lׅ/zk;->B:Ljava/nio/charset/Charset;

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    const-string v7, ""

    .line 15
    .line 16
    const-string v8, "PlaylistSavingHelper"

    .line 17
    .line 18
    const/4 v9, 0x0

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    :try_start_0
    invoke-virtual {v2}, Lׅ/i7;->e()Landroid/os/ParcelFileDescriptor;

    .line 22
    .line 23
    .line 24
    move-result-object v10
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    move-object v1, v0

    .line 28
    move-object v10, v9

    .line 29
    move-object v11, v10

    .line 30
    goto/16 :goto_d

    .line 31
    .line 32
    :catch_0
    move-exception v0

    .line 33
    move-object v10, v9

    .line 34
    move-object v11, v10

    .line 35
    goto/16 :goto_8

    .line 36
    .line 37
    :cond_0
    move-object v10, v9

    .line 38
    :goto_0
    if-eqz v1, :cond_1

    .line 39
    .line 40
    :try_start_1
    new-instance v11, Ljava/io/FileOutputStream;

    .line 41
    .line 42
    invoke-direct {v11, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catchall_1
    move-exception v0

    .line 47
    move-object v1, v0

    .line 48
    move-object v11, v9

    .line 49
    goto/16 :goto_d

    .line 50
    .line 51
    :catch_1
    move-exception v0

    .line 52
    move-object v11, v9

    .line 53
    goto/16 :goto_8

    .line 54
    .line 55
    :cond_1
    new-instance v11, Ljava/io/FileOutputStream;

    .line 56
    .line 57
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v10}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 61
    .line 62
    .line 63
    move-result-object v12

    .line 64
    invoke-direct {v11, v12}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 65
    .line 66
    .line 67
    :goto_1
    :try_start_2
    new-instance v12, Ljava/io/OutputStreamWriter;

    .line 68
    .line 69
    invoke-direct {v12, v11, v5}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_5
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 70
    .line 71
    .line 72
    :try_start_3
    const-string v5, "[playlist]\r\n"

    .line 73
    .line 74
    invoke-virtual {v12, v5}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const/4 v5, 0x0

    .line 78
    :goto_2
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 79
    .line 80
    .line 81
    move-result v9
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 82
    const/4 v13, 0x1

    .line 83
    const-string v14, "\r\n"

    .line 84
    .line 85
    if-eqz v9, :cond_6

    .line 86
    .line 87
    :try_start_4
    invoke-interface {v0, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v9

    .line 91
    if-eqz v9, :cond_2

    .line 92
    .line 93
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 94
    .line 95
    .line 96
    move-result v15

    .line 97
    if-nez v15, :cond_3

    .line 98
    .line 99
    :cond_2
    move-object v15, v4

    .line 100
    goto/16 :goto_4

    .line 101
    .line 102
    :cond_3
    if-eqz v3, :cond_5

    .line 103
    .line 104
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 105
    .line 106
    .line 107
    move-result v15

    .line 108
    if-eqz v15, :cond_4

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_4
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 112
    .line 113
    .line 114
    move-result v15

    .line 115
    invoke-static {v6, v9, v15, v3}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 116
    .line 117
    .line 118
    move-result v15

    .line 119
    if-eqz v15, :cond_5

    .line 120
    .line 121
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 122
    .line 123
    .line 124
    move-result v15

    .line 125
    invoke-virtual {v9, v15}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    goto :goto_3

    .line 130
    :catchall_2
    move-exception v0

    .line 131
    move-object v1, v0

    .line 132
    move-object v9, v12

    .line 133
    goto/16 :goto_d

    .line 134
    .line 135
    :catch_2
    move-exception v0

    .line 136
    move-object v9, v12

    .line 137
    goto/16 :goto_8

    .line 138
    .line 139
    :cond_5
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 140
    .line 141
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v15

    .line 145
    const-string v6, "File"

    .line 146
    .line 147
    invoke-virtual {v12, v6}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v12, v15}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v12, v4}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v12, v9}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v12, v14}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    const-string v6, "Title"

    .line 163
    .line 164
    invoke-virtual {v12, v6}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v12, v15}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v12, v4}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-interface {v0, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    invoke-virtual {v12, v6}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v12, v14}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    const-string v6, "Length"

    .line 184
    .line 185
    invoke-virtual {v12, v6}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v12, v15}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v12, v4}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    const/4 v6, 0x2

    .line 195
    invoke-interface {v0, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 196
    .line 197
    .line 198
    move-result-wide v16

    .line 199
    const/16 v6, 0x3e8

    .line 200
    .line 201
    move-object v15, v4

    .line 202
    int-to-long v3, v6

    .line 203
    div-long v16, v16, v3

    .line 204
    .line 205
    invoke-static/range {v16 .. v17}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    invoke-virtual {v12, v3}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v12, v14}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    :goto_4
    move-object/from16 v3, p3

    .line 216
    .line 217
    move-object v4, v15

    .line 218
    const/4 v6, 0x0

    .line 219
    goto/16 :goto_2

    .line 220
    .line 221
    :cond_6
    const-string v0, "NumberOfEntries="

    .line 222
    .line 223
    invoke-virtual {v12, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    invoke-virtual {v12, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v12, v14}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    const-string v0, "Version=2\r\n"

    .line 237
    .line 238
    invoke-virtual {v12, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v12}, Ljava/io/OutputStreamWriter;->flush()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 242
    .line 243
    .line 244
    :try_start_5
    invoke-virtual {v11}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-virtual {v0}, Ljava/io/FileDescriptor;->sync()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 249
    .line 250
    .line 251
    goto :goto_5

    .line 252
    :catchall_3
    move-exception v0

    .line 253
    :try_start_6
    new-instance v3, Ljava/lang/StringBuilder;

    .line 254
    .line 255
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 256
    .line 257
    .line 258
    const-string v4, "pfdOpener="

    .line 259
    .line 260
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    const-string v2, " file="

    .line 267
    .line 268
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-static {v8, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 279
    .line 280
    .line 281
    :goto_5
    invoke-virtual {v12}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 282
    .line 283
    .line 284
    :try_start_7
    invoke-virtual {v11}, Ljava/io/FileOutputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_3

    .line 285
    .line 286
    .line 287
    goto :goto_6

    .line 288
    :catch_3
    move-exception v0

    .line 289
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 290
    .line 291
    .line 292
    :goto_6
    if-eqz v10, :cond_7

    .line 293
    .line 294
    :try_start_8
    invoke-virtual {v10}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_4

    .line 295
    .line 296
    .line 297
    goto :goto_7

    .line 298
    :catch_4
    move-exception v0

    .line 299
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 300
    .line 301
    .line 302
    :cond_7
    :goto_7
    const/4 v6, 0x1

    .line 303
    goto :goto_c

    .line 304
    :catchall_4
    move-exception v0

    .line 305
    move-object v1, v0

    .line 306
    goto :goto_d

    .line 307
    :catch_5
    move-exception v0

    .line 308
    :goto_8
    :try_start_9
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 309
    .line 310
    .line 311
    if-eqz v9, :cond_8

    .line 312
    .line 313
    :try_start_a
    invoke-virtual {v9}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_6

    .line 314
    .line 315
    .line 316
    goto :goto_9

    .line 317
    :catch_6
    move-exception v0

    .line 318
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 319
    .line 320
    .line 321
    :cond_8
    :goto_9
    if-eqz v11, :cond_9

    .line 322
    .line 323
    :try_start_b
    invoke-virtual {v11}, Ljava/io/FileOutputStream;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_7

    .line 324
    .line 325
    .line 326
    goto :goto_a

    .line 327
    :catch_7
    move-exception v0

    .line 328
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 329
    .line 330
    .line 331
    :cond_9
    :goto_a
    if-eqz v10, :cond_a

    .line 332
    .line 333
    :try_start_c
    invoke-virtual {v10}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_8

    .line 334
    .line 335
    .line 336
    goto :goto_b

    .line 337
    :catch_8
    move-exception v0

    .line 338
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 339
    .line 340
    .line 341
    :cond_a
    :goto_b
    const/4 v6, 0x0

    .line 342
    :goto_c
    return v6

    .line 343
    :goto_d
    if-eqz v9, :cond_b

    .line 344
    .line 345
    :try_start_d
    invoke-virtual {v9}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_9

    .line 346
    .line 347
    .line 348
    goto :goto_e

    .line 349
    :catch_9
    move-exception v0

    .line 350
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 351
    .line 352
    .line 353
    :cond_b
    :goto_e
    if-eqz v11, :cond_c

    .line 354
    .line 355
    :try_start_e
    invoke-virtual {v11}, Ljava/io/FileOutputStream;->close()V
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_a

    .line 356
    .line 357
    .line 358
    goto :goto_f

    .line 359
    :catch_a
    move-exception v0

    .line 360
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 361
    .line 362
    .line 363
    :cond_c
    :goto_f
    if-eqz v10, :cond_d

    .line 364
    .line 365
    :try_start_f
    invoke-virtual {v10}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_b

    .line 366
    .line 367
    .line 368
    goto :goto_10

    .line 369
    :catch_b
    move-exception v0

    .line 370
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 371
    .line 372
    .line 373
    :cond_d
    :goto_10
    throw v1
.end method


# virtual methods
.method public В(Lׅ/q;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p2}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-static {p2}, Lcom/auris/audioplayer/jni/NativeUtils;->native_file_exists(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 p1, 0x1

    .line 13
    return p1
.end method
