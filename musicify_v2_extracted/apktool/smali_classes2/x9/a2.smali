.class public final Lx9/a2;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lgk/r;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LX/c;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, LX/c;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lx9/a2;->a:Lgk/r;

    .line 12
    .line 13
    return-void
.end method

.method public static final a(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    :try_start_0
    invoke-static {p0}, Lx9/a2;->b(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    .line 13
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-object p0

    .line 15
    :catch_0
    move-exception p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public static b(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 3

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "type"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_30

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    sget-object v2, Lx9/a2;->a:Lgk/r;

    .line 19
    .line 20
    sparse-switch v1, :sswitch_data_0

    .line 21
    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :sswitch_0
    const-string v1, "canvas-shelves-text"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    goto/16 :goto_0

    .line 34
    .line 35
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    sget-object v0, Lcom/apple/android/music/mediaapi/models/CanvasShelvesText;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesText$Companion;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesText$Companion;->serializer()Lbk/c;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 49
    .line 50
    return-object p0

    .line 51
    :sswitch_1
    const-string v1, "activities"

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    goto/16 :goto_0

    .line 60
    .line 61
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Activity;->Companion:Lcom/apple/android/music/mediaapi/models/Activity$Companion;

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Activity$Companion;->serializer()Lbk/c;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    return-object p0

    .line 77
    :sswitch_2
    const-string v1, "audio-analysis"

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-nez v0, :cond_2

    .line 84
    .line 85
    goto/16 :goto_0

    .line 86
    .line 87
    :cond_2
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    sget-object v0, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;->Companion:Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;

    .line 91
    .line 92
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;->serializer()Lbk/c;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 101
    .line 102
    return-object p0

    .line 103
    :sswitch_3
    const-string v1, "record-labels"

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-nez v0, :cond_3

    .line 110
    .line 111
    goto/16 :goto_0

    .line 112
    .line 113
    :cond_3
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    sget-object v0, Lcom/apple/android/music/mediaapi/models/RecordLabel;->Companion:Lcom/apple/android/music/mediaapi/models/RecordLabel$Companion;

    .line 117
    .line 118
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/RecordLabel$Companion;->serializer()Lbk/c;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 127
    .line 128
    return-object p0

    .line 129
    :sswitch_4
    const-string v1, "library-songs"

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-nez v0, :cond_4

    .line 136
    .line 137
    goto/16 :goto_0

    .line 138
    .line 139
    :cond_4
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    sget-object v0, Lcom/apple/android/music/mediaapi/models/LibrarySong;->Companion:Lcom/apple/android/music/mediaapi/models/LibrarySong$Companion;

    .line 143
    .line 144
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/LibrarySong$Companion;->serializer()Lbk/c;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 153
    .line 154
    return-object p0

    .line 155
    :sswitch_5
    const-string v1, "stations"

    .line 156
    .line 157
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_5

    .line 162
    .line 163
    goto/16 :goto_0

    .line 164
    .line 165
    :cond_5
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    sget-object v0, Lcom/apple/android/music/mediaapi/models/RadioStation;->Companion:Lcom/apple/android/music/mediaapi/models/RadioStation$Companion;

    .line 169
    .line 170
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/RadioStation$Companion;->serializer()Lbk/c;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 179
    .line 180
    return-object p0

    .line 181
    :sswitch_6
    const-string v1, "multirooms"

    .line 182
    .line 183
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-nez v0, :cond_6

    .line 188
    .line 189
    goto/16 :goto_0

    .line 190
    .line 191
    :cond_6
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Multiroom;->Companion:Lcom/apple/android/music/mediaapi/models/Multiroom$Companion;

    .line 195
    .line 196
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Multiroom$Companion;->serializer()Lbk/c;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 205
    .line 206
    return-object p0

    .line 207
    :sswitch_7
    const-string v1, "canvas-shelves-header"

    .line 208
    .line 209
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-nez v0, :cond_7

    .line 214
    .line 215
    goto/16 :goto_0

    .line 216
    .line 217
    :cond_7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    .line 219
    .line 220
    sget-object v0, Lcom/apple/android/music/mediaapi/models/CanvasShelvesHeader;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesHeader$Companion;

    .line 221
    .line 222
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesHeader$Companion;->serializer()Lbk/c;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 231
    .line 232
    return-object p0

    .line 233
    :sswitch_8
    const-string v1, "credit-artists"

    .line 234
    .line 235
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-nez v0, :cond_8

    .line 240
    .line 241
    goto/16 :goto_0

    .line 242
    .line 243
    :cond_8
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    .line 245
    .line 246
    sget-object v0, Lcom/apple/android/music/mediaapi/models/CreditArtist;->Companion:Lcom/apple/android/music/mediaapi/models/CreditArtist$Companion;

    .line 247
    .line 248
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/CreditArtist$Companion;->serializer()Lbk/c;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 257
    .line 258
    return-object p0

    .line 259
    :sswitch_9
    const-string v1, "library-playlists"

    .line 260
    .line 261
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    if-nez v0, :cond_9

    .line 266
    .line 267
    goto/16 :goto_0

    .line 268
    .line 269
    :cond_9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    .line 272
    sget-object v0, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;->Companion:Lcom/apple/android/music/mediaapi/models/LibraryPlaylist$Companion;

    .line 273
    .line 274
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist$Companion;->serializer()Lbk/c;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 283
    .line 284
    return-object p0

    .line 285
    :sswitch_a
    const-string v1, "canvas-shelves-group"

    .line 286
    .line 287
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    if-nez v0, :cond_a

    .line 292
    .line 293
    goto/16 :goto_0

    .line 294
    .line 295
    :cond_a
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 296
    .line 297
    .line 298
    sget-object v0, Lcom/apple/android/music/mediaapi/models/CanvasShelvesGroup;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesGroup$Companion;

    .line 299
    .line 300
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesGroup$Companion;->serializer()Lbk/c;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object p0

    .line 308
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 309
    .line 310
    return-object p0

    .line 311
    :sswitch_b
    const-string v1, "music-videos"

    .line 312
    .line 313
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    if-nez v0, :cond_b

    .line 318
    .line 319
    goto/16 :goto_0

    .line 320
    .line 321
    :cond_b
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 322
    .line 323
    .line 324
    sget-object v0, Lcom/apple/android/music/mediaapi/models/MusicVideo;->Companion:Lcom/apple/android/music/mediaapi/models/MusicVideo$Companion;

    .line 325
    .line 326
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MusicVideo$Companion;->serializer()Lbk/c;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object p0

    .line 334
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 335
    .line 336
    return-object p0

    .line 337
    :sswitch_c
    const-string v1, "editorial-items"

    .line 338
    .line 339
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move-result v0

    .line 343
    if-nez v0, :cond_c

    .line 344
    .line 345
    goto/16 :goto_0

    .line 346
    .line 347
    :cond_c
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 348
    .line 349
    .line 350
    sget-object v0, Lcom/apple/android/music/mediaapi/models/EditorialItem;->Companion:Lcom/apple/android/music/mediaapi/models/EditorialItem$Companion;

    .line 351
    .line 352
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/EditorialItem$Companion;->serializer()Lbk/c;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object p0

    .line 360
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 361
    .line 362
    return-object p0

    .line 363
    :sswitch_d
    const-string v1, "editorial-elements"

    .line 364
    .line 365
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    if-nez v0, :cond_d

    .line 370
    .line 371
    goto/16 :goto_0

    .line 372
    .line 373
    :cond_d
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    sget-object v0, Lcom/apple/android/music/mediaapi/models/EditorialElement;->Companion:Lcom/apple/android/music/mediaapi/models/EditorialElement$Companion;

    .line 377
    .line 378
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/EditorialElement$Companion;->serializer()Lbk/c;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object p0

    .line 386
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 387
    .line 388
    return-object p0

    .line 389
    :sswitch_e
    const-string v1, "curators"

    .line 390
    .line 391
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    move-result v0

    .line 395
    if-nez v0, :cond_e

    .line 396
    .line 397
    goto/16 :goto_0

    .line 398
    .line 399
    :cond_e
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 400
    .line 401
    .line 402
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Curator;->Companion:Lcom/apple/android/music/mediaapi/models/Curator$Companion;

    .line 403
    .line 404
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Curator$Companion;->serializer()Lbk/c;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object p0

    .line 412
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 413
    .line 414
    return-object p0

    .line 415
    :sswitch_f
    const-string v1, "personal-recommendation"

    .line 416
    .line 417
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v0

    .line 421
    if-nez v0, :cond_f

    .line 422
    .line 423
    goto/16 :goto_0

    .line 424
    .line 425
    :cond_f
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 426
    .line 427
    .line 428
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Recommendation;->Companion:Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;

    .line 429
    .line 430
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;->serializer()Lbk/c;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object p0

    .line 438
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 439
    .line 440
    return-object p0

    .line 441
    :sswitch_10
    const-string v1, "music-movies"

    .line 442
    .line 443
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v0

    .line 447
    if-nez v0, :cond_10

    .line 448
    .line 449
    goto/16 :goto_0

    .line 450
    .line 451
    :cond_10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 452
    .line 453
    .line 454
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Movie;->Companion:Lcom/apple/android/music/mediaapi/models/Movie$Companion;

    .line 455
    .line 456
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Movie$Companion;->serializer()Lbk/c;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object p0

    .line 464
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 465
    .line 466
    return-object p0

    .line 467
    :sswitch_11
    const-string v1, "role-categories"

    .line 468
    .line 469
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    move-result v0

    .line 473
    if-nez v0, :cond_11

    .line 474
    .line 475
    goto/16 :goto_0

    .line 476
    .line 477
    :cond_11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 478
    .line 479
    .line 480
    sget-object v0, Lcom/apple/android/music/mediaapi/models/RoleCategory;->Companion:Lcom/apple/android/music/mediaapi/models/RoleCategory$Companion;

    .line 481
    .line 482
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/RoleCategory$Companion;->serializer()Lbk/c;

    .line 483
    .line 484
    .line 485
    move-result-object v0

    .line 486
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object p0

    .line 490
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 491
    .line 492
    return-object p0

    .line 493
    :sswitch_12
    const-string v1, "personal-social-profiles"

    .line 494
    .line 495
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 496
    .line 497
    .line 498
    move-result v0

    .line 499
    if-nez v0, :cond_12

    .line 500
    .line 501
    goto/16 :goto_0

    .line 502
    .line 503
    :cond_12
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 504
    .line 505
    .line 506
    sget-object v0, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->Companion:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Companion;

    .line 507
    .line 508
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Companion;->serializer()Lbk/c;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object p0

    .line 516
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 517
    .line 518
    return-object p0

    .line 519
    :sswitch_13
    const-string v1, "station-events"

    .line 520
    .line 521
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    move-result v0

    .line 525
    if-nez v0, :cond_13

    .line 526
    .line 527
    goto/16 :goto_0

    .line 528
    .line 529
    :cond_13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 530
    .line 531
    .line 532
    sget-object v0, Lcom/apple/android/music/mediaapi/models/StationEvent;->Companion:Lcom/apple/android/music/mediaapi/models/StationEvent$Companion;

    .line 533
    .line 534
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent$Companion;->serializer()Lbk/c;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object p0

    .line 542
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 543
    .line 544
    return-object p0

    .line 545
    :sswitch_14
    const-string v1, "works"

    .line 546
    .line 547
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v0

    .line 551
    if-nez v0, :cond_14

    .line 552
    .line 553
    goto/16 :goto_0

    .line 554
    .line 555
    :cond_14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 556
    .line 557
    .line 558
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Work;->Companion:Lcom/apple/android/music/mediaapi/models/Work$Companion;

    .line 559
    .line 560
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Work$Companion;->serializer()Lbk/c;

    .line 561
    .line 562
    .line 563
    move-result-object v0

    .line 564
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object p0

    .line 568
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 569
    .line 570
    return-object p0

    .line 571
    :sswitch_15
    const-string v1, "songs"

    .line 572
    .line 573
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    move-result v0

    .line 577
    if-nez v0, :cond_15

    .line 578
    .line 579
    goto/16 :goto_0

    .line 580
    .line 581
    :cond_15
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 582
    .line 583
    .line 584
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Song;->Companion:Lcom/apple/android/music/mediaapi/models/Song$Companion;

    .line 585
    .line 586
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Song$Companion;->serializer()Lbk/c;

    .line 587
    .line 588
    .line 589
    move-result-object v0

    .line 590
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object p0

    .line 594
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 595
    .line 596
    return-object p0

    .line 597
    :sswitch_16
    const-string v1, "rooms"

    .line 598
    .line 599
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 600
    .line 601
    .line 602
    move-result v0

    .line 603
    if-nez v0, :cond_16

    .line 604
    .line 605
    goto/16 :goto_0

    .line 606
    .line 607
    :cond_16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 608
    .line 609
    .line 610
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Room;->Companion:Lcom/apple/android/music/mediaapi/models/Room$Companion;

    .line 611
    .line 612
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Room$Companion;->serializer()Lbk/c;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 617
    .line 618
    .line 619
    move-result-object p0

    .line 620
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 621
    .line 622
    return-object p0

    .line 623
    :sswitch_17
    const-string v1, "library-albums"

    .line 624
    .line 625
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 626
    .line 627
    .line 628
    move-result v0

    .line 629
    if-nez v0, :cond_17

    .line 630
    .line 631
    goto/16 :goto_0

    .line 632
    .line 633
    :cond_17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 634
    .line 635
    .line 636
    sget-object v0, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;->Companion:Lcom/apple/android/music/mediaapi/models/LibraryAlbum$Companion;

    .line 637
    .line 638
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/LibraryAlbum$Companion;->serializer()Lbk/c;

    .line 639
    .line 640
    .line 641
    move-result-object v0

    .line 642
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object p0

    .line 646
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 647
    .line 648
    return-object p0

    .line 649
    :sswitch_18
    const-string v1, "social-profiles"

    .line 650
    .line 651
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 652
    .line 653
    .line 654
    move-result v0

    .line 655
    if-nez v0, :cond_18

    .line 656
    .line 657
    goto/16 :goto_0

    .line 658
    .line 659
    :cond_18
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 660
    .line 661
    .line 662
    sget-object v0, Lcom/apple/android/music/mediaapi/models/SocialProfile;->Companion:Lcom/apple/android/music/mediaapi/models/SocialProfile$Companion;

    .line 663
    .line 664
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/SocialProfile$Companion;->serializer()Lbk/c;

    .line 665
    .line 666
    .line 667
    move-result-object v0

    .line 668
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 669
    .line 670
    .line 671
    move-result-object p0

    .line 672
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 673
    .line 674
    return-object p0

    .line 675
    :sswitch_19
    const-string v1, "tv-episodes"

    .line 676
    .line 677
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 678
    .line 679
    .line 680
    move-result v0

    .line 681
    if-nez v0, :cond_19

    .line 682
    .line 683
    goto/16 :goto_0

    .line 684
    .line 685
    :cond_19
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 686
    .line 687
    .line 688
    sget-object v0, Lcom/apple/android/music/mediaapi/models/TvEpisode;->Companion:Lcom/apple/android/music/mediaapi/models/TvEpisode$Companion;

    .line 689
    .line 690
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/TvEpisode$Companion;->serializer()Lbk/c;

    .line 691
    .line 692
    .line 693
    move-result-object v0

    .line 694
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 695
    .line 696
    .line 697
    move-result-object p0

    .line 698
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 699
    .line 700
    return-object p0

    .line 701
    :sswitch_1a
    const-string v1, "canvas-shelves-collection"

    .line 702
    .line 703
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 704
    .line 705
    .line 706
    move-result v0

    .line 707
    if-nez v0, :cond_1a

    .line 708
    .line 709
    goto/16 :goto_0

    .line 710
    .line 711
    :cond_1a
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 712
    .line 713
    .line 714
    sget-object v0, Lcom/apple/android/music/mediaapi/models/CanvasShelvesCollection;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesCollection$Companion;

    .line 715
    .line 716
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesCollection$Companion;->serializer()Lbk/c;

    .line 717
    .line 718
    .line 719
    move-result-object v0

    .line 720
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 721
    .line 722
    .line 723
    move-result-object p0

    .line 724
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 725
    .line 726
    return-object p0

    .line 727
    :sswitch_1b
    const-string v1, "uploaded-videos"

    .line 728
    .line 729
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 730
    .line 731
    .line 732
    move-result v0

    .line 733
    if-nez v0, :cond_1b

    .line 734
    .line 735
    goto/16 :goto_0

    .line 736
    .line 737
    :cond_1b
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 738
    .line 739
    .line 740
    sget-object v0, Lcom/apple/android/music/mediaapi/models/UploadedVideo;->Companion:Lcom/apple/android/music/mediaapi/models/UploadedVideo$Companion;

    .line 741
    .line 742
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/UploadedVideo$Companion;->serializer()Lbk/c;

    .line 743
    .line 744
    .line 745
    move-result-object v0

    .line 746
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 747
    .line 748
    .line 749
    move-result-object p0

    .line 750
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 751
    .line 752
    return-object p0

    .line 753
    :sswitch_1c
    const-string v1, "concerts"

    .line 754
    .line 755
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 756
    .line 757
    .line 758
    move-result v0

    .line 759
    if-nez v0, :cond_1c

    .line 760
    .line 761
    goto/16 :goto_0

    .line 762
    .line 763
    :cond_1c
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 764
    .line 765
    .line 766
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Concert;->Companion:Lcom/apple/android/music/mediaapi/models/Concert$Companion;

    .line 767
    .line 768
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Concert$Companion;->serializer()Lbk/c;

    .line 769
    .line 770
    .line 771
    move-result-object v0

    .line 772
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 773
    .line 774
    .line 775
    move-result-object p0

    .line 776
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 777
    .line 778
    return-object p0

    .line 779
    :sswitch_1d
    const-string v1, "canvas-shelves-client-marker"

    .line 780
    .line 781
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 782
    .line 783
    .line 784
    move-result v0

    .line 785
    if-nez v0, :cond_1d

    .line 786
    .line 787
    goto/16 :goto_0

    .line 788
    .line 789
    :cond_1d
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 790
    .line 791
    .line 792
    sget-object v0, Lcom/apple/android/music/mediaapi/models/CanvasShelvesClientMarker;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesClientMarker$Companion;

    .line 793
    .line 794
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesClientMarker$Companion;->serializer()Lbk/c;

    .line 795
    .line 796
    .line 797
    move-result-object v0

    .line 798
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 799
    .line 800
    .line 801
    move-result-object p0

    .line 802
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 803
    .line 804
    return-object p0

    .line 805
    :sswitch_1e
    const-string v1, "artists"

    .line 806
    .line 807
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 808
    .line 809
    .line 810
    move-result v0

    .line 811
    if-nez v0, :cond_1e

    .line 812
    .line 813
    goto/16 :goto_0

    .line 814
    .line 815
    :cond_1e
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 816
    .line 817
    .line 818
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Artist;->Companion:Lcom/apple/android/music/mediaapi/models/Artist$Companion;

    .line 819
    .line 820
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Artist$Companion;->serializer()Lbk/c;

    .line 821
    .line 822
    .line 823
    move-result-object v0

    .line 824
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 825
    .line 826
    .line 827
    move-result-object p0

    .line 828
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 829
    .line 830
    return-object p0

    .line 831
    :sswitch_1f
    const-string v1, "venues"

    .line 832
    .line 833
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 834
    .line 835
    .line 836
    move-result v0

    .line 837
    if-nez v0, :cond_1f

    .line 838
    .line 839
    goto/16 :goto_0

    .line 840
    .line 841
    :cond_1f
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 842
    .line 843
    .line 844
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Venue;->Companion:Lcom/apple/android/music/mediaapi/models/Venue$Companion;

    .line 845
    .line 846
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Venue$Companion;->serializer()Lbk/c;

    .line 847
    .line 848
    .line 849
    move-result-object v0

    .line 850
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 851
    .line 852
    .line 853
    move-result-object p0

    .line 854
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 855
    .line 856
    return-object p0

    .line 857
    :sswitch_20
    const-string v1, "tv-shows"

    .line 858
    .line 859
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 860
    .line 861
    .line 862
    move-result v0

    .line 863
    if-nez v0, :cond_20

    .line 864
    .line 865
    goto/16 :goto_0

    .line 866
    .line 867
    :cond_20
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 868
    .line 869
    .line 870
    sget-object v0, Lcom/apple/android/music/mediaapi/models/TVShow;->Companion:Lcom/apple/android/music/mediaapi/models/TVShow$Companion;

    .line 871
    .line 872
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/TVShow$Companion;->serializer()Lbk/c;

    .line 873
    .line 874
    .line 875
    move-result-object v0

    .line 876
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 877
    .line 878
    .line 879
    move-result-object p0

    .line 880
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 881
    .line 882
    return-object p0

    .line 883
    :sswitch_21
    const-string v1, "marketing-items"

    .line 884
    .line 885
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 886
    .line 887
    .line 888
    move-result v0

    .line 889
    if-nez v0, :cond_21

    .line 890
    .line 891
    goto/16 :goto_0

    .line 892
    .line 893
    :cond_21
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 894
    .line 895
    .line 896
    sget-object v0, Lcom/apple/android/music/mediaapi/models/MarketingItems;->Companion:Lcom/apple/android/music/mediaapi/models/MarketingItems$Companion;

    .line 897
    .line 898
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MarketingItems$Companion;->serializer()Lbk/c;

    .line 899
    .line 900
    .line 901
    move-result-object v0

    .line 902
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 903
    .line 904
    .line 905
    move-result-object p0

    .line 906
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 907
    .line 908
    return-object p0

    .line 909
    :sswitch_22
    const-string v1, "tv-seasons"

    .line 910
    .line 911
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 912
    .line 913
    .line 914
    move-result v0

    .line 915
    if-nez v0, :cond_22

    .line 916
    .line 917
    goto/16 :goto_0

    .line 918
    .line 919
    :cond_22
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 920
    .line 921
    .line 922
    sget-object v0, Lcom/apple/android/music/mediaapi/models/TvSeason;->Companion:Lcom/apple/android/music/mediaapi/models/TvSeason$Companion;

    .line 923
    .line 924
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/TvSeason$Companion;->serializer()Lbk/c;

    .line 925
    .line 926
    .line 927
    move-result-object v0

    .line 928
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 929
    .line 930
    .line 931
    move-result-object p0

    .line 932
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 933
    .line 934
    return-object p0

    .line 935
    :sswitch_23
    const-string v1, "lyrics"

    .line 936
    .line 937
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 938
    .line 939
    .line 940
    move-result v0

    .line 941
    if-nez v0, :cond_23

    .line 942
    .line 943
    goto/16 :goto_0

    .line 944
    .line 945
    :cond_23
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 946
    .line 947
    .line 948
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Lyrics;->Companion:Lcom/apple/android/music/mediaapi/models/Lyrics$Companion;

    .line 949
    .line 950
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Lyrics$Companion;->serializer()Lbk/c;

    .line 951
    .line 952
    .line 953
    move-result-object v0

    .line 954
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 955
    .line 956
    .line 957
    move-result-object p0

    .line 958
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 959
    .line 960
    return-object p0

    .line 961
    :sswitch_24
    const-string v1, "uploaded-audios"

    .line 962
    .line 963
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 964
    .line 965
    .line 966
    move-result v0

    .line 967
    if-nez v0, :cond_24

    .line 968
    .line 969
    goto/16 :goto_0

    .line 970
    .line 971
    :cond_24
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 972
    .line 973
    .line 974
    sget-object v0, Lcom/apple/android/music/mediaapi/models/UploadedVideo;->Companion:Lcom/apple/android/music/mediaapi/models/UploadedVideo$Companion;

    .line 975
    .line 976
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/UploadedVideo$Companion;->serializer()Lbk/c;

    .line 977
    .line 978
    .line 979
    move-result-object v0

    .line 980
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 981
    .line 982
    .line 983
    move-result-object p0

    .line 984
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 985
    .line 986
    return-object p0

    .line 987
    :sswitch_25
    const-string v1, "genres"

    .line 988
    .line 989
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 990
    .line 991
    .line 992
    move-result v0

    .line 993
    if-nez v0, :cond_25

    .line 994
    .line 995
    goto/16 :goto_0

    .line 996
    .line 997
    :cond_25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 998
    .line 999
    .line 1000
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Genre;->Companion:Lcom/apple/android/music/mediaapi/models/Genre$Companion;

    .line 1001
    .line 1002
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Genre$Companion;->serializer()Lbk/c;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v0

    .line 1006
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 1007
    .line 1008
    .line 1009
    move-result-object p0

    .line 1010
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1011
    .line 1012
    return-object p0

    .line 1013
    :sswitch_26
    const-string v1, "storefronts"

    .line 1014
    .line 1015
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1016
    .line 1017
    .line 1018
    move-result v0

    .line 1019
    if-nez v0, :cond_26

    .line 1020
    .line 1021
    goto/16 :goto_0

    .line 1022
    .line 1023
    :cond_26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1024
    .line 1025
    .line 1026
    sget-object v0, Lcom/apple/android/music/mediaapi/models/StoreFront;->Companion:Lcom/apple/android/music/mediaapi/models/StoreFront$Companion;

    .line 1027
    .line 1028
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StoreFront$Companion;->serializer()Lbk/c;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v0

    .line 1032
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 1033
    .line 1034
    .line 1035
    move-result-object p0

    .line 1036
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1037
    .line 1038
    return-object p0

    .line 1039
    :sswitch_27
    const-string v1, "apple-curators"

    .line 1040
    .line 1041
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1042
    .line 1043
    .line 1044
    move-result v0

    .line 1045
    if-nez v0, :cond_27

    .line 1046
    .line 1047
    goto/16 :goto_0

    .line 1048
    .line 1049
    :cond_27
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1050
    .line 1051
    .line 1052
    sget-object v0, Lcom/apple/android/music/mediaapi/models/AppleCurator;->Companion:Lcom/apple/android/music/mediaapi/models/AppleCurator$Companion;

    .line 1053
    .line 1054
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/AppleCurator$Companion;->serializer()Lbk/c;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v0

    .line 1058
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 1059
    .line 1060
    .line 1061
    move-result-object p0

    .line 1062
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1063
    .line 1064
    return-object p0

    .line 1065
    :sswitch_28
    const-string v1, "composers"

    .line 1066
    .line 1067
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1068
    .line 1069
    .line 1070
    move-result v0

    .line 1071
    if-nez v0, :cond_28

    .line 1072
    .line 1073
    goto/16 :goto_0

    .line 1074
    .line 1075
    :cond_28
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1076
    .line 1077
    .line 1078
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Composer;->Companion:Lcom/apple/android/music/mediaapi/models/Composer$Companion;

    .line 1079
    .line 1080
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Composer$Companion;->serializer()Lbk/c;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v0

    .line 1084
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 1085
    .line 1086
    .line 1087
    move-result-object p0

    .line 1088
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1089
    .line 1090
    return-object p0

    .line 1091
    :sswitch_29
    const-string v1, "albums"

    .line 1092
    .line 1093
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1094
    .line 1095
    .line 1096
    move-result v0

    .line 1097
    if-nez v0, :cond_29

    .line 1098
    .line 1099
    goto/16 :goto_0

    .line 1100
    .line 1101
    :cond_29
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1102
    .line 1103
    .line 1104
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Album;->Companion:Lcom/apple/android/music/mediaapi/models/Album$Companion;

    .line 1105
    .line 1106
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Album$Companion;->serializer()Lbk/c;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v0

    .line 1110
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 1111
    .line 1112
    .line 1113
    move-result-object p0

    .line 1114
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1115
    .line 1116
    return-object p0

    .line 1117
    :sswitch_2a
    const-string v1, "music-summaries"

    .line 1118
    .line 1119
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1120
    .line 1121
    .line 1122
    move-result v0

    .line 1123
    if-nez v0, :cond_2a

    .line 1124
    .line 1125
    goto/16 :goto_0

    .line 1126
    .line 1127
    :cond_2a
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1128
    .line 1129
    .line 1130
    sget-object v0, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->Companion:Lcom/apple/android/music/mediaapi/models/MusicSummaries$Companion;

    .line 1131
    .line 1132
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MusicSummaries$Companion;->serializer()Lbk/c;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v0

    .line 1136
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 1137
    .line 1138
    .line 1139
    move-result-object p0

    .line 1140
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1141
    .line 1142
    return-object p0

    .line 1143
    :sswitch_2b
    const-string v1, "groupings"

    .line 1144
    .line 1145
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1146
    .line 1147
    .line 1148
    move-result v0

    .line 1149
    if-nez v0, :cond_2b

    .line 1150
    .line 1151
    goto/16 :goto_0

    .line 1152
    .line 1153
    :cond_2b
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1154
    .line 1155
    .line 1156
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Grouping;->Companion:Lcom/apple/android/music/mediaapi/models/Grouping$Companion;

    .line 1157
    .line 1158
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Grouping$Companion;->serializer()Lbk/c;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v0

    .line 1162
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 1163
    .line 1164
    .line 1165
    move-result-object p0

    .line 1166
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1167
    .line 1168
    return-object p0

    .line 1169
    :sswitch_2c
    const-string v1, "library-artists"

    .line 1170
    .line 1171
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1172
    .line 1173
    .line 1174
    move-result v0

    .line 1175
    if-nez v0, :cond_2c

    .line 1176
    .line 1177
    goto :goto_0

    .line 1178
    :cond_2c
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1179
    .line 1180
    .line 1181
    sget-object v0, Lcom/apple/android/music/mediaapi/models/LibraryArtist;->Companion:Lcom/apple/android/music/mediaapi/models/LibraryArtist$Companion;

    .line 1182
    .line 1183
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/LibraryArtist$Companion;->serializer()Lbk/c;

    .line 1184
    .line 1185
    .line 1186
    move-result-object v0

    .line 1187
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 1188
    .line 1189
    .line 1190
    move-result-object p0

    .line 1191
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1192
    .line 1193
    return-object p0

    .line 1194
    :sswitch_2d
    const-string v1, "playlists"

    .line 1195
    .line 1196
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1197
    .line 1198
    .line 1199
    move-result v0

    .line 1200
    if-nez v0, :cond_2d

    .line 1201
    .line 1202
    goto :goto_0

    .line 1203
    :cond_2d
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1204
    .line 1205
    .line 1206
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Playlist;->Companion:Lcom/apple/android/music/mediaapi/models/Playlist$Companion;

    .line 1207
    .line 1208
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Playlist$Companion;->serializer()Lbk/c;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v0

    .line 1212
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 1213
    .line 1214
    .line 1215
    move-result-object p0

    .line 1216
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1217
    .line 1218
    return-object p0

    .line 1219
    :sswitch_2e
    const-string v1, "playlist-collaborations"

    .line 1220
    .line 1221
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1222
    .line 1223
    .line 1224
    move-result v0

    .line 1225
    if-nez v0, :cond_2e

    .line 1226
    .line 1227
    goto :goto_0

    .line 1228
    :cond_2e
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1229
    .line 1230
    .line 1231
    sget-object v0, Lcom/apple/android/music/mediaapi/models/PlaylistCollaborations;->Companion:Lcom/apple/android/music/mediaapi/models/PlaylistCollaborations$Companion;

    .line 1232
    .line 1233
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/PlaylistCollaborations$Companion;->serializer()Lbk/c;

    .line 1234
    .line 1235
    .line 1236
    move-result-object v0

    .line 1237
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 1238
    .line 1239
    .line 1240
    move-result-object p0

    .line 1241
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1242
    .line 1243
    return-object p0

    .line 1244
    :sswitch_2f
    const-string v1, "syllable-lyrics"

    .line 1245
    .line 1246
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1247
    .line 1248
    .line 1249
    move-result v0

    .line 1250
    if-nez v0, :cond_2f

    .line 1251
    .line 1252
    goto :goto_0

    .line 1253
    :cond_2f
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1254
    .line 1255
    .line 1256
    sget-object v0, Lcom/apple/android/music/mediaapi/models/SyllableLyrics;->Companion:Lcom/apple/android/music/mediaapi/models/SyllableLyrics$Companion;

    .line 1257
    .line 1258
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/SyllableLyrics$Companion;->serializer()Lbk/c;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v0

    .line 1262
    invoke-virtual {v2, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 1263
    .line 1264
    .line 1265
    move-result-object p0

    .line 1266
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1267
    .line 1268
    return-object p0

    .line 1269
    :cond_30
    :goto_0
    const/4 p0, 0x0

    .line 1270
    return-object p0

    .line 1271
    :sswitch_data_0
    .sparse-switch
        -0x7f45925f -> :sswitch_2f
        -0x7c73a3d7 -> :sswitch_2e
        -0x6f36471f -> :sswitch_2d
        -0x5990d906 -> :sswitch_2c
        -0x585afc30 -> :sswitch_2b
        -0x56e8b2e4 -> :sswitch_2a
        -0x5459b01c -> :sswitch_29
        -0x536e9cad -> :sswitch_28
        -0x510ba350 -> :sswitch_27
        -0x4cac0c75 -> :sswitch_26
        -0x4a79d8b0 -> :sswitch_25
        -0x45774096 -> :sswitch_24
        -0x40d6180c -> :sswitch_23
        -0x3f45be5b -> :sswitch_22
        -0x3d32eea7 -> :sswitch_21
        -0x3888c1f5 -> :sswitch_20
        -0x30e11c1c -> :sswitch_1f
        -0x2ba6f5f4 -> :sswitch_1e
        -0x22f42ede -> :sswitch_1d
        -0x22c02573 -> :sswitch_1c
        -0x224aa49b -> :sswitch_1b
        -0x1e60b048 -> :sswitch_1a
        -0x437573d -> :sswitch_19
        -0xceddb6 -> :sswitch_18
        0x501dd36 -> :sswitch_17
        0x67a9af8 -> :sswitch_16
        0x688adfe -> :sswitch_15
        0x6c11b82 -> :sswitch_14
        0x9fe47d2 -> :sswitch_13
        0xdaac8bd -> :sswitch_12
        0x14b76bd3 -> :sswitch_11
        0x1918dfeb -> :sswitch_10
        0x1dfe7ee6 -> :sswitch_f
        0x2163379d -> :sswitch_e
        0x22b4f23d -> :sswitch_d
        0x269aac3a -> :sswitch_c
        0x2817b400 -> :sswitch_b
        0x2ba98d25 -> :sswitch_a
        0x35cc524f -> :sswitch_9
        0x39998f38 -> :sswitch_8
        0x4a7f20a7 -> :sswitch_7
        0x4b85215f -> :sswitch_6
        0x4e9425bf -> :sswitch_5
        0x53bd2e6c -> :sswitch_4
        0x647010fb -> :sswitch_3
        0x68ed0af3 -> :sswitch_2
        0x7a1b3bed -> :sswitch_1
        0x7d4d41c7 -> :sswitch_0
    .end sparse-switch
.end method

.method public static final c(Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_4

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    const/16 v1, 0x32

    .line 20
    .line 21
    if-le p0, v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 24
    .line 25
    .line 26
    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 36
    .line 37
    .line 38
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 39
    const/4 v2, 0x0

    .line 40
    :goto_0
    if-ge v2, v1, :cond_3

    .line 41
    .line 42
    :try_start_1
    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const-string v4, "toString(...)"

    .line 51
    .line 52
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v3}, Lx9/a2;->b(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :catch_0
    move-exception v3

    .line 66
    :try_start_2
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catch_1
    move-exception p0

    .line 73
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    const/4 p0, 0x0

    .line 77
    :cond_3
    return-object p0

    .line 78
    :cond_4
    :goto_2
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 79
    .line 80
    return-object p0
.end method

.method public static final d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 4

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    :try_start_0
    sget-object v0, Lx9/a2;->a:Lgk/r;

    .line 5
    .line 6
    new-instance v1, Lbk/f;

    .line 7
    .line 8
    const-class v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 11
    .line 12
    invoke-virtual {v3, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-direct {v1, v2}, Lbk/f;-><init>(Lvi/d;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    return-object p0

    .line 24
    :catch_0
    move-exception p0

    .line 25
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    :goto_0
    const-string p0, ""

    .line 29
    .line 30
    return-object p0
.end method

.method public static final e(Ljava/util/List;)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 3
    .line 4
    const-string v1, "[]"

    .line 5
    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_2

    .line 15
    :cond_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/16 v2, 0x32

    .line 20
    .line 21
    if-le v0, v2, :cond_1

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    :cond_1
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    .line 27
    .line 28
    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 29
    .line 30
    .line 31
    move-object v2, p0

    .line 32
    check-cast v2, Ljava/lang/Iterable;

    .line 33
    .line 34
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    :cond_2
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 49
    .line 50
    invoke-static {v3}, Lx9/a2;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-lez v4, :cond_2

    .line 59
    .line 60
    new-instance v4, Lorg/json/JSONObject;

    .line 61
    .line 62
    invoke-direct {v4, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v4}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catch_0
    move-exception v0

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    invoke-virtual {v0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v2, "toString(...)"

    .line 76
    .line 77
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    const v3, 0xc350

    .line 85
    .line 86
    .line 87
    if-le v2, v3, :cond_4

    .line 88
    .line 89
    invoke-interface {p0}, Ljava/util/List;->size()I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 90
    .line 91
    .line 92
    :cond_4
    return-object v0

    .line 93
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 97
    .line 98
    .line 99
    :cond_5
    :goto_2
    return-object v1
.end method
