.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->loadEditProfile()V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$loadEditProfile$1"
    f = "SocialProfileEditViewModel.kt"
    l = {
        0x84,
        0x87,
        0x99
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/storeapi/model/UserProfile;

.field public b:Ljava/util/ArrayList;

.field public c:I

.field public final synthetic d:Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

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
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x1

    .line 4
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 5
    .line 6
    iget v0, v1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->c:I

    .line 7
    .line 8
    iget-object v4, v1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 9
    .line 10
    const/4 v6, 0x3

    .line 11
    const/4 v7, 0x2

    .line 12
    const-string v8, ""

    .line 13
    .line 14
    if-eqz v0, :cond_4

    .line 15
    .line 16
    if-eq v0, v2, :cond_3

    .line 17
    .line 18
    if-eq v0, v7, :cond_1

    .line 19
    .line 20
    if-ne v0, v6, :cond_0

    .line 21
    .line 22
    iget-object v0, v1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->b:Ljava/util/ArrayList;

    .line 23
    .line 24
    iget-object v1, v1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 25
    .line 26
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    move-object v14, v0

    .line 30
    move-object/from16 v0, p1

    .line 31
    .line 32
    goto/16 :goto_e

    .line 33
    .line 34
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    .line 38
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v0

    .line 42
    :cond_1
    iget-object v0, v1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 43
    .line 44
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    move-object/from16 v7, p1

    .line 48
    .line 49
    :cond_2
    move-object v10, v0

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    move-object/from16 v0, p1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_4
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 69
    .line 70
    .line 71
    move-result-wide v10

    .line 72
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 73
    .line 74
    .line 75
    iput v2, v1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->c:I

    .line 76
    .line 77
    invoke-static {v10, v11, v1}, Lzb/q;->a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-ne v0, v3, :cond_5

    .line 82
    .line 83
    goto/16 :goto_d

    .line 84
    .line 85
    :cond_5
    :goto_0
    check-cast v0, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 86
    .line 87
    invoke-static {v0}, LXa/q;->a(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 88
    .line 89
    .line 90
    sget-object v10, Lkb/f;->a:Lcom/google/gson/Gson;

    .line 91
    .line 92
    new-instance v10, Lkb/d;

    .line 93
    .line 94
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 95
    .line 96
    .line 97
    new-instance v11, LMh/a;

    .line 98
    .line 99
    invoke-direct {v11, v10}, LMh/a;-><init>(Lzh/p;)V

    .line 100
    .line 101
    .line 102
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 103
    .line 104
    .line 105
    move-result-object v10

    .line 106
    invoke-virtual {v11, v10}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    iput-object v0, v1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 111
    .line 112
    iput v7, v1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->c:I

    .line 113
    .line 114
    invoke-static {v10, v1}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    if-ne v7, v3, :cond_2

    .line 119
    .line 120
    goto/16 :goto_d

    .line 121
    .line 122
    :goto_1
    check-cast v7, Lcom/apple/android/music/model/SocialPlaylistResponse;

    .line 123
    .line 124
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 125
    .line 126
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseStorePlatformResponse;->getContentItems()Ljava/util/Map;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    sget-object v11, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 134
    .line 135
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 136
    .line 137
    .line 138
    move-result-object v11

    .line 139
    if-eqz v11, :cond_f

    .line 140
    .line 141
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 142
    .line 143
    .line 144
    move-result-object v11

    .line 145
    check-cast v11, Lcom/apple/android/medialibrary/library/a;

    .line 146
    .line 147
    invoke-virtual {v11}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 148
    .line 149
    .line 150
    move-result v11

    .line 151
    if-nez v11, :cond_6

    .line 152
    .line 153
    goto/16 :goto_7

    .line 154
    .line 155
    :cond_6
    new-instance v11, LF/a;

    .line 156
    .line 157
    invoke-direct {v11}, LF/a;-><init>()V

    .line 158
    .line 159
    .line 160
    new-instance v12, Ljava/util/ArrayList;

    .line 161
    .line 162
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 163
    .line 164
    .line 165
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 166
    .line 167
    .line 168
    move-result-object v13

    .line 169
    invoke-interface {v13}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 170
    .line 171
    .line 172
    move-result-object v13

    .line 173
    const/4 v14, 0x0

    .line 174
    :goto_2
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 175
    .line 176
    .line 177
    move-result v15

    .line 178
    if-eqz v15, :cond_c

    .line 179
    .line 180
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v15

    .line 184
    check-cast v15, Ljava/lang/String;

    .line 185
    .line 186
    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v15

    .line 190
    check-cast v15, Lcom/apple/android/music/model/CollectionItemView;

    .line 191
    .line 192
    invoke-interface {v15}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    const/4 v9, 0x4

    .line 197
    if-ne v5, v9, :cond_a

    .line 198
    .line 199
    invoke-interface {v15}, Lcom/apple/android/music/model/CollectionItemView;->getFormerIds()[Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    if-eqz v5, :cond_7

    .line 204
    .line 205
    array-length v9, v5

    .line 206
    if-lez v9, :cond_7

    .line 207
    .line 208
    const/4 v9, 0x0

    .line 209
    :goto_3
    array-length v6, v5

    .line 210
    if-ge v9, v6, :cond_7

    .line 211
    .line 212
    aget-object v6, v5, v9

    .line 213
    .line 214
    move/from16 v16, v2

    .line 215
    .line 216
    invoke-interface {v15}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-virtual {v11, v6, v2}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    aget-object v2, v5, v9

    .line 224
    .line 225
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    add-int/lit8 v9, v9, 0x1

    .line 229
    .line 230
    move/from16 v2, v16

    .line 231
    .line 232
    goto :goto_3

    .line 233
    :cond_7
    move/from16 v16, v2

    .line 234
    .line 235
    instance-of v2, v15, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 236
    .line 237
    if-eqz v2, :cond_9

    .line 238
    .line 239
    check-cast v15, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 240
    .line 241
    invoke-virtual {v15}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    if-eqz v2, :cond_8

    .line 246
    .line 247
    invoke-virtual {v15}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    goto :goto_4

    .line 255
    :cond_8
    invoke-virtual {v15}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getLibraryPlaylistId()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    if-eqz v2, :cond_b

    .line 260
    .line 261
    invoke-virtual {v15}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getLibraryPlaylistId()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move/from16 v14, v16

    .line 269
    .line 270
    goto :goto_4

    .line 271
    :cond_9
    invoke-interface {v15}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    goto :goto_4

    .line 279
    :cond_a
    move/from16 v16, v2

    .line 280
    .line 281
    :cond_b
    :goto_4
    move/from16 v2, v16

    .line 282
    .line 283
    const/4 v6, 0x3

    .line 284
    goto :goto_2

    .line 285
    :cond_c
    move/from16 v16, v2

    .line 286
    .line 287
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    if-nez v2, :cond_f

    .line 292
    .line 293
    new-instance v2, Ljava/util/concurrent/CountDownLatch;

    .line 294
    .line 295
    move/from16 v5, v16

    .line 296
    .line 297
    invoke-direct {v2, v5}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 298
    .line 299
    .line 300
    new-instance v5, Ljava/util/ArrayList;

    .line 301
    .line 302
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v12}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 306
    .line 307
    .line 308
    move-result-object v6

    .line 309
    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 310
    .line 311
    .line 312
    move-result v9

    .line 313
    if-eqz v9, :cond_e

    .line 314
    .line 315
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v9

    .line 319
    check-cast v9, Ljava/lang/String;

    .line 320
    .line 321
    if-eqz v14, :cond_d

    .line 322
    .line 323
    sget-object v12, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 324
    .line 325
    sget-object v13, LM6/d$b;->ID_TYPE_UNIVERSAL_CLOUD_ID:LM6/d$b;

    .line 326
    .line 327
    new-instance v15, LM6/d;

    .line 328
    .line 329
    invoke-direct {v15, v12, v13, v9}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    goto :goto_6

    .line 333
    :cond_d
    sget-object v12, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 334
    .line 335
    sget-object v13, LM6/d$b;->ID_TYPE_STORE_CLOUD_ID:LM6/d$b;

    .line 336
    .line 337
    new-instance v15, LM6/d;

    .line 338
    .line 339
    invoke-direct {v15, v12, v13, v9}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    :goto_6
    invoke-virtual {v5, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    goto :goto_5

    .line 346
    :cond_e
    sget-object v6, LFh/a;->e:LFh/a$j;

    .line 347
    .line 348
    new-instance v9, LN6/i$a;

    .line 349
    .line 350
    invoke-direct {v9}, LN6/i$a;-><init>()V

    .line 351
    .line 352
    .line 353
    const/4 v12, 0x1

    .line 354
    iput-boolean v12, v9, LN6/h$a;->f:Z

    .line 355
    .line 356
    iput-boolean v14, v9, LN6/i$a;->n:Z

    .line 357
    .line 358
    invoke-virtual {v9}, LN6/i$a;->a()LN6/g;

    .line 359
    .line 360
    .line 361
    move-result-object v9

    .line 362
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 363
    .line 364
    .line 365
    move-result-object v12

    .line 366
    check-cast v12, Lcom/apple/android/medialibrary/library/a;

    .line 367
    .line 368
    invoke-virtual {v12, v5, v9}, Lcom/apple/android/medialibrary/library/a;->D(Ljava/util/List;LN6/g;)Lzh/m;

    .line 369
    .line 370
    .line 371
    move-result-object v5

    .line 372
    new-instance v9, Le8/a;

    .line 373
    .line 374
    invoke-direct {v9, v14, v11, v0, v2}, Le8/a;-><init>(ZLF/a;Ljava/util/Map;Ljava/util/concurrent/CountDownLatch;)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v5, v9, v6}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 378
    .line 379
    .line 380
    :try_start_0
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 381
    .line 382
    const-wide/16 v5, 0xa

    .line 383
    .line 384
    invoke-virtual {v2, v5, v6, v0}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 385
    .line 386
    .line 387
    goto :goto_7

    .line 388
    :catch_0
    move-exception v0

    .line 389
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 390
    .line 391
    .line 392
    :cond_f
    :goto_7
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseStorePlatformResponse;->getContentItems()Ljava/util/Map;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    invoke-virtual {v7}, Lcom/apple/android/music/model/SocialPlaylistResponse;->getItemIds()Ljava/util/List;

    .line 397
    .line 398
    .line 399
    move-result-object v2

    .line 400
    if-nez v2, :cond_10

    .line 401
    .line 402
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 403
    .line 404
    :cond_10
    check-cast v2, Ljava/lang/Iterable;

    .line 405
    .line 406
    new-instance v5, Ljava/util/ArrayList;

    .line 407
    .line 408
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 409
    .line 410
    .line 411
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 412
    .line 413
    .line 414
    move-result-object v2

    .line 415
    :cond_11
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 416
    .line 417
    .line 418
    move-result v6

    .line 419
    if-eqz v6, :cond_16

    .line 420
    .line 421
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v6

    .line 425
    check-cast v6, Ljava/lang/String;

    .line 426
    .line 427
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v7

    .line 431
    instance-of v9, v7, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 432
    .line 433
    if-eqz v9, :cond_12

    .line 434
    .line 435
    check-cast v7, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 436
    .line 437
    goto :goto_9

    .line 438
    :cond_12
    const/4 v7, 0x0

    .line 439
    :goto_9
    if-eqz v7, :cond_15

    .line 440
    .line 441
    new-instance v17, Ldb/a;

    .line 442
    .line 443
    invoke-virtual {v7}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getLibraryPlaylistId()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v9

    .line 447
    if-nez v9, :cond_13

    .line 448
    .line 449
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v9

    .line 453
    if-nez v9, :cond_13

    .line 454
    .line 455
    move-object/from16 v18, v6

    .line 456
    .line 457
    goto :goto_a

    .line 458
    :cond_13
    move-object/from16 v18, v9

    .line 459
    .line 460
    :goto_a
    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v6

    .line 467
    if-nez v6, :cond_14

    .line 468
    .line 469
    move-object/from16 v19, v8

    .line 470
    .line 471
    goto :goto_b

    .line 472
    :cond_14
    move-object/from16 v19, v6

    .line 473
    .line 474
    :goto_b
    invoke-virtual {v7}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getSubTitle()Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v20

    .line 478
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v22

    .line 482
    invoke-virtual {v7}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSharedPlaylist()Z

    .line 483
    .line 484
    .line 485
    move-result v21

    .line 486
    invoke-direct/range {v17 .. v22}, Ldb/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    .line 487
    .line 488
    .line 489
    move-object/from16 v6, v17

    .line 490
    .line 491
    goto :goto_c

    .line 492
    :cond_15
    const/4 v6, 0x0

    .line 493
    :goto_c
    if-eqz v6, :cond_11

    .line 494
    .line 495
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 496
    .line 497
    .line 498
    goto :goto_8

    .line 499
    :cond_16
    invoke-static {v4}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->access$getSocialHelper$p(Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;)LXa/c;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 504
    .line 505
    .line 506
    new-instance v0, Lkb/w;

    .line 507
    .line 508
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 509
    .line 510
    .line 511
    new-instance v2, LMh/a;

    .line 512
    .line 513
    invoke-direct {v2, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 514
    .line 515
    .line 516
    iput-object v10, v1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 517
    .line 518
    iput-object v5, v1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->b:Ljava/util/ArrayList;

    .line 519
    .line 520
    const/4 v6, 0x3

    .line 521
    iput v6, v1, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$d;->c:I

    .line 522
    .line 523
    invoke-static {v2, v1}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    if-ne v0, v3, :cond_17

    .line 528
    .line 529
    :goto_d
    return-object v3

    .line 530
    :cond_17
    move-object v14, v5

    .line 531
    move-object v1, v10

    .line 532
    :goto_e
    const-string v2, "toSuspendable(...)"

    .line 533
    .line 534
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 535
    .line 536
    .line 537
    check-cast v0, Lcom/apple/android/music/model/SocialProfileAdditionalSettingsResponse;

    .line 538
    .line 539
    iget-object v0, v0, Lcom/apple/android/music/model/SocialProfileAdditionalSettingsResponse;->additionalSettings:Lcom/apple/android/music/model/SocialProfileAdditionalSettings;

    .line 540
    .line 541
    if-eqz v0, :cond_19

    .line 542
    .line 543
    iget-boolean v0, v0, Lcom/apple/android/music/model/SocialProfileAdditionalSettings;->hideListeningTo:Z

    .line 544
    .line 545
    const/4 v5, 0x1

    .line 546
    if-ne v0, v5, :cond_18

    .line 547
    .line 548
    move v0, v5

    .line 549
    goto :goto_10

    .line 550
    :cond_18
    :goto_f
    const/4 v0, 0x0

    .line 551
    goto :goto_10

    .line 552
    :cond_19
    const/4 v5, 0x1

    .line 553
    goto :goto_f

    .line 554
    :goto_10
    if-eqz v1, :cond_1a

    .line 555
    .line 556
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->isPrivate()Z

    .line 557
    .line 558
    .line 559
    move-result v2

    .line 560
    if-ne v2, v5, :cond_1a

    .line 561
    .line 562
    goto :goto_14

    .line 563
    :cond_1a
    invoke-virtual {v4}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 564
    .line 565
    .line 566
    move-result-object v2

    .line 567
    sget-object v3, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 568
    .line 569
    const-string v3, "context"

    .line 570
    .line 571
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 572
    .line 573
    .line 574
    sget-object v2, Lja/b;->a:Lja/b;

    .line 575
    .line 576
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 577
    .line 578
    .line 579
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 580
    .line 581
    .line 582
    move-result-object v3

    .line 583
    const/4 v5, -0x1

    .line 584
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 585
    .line 586
    .line 587
    move-result-object v6

    .line 588
    sget-object v7, Lja/b;->c:LO2/e$a;

    .line 589
    .line 590
    invoke-virtual {v3, v7, v6}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v3

    .line 594
    move-object v6, v3

    .line 595
    check-cast v6, Ljava/lang/Number;

    .line 596
    .line 597
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 598
    .line 599
    .line 600
    move-result v6

    .line 601
    if-ltz v6, :cond_1b

    .line 602
    .line 603
    goto :goto_11

    .line 604
    :cond_1b
    const/4 v3, 0x0

    .line 605
    :goto_11
    check-cast v3, Ljava/lang/Integer;

    .line 606
    .line 607
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 608
    .line 609
    .line 610
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 611
    .line 612
    .line 613
    move-result-object v2

    .line 614
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 615
    .line 616
    .line 617
    move-result-object v5

    .line 618
    sget-object v6, Lja/b;->b:LO2/e$a;

    .line 619
    .line 620
    invoke-virtual {v2, v6, v5}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v2

    .line 624
    move-object v5, v2

    .line 625
    check-cast v5, Ljava/lang/Number;

    .line 626
    .line 627
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 628
    .line 629
    .line 630
    move-result v5

    .line 631
    if-ltz v5, :cond_1c

    .line 632
    .line 633
    goto :goto_12

    .line 634
    :cond_1c
    const/4 v2, 0x0

    .line 635
    :goto_12
    check-cast v2, Ljava/lang/Integer;

    .line 636
    .line 637
    invoke-static {}, Lja/a1;->k()Z

    .line 638
    .line 639
    .line 640
    move-result v5

    .line 641
    sget-object v2, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 642
    .line 643
    const-string v6, "<this>"

    .line 644
    .line 645
    if-eqz v3, :cond_1d

    .line 646
    .line 647
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 648
    .line 649
    .line 650
    move-result v3

    .line 651
    const/16 v7, 0x12

    .line 652
    .line 653
    if-ge v3, v7, :cond_1d

    .line 654
    .line 655
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 656
    .line 657
    .line 658
    const/4 v5, 0x1

    .line 659
    goto :goto_13

    .line 660
    :cond_1d
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 661
    .line 662
    .line 663
    :goto_13
    if-eqz v5, :cond_1e

    .line 664
    .line 665
    :goto_14
    const/4 v13, 0x1

    .line 666
    goto :goto_15

    .line 667
    :cond_1e
    const/4 v13, 0x0

    .line 668
    :goto_15
    invoke-static {v4}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->access$get_editUiState$p(Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 669
    .line 670
    .line 671
    move-result-object v2

    .line 672
    if-eqz v1, :cond_20

    .line 673
    .line 674
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->getName()Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    move-result-object v3

    .line 678
    if-nez v3, :cond_1f

    .line 679
    .line 680
    goto :goto_16

    .line 681
    :cond_1f
    move-object v10, v3

    .line 682
    goto :goto_17

    .line 683
    :cond_20
    :goto_16
    move-object v10, v8

    .line 684
    :goto_17
    if-eqz v1, :cond_22

    .line 685
    .line 686
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->getHandle()Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v3

    .line 690
    if-nez v3, :cond_21

    .line 691
    .line 692
    goto :goto_18

    .line 693
    :cond_21
    move-object v11, v3

    .line 694
    goto :goto_19

    .line 695
    :cond_22
    :goto_18
    move-object v11, v8

    .line 696
    :goto_19
    if-eqz v1, :cond_24

    .line 697
    .line 698
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->getProfileImage()Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 699
    .line 700
    .line 701
    move-result-object v1

    .line 702
    if-eqz v1, :cond_24

    .line 703
    .line 704
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/UserProfileImage;->getUrl()Ljava/lang/String;

    .line 705
    .line 706
    .line 707
    move-result-object v1

    .line 708
    if-eqz v1, :cond_24

    .line 709
    .line 710
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 711
    .line 712
    .line 713
    move-result v3

    .line 714
    if-lez v3, :cond_23

    .line 715
    .line 716
    const/4 v9, 0x1

    .line 717
    goto :goto_1a

    .line 718
    :cond_23
    const/4 v9, 0x0

    .line 719
    :goto_1a
    if-eqz v9, :cond_24

    .line 720
    .line 721
    move-object v12, v1

    .line 722
    :goto_1b
    const/16 v16, 0x1

    .line 723
    .line 724
    goto :goto_1c

    .line 725
    :cond_24
    const/4 v12, 0x0

    .line 726
    goto :goto_1b

    .line 727
    :goto_1c
    xor-int/lit8 v15, v0, 0x1

    .line 728
    .line 729
    new-instance v9, Ldb/b;

    .line 730
    .line 731
    invoke-direct/range {v9 .. v15}, Ldb/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V

    .line 732
    .line 733
    .line 734
    new-instance v0, Lcom/apple/android/music/social/viewmodel/a$c;

    .line 735
    .line 736
    invoke-direct {v0, v9}, Lcom/apple/android/music/social/viewmodel/a$c;-><init>(Ldb/b;)V

    .line 737
    .line 738
    .line 739
    invoke-virtual {v2, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 740
    .line 741
    .line 742
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 743
    .line 744
    return-object v0
.end method
