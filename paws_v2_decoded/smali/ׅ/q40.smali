.class public final Lׅ/q40;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Lׅ/z4;

.field public final B:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

.field public X:Z

.field public x:Z

.field public y:Z

.field public final А:Lcom/maxmpz/widget/MsgBus;

.field public final В:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

.field public Х:Z

.field public у:J

.field public х:Z


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/q40;->В:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 5
    .line 6
    iput-object p1, p0, Lׅ/q40;->B:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 7
    .line 8
    const v0, 0x7f0d015b

    .line 9
    .line 10
    .line 11
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lׅ/q40;->А:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final B(Lׅ/gk1;Ljava/lang/String;Landroid/os/Bundle;Lׅ/vl1;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/q40;->B:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1, v0, p2}, Lׅ/gk1;->x(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {p1, v0, v1, v2}, Lׅ/gk1;->Р(Landroid/content/Context;Landroid/net/Uri;Z)Landroid/content/ContentProviderClient;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    if-eqz p4, :cond_0

    .line 15
    .line 16
    iget-boolean v0, p4, Lׅ/vl1;->B:Z

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    invoke-static {p3, p4}, Lׅ/s21;->x(Landroid/os/Bundle;Lׅ/vl1;)Landroid/os/Bundle;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    const-string p4, "com.maxmpz.audioplayer:rescan"

    .line 29
    .line 30
    const-string v0, ""

    .line 31
    .line 32
    invoke-virtual {p1, p4, v0, p3}, Landroid/content/ContentProviderClient;->call(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void

    .line 36
    :goto_1
    instance-of p3, p1, Ljava/lang/Exception;

    .line 37
    .line 38
    if-eqz p3, :cond_2

    .line 39
    .line 40
    new-instance p3, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string p4, "path="

    .line 43
    .line 44
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    const-string p3, "FolderScanner3"

    .line 55
    .line 56
    invoke-static {p3, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    throw p1
.end method

.method public final А(Landroid/content/Intent;)Lׅ/n40;
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    sget-object v2, Lׅ/o40;->A:Lׅ/o40;

    .line 6
    .line 7
    sget-object v10, Lׅ/o40;->X:Lׅ/o40;

    .line 8
    .line 9
    const-string v11, "com.maxmpz.audioplayer.ACTION_DIRS_SCAN_FINISHED"

    .line 10
    .line 11
    const-string v12, ""

    .line 12
    .line 13
    const-string v3, "fastScan"

    .line 14
    .line 15
    const/4 v13, 0x0

    .line 16
    invoke-virtual {v0, v3, v13}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    iput-boolean v3, v1, Lׅ/q40;->Х:Z

    .line 21
    .line 22
    const-string v3, "eraseTags"

    .line 23
    .line 24
    invoke-virtual {v0, v3, v13}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    iput-boolean v3, v1, Lׅ/q40;->х:Z

    .line 29
    .line 30
    const-string v3, "fullRescan"

    .line 31
    .line 32
    invoke-virtual {v0, v3, v13}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    iput-boolean v3, v1, Lׅ/q40;->x:Z

    .line 37
    .line 38
    const-string v3, "scanProviders"

    .line 39
    .line 40
    const/4 v4, 0x1

    .line 41
    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    iput-boolean v3, v1, Lׅ/q40;->X:Z

    .line 46
    .line 47
    sget-object v3, Lׅ/a20;->р:Lׅ/mt1;

    .line 48
    .line 49
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 50
    .line 51
    iput-boolean v3, v1, Lׅ/q40;->y:Z

    .line 52
    .line 53
    sget v9, Lׅ/r40;->В:I

    .line 54
    .line 55
    const-string v3, "path"

    .line 56
    .line 57
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    const/4 v14, 0x0

    .line 62
    if-eqz v3, :cond_0

    .line 63
    .line 64
    invoke-static {v3}, Lׅ/s21;->v(Ljava/lang/String;)Lׅ/wl1;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    move-object v3, v14

    .line 70
    :goto_0
    if-eqz v3, :cond_1

    .line 71
    .line 72
    iget-object v3, v3, Lׅ/wl1;->B:Lׅ/vl1;

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    move-object v3, v14

    .line 76
    :goto_1
    iget-object v4, v1, Lׅ/q40;->В:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 77
    .line 78
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    const-string v5, "__DbAPI"

    .line 83
    .line 84
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    const-string v5, "null cannot be cast to non-null type com.maxmpz.audioplayer.data.DbAPI"

    .line 89
    .line 90
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    check-cast v4, Lׅ/hr;

    .line 94
    .line 95
    invoke-interface {v4}, Lׅ/hr;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 96
    .line 97
    .line 98
    move-result-object v16

    .line 99
    const-string v4, "FolderScanner3"

    .line 100
    .line 101
    if-nez v16, :cond_2

    .line 102
    .line 103
    new-instance v0, Ljava/lang/Exception;

    .line 104
    .line 105
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 106
    .line 107
    .line 108
    const-string v2, "no db"

    .line 109
    .line 110
    invoke-static {v4, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 111
    .line 112
    .line 113
    new-instance v0, Lׅ/n40;

    .line 114
    .line 115
    invoke-direct {v0, v10, v14, v14}, Lׅ/n40;-><init>(Lׅ/o40;Ljava/lang/String;Lׅ/z4;)V

    .line 116
    .line 117
    .line 118
    return-object v0

    .line 119
    :cond_2
    sget-object v5, Lׅ/ei1;->x:Lׅ/jp;

    .line 120
    .line 121
    iget-object v6, v1, Lׅ/q40;->В:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 122
    .line 123
    invoke-virtual {v5, v6}, Lׅ/jp;->X(Landroid/content/Context;)Lׅ/g7;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    iget-object v6, v5, Lׅ/g7;->A:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v6, [Ljava/lang/String;

    .line 130
    .line 131
    array-length v7, v6

    .line 132
    if-nez v7, :cond_4

    .line 133
    .line 134
    iget-boolean v7, v1, Lׅ/q40;->Х:Z

    .line 135
    .line 136
    if-eqz v7, :cond_4

    .line 137
    .line 138
    const-string v0, "Found no selected Folders, skipping scan"

    .line 139
    .line 140
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 141
    .line 142
    .line 143
    if-eqz v3, :cond_3

    .line 144
    .line 145
    new-instance v0, Lׅ/n40;

    .line 146
    .line 147
    invoke-direct {v0, v2, v14, v14}, Lׅ/n40;-><init>(Lׅ/o40;Ljava/lang/String;Lׅ/z4;)V

    .line 148
    .line 149
    .line 150
    return-object v0

    .line 151
    :cond_3
    new-instance v0, Lׅ/n40;

    .line 152
    .line 153
    invoke-direct {v0, v10, v14, v14}, Lׅ/n40;-><init>(Lׅ/o40;Ljava/lang/String;Lׅ/z4;)V

    .line 154
    .line 155
    .line 156
    return-object v0

    .line 157
    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 158
    .line 159
    .line 160
    move-result-wide v7

    .line 161
    const/16 v15, 0x3e8

    .line 162
    .line 163
    int-to-long v13, v15

    .line 164
    div-long/2addr v7, v13

    .line 165
    iput-wide v7, v1, Lׅ/q40;->у:J

    .line 166
    .line 167
    new-instance v7, Lׅ/gk1;

    .line 168
    .line 169
    invoke-direct {v7}, Lׅ/gk1;-><init>()V

    .line 170
    .line 171
    .line 172
    if-eqz v3, :cond_e

    .line 173
    .line 174
    new-instance v8, Lׅ/pi;

    .line 175
    .line 176
    const/4 v13, 0x2

    .line 177
    invoke-direct {v8, v1, v13, v7}, Lׅ/pi;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    iget-boolean v13, v3, Lׅ/vl1;->B:Z

    .line 181
    .line 182
    iget-object v14, v3, Lׅ/vl1;->В:Ljava/lang/String;

    .line 183
    .line 184
    if-eqz v13, :cond_5

    .line 185
    .line 186
    new-instance v8, Lׅ/wx;

    .line 187
    .line 188
    const/4 v13, 0x0

    .line 189
    invoke-direct {v8, v3, v13}, Lׅ/wx;-><init>(Lׅ/vl1;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    move-object/from16 v18, v3

    .line 193
    .line 194
    move-object/from16 v25, v4

    .line 195
    .line 196
    move-object v3, v8

    .line 197
    goto/16 :goto_6

    .line 198
    .line 199
    :cond_5
    array-length v13, v6

    .line 200
    const/4 v15, 0x0

    .line 201
    :goto_2
    if-ge v15, v13, :cond_7

    .line 202
    .line 203
    aget-object v0, v6, v15

    .line 204
    .line 205
    invoke-static {v0}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 206
    .line 207
    .line 208
    move-result v17

    .line 209
    if-nez v17, :cond_6

    .line 210
    .line 211
    invoke-static {v14, v0}, Lkotlin/text/StringsKt;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 212
    .line 213
    .line 214
    move-result v17

    .line 215
    if-eqz v17, :cond_6

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_6
    add-int/lit8 v15, v15, 0x1

    .line 219
    .line 220
    move-object/from16 v0, p1

    .line 221
    .line 222
    goto :goto_2

    .line 223
    :cond_7
    const/4 v0, 0x0

    .line 224
    :goto_3
    const-string v13, "ScanUtils"

    .line 225
    .line 226
    if-nez v0, :cond_8

    .line 227
    .line 228
    const-string v0, "Target is not inside a selected Music Folder target="

    .line 229
    .line 230
    invoke-static {v0, v14, v13}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    move-object/from16 v18, v3

    .line 234
    .line 235
    move-object/from16 v25, v4

    .line 236
    .line 237
    :goto_4
    const/4 v3, 0x0

    .line 238
    goto/16 :goto_6

    .line 239
    .line 240
    :cond_8
    invoke-static {v0}, Lׅ/vp0;->F(Ljava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    move-object v15, v14

    .line 245
    :goto_5
    invoke-virtual {v8, v15}, Lׅ/pi;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v17

    .line 249
    check-cast v17, Ljava/lang/Boolean;

    .line 250
    .line 251
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Boolean;->booleanValue()Z

    .line 252
    .line 253
    .line 254
    move-result v17

    .line 255
    move-object/from16 v18, v3

    .line 256
    .line 257
    const-string v3, " effective="

    .line 258
    .line 259
    move-object/from16 v25, v4

    .line 260
    .line 261
    const-string v4, " root="

    .line 262
    .line 263
    if-nez v17, :cond_c

    .line 264
    .line 265
    invoke-static {v15, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 266
    .line 267
    .line 268
    move-result v17

    .line 269
    if-eqz v17, :cond_9

    .line 270
    .line 271
    new-instance v3, Ljava/lang/StringBuilder;

    .line 272
    .line 273
    const-string v8, "Selected Music Folder is inaccessible target="

    .line 274
    .line 275
    invoke-direct {v3, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    invoke-static {v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 292
    .line 293
    .line 294
    goto :goto_4

    .line 295
    :cond_9
    invoke-static {v15}, Lׅ/vp0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v15

    .line 299
    invoke-static {v15}, Lׅ/vp0;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v15

    .line 303
    if-nez v15, :cond_a

    .line 304
    .line 305
    goto :goto_4

    .line 306
    :cond_a
    invoke-static {v15}, Lׅ/vp0;->F(Ljava/lang/String;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v15

    .line 310
    invoke-static {v15, v0}, Lkotlin/text/StringsKt;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 311
    .line 312
    .line 313
    move-result v17

    .line 314
    if-nez v17, :cond_b

    .line 315
    .line 316
    const-string v8, "Accessible-parent walk left selected Music Folder target="

    .line 317
    .line 318
    invoke-static {v8, v14, v3, v15, v4}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    move-result-object v3

    .line 322
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    invoke-static {v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 330
    .line 331
    .line 332
    goto :goto_4

    .line 333
    :cond_b
    move-object/from16 v3, v18

    .line 334
    .line 335
    move-object/from16 v4, v25

    .line 336
    .line 337
    goto :goto_5

    .line 338
    :cond_c
    invoke-static {v15}, Lׅ/s21;->v(Ljava/lang/String;)Lׅ/wl1;

    .line 339
    .line 340
    .line 341
    move-result-object v8

    .line 342
    iget-object v8, v8, Lׅ/wl1;->B:Lׅ/vl1;

    .line 343
    .line 344
    if-nez v8, :cond_d

    .line 345
    .line 346
    const-string v8, "Failed to parse effective target="

    .line 347
    .line 348
    invoke-static {v8, v14, v3, v15, v4}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    move-result-object v3

    .line 352
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 353
    .line 354
    .line 355
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-static {v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 360
    .line 361
    .line 362
    goto :goto_4

    .line 363
    :cond_d
    new-instance v3, Lׅ/wx;

    .line 364
    .line 365
    invoke-direct {v3, v8, v0}, Lׅ/wx;-><init>(Lׅ/vl1;Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    :goto_6
    move-object/from16 v24, v7

    .line 369
    .line 370
    move-object v7, v3

    .line 371
    goto :goto_7

    .line 372
    :cond_e
    move-object/from16 v18, v3

    .line 373
    .line 374
    move-object/from16 v25, v4

    .line 375
    .line 376
    move-object/from16 v24, v7

    .line 377
    .line 378
    const/4 v7, 0x0

    .line 379
    :goto_7
    if-eqz v18, :cond_f

    .line 380
    .line 381
    if-nez v7, :cond_f

    .line 382
    .line 383
    invoke-virtual/range {v24 .. v24}, Lׅ/gk1;->close()V

    .line 384
    .line 385
    .line 386
    new-instance v0, Lׅ/n40;

    .line 387
    .line 388
    const/4 v13, 0x0

    .line 389
    invoke-direct {v0, v2, v13, v13}, Lׅ/n40;-><init>(Lׅ/o40;Ljava/lang/String;Lׅ/z4;)V

    .line 390
    .line 391
    .line 392
    return-object v0

    .line 393
    :cond_f
    new-instance v4, Lׅ/sx1;

    .line 394
    .line 395
    iget-object v0, v1, Lׅ/q40;->B:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 396
    .line 397
    iget-boolean v2, v1, Lׅ/q40;->x:Z

    .line 398
    .line 399
    iget-object v3, v5, Lׅ/g7;->X:Ljava/lang/Object;

    .line 400
    .line 401
    check-cast v3, [Ljava/lang/String;

    .line 402
    .line 403
    invoke-direct {v4, v0, v2, v6, v3}, Lׅ/sx1;-><init>(Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;Z[Ljava/lang/String;[Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    new-instance v15, Lׅ/s40;

    .line 407
    .line 408
    iget-boolean v0, v1, Lׅ/q40;->X:Z

    .line 409
    .line 410
    iget-boolean v2, v1, Lׅ/q40;->x:Z

    .line 411
    .line 412
    iget-boolean v3, v1, Lׅ/q40;->y:Z

    .line 413
    .line 414
    iget-wide v13, v1, Lׅ/q40;->у:J

    .line 415
    .line 416
    if-eqz v7, :cond_10

    .line 417
    .line 418
    iget-object v5, v7, Lׅ/wx;->В:Lׅ/vl1;

    .line 419
    .line 420
    if-eqz v5, :cond_10

    .line 421
    .line 422
    iget-object v5, v5, Lׅ/vl1;->Х:Ljava/lang/String;

    .line 423
    .line 424
    move-object/from16 v23, v5

    .line 425
    .line 426
    :goto_8
    move/from16 v18, v0

    .line 427
    .line 428
    move/from16 v19, v2

    .line 429
    .line 430
    move/from16 v20, v3

    .line 431
    .line 432
    move-object/from16 v17, v4

    .line 433
    .line 434
    move-wide/from16 v21, v13

    .line 435
    .line 436
    goto :goto_9

    .line 437
    :cond_10
    const/16 v23, 0x0

    .line 438
    .line 439
    goto :goto_8

    .line 440
    :goto_9
    invoke-direct/range {v15 .. v24}, Lׅ/s40;-><init>(Landroid/database/sqlite/SQLiteDatabase;Lׅ/sx1;ZZZJLjava/lang/String;Lׅ/gk1;)V

    .line 441
    .line 442
    .line 443
    iget-object v0, v1, Lׅ/q40;->А:Lcom/maxmpz/widget/MsgBus;

    .line 444
    .line 445
    const v2, 0x7f0d0045

    .line 446
    .line 447
    .line 448
    const/4 v3, 0x0

    .line 449
    const/4 v13, 0x0

    .line 450
    invoke-interface {v0, v2, v3, v3, v13}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    new-instance v13, Landroid/content/Intent;

    .line 454
    .line 455
    const-string v0, "com.maxmpz.audioplayer.ACTION_DIRS_SCAN_STARTED"

    .line 456
    .line 457
    invoke-direct {v13, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    iget-object v0, v1, Lׅ/q40;->В:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 461
    .line 462
    invoke-virtual {v0, v13}, Landroid/content/Context;->sendStickyBroadcast(Landroid/content/Intent;)V

    .line 463
    .line 464
    .line 465
    const v14, 0x7f0d0046

    .line 466
    .line 467
    .line 468
    :try_start_0
    invoke-virtual/range {v16 .. v16}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 469
    .line 470
    .line 471
    move-result v0

    .line 472
    if-eqz v0, :cond_11

    .line 473
    .line 474
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 475
    .line 476
    .line 477
    move-result-object v8
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 478
    move-object v5, v6

    .line 479
    move-object v3, v15

    .line 480
    move-object/from16 v2, v16

    .line 481
    .line 482
    move-object/from16 v4, v17

    .line 483
    .line 484
    move-object/from16 v6, v24

    .line 485
    .line 486
    move-object/from16 v15, v25

    .line 487
    .line 488
    :try_start_1
    invoke-virtual/range {v1 .. v9}, Lׅ/q40;->В(Landroid/database/sqlite/SQLiteDatabase;Lׅ/s40;Lׅ/sx1;[Ljava/lang/String;Lׅ/gk1;Lׅ/wx;Landroid/os/Bundle;I)Lׅ/o40;

    .line 489
    .line 490
    .line 491
    move-result-object v10
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 492
    move-object/from16 v24, v6

    .line 493
    .line 494
    goto :goto_b

    .line 495
    :catchall_0
    move-exception v0

    .line 496
    move-object/from16 v24, v6

    .line 497
    .line 498
    :goto_a
    move-object v2, v0

    .line 499
    goto/16 :goto_11

    .line 500
    .line 501
    :catch_0
    move-exception v0

    .line 502
    move-object/from16 v24, v6

    .line 503
    .line 504
    goto :goto_d

    .line 505
    :catchall_1
    move-exception v0

    .line 506
    move-object/from16 v15, v25

    .line 507
    .line 508
    goto :goto_a

    .line 509
    :catch_1
    move-exception v0

    .line 510
    move-object/from16 v15, v25

    .line 511
    .line 512
    goto :goto_d

    .line 513
    :cond_11
    move-object/from16 v15, v25

    .line 514
    .line 515
    :try_start_2
    const-string v0, "db is closed, skipping scan"

    .line 516
    .line 517
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 518
    .line 519
    .line 520
    :goto_b
    iget-object v0, v1, Lׅ/q40;->В:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 521
    .line 522
    invoke-virtual {v0, v13}, Landroid/content/Context;->removeStickyBroadcast(Landroid/content/Intent;)V

    .line 523
    .line 524
    .line 525
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 526
    .line 527
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 528
    .line 529
    if-nez v0, :cond_12

    .line 530
    .line 531
    const/4 v3, 0x0

    .line 532
    sput v3, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 533
    .line 534
    iget-object v0, v1, Lׅ/q40;->А:Lcom/maxmpz/widget/MsgBus;

    .line 535
    .line 536
    const/4 v13, 0x0

    .line 537
    invoke-interface {v0, v14, v3, v3, v13}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 538
    .line 539
    .line 540
    new-instance v0, Landroid/content/Intent;

    .line 541
    .line 542
    invoke-direct {v0, v11}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 543
    .line 544
    .line 545
    :goto_c
    iget-object v2, v1, Lׅ/q40;->В:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 546
    .line 547
    invoke-virtual {v2, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 548
    .line 549
    .line 550
    :cond_12
    :try_start_3
    invoke-virtual/range {v24 .. v24}, Lׅ/gk1;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 551
    .line 552
    .line 553
    goto :goto_e

    .line 554
    :catchall_2
    move-exception v0

    .line 555
    invoke-static {v15, v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 556
    .line 557
    .line 558
    goto :goto_e

    .line 559
    :catchall_3
    move-exception v0

    .line 560
    goto :goto_a

    .line 561
    :catch_2
    move-exception v0

    .line 562
    :goto_d
    :try_start_4
    const-string v2, "failed to scan"

    .line 563
    .line 564
    invoke-static {v15, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 565
    .line 566
    .line 567
    iget-object v0, v1, Lׅ/q40;->В:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 568
    .line 569
    invoke-virtual {v0, v13}, Landroid/content/Context;->removeStickyBroadcast(Landroid/content/Intent;)V

    .line 570
    .line 571
    .line 572
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 573
    .line 574
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 575
    .line 576
    if-nez v0, :cond_12

    .line 577
    .line 578
    const/4 v3, 0x0

    .line 579
    sput v3, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 580
    .line 581
    iget-object v0, v1, Lׅ/q40;->А:Lcom/maxmpz/widget/MsgBus;

    .line 582
    .line 583
    const/4 v13, 0x0

    .line 584
    invoke-interface {v0, v14, v3, v3, v13}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 585
    .line 586
    .line 587
    new-instance v0, Landroid/content/Intent;

    .line 588
    .line 589
    invoke-direct {v0, v11}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    goto :goto_c

    .line 593
    :goto_e
    sget-object v0, Lׅ/o40;->B:Lׅ/o40;

    .line 594
    .line 595
    if-ne v10, v0, :cond_13

    .line 596
    .line 597
    if-eqz v7, :cond_13

    .line 598
    .line 599
    iget-object v2, v7, Lׅ/wx;->В:Lׅ/vl1;

    .line 600
    .line 601
    if-eqz v2, :cond_13

    .line 602
    .line 603
    iget-object v13, v2, Lׅ/vl1;->В:Ljava/lang/String;

    .line 604
    .line 605
    goto :goto_f

    .line 606
    :cond_13
    const/4 v13, 0x0

    .line 607
    :goto_f
    if-ne v10, v0, :cond_14

    .line 608
    .line 609
    iget-object v14, v1, Lׅ/q40;->A:Lׅ/z4;

    .line 610
    .line 611
    goto :goto_10

    .line 612
    :cond_14
    const/4 v14, 0x0

    .line 613
    :goto_10
    new-instance v0, Lׅ/n40;

    .line 614
    .line 615
    invoke-direct {v0, v10, v13, v14}, Lׅ/n40;-><init>(Lׅ/o40;Ljava/lang/String;Lׅ/z4;)V

    .line 616
    .line 617
    .line 618
    return-object v0

    .line 619
    :goto_11
    iget-object v0, v1, Lׅ/q40;->В:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 620
    .line 621
    invoke-virtual {v0, v13}, Landroid/content/Context;->removeStickyBroadcast(Landroid/content/Intent;)V

    .line 622
    .line 623
    .line 624
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 625
    .line 626
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 627
    .line 628
    if-nez v0, :cond_15

    .line 629
    .line 630
    const/4 v3, 0x0

    .line 631
    sput v3, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 632
    .line 633
    iget-object v0, v1, Lׅ/q40;->А:Lcom/maxmpz/widget/MsgBus;

    .line 634
    .line 635
    const/4 v13, 0x0

    .line 636
    invoke-interface {v0, v14, v3, v3, v13}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 637
    .line 638
    .line 639
    new-instance v0, Landroid/content/Intent;

    .line 640
    .line 641
    invoke-direct {v0, v11}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 642
    .line 643
    .line 644
    iget-object v3, v1, Lׅ/q40;->В:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 645
    .line 646
    invoke-virtual {v3, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 647
    .line 648
    .line 649
    :cond_15
    :try_start_5
    invoke-virtual/range {v24 .. v24}, Lׅ/gk1;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 650
    .line 651
    .line 652
    goto :goto_12

    .line 653
    :catchall_4
    move-exception v0

    .line 654
    invoke-static {v15, v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 655
    .line 656
    .line 657
    :goto_12
    throw v2
.end method

.method public final В(Landroid/database/sqlite/SQLiteDatabase;Lׅ/s40;Lׅ/sx1;[Ljava/lang/String;Lׅ/gk1;Lׅ/wx;Landroid/os/Bundle;I)Lׅ/o40;
    .locals 27

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    move-object/from16 v14, p4

    .line 4
    .line 5
    move-object/from16 v0, p6

    .line 6
    .line 7
    const/4 v15, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/wx;->В:Lׅ/vl1;

    .line 11
    .line 12
    move-object v7, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v7, v15

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v1, v0, Lׅ/wx;->B:Ljava/lang/String;

    .line 18
    .line 19
    move-object v8, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object v8, v15

    .line 22
    :goto_1
    const/4 v9, 0x1

    .line 23
    invoke-static {v9}, Landroid/os/Process;->setThreadPriority(I)V

    .line 24
    .line 25
    .line 26
    sget-boolean v1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 27
    .line 28
    sget-boolean v1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 29
    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    sget-object v0, Lׅ/o40;->x:Lׅ/o40;

    .line 33
    .line 34
    return-object v0

    .line 35
    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 36
    .line 37
    .line 38
    move-result-wide v16

    .line 39
    invoke-static/range {p1 .. p1}, Lׅ/s21;->C(Landroid/database/sqlite/SQLiteDatabase;)Lׅ/z4;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, v4, Lׅ/q40;->A:Lׅ/z4;

    .line 44
    .line 45
    iget-boolean v1, v4, Lׅ/q40;->X:Z

    .line 46
    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    new-instance v1, Ljava/util/HashMap;

    .line 50
    .line 51
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 52
    .line 53
    .line 54
    move-object v10, v1

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    move-object v10, v15

    .line 57
    :goto_2
    iget-boolean v1, v4, Lׅ/q40;->Х:Z

    .line 58
    .line 59
    const v11, 0x7f0d03d5

    .line 60
    .line 61
    .line 62
    const/4 v12, 0x0

    .line 63
    if-nez v1, :cond_4

    .line 64
    .line 65
    iget-object v1, v4, Lׅ/q40;->А:Lcom/maxmpz/widget/MsgBus;

    .line 66
    .line 67
    invoke-interface {v1, v11, v12, v12, v15}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_4
    new-instance v13, Lcom/maxmpz/audioplayer/scanner/folder/В;

    .line 71
    .line 72
    iget-object v1, v4, Lׅ/q40;->В:Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 73
    .line 74
    iget-wide v2, v4, Lׅ/q40;->у:J

    .line 75
    .line 76
    move-object/from16 v18, v7

    .line 77
    .line 78
    iget-boolean v7, v4, Lׅ/q40;->Х:Z

    .line 79
    .line 80
    move-object/from16 v19, v8

    .line 81
    .line 82
    iget-boolean v8, v4, Lׅ/q40;->x:Z

    .line 83
    .line 84
    const/16 v20, 0x1

    .line 85
    .line 86
    iget-boolean v9, v4, Lׅ/q40;->х:Z

    .line 87
    .line 88
    move-object/from16 v21, v10

    .line 89
    .line 90
    iget-boolean v10, v4, Lׅ/q40;->y:Z

    .line 91
    .line 92
    if-eqz v0, :cond_6

    .line 93
    .line 94
    iget-object v0, v0, Lׅ/wx;->В:Lׅ/vl1;

    .line 95
    .line 96
    iget-boolean v5, v0, Lׅ/vl1;->B:Z

    .line 97
    .line 98
    if-eqz v5, :cond_5

    .line 99
    .line 100
    move-object v0, v15

    .line 101
    goto :goto_3

    .line 102
    :cond_5
    iget-object v0, v0, Lׅ/vl1;->В:Ljava/lang/String;

    .line 103
    .line 104
    :goto_3
    move-object v11, v0

    .line 105
    :goto_4
    const v22, 0x7f0d03d5

    .line 106
    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_6
    move-object v11, v15

    .line 110
    goto :goto_4

    .line 111
    :goto_5
    new-instance v0, Lׅ/p40;

    .line 112
    .line 113
    move-wide v5, v2

    .line 114
    const-class v3, Lׅ/q40;

    .line 115
    .line 116
    move-wide/from16 v23, v5

    .line 117
    .line 118
    const-string v5, "sendProgress"

    .line 119
    .line 120
    const-string v6, "sendProgress(II)V"

    .line 121
    .line 122
    const/4 v2, 0x0

    .line 123
    move-object/from16 v25, v1

    .line 124
    .line 125
    const/4 v1, 0x2

    .line 126
    invoke-direct/range {v0 .. v6}, Lׅ/p40;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    move-object/from16 v3, p1

    .line 130
    .line 131
    move-object/from16 v4, p3

    .line 132
    .line 133
    move/from16 v12, p8

    .line 134
    .line 135
    move-object v1, v13

    .line 136
    move-object/from16 v15, v19

    .line 137
    .line 138
    move-object/from16 v26, v21

    .line 139
    .line 140
    move-wide/from16 v5, v23

    .line 141
    .line 142
    move-object/from16 v2, v25

    .line 143
    .line 144
    move-object v13, v0

    .line 145
    move-object/from16 v0, v18

    .line 146
    .line 147
    const/16 v18, 0x0

    .line 148
    .line 149
    invoke-direct/range {v1 .. v13}, Lcom/maxmpz/audioplayer/scanner/folder/В;-><init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sx1;JZZZZLjava/lang/String;ILׅ/p40;)V

    .line 150
    .line 151
    .line 152
    :try_start_0
    new-instance v2, Ljava/util/ArrayList;

    .line 153
    .line 154
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 155
    .line 156
    .line 157
    array-length v4, v14

    .line 158
    const/4 v9, 0x0

    .line 159
    const/4 v12, 0x0

    .line 160
    :goto_6
    if-ge v12, v4, :cond_1a

    .line 161
    .line 162
    aget-object v5, v14, v12

    .line 163
    .line 164
    if-eqz v5, :cond_7

    .line 165
    .line 166
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    if-nez v6, :cond_8

    .line 171
    .line 172
    :cond_7
    const/4 v8, 0x1

    .line 173
    move-object/from16 v6, p0

    .line 174
    .line 175
    move-object/from16 v7, p5

    .line 176
    .line 177
    move-object/from16 v11, p7

    .line 178
    .line 179
    move-object/from16 v10, v26

    .line 180
    .line 181
    goto/16 :goto_14

    .line 182
    .line 183
    :cond_8
    invoke-static {v5}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 184
    .line 185
    .line 186
    move-result v6

    .line 187
    if-eqz v0, :cond_9

    .line 188
    .line 189
    iget-boolean v7, v0, Lׅ/vl1;->B:Z

    .line 190
    .line 191
    if-ne v7, v6, :cond_7

    .line 192
    .line 193
    goto :goto_7

    .line 194
    :catchall_0
    move-exception v0

    .line 195
    move-object/from16 v6, p0

    .line 196
    .line 197
    goto/16 :goto_19

    .line 198
    .line 199
    :cond_9
    :goto_7
    if-eqz v0, :cond_a

    .line 200
    .line 201
    iget-boolean v7, v0, Lׅ/vl1;->B:Z

    .line 202
    .line 203
    if-nez v7, :cond_a

    .line 204
    .line 205
    invoke-static {v5, v15}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 206
    .line 207
    .line 208
    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 209
    if-eqz v7, :cond_7

    .line 210
    .line 211
    :cond_a
    if-eqz v6, :cond_19

    .line 212
    .line 213
    move-object/from16 v6, p0

    .line 214
    .line 215
    :try_start_1
    iget-boolean v7, v6, Lׅ/q40;->X:Z

    .line 216
    .line 217
    if-nez v7, :cond_b

    .line 218
    .line 219
    :goto_8
    move-object/from16 v7, p5

    .line 220
    .line 221
    move-object/from16 v11, p7

    .line 222
    .line 223
    move-object/from16 v10, v26

    .line 224
    .line 225
    const/4 v8, 0x1

    .line 226
    goto/16 :goto_14

    .line 227
    .line 228
    :cond_b
    if-eqz v0, :cond_15

    .line 229
    .line 230
    iget-boolean v7, v0, Lׅ/vl1;->B:Z

    .line 231
    .line 232
    const/4 v8, 0x1

    .line 233
    if-ne v7, v8, :cond_15

    .line 234
    .line 235
    iget-object v7, v0, Lׅ/vl1;->х:Ljava/lang/String;

    .line 236
    .line 237
    if-nez v7, :cond_c

    .line 238
    .line 239
    iget-object v7, v0, Lׅ/vl1;->В:Ljava/lang/String;

    .line 240
    .line 241
    :cond_c
    invoke-static {v8, v5}, Lׅ/yy1;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v10

    .line 245
    if-eqz v10, :cond_e

    .line 246
    .line 247
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 248
    .line 249
    .line 250
    move-result v8

    .line 251
    if-nez v8, :cond_d

    .line 252
    .line 253
    goto :goto_a

    .line 254
    :cond_d
    invoke-static {v5}, Lׅ/vp0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v8

    .line 258
    :goto_9
    const/4 v10, 0x1

    .line 259
    goto :goto_b

    .line 260
    :cond_e
    :goto_a
    move-object v8, v5

    .line 261
    goto :goto_9

    .line 262
    :goto_b
    invoke-static {v10, v7}, Lׅ/yy1;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v11

    .line 266
    if-eqz v11, :cond_10

    .line 267
    .line 268
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 269
    .line 270
    .line 271
    move-result v10

    .line 272
    if-nez v10, :cond_f

    .line 273
    .line 274
    goto :goto_c

    .line 275
    :cond_f
    invoke-static {v7}, Lׅ/vp0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v10

    .line 279
    goto :goto_d

    .line 280
    :cond_10
    :goto_c
    move-object v10, v7

    .line 281
    :goto_d
    iget-boolean v11, v0, Lׅ/vl1;->A:Z

    .line 282
    .line 283
    if-eqz v11, :cond_13

    .line 284
    .line 285
    invoke-static {v10, v8}, Lkotlin/text/StringsKt;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 286
    .line 287
    .line 288
    move-result v11

    .line 289
    if-eqz v11, :cond_11

    .line 290
    .line 291
    goto :goto_f

    .line 292
    :cond_11
    invoke-static {v8, v10}, Lkotlin/text/StringsKt;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 293
    .line 294
    .line 295
    move-result v7

    .line 296
    if-eqz v7, :cond_12

    .line 297
    .line 298
    goto :goto_e

    .line 299
    :cond_12
    const/4 v7, 0x0

    .line 300
    goto :goto_f

    .line 301
    :cond_13
    invoke-static {v8, v10}, Lkotlin/text/StringsKt;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 302
    .line 303
    .line 304
    move-result v7

    .line 305
    if-eqz v7, :cond_12

    .line 306
    .line 307
    :goto_e
    move-object v7, v5

    .line 308
    :goto_f
    if-nez v7, :cond_14

    .line 309
    .line 310
    goto :goto_8

    .line 311
    :cond_14
    move-object v5, v7

    .line 312
    goto :goto_10

    .line 313
    :catchall_1
    move-exception v0

    .line 314
    goto/16 :goto_19

    .line 315
    .line 316
    :cond_15
    :goto_10
    invoke-static {v5}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 317
    .line 318
    .line 319
    move-result v7

    .line 320
    if-eqz v7, :cond_17

    .line 321
    .line 322
    const/16 v7, 0x2f

    .line 323
    .line 324
    invoke-virtual {v5, v7}, Ljava/lang/String;->indexOf(I)I

    .line 325
    .line 326
    .line 327
    move-result v7

    .line 328
    const/4 v8, -0x1

    .line 329
    if-ne v7, v8, :cond_16

    .line 330
    .line 331
    const/4 v8, 0x1

    .line 332
    invoke-virtual {v5, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v7

    .line 336
    :goto_11
    move-object/from16 v10, v26

    .line 337
    .line 338
    goto :goto_12

    .line 339
    :cond_16
    const/4 v8, 0x1

    .line 340
    invoke-virtual {v5, v8, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v7

    .line 344
    goto :goto_11

    .line 345
    :cond_17
    const/4 v8, 0x1

    .line 346
    move-object/from16 v10, v26

    .line 347
    .line 348
    const/4 v7, 0x0

    .line 349
    :goto_12
    if-eqz v10, :cond_18

    .line 350
    .line 351
    invoke-virtual {v10, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v9

    .line 355
    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 356
    .line 357
    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v9

    .line 361
    if-nez v9, :cond_18

    .line 362
    .line 363
    invoke-interface {v10, v7, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-object/from16 v7, p5

    .line 367
    .line 368
    move-object/from16 v11, p7

    .line 369
    .line 370
    invoke-virtual {v6, v7, v5, v11, v0}, Lׅ/q40;->B(Lׅ/gk1;Ljava/lang/String;Landroid/os/Bundle;Lׅ/vl1;)V

    .line 371
    .line 372
    .line 373
    goto :goto_13

    .line 374
    :cond_18
    move-object/from16 v7, p5

    .line 375
    .line 376
    move-object/from16 v11, p7

    .line 377
    .line 378
    goto :goto_13

    .line 379
    :cond_19
    const/4 v8, 0x1

    .line 380
    move-object/from16 v6, p0

    .line 381
    .line 382
    move-object/from16 v7, p5

    .line 383
    .line 384
    move-object/from16 v11, p7

    .line 385
    .line 386
    move-object/from16 v10, v26

    .line 387
    .line 388
    :goto_13
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    const/4 v9, 0x1

    .line 392
    :goto_14
    add-int/lit8 v12, v12, 0x1

    .line 393
    .line 394
    move-object/from16 v26, v10

    .line 395
    .line 396
    goto/16 :goto_6

    .line 397
    .line 398
    :cond_1a
    const/4 v8, 0x1

    .line 399
    move-object/from16 v6, p0

    .line 400
    .line 401
    if-nez v9, :cond_1c

    .line 402
    .line 403
    if-eqz v0, :cond_1c

    .line 404
    .line 405
    const-string v2, "FolderScanner3"

    .line 406
    .line 407
    iget-object v0, v0, Lׅ/vl1;->В:Ljava/lang/String;

    .line 408
    .line 409
    new-instance v4, Ljava/lang/StringBuilder;

    .line 410
    .line 411
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 412
    .line 413
    .line 414
    const-string v5, "No selected Music Folder overlaps target="

    .line 415
    .line 416
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 420
    .line 421
    .line 422
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 427
    .line 428
    .line 429
    sget-object v0, Lׅ/o40;->A:Lׅ/o40;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 430
    .line 431
    :try_start_2
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 432
    .line 433
    .line 434
    move-result v2

    .line 435
    if-eqz v2, :cond_1b

    .line 436
    .line 437
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 438
    .line 439
    .line 440
    goto :goto_15

    .line 441
    :catchall_2
    move-exception v0

    .line 442
    move-object v2, v0

    .line 443
    goto/16 :goto_1a

    .line 444
    .line 445
    :cond_1b
    :goto_15
    const-string v2, "FolderScanner3"

    .line 446
    .line 447
    invoke-static {v2, v3}, Lׅ/s21;->D(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 448
    .line 449
    .line 450
    const/4 v2, 0x0

    .line 451
    invoke-static {v1, v2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 452
    .line 453
    .line 454
    return-object v0

    .line 455
    :cond_1c
    if-eqz v9, :cond_1d

    .line 456
    .line 457
    :try_start_3
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/scanner/folder/В;->x(Ljava/util/ArrayList;)Lׅ/tl1;

    .line 458
    .line 459
    .line 460
    move-result-object v0

    .line 461
    goto :goto_16

    .line 462
    :cond_1d
    sget-object v0, Lׅ/tl1;->А:Lׅ/tl1;

    .line 463
    .line 464
    :goto_16
    iget-object v2, v0, Lׅ/tl1;->В:Lׅ/yl1;

    .line 465
    .line 466
    sget-object v4, Lׅ/yl1;->A:Lׅ/yl1;

    .line 467
    .line 468
    if-ne v2, v4, :cond_1e

    .line 469
    .line 470
    const/4 v9, 0x1

    .line 471
    goto :goto_17

    .line 472
    :cond_1e
    const/4 v9, 0x0

    .line 473
    :goto_17
    if-nez v9, :cond_21

    .line 474
    .line 475
    iget-object v0, v0, Lׅ/tl1;->B:Lׅ/kl1;

    .line 476
    .line 477
    sget-object v2, Lׅ/kl1;->A:Lׅ/kl1;

    .line 478
    .line 479
    if-ne v0, v2, :cond_1f

    .line 480
    .line 481
    sget-object v0, Lׅ/o40;->x:Lׅ/o40;

    .line 482
    .line 483
    goto :goto_18

    .line 484
    :cond_1f
    sget-object v0, Lׅ/o40;->X:Lׅ/o40;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 485
    .line 486
    :goto_18
    :try_start_4
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 487
    .line 488
    .line 489
    move-result v2

    .line 490
    if-eqz v2, :cond_20

    .line 491
    .line 492
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 493
    .line 494
    .line 495
    :cond_20
    const-string v2, "FolderScanner3"

    .line 496
    .line 497
    invoke-static {v2, v3}, Lׅ/s21;->D(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 498
    .line 499
    .line 500
    const/4 v2, 0x0

    .line 501
    invoke-static {v1, v2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 502
    .line 503
    .line 504
    return-object v0

    .line 505
    :cond_21
    :try_start_5
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 506
    .line 507
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 508
    .line 509
    if-eqz v0, :cond_23

    .line 510
    .line 511
    sget-object v0, Lׅ/o40;->x:Lׅ/o40;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 512
    .line 513
    :try_start_6
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 514
    .line 515
    .line 516
    move-result v2

    .line 517
    if-eqz v2, :cond_22

    .line 518
    .line 519
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 520
    .line 521
    .line 522
    :cond_22
    const-string v2, "FolderScanner3"

    .line 523
    .line 524
    invoke-static {v2, v3}, Lׅ/s21;->D(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 525
    .line 526
    .line 527
    const/4 v2, 0x0

    .line 528
    invoke-static {v1, v2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 529
    .line 530
    .line 531
    return-object v0

    .line 532
    :cond_23
    :try_start_7
    iget-object v0, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 533
    .line 534
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 535
    .line 536
    .line 537
    move-result v0

    .line 538
    iget-object v2, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 539
    .line 540
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 541
    .line 542
    .line 543
    move-result v2

    .line 544
    iget-boolean v4, v6, Lׅ/q40;->Х:Z

    .line 545
    .line 546
    if-nez v4, :cond_24

    .line 547
    .line 548
    iget-object v4, v6, Lׅ/q40;->А:Lcom/maxmpz/widget/MsgBus;

    .line 549
    .line 550
    const v5, 0x7f0d03d5

    .line 551
    .line 552
    .line 553
    const/4 v7, 0x0

    .line 554
    invoke-interface {v4, v5, v0, v2, v7}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 555
    .line 556
    .line 557
    :cond_24
    const-string v0, "FolderScanner3"

    .line 558
    .line 559
    const-string v2, "PRAGMA synchronous=0"

    .line 560
    .line 561
    invoke-static {v3, v0, v2}, Lׅ/i2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/scanner/folder/В;->х()V

    .line 568
    .line 569
    .line 570
    iget-boolean v0, v6, Lׅ/q40;->Х:Z

    .line 571
    .line 572
    move-object/from16 v2, p2

    .line 573
    .line 574
    invoke-virtual {v2, v0}, Lׅ/s40;->В(Z)V

    .line 575
    .line 576
    .line 577
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 578
    .line 579
    .line 580
    iget-object v0, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 581
    .line 582
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 583
    .line 584
    .line 585
    move-result v0

    .line 586
    iget-object v2, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 587
    .line 588
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 589
    .line 590
    .line 591
    move-result v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 592
    :try_start_8
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 593
    .line 594
    .line 595
    move-result v4

    .line 596
    if-eqz v4, :cond_25

    .line 597
    .line 598
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 599
    .line 600
    .line 601
    :cond_25
    const-string v4, "FolderScanner3"

    .line 602
    .line 603
    invoke-static {v4, v3}, Lׅ/s21;->D(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 604
    .line 605
    .line 606
    iget-object v3, v1, Lcom/maxmpz/audioplayer/scanner/folder/В;->h:Lׅ/du;

    .line 607
    .line 608
    iget-object v4, v3, Lׅ/du;->X:Ljava/lang/Object;

    .line 609
    .line 610
    monitor-enter v4
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 611
    :try_start_9
    invoke-virtual {v3}, Lׅ/du;->x()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 612
    .line 613
    .line 614
    :try_start_a
    monitor-exit v4
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 615
    const/4 v7, 0x0

    .line 616
    invoke-static {v1, v7}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 617
    .line 618
    .line 619
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 620
    .line 621
    .line 622
    move-result-wide v3

    .line 623
    sub-long v3, v3, v16

    .line 624
    .line 625
    int-to-float v1, v2

    .line 626
    long-to-float v5, v3

    .line 627
    div-float/2addr v1, v5

    .line 628
    const v7, 0x461c4000    # 10000.0f

    .line 629
    .line 630
    .line 631
    mul-float v1, v1, v7

    .line 632
    .line 633
    invoke-static {v1}, Lkotlin/math/MathKt;->А(F)I

    .line 634
    .line 635
    .line 636
    move-result v1

    .line 637
    int-to-float v1, v1

    .line 638
    const/high16 v8, 0x41200000    # 10.0f

    .line 639
    .line 640
    div-float/2addr v1, v8

    .line 641
    int-to-float v9, v0

    .line 642
    div-float/2addr v9, v5

    .line 643
    mul-float v9, v9, v7

    .line 644
    .line 645
    invoke-static {v9}, Lkotlin/math/MathKt;->А(F)I

    .line 646
    .line 647
    .line 648
    move-result v5

    .line 649
    int-to-float v5, v5

    .line 650
    div-float/2addr v5, v8

    .line 651
    iget-boolean v7, v6, Lׅ/q40;->Х:Z

    .line 652
    .line 653
    iget-boolean v8, v6, Lׅ/q40;->x:Z

    .line 654
    .line 655
    iget-boolean v9, v6, Lׅ/q40;->х:Z

    .line 656
    .line 657
    iget-boolean v10, v6, Lׅ/q40;->X:Z

    .line 658
    .line 659
    const-string v11, "Scanned dirs: "

    .line 660
    .line 661
    const-string v12, ", files: "

    .line 662
    .line 663
    const-string v13, " in "

    .line 664
    .line 665
    invoke-static {v0, v2, v11, v12, v13}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 666
    .line 667
    .line 668
    move-result-object v0

    .line 669
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 670
    .line 671
    .line 672
    const-string v2, "ms "

    .line 673
    .line 674
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 675
    .line 676
    .line 677
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 678
    .line 679
    .line 680
    const-string v1, " files per sec, "

    .line 681
    .line 682
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 683
    .line 684
    .line 685
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 686
    .line 687
    .line 688
    const-string v1, " folders per sec, fast="

    .line 689
    .line 690
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 691
    .line 692
    .line 693
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 694
    .line 695
    .line 696
    const-string v1, " full="

    .line 697
    .line 698
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 699
    .line 700
    .line 701
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 702
    .line 703
    .line 704
    const-string v1, " eraseTags="

    .line 705
    .line 706
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 707
    .line 708
    .line 709
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 710
    .line 711
    .line 712
    const-string v1, " scanProviders="

    .line 713
    .line 714
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 715
    .line 716
    .line 717
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 718
    .line 719
    .line 720
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 721
    .line 722
    .line 723
    move-result-object v0

    .line 724
    const-string v1, "FolderScanner3"

    .line 725
    .line 726
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 727
    .line 728
    .line 729
    sget-object v0, Lׅ/o40;->B:Lׅ/o40;

    .line 730
    .line 731
    return-object v0

    .line 732
    :catchall_3
    move-exception v0

    .line 733
    :try_start_b
    monitor-exit v4

    .line 734
    throw v0

    .line 735
    :goto_19
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 736
    .line 737
    .line 738
    move-result v2

    .line 739
    if-eqz v2, :cond_26

    .line 740
    .line 741
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 742
    .line 743
    .line 744
    :cond_26
    const-string v2, "FolderScanner3"

    .line 745
    .line 746
    invoke-static {v2, v3}, Lׅ/s21;->D(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 747
    .line 748
    .line 749
    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 750
    :goto_1a
    :try_start_c
    throw v2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 751
    :catchall_4
    move-exception v0

    .line 752
    invoke-static {v1, v2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 753
    .line 754
    .line 755
    throw v0
.end method
