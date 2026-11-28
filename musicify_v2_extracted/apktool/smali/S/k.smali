.class public final synthetic LS/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LS/k;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;)V
    .locals 0

    .line 2
    const/4 p1, 0x4

    iput p1, p0, LS/k;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget p0, p0, LS/k;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/String;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    sparse-switch p0, :sswitch_data_0

    .line 15
    .line 16
    .line 17
    goto/16 :goto_1

    .line 18
    .line 19
    :sswitch_0
    const-string p0, "canvas-shelves-text"

    .line 20
    .line 21
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    sget-object p0, Lcom/apple/android/music/mediaapi/models/CanvasShelvesText;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesText$Companion;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesText$Companion;->serializer()Lbk/c;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    goto/16 :goto_0

    .line 34
    .line 35
    :sswitch_1
    const-string p0, "activities"

    .line 36
    .line 37
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_0

    .line 42
    .line 43
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Activity;->Companion:Lcom/apple/android/music/mediaapi/models/Activity$Companion;

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Activity$Companion;->serializer()Lbk/c;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    goto/16 :goto_0

    .line 50
    .line 51
    :sswitch_2
    const-string p0, "audio-analysis"

    .line 52
    .line 53
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_0

    .line 58
    .line 59
    sget-object p0, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;->Companion:Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;->serializer()Lbk/c;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    goto/16 :goto_0

    .line 66
    .line 67
    :sswitch_3
    const-string p0, "record-labels"

    .line 68
    .line 69
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-eqz p0, :cond_0

    .line 74
    .line 75
    sget-object p0, Lcom/apple/android/music/mediaapi/models/RecordLabel;->Companion:Lcom/apple/android/music/mediaapi/models/RecordLabel$Companion;

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/RecordLabel$Companion;->serializer()Lbk/c;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    goto/16 :goto_0

    .line 82
    .line 83
    :sswitch_4
    const-string p0, "music-summaries-milestones"

    .line 84
    .line 85
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-eqz p0, :cond_0

    .line 90
    .line 91
    sget-object p0, Lcom/apple/android/music/mediaapi/models/MusicSummariesMilestones;->Companion:Lcom/apple/android/music/mediaapi/models/MusicSummariesMilestones$Companion;

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MusicSummariesMilestones$Companion;->serializer()Lbk/c;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    goto/16 :goto_0

    .line 98
    .line 99
    :sswitch_5
    const-string p0, "library-songs"

    .line 100
    .line 101
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    if-eqz p0, :cond_0

    .line 106
    .line 107
    sget-object p0, Lcom/apple/android/music/mediaapi/models/LibrarySong;->Companion:Lcom/apple/android/music/mediaapi/models/LibrarySong$Companion;

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/LibrarySong$Companion;->serializer()Lbk/c;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    goto/16 :goto_0

    .line 114
    .line 115
    :sswitch_6
    const-string p0, "stations"

    .line 116
    .line 117
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    if-eqz p0, :cond_0

    .line 122
    .line 123
    sget-object p0, Lcom/apple/android/music/mediaapi/models/RadioStation;->Companion:Lcom/apple/android/music/mediaapi/models/RadioStation$Companion;

    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/RadioStation$Companion;->serializer()Lbk/c;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    goto/16 :goto_0

    .line 130
    .line 131
    :sswitch_7
    const-string p0, "multirooms"

    .line 132
    .line 133
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result p0

    .line 137
    if-eqz p0, :cond_0

    .line 138
    .line 139
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Multiroom;->Companion:Lcom/apple/android/music/mediaapi/models/Multiroom$Companion;

    .line 140
    .line 141
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Multiroom$Companion;->serializer()Lbk/c;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    goto/16 :goto_0

    .line 146
    .line 147
    :sswitch_8
    const-string p0, "canvas-shelves-header"

    .line 148
    .line 149
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    if-eqz p0, :cond_0

    .line 154
    .line 155
    sget-object p0, Lcom/apple/android/music/mediaapi/models/CanvasShelvesHeader;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesHeader$Companion;

    .line 156
    .line 157
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesHeader$Companion;->serializer()Lbk/c;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    goto/16 :goto_0

    .line 162
    .line 163
    :sswitch_9
    const-string p0, "genre-period-summaries"

    .line 164
    .line 165
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result p0

    .line 169
    if-eqz p0, :cond_0

    .line 170
    .line 171
    sget-object p0, Lcom/apple/android/music/mediaapi/models/GenrePeriodSummaries;->Companion:Lcom/apple/android/music/mediaapi/models/GenrePeriodSummaries$Companion;

    .line 172
    .line 173
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/GenrePeriodSummaries$Companion;->serializer()Lbk/c;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    goto/16 :goto_0

    .line 178
    .line 179
    :sswitch_a
    const-string p0, "monthly-song-period-summaries"

    .line 180
    .line 181
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result p0

    .line 185
    if-eqz p0, :cond_0

    .line 186
    .line 187
    sget-object p0, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;->Companion:Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$Companion;

    .line 188
    .line 189
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$Companion;->serializer()Lbk/c;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    goto/16 :goto_0

    .line 194
    .line 195
    :sswitch_b
    const-string p0, "credit-artists"

    .line 196
    .line 197
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result p0

    .line 201
    if-eqz p0, :cond_0

    .line 202
    .line 203
    sget-object p0, Lcom/apple/android/music/mediaapi/models/CreditArtist;->Companion:Lcom/apple/android/music/mediaapi/models/CreditArtist$Companion;

    .line 204
    .line 205
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/CreditArtist$Companion;->serializer()Lbk/c;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    goto/16 :goto_0

    .line 210
    .line 211
    :sswitch_c
    const-string p0, "library-playlists"

    .line 212
    .line 213
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result p0

    .line 217
    if-eqz p0, :cond_0

    .line 218
    .line 219
    sget-object p0, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;->Companion:Lcom/apple/android/music/mediaapi/models/LibraryPlaylist$Companion;

    .line 220
    .line 221
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist$Companion;->serializer()Lbk/c;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    goto/16 :goto_0

    .line 226
    .line 227
    :sswitch_d
    const-string p0, "canvas-shelves-group"

    .line 228
    .line 229
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result p0

    .line 233
    if-eqz p0, :cond_0

    .line 234
    .line 235
    sget-object p0, Lcom/apple/android/music/mediaapi/models/CanvasShelvesGroup;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesGroup$Companion;

    .line 236
    .line 237
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesGroup$Companion;->serializer()Lbk/c;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    goto/16 :goto_0

    .line 242
    .line 243
    :sswitch_e
    const-string p0, "album-period-summaries"

    .line 244
    .line 245
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result p0

    .line 249
    if-eqz p0, :cond_0

    .line 250
    .line 251
    sget-object p0, Lcom/apple/android/music/mediaapi/models/AlbumPeriodSummaries;->Companion:Lcom/apple/android/music/mediaapi/models/AlbumPeriodSummaries$Companion;

    .line 252
    .line 253
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/AlbumPeriodSummaries$Companion;->serializer()Lbk/c;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    goto/16 :goto_0

    .line 258
    .line 259
    :sswitch_f
    const-string p0, "music-videos"

    .line 260
    .line 261
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result p0

    .line 265
    if-eqz p0, :cond_0

    .line 266
    .line 267
    sget-object p0, Lcom/apple/android/music/mediaapi/models/MusicVideo;->Companion:Lcom/apple/android/music/mediaapi/models/MusicVideo$Companion;

    .line 268
    .line 269
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MusicVideo$Companion;->serializer()Lbk/c;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    goto/16 :goto_0

    .line 274
    .line 275
    :sswitch_10
    const-string p0, "editorial-items"

    .line 276
    .line 277
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result p0

    .line 281
    if-eqz p0, :cond_0

    .line 282
    .line 283
    sget-object p0, Lcom/apple/android/music/mediaapi/models/EditorialItem;->Companion:Lcom/apple/android/music/mediaapi/models/EditorialItem$Companion;

    .line 284
    .line 285
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/EditorialItem$Companion;->serializer()Lbk/c;

    .line 286
    .line 287
    .line 288
    move-result-object p0

    .line 289
    goto/16 :goto_0

    .line 290
    .line 291
    :sswitch_11
    const-string p0, "playlist-period-summaries"

    .line 292
    .line 293
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result p0

    .line 297
    if-eqz p0, :cond_0

    .line 298
    .line 299
    sget-object p0, Lcom/apple/android/music/mediaapi/models/PlaylistPeriodSummaries;->Companion:Lcom/apple/android/music/mediaapi/models/PlaylistPeriodSummaries$Companion;

    .line 300
    .line 301
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/PlaylistPeriodSummaries$Companion;->serializer()Lbk/c;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    goto/16 :goto_0

    .line 306
    .line 307
    :sswitch_12
    const-string p0, "editorial-elements"

    .line 308
    .line 309
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result p0

    .line 313
    if-eqz p0, :cond_0

    .line 314
    .line 315
    sget-object p0, Lcom/apple/android/music/mediaapi/models/EditorialElement;->Companion:Lcom/apple/android/music/mediaapi/models/EditorialElement$Companion;

    .line 316
    .line 317
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/EditorialElement$Companion;->serializer()Lbk/c;

    .line 318
    .line 319
    .line 320
    move-result-object p0

    .line 321
    goto/16 :goto_0

    .line 322
    .line 323
    :sswitch_13
    const-string p0, "curators"

    .line 324
    .line 325
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result p0

    .line 329
    if-eqz p0, :cond_0

    .line 330
    .line 331
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Curator;->Companion:Lcom/apple/android/music/mediaapi/models/Curator$Companion;

    .line 332
    .line 333
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Curator$Companion;->serializer()Lbk/c;

    .line 334
    .line 335
    .line 336
    move-result-object p0

    .line 337
    goto/16 :goto_0

    .line 338
    .line 339
    :sswitch_14
    const-string p0, "personal-recommendation"

    .line 340
    .line 341
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result p0

    .line 345
    if-eqz p0, :cond_0

    .line 346
    .line 347
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Recommendation;->Companion:Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;

    .line 348
    .line 349
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;->serializer()Lbk/c;

    .line 350
    .line 351
    .line 352
    move-result-object p0

    .line 353
    goto/16 :goto_0

    .line 354
    .line 355
    :sswitch_15
    const-string p0, "music-movies"

    .line 356
    .line 357
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result p0

    .line 361
    if-eqz p0, :cond_0

    .line 362
    .line 363
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Movie;->Companion:Lcom/apple/android/music/mediaapi/models/Movie$Companion;

    .line 364
    .line 365
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Movie$Companion;->serializer()Lbk/c;

    .line 366
    .line 367
    .line 368
    move-result-object p0

    .line 369
    goto/16 :goto_0

    .line 370
    .line 371
    :sswitch_16
    const-string p0, "role-categories"

    .line 372
    .line 373
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result p0

    .line 377
    if-eqz p0, :cond_0

    .line 378
    .line 379
    sget-object p0, Lcom/apple/android/music/mediaapi/models/RoleCategory;->Companion:Lcom/apple/android/music/mediaapi/models/RoleCategory$Companion;

    .line 380
    .line 381
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/RoleCategory$Companion;->serializer()Lbk/c;

    .line 382
    .line 383
    .line 384
    move-result-object p0

    .line 385
    goto/16 :goto_0

    .line 386
    .line 387
    :sswitch_17
    const-string p0, "song-period-summaries"

    .line 388
    .line 389
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result p0

    .line 393
    if-eqz p0, :cond_0

    .line 394
    .line 395
    sget-object p0, Lcom/apple/android/music/mediaapi/models/SongPeriodSummaries;->Companion:Lcom/apple/android/music/mediaapi/models/SongPeriodSummaries$Companion;

    .line 396
    .line 397
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/SongPeriodSummaries$Companion;->serializer()Lbk/c;

    .line 398
    .line 399
    .line 400
    move-result-object p0

    .line 401
    goto/16 :goto_0

    .line 402
    .line 403
    :sswitch_18
    const-string p0, "personal-social-profiles"

    .line 404
    .line 405
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result p0

    .line 409
    if-eqz p0, :cond_0

    .line 410
    .line 411
    sget-object p0, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->Companion:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Companion;

    .line 412
    .line 413
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Companion;->serializer()Lbk/c;

    .line 414
    .line 415
    .line 416
    move-result-object p0

    .line 417
    goto/16 :goto_0

    .line 418
    .line 419
    :sswitch_19
    const-string p0, "station-events"

    .line 420
    .line 421
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result p0

    .line 425
    if-eqz p0, :cond_0

    .line 426
    .line 427
    sget-object p0, Lcom/apple/android/music/mediaapi/models/StationEvent;->Companion:Lcom/apple/android/music/mediaapi/models/StationEvent$Companion;

    .line 428
    .line 429
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/StationEvent$Companion;->serializer()Lbk/c;

    .line 430
    .line 431
    .line 432
    move-result-object p0

    .line 433
    goto/16 :goto_0

    .line 434
    .line 435
    :sswitch_1a
    const-string p0, "works"

    .line 436
    .line 437
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result p0

    .line 441
    if-eqz p0, :cond_0

    .line 442
    .line 443
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Work;->Companion:Lcom/apple/android/music/mediaapi/models/Work$Companion;

    .line 444
    .line 445
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Work$Companion;->serializer()Lbk/c;

    .line 446
    .line 447
    .line 448
    move-result-object p0

    .line 449
    goto/16 :goto_0

    .line 450
    .line 451
    :sswitch_1b
    const-string p0, "songs"

    .line 452
    .line 453
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    move-result p0

    .line 457
    if-eqz p0, :cond_0

    .line 458
    .line 459
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Song;->Companion:Lcom/apple/android/music/mediaapi/models/Song$Companion;

    .line 460
    .line 461
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Song$Companion;->serializer()Lbk/c;

    .line 462
    .line 463
    .line 464
    move-result-object p0

    .line 465
    goto/16 :goto_0

    .line 466
    .line 467
    :sswitch_1c
    const-string p0, "rooms"

    .line 468
    .line 469
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    move-result p0

    .line 473
    if-eqz p0, :cond_0

    .line 474
    .line 475
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Room;->Companion:Lcom/apple/android/music/mediaapi/models/Room$Companion;

    .line 476
    .line 477
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Room$Companion;->serializer()Lbk/c;

    .line 478
    .line 479
    .line 480
    move-result-object p0

    .line 481
    goto/16 :goto_0

    .line 482
    .line 483
    :sswitch_1d
    const-string p0, "library-albums"

    .line 484
    .line 485
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 486
    .line 487
    .line 488
    move-result p0

    .line 489
    if-eqz p0, :cond_0

    .line 490
    .line 491
    sget-object p0, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;->Companion:Lcom/apple/android/music/mediaapi/models/LibraryAlbum$Companion;

    .line 492
    .line 493
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/LibraryAlbum$Companion;->serializer()Lbk/c;

    .line 494
    .line 495
    .line 496
    move-result-object p0

    .line 497
    goto/16 :goto_0

    .line 498
    .line 499
    :sswitch_1e
    const-string p0, "social-profiles"

    .line 500
    .line 501
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 502
    .line 503
    .line 504
    move-result p0

    .line 505
    if-eqz p0, :cond_0

    .line 506
    .line 507
    sget-object p0, Lcom/apple/android/music/mediaapi/models/SocialProfile;->Companion:Lcom/apple/android/music/mediaapi/models/SocialProfile$Companion;

    .line 508
    .line 509
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/SocialProfile$Companion;->serializer()Lbk/c;

    .line 510
    .line 511
    .line 512
    move-result-object p0

    .line 513
    goto/16 :goto_0

    .line 514
    .line 515
    :sswitch_1f
    const-string p0, "tv-episodes"

    .line 516
    .line 517
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 518
    .line 519
    .line 520
    move-result p0

    .line 521
    if-eqz p0, :cond_0

    .line 522
    .line 523
    sget-object p0, Lcom/apple/android/music/mediaapi/models/TvEpisode;->Companion:Lcom/apple/android/music/mediaapi/models/TvEpisode$Companion;

    .line 524
    .line 525
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/TvEpisode$Companion;->serializer()Lbk/c;

    .line 526
    .line 527
    .line 528
    move-result-object p0

    .line 529
    goto/16 :goto_0

    .line 530
    .line 531
    :sswitch_20
    const-string p0, "canvas-shelves-collection"

    .line 532
    .line 533
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result p0

    .line 537
    if-eqz p0, :cond_0

    .line 538
    .line 539
    sget-object p0, Lcom/apple/android/music/mediaapi/models/CanvasShelvesCollection;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesCollection$Companion;

    .line 540
    .line 541
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesCollection$Companion;->serializer()Lbk/c;

    .line 542
    .line 543
    .line 544
    move-result-object p0

    .line 545
    goto/16 :goto_0

    .line 546
    .line 547
    :sswitch_21
    const-string p0, "uploaded-videos"

    .line 548
    .line 549
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 550
    .line 551
    .line 552
    move-result p0

    .line 553
    if-eqz p0, :cond_0

    .line 554
    .line 555
    sget-object p0, Lcom/apple/android/music/mediaapi/models/UploadedVideo;->Companion:Lcom/apple/android/music/mediaapi/models/UploadedVideo$Companion;

    .line 556
    .line 557
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/UploadedVideo$Companion;->serializer()Lbk/c;

    .line 558
    .line 559
    .line 560
    move-result-object p0

    .line 561
    goto/16 :goto_0

    .line 562
    .line 563
    :sswitch_22
    const-string p0, "concerts"

    .line 564
    .line 565
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 566
    .line 567
    .line 568
    move-result p0

    .line 569
    if-eqz p0, :cond_0

    .line 570
    .line 571
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Concert;->Companion:Lcom/apple/android/music/mediaapi/models/Concert$Companion;

    .line 572
    .line 573
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Concert$Companion;->serializer()Lbk/c;

    .line 574
    .line 575
    .line 576
    move-result-object p0

    .line 577
    goto/16 :goto_0

    .line 578
    .line 579
    :sswitch_23
    const-string p0, "canvas-shelves-client-marker"

    .line 580
    .line 581
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 582
    .line 583
    .line 584
    move-result p0

    .line 585
    if-eqz p0, :cond_0

    .line 586
    .line 587
    sget-object p0, Lcom/apple/android/music/mediaapi/models/CanvasShelvesClientMarker;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesClientMarker$Companion;

    .line 588
    .line 589
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesClientMarker$Companion;->serializer()Lbk/c;

    .line 590
    .line 591
    .line 592
    move-result-object p0

    .line 593
    goto/16 :goto_0

    .line 594
    .line 595
    :sswitch_24
    const-string p0, "artists"

    .line 596
    .line 597
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 598
    .line 599
    .line 600
    move-result p0

    .line 601
    if-eqz p0, :cond_0

    .line 602
    .line 603
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Artist;->Companion:Lcom/apple/android/music/mediaapi/models/Artist$Companion;

    .line 604
    .line 605
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Artist$Companion;->serializer()Lbk/c;

    .line 606
    .line 607
    .line 608
    move-result-object p0

    .line 609
    goto/16 :goto_0

    .line 610
    .line 611
    :sswitch_25
    const-string p0, "venues"

    .line 612
    .line 613
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 614
    .line 615
    .line 616
    move-result p0

    .line 617
    if-eqz p0, :cond_0

    .line 618
    .line 619
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Venue;->Companion:Lcom/apple/android/music/mediaapi/models/Venue$Companion;

    .line 620
    .line 621
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Venue$Companion;->serializer()Lbk/c;

    .line 622
    .line 623
    .line 624
    move-result-object p0

    .line 625
    goto/16 :goto_0

    .line 626
    .line 627
    :sswitch_26
    const-string p0, "tv-shows"

    .line 628
    .line 629
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 630
    .line 631
    .line 632
    move-result p0

    .line 633
    if-eqz p0, :cond_0

    .line 634
    .line 635
    sget-object p0, Lcom/apple/android/music/mediaapi/models/TVShow;->Companion:Lcom/apple/android/music/mediaapi/models/TVShow$Companion;

    .line 636
    .line 637
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/TVShow$Companion;->serializer()Lbk/c;

    .line 638
    .line 639
    .line 640
    move-result-object p0

    .line 641
    goto/16 :goto_0

    .line 642
    .line 643
    :sswitch_27
    const-string p0, "marketing-items"

    .line 644
    .line 645
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 646
    .line 647
    .line 648
    move-result p0

    .line 649
    if-eqz p0, :cond_0

    .line 650
    .line 651
    sget-object p0, Lcom/apple/android/music/mediaapi/models/MarketingItems;->Companion:Lcom/apple/android/music/mediaapi/models/MarketingItems$Companion;

    .line 652
    .line 653
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MarketingItems$Companion;->serializer()Lbk/c;

    .line 654
    .line 655
    .line 656
    move-result-object p0

    .line 657
    goto/16 :goto_0

    .line 658
    .line 659
    :sswitch_28
    const-string p0, "tv-seasons"

    .line 660
    .line 661
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 662
    .line 663
    .line 664
    move-result p0

    .line 665
    if-eqz p0, :cond_0

    .line 666
    .line 667
    sget-object p0, Lcom/apple/android/music/mediaapi/models/TvSeason;->Companion:Lcom/apple/android/music/mediaapi/models/TvSeason$Companion;

    .line 668
    .line 669
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/TvSeason$Companion;->serializer()Lbk/c;

    .line 670
    .line 671
    .line 672
    move-result-object p0

    .line 673
    goto/16 :goto_0

    .line 674
    .line 675
    :sswitch_29
    const-string p0, "lyrics"

    .line 676
    .line 677
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 678
    .line 679
    .line 680
    move-result p0

    .line 681
    if-eqz p0, :cond_0

    .line 682
    .line 683
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Lyrics;->Companion:Lcom/apple/android/music/mediaapi/models/Lyrics$Companion;

    .line 684
    .line 685
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Lyrics$Companion;->serializer()Lbk/c;

    .line 686
    .line 687
    .line 688
    move-result-object p0

    .line 689
    goto/16 :goto_0

    .line 690
    .line 691
    :sswitch_2a
    const-string p0, "uploaded-audios"

    .line 692
    .line 693
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 694
    .line 695
    .line 696
    move-result p0

    .line 697
    if-eqz p0, :cond_0

    .line 698
    .line 699
    sget-object p0, Lcom/apple/android/music/mediaapi/models/UploadedAudio;->Companion:Lcom/apple/android/music/mediaapi/models/UploadedAudio$Companion;

    .line 700
    .line 701
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/UploadedAudio$Companion;->serializer()Lbk/c;

    .line 702
    .line 703
    .line 704
    move-result-object p0

    .line 705
    goto/16 :goto_0

    .line 706
    .line 707
    :sswitch_2b
    const-string p0, "genres"

    .line 708
    .line 709
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 710
    .line 711
    .line 712
    move-result p0

    .line 713
    if-eqz p0, :cond_0

    .line 714
    .line 715
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Genre;->Companion:Lcom/apple/android/music/mediaapi/models/Genre$Companion;

    .line 716
    .line 717
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Genre$Companion;->serializer()Lbk/c;

    .line 718
    .line 719
    .line 720
    move-result-object p0

    .line 721
    goto/16 :goto_0

    .line 722
    .line 723
    :sswitch_2c
    const-string p0, "artist-period-summaries"

    .line 724
    .line 725
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 726
    .line 727
    .line 728
    move-result p0

    .line 729
    if-eqz p0, :cond_0

    .line 730
    .line 731
    sget-object p0, Lcom/apple/android/music/mediaapi/models/ArtistPeriodSummaries;->Companion:Lcom/apple/android/music/mediaapi/models/ArtistPeriodSummaries$Companion;

    .line 732
    .line 733
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/ArtistPeriodSummaries$Companion;->serializer()Lbk/c;

    .line 734
    .line 735
    .line 736
    move-result-object p0

    .line 737
    goto/16 :goto_0

    .line 738
    .line 739
    :sswitch_2d
    const-string p0, "storefronts"

    .line 740
    .line 741
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 742
    .line 743
    .line 744
    move-result p0

    .line 745
    if-eqz p0, :cond_0

    .line 746
    .line 747
    sget-object p0, Lcom/apple/android/music/mediaapi/models/StoreFront;->Companion:Lcom/apple/android/music/mediaapi/models/StoreFront$Companion;

    .line 748
    .line 749
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/StoreFront$Companion;->serializer()Lbk/c;

    .line 750
    .line 751
    .line 752
    move-result-object p0

    .line 753
    goto/16 :goto_0

    .line 754
    .line 755
    :sswitch_2e
    const-string p0, "apple-curators"

    .line 756
    .line 757
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 758
    .line 759
    .line 760
    move-result p0

    .line 761
    if-eqz p0, :cond_0

    .line 762
    .line 763
    sget-object p0, Lcom/apple/android/music/mediaapi/models/AppleCurator;->Companion:Lcom/apple/android/music/mediaapi/models/AppleCurator$Companion;

    .line 764
    .line 765
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/AppleCurator$Companion;->serializer()Lbk/c;

    .line 766
    .line 767
    .line 768
    move-result-object p0

    .line 769
    goto/16 :goto_0

    .line 770
    .line 771
    :sswitch_2f
    const-string p0, "composers"

    .line 772
    .line 773
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 774
    .line 775
    .line 776
    move-result p0

    .line 777
    if-eqz p0, :cond_0

    .line 778
    .line 779
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Composer;->Companion:Lcom/apple/android/music/mediaapi/models/Composer$Companion;

    .line 780
    .line 781
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Composer$Companion;->serializer()Lbk/c;

    .line 782
    .line 783
    .line 784
    move-result-object p0

    .line 785
    goto/16 :goto_0

    .line 786
    .line 787
    :sswitch_30
    const-string p0, "albums"

    .line 788
    .line 789
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 790
    .line 791
    .line 792
    move-result p0

    .line 793
    if-eqz p0, :cond_0

    .line 794
    .line 795
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Album;->Companion:Lcom/apple/android/music/mediaapi/models/Album$Companion;

    .line 796
    .line 797
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Album$Companion;->serializer()Lbk/c;

    .line 798
    .line 799
    .line 800
    move-result-object p0

    .line 801
    goto :goto_0

    .line 802
    :sswitch_31
    const-string p0, "station-period-summaries"

    .line 803
    .line 804
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 805
    .line 806
    .line 807
    move-result p0

    .line 808
    if-eqz p0, :cond_0

    .line 809
    .line 810
    sget-object p0, Lcom/apple/android/music/mediaapi/models/StationPeriodSummaries;->Companion:Lcom/apple/android/music/mediaapi/models/StationPeriodSummaries$Companion;

    .line 811
    .line 812
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/StationPeriodSummaries$Companion;->serializer()Lbk/c;

    .line 813
    .line 814
    .line 815
    move-result-object p0

    .line 816
    goto :goto_0

    .line 817
    :sswitch_32
    const-string p0, "music-summaries"

    .line 818
    .line 819
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 820
    .line 821
    .line 822
    move-result p0

    .line 823
    if-eqz p0, :cond_0

    .line 824
    .line 825
    sget-object p0, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->Companion:Lcom/apple/android/music/mediaapi/models/MusicSummaries$Companion;

    .line 826
    .line 827
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MusicSummaries$Companion;->serializer()Lbk/c;

    .line 828
    .line 829
    .line 830
    move-result-object p0

    .line 831
    goto :goto_0

    .line 832
    :sswitch_33
    const-string p0, "groupings"

    .line 833
    .line 834
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 835
    .line 836
    .line 837
    move-result p0

    .line 838
    if-eqz p0, :cond_0

    .line 839
    .line 840
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Grouping;->Companion:Lcom/apple/android/music/mediaapi/models/Grouping$Companion;

    .line 841
    .line 842
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Grouping$Companion;->serializer()Lbk/c;

    .line 843
    .line 844
    .line 845
    move-result-object p0

    .line 846
    goto :goto_0

    .line 847
    :sswitch_34
    const-string p0, "library-artists"

    .line 848
    .line 849
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 850
    .line 851
    .line 852
    move-result p0

    .line 853
    if-eqz p0, :cond_0

    .line 854
    .line 855
    sget-object p0, Lcom/apple/android/music/mediaapi/models/LibraryArtist;->Companion:Lcom/apple/android/music/mediaapi/models/LibraryArtist$Companion;

    .line 856
    .line 857
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/LibraryArtist$Companion;->serializer()Lbk/c;

    .line 858
    .line 859
    .line 860
    move-result-object p0

    .line 861
    goto :goto_0

    .line 862
    :sswitch_35
    const-string p0, "playlists"

    .line 863
    .line 864
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 865
    .line 866
    .line 867
    move-result p0

    .line 868
    if-eqz p0, :cond_0

    .line 869
    .line 870
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Playlist;->Companion:Lcom/apple/android/music/mediaapi/models/Playlist$Companion;

    .line 871
    .line 872
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Playlist$Companion;->serializer()Lbk/c;

    .line 873
    .line 874
    .line 875
    move-result-object p0

    .line 876
    goto :goto_0

    .line 877
    :sswitch_36
    const-string p0, "playlist-collaborations"

    .line 878
    .line 879
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 880
    .line 881
    .line 882
    move-result p0

    .line 883
    if-eqz p0, :cond_0

    .line 884
    .line 885
    sget-object p0, Lcom/apple/android/music/mediaapi/models/PlaylistCollaborations;->Companion:Lcom/apple/android/music/mediaapi/models/PlaylistCollaborations$Companion;

    .line 886
    .line 887
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/PlaylistCollaborations$Companion;->serializer()Lbk/c;

    .line 888
    .line 889
    .line 890
    move-result-object p0

    .line 891
    goto :goto_0

    .line 892
    :sswitch_37
    const-string p0, "syllable-lyrics"

    .line 893
    .line 894
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 895
    .line 896
    .line 897
    move-result p0

    .line 898
    if-eqz p0, :cond_0

    .line 899
    .line 900
    sget-object p0, Lcom/apple/android/music/mediaapi/models/SyllableLyrics;->Companion:Lcom/apple/android/music/mediaapi/models/SyllableLyrics$Companion;

    .line 901
    .line 902
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/SyllableLyrics$Companion;->serializer()Lbk/c;

    .line 903
    .line 904
    .line 905
    move-result-object p0

    .line 906
    :goto_0
    return-object p0

    .line 907
    :cond_0
    :goto_1
    new-instance p0, Lbk/i;

    .line 908
    .line 909
    const-string v0, "Unknown type: "

    .line 910
    .line 911
    invoke-static {v0, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 912
    .line 913
    .line 914
    move-result-object p1

    .line 915
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 916
    .line 917
    .line 918
    throw p0

    .line 919
    :pswitch_0
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 920
    .line 921
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext$makeWebContainerPageContentsHandlerFactory$1;->a(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;

    .line 922
    .line 923
    .line 924
    move-result-object p0

    .line 925
    return-object p0

    .line 926
    :pswitch_1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 927
    .line 928
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->j(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;

    .line 929
    .line 930
    .line 931
    move-result-object p0

    .line 932
    return-object p0

    .line 933
    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    .line 934
    .line 935
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 936
    .line 937
    .line 938
    move-result p0

    .line 939
    sget p1, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 940
    .line 941
    invoke-static {}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 942
    .line 943
    .line 944
    move-result-object p1

    .line 945
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setExperimentalAdaptiveTrackSelectorEnabled(Z)V

    .line 946
    .line 947
    .line 948
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 949
    .line 950
    return-object p0

    .line 951
    :pswitch_3
    check-cast p1, LV/x;

    .line 952
    .line 953
    const-string p0, "$this$item"

    .line 954
    .line 955
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 956
    .line 957
    .line 958
    const/16 p0, 0xc

    .line 959
    .line 960
    invoke-static {p0}, LGj/a;->b(I)J

    .line 961
    .line 962
    .line 963
    move-result-wide p0

    .line 964
    new-instance v0, LV/c;

    .line 965
    .line 966
    invoke-direct {v0, p0, p1}, LV/c;-><init>(J)V

    .line 967
    .line 968
    .line 969
    return-object v0

    .line 970
    :pswitch_4
    check-cast p1, Ljava/lang/Throwable;

    .line 971
    .line 972
    sget p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->T:I

    .line 973
    .line 974
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 975
    .line 976
    .line 977
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 978
    .line 979
    return-object p0

    .line 980
    :pswitch_5
    check-cast p1, Lo5/c;

    .line 981
    .line 982
    const-string p0, "it"

    .line 983
    .line 984
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 985
    .line 986
    .line 987
    invoke-interface {p1}, Lo5/c;->H0()Z

    .line 988
    .line 989
    .line 990
    move-result p0

    .line 991
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 992
    .line 993
    .line 994
    move-result-object p0

    .line 995
    return-object p0

    .line 996
    :pswitch_6
    check-cast p1, Lm1/y0$a;

    .line 997
    .line 998
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 999
    .line 1000
    return-object p0

    .line 1001
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    :sswitch_data_0
    .sparse-switch
        -0x7f45925f -> :sswitch_37
        -0x7c73a3d7 -> :sswitch_36
        -0x6f36471f -> :sswitch_35
        -0x5990d906 -> :sswitch_34
        -0x585afc30 -> :sswitch_33
        -0x56e8b2e4 -> :sswitch_32
        -0x55a7eacf -> :sswitch_31
        -0x5459b01c -> :sswitch_30
        -0x536e9cad -> :sswitch_2f
        -0x510ba350 -> :sswitch_2e
        -0x4cac0c75 -> :sswitch_2d
        -0x4b134082 -> :sswitch_2c
        -0x4a79d8b0 -> :sswitch_2b
        -0x45774096 -> :sswitch_2a
        -0x40d6180c -> :sswitch_29
        -0x3f45be5b -> :sswitch_28
        -0x3d32eea7 -> :sswitch_27
        -0x3888c1f5 -> :sswitch_26
        -0x30e11c1c -> :sswitch_25
        -0x2ba6f5f4 -> :sswitch_24
        -0x22f42ede -> :sswitch_23
        -0x22c02573 -> :sswitch_22
        -0x224aa49b -> :sswitch_21
        -0x1e60b048 -> :sswitch_20
        -0x437573d -> :sswitch_1f
        -0xceddb6 -> :sswitch_1e
        0x501dd36 -> :sswitch_1d
        0x67a9af8 -> :sswitch_1c
        0x688adfe -> :sswitch_1b
        0x6c11b82 -> :sswitch_1a
        0x9fe47d2 -> :sswitch_19
        0xdaac8bd -> :sswitch_18
        0x120a3f70 -> :sswitch_17
        0x14b76bd3 -> :sswitch_16
        0x1918dfeb -> :sswitch_15
        0x1dfe7ee6 -> :sswitch_14
        0x2163379d -> :sswitch_13
        0x22b4f23d -> :sswitch_12
        0x23972453 -> :sswitch_11
        0x269aac3a -> :sswitch_10
        0x2817b400 -> :sswitch_f
        0x2a635556 -> :sswitch_e
        0x2ba98d25 -> :sswitch_d
        0x35cc524f -> :sswitch_c
        0x39998f38 -> :sswitch_b
        0x463a65b0 -> :sswitch_a
        0x475ed4c2 -> :sswitch_9
        0x4a7f20a7 -> :sswitch_8
        0x4b85215f -> :sswitch_7
        0x4e9425bf -> :sswitch_6
        0x53bd2e6c -> :sswitch_5
        0x54e72a54 -> :sswitch_4
        0x647010fb -> :sswitch_3
        0x68ed0af3 -> :sswitch_2
        0x7a1b3bed -> :sswitch_1
        0x7d4d41c7 -> :sswitch_0
    .end sparse-switch
.end method
