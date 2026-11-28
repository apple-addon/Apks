.class public final LIa/g;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/lang/Object;

.field public static final b:Ljava/lang/Object;

.field public static final c:Ljava/lang/Object;

.field public static final d:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 40

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v1, "platform"

    .line 4
    .line 5
    const-string v2, "android"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v3, Lkotlin/Pair;

    .line 11
    .line 12
    const-string v4, "playlists,social-profiles"

    .line 13
    .line 14
    const-string v5, "types"

    .line 15
    .line 16
    invoke-direct {v3, v5, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance v4, Lkotlin/Pair;

    .line 20
    .line 21
    const-string v6, "serverBubbles"

    .line 22
    .line 23
    const-string v7, "with"

    .line 24
    .line 25
    invoke-direct {v4, v7, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    new-instance v6, Lkotlin/Pair;

    .line 29
    .line 30
    const-string v8, "omit[resource]"

    .line 31
    .line 32
    const-string v9, "autos"

    .line 33
    .line 34
    invoke-direct {v6, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    filled-new-array {v0, v3, v4, v6}, [Lkotlin/Pair;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, LIa/g;->a:Ljava/lang/Object;

    .line 46
    .line 47
    new-instance v10, Lkotlin/Pair;

    .line 48
    .line 49
    invoke-direct {v10, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    new-instance v11, Lkotlin/Pair;

    .line 53
    .line 54
    const-string v0, "limit"

    .line 55
    .line 56
    const-string v3, "50"

    .line 57
    .line 58
    invoke-direct {v11, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    new-instance v12, Lkotlin/Pair;

    .line 62
    .line 63
    const-string v0, "artists,albums,songs,playlists,activities,apple-curators,curators,music-movies,music-videos,stations,tv-episodes,tv-shows,uploaded-videos,editorial-items,record-labels"

    .line 64
    .line 65
    invoke-direct {v12, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance v13, Lkotlin/Pair;

    .line 69
    .line 70
    const-string v0, "serverBubbles,lyricHighlights,subtitles"

    .line 71
    .line 72
    invoke-direct {v13, v7, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    new-instance v14, Lkotlin/Pair;

    .line 76
    .line 77
    invoke-direct {v14, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    new-instance v15, Lkotlin/Pair;

    .line 81
    .line 82
    const-string v3, "relate[songs]"

    .line 83
    .line 84
    const-string v4, "artists"

    .line 85
    .line 86
    invoke-direct {v15, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    new-instance v6, Lkotlin/Pair;

    .line 90
    .line 91
    move-object/from16 v20, v0

    .line 92
    .line 93
    const-string v0, "extend[songs]"

    .line 94
    .line 95
    move-object/from16 v21, v7

    .line 96
    .line 97
    const-string v7, "offers"

    .line 98
    .line 99
    invoke-direct {v6, v0, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    move-object/from16 v16, v6

    .line 103
    .line 104
    new-instance v6, Lkotlin/Pair;

    .line 105
    .line 106
    move-object/from16 v22, v0

    .line 107
    .line 108
    const-string v0, "extend[albums]"

    .line 109
    .line 110
    move-object/from16 v23, v7

    .line 111
    .line 112
    const-string v7, "editorialVideo"

    .line 113
    .line 114
    invoke-direct {v6, v0, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    move-object/from16 v17, v6

    .line 118
    .line 119
    new-instance v6, Lkotlin/Pair;

    .line 120
    .line 121
    move-object/from16 v24, v0

    .line 122
    .line 123
    const-string v0, "relate[playlists]"

    .line 124
    .line 125
    move-object/from16 v25, v7

    .line 126
    .line 127
    const-string v7, "curator"

    .line 128
    .line 129
    invoke-direct {v6, v0, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    move-object/from16 v18, v6

    .line 133
    .line 134
    new-instance v6, Lkotlin/Pair;

    .line 135
    .line 136
    move-object/from16 v26, v0

    .line 137
    .line 138
    const-string v0, "include[songs]"

    .line 139
    .line 140
    move-object/from16 v27, v7

    .line 141
    .line 142
    const-string v7, "albums"

    .line 143
    .line 144
    invoke-direct {v6, v0, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    move-object/from16 v19, v6

    .line 148
    .line 149
    filled-new-array/range {v10 .. v19}, [Lkotlin/Pair;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    invoke-static {v6}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    sput-object v6, LIa/g;->b:Ljava/lang/Object;

    .line 158
    .line 159
    new-instance v6, Lkotlin/Pair;

    .line 160
    .line 161
    invoke-direct {v6, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    new-instance v10, Lkotlin/Pair;

    .line 165
    .line 166
    const-string v11, "limit[results:terms]"

    .line 167
    .line 168
    const-string v12, "5"

    .line 169
    .line 170
    invoke-direct {v10, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    new-instance v11, Lkotlin/Pair;

    .line 174
    .line 175
    const-string v12, "limit[results:topResults]"

    .line 176
    .line 177
    const-string v13, "10"

    .line 178
    .line 179
    invoke-direct {v11, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    new-instance v12, Lkotlin/Pair;

    .line 183
    .line 184
    const-string v13, "activities,albums,apple-curators,artists,curators,music-videos,playlists,songs,stations,music-movies,tv-episodes,tv-shows,uploaded-videos,editorial-items,record-labels"

    .line 185
    .line 186
    invoke-direct {v12, v5, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    new-instance v5, Lkotlin/Pair;

    .line 190
    .line 191
    const-string v13, "kinds"

    .line 192
    .line 193
    const-string v14, "terms,topResults"

    .line 194
    .line 195
    invoke-direct {v5, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    new-instance v13, Lkotlin/Pair;

    .line 199
    .line 200
    invoke-direct {v13, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    new-instance v14, Lkotlin/Pair;

    .line 204
    .line 205
    invoke-direct {v14, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    new-instance v15, Lkotlin/Pair;

    .line 209
    .line 210
    move-object/from16 v32, v5

    .line 211
    .line 212
    move-object/from16 v28, v6

    .line 213
    .line 214
    move-object/from16 v5, v22

    .line 215
    .line 216
    move-object/from16 v6, v23

    .line 217
    .line 218
    invoke-direct {v15, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    move-object/from16 v29, v10

    .line 222
    .line 223
    new-instance v10, Lkotlin/Pair;

    .line 224
    .line 225
    move-object/from16 v30, v11

    .line 226
    .line 227
    move-object/from16 v31, v12

    .line 228
    .line 229
    move-object/from16 v11, v24

    .line 230
    .line 231
    move-object/from16 v12, v25

    .line 232
    .line 233
    invoke-direct {v10, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    move-object/from16 v36, v10

    .line 237
    .line 238
    new-instance v10, Lkotlin/Pair;

    .line 239
    .line 240
    move-object/from16 v33, v13

    .line 241
    .line 242
    move-object/from16 v34, v14

    .line 243
    .line 244
    move-object/from16 v13, v26

    .line 245
    .line 246
    move-object/from16 v14, v27

    .line 247
    .line 248
    invoke-direct {v10, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    move-object/from16 v37, v10

    .line 252
    .line 253
    new-instance v10, Lkotlin/Pair;

    .line 254
    .line 255
    invoke-direct {v10, v0, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    move-object/from16 v38, v10

    .line 259
    .line 260
    new-instance v10, Lkotlin/Pair;

    .line 261
    .line 262
    move-object/from16 v35, v15

    .line 263
    .line 264
    const-string v15, "topResults"

    .line 265
    .line 266
    move-object/from16 v16, v0

    .line 267
    .line 268
    move-object/from16 v0, v21

    .line 269
    .line 270
    invoke-direct {v10, v0, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    move-object/from16 v39, v10

    .line 274
    .line 275
    filled-new-array/range {v28 .. v39}, [Lkotlin/Pair;

    .line 276
    .line 277
    .line 278
    move-result-object v10

    .line 279
    invoke-static {v10}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 280
    .line 281
    .line 282
    move-result-object v10

    .line 283
    sput-object v10, LIa/g;->c:Ljava/lang/Object;

    .line 284
    .line 285
    new-instance v10, Lkotlin/Pair;

    .line 286
    .line 287
    invoke-direct {v10, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    new-instance v1, Lkotlin/Pair;

    .line 291
    .line 292
    move-object/from16 v2, v20

    .line 293
    .line 294
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    new-instance v0, Lkotlin/Pair;

    .line 298
    .line 299
    invoke-direct {v0, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    new-instance v2, Lkotlin/Pair;

    .line 303
    .line 304
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    new-instance v3, Lkotlin/Pair;

    .line 308
    .line 309
    invoke-direct {v3, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    new-instance v4, Lkotlin/Pair;

    .line 313
    .line 314
    invoke-direct {v4, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    new-instance v5, Lkotlin/Pair;

    .line 318
    .line 319
    invoke-direct {v5, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    new-instance v6, Lkotlin/Pair;

    .line 323
    .line 324
    move-object/from16 v8, v16

    .line 325
    .line 326
    invoke-direct {v6, v8, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    move-object/from16 v23, v0

    .line 330
    .line 331
    move-object/from16 v22, v1

    .line 332
    .line 333
    move-object/from16 v24, v2

    .line 334
    .line 335
    move-object/from16 v25, v3

    .line 336
    .line 337
    move-object/from16 v26, v4

    .line 338
    .line 339
    move-object/from16 v27, v5

    .line 340
    .line 341
    move-object/from16 v28, v6

    .line 342
    .line 343
    move-object/from16 v21, v10

    .line 344
    .line 345
    filled-new-array/range {v21 .. v28}, [Lkotlin/Pair;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    sput-object v0, LIa/g;->d:Ljava/lang/Object;

    .line 354
    .line 355
    return-void
.end method
