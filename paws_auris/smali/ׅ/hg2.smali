.class public final Lׅ/hg2;
.super Lׅ/ei2;
.source "_"


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lׅ/hd1;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lׅ/hd1;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/hg2;->k:I

    iput-object p2, p0, Lׅ/hg2;->m:Ljava/lang/Object;

    iput-object p1, p0, Lׅ/hg2;->l:Lׅ/hd1;

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Lׅ/ei2;-><init>(Lׅ/hd1;Z)V

    return-void
.end method

.method public constructor <init>(Lׅ/hd1;[I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/hg2;->k:I

    .line 2
    iput-object p2, p0, Lׅ/hg2;->m:Ljava/lang/Object;

    iput-object p1, p0, Lׅ/hg2;->l:Lׅ/hd1;

    const/4 p2, 0x1

    invoke-direct {p0, p1, p2}, Lׅ/ei2;-><init>(Lׅ/hd1;Z)V

    return-void
.end method


# virtual methods
.method public final z()V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/hg2;->k:I

    .line 4
    .line 5
    const-string v2, "customData"

    .line 6
    .line 7
    const-string v5, "currentTime"

    .line 8
    .line 9
    const-string v6, "mediaSessionId"

    .line 10
    .line 11
    const-string v7, "type"

    .line 12
    .line 13
    const-string v8, "requestId"

    .line 14
    .line 15
    iget-object v9, v1, Lׅ/hg2;->m:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v10, v1, Lׅ/hg2;->l:Lׅ/hd1;

    .line 18
    .line 19
    const/4 v11, 0x0

    .line 20
    packed-switch v0, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    iget-object v0, v10, Lׅ/hd1;->А:Lׅ/lg2;

    .line 24
    .line 25
    invoke-virtual {v1}, Lׅ/ei2;->D()Lׅ/rg2;

    .line 26
    .line 27
    .line 28
    move-result-object v10

    .line 29
    check-cast v9, Lׅ/vs0;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    new-instance v12, Lorg/json/JSONObject;

    .line 35
    .line 36
    invoke-direct {v12}, Lorg/json/JSONObject;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Lׅ/nk2;->B()J

    .line 40
    .line 41
    .line 42
    move-result-wide v13

    .line 43
    const-wide v15, 0x408f400000000000L    # 1000.0

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    iget-wide v3, v9, Lׅ/vs0;->В:J

    .line 49
    .line 50
    :try_start_0
    invoke-virtual {v12, v8, v13, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 51
    .line 52
    .line 53
    const-string v8, "SEEK"

    .line 54
    .line 55
    invoke-virtual {v12, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Lׅ/lg2;->Р()J

    .line 59
    .line 60
    .line 61
    move-result-wide v7

    .line 62
    invoke-virtual {v12, v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 63
    .line 64
    .line 65
    sget-object v6, Lׅ/xj;->В:Ljava/util/regex/Pattern;

    .line 66
    .line 67
    long-to-double v6, v3

    .line 68
    div-double/2addr v6, v15

    .line 69
    invoke-virtual {v12, v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 70
    .line 71
    .line 72
    iget-object v5, v9, Lׅ/vs0;->B:Lorg/json/JSONObject;

    .line 73
    .line 74
    if-eqz v5, :cond_0

    .line 75
    .line 76
    invoke-virtual {v12, v2, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    .line 78
    .line 79
    :catch_0
    :cond_0
    invoke-virtual {v12}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v0, v2, v13, v14}, Lׅ/nk2;->А(Ljava/lang/String;J)V

    .line 84
    .line 85
    .line 86
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    iput-object v2, v0, Lׅ/lg2;->X:Ljava/lang/Long;

    .line 91
    .line 92
    iget-object v2, v0, Lׅ/lg2;->H:Lׅ/zg2;

    .line 93
    .line 94
    new-instance v3, Lׅ/ag2;

    .line 95
    .line 96
    invoke-direct {v3, v0, v10, v11}, Lׅ/ag2;-><init>(Lׅ/lg2;Lׅ/rg2;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2, v13, v14, v3}, Lׅ/zg2;->В(JLׅ/rg2;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :pswitch_0
    const-wide v15, 0x408f400000000000L    # 1000.0

    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    iget-object v3, v10, Lׅ/hd1;->А:Lׅ/lg2;

    .line 109
    .line 110
    invoke-virtual {v1}, Lׅ/ei2;->D()Lׅ/rg2;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    check-cast v9, Lcom/google/android/gms/cast/MediaLoadRequestData;

    .line 115
    .line 116
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    iget-object v0, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 120
    .line 121
    iget-object v6, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->A:Lcom/google/android/gms/cast/MediaQueueData;

    .line 122
    .line 123
    if-nez v0, :cond_2

    .line 124
    .line 125
    if-eqz v6, :cond_1

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 129
    .line 130
    const-string v2, "MediaInfo and MediaQueueData should not be both null"

    .line 131
    .line 132
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw v0

    .line 136
    :cond_2
    :goto_0
    new-instance v0, Lorg/json/JSONObject;

    .line 137
    .line 138
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 139
    .line 140
    .line 141
    :try_start_1
    iget-object v10, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 142
    .line 143
    if-eqz v10, :cond_3

    .line 144
    .line 145
    const-string v12, "media"

    .line 146
    .line 147
    invoke-virtual {v10}, Lcom/google/android/gms/cast/MediaInfo;->у()Lorg/json/JSONObject;

    .line 148
    .line 149
    .line 150
    move-result-object v10

    .line 151
    invoke-virtual {v0, v12, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :catch_1
    move-exception v0

    .line 156
    goto :goto_3

    .line 157
    :cond_3
    :goto_1
    if-eqz v6, :cond_4

    .line 158
    .line 159
    const-string v10, "queueData"

    .line 160
    .line 161
    invoke-virtual {v6}, Lcom/google/android/gms/cast/MediaQueueData;->у()Lorg/json/JSONObject;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    invoke-virtual {v0, v10, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 166
    .line 167
    .line 168
    :cond_4
    const-string v6, "autoplay"

    .line 169
    .line 170
    iget-object v10, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->X:Ljava/lang/Boolean;

    .line 171
    .line 172
    invoke-virtual {v0, v6, v10}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 173
    .line 174
    .line 175
    iget-wide v12, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->x:J

    .line 176
    .line 177
    const-wide/16 v17, -0x1

    .line 178
    .line 179
    cmp-long v6, v12, v17

    .line 180
    .line 181
    if-eqz v6, :cond_5

    .line 182
    .line 183
    sget-object v6, Lׅ/xj;->В:Ljava/util/regex/Pattern;

    .line 184
    .line 185
    long-to-double v12, v12

    .line 186
    div-double/2addr v12, v15

    .line 187
    invoke-virtual {v0, v5, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 188
    .line 189
    .line 190
    :cond_5
    const-string v5, "playbackRate"

    .line 191
    .line 192
    iget-wide v12, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->y:D

    .line 193
    .line 194
    invoke-virtual {v0, v5, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 195
    .line 196
    .line 197
    const-string v5, "credentials"

    .line 198
    .line 199
    iget-object v6, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->P:Ljava/lang/String;

    .line 200
    .line 201
    invoke-virtual {v0, v5, v6}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 202
    .line 203
    .line 204
    const-string v5, "credentialsType"

    .line 205
    .line 206
    iget-object v6, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->р:Ljava/lang/String;

    .line 207
    .line 208
    invoke-virtual {v0, v5, v6}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 209
    .line 210
    .line 211
    const-string v5, "atvCredentials"

    .line 212
    .line 213
    iget-object v6, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->p:Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {v0, v5, v6}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 216
    .line 217
    .line 218
    const-string v5, "atvCredentialsType"

    .line 219
    .line 220
    iget-object v6, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->О:Ljava/lang/String;

    .line 221
    .line 222
    invoke-virtual {v0, v5, v6}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 223
    .line 224
    .line 225
    iget-object v5, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->K:[J

    .line 226
    .line 227
    if-eqz v5, :cond_7

    .line 228
    .line 229
    new-instance v6, Lorg/json/JSONArray;

    .line 230
    .line 231
    invoke-direct {v6}, Lorg/json/JSONArray;-><init>()V

    .line 232
    .line 233
    .line 234
    const/4 v10, 0x0

    .line 235
    :goto_2
    array-length v12, v5

    .line 236
    if-ge v10, v12, :cond_6

    .line 237
    .line 238
    aget-wide v12, v5, v10

    .line 239
    .line 240
    invoke-virtual {v6, v10, v12, v13}, Lorg/json/JSONArray;->put(IJ)Lorg/json/JSONArray;

    .line 241
    .line 242
    .line 243
    add-int/lit8 v10, v10, 0x1

    .line 244
    .line 245
    goto :goto_2

    .line 246
    :cond_6
    const-string v5, "activeTrackIds"

    .line 247
    .line 248
    invoke-virtual {v0, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 249
    .line 250
    .line 251
    :cond_7
    iget-object v5, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->Р:Lorg/json/JSONObject;

    .line 252
    .line 253
    invoke-virtual {v0, v2, v5}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 254
    .line 255
    .line 256
    iget-wide v5, v9, Lcom/google/android/gms/cast/MediaLoadRequestData;->O:J

    .line 257
    .line 258
    invoke-virtual {v0, v8, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 259
    .line 260
    .line 261
    goto :goto_4

    .line 262
    :goto_3
    sget-object v2, Lcom/google/android/gms/cast/MediaLoadRequestData;->о:Lׅ/sn0;

    .line 263
    .line 264
    const/4 v5, 0x1

    .line 265
    new-array v5, v5, [Ljava/lang/Object;

    .line 266
    .line 267
    aput-object v0, v5, v11

    .line 268
    .line 269
    iget-object v0, v2, Lׅ/sn0;->В:Ljava/lang/String;

    .line 270
    .line 271
    const-string v6, "Error transforming MediaLoadRequestData into JSONObject"

    .line 272
    .line 273
    invoke-virtual {v2, v6, v5}, Lׅ/sn0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 278
    .line 279
    .line 280
    new-instance v0, Lorg/json/JSONObject;

    .line 281
    .line 282
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 283
    .line 284
    .line 285
    :goto_4
    invoke-virtual {v3}, Lׅ/nk2;->B()J

    .line 286
    .line 287
    .line 288
    move-result-wide v5

    .line 289
    :try_start_2
    invoke-virtual {v0, v8, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 290
    .line 291
    .line 292
    const-string v2, "LOAD"

    .line 293
    .line 294
    invoke-virtual {v0, v7, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    .line 295
    .line 296
    .line 297
    :catch_2
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-virtual {v3, v0, v5, v6}, Lׅ/nk2;->А(Ljava/lang/String;J)V

    .line 302
    .line 303
    .line 304
    iget-object v0, v3, Lׅ/lg2;->у:Lׅ/zg2;

    .line 305
    .line 306
    invoke-virtual {v0, v5, v6, v4}, Lׅ/zg2;->В(JLׅ/rg2;)V

    .line 307
    .line 308
    .line 309
    return-void

    .line 310
    :pswitch_1
    iget-object v0, v10, Lׅ/hd1;->А:Lׅ/lg2;

    .line 311
    .line 312
    invoke-virtual {v1}, Lׅ/ei2;->D()Lׅ/rg2;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    check-cast v9, [I

    .line 317
    .line 318
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 319
    .line 320
    .line 321
    new-instance v3, Lorg/json/JSONObject;

    .line 322
    .line 323
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v0}, Lׅ/nk2;->B()J

    .line 327
    .line 328
    .line 329
    move-result-wide v4

    .line 330
    :try_start_3
    invoke-virtual {v3, v8, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 331
    .line 332
    .line 333
    const-string v8, "QUEUE_GET_ITEMS"

    .line 334
    .line 335
    invoke-virtual {v3, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 336
    .line 337
    .line 338
    invoke-virtual {v0}, Lׅ/lg2;->Р()J

    .line 339
    .line 340
    .line 341
    move-result-wide v7

    .line 342
    invoke-virtual {v3, v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 343
    .line 344
    .line 345
    new-instance v6, Lorg/json/JSONArray;

    .line 346
    .line 347
    invoke-direct {v6}, Lorg/json/JSONArray;-><init>()V

    .line 348
    .line 349
    .line 350
    array-length v7, v9

    .line 351
    :goto_5
    if-ge v11, v7, :cond_8

    .line 352
    .line 353
    aget v8, v9, v11

    .line 354
    .line 355
    invoke-virtual {v6, v8}, Lorg/json/JSONArray;->put(I)Lorg/json/JSONArray;

    .line 356
    .line 357
    .line 358
    add-int/lit8 v11, v11, 0x1

    .line 359
    .line 360
    goto :goto_5

    .line 361
    :cond_8
    const-string v7, "itemIds"

    .line 362
    .line 363
    invoke-virtual {v3, v7, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_3

    .line 364
    .line 365
    .line 366
    :catch_3
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v3

    .line 370
    invoke-virtual {v0, v3, v4, v5}, Lׅ/nk2;->А(Ljava/lang/String;J)V

    .line 371
    .line 372
    .line 373
    iget-object v0, v0, Lׅ/lg2;->O:Lׅ/zg2;

    .line 374
    .line 375
    invoke-virtual {v0, v4, v5, v2}, Lׅ/zg2;->В(JLׅ/rg2;)V

    .line 376
    .line 377
    .line 378
    return-void

    .line 379
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
