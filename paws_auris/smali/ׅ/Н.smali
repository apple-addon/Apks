.class public final synthetic Lׅ/Н;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/Н;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/Н;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/Н;->B:I

    .line 4
    .line 5
    const/4 v4, 0x6

    .line 6
    const/4 v5, 0x4

    .line 7
    const/4 v6, 0x3

    .line 8
    const/4 v7, 0x2

    .line 9
    const/4 v8, 0x1

    .line 10
    const/4 v9, 0x0

    .line 11
    const/4 v10, 0x0

    .line 12
    packed-switch v0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Landroidx/fragment/app/B;

    .line 18
    .line 19
    iget-object v2, v0, Landroidx/fragment/app/B;->n1:Lׅ/z80;

    .line 20
    .line 21
    iget-object v3, v0, Landroidx/fragment/app/B;->о:Landroid/os/Bundle;

    .line 22
    .line 23
    iget-object v2, v2, Lׅ/z80;->y:Lׅ/vb1;

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Lׅ/vb1;->Н(Landroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    iput-object v9, v0, Landroidx/fragment/app/B;->о:Landroid/os/Bundle;

    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_0
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 32
    .line 33
    move-object v2, v0

    .line 34
    check-cast v2, Lׅ/q60;

    .line 35
    .line 36
    const-string v0, "fetchFonts result is not OK. ("

    .line 37
    .line 38
    iget-object v3, v2, Lׅ/q60;->x:Ljava/lang/Object;

    .line 39
    .line 40
    monitor-enter v3

    .line 41
    :try_start_0
    iget-object v4, v2, Lׅ/q60;->Р:Lׅ/cy0;

    .line 42
    .line 43
    if-nez v4, :cond_0

    .line 44
    .line 45
    monitor-exit v3

    .line 46
    goto/16 :goto_6

    .line 47
    .line 48
    :catchall_0
    move-exception v0

    .line 49
    goto/16 :goto_8

    .line 50
    .line 51
    :cond_0
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    :try_start_1
    invoke-virtual {v2}, Lׅ/q60;->A()Lׅ/b70;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    iget v4, v3, Lׅ/b70;->Х:I

    .line 57
    .line 58
    if-ne v4, v7, :cond_1

    .line 59
    .line 60
    iget-object v5, v2, Lׅ/q60;->x:Ljava/lang/Object;

    .line 61
    .line 62
    monitor-enter v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 63
    :try_start_2
    monitor-exit v5

    .line 64
    goto :goto_0

    .line 65
    :catchall_1
    move-exception v0

    .line 66
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 67
    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 68
    :catchall_2
    move-exception v0

    .line 69
    goto/16 :goto_4

    .line 70
    .line 71
    :cond_1
    :goto_0
    if-nez v4, :cond_4

    .line 72
    .line 73
    :try_start_4
    const-string v0, "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"

    .line 74
    .line 75
    sget v4, Lׅ/q22;->В:I

    .line 76
    .line 77
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, v2, Lׅ/q60;->X:Lׅ/dc0;

    .line 81
    .line 82
    iget-object v4, v2, Lׅ/q60;->B:Landroid/content/Context;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    new-array v0, v8, [Lׅ/b70;

    .line 88
    .line 89
    aput-object v3, v0, v10

    .line 90
    .line 91
    sget-object v5, Lׅ/k42;->В:Lׅ/b02;

    .line 92
    .line 93
    const-string v5, "TypefaceCompat.createFromFontInfo"

    .line 94
    .line 95
    invoke-static {v5}, Lׅ/b02;->А(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 96
    .line 97
    .line 98
    :try_start_5
    sget-object v5, Lׅ/k42;->В:Lׅ/b02;

    .line 99
    .line 100
    invoke-virtual {v5, v4, v0, v10}, Lׅ/b02;->х(Landroid/content/Context;[Lׅ/b70;I)Landroid/graphics/Typeface;

    .line 101
    .line 102
    .line 103
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_6

    .line 104
    :try_start_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 105
    .line 106
    .line 107
    iget-object v4, v2, Lׅ/q60;->B:Landroid/content/Context;

    .line 108
    .line 109
    iget-object v3, v3, Lׅ/b70;->В:Landroid/net/Uri;

    .line 110
    .line 111
    invoke-static {v4, v3}, Lׅ/k02;->Х(Landroid/content/Context;Landroid/net/Uri;)Ljava/nio/MappedByteBuffer;

    .line 112
    .line 113
    .line 114
    move-result-object v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 115
    if-eqz v3, :cond_3

    .line 116
    .line 117
    if-eqz v0, :cond_3

    .line 118
    .line 119
    :try_start_7
    const-string v4, "EmojiCompat.MetadataRepo.create"

    .line 120
    .line 121
    invoke-static {v4}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    new-instance v4, Lׅ/s11;

    .line 125
    .line 126
    invoke-static {v3}, Lׅ/cm2;->j(Ljava/nio/MappedByteBuffer;)Lׅ/qu0;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-direct {v4, v0, v3}, Lׅ/s11;-><init>(Landroid/graphics/Typeface;Lׅ/qu0;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 131
    .line 132
    .line 133
    :try_start_8
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 134
    .line 135
    .line 136
    :try_start_9
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 137
    .line 138
    .line 139
    iget-object v3, v2, Lׅ/q60;->x:Ljava/lang/Object;

    .line 140
    .line 141
    monitor-enter v3
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 142
    :try_start_a
    iget-object v0, v2, Lׅ/q60;->Р:Lׅ/cy0;

    .line 143
    .line 144
    if-eqz v0, :cond_2

    .line 145
    .line 146
    invoke-virtual {v0, v4}, Lׅ/cy0;->k(Lׅ/s11;)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :catchall_3
    move-exception v0

    .line 151
    goto :goto_2

    .line 152
    :cond_2
    :goto_1
    monitor-exit v3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 153
    :try_start_b
    invoke-virtual {v2}, Lׅ/q60;->В()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 154
    .line 155
    .line 156
    goto :goto_6

    .line 157
    :goto_2
    :try_start_c
    monitor-exit v3
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 158
    :try_start_d
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 159
    :catchall_4
    move-exception v0

    .line 160
    :try_start_e
    sget v3, Lׅ/q22;->В:I

    .line 161
    .line 162
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 163
    .line 164
    .line 165
    throw v0

    .line 166
    :cond_3
    new-instance v0, Ljava/lang/RuntimeException;

    .line 167
    .line 168
    const-string v3, "Unable to open file."

    .line 169
    .line 170
    invoke-direct {v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw v0

    .line 174
    :catchall_5
    move-exception v0

    .line 175
    goto :goto_3

    .line 176
    :catchall_6
    move-exception v0

    .line 177
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 178
    .line 179
    .line 180
    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_5

    .line 181
    :goto_3
    :try_start_f
    sget v3, Lׅ/q22;->В:I

    .line 182
    .line 183
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 184
    .line 185
    .line 186
    throw v0

    .line 187
    :cond_4
    new-instance v3, Ljava/lang/RuntimeException;

    .line 188
    .line 189
    new-instance v5, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    const-string v0, ")"

    .line 198
    .line 199
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    throw v3
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    .line 210
    :goto_4
    iget-object v4, v2, Lׅ/q60;->x:Ljava/lang/Object;

    .line 211
    .line 212
    monitor-enter v4

    .line 213
    :try_start_10
    iget-object v3, v2, Lׅ/q60;->Р:Lׅ/cy0;

    .line 214
    .line 215
    if-eqz v3, :cond_5

    .line 216
    .line 217
    invoke-virtual {v3, v0}, Lׅ/cy0;->h(Ljava/lang/Throwable;)V

    .line 218
    .line 219
    .line 220
    goto :goto_5

    .line 221
    :catchall_7
    move-exception v0

    .line 222
    goto :goto_7

    .line 223
    :cond_5
    :goto_5
    monitor-exit v4
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 224
    invoke-virtual {v2}, Lׅ/q60;->В()V

    .line 225
    .line 226
    .line 227
    :goto_6
    return-void

    .line 228
    :goto_7
    :try_start_11
    monitor-exit v4
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_7

    .line 229
    throw v0

    .line 230
    :goto_8
    :try_start_12
    monitor-exit v3
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    .line 231
    throw v0

    .line 232
    :pswitch_1
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast v0, Lcom/auris/widget/base/FastTextView;

    .line 235
    .line 236
    sget-boolean v2, Lcom/auris/widget/base/FastTextView;->r0:Z

    .line 237
    .line 238
    invoke-virtual {v0}, Lcom/auris/widget/base/FastTextView;->requestLayout()V

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    :pswitch_2
    const-string v0, "ExporterHelper"

    .line 243
    .line 244
    iget-object v8, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast v8, Lׅ/tx1;

    .line 247
    .line 248
    const-wide/16 v11, 0x190

    .line 249
    .line 250
    invoke-static {v11, v12}, Ljava/lang/Thread;->sleep(J)V

    .line 251
    .line 252
    .line 253
    iget-object v11, v8, Lׅ/tx1;->B:Landroid/os/Handler;

    .line 254
    .line 255
    iget-object v12, v8, Lׅ/tx1;->В:Landroid/content/Context;

    .line 256
    .line 257
    invoke-virtual {v12}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 258
    .line 259
    .line 260
    move-result-object v12

    .line 261
    const-string v13, "__RestProvider"

    .line 262
    .line 263
    invoke-virtual {v12, v13}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v12

    .line 267
    invoke-static {v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    move-object v13, v12

    .line 271
    check-cast v13, Lcom/auris/audioplayer/rest/RestProvider;

    .line 272
    .line 273
    invoke-virtual {v13}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 274
    .line 275
    .line 276
    move-result-object v12

    .line 277
    invoke-static {v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v13}, Lcom/auris/audioplayer/rest/RestProvider;->B()Lׅ/mg1;

    .line 281
    .line 282
    .line 283
    move-result-object v14

    .line 284
    invoke-virtual {v14}, Lׅ/mg1;->getEqPresets()Lׅ/mf1;

    .line 285
    .line 286
    .line 287
    move-result-object v14

    .line 288
    invoke-virtual {v14}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 289
    .line 290
    .line 291
    move-result-object v14

    .line 292
    invoke-virtual {v14}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 293
    .line 294
    .line 295
    move-result-object v14

    .line 296
    const-string v15, "exportableOnly"

    .line 297
    .line 298
    const-string v7, "1"

    .line 299
    .line 300
    invoke-virtual {v14, v15, v7}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 301
    .line 302
    .line 303
    move-result-object v7

    .line 304
    invoke-virtual {v7}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 305
    .line 306
    .line 307
    move-result-object v14

    .line 308
    const-string v7, "COUNT(_id)"

    .line 309
    .line 310
    filled-new-array {v7}, [Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v15

    .line 314
    const/16 v18, 0x0

    .line 315
    .line 316
    const/16 v19, 0x0

    .line 317
    .line 318
    const/16 v16, 0x0

    .line 319
    .line 320
    const/16 v17, 0x0

    .line 321
    .line 322
    invoke-virtual/range {v13 .. v19}, Lcom/auris/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 323
    .line 324
    .line 325
    move-result-object v7

    .line 326
    if-eqz v7, :cond_7

    .line 327
    .line 328
    :try_start_13
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 329
    .line 330
    .line 331
    move-result v13

    .line 332
    if-eqz v13, :cond_6

    .line 333
    .line 334
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 335
    .line 336
    .line 337
    move-result v13
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_8

    .line 338
    goto :goto_9

    .line 339
    :catchall_8
    move-exception v0

    .line 340
    move-object v2, v0

    .line 341
    goto :goto_a

    .line 342
    :cond_6
    const/4 v13, 0x0

    .line 343
    :goto_9
    invoke-interface {v7}, Ljava/io/Closeable;->close()V

    .line 344
    .line 345
    .line 346
    goto :goto_b

    .line 347
    :goto_a
    :try_start_14
    throw v2
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_9

    .line 348
    :catchall_9
    move-exception v0

    .line 349
    invoke-static {v7, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 350
    .line 351
    .line 352
    throw v0

    .line 353
    :cond_7
    const/4 v13, 0x0

    .line 354
    :goto_b
    const-string v7, "SELECT COUNT(_id) FROM reverb_presets"

    .line 355
    .line 356
    const-wide/16 v14, 0x0

    .line 357
    .line 358
    invoke-static {v0, v12, v7, v14, v15}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 359
    .line 360
    .line 361
    move-result-wide v2

    .line 362
    long-to-int v3, v2

    .line 363
    invoke-virtual {v11, v5, v13, v3, v8}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-virtual {v11, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 368
    .line 369
    .line 370
    const-string v2, "SELECT COUNT(_id) FROM playlists"

    .line 371
    .line 372
    invoke-static {v0, v12, v2, v14, v15}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 373
    .line 374
    .line 375
    move-result-wide v2

    .line 376
    long-to-int v3, v2

    .line 377
    const-string v2, "SELECT COUNT(_id) FROM folder_files WHERE file_type=23"

    .line 378
    .line 379
    invoke-static {v0, v12, v2, v14, v15}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 380
    .line 381
    .line 382
    move-result-wide v9

    .line 383
    long-to-int v2, v9

    .line 384
    invoke-virtual {v11, v6, v3, v2, v8}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    invoke-virtual {v11, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 389
    .line 390
    .line 391
    const-string v2, "SELECT COUNT(_id) FROM bookmarks"

    .line 392
    .line 393
    invoke-static {v0, v12, v2, v14, v15}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 394
    .line 395
    .line 396
    move-result-wide v2

    .line 397
    long-to-int v3, v2

    .line 398
    const-string v2, "SELECT COUNT(_id) FROM folder_files"

    .line 399
    .line 400
    invoke-static {v0, v12, v2, v14, v15}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 401
    .line 402
    .line 403
    move-result-wide v9

    .line 404
    long-to-int v2, v9

    .line 405
    invoke-virtual {v11, v4, v2, v3, v8}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    invoke-virtual {v11, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 410
    .line 411
    .line 412
    const-string v2, "SELECT (SELECT COUNT(_id) FROM folders WHERE keep_track_pos!=0 OR keep_list_pos!=0) + (SELECT COUNT(_id) FROM playlists WHERE keep_track_pos!=0 OR keep_list_pos!=0)"

    .line 413
    .line 414
    invoke-static {v0, v12, v2, v14, v15}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 415
    .line 416
    .line 417
    move-result-wide v2

    .line 418
    long-to-int v0, v2

    .line 419
    const/4 v2, 0x7

    .line 420
    const/4 v13, 0x0

    .line 421
    invoke-virtual {v11, v2, v0, v13, v8}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-virtual {v11, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 426
    .line 427
    .line 428
    const-wide/16 v2, 0x32

    .line 429
    .line 430
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 431
    .line 432
    .line 433
    new-instance v0, Lׅ/vb1;

    .line 434
    .line 435
    iget-object v6, v8, Lׅ/tx1;->В:Landroid/content/Context;

    .line 436
    .line 437
    invoke-direct {v0, v6, v4}, Lׅ/vb1;-><init>(Landroid/content/Context;I)V

    .line 438
    .line 439
    .line 440
    new-instance v4, Ljava/util/ArrayList;

    .line 441
    .line 442
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v0, v5, v4}, Lׅ/vb1;->p(ILjava/util/ArrayList;)V

    .line 446
    .line 447
    .line 448
    iget-object v0, v8, Lׅ/tx1;->B:Landroid/os/Handler;

    .line 449
    .line 450
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 451
    .line 452
    .line 453
    move-result v4

    .line 454
    const/4 v5, 0x5

    .line 455
    const/4 v13, 0x0

    .line 456
    invoke-virtual {v0, v5, v4, v13, v8}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 457
    .line 458
    .line 459
    move-result-object v4

    .line 460
    invoke-virtual {v0, v4}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 461
    .line 462
    .line 463
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 464
    .line 465
    .line 466
    iget-object v0, v8, Lׅ/tx1;->В:Landroid/content/Context;

    .line 467
    .line 468
    invoke-static {v0}, Lׅ/qq0;->о(Landroid/content/Context;)[Ljava/io/File;

    .line 469
    .line 470
    .line 471
    move-result-object v0

    .line 472
    iget-object v2, v8, Lׅ/tx1;->В:Landroid/content/Context;

    .line 473
    .line 474
    invoke-static {v2}, Lׅ/qq0;->o(Landroid/content/Context;)[Ljava/io/File;

    .line 475
    .line 476
    .line 477
    move-result-object v2

    .line 478
    invoke-static {v0, v2}, Lkotlin/collections/ArraysKt;->О([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    check-cast v0, [Ljava/io/File;

    .line 483
    .line 484
    sget-object v2, Lׅ/qq0;->A:[Ljava/lang/String;

    .line 485
    .line 486
    new-instance v3, Lׅ/sx1;

    .line 487
    .line 488
    invoke-direct {v3, v8, v2}, Lׅ/sx1;-><init>(Lׅ/tx1;[Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    :try_start_15
    array-length v2, v0

    .line 492
    const/4 v10, 0x0

    .line 493
    :goto_c
    if-ge v10, v2, :cond_8

    .line 494
    .line 495
    aget-object v4, v0, v10

    .line 496
    .line 497
    iget-boolean v5, v8, Lׅ/tx1;->А:Z

    .line 498
    .line 499
    if-nez v5, :cond_8

    .line 500
    .line 501
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v4

    .line 505
    invoke-virtual {v3, v4}, Lcom/auris/audioplayer/scanner/folder/DirScanner;->В(Ljava/lang/String;)V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 506
    .line 507
    .line 508
    add-int/lit8 v10, v10, 0x1

    .line 509
    .line 510
    goto :goto_c

    .line 511
    :catchall_a
    move-exception v0

    .line 512
    move-object v2, v0

    .line 513
    goto :goto_d

    .line 514
    :cond_8
    const/4 v7, 0x0

    .line 515
    invoke-static {v3, v7}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 516
    .line 517
    .line 518
    const-wide/16 v2, 0x64

    .line 519
    .line 520
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 521
    .line 522
    .line 523
    iget-object v0, v8, Lׅ/tx1;->B:Landroid/os/Handler;

    .line 524
    .line 525
    iget v2, v8, Lׅ/tx1;->A:I

    .line 526
    .line 527
    iget-wide v3, v8, Lׅ/tx1;->х:J

    .line 528
    .line 529
    const-wide/16 v5, 0x400

    .line 530
    .line 531
    div-long/2addr v3, v5

    .line 532
    long-to-int v4, v3

    .line 533
    const/4 v3, 0x2

    .line 534
    invoke-virtual {v0, v3, v2, v4, v8}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 535
    .line 536
    .line 537
    move-result-object v2

    .line 538
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 539
    .line 540
    .line 541
    return-void

    .line 542
    :goto_d
    :try_start_16
    throw v2
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 543
    :catchall_b
    move-exception v0

    .line 544
    invoke-static {v3, v2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 545
    .line 546
    .line 547
    throw v0

    .line 548
    :pswitch_3
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 549
    .line 550
    check-cast v0, Lcom/auris/audioplayer/dialogs/ExpiredActivity;

    .line 551
    .line 552
    sget v2, Lcom/auris/audioplayer/dialogs/ExpiredActivity;->g:I

    .line 553
    .line 554
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 555
    .line 556
    .line 557
    const v2, 0x7f0d015c

    .line 558
    .line 559
    .line 560
    invoke-static {v0, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 561
    .line 562
    .line 563
    move-result-object v3

    .line 564
    const/4 v7, 0x0

    .line 565
    const/4 v8, 0x0

    .line 566
    const/4 v4, 0x0

    .line 567
    const v5, 0xf0d0153

    .line 568
    .line 569
    .line 570
    const/4 v6, 0x0

    .line 571
    invoke-interface/range {v3 .. v8}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 572
    .line 573
    .line 574
    return-void

    .line 575
    :pswitch_4
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 576
    .line 577
    check-cast v0, Lcom/auris/widget/player/В;

    .line 578
    .line 579
    const/4 v13, 0x0

    .line 580
    iput-boolean v13, v0, Lcom/auris/widget/player/В;->c:Z

    .line 581
    .line 582
    return-void

    .line 583
    :pswitch_5
    const/4 v13, 0x0

    .line 584
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 585
    .line 586
    check-cast v0, Lcom/auris/widget/player/EqKnobsList;

    .line 587
    .line 588
    sget v2, Lcom/auris/widget/player/EqKnobsList;->Q:I

    .line 589
    .line 590
    invoke-virtual {v0, v13}, Lcom/auris/widget/player/EqKnobsList;->t0(Z)V

    .line 591
    .line 592
    .line 593
    return-void

    .line 594
    :pswitch_6
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 595
    .line 596
    check-cast v0, Lcom/auris/widget/base/EditText;

    .line 597
    .line 598
    sget v2, Lcom/auris/audioplayer/preference/EditTextPreference;->р:I

    .line 599
    .line 600
    invoke-virtual {v0}, Landroid/widget/EditText;->selectAll()V

    .line 601
    .line 602
    .line 603
    return-void

    .line 604
    :pswitch_7
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 605
    .line 606
    check-cast v0, Lcom/auris/audioplayer/preference/EditButtonsRedirPref;

    .line 607
    .line 608
    sget v2, Lcom/auris/audioplayer/preference/EditButtonsRedirPref;->j:I

    .line 609
    .line 610
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 611
    .line 612
    .line 613
    move-result-object v2

    .line 614
    iget v0, v0, Lcom/auris/audioplayer/preference/EditButtonsRedirPref;->i:I

    .line 615
    .line 616
    invoke-static {v2, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    const v2, 0x7f0d0529

    .line 621
    .line 622
    .line 623
    const/4 v7, 0x0

    .line 624
    const/4 v13, 0x0

    .line 625
    invoke-interface {v0, v2, v13, v13, v7}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 626
    .line 627
    .line 628
    return-void

    .line 629
    :pswitch_8
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 630
    .line 631
    check-cast v0, Ljava/util/ArrayList;

    .line 632
    .line 633
    invoke-static {v5, v0}, Lׅ/n80;->В(ILjava/util/ArrayList;)V

    .line 634
    .line 635
    .line 636
    return-void

    .line 637
    :pswitch_9
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 638
    .line 639
    check-cast v0, Lׅ/p71;

    .line 640
    .line 641
    sget-object v2, Lׅ/q71;->B:Lׅ/q71;

    .line 642
    .line 643
    invoke-interface {v0, v2}, Lׅ/p71;->А(Lׅ/q71;)V

    .line 644
    .line 645
    .line 646
    return-void

    .line 647
    :pswitch_a
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 648
    .line 649
    check-cast v0, Landroid/database/sqlite/SQLiteDatabase;

    .line 650
    .line 651
    :try_start_17
    const-string v2, "known_devices"

    .line 652
    .line 653
    const/4 v7, 0x0

    .line 654
    invoke-virtual {v0, v2, v7, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_c

    .line 655
    .line 656
    .line 657
    goto :goto_e

    .line 658
    :catchall_c
    move-exception v0

    .line 659
    const-string v2, "ConnectedDevicePresetHelper"

    .line 660
    .line 661
    const-string v3, ""

    .line 662
    .line 663
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 664
    .line 665
    .line 666
    :goto_e
    return-void

    .line 667
    :pswitch_b
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 668
    .line 669
    check-cast v0, Lׅ/bo;

    .line 670
    .line 671
    invoke-static {v0}, Lׅ/bo;->В(Lׅ/bo;)V

    .line 672
    .line 673
    .line 674
    return-void

    .line 675
    :pswitch_c
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 676
    .line 677
    check-cast v0, Lׅ/yn;

    .line 678
    .line 679
    iget-object v2, v0, Lׅ/yn;->A:Ljava/lang/Runnable;

    .line 680
    .line 681
    if-eqz v2, :cond_9

    .line 682
    .line 683
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    .line 684
    .line 685
    .line 686
    const/4 v7, 0x0

    .line 687
    iput-object v7, v0, Lׅ/yn;->A:Ljava/lang/Runnable;

    .line 688
    .line 689
    :cond_9
    return-void

    .line 690
    :pswitch_d
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 691
    .line 692
    check-cast v0, Lׅ/ao;

    .line 693
    .line 694
    invoke-virtual {v0}, Lׅ/ao;->invalidateMenu()V

    .line 695
    .line 696
    .line 697
    return-void

    .line 698
    :pswitch_e
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 699
    .line 700
    check-cast v0, Lׅ/dk;

    .line 701
    .line 702
    iget-object v0, v0, Lׅ/dk;->f:Lcom/auris/audioplayer/output/cc/CcPluginService;

    .line 703
    .line 704
    iget-object v2, v0, Lcom/auris/audioplayer/output/cc/CcPluginService;->о:Lcom/auris/widget/MsgBus;

    .line 705
    .line 706
    const/4 v6, 0x0

    .line 707
    const-string v7, "CcPluginService onClose"

    .line 708
    .line 709
    const/4 v3, 0x0

    .line 710
    const v4, 0x7f0d00cc

    .line 711
    .line 712
    .line 713
    const/4 v5, 0x0

    .line 714
    invoke-interface/range {v2 .. v7}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 715
    .line 716
    .line 717
    return-void

    .line 718
    :pswitch_f
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 719
    .line 720
    check-cast v0, Lcom/auris/audioplayer/preference/BuyUberPref;

    .line 721
    .line 722
    sget v2, Lcom/auris/audioplayer/preference/BuyUberPref;->l:I

    .line 723
    .line 724
    invoke-virtual {v0}, Lcom/auris/audioplayer/preference/BuyUberPref;->update()V

    .line 725
    .line 726
    .line 727
    return-void

    .line 728
    :pswitch_10
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 729
    .line 730
    check-cast v0, Lcom/auris/audioplayer/preference/BuyPrefBase;

    .line 731
    .line 732
    sget v2, Lcom/auris/audioplayer/preference/BuyPrefBase;->v:I

    .line 733
    .line 734
    invoke-virtual {v0}, Lcom/auris/audioplayer/preference/BuyPrefBase;->update()V

    .line 735
    .line 736
    .line 737
    return-void

    .line 738
    :pswitch_11
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 739
    .line 740
    check-cast v0, Lׅ/mi;

    .line 741
    .line 742
    invoke-virtual {v0}, Lׅ/mi;->A()V

    .line 743
    .line 744
    .line 745
    return-void

    .line 746
    :pswitch_12
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 747
    .line 748
    check-cast v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 749
    .line 750
    iget-object v2, v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 751
    .line 752
    iget-object v3, v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 753
    .line 754
    iget v3, v3, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 755
    .line 756
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 757
    .line 758
    .line 759
    move-result-object v2

    .line 760
    check-cast v2, Lׅ/da2;

    .line 761
    .line 762
    iget-object v3, v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Z:Landroidx/viewpager/widget/ViewPager;

    .line 763
    .line 764
    iget v3, v3, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 765
    .line 766
    invoke-virtual {v0, v3, v2}, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E(ILׅ/da2;)V

    .line 767
    .line 768
    .line 769
    iget-object v2, v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u:Landroid/os/Handler;

    .line 770
    .line 771
    iget-object v0, v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k0:Lׅ/wf;

    .line 772
    .line 773
    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 774
    .line 775
    .line 776
    const-wide/16 v3, 0x3e8

    .line 777
    .line 778
    invoke-virtual {v2, v0, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 779
    .line 780
    .line 781
    return-void

    .line 782
    :pswitch_13
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 783
    .line 784
    check-cast v0, Lׅ/te;

    .line 785
    .line 786
    iget-object v0, v0, Lׅ/te;->X:Lcom/auris/audioplayer/dialogs/BaseTagActivity;

    .line 787
    .line 788
    invoke-virtual {v0}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 789
    .line 790
    .line 791
    return-void

    .line 792
    :pswitch_14
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 793
    .line 794
    check-cast v0, Lcom/auris/audioplayer/preference/BaseRestoreFvPurchasePref;

    .line 795
    .line 796
    sget v2, Lcom/auris/audioplayer/preference/BaseRestoreFvPurchasePref;->l:I

    .line 797
    .line 798
    sget-boolean v2, Lׅ/vs;->о:Z

    .line 799
    .line 800
    if-eqz v2, :cond_a

    .line 801
    .line 802
    const/4 v13, 0x0

    .line 803
    invoke-virtual {v0, v13}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 804
    .line 805
    .line 806
    goto :goto_f

    .line 807
    :cond_a
    const/4 v13, 0x0

    .line 808
    invoke-virtual {v0, v13}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 809
    .line 810
    .line 811
    invoke-virtual {v0}, Lcom/auris/audioplayer/preference/BaseRestoreFvPurchasePref;->X()Z

    .line 812
    .line 813
    .line 814
    move-result v2

    .line 815
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 816
    .line 817
    .line 818
    :goto_f
    invoke-virtual {v0}, Lcom/auris/audioplayer/preference/RawTextPreference;->notifyChanged()V

    .line 819
    .line 820
    .line 821
    return-void

    .line 822
    :pswitch_15
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 823
    .line 824
    check-cast v0, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;

    .line 825
    .line 826
    sget v2, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;->l:I

    .line 827
    .line 828
    invoke-virtual {v0}, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;->X()Z

    .line 829
    .line 830
    .line 831
    move-result v2

    .line 832
    if-eqz v2, :cond_c

    .line 833
    .line 834
    sget-object v2, Lׅ/aj0;->H:Lׅ/pg0;

    .line 835
    .line 836
    iget v2, v2, Lׅ/qg0;->А:I

    .line 837
    .line 838
    const/16 v3, 0xe5

    .line 839
    .line 840
    if-lt v2, v3, :cond_b

    .line 841
    .line 842
    const/4 v10, 0x1

    .line 843
    goto :goto_10

    .line 844
    :cond_b
    const/4 v10, 0x0

    .line 845
    :goto_10
    xor-int/lit8 v2, v10, 0x1

    .line 846
    .line 847
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 848
    .line 849
    .line 850
    :cond_c
    return-void

    .line 851
    :pswitch_16
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 852
    .line 853
    check-cast v0, Lcom/auris/widget/app/AlertDialogActivity;

    .line 854
    .line 855
    invoke-virtual {v0}, Lcom/auris/widget/app/AlertDialogActivity;->collapseDialog()V

    .line 856
    .line 857
    .line 858
    return-void

    .line 859
    :pswitch_17
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 860
    .line 861
    check-cast v0, Lׅ/o3;

    .line 862
    .line 863
    iget-object v0, v0, Lׅ/o3;->В:[Lׅ/l3;

    .line 864
    .line 865
    array-length v2, v0

    .line 866
    const/4 v10, 0x0

    .line 867
    :goto_11
    if-ge v10, v2, :cond_d

    .line 868
    .line 869
    aget-object v3, v0, v10

    .line 870
    .line 871
    invoke-interface {v3}, Lׅ/l3;->A()Z

    .line 872
    .line 873
    .line 874
    add-int/lit8 v10, v10, 0x1

    .line 875
    .line 876
    goto :goto_11

    .line 877
    :cond_d
    return-void

    .line 878
    :pswitch_18
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 879
    .line 880
    move-object v2, v0

    .line 881
    check-cast v2, Landroid/app/Activity;

    .line 882
    .line 883
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 884
    .line 885
    .line 886
    move-result v0

    .line 887
    if-nez v0, :cond_17

    .line 888
    .line 889
    sget-object v3, Lׅ/r2;->X:Landroid/os/Handler;

    .line 890
    .line 891
    sget-object v0, Lׅ/r2;->Х:Ljava/lang/reflect/Method;

    .line 892
    .line 893
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 894
    .line 895
    const/16 v10, 0x1c

    .line 896
    .line 897
    if-lt v9, v10, :cond_e

    .line 898
    .line 899
    invoke-virtual {v2}, Landroid/app/Activity;->recreate()V

    .line 900
    .line 901
    .line 902
    goto/16 :goto_17

    .line 903
    .line 904
    :cond_e
    const/16 v10, 0x1b

    .line 905
    .line 906
    const/16 v11, 0x1a

    .line 907
    .line 908
    if-eq v9, v11, :cond_f

    .line 909
    .line 910
    if-ne v9, v10, :cond_10

    .line 911
    .line 912
    :cond_f
    if-nez v0, :cond_10

    .line 913
    .line 914
    goto/16 :goto_16

    .line 915
    .line 916
    :cond_10
    sget-object v12, Lׅ/r2;->х:Ljava/lang/reflect/Method;

    .line 917
    .line 918
    if-nez v12, :cond_11

    .line 919
    .line 920
    sget-object v12, Lׅ/r2;->A:Ljava/lang/reflect/Method;

    .line 921
    .line 922
    if-nez v12, :cond_11

    .line 923
    .line 924
    goto/16 :goto_16

    .line 925
    .line 926
    :cond_11
    :try_start_18
    sget-object v12, Lׅ/r2;->А:Ljava/lang/reflect/Field;

    .line 927
    .line 928
    invoke-virtual {v12, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 929
    .line 930
    .line 931
    move-result-object v12

    .line 932
    if-nez v12, :cond_12

    .line 933
    .line 934
    goto/16 :goto_16

    .line 935
    .line 936
    :cond_12
    sget-object v14, Lׅ/r2;->B:Ljava/lang/reflect/Field;

    .line 937
    .line 938
    invoke-virtual {v14, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 939
    .line 940
    .line 941
    move-result-object v14

    .line 942
    if-nez v14, :cond_13

    .line 943
    .line 944
    goto :goto_16

    .line 945
    :cond_13
    invoke-virtual {v2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 946
    .line 947
    .line 948
    move-result-object v15

    .line 949
    const/16 v18, 0x6

    .line 950
    .line 951
    new-instance v4, Lׅ/q2;

    .line 952
    .line 953
    invoke-direct {v4, v2}, Lׅ/q2;-><init>(Landroid/app/Activity;)V

    .line 954
    .line 955
    .line 956
    invoke-virtual {v15, v4}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 957
    .line 958
    .line 959
    const/16 v19, 0x4

    .line 960
    .line 961
    new-instance v5, Lׅ/kk2;

    .line 962
    .line 963
    const/4 v7, 0x2

    .line 964
    invoke-direct {v5, v4, v7, v12}, Lׅ/kk2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 965
    .line 966
    .line 967
    invoke-virtual {v3, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_e

    .line 968
    .line 969
    .line 970
    if-eq v9, v11, :cond_15

    .line 971
    .line 972
    if-ne v9, v10, :cond_14

    .line 973
    .line 974
    goto :goto_12

    .line 975
    :cond_14
    const/4 v5, 0x0

    .line 976
    goto :goto_13

    .line 977
    :cond_15
    :goto_12
    const/4 v5, 0x1

    .line 978
    :goto_13
    if-eqz v5, :cond_16

    .line 979
    .line 980
    const/4 v13, 0x0

    .line 981
    :try_start_19
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 982
    .line 983
    .line 984
    move-result-object v5

    .line 985
    const/16 v7, 0x9

    .line 986
    .line 987
    new-array v7, v7, [Ljava/lang/Object;

    .line 988
    .line 989
    aput-object v12, v7, v13

    .line 990
    .line 991
    const/16 v21, 0x0

    .line 992
    .line 993
    aput-object v21, v7, v8

    .line 994
    .line 995
    const/16 v20, 0x2

    .line 996
    .line 997
    aput-object v21, v7, v20

    .line 998
    .line 999
    aput-object v5, v7, v6

    .line 1000
    .line 1001
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1002
    .line 1003
    aput-object v5, v7, v19

    .line 1004
    .line 1005
    const/16 v16, 0x5

    .line 1006
    .line 1007
    aput-object v21, v7, v16

    .line 1008
    .line 1009
    aput-object v21, v7, v18

    .line 1010
    .line 1011
    const/16 v17, 0x7

    .line 1012
    .line 1013
    aput-object v5, v7, v17

    .line 1014
    .line 1015
    const/16 v8, 0x8

    .line 1016
    .line 1017
    aput-object v5, v7, v8

    .line 1018
    .line 1019
    invoke-virtual {v0, v14, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 1020
    .line 1021
    .line 1022
    goto :goto_14

    .line 1023
    :catchall_d
    move-exception v0

    .line 1024
    goto :goto_15

    .line 1025
    :cond_16
    invoke-virtual {v2}, Landroid/app/Activity;->recreate()V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_d

    .line 1026
    .line 1027
    .line 1028
    :goto_14
    :try_start_1a
    new-instance v0, Lׅ/kk2;

    .line 1029
    .line 1030
    invoke-direct {v0, v15, v6, v4}, Lׅ/kk2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1031
    .line 1032
    .line 1033
    invoke-virtual {v3, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1034
    .line 1035
    .line 1036
    goto :goto_17

    .line 1037
    :goto_15
    new-instance v5, Lׅ/kk2;

    .line 1038
    .line 1039
    invoke-direct {v5, v15, v6, v4}, Lׅ/kk2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v3, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1043
    .line 1044
    .line 1045
    throw v0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_e

    .line 1046
    :catchall_e
    :goto_16
    invoke-virtual {v2}, Landroid/app/Activity;->recreate()V

    .line 1047
    .line 1048
    .line 1049
    :cond_17
    :goto_17
    return-void

    .line 1050
    :pswitch_19
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 1051
    .line 1052
    check-cast v0, Lׅ/r0;

    .line 1053
    .line 1054
    iget-object v2, v0, Lׅ/r0;->B:Ljava/lang/Object;

    .line 1055
    .line 1056
    check-cast v2, Lׅ/s0;

    .line 1057
    .line 1058
    invoke-virtual {v2}, Lׅ/s0;->В()I

    .line 1059
    .line 1060
    .line 1061
    move-result v3

    .line 1062
    iget-object v2, v2, Lׅ/s0;->y:Landroid/os/Handler;

    .line 1063
    .line 1064
    new-instance v4, Lׅ/p0;

    .line 1065
    .line 1066
    invoke-direct {v4, v3, v8, v0}, Lׅ/p0;-><init>(IILjava/lang/Object;)V

    .line 1067
    .line 1068
    .line 1069
    invoke-virtual {v2, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1070
    .line 1071
    .line 1072
    return-void

    .line 1073
    :pswitch_1a
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 1074
    .line 1075
    check-cast v0, Lׅ/s0;

    .line 1076
    .line 1077
    iget-object v2, v0, Lׅ/s0;->Х:Lׅ/i7;

    .line 1078
    .line 1079
    if-eqz v2, :cond_18

    .line 1080
    .line 1081
    invoke-virtual {v2}, Lׅ/i7;->В()V

    .line 1082
    .line 1083
    .line 1084
    const/4 v7, 0x0

    .line 1085
    iput-object v7, v0, Lׅ/s0;->Х:Lׅ/i7;

    .line 1086
    .line 1087
    goto :goto_18

    .line 1088
    :cond_18
    const/4 v7, 0x0

    .line 1089
    :goto_18
    iget-object v2, v0, Lׅ/s0;->х:Lׅ/dh;

    .line 1090
    .line 1091
    if-eqz v2, :cond_19

    .line 1092
    .line 1093
    invoke-interface {v2}, Lׅ/dh;->destroy()V

    .line 1094
    .line 1095
    .line 1096
    iput-object v7, v0, Lׅ/s0;->х:Lׅ/dh;

    .line 1097
    .line 1098
    :cond_19
    return-void

    .line 1099
    :pswitch_1b
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 1100
    .line 1101
    check-cast v0, Lׅ/О;

    .line 1102
    .line 1103
    invoke-virtual {v0}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 1104
    .line 1105
    .line 1106
    return-void

    .line 1107
    :pswitch_1c
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 1108
    .line 1109
    check-cast v0, Lcom/auris/widget/player/list/AAItemView;

    .line 1110
    .line 1111
    sget-boolean v2, Lcom/auris/widget/player/list/AAItemView;->l0:Z

    .line 1112
    .line 1113
    const/4 v13, 0x0

    .line 1114
    invoke-virtual {v0, v13}, Landroid/view/View;->setPressed(Z)V

    .line 1115
    .line 1116
    .line 1117
    return-void

    .line 1118
    nop

    .line 1119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
