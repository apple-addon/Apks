.class public final synthetic LX/c;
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
    iput p1, p0, LX/c;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget p0, p0, LX/c;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string p0, "null cannot be cast to non-null type kotlin.Float"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/lang/Float;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-static {p0}, LK1/f$a;->a(F)V

    .line 18
    .line 19
    .line 20
    new-instance p1, LK1/f$a;

    .line 21
    .line 22
    invoke-direct {p1, p0}, LK1/f$a;-><init>(F)V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :pswitch_0
    check-cast p1, Lgk/g;

    .line 27
    .line 28
    const-string p0, "$this$Json"

    .line 29
    .line 30
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x1

    .line 34
    iput-boolean p0, p1, Lgk/g;->c:Z

    .line 35
    .line 36
    iput-boolean p0, p1, Lgk/g;->d:Z

    .line 37
    .line 38
    iput-boolean p0, p1, Lgk/g;->g:Z

    .line 39
    .line 40
    const-string p0, "_type"

    .line 41
    .line 42
    iput-object p0, p1, Lgk/g;->h:Ljava/lang/String;

    .line 43
    .line 44
    new-instance p0, Lik/e;

    .line 45
    .line 46
    invoke-direct {p0}, Lik/e;-><init>()V

    .line 47
    .line 48
    .line 49
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 50
    .line 51
    const-class v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    new-instance v2, Lik/b;

    .line 58
    .line 59
    invoke-direct {v2, v1}, Lik/b;-><init>(Lvi/d;)V

    .line 60
    .line 61
    .line 62
    const-class v1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    sget-object v3, Lcom/apple/android/music/mediaapi/models/RadioStation;->Companion:Lcom/apple/android/music/mediaapi/models/RadioStation$Companion;

    .line 69
    .line 70
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/RadioStation$Companion;->serializer()Lbk/c;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 75
    .line 76
    .line 77
    const-class v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Song;->Companion:Lcom/apple/android/music/mediaapi/models/Song$Companion;

    .line 84
    .line 85
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Song$Companion;->serializer()Lbk/c;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 90
    .line 91
    .line 92
    const-class v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Album;->Companion:Lcom/apple/android/music/mediaapi/models/Album$Companion;

    .line 99
    .line 100
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Album$Companion;->serializer()Lbk/c;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 105
    .line 106
    .line 107
    const-class v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 108
    .line 109
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Playlist;->Companion:Lcom/apple/android/music/mediaapi/models/Playlist$Companion;

    .line 114
    .line 115
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Playlist$Companion;->serializer()Lbk/c;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 120
    .line 121
    .line 122
    const-class v1, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 123
    .line 124
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    sget-object v3, Lcom/apple/android/music/mediaapi/models/SocialProfile;->Companion:Lcom/apple/android/music/mediaapi/models/SocialProfile$Companion;

    .line 129
    .line 130
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/SocialProfile$Companion;->serializer()Lbk/c;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 135
    .line 136
    .line 137
    const-class v1, Lcom/apple/android/music/mediaapi/models/MarketingItems;

    .line 138
    .line 139
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    sget-object v3, Lcom/apple/android/music/mediaapi/models/MarketingItems;->Companion:Lcom/apple/android/music/mediaapi/models/MarketingItems$Companion;

    .line 144
    .line 145
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MarketingItems$Companion;->serializer()Lbk/c;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 150
    .line 151
    .line 152
    const-class v1, Lcom/apple/android/music/mediaapi/models/SyllableLyrics;

    .line 153
    .line 154
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    sget-object v3, Lcom/apple/android/music/mediaapi/models/SyllableLyrics;->Companion:Lcom/apple/android/music/mediaapi/models/SyllableLyrics$Companion;

    .line 159
    .line 160
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/SyllableLyrics$Companion;->serializer()Lbk/c;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 165
    .line 166
    .line 167
    const-class v1, Lcom/apple/android/music/mediaapi/models/PlaylistCollaborations;

    .line 168
    .line 169
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    sget-object v3, Lcom/apple/android/music/mediaapi/models/PlaylistCollaborations;->Companion:Lcom/apple/android/music/mediaapi/models/PlaylistCollaborations$Companion;

    .line 174
    .line 175
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/PlaylistCollaborations$Companion;->serializer()Lbk/c;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 180
    .line 181
    .line 182
    const-class v1, Lcom/apple/android/music/mediaapi/models/Grouping;

    .line 183
    .line 184
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Grouping;->Companion:Lcom/apple/android/music/mediaapi/models/Grouping$Companion;

    .line 189
    .line 190
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Grouping$Companion;->serializer()Lbk/c;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 195
    .line 196
    .line 197
    const-class v1, Lcom/apple/android/music/mediaapi/models/Room;

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Room;->Companion:Lcom/apple/android/music/mediaapi/models/Room$Companion;

    .line 204
    .line 205
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Room$Companion;->serializer()Lbk/c;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 210
    .line 211
    .line 212
    const-class v1, Lcom/apple/android/music/mediaapi/models/AppleCurator;

    .line 213
    .line 214
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    sget-object v3, Lcom/apple/android/music/mediaapi/models/AppleCurator;->Companion:Lcom/apple/android/music/mediaapi/models/AppleCurator$Companion;

    .line 219
    .line 220
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/AppleCurator$Companion;->serializer()Lbk/c;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 225
    .line 226
    .line 227
    const-class v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 228
    .line 229
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Recommendation;->Companion:Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;

    .line 234
    .line 235
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;->serializer()Lbk/c;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 240
    .line 241
    .line 242
    const-class v1, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 243
    .line 244
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    sget-object v3, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;->Companion:Lcom/apple/android/music/mediaapi/models/LibraryAlbum$Companion;

    .line 249
    .line 250
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/LibraryAlbum$Companion;->serializer()Lbk/c;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 255
    .line 256
    .line 257
    const-class v1, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 258
    .line 259
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    sget-object v3, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;->Companion:Lcom/apple/android/music/mediaapi/models/LibraryPlaylist$Companion;

    .line 264
    .line 265
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist$Companion;->serializer()Lbk/c;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 270
    .line 271
    .line 272
    const-class v1, Lcom/apple/android/music/mediaapi/models/LibrarySong;

    .line 273
    .line 274
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    sget-object v3, Lcom/apple/android/music/mediaapi/models/LibrarySong;->Companion:Lcom/apple/android/music/mediaapi/models/LibrarySong$Companion;

    .line 279
    .line 280
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/LibrarySong$Companion;->serializer()Lbk/c;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 285
    .line 286
    .line 287
    const-class v1, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 288
    .line 289
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    sget-object v3, Lcom/apple/android/music/mediaapi/models/MusicVideo;->Companion:Lcom/apple/android/music/mediaapi/models/MusicVideo$Companion;

    .line 294
    .line 295
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MusicVideo$Companion;->serializer()Lbk/c;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 300
    .line 301
    .line 302
    const-class v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 303
    .line 304
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Artist;->Companion:Lcom/apple/android/music/mediaapi/models/Artist$Companion;

    .line 309
    .line 310
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Artist$Companion;->serializer()Lbk/c;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 315
    .line 316
    .line 317
    const-class v1, Lcom/apple/android/music/mediaapi/models/Genre;

    .line 318
    .line 319
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Genre;->Companion:Lcom/apple/android/music/mediaapi/models/Genre$Companion;

    .line 324
    .line 325
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Genre$Companion;->serializer()Lbk/c;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 330
    .line 331
    .line 332
    const-class v1, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 333
    .line 334
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    sget-object v3, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->Companion:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Companion;

    .line 339
    .line 340
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Companion;->serializer()Lbk/c;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 345
    .line 346
    .line 347
    const-class v1, Lcom/apple/android/music/mediaapi/models/Composer;

    .line 348
    .line 349
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Composer;->Companion:Lcom/apple/android/music/mediaapi/models/Composer$Companion;

    .line 354
    .line 355
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Composer$Companion;->serializer()Lbk/c;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 360
    .line 361
    .line 362
    const-class v1, Lcom/apple/android/music/mediaapi/models/TvEpisode;

    .line 363
    .line 364
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    sget-object v3, Lcom/apple/android/music/mediaapi/models/TvEpisode;->Companion:Lcom/apple/android/music/mediaapi/models/TvEpisode$Companion;

    .line 369
    .line 370
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/TvEpisode$Companion;->serializer()Lbk/c;

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 375
    .line 376
    .line 377
    const-class v1, Lcom/apple/android/music/mediaapi/models/TvSeason;

    .line 378
    .line 379
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    sget-object v3, Lcom/apple/android/music/mediaapi/models/TvSeason;->Companion:Lcom/apple/android/music/mediaapi/models/TvSeason$Companion;

    .line 384
    .line 385
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/TvSeason$Companion;->serializer()Lbk/c;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 390
    .line 391
    .line 392
    const-class v1, Lcom/apple/android/music/mediaapi/models/Activity;

    .line 393
    .line 394
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 395
    .line 396
    .line 397
    move-result-object v1

    .line 398
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Activity;->Companion:Lcom/apple/android/music/mediaapi/models/Activity$Companion;

    .line 399
    .line 400
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Activity$Companion;->serializer()Lbk/c;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 405
    .line 406
    .line 407
    const-class v1, Lcom/apple/android/music/mediaapi/models/Lyrics;

    .line 408
    .line 409
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Lyrics;->Companion:Lcom/apple/android/music/mediaapi/models/Lyrics$Companion;

    .line 414
    .line 415
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Lyrics$Companion;->serializer()Lbk/c;

    .line 416
    .line 417
    .line 418
    move-result-object v3

    .line 419
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 420
    .line 421
    .line 422
    const-class v1, Lcom/apple/android/music/mediaapi/models/LibraryArtist;

    .line 423
    .line 424
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 425
    .line 426
    .line 427
    move-result-object v1

    .line 428
    sget-object v3, Lcom/apple/android/music/mediaapi/models/LibraryArtist;->Companion:Lcom/apple/android/music/mediaapi/models/LibraryArtist$Companion;

    .line 429
    .line 430
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/LibraryArtist$Companion;->serializer()Lbk/c;

    .line 431
    .line 432
    .line 433
    move-result-object v3

    .line 434
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 435
    .line 436
    .line 437
    const-class v1, Lcom/apple/android/music/mediaapi/models/CreditArtist;

    .line 438
    .line 439
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    sget-object v3, Lcom/apple/android/music/mediaapi/models/CreditArtist;->Companion:Lcom/apple/android/music/mediaapi/models/CreditArtist$Companion;

    .line 444
    .line 445
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/CreditArtist$Companion;->serializer()Lbk/c;

    .line 446
    .line 447
    .line 448
    move-result-object v3

    .line 449
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 450
    .line 451
    .line 452
    const-class v1, Lcom/apple/android/music/mediaapi/models/UploadedAudio;

    .line 453
    .line 454
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 455
    .line 456
    .line 457
    move-result-object v1

    .line 458
    sget-object v3, Lcom/apple/android/music/mediaapi/models/UploadedAudio;->Companion:Lcom/apple/android/music/mediaapi/models/UploadedAudio$Companion;

    .line 459
    .line 460
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/UploadedAudio$Companion;->serializer()Lbk/c;

    .line 461
    .line 462
    .line 463
    move-result-object v3

    .line 464
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 465
    .line 466
    .line 467
    const-class v1, Lcom/apple/android/music/mediaapi/models/RecordLabel;

    .line 468
    .line 469
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 470
    .line 471
    .line 472
    move-result-object v1

    .line 473
    sget-object v3, Lcom/apple/android/music/mediaapi/models/RecordLabel;->Companion:Lcom/apple/android/music/mediaapi/models/RecordLabel$Companion;

    .line 474
    .line 475
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/RecordLabel$Companion;->serializer()Lbk/c;

    .line 476
    .line 477
    .line 478
    move-result-object v3

    .line 479
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 480
    .line 481
    .line 482
    const-class v1, Lcom/apple/android/music/mediaapi/models/EditorialItem;

    .line 483
    .line 484
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    sget-object v3, Lcom/apple/android/music/mediaapi/models/EditorialItem;->Companion:Lcom/apple/android/music/mediaapi/models/EditorialItem$Companion;

    .line 489
    .line 490
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/EditorialItem$Companion;->serializer()Lbk/c;

    .line 491
    .line 492
    .line 493
    move-result-object v3

    .line 494
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 495
    .line 496
    .line 497
    const-class v1, Lcom/apple/android/music/mediaapi/models/Work;

    .line 498
    .line 499
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 500
    .line 501
    .line 502
    move-result-object v1

    .line 503
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Work;->Companion:Lcom/apple/android/music/mediaapi/models/Work$Companion;

    .line 504
    .line 505
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Work$Companion;->serializer()Lbk/c;

    .line 506
    .line 507
    .line 508
    move-result-object v3

    .line 509
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 510
    .line 511
    .line 512
    const-class v1, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 513
    .line 514
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 515
    .line 516
    .line 517
    move-result-object v1

    .line 518
    sget-object v3, Lcom/apple/android/music/mediaapi/models/EditorialElement;->Companion:Lcom/apple/android/music/mediaapi/models/EditorialElement$Companion;

    .line 519
    .line 520
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/EditorialElement$Companion;->serializer()Lbk/c;

    .line 521
    .line 522
    .line 523
    move-result-object v3

    .line 524
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 525
    .line 526
    .line 527
    const-class v1, Lcom/apple/android/music/mediaapi/models/RoleCategory;

    .line 528
    .line 529
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 530
    .line 531
    .line 532
    move-result-object v1

    .line 533
    sget-object v3, Lcom/apple/android/music/mediaapi/models/RoleCategory;->Companion:Lcom/apple/android/music/mediaapi/models/RoleCategory$Companion;

    .line 534
    .line 535
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/RoleCategory$Companion;->serializer()Lbk/c;

    .line 536
    .line 537
    .line 538
    move-result-object v3

    .line 539
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 540
    .line 541
    .line 542
    const-class v1, Lcom/apple/android/music/mediaapi/models/TVShow;

    .line 543
    .line 544
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 545
    .line 546
    .line 547
    move-result-object v1

    .line 548
    sget-object v3, Lcom/apple/android/music/mediaapi/models/TVShow;->Companion:Lcom/apple/android/music/mediaapi/models/TVShow$Companion;

    .line 549
    .line 550
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/TVShow$Companion;->serializer()Lbk/c;

    .line 551
    .line 552
    .line 553
    move-result-object v3

    .line 554
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 555
    .line 556
    .line 557
    const-class v1, Lcom/apple/android/music/mediaapi/models/Movie;

    .line 558
    .line 559
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 560
    .line 561
    .line 562
    move-result-object v1

    .line 563
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Movie;->Companion:Lcom/apple/android/music/mediaapi/models/Movie$Companion;

    .line 564
    .line 565
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Movie$Companion;->serializer()Lbk/c;

    .line 566
    .line 567
    .line 568
    move-result-object v3

    .line 569
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 570
    .line 571
    .line 572
    const-class v1, Lcom/apple/android/music/mediaapi/models/StoreFront;

    .line 573
    .line 574
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 575
    .line 576
    .line 577
    move-result-object v1

    .line 578
    sget-object v3, Lcom/apple/android/music/mediaapi/models/StoreFront;->Companion:Lcom/apple/android/music/mediaapi/models/StoreFront$Companion;

    .line 579
    .line 580
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/StoreFront$Companion;->serializer()Lbk/c;

    .line 581
    .line 582
    .line 583
    move-result-object v3

    .line 584
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 585
    .line 586
    .line 587
    const-class v1, Lcom/apple/android/music/mediaapi/models/Multiroom;

    .line 588
    .line 589
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 590
    .line 591
    .line 592
    move-result-object v1

    .line 593
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Multiroom;->Companion:Lcom/apple/android/music/mediaapi/models/Multiroom$Companion;

    .line 594
    .line 595
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Multiroom$Companion;->serializer()Lbk/c;

    .line 596
    .line 597
    .line 598
    move-result-object v3

    .line 599
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 600
    .line 601
    .line 602
    const-class v1, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 603
    .line 604
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 605
    .line 606
    .line 607
    move-result-object v1

    .line 608
    sget-object v3, Lcom/apple/android/music/mediaapi/models/StationEvent;->Companion:Lcom/apple/android/music/mediaapi/models/StationEvent$Companion;

    .line 609
    .line 610
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/StationEvent$Companion;->serializer()Lbk/c;

    .line 611
    .line 612
    .line 613
    move-result-object v3

    .line 614
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 615
    .line 616
    .line 617
    const-class v1, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;

    .line 618
    .line 619
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 620
    .line 621
    .line 622
    move-result-object v1

    .line 623
    sget-object v3, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;->Companion:Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;

    .line 624
    .line 625
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;->serializer()Lbk/c;

    .line 626
    .line 627
    .line 628
    move-result-object v3

    .line 629
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 630
    .line 631
    .line 632
    const-class v1, Lcom/apple/android/music/mediaapi/models/UploadedVideo;

    .line 633
    .line 634
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 635
    .line 636
    .line 637
    move-result-object v1

    .line 638
    sget-object v3, Lcom/apple/android/music/mediaapi/models/UploadedVideo;->Companion:Lcom/apple/android/music/mediaapi/models/UploadedVideo$Companion;

    .line 639
    .line 640
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/UploadedVideo$Companion;->serializer()Lbk/c;

    .line 641
    .line 642
    .line 643
    move-result-object v3

    .line 644
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 645
    .line 646
    .line 647
    const-class v1, Lcom/apple/android/music/mediaapi/models/Curator;

    .line 648
    .line 649
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 650
    .line 651
    .line 652
    move-result-object v1

    .line 653
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Curator;->Companion:Lcom/apple/android/music/mediaapi/models/Curator$Companion;

    .line 654
    .line 655
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Curator$Companion;->serializer()Lbk/c;

    .line 656
    .line 657
    .line 658
    move-result-object v3

    .line 659
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 660
    .line 661
    .line 662
    const-class v1, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 663
    .line 664
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 665
    .line 666
    .line 667
    move-result-object v1

    .line 668
    sget-object v3, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->Companion:Lcom/apple/android/music/mediaapi/models/MusicSummaries$Companion;

    .line 669
    .line 670
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MusicSummaries$Companion;->serializer()Lbk/c;

    .line 671
    .line 672
    .line 673
    move-result-object v3

    .line 674
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 675
    .line 676
    .line 677
    const-class v1, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 678
    .line 679
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 680
    .line 681
    .line 682
    move-result-object v1

    .line 683
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Concert;->Companion:Lcom/apple/android/music/mediaapi/models/Concert$Companion;

    .line 684
    .line 685
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Concert$Companion;->serializer()Lbk/c;

    .line 686
    .line 687
    .line 688
    move-result-object v3

    .line 689
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 690
    .line 691
    .line 692
    const-class v1, Lcom/apple/android/music/mediaapi/models/Venue;

    .line 693
    .line 694
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 695
    .line 696
    .line 697
    move-result-object v1

    .line 698
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Venue;->Companion:Lcom/apple/android/music/mediaapi/models/Venue$Companion;

    .line 699
    .line 700
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Venue$Companion;->serializer()Lbk/c;

    .line 701
    .line 702
    .line 703
    move-result-object v3

    .line 704
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 705
    .line 706
    .line 707
    const-class v1, Lcom/apple/android/music/mediaapi/models/CanvasShelvesHeader;

    .line 708
    .line 709
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 710
    .line 711
    .line 712
    move-result-object v1

    .line 713
    sget-object v3, Lcom/apple/android/music/mediaapi/models/CanvasShelvesHeader;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesHeader$Companion;

    .line 714
    .line 715
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesHeader$Companion;->serializer()Lbk/c;

    .line 716
    .line 717
    .line 718
    move-result-object v3

    .line 719
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 720
    .line 721
    .line 722
    const-class v1, Lcom/apple/android/music/mediaapi/models/CanvasShelvesGroup;

    .line 723
    .line 724
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 725
    .line 726
    .line 727
    move-result-object v1

    .line 728
    sget-object v3, Lcom/apple/android/music/mediaapi/models/CanvasShelvesGroup;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesGroup$Companion;

    .line 729
    .line 730
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesGroup$Companion;->serializer()Lbk/c;

    .line 731
    .line 732
    .line 733
    move-result-object v3

    .line 734
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 735
    .line 736
    .line 737
    const-class v1, Lcom/apple/android/music/mediaapi/models/CanvasShelvesCollection;

    .line 738
    .line 739
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 740
    .line 741
    .line 742
    move-result-object v1

    .line 743
    sget-object v3, Lcom/apple/android/music/mediaapi/models/CanvasShelvesCollection;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesCollection$Companion;

    .line 744
    .line 745
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesCollection$Companion;->serializer()Lbk/c;

    .line 746
    .line 747
    .line 748
    move-result-object v3

    .line 749
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 750
    .line 751
    .line 752
    const-class v1, Lcom/apple/android/music/mediaapi/models/CanvasShelvesText;

    .line 753
    .line 754
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 755
    .line 756
    .line 757
    move-result-object v1

    .line 758
    sget-object v3, Lcom/apple/android/music/mediaapi/models/CanvasShelvesText;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesText$Companion;

    .line 759
    .line 760
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesText$Companion;->serializer()Lbk/c;

    .line 761
    .line 762
    .line 763
    move-result-object v3

    .line 764
    invoke-virtual {v2, v1, v3}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 765
    .line 766
    .line 767
    const-class v1, Lcom/apple/android/music/mediaapi/models/CanvasShelvesClientMarker;

    .line 768
    .line 769
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    sget-object v1, Lcom/apple/android/music/mediaapi/models/CanvasShelvesClientMarker;->Companion:Lcom/apple/android/music/mediaapi/models/CanvasShelvesClientMarker$Companion;

    .line 774
    .line 775
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/CanvasShelvesClientMarker$Companion;->serializer()Lbk/c;

    .line 776
    .line 777
    .line 778
    move-result-object v1

    .line 779
    invoke-virtual {v2, v0, v1}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 780
    .line 781
    .line 782
    invoke-virtual {v2, p0}, Lik/b;->a(Lik/e;)V

    .line 783
    .line 784
    .line 785
    invoke-virtual {p0}, Lik/e;->a()Lik/c;

    .line 786
    .line 787
    .line 788
    move-result-object p0

    .line 789
    iput-object p0, p1, Lgk/g;->k:Lik/c;

    .line 790
    .line 791
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 792
    .line 793
    return-object p0

    .line 794
    :pswitch_1
    check-cast p1, Lw1/L;

    .line 795
    .line 796
    invoke-static {p1}, Lw1/H;->r(Lw1/L;)V

    .line 797
    .line 798
    .line 799
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 800
    .line 801
    return-object p0

    .line 802
    :pswitch_2
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 803
    .line 804
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;->a(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 805
    .line 806
    .line 807
    move-result-object p0

    .line 808
    return-object p0

    .line 809
    :pswitch_3
    check-cast p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;

    .line 810
    .line 811
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->c(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;

    .line 812
    .line 813
    .line 814
    move-result-object p0

    .line 815
    return-object p0

    .line 816
    :pswitch_4
    check-cast p1, Lgk/g;

    .line 817
    .line 818
    invoke-static {p1}, Lcom/apple/android/music/model/CoverArtworkRecipe;->a(Lgk/g;)Lkotlin/Unit;

    .line 819
    .line 820
    .line 821
    move-result-object p0

    .line 822
    return-object p0

    .line 823
    :pswitch_5
    check-cast p1, LV/x;

    .line 824
    .line 825
    const-string p0, "$this$item"

    .line 826
    .line 827
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 828
    .line 829
    .line 830
    invoke-interface {p1}, LV/x;->a()I

    .line 831
    .line 832
    .line 833
    move-result p0

    .line 834
    invoke-static {p0}, LGj/a;->b(I)J

    .line 835
    .line 836
    .line 837
    move-result-wide p0

    .line 838
    new-instance v0, LV/c;

    .line 839
    .line 840
    invoke-direct {v0, p0, p1}, LV/c;-><init>(J)V

    .line 841
    .line 842
    .line 843
    return-object v0

    .line 844
    :pswitch_6
    check-cast p1, Ljava/util/List;

    .line 845
    .line 846
    new-instance p0, LX/d;

    .line 847
    .line 848
    const/4 v0, 0x0

    .line 849
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 850
    .line 851
    .line 852
    move-result-object v0

    .line 853
    const-string v1, "null cannot be cast to non-null type kotlin.Int"

    .line 854
    .line 855
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 856
    .line 857
    .line 858
    check-cast v0, Ljava/lang/Integer;

    .line 859
    .line 860
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 861
    .line 862
    .line 863
    move-result v0

    .line 864
    const/4 v1, 0x1

    .line 865
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 866
    .line 867
    .line 868
    move-result-object v1

    .line 869
    const-string v2, "null cannot be cast to non-null type kotlin.Float"

    .line 870
    .line 871
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 872
    .line 873
    .line 874
    check-cast v1, Ljava/lang/Float;

    .line 875
    .line 876
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 877
    .line 878
    .line 879
    move-result v1

    .line 880
    new-instance v2, LF7/b;

    .line 881
    .line 882
    const/4 v3, 0x1

    .line 883
    invoke-direct {v2, p1, v3}, LF7/b;-><init>(Ljava/lang/Object;I)V

    .line 884
    .line 885
    .line 886
    invoke-direct {p0, v0, v1, v2}, LX/d;-><init>(IFLoi/a;)V

    .line 887
    .line 888
    .line 889
    return-object p0

    .line 890
    nop

    .line 891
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
.end method
