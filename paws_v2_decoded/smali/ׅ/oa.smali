.class public final synthetic Lׅ/oa;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Z

.field public final synthetic B:I

.field public final synthetic X:Lcom/maxmpz/audioplayer/BaseDialogActivity;

.field public final synthetic x:Ljava/lang/Object;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/BaseDialogActivity;Ljava/lang/Object;Ljava/lang/Object;ZI)V
    .locals 0

    .line 1
    iput p5, p0, Lׅ/oa;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/oa;->X:Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/oa;->x:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/oa;->y:Ljava/lang/Object;

    .line 8
    .line 9
    iput-boolean p4, p0, Lׅ/oa;->A:Z

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/oa;->B:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, ""

    .line 7
    .line 8
    const-wide/16 v4, 0x1f4

    .line 9
    .line 10
    iget-boolean v6, v1, Lׅ/oa;->A:Z

    .line 11
    .line 12
    iget-object v7, v1, Lׅ/oa;->y:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v8, v1, Lׅ/oa;->x:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object v9, v1, Lׅ/oa;->X:Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 17
    .line 18
    packed-switch v0, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    check-cast v9, Lcom/maxmpz/audioplayer/dialogs/PlaylistsExportActivity;

    .line 22
    .line 23
    move-object v11, v8

    .line 24
    check-cast v11, Lcom/maxmpz/audioplayer/dialogs/PlaylistsExportActivity;

    .line 25
    .line 26
    check-cast v7, Ljava/lang/String;

    .line 27
    .line 28
    sget v0, Lcom/maxmpz/audioplayer/dialogs/PlaylistsExportActivity;->h:I

    .line 29
    .line 30
    invoke-static {v4, v5}, Landroid/os/SystemClock;->sleep(J)V

    .line 31
    .line 32
    .line 33
    const-string v4, ".m3u8"

    .line 34
    .line 35
    invoke-virtual {v11}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v5, "__RestProvider"

    .line 40
    .line 41
    invoke-virtual {v0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    move-object v12, v0

    .line 46
    check-cast v12, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 47
    .line 48
    invoke-virtual {v11}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v5, "RestLibrary"

    .line 53
    .line 54
    invoke-virtual {v0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    move-object v5, v0

    .line 59
    check-cast v5, Lׅ/bf1;

    .line 60
    .line 61
    if-eqz v5, :cond_8

    .line 62
    .line 63
    invoke-virtual {v12}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    const-string v10, "PlaylistsExportActivity"

    .line 68
    .line 69
    if-nez v8, :cond_0

    .line 70
    .line 71
    const-string v0, "no db"

    .line 72
    .line 73
    invoke-static {v10, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_c

    .line 77
    .line 78
    :cond_0
    invoke-static {v7}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 79
    .line 80
    .line 81
    move-result-object v13

    .line 82
    invoke-static {v7}, Lׅ/fk1;->o(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_1

    .line 87
    .line 88
    new-instance v0, Ljava/io/File;

    .line 89
    .line 90
    invoke-direct {v0, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catchall_0
    move-exception v0

    .line 98
    invoke-static {v10, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 99
    .line 100
    .line 101
    :cond_1
    :goto_0
    :try_start_1
    new-instance v19, Lׅ/gk1;

    .line 102
    .line 103
    invoke-direct/range {v19 .. v19}, Lׅ/gk1;-><init>()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 104
    .line 105
    .line 106
    :try_start_2
    invoke-virtual {v5}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    const-string v5, "playlists._id"

    .line 115
    .line 116
    const-string v14, "playlists.playlist"

    .line 117
    .line 118
    filled-new-array {v5, v14}, [Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v14

    .line 122
    if-eqz v6, :cond_2

    .line 123
    .line 124
    const/4 v5, 0x0

    .line 125
    :goto_1
    move-object v15, v5

    .line 126
    goto :goto_2

    .line 127
    :cond_2
    const-string v5, "playlists.playlist_path IS NULL"

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :goto_2
    const/16 v17, 0x0

    .line 131
    .line 132
    const/16 v18, 0x0

    .line 133
    .line 134
    const/16 v16, 0x0

    .line 135
    .line 136
    move-object v5, v13

    .line 137
    move-object v13, v0

    .line 138
    invoke-virtual/range {v12 .. v18}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 139
    .line 140
    .line 141
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_6

    .line 142
    if-eqz v0, :cond_7

    .line 143
    .line 144
    move-object v6, v10

    .line 145
    :try_start_3
    new-instance v10, Lׅ/x41;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 146
    .line 147
    :try_start_4
    sget-object v12, Lׅ/p20;->b1:Lׅ/mt1;

    .line 148
    .line 149
    iget-boolean v12, v12, Lׅ/hh;->А:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 150
    .line 151
    :try_start_5
    invoke-direct {v10, v12}, Lׅ/x41;-><init>(Z)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 152
    .line 153
    .line 154
    const/16 v20, 0x0

    .line 155
    .line 156
    :goto_3
    :try_start_6
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 157
    .line 158
    .line 159
    move-result v12

    .line 160
    if-eqz v12, :cond_6

    .line 161
    .line 162
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 163
    .line 164
    .line 165
    move-result-wide v14

    .line 166
    const/4 v12, 0x1

    .line 167
    invoke-interface {v0, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v12

    .line 171
    new-instance v13, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v12, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 180
    .line 181
    .line 182
    move-result v12
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 183
    if-nez v12, :cond_3

    .line 184
    .line 185
    :try_start_7
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 186
    .line 187
    .line 188
    goto :goto_4

    .line 189
    :catchall_1
    move-exception v0

    .line 190
    move-object v2, v0

    .line 191
    move-object/from16 v12, v19

    .line 192
    .line 193
    goto/16 :goto_9

    .line 194
    .line 195
    :cond_3
    :goto_4
    :try_start_8
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->length()I

    .line 196
    .line 197
    .line 198
    move-result v12

    .line 199
    invoke-static {v13, v2, v12}, Lׅ/vp0;->W(Ljava/lang/StringBuilder;II)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v12

    .line 206
    invoke-static {v7}, Lׅ/fk1;->o(Ljava/lang/String;)Z

    .line 207
    .line 208
    .line 209
    move-result v13
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 210
    if-eqz v13, :cond_4

    .line 211
    .line 212
    :try_start_9
    new-instance v13, Ljava/lang/StringBuilder;

    .line 213
    .line 214
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 215
    .line 216
    .line 217
    invoke-static {v7}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 231
    move-object/from16 v21, v0

    .line 232
    .line 233
    goto :goto_5

    .line 234
    :cond_4
    :try_start_a
    invoke-static {v5}, Landroid/provider/DocumentsContract;->getTreeDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-static {v5, v2}, Landroid/provider/DocumentsContract;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-virtual {v11}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 243
    .line 244
    .line 245
    move-result-object v13

    .line 246
    move-object/from16 v21, v0

    .line 247
    .line 248
    const-string v0, "text/m3u8"

    .line 249
    .line 250
    invoke-static {v13, v2, v0, v12}, Landroid/provider/DocumentsContract;->createDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    :goto_5
    new-instance v0, Lׅ/g7;

    .line 259
    .line 260
    const/16 v13, 0x1c

    .line 261
    .line 262
    invoke-direct {v0, v11, v13, v2}, Lׅ/g7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 263
    .line 264
    .line 265
    const/16 v17, 0x0

    .line 266
    .line 267
    move-object/from16 v18, v0

    .line 268
    .line 269
    move-object v13, v8

    .line 270
    move-object/from16 v16, v12

    .line 271
    .line 272
    move-object/from16 v12, v19

    .line 273
    .line 274
    :try_start_b
    invoke-virtual/range {v10 .. v18}, Lׅ/x41;->B(Landroid/content/Context;Lׅ/gk1;Landroid/database/sqlite/SQLiteDatabase;JLjava/lang/String;Ljava/io/File;Lׅ/g7;)Z

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-eqz v0, :cond_5

    .line 279
    .line 280
    add-int/lit8 v20, v20, 0x1

    .line 281
    .line 282
    :cond_5
    move-object/from16 v19, v12

    .line 283
    .line 284
    move-object v8, v13

    .line 285
    move-object/from16 v0, v21

    .line 286
    .line 287
    const/4 v2, 0x0

    .line 288
    goto/16 :goto_3

    .line 289
    .line 290
    :catchall_2
    move-exception v0

    .line 291
    :goto_6
    move-object v2, v0

    .line 292
    goto :goto_9

    .line 293
    :catchall_3
    move-exception v0

    .line 294
    move-object/from16 v12, v19

    .line 295
    .line 296
    goto :goto_6

    .line 297
    :cond_6
    move-object/from16 v21, v0

    .line 298
    .line 299
    move-object/from16 v12, v19

    .line 300
    .line 301
    invoke-interface/range {v21 .. v21}, Landroid/database/Cursor;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 302
    .line 303
    .line 304
    move/from16 v2, v20

    .line 305
    .line 306
    goto :goto_8

    .line 307
    :catchall_4
    move-exception v0

    .line 308
    :goto_7
    move-object/from16 v12, v19

    .line 309
    .line 310
    move-object v2, v0

    .line 311
    const/16 v20, 0x0

    .line 312
    .line 313
    goto :goto_9

    .line 314
    :catchall_5
    move-exception v0

    .line 315
    goto :goto_7

    .line 316
    :cond_7
    move-object v6, v10

    .line 317
    move-object/from16 v12, v19

    .line 318
    .line 319
    const/4 v2, 0x0

    .line 320
    :goto_8
    :try_start_c
    invoke-virtual {v12}, Lׅ/gk1;->close()V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_0

    .line 321
    .line 322
    .line 323
    goto :goto_c

    .line 324
    :catch_0
    move-exception v0

    .line 325
    goto :goto_b

    .line 326
    :catchall_6
    move-exception v0

    .line 327
    move-object v6, v10

    .line 328
    goto :goto_7

    .line 329
    :goto_9
    :try_start_d
    invoke-virtual {v12}, Lׅ/gk1;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 330
    .line 331
    .line 332
    goto :goto_a

    .line 333
    :catchall_7
    move-exception v0

    .line 334
    :try_start_e
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 335
    .line 336
    .line 337
    :goto_a
    throw v2
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_1

    .line 338
    :catch_1
    move-exception v0

    .line 339
    move/from16 v2, v20

    .line 340
    .line 341
    goto :goto_b

    .line 342
    :catch_2
    move-exception v0

    .line 343
    move-object v6, v10

    .line 344
    const/4 v2, 0x0

    .line 345
    :goto_b
    invoke-static {v6, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 346
    .line 347
    .line 348
    :goto_c
    invoke-virtual {v9}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getGuiHandler()Landroid/os/Handler;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    new-instance v3, Lׅ/s0;

    .line 353
    .line 354
    const/4 v4, 0x7

    .line 355
    invoke-direct {v3, v2, v4, v11}, Lׅ/s0;-><init>(IILjava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v0, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 359
    .line 360
    .line 361
    return-void

    .line 362
    :cond_8
    new-instance v0, Ljava/lang/AssertionError;

    .line 363
    .line 364
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 365
    .line 366
    .line 367
    throw v0

    .line 368
    :pswitch_0
    check-cast v9, Lcom/maxmpz/audioplayer/dialogs/AutoFindDialogActivity;

    .line 369
    .line 370
    check-cast v8, Landroid/content/ContentResolver;

    .line 371
    .line 372
    check-cast v7, Landroid/os/Handler;

    .line 373
    .line 374
    sget v0, Lcom/maxmpz/audioplayer/dialogs/AutoFindDialogActivity;->f:I

    .line 375
    .line 376
    invoke-static {v4, v5}, Landroid/os/SystemClock;->sleep(J)V

    .line 377
    .line 378
    .line 379
    :try_start_f
    invoke-static {v9, v8}, Lcom/maxmpz/audioplayer/dialogs/AutoFindDialogActivity;->autoFindFolders(Landroid/content/Context;Landroid/content/ContentResolver;)I

    .line 380
    .line 381
    .line 382
    move-result v2
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_3

    .line 383
    goto :goto_d

    .line 384
    :catch_3
    move-exception v0

    .line 385
    const-string v2, "AutoFindDialogActivity"

    .line 386
    .line 387
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 388
    .line 389
    .line 390
    const/4 v2, 0x0

    .line 391
    :goto_d
    new-instance v0, Lׅ/pa;

    .line 392
    .line 393
    invoke-direct {v0, v9, v2, v6}, Lׅ/pa;-><init>(Lcom/maxmpz/audioplayer/dialogs/AutoFindDialogActivity;IZ)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v7, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 397
    .line 398
    .line 399
    return-void

    .line 400
    nop

    .line 401
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
