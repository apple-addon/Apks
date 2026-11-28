.class public final Lׅ/tn;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static B:[Ljava/lang/CharSequence;

.field public static А:Ljava/lang/String;

.field public static final В:Lׅ/tn;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/tn;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/tn;->В:Lׅ/tn;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lׅ/p20;->f2:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-eqz p4, :cond_4

    .line 9
    .line 10
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    if-eqz p3, :cond_3

    .line 18
    .line 19
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x4

    .line 31
    if-lt v0, v1, :cond_3

    .line 32
    .line 33
    invoke-static {p4, p3}, Lcom/maxmpz/utils/TUtils;->Х(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result p4

    .line 37
    const/4 v0, -0x1

    .line 38
    if-eq p4, v0, :cond_4

    .line 39
    .line 40
    :cond_3
    :goto_0
    invoke-virtual {p0, p1}, Lׅ/tn;->А(Landroid/content/Context;)[Ljava/lang/CharSequence;

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_4
    :goto_1
    const p4, 0x7f0d0037

    .line 45
    .line 46
    .line 47
    invoke-static {p1, p4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const p4, 0x7f0d0515

    .line 52
    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-interface {p1, p4, p2, v0, p3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final А(Landroid/content/Context;)[Ljava/lang/CharSequence;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lׅ/tn;->B:[Ljava/lang/CharSequence;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    sput-object v1, Lׅ/tn;->B:[Ljava/lang/CharSequence;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    monitor-exit p0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const v1, 0x7f0d015d

    .line 11
    .line 12
    .line 13
    invoke-static {p1, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const v1, 0x7f0d0433

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-interface {p1, v1, v2, v2, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-object v0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    monitor-exit p0

    .line 27
    throw p1
.end method

.method public final В(Landroid/content/Context;Lcom/maxmpz/audioplayer/rest/RestProvider;ILjava/lang/String;)V
    .locals 25

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-static/range {p3 .. p3}, Lׅ/cz0;->у(I)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    invoke-virtual/range {p4 .. p4}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move/from16 v1, p3

    .line 19
    .line 20
    move-object/from16 v2, p4

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    const v1, 0x7f0d0033

    .line 24
    .line 25
    .line 26
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const v2, 0x7f0d00bd

    .line 31
    .line 32
    .line 33
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const v3, 0x7f0d00bb

    .line 38
    .line 39
    .line 40
    invoke-interface {v1, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    :goto_1
    if-eqz v2, :cond_a

    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_2

    .line 51
    .line 52
    goto/16 :goto_6

    .line 53
    .line 54
    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    const/4 v8, 0x4

    .line 59
    if-lt v3, v8, :cond_a

    .line 60
    .line 61
    invoke-static {v1}, Lׅ/cz0;->у(I)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-nez v3, :cond_3

    .line 66
    .line 67
    goto/16 :goto_6

    .line 68
    .line 69
    :cond_3
    const v3, 0x7f0d0035

    .line 70
    .line 71
    .line 72
    invoke-static {v0, v3}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    const v4, 0x7f0d0118

    .line 77
    .line 78
    .line 79
    invoke-interface {v3, v4}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    if-eqz v3, :cond_4

    .line 84
    .line 85
    invoke-static {v3, v2}, Lcom/maxmpz/utils/TUtils;->Х(Ljava/lang/String;Ljava/lang/String;)I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    const/4 v4, -0x1

    .line 90
    if-eq v3, v4, :cond_4

    .line 91
    .line 92
    invoke-virtual/range {p0 .. p1}, Lׅ/tn;->А(Landroid/content/Context;)[Ljava/lang/CharSequence;

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_4
    invoke-virtual/range {p2 .. p2}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    if-nez v9, :cond_5

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_5
    filled-new-array {v2}, [Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v12

    .line 107
    const-string v10, "ConnectedDevicePresetHelper"

    .line 108
    .line 109
    const/16 v15, 0xa

    .line 110
    .line 111
    new-array v3, v15, [Ljava/lang/CharSequence;

    .line 112
    .line 113
    const-string v4, "SELECT"

    .line 114
    .line 115
    const/4 v5, 0x0

    .line 116
    aput-object v4, v3, v5

    .line 117
    .line 118
    const-string v4, "COUNT"

    .line 119
    .line 120
    const/16 v16, 0x1

    .line 121
    .line 122
    aput-object v4, v3, v16

    .line 123
    .line 124
    const-string v4, "("

    .line 125
    .line 126
    const/4 v6, 0x2

    .line 127
    aput-object v4, v3, v6

    .line 128
    .line 129
    const-string v4, "known_devices._id"

    .line 130
    .line 131
    const/16 v17, 0x3

    .line 132
    .line 133
    aput-object v4, v3, v17

    .line 134
    .line 135
    const-string v4, ")"

    .line 136
    .line 137
    aput-object v4, v3, v8

    .line 138
    .line 139
    const-string v4, "FROM"

    .line 140
    .line 141
    const/16 v18, 0x5

    .line 142
    .line 143
    aput-object v4, v3, v18

    .line 144
    .line 145
    const-string v4, "known_devices"

    .line 146
    .line 147
    const/16 v19, 0x6

    .line 148
    .line 149
    aput-object v4, v3, v19

    .line 150
    .line 151
    const-string v4, "WHERE"

    .line 152
    .line 153
    const/16 v20, 0x7

    .line 154
    .line 155
    aput-object v4, v3, v20

    .line 156
    .line 157
    const-string v4, "known_devices.device_name"

    .line 158
    .line 159
    const/16 v21, 0x8

    .line 160
    .line 161
    aput-object v4, v3, v21

    .line 162
    .line 163
    const-string v4, "=?"

    .line 164
    .line 165
    const/16 v22, 0x9

    .line 166
    .line 167
    aput-object v4, v3, v22

    .line 168
    .line 169
    invoke-static {v3}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v11

    .line 173
    const-wide/16 v13, 0x0

    .line 174
    .line 175
    invoke-static/range {v9 .. v14}, Lׅ/vp0;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 176
    .line 177
    .line 178
    move-result-wide v3

    .line 179
    const-wide/16 v23, 0x0

    .line 180
    .line 181
    cmp-long v7, v3, v23

    .line 182
    .line 183
    if-eqz v7, :cond_6

    .line 184
    .line 185
    :goto_2
    return-void

    .line 186
    :cond_6
    new-instance v4, Ljava/lang/StringBuilder;

    .line 187
    .line 188
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 189
    .line 190
    .line 191
    const/4 v3, 0x0

    .line 192
    new-instance v5, Ljava/util/ArrayList;

    .line 193
    .line 194
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 195
    .line 196
    .line 197
    const/4 v7, 0x0

    .line 198
    sget-object v3, Lׅ/fe1;->H:[Ljava/lang/String;

    .line 199
    .line 200
    const/4 v10, 0x2

    .line 201
    const/4 v6, 0x1

    .line 202
    const/4 v11, 0x0

    .line 203
    const/4 v7, 0x1

    .line 204
    invoke-static/range {v2 .. v7}, Lׅ/i2;->B(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;ZZ)Z

    .line 205
    .line 206
    .line 207
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    if-lez v3, :cond_7

    .line 212
    .line 213
    const-string v3, "AND"

    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_7
    const-string v3, ""

    .line 217
    .line 218
    :goto_3
    const/16 v6, 0xe

    .line 219
    .line 220
    new-array v6, v6, [Ljava/lang/CharSequence;

    .line 221
    .line 222
    const-string v7, "SELECT IFNULL((SELECT"

    .line 223
    .line 224
    aput-object v7, v6, v11

    .line 225
    .line 226
    const-string v7, "eq_presets._id"

    .line 227
    .line 228
    aput-object v7, v6, v16

    .line 229
    .line 230
    const-string v7, "FROM"

    .line 231
    .line 232
    aput-object v7, v6, v10

    .line 233
    .line 234
    const-string v7, "eq_presets"

    .line 235
    .line 236
    aput-object v7, v6, v17

    .line 237
    .line 238
    const-string v7, "WHERE"

    .line 239
    .line 240
    aput-object v7, v6, v8

    .line 241
    .line 242
    const-string v7, "eq_presets.type"

    .line 243
    .line 244
    aput-object v7, v6, v18

    .line 245
    .line 246
    const-string v7, "="

    .line 247
    .line 248
    aput-object v7, v6, v19

    .line 249
    .line 250
    const-string v7, "20"

    .line 251
    .line 252
    aput-object v7, v6, v20

    .line 253
    .line 254
    aput-object v3, v6, v21

    .line 255
    .line 256
    aput-object v4, v6, v22

    .line 257
    .line 258
    const-string v3, ")"

    .line 259
    .line 260
    aput-object v3, v6, v15

    .line 261
    .line 262
    const-string v4, ","

    .line 263
    .line 264
    const/16 v7, 0xb

    .line 265
    .line 266
    aput-object v4, v6, v7

    .line 267
    .line 268
    const-string v4, "0"

    .line 269
    .line 270
    const/16 v7, 0xc

    .line 271
    .line 272
    aput-object v4, v6, v7

    .line 273
    .line 274
    const/16 v4, 0xd

    .line 275
    .line 276
    aput-object v3, v6, v4

    .line 277
    .line 278
    invoke-static {v6}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v3

    .line 282
    const/4 v4, 0x2

    .line 283
    const-string v10, "ConnectedDevicePresetHelper"

    .line 284
    .line 285
    new-array v6, v11, [Ljava/lang/String;

    .line 286
    .line 287
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    move-object v12, v5

    .line 292
    check-cast v12, [Ljava/lang/String;

    .line 293
    .line 294
    const-wide/16 v13, 0x0

    .line 295
    .line 296
    move-object v11, v3

    .line 297
    const/4 v3, 0x0

    .line 298
    invoke-static/range {v9 .. v14}, Lׅ/vp0;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 299
    .line 300
    .line 301
    move-result-wide v5

    .line 302
    cmp-long v7, v5, v23

    .line 303
    .line 304
    if-nez v7, :cond_8

    .line 305
    .line 306
    invoke-virtual/range {p0 .. p1}, Lׅ/tn;->А(Landroid/content/Context;)[Ljava/lang/CharSequence;

    .line 307
    .line 308
    .line 309
    return-void

    .line 310
    :cond_8
    invoke-static {v1}, Lׅ/f11;->K(I)I

    .line 311
    .line 312
    .line 313
    move-result v1

    .line 314
    const v5, 0x7f080848

    .line 315
    .line 316
    .line 317
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v5

    .line 321
    const-string v6, "<a href=\'msg/bus_data_cmd/cmd_data_eq_preset_toast_link\'>"

    .line 322
    .line 323
    const-string v7, "</a>"

    .line 324
    .line 325
    invoke-static {v6, v5, v7}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    new-array v4, v4, [Ljava/lang/CharSequence;

    .line 330
    .line 331
    aput-object v2, v4, v3

    .line 332
    .line 333
    aput-object v5, v4, v16

    .line 334
    .line 335
    monitor-enter p0

    .line 336
    :try_start_0
    sget-object v2, Lׅ/tn;->B:[Ljava/lang/CharSequence;

    .line 337
    .line 338
    invoke-static {v4, v2}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v2

    .line 342
    if-nez v2, :cond_9

    .line 343
    .line 344
    sput-object v4, Lׅ/tn;->B:[Ljava/lang/CharSequence;

    .line 345
    .line 346
    const v2, 0x7f0d015d

    .line 347
    .line 348
    .line 349
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    const v2, 0x7f0d03fe

    .line 354
    .line 355
    .line 356
    const/16 v3, 0x7530

    .line 357
    .line 358
    invoke-interface {v0, v2, v1, v3, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 359
    .line 360
    .line 361
    goto :goto_4

    .line 362
    :catchall_0
    move-exception v0

    .line 363
    goto :goto_5

    .line 364
    :cond_9
    :goto_4
    monitor-exit p0

    .line 365
    return-void

    .line 366
    :goto_5
    monitor-exit p0

    .line 367
    throw v0

    .line 368
    :cond_a
    :goto_6
    invoke-virtual/range {p0 .. p1}, Lׅ/tn;->А(Landroid/content/Context;)[Ljava/lang/CharSequence;

    .line 369
    .line 370
    .line 371
    return-void
.end method
