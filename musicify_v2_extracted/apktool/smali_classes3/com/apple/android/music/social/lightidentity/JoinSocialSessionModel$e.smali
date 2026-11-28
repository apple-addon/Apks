.class public final Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->createLiteProfile()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.social.lightidentity.JoinSocialSessionModel$createLiteProfile$1"
    f = "JoinSocialSessionModel.kt"
    l = {
        0x6a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;->c:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;->c:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;-><init>(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 198

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;->a:I

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;->c:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    if-ne v2, v4, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, LNj/G;

    .line 18
    .line 19
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    move-object/from16 v0, p1

    .line 23
    .line 24
    goto/16 :goto_0

    .line 25
    .line 26
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object v2, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v2, LNj/G;

    .line 40
    .line 41
    new-instance v6, Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 42
    .line 43
    const/16 v194, -0x1

    .line 44
    .line 45
    const/16 v195, -0x1

    .line 46
    .line 47
    const v196, 0xffffff

    .line 48
    .line 49
    .line 50
    const/16 v197, 0x0

    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    const/4 v8, 0x0

    .line 54
    const/4 v9, 0x0

    .line 55
    const/4 v10, 0x0

    .line 56
    const/4 v11, 0x0

    .line 57
    const/4 v12, 0x0

    .line 58
    const/4 v13, 0x0

    .line 59
    const/4 v14, 0x0

    .line 60
    const/4 v15, 0x0

    .line 61
    const/16 v16, 0x0

    .line 62
    .line 63
    const/16 v17, 0x0

    .line 64
    .line 65
    const/16 v18, 0x0

    .line 66
    .line 67
    const/16 v19, 0x0

    .line 68
    .line 69
    const/16 v20, 0x0

    .line 70
    .line 71
    const/16 v21, 0x0

    .line 72
    .line 73
    const/16 v22, 0x0

    .line 74
    .line 75
    const/16 v23, 0x0

    .line 76
    .line 77
    const/16 v24, 0x0

    .line 78
    .line 79
    const/16 v25, 0x0

    .line 80
    .line 81
    const/16 v26, 0x0

    .line 82
    .line 83
    const/16 v27, 0x0

    .line 84
    .line 85
    const/16 v28, 0x0

    .line 86
    .line 87
    const/16 v29, 0x0

    .line 88
    .line 89
    const/16 v30, 0x0

    .line 90
    .line 91
    const/16 v31, 0x0

    .line 92
    .line 93
    const/16 v32, 0x0

    .line 94
    .line 95
    const/16 v33, 0x0

    .line 96
    .line 97
    const/16 v34, 0x0

    .line 98
    .line 99
    const/16 v35, 0x0

    .line 100
    .line 101
    const/16 v36, 0x0

    .line 102
    .line 103
    const/16 v37, 0x0

    .line 104
    .line 105
    const/16 v38, 0x0

    .line 106
    .line 107
    const/16 v39, 0x0

    .line 108
    .line 109
    const/16 v40, 0x0

    .line 110
    .line 111
    const/16 v41, 0x0

    .line 112
    .line 113
    const/16 v42, 0x0

    .line 114
    .line 115
    const/16 v43, 0x0

    .line 116
    .line 117
    const/16 v44, 0x0

    .line 118
    .line 119
    const/16 v45, 0x0

    .line 120
    .line 121
    const/16 v46, 0x0

    .line 122
    .line 123
    const/16 v47, 0x0

    .line 124
    .line 125
    const/16 v48, 0x0

    .line 126
    .line 127
    const/16 v49, 0x0

    .line 128
    .line 129
    const/16 v50, 0x0

    .line 130
    .line 131
    const/16 v51, 0x0

    .line 132
    .line 133
    const/16 v52, 0x0

    .line 134
    .line 135
    const/16 v53, 0x0

    .line 136
    .line 137
    const/16 v54, 0x0

    .line 138
    .line 139
    const/16 v55, 0x0

    .line 140
    .line 141
    const/16 v56, 0x0

    .line 142
    .line 143
    const/16 v57, 0x0

    .line 144
    .line 145
    const/16 v58, 0x0

    .line 146
    .line 147
    const/16 v59, 0x0

    .line 148
    .line 149
    const/16 v60, 0x0

    .line 150
    .line 151
    const/16 v61, 0x0

    .line 152
    .line 153
    const/16 v62, 0x0

    .line 154
    .line 155
    const/16 v63, 0x0

    .line 156
    .line 157
    const/16 v64, 0x0

    .line 158
    .line 159
    const/16 v65, 0x0

    .line 160
    .line 161
    const/16 v66, 0x0

    .line 162
    .line 163
    const/16 v67, 0x0

    .line 164
    .line 165
    const/16 v68, 0x0

    .line 166
    .line 167
    const/16 v69, 0x0

    .line 168
    .line 169
    const/16 v70, 0x0

    .line 170
    .line 171
    const/16 v71, 0x0

    .line 172
    .line 173
    const/16 v72, 0x0

    .line 174
    .line 175
    const/16 v73, 0x0

    .line 176
    .line 177
    const/16 v74, 0x0

    .line 178
    .line 179
    const/16 v75, 0x0

    .line 180
    .line 181
    const/16 v76, 0x0

    .line 182
    .line 183
    const/16 v77, 0x0

    .line 184
    .line 185
    const/16 v78, 0x0

    .line 186
    .line 187
    const/16 v79, 0x0

    .line 188
    .line 189
    const/16 v80, 0x0

    .line 190
    .line 191
    const/16 v81, 0x0

    .line 192
    .line 193
    const/16 v82, 0x0

    .line 194
    .line 195
    const/16 v83, 0x0

    .line 196
    .line 197
    const/16 v84, 0x0

    .line 198
    .line 199
    const/16 v85, 0x0

    .line 200
    .line 201
    const/16 v86, 0x0

    .line 202
    .line 203
    const/16 v87, 0x0

    .line 204
    .line 205
    const/16 v88, 0x0

    .line 206
    .line 207
    const/16 v89, 0x0

    .line 208
    .line 209
    const/16 v90, 0x0

    .line 210
    .line 211
    const/16 v91, 0x0

    .line 212
    .line 213
    const/16 v92, 0x0

    .line 214
    .line 215
    const/16 v93, 0x0

    .line 216
    .line 217
    const/16 v94, 0x0

    .line 218
    .line 219
    const/16 v95, 0x0

    .line 220
    .line 221
    const/16 v96, 0x0

    .line 222
    .line 223
    const/16 v97, 0x0

    .line 224
    .line 225
    const/16 v98, 0x0

    .line 226
    .line 227
    const/16 v99, 0x0

    .line 228
    .line 229
    const/16 v100, 0x0

    .line 230
    .line 231
    const/16 v101, 0x0

    .line 232
    .line 233
    const/16 v102, 0x0

    .line 234
    .line 235
    const/16 v103, 0x0

    .line 236
    .line 237
    const/16 v104, 0x0

    .line 238
    .line 239
    const/16 v105, 0x0

    .line 240
    .line 241
    const/16 v106, 0x0

    .line 242
    .line 243
    const/16 v107, 0x0

    .line 244
    .line 245
    const/16 v108, 0x0

    .line 246
    .line 247
    const/16 v109, 0x0

    .line 248
    .line 249
    const/16 v110, 0x0

    .line 250
    .line 251
    const/16 v111, 0x0

    .line 252
    .line 253
    const/16 v112, 0x0

    .line 254
    .line 255
    const/16 v113, 0x0

    .line 256
    .line 257
    const/16 v114, 0x0

    .line 258
    .line 259
    const/16 v115, 0x0

    .line 260
    .line 261
    const/16 v116, 0x0

    .line 262
    .line 263
    const/16 v117, 0x0

    .line 264
    .line 265
    const/16 v118, 0x0

    .line 266
    .line 267
    const/16 v119, 0x0

    .line 268
    .line 269
    const/16 v120, 0x0

    .line 270
    .line 271
    const/16 v121, 0x0

    .line 272
    .line 273
    const/16 v122, 0x0

    .line 274
    .line 275
    const/16 v123, 0x0

    .line 276
    .line 277
    const/16 v124, 0x0

    .line 278
    .line 279
    const/16 v125, 0x0

    .line 280
    .line 281
    const/16 v126, 0x0

    .line 282
    .line 283
    const/16 v127, 0x0

    .line 284
    .line 285
    const/16 v128, 0x0

    .line 286
    .line 287
    const/16 v129, 0x0

    .line 288
    .line 289
    const/16 v130, 0x0

    .line 290
    .line 291
    const/16 v131, 0x0

    .line 292
    .line 293
    const/16 v132, 0x0

    .line 294
    .line 295
    const/16 v133, 0x0

    .line 296
    .line 297
    const/16 v134, 0x0

    .line 298
    .line 299
    const/16 v135, 0x0

    .line 300
    .line 301
    const/16 v136, 0x0

    .line 302
    .line 303
    const/16 v137, 0x0

    .line 304
    .line 305
    const/16 v138, 0x0

    .line 306
    .line 307
    const/16 v139, 0x0

    .line 308
    .line 309
    const/16 v140, 0x0

    .line 310
    .line 311
    const/16 v141, 0x0

    .line 312
    .line 313
    const/16 v142, 0x0

    .line 314
    .line 315
    const/16 v143, 0x0

    .line 316
    .line 317
    const/16 v144, 0x0

    .line 318
    .line 319
    const/16 v145, 0x0

    .line 320
    .line 321
    const/16 v146, 0x0

    .line 322
    .line 323
    const/16 v147, 0x0

    .line 324
    .line 325
    const/16 v148, 0x0

    .line 326
    .line 327
    const/16 v149, 0x0

    .line 328
    .line 329
    const/16 v150, 0x0

    .line 330
    .line 331
    const/16 v151, 0x0

    .line 332
    .line 333
    const/16 v152, 0x0

    .line 334
    .line 335
    const/16 v153, 0x0

    .line 336
    .line 337
    const/16 v154, 0x0

    .line 338
    .line 339
    const/16 v155, 0x0

    .line 340
    .line 341
    const/16 v156, 0x0

    .line 342
    .line 343
    const/16 v157, 0x0

    .line 344
    .line 345
    const/16 v158, 0x0

    .line 346
    .line 347
    const/16 v159, 0x0

    .line 348
    .line 349
    const/16 v160, 0x0

    .line 350
    .line 351
    const/16 v161, 0x0

    .line 352
    .line 353
    const/16 v162, 0x0

    .line 354
    .line 355
    const/16 v163, 0x0

    .line 356
    .line 357
    const/16 v164, 0x0

    .line 358
    .line 359
    const/16 v165, 0x0

    .line 360
    .line 361
    const/16 v166, 0x0

    .line 362
    .line 363
    const/16 v167, 0x0

    .line 364
    .line 365
    const/16 v168, 0x0

    .line 366
    .line 367
    const/16 v169, 0x0

    .line 368
    .line 369
    const/16 v170, 0x0

    .line 370
    .line 371
    const/16 v171, 0x0

    .line 372
    .line 373
    const/16 v172, 0x0

    .line 374
    .line 375
    const/16 v173, 0x0

    .line 376
    .line 377
    const/16 v174, 0x0

    .line 378
    .line 379
    const/16 v175, 0x0

    .line 380
    .line 381
    const/16 v176, 0x0

    .line 382
    .line 383
    const/16 v177, 0x0

    .line 384
    .line 385
    const/16 v178, 0x0

    .line 386
    .line 387
    const/16 v179, 0x0

    .line 388
    .line 389
    const/16 v180, 0x0

    .line 390
    .line 391
    const/16 v181, 0x0

    .line 392
    .line 393
    const/16 v182, 0x0

    .line 394
    .line 395
    const/16 v183, 0x0

    .line 396
    .line 397
    const/16 v184, 0x0

    .line 398
    .line 399
    const/16 v185, 0x0

    .line 400
    .line 401
    const/16 v186, 0x0

    .line 402
    .line 403
    const/16 v187, 0x0

    .line 404
    .line 405
    const/16 v188, 0x0

    .line 406
    .line 407
    const/16 v189, 0x0

    .line 408
    .line 409
    const/16 v190, 0x0

    .line 410
    .line 411
    const/16 v191, -0x1

    .line 412
    .line 413
    const/16 v192, -0x1

    .line 414
    .line 415
    const/16 v193, -0x1

    .line 416
    .line 417
    invoke-direct/range {v6 .. v197}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/PlayParams;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Description;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/AirTime;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Display;Lcom/apple/android/music/mediaapi/models/internals/Title;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Title;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Link;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;[Lcom/apple/android/music/mediaapi/models/internals/MovieClip;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;[Lcom/apple/android/music/mediaapi/models/Link;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/Ticket;[Lcom/apple/android/music/mediaapi/models/DataProvider;Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;Lcom/apple/android/music/mediaapi/models/GeoLocation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/AiTrait;IIIIIILkotlin/jvm/internal/g;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v6, v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUserName()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v7

    .line 427
    invoke-virtual {v6, v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setName(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getImageToken()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v7

    .line 434
    invoke-virtual {v6, v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setArtworkToken(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    const-string v7, "displayName"

    .line 438
    .line 439
    const-string v8, "collaboration"

    .line 440
    .line 441
    filled-new-array {v7, v8}, [Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v7

    .line 445
    invoke-virtual {v6, v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setAcceptedTerms([Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    new-instance v7, Lkotlin/Pair;

    .line 449
    .line 450
    const-string v8, "attributes"

    .line 451
    .line 452
    invoke-direct {v7, v8, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    filled-new-array {v7}, [Lkotlin/Pair;

    .line 456
    .line 457
    .line 458
    move-result-object v6

    .line 459
    invoke-static {v6}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 460
    .line 461
    .line 462
    move-result-object v6

    .line 463
    sget-object v7, LQb/a;->a:LQb/a;

    .line 464
    .line 465
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 466
    .line 467
    .line 468
    invoke-static {}, LQb/a;->j()Z

    .line 469
    .line 470
    .line 471
    move-result v7

    .line 472
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 473
    .line 474
    .line 475
    move-result-object v8

    .line 476
    invoke-virtual {v8}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 477
    .line 478
    .line 479
    move-result-object v8

    .line 480
    invoke-virtual {v8}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v8

    .line 484
    new-instance v9, Ljava/util/HashMap;

    .line 485
    .line 486
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 487
    .line 488
    .line 489
    invoke-static {}, LA/b;->g()Z

    .line 490
    .line 491
    .line 492
    move-result v10

    .line 493
    if-eqz v10, :cond_2

    .line 494
    .line 495
    if-nez v7, :cond_3

    .line 496
    .line 497
    :cond_2
    const-string v7, "with"

    .line 498
    .line 499
    const-string v10, "nonSubscribers,nonOnboarded"

    .line 500
    .line 501
    invoke-virtual {v9, v7, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    :cond_3
    const-string v7, "representation"

    .line 505
    .line 506
    const-string v10, "resources"

    .line 507
    .line 508
    invoke-virtual {v9, v7, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    const-string v7, "include"

    .line 512
    .line 513
    const-string v10, "social-profile"

    .line 514
    .line 515
    invoke-virtual {v9, v7, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    const-string v7, "l"

    .line 519
    .line 520
    invoke-virtual {v9, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    invoke-static {v3}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getMediaApi(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;)Lw9/a;

    .line 524
    .line 525
    .line 526
    move-result-object v7

    .line 527
    iput-object v2, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;->b:Ljava/lang/Object;

    .line 528
    .line 529
    iput v4, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;->a:I

    .line 530
    .line 531
    invoke-interface {v7, v9, v6, v0}, Lw9/a;->U(Ljava/util/HashMap;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    if-ne v0, v1, :cond_4

    .line 536
    .line 537
    return-object v1

    .line 538
    :cond_4
    :goto_0
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 539
    .line 540
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getTAG$cp()Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    if-eqz v0, :cond_5

    .line 544
    .line 545
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getHttpStatusCode()Ljava/lang/Integer;

    .line 546
    .line 547
    .line 548
    :cond_5
    if-eqz v0, :cond_6

    .line 549
    .line 550
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getHttpStatusCode()Ljava/lang/Integer;

    .line 551
    .line 552
    .line 553
    move-result-object v1

    .line 554
    goto :goto_1

    .line 555
    :cond_6
    move-object v1, v5

    .line 556
    :goto_1
    if-eqz v1, :cond_e

    .line 557
    .line 558
    new-instance v2, Lui/f;

    .line 559
    .line 560
    const/16 v6, 0xc8

    .line 561
    .line 562
    const/16 v7, 0xcc

    .line 563
    .line 564
    invoke-direct {v2, v6, v7, v4}, Lui/d;-><init>(III)V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 568
    .line 569
    .line 570
    move-result v1

    .line 571
    invoke-virtual {v2, v1}, Lui/f;->g(I)Z

    .line 572
    .line 573
    .line 574
    move-result v1

    .line 575
    if-eqz v1, :cond_e

    .line 576
    .line 577
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 578
    .line 579
    .line 580
    move-result-object v0

    .line 581
    if-eqz v0, :cond_7

    .line 582
    .line 583
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 584
    .line 585
    .line 586
    move-result-object v0

    .line 587
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 588
    .line 589
    goto :goto_2

    .line 590
    :cond_7
    move-object v0, v5

    .line 591
    :goto_2
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 592
    .line 593
    if-eqz v1, :cond_8

    .line 594
    .line 595
    check-cast v0, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 596
    .line 597
    goto :goto_3

    .line 598
    :cond_8
    move-object v0, v5

    .line 599
    :goto_3
    if-eqz v0, :cond_d

    .line 600
    .line 601
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 602
    .line 603
    .line 604
    move-result-object v1

    .line 605
    invoke-virtual {v3, v1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->setSocialProfile(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V

    .line 606
    .line 607
    .line 608
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 609
    .line 610
    .line 611
    move-result-object v1

    .line 612
    if-eqz v1, :cond_9

    .line 613
    .line 614
    goto :goto_4

    .line 615
    :cond_9
    const/4 v4, 0x0

    .line 616
    :goto_4
    invoke-static {v4}, Lja/T0;->l(Z)V

    .line 617
    .line 618
    .line 619
    if-nez v4, :cond_a

    .line 620
    .line 621
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getTAG$cp()Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    invoke-virtual {v3, v5, v5}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->proceedWithSession(Ljava/lang/String;Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    goto :goto_6

    .line 628
    :cond_a
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getTAG$cp()Ljava/lang/String;

    .line 629
    .line 630
    .line 631
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 632
    .line 633
    .line 634
    move-result-object v0

    .line 635
    if-eqz v0, :cond_b

    .line 636
    .line 637
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v0

    .line 641
    goto :goto_5

    .line 642
    :cond_b
    move-object v0, v5

    .line 643
    :goto_5
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 644
    .line 645
    .line 646
    move-result-object v1

    .line 647
    if-eqz v1, :cond_c

    .line 648
    .line 649
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v5

    .line 653
    :cond_c
    invoke-virtual {v3, v0, v5}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->proceedWithSession(Ljava/lang/String;Ljava/lang/String;)V

    .line 654
    .line 655
    .line 656
    goto :goto_6

    .line 657
    :cond_d
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getTAG$cp()Ljava/lang/String;

    .line 658
    .line 659
    .line 660
    invoke-virtual {v3, v5, v5}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->proceedWithSession(Ljava/lang/String;Ljava/lang/String;)V

    .line 661
    .line 662
    .line 663
    goto :goto_6

    .line 664
    :cond_e
    new-instance v1, Ljava/lang/Exception;

    .line 665
    .line 666
    new-instance v2, Ljava/lang/StringBuilder;

    .line 667
    .line 668
    const-string v4, " Social Profile not created. Response: "

    .line 669
    .line 670
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 671
    .line 672
    .line 673
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 674
    .line 675
    .line 676
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 677
    .line 678
    .line 679
    move-result-object v0

    .line 680
    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 681
    .line 682
    .line 683
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getTAG$cp()Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    invoke-virtual {v3, v5, v5}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->proceedWithSession(Ljava/lang/String;Ljava/lang/String;)V

    .line 690
    .line 691
    .line 692
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 693
    .line 694
    return-object v0
.end method
