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
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/Н;->B:I

    .line 4
    .line 5
    const/4 v4, 0x3

    .line 6
    const/4 v5, 0x6

    .line 7
    const/4 v6, 0x4

    .line 8
    const/4 v7, 0x2

    .line 9
    const/4 v8, 0x1

    .line 10
    const/4 v10, 0x0

    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 17
    .line 18
    sget-boolean v2, Lcom/maxmpz/widget/base/FastTextView;->r0:Z

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastTextView;->requestLayout()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lׅ/mx1;

    .line 27
    .line 28
    const-wide/16 v11, 0x190

    .line 29
    .line 30
    invoke-static {v11, v12}, Ljava/lang/Thread;->sleep(J)V

    .line 31
    .line 32
    .line 33
    iget-object v8, v0, Lׅ/mx1;->B:Landroid/os/Handler;

    .line 34
    .line 35
    iget-object v11, v0, Lׅ/mx1;->В:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {v11}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v11

    .line 41
    const-string v12, "__RestProvider"

    .line 42
    .line 43
    invoke-virtual {v11, v12}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v11

    .line 47
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    move-object v12, v11

    .line 51
    check-cast v12, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 52
    .line 53
    invoke-virtual {v12}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 54
    .line 55
    .line 56
    move-result-object v11

    .line 57
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v12}, Lcom/maxmpz/audioplayer/rest/RestProvider;->B()Lׅ/bf1;

    .line 61
    .line 62
    .line 63
    move-result-object v13

    .line 64
    invoke-virtual {v13}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 65
    .line 66
    .line 67
    move-result-object v13

    .line 68
    invoke-virtual {v13}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 69
    .line 70
    .line 71
    move-result-object v13

    .line 72
    invoke-virtual {v13}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 73
    .line 74
    .line 75
    move-result-object v13

    .line 76
    const-string v14, "exportableOnly"

    .line 77
    .line 78
    const-string v15, "1"

    .line 79
    .line 80
    invoke-virtual {v13, v14, v15}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 81
    .line 82
    .line 83
    move-result-object v13

    .line 84
    invoke-virtual {v13}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 85
    .line 86
    .line 87
    move-result-object v13

    .line 88
    const-string v14, "COUNT(_id)"

    .line 89
    .line 90
    filled-new-array {v14}, [Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v14

    .line 94
    const/16 v17, 0x0

    .line 95
    .line 96
    const/16 v18, 0x0

    .line 97
    .line 98
    const/4 v15, 0x0

    .line 99
    const/16 v16, 0x0

    .line 100
    .line 101
    invoke-virtual/range {v12 .. v18}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 102
    .line 103
    .line 104
    move-result-object v12

    .line 105
    if-eqz v12, :cond_1

    .line 106
    .line 107
    :try_start_0
    invoke-interface {v12}, Landroid/database/Cursor;->moveToNext()Z

    .line 108
    .line 109
    .line 110
    move-result v13

    .line 111
    if-eqz v13, :cond_0

    .line 112
    .line 113
    invoke-interface {v12, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 114
    .line 115
    .line 116
    move-result v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 117
    goto :goto_0

    .line 118
    :catchall_0
    move-exception v0

    .line 119
    move-object v2, v0

    .line 120
    goto :goto_1

    .line 121
    :cond_0
    const/4 v13, 0x0

    .line 122
    :goto_0
    invoke-interface {v12}, Ljava/io/Closeable;->close()V

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :goto_1
    :try_start_1
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 127
    :catchall_1
    move-exception v0

    .line 128
    invoke-static {v12, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    throw v0

    .line 132
    :cond_1
    const/4 v13, 0x0

    .line 133
    :goto_2
    const-string v12, "SELECT COUNT(_id) FROM reverb_presets"

    .line 134
    .line 135
    const-string v14, "ExporterHelper"

    .line 136
    .line 137
    const-wide/16 v2, 0x0

    .line 138
    .line 139
    invoke-static {v14, v11, v12, v2, v3}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 140
    .line 141
    .line 142
    move-result-wide v9

    .line 143
    long-to-int v10, v9

    .line 144
    invoke-virtual {v8, v6, v13, v10, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 145
    .line 146
    .line 147
    move-result-object v9

    .line 148
    invoke-virtual {v8, v9}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 149
    .line 150
    .line 151
    const-string v9, "SELECT COUNT(_id) FROM playlists"

    .line 152
    .line 153
    invoke-static {v14, v11, v9, v2, v3}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 154
    .line 155
    .line 156
    move-result-wide v9

    .line 157
    long-to-int v10, v9

    .line 158
    const-string v9, "SELECT COUNT(_id) FROM folder_files WHERE file_type=23"

    .line 159
    .line 160
    invoke-static {v14, v11, v9, v2, v3}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 161
    .line 162
    .line 163
    move-result-wide v12

    .line 164
    long-to-int v9, v12

    .line 165
    invoke-virtual {v8, v4, v10, v9, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    invoke-virtual {v8, v4}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 170
    .line 171
    .line 172
    const-string v4, "SELECT COUNT(_id) FROM bookmarks"

    .line 173
    .line 174
    invoke-static {v14, v11, v4, v2, v3}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 175
    .line 176
    .line 177
    move-result-wide v9

    .line 178
    long-to-int v4, v9

    .line 179
    const-string v9, "SELECT COUNT(_id) FROM folder_files"

    .line 180
    .line 181
    invoke-static {v14, v11, v9, v2, v3}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 182
    .line 183
    .line 184
    move-result-wide v9

    .line 185
    long-to-int v10, v9

    .line 186
    invoke-virtual {v8, v5, v10, v4, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    invoke-virtual {v8, v4}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 191
    .line 192
    .line 193
    const-string v4, "SELECT (SELECT COUNT(_id) FROM folders WHERE keep_track_pos!=0 OR keep_list_pos!=0) + (SELECT COUNT(_id) FROM playlists WHERE keep_track_pos!=0 OR keep_list_pos!=0)"

    .line 194
    .line 195
    invoke-static {v14, v11, v4, v2, v3}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 196
    .line 197
    .line 198
    move-result-wide v2

    .line 199
    long-to-int v3, v2

    .line 200
    const/4 v2, 0x7

    .line 201
    const/4 v4, 0x0

    .line 202
    invoke-virtual {v8, v2, v3, v4, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-virtual {v8, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 207
    .line 208
    .line 209
    const-wide/16 v2, 0x32

    .line 210
    .line 211
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 212
    .line 213
    .line 214
    new-instance v4, Lׅ/ka1;

    .line 215
    .line 216
    iget-object v8, v0, Lׅ/mx1;->В:Landroid/content/Context;

    .line 217
    .line 218
    invoke-direct {v4, v8, v5}, Lׅ/ka1;-><init>(Landroid/content/Context;I)V

    .line 219
    .line 220
    .line 221
    new-instance v5, Ljava/util/ArrayList;

    .line 222
    .line 223
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v4, v6, v5}, Lׅ/ka1;->p(ILjava/util/ArrayList;)V

    .line 227
    .line 228
    .line 229
    iget-object v4, v0, Lׅ/mx1;->B:Landroid/os/Handler;

    .line 230
    .line 231
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 232
    .line 233
    .line 234
    move-result v5

    .line 235
    const/4 v6, 0x0

    .line 236
    const/4 v15, 0x5

    .line 237
    invoke-virtual {v4, v15, v5, v6, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    invoke-virtual {v4, v5}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 242
    .line 243
    .line 244
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 245
    .line 246
    .line 247
    iget-object v2, v0, Lׅ/mx1;->В:Landroid/content/Context;

    .line 248
    .line 249
    invoke-static {v2}, Lׅ/tt0;->Н(Landroid/content/Context;)[Ljava/io/File;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    iget-object v3, v0, Lׅ/mx1;->В:Landroid/content/Context;

    .line 254
    .line 255
    invoke-static {v3}, Lׅ/tt0;->H(Landroid/content/Context;)[Ljava/io/File;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    invoke-static {v2, v3}, Lkotlin/collections/ArraysKt;->o([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    check-cast v2, [Ljava/io/File;

    .line 264
    .line 265
    sget-object v3, Lׅ/vp0;->B:[Ljava/lang/String;

    .line 266
    .line 267
    new-instance v4, Lׅ/lx1;

    .line 268
    .line 269
    invoke-direct {v4, v0, v3}, Lׅ/lx1;-><init>(Lׅ/mx1;[Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    :try_start_2
    array-length v3, v2

    .line 273
    const/4 v10, 0x0

    .line 274
    :goto_3
    if-ge v10, v3, :cond_2

    .line 275
    .line 276
    aget-object v5, v2, v10

    .line 277
    .line 278
    iget-boolean v6, v0, Lׅ/mx1;->А:Z

    .line 279
    .line 280
    if-nez v6, :cond_2

    .line 281
    .line 282
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v5

    .line 286
    invoke-virtual {v4, v5}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->В(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 287
    .line 288
    .line 289
    add-int/lit8 v10, v10, 0x1

    .line 290
    .line 291
    goto :goto_3

    .line 292
    :catchall_2
    move-exception v0

    .line 293
    move-object v2, v0

    .line 294
    goto :goto_4

    .line 295
    :cond_2
    const/4 v2, 0x0

    .line 296
    invoke-static {v4, v2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 297
    .line 298
    .line 299
    const-wide/16 v2, 0x64

    .line 300
    .line 301
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 302
    .line 303
    .line 304
    iget-object v2, v0, Lׅ/mx1;->B:Landroid/os/Handler;

    .line 305
    .line 306
    iget v3, v0, Lׅ/mx1;->A:I

    .line 307
    .line 308
    iget-wide v4, v0, Lׅ/mx1;->х:J

    .line 309
    .line 310
    const-wide/16 v8, 0x400

    .line 311
    .line 312
    div-long/2addr v4, v8

    .line 313
    long-to-int v5, v4

    .line 314
    invoke-virtual {v2, v7, v3, v5, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    invoke-virtual {v2, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 319
    .line 320
    .line 321
    return-void

    .line 322
    :goto_4
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 323
    :catchall_3
    move-exception v0

    .line 324
    invoke-static {v4, v2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 325
    .line 326
    .line 327
    throw v0

    .line 328
    :pswitch_1
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 329
    .line 330
    check-cast v0, Lcom/maxmpz/audioplayer/dialogs/ExpiredActivity;

    .line 331
    .line 332
    sget v2, Lcom/maxmpz/audioplayer/dialogs/ExpiredActivity;->g:I

    .line 333
    .line 334
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 335
    .line 336
    .line 337
    const v2, 0x7f0d015c

    .line 338
    .line 339
    .line 340
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    const/4 v7, 0x0

    .line 345
    const/4 v8, 0x0

    .line 346
    const/4 v4, 0x0

    .line 347
    const v5, 0xf0d0153

    .line 348
    .line 349
    .line 350
    const/4 v6, 0x0

    .line 351
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 352
    .line 353
    .line 354
    return-void

    .line 355
    :pswitch_2
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 356
    .line 357
    check-cast v0, Lcom/maxmpz/widget/player/В;

    .line 358
    .line 359
    const/4 v4, 0x0

    .line 360
    iput-boolean v4, v0, Lcom/maxmpz/widget/player/В;->c:Z

    .line 361
    .line 362
    return-void

    .line 363
    :pswitch_3
    const/4 v4, 0x0

    .line 364
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 365
    .line 366
    check-cast v0, Lcom/maxmpz/widget/player/EqKnobsList;

    .line 367
    .line 368
    sget v2, Lcom/maxmpz/widget/player/EqKnobsList;->Q:I

    .line 369
    .line 370
    invoke-virtual {v0, v4}, Lcom/maxmpz/widget/player/EqKnobsList;->q0(Z)V

    .line 371
    .line 372
    .line 373
    return-void

    .line 374
    :pswitch_4
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 375
    .line 376
    check-cast v0, Lcom/maxmpz/widget/base/EditText;

    .line 377
    .line 378
    sget v2, Lcom/maxmpz/audioplayer/preference/EditTextPreference;->р:I

    .line 379
    .line 380
    invoke-virtual {v0}, Landroid/widget/EditText;->selectAll()V

    .line 381
    .line 382
    .line 383
    return-void

    .line 384
    :pswitch_5
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 385
    .line 386
    check-cast v0, Lcom/maxmpz/audioplayer/preference/EditButtonsRedirPref;

    .line 387
    .line 388
    sget v2, Lcom/maxmpz/audioplayer/preference/EditButtonsRedirPref;->j:I

    .line 389
    .line 390
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 391
    .line 392
    .line 393
    move-result-object v2

    .line 394
    iget v0, v0, Lcom/maxmpz/audioplayer/preference/EditButtonsRedirPref;->i:I

    .line 395
    .line 396
    invoke-static {v2, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    const v2, 0x7f0d0529

    .line 401
    .line 402
    .line 403
    const/4 v3, 0x0

    .line 404
    const/4 v4, 0x0

    .line 405
    invoke-interface {v0, v2, v4, v4, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    return-void

    .line 409
    :pswitch_6
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 410
    .line 411
    check-cast v0, Ljava/util/ArrayList;

    .line 412
    .line 413
    invoke-static {v6, v0}, Lׅ/d70;->В(ILjava/util/ArrayList;)V

    .line 414
    .line 415
    .line 416
    return-void

    .line 417
    :pswitch_7
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 418
    .line 419
    check-cast v0, Lׅ/k61;

    .line 420
    .line 421
    sget-object v2, Lׅ/l61;->B:Lׅ/l61;

    .line 422
    .line 423
    invoke-interface {v0, v2}, Lׅ/k61;->А(Lׅ/l61;)V

    .line 424
    .line 425
    .line 426
    return-void

    .line 427
    :pswitch_8
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 428
    .line 429
    check-cast v0, Landroid/database/sqlite/SQLiteDatabase;

    .line 430
    .line 431
    :try_start_4
    const-string v2, "known_devices"

    .line 432
    .line 433
    const/4 v3, 0x0

    .line 434
    invoke-virtual {v0, v2, v3, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 435
    .line 436
    .line 437
    goto :goto_5

    .line 438
    :catchall_4
    move-exception v0

    .line 439
    const-string v2, "ConnectedDevicePresetHelper"

    .line 440
    .line 441
    const-string v3, ""

    .line 442
    .line 443
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 444
    .line 445
    .line 446
    :goto_5
    return-void

    .line 447
    :pswitch_9
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 448
    .line 449
    check-cast v0, Lׅ/kn;

    .line 450
    .line 451
    invoke-static {v0}, Lׅ/kn;->В(Lׅ/kn;)V

    .line 452
    .line 453
    .line 454
    return-void

    .line 455
    :pswitch_a
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 456
    .line 457
    check-cast v0, Lׅ/hn;

    .line 458
    .line 459
    iget-object v2, v0, Lׅ/hn;->A:Ljava/lang/Runnable;

    .line 460
    .line 461
    if-eqz v2, :cond_3

    .line 462
    .line 463
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    .line 464
    .line 465
    .line 466
    const/4 v3, 0x0

    .line 467
    iput-object v3, v0, Lׅ/hn;->A:Ljava/lang/Runnable;

    .line 468
    .line 469
    :cond_3
    return-void

    .line 470
    :pswitch_b
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 471
    .line 472
    check-cast v0, Lׅ/jn;

    .line 473
    .line 474
    invoke-virtual {v0}, Lׅ/jn;->invalidateMenu()V

    .line 475
    .line 476
    .line 477
    return-void

    .line 478
    :pswitch_c
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 479
    .line 480
    check-cast v0, Lׅ/yj;

    .line 481
    .line 482
    iget-object v0, v0, Lׅ/yj;->h:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 483
    .line 484
    iget-object v2, v0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 485
    .line 486
    const/4 v6, 0x0

    .line 487
    const-string v7, "CcPluginService onClose"

    .line 488
    .line 489
    const/4 v3, 0x0

    .line 490
    const v4, 0x7f0d00cc

    .line 491
    .line 492
    .line 493
    const/4 v5, 0x0

    .line 494
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 495
    .line 496
    .line 497
    return-void

    .line 498
    :pswitch_d
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 499
    .line 500
    check-cast v0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;

    .line 501
    .line 502
    sget v2, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->m:I

    .line 503
    .line 504
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->update()V

    .line 505
    .line 506
    .line 507
    return-void

    .line 508
    :pswitch_e
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 509
    .line 510
    check-cast v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;

    .line 511
    .line 512
    sget v2, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->w:I

    .line 513
    .line 514
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->update()V

    .line 515
    .line 516
    .line 517
    return-void

    .line 518
    :pswitch_f
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 519
    .line 520
    check-cast v0, Lׅ/mi;

    .line 521
    .line 522
    invoke-virtual {v0}, Lׅ/mi;->A()V

    .line 523
    .line 524
    .line 525
    return-void

    .line 526
    :pswitch_10
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 527
    .line 528
    check-cast v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 529
    .line 530
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 531
    .line 532
    iget-object v3, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 533
    .line 534
    iget v3, v3, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 535
    .line 536
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    move-result-object v2

    .line 540
    check-cast v2, Lׅ/s92;

    .line 541
    .line 542
    iget-object v3, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Z:Landroidx/viewpager/widget/ViewPager;

    .line 543
    .line 544
    iget v3, v3, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 545
    .line 546
    invoke-virtual {v0, v3, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->D(ILׅ/s92;)V

    .line 547
    .line 548
    .line 549
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u:Landroid/os/Handler;

    .line 550
    .line 551
    iget-object v0, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k0:Lׅ/xf;

    .line 552
    .line 553
    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 554
    .line 555
    .line 556
    const-wide/16 v3, 0x3e8

    .line 557
    .line 558
    invoke-virtual {v2, v0, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 559
    .line 560
    .line 561
    return-void

    .line 562
    :pswitch_11
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 563
    .line 564
    check-cast v0, Lׅ/te;

    .line 565
    .line 566
    iget-object v0, v0, Lׅ/te;->X:Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;

    .line 567
    .line 568
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 569
    .line 570
    .line 571
    return-void

    .line 572
    :pswitch_12
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 573
    .line 574
    check-cast v0, Lcom/maxmpz/audioplayer/preference/BaseRestoreFvPurchasePref;

    .line 575
    .line 576
    sget v2, Lcom/maxmpz/audioplayer/preference/BaseRestoreFvPurchasePref;->m:I

    .line 577
    .line 578
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/BaseRestoreFvPurchasePref;->x()V

    .line 579
    .line 580
    .line 581
    return-void

    .line 582
    :pswitch_13
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 583
    .line 584
    check-cast v0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;

    .line 585
    .line 586
    iput-boolean v8, v0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->D:Z

    .line 587
    .line 588
    const/4 v4, 0x0

    .line 589
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->C1(I)V

    .line 590
    .line 591
    .line 592
    return-void

    .line 593
    :pswitch_14
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 594
    .line 595
    check-cast v0, Lׅ/t9;

    .line 596
    .line 597
    iget-object v2, v0, Lׅ/t9;->y:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 598
    .line 599
    iget-object v3, v0, Lׅ/t9;->B:Lcom/maxmpz/audioplayer/dialogs/InfoActivity;

    .line 600
    .line 601
    iget-boolean v4, v0, Lׅ/t9;->H:Z

    .line 602
    .line 603
    if-nez v4, :cond_c

    .line 604
    .line 605
    invoke-virtual {v3}, Landroid/app/Activity;->isFinishing()Z

    .line 606
    .line 607
    .line 608
    move-result v4

    .line 609
    if-nez v4, :cond_c

    .line 610
    .line 611
    iget v4, v2, Lcom/maxmpz/widget/base/DialogBehavior;->f:I

    .line 612
    .line 613
    if-eq v4, v7, :cond_4

    .line 614
    .line 615
    goto/16 :goto_b

    .line 616
    .line 617
    :cond_4
    const v4, 0x7f0d05c2

    .line 618
    .line 619
    .line 620
    invoke-virtual {v3, v4}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 621
    .line 622
    .line 623
    move-result-object v4

    .line 624
    if-eqz v4, :cond_5

    .line 625
    .line 626
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 627
    .line 628
    .line 629
    move-result-object v5

    .line 630
    goto :goto_6

    .line 631
    :cond_5
    const/4 v5, 0x0

    .line 632
    :goto_6
    instance-of v6, v5, Landroid/view/ViewGroup;

    .line 633
    .line 634
    if-eqz v6, :cond_6

    .line 635
    .line 636
    check-cast v5, Landroid/view/ViewGroup;

    .line 637
    .line 638
    goto :goto_7

    .line 639
    :cond_6
    const/4 v5, 0x0

    .line 640
    :goto_7
    const v6, 0x7f0d067a

    .line 641
    .line 642
    .line 643
    invoke-virtual {v3, v6}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 644
    .line 645
    .line 646
    move-result-object v6

    .line 647
    if-eqz v5, :cond_7

    .line 648
    .line 649
    invoke-virtual {v5}, Landroid/view/View;->getId()I

    .line 650
    .line 651
    .line 652
    move-result v7

    .line 653
    const v9, 0x7f0d0237

    .line 654
    .line 655
    .line 656
    if-ne v7, v9, :cond_7

    .line 657
    .line 658
    if-eqz v6, :cond_7

    .line 659
    .line 660
    invoke-virtual {v6}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 661
    .line 662
    .line 663
    move-result-object v7

    .line 664
    if-eq v7, v5, :cond_8

    .line 665
    .line 666
    :cond_7
    const/4 v4, 0x0

    .line 667
    goto :goto_a

    .line 668
    :cond_8
    const v7, 0x7f0d05c4

    .line 669
    .line 670
    .line 671
    invoke-virtual {v3, v7}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 672
    .line 673
    .line 674
    move-result-object v7

    .line 675
    if-eqz v7, :cond_9

    .line 676
    .line 677
    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 678
    .line 679
    .line 680
    move-result-object v9

    .line 681
    goto :goto_8

    .line 682
    :cond_9
    const/4 v9, 0x0

    .line 683
    :goto_8
    instance-of v10, v9, Landroid/view/ViewGroup;

    .line 684
    .line 685
    if-eqz v10, :cond_a

    .line 686
    .line 687
    check-cast v9, Landroid/view/ViewGroup;

    .line 688
    .line 689
    goto :goto_9

    .line 690
    :cond_a
    const/4 v9, 0x0

    .line 691
    :goto_9
    if-eqz v9, :cond_b

    .line 692
    .line 693
    invoke-virtual {v9, v7}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 694
    .line 695
    .line 696
    :cond_b
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 697
    .line 698
    .line 699
    const/4 v4, 0x0

    .line 700
    invoke-virtual {v5, v4, v4}, Landroid/view/View;->scrollTo(II)V

    .line 701
    .line 702
    .line 703
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 704
    .line 705
    .line 706
    move-result-object v7

    .line 707
    invoke-static {v7}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 708
    .line 709
    .line 710
    move-result-object v7

    .line 711
    const v9, 0x7f040046

    .line 712
    .line 713
    .line 714
    invoke-virtual {v7, v9, v5, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 715
    .line 716
    .line 717
    move-result-object v7

    .line 718
    const-string v4, "null cannot be cast to non-null type com.maxmpz.audioplayer.widget.AudioAnalysisLayout"

    .line 719
    .line 720
    invoke-static {v7, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 721
    .line 722
    .line 723
    check-cast v7, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;

    .line 724
    .line 725
    iget-wide v9, v0, Lׅ/t9;->A:J

    .line 726
    .line 727
    iget-object v4, v0, Lׅ/t9;->X:Ljava/lang/String;

    .line 728
    .line 729
    iget v0, v0, Lׅ/t9;->x:I

    .line 730
    .line 731
    iput-wide v9, v7, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->t:J

    .line 732
    .line 733
    iput-object v4, v7, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->u:Ljava/lang/String;

    .line 734
    .line 735
    iput v0, v7, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v:I

    .line 736
    .line 737
    invoke-virtual {v5, v6}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 738
    .line 739
    .line 740
    move-result v0

    .line 741
    add-int/2addr v0, v8

    .line 742
    invoke-virtual {v5, v7, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 743
    .line 744
    .line 745
    const v0, 0x7f080169

    .line 746
    .line 747
    .line 748
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 749
    .line 750
    .line 751
    move-result-object v0

    .line 752
    const/4 v4, 0x0

    .line 753
    invoke-virtual {v2, v4, v0, v7}, Lcom/maxmpz/widget/base/DialogBehavior;->О(ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 754
    .line 755
    .line 756
    goto :goto_b

    .line 757
    :goto_a
    invoke-virtual {v2, v4, v8}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 758
    .line 759
    .line 760
    :cond_c
    :goto_b
    return-void

    .line 761
    :pswitch_15
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 762
    .line 763
    check-cast v0, Lcom/maxmpz/audioplayer/preference/AlreadyPurchasedRedirectPref;

    .line 764
    .line 765
    sget v2, Lcom/maxmpz/audioplayer/preference/AlreadyPurchasedRedirectPref;->l:I

    .line 766
    .line 767
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/AlreadyPurchasedRedirectPref;->X()Z

    .line 768
    .line 769
    .line 770
    move-result v2

    .line 771
    if-eqz v2, :cond_e

    .line 772
    .line 773
    sget-object v2, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 774
    .line 775
    iget v2, v2, Lׅ/zf0;->А:I

    .line 776
    .line 777
    const/16 v3, 0xe5

    .line 778
    .line 779
    if-lt v2, v3, :cond_d

    .line 780
    .line 781
    const/4 v10, 0x1

    .line 782
    goto :goto_c

    .line 783
    :cond_d
    const/4 v10, 0x0

    .line 784
    :goto_c
    xor-int/lit8 v2, v10, 0x1

    .line 785
    .line 786
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 787
    .line 788
    .line 789
    :cond_e
    return-void

    .line 790
    :pswitch_16
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 791
    .line 792
    check-cast v0, Lcom/maxmpz/widget/app/AlertDialogActivity;

    .line 793
    .line 794
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/AlertDialogActivity;->collapseDialog()V

    .line 795
    .line 796
    .line 797
    return-void

    .line 798
    :pswitch_17
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 799
    .line 800
    check-cast v0, Lׅ/m3;

    .line 801
    .line 802
    iget-object v0, v0, Lׅ/m3;->В:[Lׅ/j3;

    .line 803
    .line 804
    array-length v2, v0

    .line 805
    const/4 v10, 0x0

    .line 806
    :goto_d
    if-ge v10, v2, :cond_f

    .line 807
    .line 808
    aget-object v3, v0, v10

    .line 809
    .line 810
    invoke-interface {v3}, Lׅ/j3;->A()Z

    .line 811
    .line 812
    .line 813
    add-int/lit8 v10, v10, 0x1

    .line 814
    .line 815
    goto :goto_d

    .line 816
    :cond_f
    return-void

    .line 817
    :pswitch_18
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 818
    .line 819
    move-object v2, v0

    .line 820
    check-cast v2, Landroid/app/Activity;

    .line 821
    .line 822
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 823
    .line 824
    .line 825
    move-result v0

    .line 826
    if-nez v0, :cond_19

    .line 827
    .line 828
    sget-object v3, Lׅ/o2;->X:Landroid/os/Handler;

    .line 829
    .line 830
    sget-object v0, Lׅ/o2;->Х:Ljava/lang/reflect/Method;

    .line 831
    .line 832
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 833
    .line 834
    const/16 v10, 0x1c

    .line 835
    .line 836
    if-lt v9, v10, :cond_10

    .line 837
    .line 838
    invoke-virtual {v2}, Landroid/app/Activity;->recreate()V

    .line 839
    .line 840
    .line 841
    goto/16 :goto_13

    .line 842
    .line 843
    :cond_10
    const/16 v10, 0x1b

    .line 844
    .line 845
    const/16 v11, 0x1a

    .line 846
    .line 847
    if-eq v9, v11, :cond_11

    .line 848
    .line 849
    if-ne v9, v10, :cond_12

    .line 850
    .line 851
    :cond_11
    if-nez v0, :cond_12

    .line 852
    .line 853
    goto/16 :goto_12

    .line 854
    .line 855
    :cond_12
    sget-object v12, Lׅ/o2;->х:Ljava/lang/reflect/Method;

    .line 856
    .line 857
    if-nez v12, :cond_13

    .line 858
    .line 859
    sget-object v12, Lׅ/o2;->A:Ljava/lang/reflect/Method;

    .line 860
    .line 861
    if-nez v12, :cond_13

    .line 862
    .line 863
    goto/16 :goto_12

    .line 864
    .line 865
    :cond_13
    :try_start_5
    sget-object v12, Lׅ/o2;->А:Ljava/lang/reflect/Field;

    .line 866
    .line 867
    invoke-virtual {v12, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 868
    .line 869
    .line 870
    move-result-object v12

    .line 871
    if-nez v12, :cond_14

    .line 872
    .line 873
    goto :goto_12

    .line 874
    :cond_14
    sget-object v13, Lׅ/o2;->B:Ljava/lang/reflect/Field;

    .line 875
    .line 876
    invoke-virtual {v13, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 877
    .line 878
    .line 879
    move-result-object v13

    .line 880
    if-nez v13, :cond_15

    .line 881
    .line 882
    goto :goto_12

    .line 883
    :cond_15
    invoke-virtual {v2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 884
    .line 885
    .line 886
    move-result-object v14

    .line 887
    const/16 v19, 0x3

    .line 888
    .line 889
    new-instance v4, Lׅ/n2;

    .line 890
    .line 891
    invoke-direct {v4, v2}, Lׅ/n2;-><init>(Landroid/app/Activity;)V

    .line 892
    .line 893
    .line 894
    invoke-virtual {v14, v4}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 895
    .line 896
    .line 897
    const/16 v20, 0x6

    .line 898
    .line 899
    new-instance v5, Lׅ/xj2;

    .line 900
    .line 901
    invoke-direct {v5, v4, v8, v12}, Lׅ/xj2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 902
    .line 903
    .line 904
    invoke-virtual {v3, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_6

    .line 905
    .line 906
    .line 907
    if-eq v9, v11, :cond_17

    .line 908
    .line 909
    if-ne v9, v10, :cond_16

    .line 910
    .line 911
    goto :goto_e

    .line 912
    :cond_16
    const/4 v5, 0x0

    .line 913
    goto :goto_f

    .line 914
    :cond_17
    :goto_e
    const/4 v5, 0x1

    .line 915
    :goto_f
    if-eqz v5, :cond_18

    .line 916
    .line 917
    const/16 v18, 0x0

    .line 918
    .line 919
    :try_start_6
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 920
    .line 921
    .line 922
    move-result-object v5

    .line 923
    const/16 v9, 0x9

    .line 924
    .line 925
    new-array v9, v9, [Ljava/lang/Object;

    .line 926
    .line 927
    aput-object v12, v9, v18

    .line 928
    .line 929
    const/16 v17, 0x0

    .line 930
    .line 931
    aput-object v17, v9, v8

    .line 932
    .line 933
    aput-object v17, v9, v7

    .line 934
    .line 935
    aput-object v5, v9, v19

    .line 936
    .line 937
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 938
    .line 939
    aput-object v5, v9, v6

    .line 940
    .line 941
    const/4 v15, 0x5

    .line 942
    aput-object v17, v9, v15

    .line 943
    .line 944
    aput-object v17, v9, v20

    .line 945
    .line 946
    const/16 v16, 0x7

    .line 947
    .line 948
    aput-object v5, v9, v16

    .line 949
    .line 950
    const/16 v6, 0x8

    .line 951
    .line 952
    aput-object v5, v9, v6

    .line 953
    .line 954
    invoke-virtual {v0, v13, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 955
    .line 956
    .line 957
    goto :goto_10

    .line 958
    :catchall_5
    move-exception v0

    .line 959
    goto :goto_11

    .line 960
    :cond_18
    invoke-virtual {v2}, Landroid/app/Activity;->recreate()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 961
    .line 962
    .line 963
    :goto_10
    :try_start_7
    new-instance v0, Lׅ/xj2;

    .line 964
    .line 965
    invoke-direct {v0, v14, v7, v4}, Lׅ/xj2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 966
    .line 967
    .line 968
    invoke-virtual {v3, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 969
    .line 970
    .line 971
    goto :goto_13

    .line 972
    :goto_11
    new-instance v5, Lׅ/xj2;

    .line 973
    .line 974
    invoke-direct {v5, v14, v7, v4}, Lׅ/xj2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 975
    .line 976
    .line 977
    invoke-virtual {v3, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 978
    .line 979
    .line 980
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 981
    :catchall_6
    :goto_12
    invoke-virtual {v2}, Landroid/app/Activity;->recreate()V

    .line 982
    .line 983
    .line 984
    :cond_19
    :goto_13
    return-void

    .line 985
    :pswitch_19
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 986
    .line 987
    check-cast v0, Lׅ/u0;

    .line 988
    .line 989
    iget-object v2, v0, Lׅ/u0;->B:Ljava/lang/Object;

    .line 990
    .line 991
    check-cast v2, Lׅ/v0;

    .line 992
    .line 993
    invoke-virtual {v2}, Lׅ/v0;->В()I

    .line 994
    .line 995
    .line 996
    move-result v3

    .line 997
    iget-object v2, v2, Lׅ/v0;->y:Landroid/os/Handler;

    .line 998
    .line 999
    new-instance v4, Lׅ/s0;

    .line 1000
    .line 1001
    invoke-direct {v4, v3, v8, v0}, Lׅ/s0;-><init>(IILjava/lang/Object;)V

    .line 1002
    .line 1003
    .line 1004
    invoke-virtual {v2, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1005
    .line 1006
    .line 1007
    return-void

    .line 1008
    :pswitch_1a
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 1009
    .line 1010
    check-cast v0, Lׅ/v0;

    .line 1011
    .line 1012
    iget-object v2, v0, Lׅ/v0;->Х:Lׅ/g7;

    .line 1013
    .line 1014
    if-eqz v2, :cond_1a

    .line 1015
    .line 1016
    invoke-virtual {v2}, Lׅ/g7;->В()V

    .line 1017
    .line 1018
    .line 1019
    const/4 v3, 0x0

    .line 1020
    iput-object v3, v0, Lׅ/v0;->Х:Lׅ/g7;

    .line 1021
    .line 1022
    goto :goto_14

    .line 1023
    :cond_1a
    const/4 v3, 0x0

    .line 1024
    :goto_14
    iget-object v2, v0, Lׅ/v0;->х:Lׅ/ch;

    .line 1025
    .line 1026
    if-eqz v2, :cond_1b

    .line 1027
    .line 1028
    invoke-interface {v2}, Lׅ/ch;->destroy()V

    .line 1029
    .line 1030
    .line 1031
    iput-object v3, v0, Lׅ/v0;->х:Lׅ/ch;

    .line 1032
    .line 1033
    :cond_1b
    return-void

    .line 1034
    :pswitch_1b
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 1035
    .line 1036
    check-cast v0, Lׅ/О;

    .line 1037
    .line 1038
    invoke-virtual {v0}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 1039
    .line 1040
    .line 1041
    return-void

    .line 1042
    :pswitch_1c
    iget-object v0, v1, Lׅ/Н;->A:Ljava/lang/Object;

    .line 1043
    .line 1044
    check-cast v0, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 1045
    .line 1046
    sget-boolean v2, Lcom/maxmpz/widget/player/list/AAItemView;->l0:Z

    .line 1047
    .line 1048
    const/4 v4, 0x0

    .line 1049
    invoke-virtual {v0, v4}, Landroid/view/View;->setPressed(Z)V

    .line 1050
    .line 1051
    .line 1052
    return-void

    .line 1053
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
