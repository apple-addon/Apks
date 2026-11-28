.class public final Lׅ/zz;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final y:[Ljava/lang/String;


# instance fields
.field public final A:Ljava/lang/Object;

.field public B:Z

.field public X:[Ljava/lang/Object;

.field public x:Ljava/lang/Object;

.field public final А:Ljava/lang/Object;

.field public В:Ljava/lang/String;

.field public Х:Ljava/lang/Object;

.field public х:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "eq_presets._id"

    .line 2
    .line 3
    const-string v1, "parametric"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lׅ/zz;->y:[Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/bf1;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lׅ/zz;->А:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Lׅ/zz;->A:Ljava/lang/Object;

    .line 4
    const-string v6, ""

    const-string v7, ""

    const-string v0, ""

    const-string v1, ""

    const-string v2, ""

    const-string v3, ""

    const-string v4, ""

    const-string v5, ""

    filled-new-array/range {v0 .. v7}, [Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lׅ/zz;->X:[Ljava/lang/Object;

    const/4 p1, 0x0

    .line 5
    new-array p1, p1, [Ljava/lang/String;

    iput-object p1, p0, Lׅ/zz;->x:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/res/AssetManager;Ljava/util/concurrent/Executor;Lׅ/z71;Ljava/lang/String;Ljava/io/File;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lׅ/zz;->B:Z

    .line 8
    iput-object p2, p0, Lׅ/zz;->А:Ljava/lang/Object;

    .line 9
    iput-object p3, p0, Lׅ/zz;->A:Ljava/lang/Object;

    .line 10
    iput-object p4, p0, Lׅ/zz;->В:Ljava/lang/String;

    .line 11
    iput-object p5, p0, Lׅ/zz;->Х:Ljava/lang/Object;

    .line 12
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x18

    const/4 p3, 0x0

    if-ge p1, p2, :cond_0

    goto :goto_0

    :cond_0
    const/16 p2, 0x1f

    if-lt p1, p2, :cond_1

    .line 13
    sget-object p3, Lׅ/s21;->x:[B

    goto :goto_0

    :cond_1
    packed-switch p1, :pswitch_data_0

    goto :goto_0

    .line 14
    :pswitch_0
    sget-object p3, Lׅ/s21;->y:[B

    goto :goto_0

    .line 15
    :pswitch_1
    sget-object p3, Lׅ/s21;->у:[B

    goto :goto_0

    .line 16
    :pswitch_2
    sget-object p3, Lׅ/s21;->К:[B

    goto :goto_0

    .line 17
    :pswitch_3
    sget-object p3, Lׅ/s21;->K:[B

    .line 18
    :goto_0
    iput-object p3, p0, Lׅ/zz;->х:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x18
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public A(ILjava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/zz;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lׅ/bf1;

    .line 8
    .line 9
    const-string v3, "(bind_to_wired=? OR bind_to_speaker=? OR bind_to_bt=? OR bind_to_usb=? OR bind_to_cc=? OR bind_to_other=?) AND eq_preset_devices._id IS NULL OR (device_address=? AND device=?)"

    .line 10
    .line 11
    const-string v4, "=1 AND (bind_to_wired=1 OR bind_to_speaker=1 OR bind_to_bt=1 OR bind_to_usb=1 OR bind_to_cc=1 OR bind_to_other=1)"

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    const/4 v7, 0x0

    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    :try_start_0
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v8

    .line 21
    if-nez v8, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v8, 0x0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const/4 v8, 0x1

    .line 27
    :goto_1
    const/4 v9, 0x5

    .line 28
    const/4 v10, 0x4

    .line 29
    const/4 v11, 0x3

    .line 30
    const/4 v12, 0x2

    .line 31
    if-nez v8, :cond_2

    .line 32
    .line 33
    :goto_2
    move-object v13, v7

    .line 34
    goto :goto_3

    .line 35
    :cond_2
    if-eqz v1, :cond_8

    .line 36
    .line 37
    if-eq v1, v6, :cond_7

    .line 38
    .line 39
    if-eq v1, v12, :cond_6

    .line 40
    .line 41
    if-eq v1, v11, :cond_5

    .line 42
    .line 43
    if-eq v1, v10, :cond_4

    .line 44
    .line 45
    if-eq v1, v9, :cond_3

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    const-string v13, "bind_to_cc"

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_4
    const-string v13, "bind_to_other"

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_5
    const-string v13, "bind_to_usb"

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_6
    const-string v13, "bind_to_bt"

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_7
    const-string v13, "bind_to_speaker"

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_8
    const-string v13, "bind_to_wired"

    .line 64
    .line 65
    :goto_3
    if-eqz p2, :cond_9

    .line 66
    .line 67
    if-nez v8, :cond_9

    .line 68
    .line 69
    iget-object v14, v0, Lׅ/zz;->X:[Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v14, [Ljava/lang/String;

    .line 72
    .line 73
    iget-object v15, v0, Lׅ/zz;->Х:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v15, Landroid/database/sqlite/SQLiteCursor;

    .line 76
    .line 77
    const/16 v16, 0x6

    .line 78
    .line 79
    aput-object p2, v14, v16

    .line 80
    .line 81
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v16

    .line 85
    const/16 v17, 0x7

    .line 86
    .line 87
    aput-object v16, v14, v17

    .line 88
    .line 89
    :goto_4
    const/16 v16, 0x0

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_9
    if-nez v13, :cond_a

    .line 93
    .line 94
    goto/16 :goto_f

    .line 95
    .line 96
    :cond_a
    iget-object v14, v0, Lׅ/zz;->В:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {v13, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v14

    .line 102
    if-nez v14, :cond_b

    .line 103
    .line 104
    iget-object v14, v0, Lׅ/zz;->х:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v14, Landroid/database/sqlite/SQLiteCursor;

    .line 107
    .line 108
    invoke-static {v14}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 109
    .line 110
    .line 111
    iput-object v7, v0, Lׅ/zz;->х:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object v7, v0, Lׅ/zz;->В:Ljava/lang/String;

    .line 114
    .line 115
    :cond_b
    iget-object v14, v0, Lׅ/zz;->x:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v14, [Ljava/lang/String;

    .line 118
    .line 119
    iget-object v15, v0, Lׅ/zz;->х:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v15, Landroid/database/sqlite/SQLiteCursor;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :goto_5
    const-string v5, "1"

    .line 125
    .line 126
    if-nez v8, :cond_12

    .line 127
    .line 128
    const-string v17, "-1"

    .line 129
    .line 130
    if-nez v1, :cond_c

    .line 131
    .line 132
    move-object/from16 v18, v5

    .line 133
    .line 134
    goto :goto_6

    .line 135
    :cond_c
    move-object/from16 v18, v17

    .line 136
    .line 137
    :goto_6
    :try_start_1
    aput-object v18, v14, v16

    .line 138
    .line 139
    if-ne v1, v6, :cond_d

    .line 140
    .line 141
    move-object/from16 v16, v5

    .line 142
    .line 143
    goto :goto_7

    .line 144
    :cond_d
    move-object/from16 v16, v17

    .line 145
    .line 146
    :goto_7
    aput-object v16, v14, v6

    .line 147
    .line 148
    if-ne v1, v12, :cond_e

    .line 149
    .line 150
    move-object v6, v5

    .line 151
    goto :goto_8

    .line 152
    :cond_e
    move-object/from16 v6, v17

    .line 153
    .line 154
    :goto_8
    aput-object v6, v14, v12

    .line 155
    .line 156
    if-ne v1, v11, :cond_f

    .line 157
    .line 158
    move-object v6, v5

    .line 159
    goto :goto_9

    .line 160
    :cond_f
    move-object/from16 v6, v17

    .line 161
    .line 162
    :goto_9
    aput-object v6, v14, v11

    .line 163
    .line 164
    if-ne v1, v9, :cond_10

    .line 165
    .line 166
    move-object v6, v5

    .line 167
    goto :goto_a

    .line 168
    :cond_10
    move-object/from16 v6, v17

    .line 169
    .line 170
    :goto_a
    aput-object v6, v14, v10

    .line 171
    .line 172
    if-ne v1, v10, :cond_11

    .line 173
    .line 174
    move-object/from16 v17, v5

    .line 175
    .line 176
    :cond_11
    aput-object v17, v14, v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 177
    .line 178
    :cond_12
    if-eqz v15, :cond_15

    .line 179
    .line 180
    :try_start_2
    invoke-virtual {v15}, Landroid/database/AbstractCursor;->isClosed()Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-nez v1, :cond_13

    .line 185
    .line 186
    invoke-virtual {v15, v14}, Landroid/database/sqlite/SQLiteCursor;->setSelectionArguments([Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteCursor;->requery()Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-eqz v1, :cond_13

    .line 194
    .line 195
    invoke-virtual {v15}, Landroid/database/AbstractCursor;->isClosed()Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-nez v1, :cond_13

    .line 200
    .line 201
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteCursor;->getCount()I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 202
    .line 203
    .line 204
    return-object v15

    .line 205
    :catchall_0
    :cond_13
    :try_start_3
    invoke-static {v15}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 206
    .line 207
    .line 208
    if-nez v8, :cond_14

    .line 209
    .line 210
    iput-object v7, v0, Lׅ/zz;->Х:Ljava/lang/Object;

    .line 211
    .line 212
    goto :goto_b

    .line 213
    :cond_14
    iput-object v7, v0, Lׅ/zz;->х:Ljava/lang/Object;

    .line 214
    .line 215
    iput-object v7, v0, Lׅ/zz;->В:Ljava/lang/String;

    .line 216
    .line 217
    :cond_15
    :goto_b
    new-instance v1, Ljava/lang/StringBuilder;

    .line 218
    .line 219
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 220
    .line 221
    .line 222
    if-eqz v8, :cond_16

    .line 223
    .line 224
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    move-object/from16 v21, v7

    .line 239
    .line 240
    :goto_c
    move-object/from16 v17, v2

    .line 241
    .line 242
    goto :goto_d

    .line 243
    :cond_16
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v2}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    const-string v3, "with_devices"

    .line 259
    .line 260
    invoke-virtual {v2, v3, v5}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    const-string v3, "eq_preset_devices._id DESC LIMIT 100"

    .line 269
    .line 270
    move-object/from16 v21, v3

    .line 271
    .line 272
    goto :goto_c

    .line 273
    :goto_d
    iget-object v2, v0, Lׅ/zz;->А:Ljava/lang/Object;

    .line 274
    .line 275
    check-cast v2, Landroid/content/Context;

    .line 276
    .line 277
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    const-string v3, "__RestProvider"

    .line 282
    .line 283
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    const-string v3, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.RestProvider"

    .line 288
    .line 289
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    move-object/from16 v16, v2

    .line 293
    .line 294
    check-cast v16, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 295
    .line 296
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v19

    .line 300
    const/16 v22, 0x0

    .line 301
    .line 302
    move-object/from16 v18, p3

    .line 303
    .line 304
    move-object/from16 v20, v14

    .line 305
    .line 306
    invoke-virtual/range {v16 .. v22}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    instance-of v2, v1, Landroid/database/sqlite/SQLiteCursor;

    .line 311
    .line 312
    if-eqz v2, :cond_18

    .line 313
    .line 314
    move-object v2, v1

    .line 315
    check-cast v2, Landroid/database/sqlite/SQLiteCursor;

    .line 316
    .line 317
    invoke-virtual {v2}, Landroid/database/AbstractCursor;->isClosed()Z

    .line 318
    .line 319
    .line 320
    move-result v2

    .line 321
    if-nez v2, :cond_18

    .line 322
    .line 323
    iget-boolean v2, v0, Lׅ/zz;->B:Z

    .line 324
    .line 325
    if-nez v2, :cond_18

    .line 326
    .line 327
    if-nez v8, :cond_17

    .line 328
    .line 329
    iget-object v2, v0, Lׅ/zz;->Х:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast v2, Landroid/database/sqlite/SQLiteCursor;

    .line 332
    .line 333
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    if-nez v2, :cond_18

    .line 338
    .line 339
    iget-object v2, v0, Lׅ/zz;->Х:Ljava/lang/Object;

    .line 340
    .line 341
    check-cast v2, Landroid/database/sqlite/SQLiteCursor;

    .line 342
    .line 343
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 344
    .line 345
    .line 346
    move-object v2, v1

    .line 347
    check-cast v2, Landroid/database/sqlite/SQLiteCursor;

    .line 348
    .line 349
    iput-object v2, v0, Lׅ/zz;->Х:Ljava/lang/Object;

    .line 350
    .line 351
    goto :goto_e

    .line 352
    :cond_17
    iget-object v2, v0, Lׅ/zz;->х:Ljava/lang/Object;

    .line 353
    .line 354
    check-cast v2, Landroid/database/sqlite/SQLiteCursor;

    .line 355
    .line 356
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    if-nez v2, :cond_18

    .line 361
    .line 362
    iget-object v2, v0, Lׅ/zz;->х:Ljava/lang/Object;

    .line 363
    .line 364
    check-cast v2, Landroid/database/sqlite/SQLiteCursor;

    .line 365
    .line 366
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 367
    .line 368
    .line 369
    move-object v2, v1

    .line 370
    check-cast v2, Landroid/database/sqlite/SQLiteCursor;

    .line 371
    .line 372
    iput-object v2, v0, Lׅ/zz;->х:Ljava/lang/Object;

    .line 373
    .line 374
    iput-object v13, v0, Lׅ/zz;->В:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 375
    .line 376
    :cond_18
    :goto_e
    return-object v1

    .line 377
    :catchall_1
    :goto_f
    return-object v7
.end method

.method public B(Ljava/lang/String;IZ)J
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lׅ/zz;->y:[Ljava/lang/String;

    .line 3
    .line 4
    invoke-virtual {p0, p2, p1, v1}, Lׅ/zz;->A(ILjava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v0, p3}, Lׅ/mr;->с(Landroid/database/Cursor;Z)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_2

    .line 17
    :cond_0
    const-wide/16 p1, 0x0

    .line 18
    .line 19
    :goto_0
    if-eqz v0, :cond_3

    .line 20
    .line 21
    iget-object p3, p0, Lׅ/zz;->х:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p3, Landroid/database/sqlite/SQLiteCursor;

    .line 24
    .line 25
    if-eq v0, p3, :cond_2

    .line 26
    .line 27
    iget-object p3, p0, Lׅ/zz;->Х:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p3, Landroid/database/sqlite/SQLiteCursor;

    .line 30
    .line 31
    if-ne v0, p3, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 35
    .line 36
    .line 37
    return-wide p1

    .line 38
    :cond_2
    :goto_1
    check-cast v0, Landroid/database/sqlite/SQLiteCursor;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteCursor;->deactivate()V

    .line 41
    .line 42
    .line 43
    :cond_3
    return-wide p1

    .line 44
    :goto_2
    if-eqz v0, :cond_6

    .line 45
    .line 46
    iget-object p2, p0, Lׅ/zz;->х:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p2, Landroid/database/sqlite/SQLiteCursor;

    .line 49
    .line 50
    if-eq v0, p2, :cond_5

    .line 51
    .line 52
    iget-object p2, p0, Lׅ/zz;->Х:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p2, Landroid/database/sqlite/SQLiteCursor;

    .line 55
    .line 56
    if-ne v0, p2, :cond_4

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_4
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 60
    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_5
    :goto_3
    check-cast v0, Landroid/database/sqlite/SQLiteCursor;

    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteCursor;->deactivate()V

    .line 66
    .line 67
    .line 68
    :cond_6
    :goto_4
    throw p1
.end method

.method public А(ILjava/io/Serializable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/zz;->А:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    new-instance v1, Lׅ/v9;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v1, p1, v2, p0, p2}, Lׅ/v9;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public В(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/io/FileInputStream;
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p1, p2}, Landroid/content/res/AssetManager;->openFd(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->createInputStream()Ljava/io/FileInputStream;

    .line 6
    .line 7
    .line 8
    move-result-object p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p1

    .line 10
    :catch_0
    move-exception p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const-string p2, "compressed"

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, Lׅ/zz;->A:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Lׅ/z71;

    .line 28
    .line 29
    invoke-interface {p1}, Lׅ/z71;->y()V

    .line 30
    .line 31
    .line 32
    :cond_0
    const/4 p1, 0x0

    .line 33
    return-object p1
.end method
