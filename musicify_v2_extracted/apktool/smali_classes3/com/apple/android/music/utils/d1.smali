.class public final Lcom/apple/android/music/utils/d1;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final b:[Ljava/util/regex/Pattern;


# instance fields
.field public final a:Landroid/content/UriMatcher;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "^/([a-zA-Z][a-zA-Z]/)?(account\\/settings|activity|grouping|album|artist|beats1|category|celebrity-playlists|charts|collaboration|collection|collections|composer|connect|apple-curator|curator|episode|essential|essentials|faq|foryou|genre|genre\\-stations|imix|imixes|learn-more|library\\-mix|mix|music\\-movie|music\\-video|music|mymusic|multi\\-room|new|playlist|post|preorder|promotion|radio|review|reviews|room|show|song|store|station|video|label|personal-mix|subscription\\/link|subscribe\\/family\\/WELCOME|personal-station|concerts\\/artist|concerts|create-playlist)(/|\\\\?|$)(?!.*[?&]app=itunes(&.*|$))"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "^/webobjects/mzstore.woa/wa/(storefront|viewtoptenslist|viewtopfifty|viewtop|viewgrouping|viewgenre|viewplaylistspage|viewplaylist|viewactivity|viewbrand|viewroom|viewpost|viewmultiroom|viewalbum|viewmix|storefronts|viewcontentsuserreviews|viewvideo|footersections|librarylink|libraryAdamIdlink|viewfeature|viewartist|viewcollaboration)(.*)"

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-static {v1, v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    filled-new-array {v0, v1}, [Ljava/util/regex/Pattern;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lcom/apple/android/music/utils/d1;->b:[Ljava/util/regex/Pattern;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/UriMatcher;

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    invoke-direct {v0, v1}, Landroid/content/UriMatcher;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/utils/d1;->a:Landroid/content/UriMatcher;

    .line 11
    .line 12
    const-string p0, "beats-music-migration"

    .line 13
    .line 14
    const/16 v1, 0xa

    .line 15
    .line 16
    const-string v2, "*"

    .line 17
    .line 18
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    const-string p0, "carrier"

    .line 22
    .line 23
    const/16 v1, 0xb

    .line 24
    .line 25
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    const-string p0, "/content/*/subscribe/carrier/double-billing"

    .line 29
    .line 30
    const/16 v1, 0x3c

    .line 31
    .line 32
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    const-string p0, "/foryou"

    .line 36
    .line 37
    const/16 v1, 0xf

    .line 38
    .line 39
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    const-string p0, "/for-you"

    .line 43
    .line 44
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    const-string p0, "/forYou"

    .line 48
    .line 49
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 50
    .line 51
    .line 52
    const-string p0, "/listen-now"

    .line 53
    .line 54
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 55
    .line 56
    .line 57
    const-string p0, "/home"

    .line 58
    .line 59
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 60
    .line 61
    .line 62
    const-string p0, "/search"

    .line 63
    .line 64
    const/16 v1, 0x3d

    .line 65
    .line 66
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    const-string p0, "/video"

    .line 70
    .line 71
    const/16 v1, 0x29

    .line 72
    .line 73
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 74
    .line 75
    .line 76
    const-string p0, "/replay"

    .line 77
    .line 78
    const/16 v3, 0x49

    .line 79
    .line 80
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 81
    .line 82
    .line 83
    const-string p0, "/playlists"

    .line 84
    .line 85
    const/16 v3, 0x28

    .line 86
    .line 87
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    const-string p0, "/charts"

    .line 91
    .line 92
    const/16 v4, 0x25

    .line 93
    .line 94
    invoke-virtual {v0, v2, p0, v4}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 95
    .line 96
    .line 97
    const-string p0, "/applemusicradio"

    .line 98
    .line 99
    const/16 v5, 0x13

    .line 100
    .line 101
    invoke-virtual {v0, v2, p0, v5}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 102
    .line 103
    .line 104
    const-string p0, "/newmusic"

    .line 105
    .line 106
    const/16 v6, 0x10

    .line 107
    .line 108
    invoke-virtual {v0, v2, p0, v6}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 109
    .line 110
    .line 111
    const-string p0, "/browse"

    .line 112
    .line 113
    const/16 v7, 0x26

    .line 114
    .line 115
    invoke-virtual {v0, v2, p0, v7}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 116
    .line 117
    .line 118
    const-string p0, "/browse-newMusic"

    .line 119
    .line 120
    invoke-virtual {v0, v2, p0, v6}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    const-string p0, "/browse-videos"

    .line 124
    .line 125
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 126
    .line 127
    .line 128
    const-string p0, "/browse-genres"

    .line 129
    .line 130
    const/16 v1, 0x27

    .line 131
    .line 132
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 133
    .line 134
    .line 135
    const-string p0, "/browse-curatedPlaylists"

    .line 136
    .line 137
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 138
    .line 139
    .line 140
    const-string p0, "/browse-topCharts"

    .line 141
    .line 142
    invoke-virtual {v0, v2, p0, v4}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 143
    .line 144
    .line 145
    const-string p0, "/new"

    .line 146
    .line 147
    invoke-virtual {v0, v2, p0, v7}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 148
    .line 149
    .line 150
    const-string p0, "/connect"

    .line 151
    .line 152
    const/16 v1, 0x11

    .line 153
    .line 154
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 155
    .line 156
    .line 157
    const-string p0, "/viewAlbum"

    .line 158
    .line 159
    const/16 v1, 0xc

    .line 160
    .line 161
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 162
    .line 163
    .line 164
    const-string p0, "/mymusic"

    .line 165
    .line 166
    const/16 v1, 0x12

    .line 167
    .line 168
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 169
    .line 170
    .line 171
    const-string p0, "/library"

    .line 172
    .line 173
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 174
    .line 175
    .line 176
    const-string p0, "/library/album/*"

    .line 177
    .line 178
    const/16 v1, 0x42

    .line 179
    .line 180
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 181
    .line 182
    .line 183
    const-string p0, "/library/albums/*"

    .line 184
    .line 185
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 186
    .line 187
    .line 188
    const-string p0, "/v1/me/library/album/*"

    .line 189
    .line 190
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 191
    .line 192
    .line 193
    const-string p0, "/v1/me/library/albums/*"

    .line 194
    .line 195
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 196
    .line 197
    .line 198
    const-string p0, "/library/artist/*"

    .line 199
    .line 200
    const/16 v1, 0xd

    .line 201
    .line 202
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 203
    .line 204
    .line 205
    const-string p0, "/library/playlist/*"

    .line 206
    .line 207
    const/16 v1, 0x3b

    .line 208
    .line 209
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 210
    .line 211
    .line 212
    const-string p0, "/v1/me/library/playlist/*"

    .line 213
    .line 214
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 215
    .line 216
    .line 217
    const-string p0, "/v1/me/library/playlists/*"

    .line 218
    .line 219
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 220
    .line 221
    .line 222
    const-string p0, "/radio"

    .line 223
    .line 224
    invoke-virtual {v0, v2, p0, v5}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 225
    .line 226
    .line 227
    const-string p0, "/radio-beats1"

    .line 228
    .line 229
    const/16 v1, 0x14

    .line 230
    .line 231
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 232
    .line 233
    .line 234
    const-string p0, "/radio-allStations"

    .line 235
    .line 236
    const/16 v3, 0x2a

    .line 237
    .line 238
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 239
    .line 240
    .line 241
    const-string p0, "/beats1"

    .line 242
    .line 243
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 244
    .line 245
    .line 246
    const-string p0, "/subscribe"

    .line 247
    .line 248
    const/16 v1, 0x15

    .line 249
    .line 250
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 251
    .line 252
    .line 253
    const-string p0, "/commerce/subscription/*"

    .line 254
    .line 255
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 256
    .line 257
    .line 258
    const-string p0, "/individual"

    .line 259
    .line 260
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 261
    .line 262
    .line 263
    const-string p0, "/family"

    .line 264
    .line 265
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 266
    .line 267
    .line 268
    const-string p0, "/upsell"

    .line 269
    .line 270
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 271
    .line 272
    .line 273
    const-string p0, "/subscribe/family"

    .line 274
    .line 275
    const/16 v1, 0x48

    .line 276
    .line 277
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 278
    .line 279
    .line 280
    const-string p0, "/redeem"

    .line 281
    .line 282
    const/16 v1, 0x1f

    .line 283
    .line 284
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 285
    .line 286
    .line 287
    const-string p0, "/includes/commerce/authenticate"

    .line 288
    .line 289
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 290
    .line 291
    .line 292
    const-string p0, "/email/prefs/family"

    .line 293
    .line 294
    const/16 v3, 0x18

    .line 295
    .line 296
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 297
    .line 298
    .line 299
    const-string p0, "/family/messages"

    .line 300
    .line 301
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 302
    .line 303
    .line 304
    const-string p0, "/WebObjects/MZFinance.woa/wa/returnFromEmailVerify"

    .line 305
    .line 306
    const/16 v3, 0x19

    .line 307
    .line 308
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 309
    .line 310
    .line 311
    const-string p0, "/musicrenew"

    .line 312
    .line 313
    const/16 v3, 0x1e

    .line 314
    .line 315
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 316
    .line 317
    .line 318
    const-string p0, "/WebObjects/MZFinance.woa/wa/DirectAction/manageSubscriptions"

    .line 319
    .line 320
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 321
    .line 322
    .line 323
    const-string p0, "/WebObjects/MZFinance.woa/wa/editAddress"

    .line 324
    .line 325
    const/16 v3, 0x32

    .line 326
    .line 327
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 328
    .line 329
    .line 330
    const-string p0, "/WebObjects/MZFinance.woa/wa/com.apple.jingle.app.finance.DirectAction/freeProductCodeWizard/"

    .line 331
    .line 332
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 333
    .line 334
    .line 335
    const-string p0, "/WebObjects/MZFinance.woa/wa/freeProductCodeWizard/"

    .line 336
    .line 337
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 338
    .line 339
    .line 340
    const-string p0, "/WebObjects/MZFinance.woa/wa/redeemLandingPage/"

    .line 341
    .line 342
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 343
    .line 344
    .line 345
    const-string p0, "/accountSummary"

    .line 346
    .line 347
    const/16 v1, 0x33

    .line 348
    .line 349
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 350
    .line 351
    .line 352
    const-string p0, "/manageNotifications"

    .line 353
    .line 354
    const/16 v1, 0x34

    .line 355
    .line 356
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 357
    .line 358
    .line 359
    const-string p0, "/WebObjects/MZContentLink.woa/wa/link"

    .line 360
    .line 361
    const/16 v1, 0x24

    .line 362
    .line 363
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 364
    .line 365
    .line 366
    const-string p0, "/WebObjects/MZStoreElements2.woa/wa/socialProfile"

    .line 367
    .line 368
    const/16 v1, 0x2e

    .line 369
    .line 370
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 371
    .line 372
    .line 373
    const-string p0, "/WebObjects/MZStoreElements2.woa/wa/followRequests"

    .line 374
    .line 375
    const/16 v1, 0x30

    .line 376
    .line 377
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 378
    .line 379
    .line 380
    const-string p0, "/join"

    .line 381
    .line 382
    const/16 v1, 0x46

    .line 383
    .line 384
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 385
    .line 386
    .line 387
    const-string p0, "/transfer-music"

    .line 388
    .line 389
    const/16 v1, 0x47

    .line 390
    .line 391
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 392
    .line 393
    .line 394
    const-string p0, "/profile/*"

    .line 395
    .line 396
    const/16 v3, 0x31

    .line 397
    .line 398
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 399
    .line 400
    .line 401
    const-string p0, "sharing"

    .line 402
    .line 403
    const/16 v3, 0x2f

    .line 404
    .line 405
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 406
    .line 407
    .line 408
    const-string p0, "/sonosAuth"

    .line 409
    .line 410
    const/16 v3, 0x4d

    .line 411
    .line 412
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 413
    .line 414
    .line 415
    const-string p0, "*/lyrics/*"

    .line 416
    .line 417
    const/16 v3, 0x36

    .line 418
    .line 419
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 420
    .line 421
    .line 422
    const-string p0, "/*/personal-mix/favourites/*"

    .line 423
    .line 424
    const/16 v3, 0x37

    .line 425
    .line 426
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 427
    .line 428
    .line 429
    const-string p0, "/*/personal-mix/favorite"

    .line 430
    .line 431
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 432
    .line 433
    .line 434
    const-string p0, "/*/library-mix/*/*"

    .line 435
    .line 436
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 437
    .line 438
    .line 439
    const-string p0, "/*/station/me"

    .line 440
    .line 441
    const/16 v3, 0x39

    .line 442
    .line 443
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 444
    .line 445
    .line 446
    const-string p0, "/*/personal-station/*"

    .line 447
    .line 448
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 449
    .line 450
    .line 451
    const-string p0, "/*/genre-stations/*"

    .line 452
    .line 453
    const/16 v3, 0x3a

    .line 454
    .line 455
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 456
    .line 457
    .line 458
    const-string p0, "/*/multi-room/*"

    .line 459
    .line 460
    const/16 v3, 0x1a

    .line 461
    .line 462
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 463
    .line 464
    .line 465
    const-string p0, "/*/room/*"

    .line 466
    .line 467
    const/16 v3, 0x43

    .line 468
    .line 469
    invoke-virtual {v0, v2, p0, v3}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 470
    .line 471
    .line 472
    const-string p0, "/*/transfer-music"

    .line 473
    .line 474
    invoke-virtual {v0, v2, p0, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 475
    .line 476
    .line 477
    return-void
.end method

.method public static a(ILjava/util/regex/Matcher;Landroid/os/Bundle;)V
    .locals 9

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    const/16 v1, 0xd

    .line 4
    .line 5
    const/16 v2, 0x17

    .line 6
    .line 7
    const-string v3, "collection"

    .line 8
    .line 9
    const/16 v4, 0x1a

    .line 10
    .line 11
    const/16 v5, 0x1c

    .line 12
    .line 13
    const/16 v6, 0x1b

    .line 14
    .line 15
    const-string v7, "page_code"

    .line 16
    .line 17
    if-eqz p0, :cond_a

    .line 18
    .line 19
    const/4 v8, 0x1

    .line 20
    if-eq p0, v8, :cond_0

    .line 21
    .line 22
    goto/16 :goto_1

    .line 23
    .line 24
    :cond_0
    invoke-virtual {p1, v8}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string p1, "viewmultiroom"

    .line 33
    .line 34
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    invoke-virtual {p2, v7, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    const-string p1, "viewgrouping"

    .line 45
    .line 46
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p2, v7, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    const-string p1, "viewfeature"

    .line 57
    .line 58
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    const/16 p0, 0x41

    .line 65
    .line 66
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_3
    const-string p1, "viewgenre"

    .line 71
    .line 72
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    invoke-virtual {p2, v7, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_4
    invoke-virtual {v3, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_5

    .line 87
    .line 88
    invoke-virtual {p2, v7, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_5
    const-string p1, "viewbrand"

    .line 93
    .line 94
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_6

    .line 99
    .line 100
    invoke-virtual {p2, v7, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_6
    const-string p1, "viewartist"

    .line 105
    .line 106
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_7

    .line 111
    .line 112
    invoke-virtual {p2, v7, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_7
    const-string p1, "viewtop"

    .line 117
    .line 118
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-eqz p1, :cond_8

    .line 123
    .line 124
    const/16 p0, 0x25

    .line 125
    .line 126
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_8
    const-string p1, "viewalbum"

    .line 131
    .line 132
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-eqz p1, :cond_9

    .line 137
    .line 138
    invoke-virtual {p2, v7, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_9
    const-string p1, "viewroom"

    .line 143
    .line 144
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result p0

    .line 148
    if-eqz p0, :cond_2b

    .line 149
    .line 150
    invoke-virtual {p2, v7, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_a
    const/4 p0, 0x2

    .line 155
    invoke-virtual {p1, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    const-string p1, "artist"

    .line 160
    .line 161
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    if-eqz p1, :cond_b

    .line 166
    .line 167
    invoke-virtual {p2, v7, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :cond_b
    const-string p1, "album"

    .line 172
    .line 173
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    if-eqz p1, :cond_c

    .line 178
    .line 179
    invoke-virtual {p2, v7, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :cond_c
    const-string p1, "song"

    .line 184
    .line 185
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    if-eqz p1, :cond_d

    .line 190
    .line 191
    const/16 p0, 0x3f

    .line 192
    .line 193
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :cond_d
    const-string p1, "playlist"

    .line 198
    .line 199
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    const/16 v0, 0xe

    .line 204
    .line 205
    if-eqz p1, :cond_e

    .line 206
    .line 207
    invoke-virtual {p2, v7, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :cond_e
    const-string p1, "personal-mix"

    .line 212
    .line 213
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    const/16 v1, 0x35

    .line 218
    .line 219
    const-string v8, "error_code"

    .line 220
    .line 221
    if-eqz p1, :cond_10

    .line 222
    .line 223
    sget-object p0, LQb/a;->a:LQb/a;

    .line 224
    .line 225
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    .line 227
    .line 228
    invoke-static {}, LQb/a;->h()Z

    .line 229
    .line 230
    .line 231
    move-result p0

    .line 232
    if-eqz p0, :cond_f

    .line 233
    .line 234
    invoke-virtual {p2, v7, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 235
    .line 236
    .line 237
    goto :goto_0

    .line 238
    :cond_f
    invoke-virtual {p2, v8, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 239
    .line 240
    .line 241
    :goto_0
    invoke-virtual {p2, v7, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 242
    .line 243
    .line 244
    return-void

    .line 245
    :cond_10
    const-string p1, "library-mix"

    .line 246
    .line 247
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result p1

    .line 251
    if-eqz p1, :cond_12

    .line 252
    .line 253
    sget-object p0, LQb/a;->a:LQb/a;

    .line 254
    .line 255
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    .line 257
    .line 258
    invoke-static {}, LQb/a;->h()Z

    .line 259
    .line 260
    .line 261
    move-result p0

    .line 262
    if-eqz p0, :cond_11

    .line 263
    .line 264
    invoke-virtual {p2, v7, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    :cond_11
    invoke-virtual {p2, v8, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {p2, v7, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 272
    .line 273
    .line 274
    return-void

    .line 275
    :cond_12
    const-string p1, "post"

    .line 276
    .line 277
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result p1

    .line 281
    if-eqz p1, :cond_13

    .line 282
    .line 283
    const/16 p0, 0x16

    .line 284
    .line 285
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 286
    .line 287
    .line 288
    return-void

    .line 289
    :cond_13
    const-string p1, "curator"

    .line 290
    .line 291
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result p1

    .line 295
    if-eqz p1, :cond_14

    .line 296
    .line 297
    invoke-virtual {p2, v7, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 298
    .line 299
    .line 300
    return-void

    .line 301
    :cond_14
    const-string p1, "apple-curator"

    .line 302
    .line 303
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result p1

    .line 307
    if-eqz p1, :cond_15

    .line 308
    .line 309
    const/16 p0, 0x40

    .line 310
    .line 311
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 312
    .line 313
    .line 314
    return-void

    .line 315
    :cond_15
    const-string p1, "radio"

    .line 316
    .line 317
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result p1

    .line 321
    if-eqz p1, :cond_16

    .line 322
    .line 323
    const/16 p0, 0x13

    .line 324
    .line 325
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 326
    .line 327
    .line 328
    return-void

    .line 329
    :cond_16
    invoke-virtual {v3, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result p1

    .line 333
    if-eqz p1, :cond_17

    .line 334
    .line 335
    invoke-virtual {p2, v7, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 336
    .line 337
    .line 338
    return-void

    .line 339
    :cond_17
    const-string p1, "music-video"

    .line 340
    .line 341
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result p1

    .line 345
    if-eqz p1, :cond_18

    .line 346
    .line 347
    const/16 p0, 0x20

    .line 348
    .line 349
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 350
    .line 351
    .line 352
    return-void

    .line 353
    :cond_18
    const-string p1, "multi-room"

    .line 354
    .line 355
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result p1

    .line 359
    if-eqz p1, :cond_19

    .line 360
    .line 361
    invoke-virtual {p2, v7, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 362
    .line 363
    .line 364
    return-void

    .line 365
    :cond_19
    const-string p1, "room"

    .line 366
    .line 367
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result p1

    .line 371
    if-eqz p1, :cond_1a

    .line 372
    .line 373
    const/16 p0, 0x43

    .line 374
    .line 375
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 376
    .line 377
    .line 378
    return-void

    .line 379
    :cond_1a
    const-string p1, "genre-stations"

    .line 380
    .line 381
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 382
    .line 383
    .line 384
    move-result p1

    .line 385
    if-eqz p1, :cond_1b

    .line 386
    .line 387
    const/16 p0, 0x3a

    .line 388
    .line 389
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 390
    .line 391
    .line 392
    return-void

    .line 393
    :cond_1b
    const-string p1, "station"

    .line 394
    .line 395
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result p1

    .line 399
    if-eqz p1, :cond_1c

    .line 400
    .line 401
    const/16 p0, 0x21

    .line 402
    .line 403
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 404
    .line 405
    .line 406
    return-void

    .line 407
    :cond_1c
    const-string p1, "personal-station"

    .line 408
    .line 409
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result p1

    .line 413
    if-eqz p1, :cond_1d

    .line 414
    .line 415
    const/16 p0, 0x39

    .line 416
    .line 417
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 418
    .line 419
    .line 420
    return-void

    .line 421
    :cond_1d
    const-string p1, "activity"

    .line 422
    .line 423
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 424
    .line 425
    .line 426
    move-result p1

    .line 427
    if-eqz p1, :cond_1e

    .line 428
    .line 429
    const/16 p0, 0x23

    .line 430
    .line 431
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 432
    .line 433
    .line 434
    return-void

    .line 435
    :cond_1e
    const-string p1, "episode"

    .line 436
    .line 437
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result p1

    .line 441
    if-eqz p1, :cond_1f

    .line 442
    .line 443
    const/16 p0, 0x2c

    .line 444
    .line 445
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 446
    .line 447
    .line 448
    return-void

    .line 449
    :cond_1f
    const-string p1, "show"

    .line 450
    .line 451
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    move-result p1

    .line 455
    if-eqz p1, :cond_20

    .line 456
    .line 457
    const/16 p0, 0x2b

    .line 458
    .line 459
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 460
    .line 461
    .line 462
    return-void

    .line 463
    :cond_20
    const-string p1, "music-movie"

    .line 464
    .line 465
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    move-result p1

    .line 469
    if-eqz p1, :cond_21

    .line 470
    .line 471
    const/16 p0, 0x2d

    .line 472
    .line 473
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 474
    .line 475
    .line 476
    return-void

    .line 477
    :cond_21
    const-string p1, "socialProfile"

    .line 478
    .line 479
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result p1

    .line 483
    if-eqz p1, :cond_22

    .line 484
    .line 485
    const/16 p0, 0x2e

    .line 486
    .line 487
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 488
    .line 489
    .line 490
    return-void

    .line 491
    :cond_22
    const-string p1, "label"

    .line 492
    .line 493
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 494
    .line 495
    .line 496
    move-result p1

    .line 497
    if-eqz p1, :cond_23

    .line 498
    .line 499
    const/16 p0, 0x38

    .line 500
    .line 501
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 502
    .line 503
    .line 504
    return-void

    .line 505
    :cond_23
    const-string p1, "account/settings"

    .line 506
    .line 507
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 508
    .line 509
    .line 510
    move-result p1

    .line 511
    if-eqz p1, :cond_24

    .line 512
    .line 513
    const/16 p0, 0x3e

    .line 514
    .line 515
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 516
    .line 517
    .line 518
    return-void

    .line 519
    :cond_24
    const-string p1, "subscription/link"

    .line 520
    .line 521
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    move-result p1

    .line 525
    if-eqz p1, :cond_25

    .line 526
    .line 527
    const/16 p0, 0x45

    .line 528
    .line 529
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 530
    .line 531
    .line 532
    return-void

    .line 533
    :cond_25
    const-string p1, "subscribe/family/WELCOME"

    .line 534
    .line 535
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 536
    .line 537
    .line 538
    move-result p1

    .line 539
    if-eqz p1, :cond_26

    .line 540
    .line 541
    const/16 p0, 0x44

    .line 542
    .line 543
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 544
    .line 545
    .line 546
    return-void

    .line 547
    :cond_26
    const-string p1, "new"

    .line 548
    .line 549
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 550
    .line 551
    .line 552
    move-result p1

    .line 553
    if-eqz p1, :cond_27

    .line 554
    .line 555
    const/16 p0, 0x26

    .line 556
    .line 557
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 558
    .line 559
    .line 560
    return-void

    .line 561
    :cond_27
    const-string p1, "grouping"

    .line 562
    .line 563
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 564
    .line 565
    .line 566
    move-result p1

    .line 567
    if-eqz p1, :cond_28

    .line 568
    .line 569
    invoke-virtual {p2, v7, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 570
    .line 571
    .line 572
    return-void

    .line 573
    :cond_28
    const-string p1, "concerts"

    .line 574
    .line 575
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 576
    .line 577
    .line 578
    move-result p1

    .line 579
    if-eqz p1, :cond_29

    .line 580
    .line 581
    const/16 p0, 0x4a

    .line 582
    .line 583
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 584
    .line 585
    .line 586
    return-void

    .line 587
    :cond_29
    const-string p1, "concerts/artist"

    .line 588
    .line 589
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 590
    .line 591
    .line 592
    move-result p1

    .line 593
    if-eqz p1, :cond_2a

    .line 594
    .line 595
    const/16 p0, 0x4c

    .line 596
    .line 597
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 598
    .line 599
    .line 600
    return-void

    .line 601
    :cond_2a
    const-string p1, "create-playlist"

    .line 602
    .line 603
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 604
    .line 605
    .line 606
    move-result p0

    .line 607
    if-eqz p0, :cond_2b

    .line 608
    .line 609
    const/16 p0, 0x4b

    .line 610
    .line 611
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 612
    .line 613
    .line 614
    :cond_2b
    :goto_1
    return-void
.end method


# virtual methods
.method public final b(Landroid/net/Uri;Landroid/os/Bundle;)V
    .locals 9

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/utils/d1;->a:Landroid/content/UriMatcher;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroid/content/UriMatcher;->match(Landroid/net/Uri;)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const/4 v0, -0x1

    .line 21
    const-string v1, "id"

    .line 22
    .line 23
    const-string v2, "i"

    .line 24
    .line 25
    const-string v3, "url"

    .line 26
    .line 27
    const-string v4, "content_uri"

    .line 28
    .line 29
    const-string v5, "page_code"

    .line 30
    .line 31
    const-string v6, "item_id"

    .line 32
    .line 33
    if-eq p0, v0, :cond_8

    .line 34
    .line 35
    const/16 v0, 0xa

    .line 36
    .line 37
    const-string v7, "page_type"

    .line 38
    .line 39
    if-eq p0, v0, :cond_4

    .line 40
    .line 41
    const/16 v0, 0xb

    .line 42
    .line 43
    if-eq p0, v0, :cond_3

    .line 44
    .line 45
    const/16 v0, 0x36

    .line 46
    .line 47
    if-eq p0, v0, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const-string p0, "*/lyrics/*"

    .line 51
    .line 52
    invoke-virtual {p2, v7, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const/16 p0, 0xc

    .line 56
    .line 57
    invoke-virtual {p2, v5, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    if-eqz p0, :cond_1

    .line 65
    .line 66
    invoke-virtual {p2, v6, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string v0, "highlightItemId"

    .line 70
    .line 71
    invoke-virtual {p2, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    invoke-virtual {p1}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    const-string v0, "ts"

    .line 79
    .line 80
    invoke-interface {p0, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    if-eqz p0, :cond_2

    .line 85
    .line 86
    sget-object p0, Lcom/apple/android/music/utils/G;->w:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p2, p0, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    const-string p0, "metrics_content_uri"

    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p2, p0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_3
    const-string v0, "carrier"

    .line 106
    .line 107
    invoke-virtual {p2, v7, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_4
    const-string v0, "beats-music-migration"

    .line 112
    .line 113
    invoke-virtual {p2, v7, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :goto_0
    invoke-virtual {p2, v5, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p2, v4, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {p2, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    if-eqz v0, :cond_5

    .line 138
    .line 139
    invoke-virtual {p2, v6, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :cond_5
    invoke-virtual {p1, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    const/16 v1, 0x31

    .line 148
    .line 149
    if-ne p0, v1, :cond_6

    .line 150
    .line 151
    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    const-string p0, "username"

    .line 155
    .line 156
    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {p2, p0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    :cond_6
    if-eqz v0, :cond_7

    .line 164
    .line 165
    invoke-virtual {p2, v6, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    :cond_7
    const-string p0, "actionType"

    .line 169
    .line 170
    invoke-virtual {p1, p0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {p2, p0, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    const-string p0, "moduleType"

    .line 178
    .line 179
    invoke-virtual {p1, p0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-virtual {p2, p0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    return-void

    .line 187
    :cond_8
    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    const/4 v0, 0x0

    .line 192
    :goto_1
    sget-object v7, Lcom/apple/android/music/utils/d1;->b:[Ljava/util/regex/Pattern;

    .line 193
    .line 194
    array-length v8, v7

    .line 195
    if-ge v0, v8, :cond_12

    .line 196
    .line 197
    aget-object v7, v7, v0

    .line 198
    .line 199
    invoke-virtual {v7, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 200
    .line 201
    .line 202
    move-result-object v7

    .line 203
    invoke-virtual {v7}, Ljava/util/regex/Matcher;->find()Z

    .line 204
    .line 205
    .line 206
    move-result v8

    .line 207
    if-eqz v8, :cond_11

    .line 208
    .line 209
    invoke-static {v0, v7, p2}, Lcom/apple/android/music/utils/d1;->a(ILjava/util/regex/Matcher;Landroid/os/Bundle;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 213
    .line 214
    .line 215
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    invoke-virtual {p2, v4, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p1, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    if-nez p0, :cond_9

    .line 227
    .line 228
    invoke-virtual {p1, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    :cond_9
    if-nez p0, :cond_a

    .line 233
    .line 234
    const-string p0, "fcId"

    .line 235
    .line 236
    invoke-virtual {p1, p0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    :cond_a
    if-nez p0, :cond_b

    .line 241
    .line 242
    invoke-virtual {p2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    const/16 v1, 0x3f

    .line 247
    .line 248
    if-ne v0, v1, :cond_b

    .line 249
    .line 250
    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    :cond_b
    if-nez p0, :cond_c

    .line 255
    .line 256
    invoke-virtual {p2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 257
    .line 258
    .line 259
    move-result v0

    .line 260
    const/16 v1, 0x40

    .line 261
    .line 262
    if-ne v0, v1, :cond_c

    .line 263
    .line 264
    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    :cond_c
    invoke-virtual {p2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    const/16 v1, 0x4b

    .line 273
    .line 274
    if-ne v0, v1, :cond_e

    .line 275
    .line 276
    const-string v0, "intent_start_navigation_tab"

    .line 277
    .line 278
    const v1, 0x7f0a0b03

    .line 279
    .line 280
    .line 281
    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 282
    .line 283
    .line 284
    sget-object v0, LQb/a;->a:LQb/a;

    .line 285
    .line 286
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    invoke-static {}, LQb/a;->h()Z

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    if-eqz v0, :cond_d

    .line 294
    .line 295
    sget-object v0, Lcom/apple/android/music/utils/w0;->NEW_PLAYLIST:Lcom/apple/android/music/utils/w0;

    .line 296
    .line 297
    invoke-static {p2, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->k(Landroid/os/Bundle;Lcom/apple/android/music/utils/w0;)V

    .line 298
    .line 299
    .line 300
    :cond_d
    invoke-virtual {p2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-virtual {p2, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    :cond_e
    invoke-virtual {p2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 308
    .line 309
    .line 310
    move-result v0

    .line 311
    const/16 v1, 0x4a

    .line 312
    .line 313
    if-ne v0, v1, :cond_f

    .line 314
    .line 315
    const-string v0, "concerts"

    .line 316
    .line 317
    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-nez v0, :cond_f

    .line 326
    .line 327
    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object p0

    .line 331
    :cond_f
    invoke-virtual {p2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    const/16 v1, 0x4c

    .line 336
    .line 337
    if-ne v0, v1, :cond_10

    .line 338
    .line 339
    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object p0

    .line 343
    :cond_10
    if-eqz p0, :cond_12

    .line 344
    .line 345
    invoke-virtual {p2, v6, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    return-void

    .line 349
    :cond_11
    add-int/lit8 v0, v0, 0x1

    .line 350
    .line 351
    goto/16 :goto_1

    .line 352
    .line 353
    :cond_12
    return-void
.end method
