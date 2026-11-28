.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->loadEditSession()LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LQj/h<",
        "-",
        "Ljava/lang/Boolean;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$loadEditSession$1"
    f = "PlaylistEditViewModel.kt"
    l = {
        0x246,
        0x249,
        0x271,
        0x277
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public b:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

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
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->d:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 5
    .line 6
    iget v3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->c:I

    .line 7
    .line 8
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 9
    .line 10
    const/4 v5, 0x3

    .line 11
    const/4 v6, 0x2

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x1

    .line 14
    if-eqz v3, :cond_3

    .line 15
    .line 16
    if-eq v3, v8, :cond_2

    .line 17
    .line 18
    if-eq v3, v6, :cond_1

    .line 19
    .line 20
    if-eq v3, v5, :cond_1

    .line 21
    .line 22
    if-ne v3, v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :cond_1
    :goto_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto/16 :goto_6

    .line 37
    .line 38
    :cond_2
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 39
    .line 40
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 41
    .line 42
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->d:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v5, LQj/h;

    .line 45
    .line 46
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_2

    .line 50
    .line 51
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->d:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v3, LQj/h;

    .line 57
    .line 58
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    sget-object v9, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 62
    .line 63
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    iget-object v9, v9, Lcom/apple/android/music/AppleMusicApplication;->H:LJ9/a;

    .line 68
    .line 69
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    iget-object v9, v9, Lcom/apple/android/music/AppleMusicApplication;->H:LJ9/a;

    .line 77
    .line 78
    if-eqz v9, :cond_4

    .line 79
    .line 80
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    iget-object v9, v9, Lcom/apple/android/music/AppleMusicApplication;->H:LJ9/a;

    .line 85
    .line 86
    invoke-static {v4, v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$setPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LJ9/a;)V

    .line 87
    .line 88
    .line 89
    :cond_4
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LJ9/a;

    .line 90
    .line 91
    .line 92
    move-result-object v9

    .line 93
    const/4 v10, 0x0

    .line 94
    if-nez v9, :cond_b

    .line 95
    .line 96
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getLaunchMode()Lcom/apple/android/music/utils/w0;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    sget-object v11, Lcom/apple/android/music/utils/w0;->NEW_PLAYLIST:Lcom/apple/android/music/utils/w0;

    .line 101
    .line 102
    if-ne v9, v11, :cond_a

    .line 103
    .line 104
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$createMediaEntityToAdd(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 105
    .line 106
    .line 107
    move-result-object v18

    .line 108
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 109
    .line 110
    .line 111
    move-result-object v20

    .line 112
    if-eqz v20, :cond_7

    .line 113
    .line 114
    move-object/from16 v1, v20

    .line 115
    .line 116
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 117
    .line 118
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_7

    .line 123
    .line 124
    new-instance v12, LI9/d;

    .line 125
    .line 126
    sget-object v13, LJ9/a$b;->NEW:LJ9/a$b;

    .line 127
    .line 128
    invoke-static {v4}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 129
    .line 130
    .line 131
    move-result-object v14

    .line 132
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getParentPid$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)J

    .line 133
    .line 134
    .line 135
    move-result-wide v16

    .line 136
    const/4 v15, 0x0

    .line 137
    const/16 v19, 0x0

    .line 138
    .line 139
    const/16 v21, 0x24

    .line 140
    .line 141
    invoke-direct/range {v12 .. v21}, LI9/d;-><init>(LJ9/a$b;LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;JLcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/ArrayList;Lcom/apple/android/medialibrary/library/MediaLibrary;I)V

    .line 142
    .line 143
    .line 144
    move-object/from16 v9, v18

    .line 145
    .line 146
    move-object/from16 v1, v20

    .line 147
    .line 148
    invoke-static {v4, v12}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$setPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LJ9/a;)V

    .line 149
    .line 150
    .line 151
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$get_startEditSessionLiveData$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LJ9/a;

    .line 156
    .line 157
    .line 158
    move-result-object v12

    .line 159
    invoke-virtual {v11, v12}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$get_numOfItemsInSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;

    .line 163
    .line 164
    .line 165
    move-result-object v11

    .line 166
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LJ9/a;

    .line 167
    .line 168
    .line 169
    move-result-object v12

    .line 170
    if-eqz v12, :cond_5

    .line 171
    .line 172
    invoke-interface {v12}, LJ9/a;->numOfItems()I

    .line 173
    .line 174
    .line 175
    move-result v12

    .line 176
    goto :goto_1

    .line 177
    :cond_5
    move v12, v10

    .line 178
    :goto_1
    new-instance v13, Ljava/lang/Integer;

    .line 179
    .line 180
    invoke-direct {v13, v12}, Ljava/lang/Integer;-><init>(I)V

    .line 181
    .line 182
    .line 183
    invoke-interface {v11, v13}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    invoke-static {v4, v10, v10, v5, v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updateEditStateOnQueryProcessingEvent$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZZILjava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 190
    .line 191
    iput-object v3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->d:Ljava/lang/Object;

    .line 192
    .line 193
    iput-object v9, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 194
    .line 195
    iput-object v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 196
    .line 197
    iput v8, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->c:I

    .line 198
    .line 199
    invoke-interface {v3, v5, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    if-ne v5, v2, :cond_6

    .line 204
    .line 205
    goto/16 :goto_5

    .line 206
    .line 207
    :cond_6
    move-object v5, v3

    .line 208
    move-object v3, v9

    .line 209
    :goto_2
    move-object/from16 v18, v3

    .line 210
    .line 211
    move-object v3, v5

    .line 212
    :goto_3
    move-object/from16 v20, v1

    .line 213
    .line 214
    goto :goto_4

    .line 215
    :cond_7
    move-object/from16 v9, v18

    .line 216
    .line 217
    move-object/from16 v1, v20

    .line 218
    .line 219
    move-object/from16 v18, v9

    .line 220
    .line 221
    goto :goto_3

    .line 222
    :goto_4
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getItemToAddToPlaylist$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Lcom/apple/android/music/model/CollectionItemView;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    if-eqz v1, :cond_8

    .line 227
    .line 228
    if-eqz v18, :cond_9

    .line 229
    .line 230
    :cond_8
    if-nez v20, :cond_c

    .line 231
    .line 232
    :cond_9
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 233
    .line 234
    iput-object v7, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->d:Ljava/lang/Object;

    .line 235
    .line 236
    iput-object v7, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 237
    .line 238
    iput-object v7, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 239
    .line 240
    iput v6, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->c:I

    .line 241
    .line 242
    invoke-interface {v3, v1, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    if-ne v0, v2, :cond_c

    .line 247
    .line 248
    goto :goto_5

    .line 249
    :cond_a
    new-instance v7, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 250
    .line 251
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPid()J

    .line 252
    .line 253
    .line 254
    move-result-wide v11

    .line 255
    invoke-direct {v7, v11, v12}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;-><init>(J)V

    .line 256
    .line 257
    .line 258
    new-instance v9, LN6/f$a;

    .line 259
    .line 260
    invoke-direct {v9}, LN6/f$a;-><init>()V

    .line 261
    .line 262
    .line 263
    iput-boolean v10, v9, LN6/h$a;->f:Z

    .line 264
    .line 265
    iput-boolean v8, v9, LN6/f$a;->r:Z

    .line 266
    .line 267
    new-instance v10, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 268
    .line 269
    invoke-direct {v10}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v10, v7}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 273
    .line 274
    .line 275
    move-result-object v7

    .line 276
    new-instance v10, LN6/f;

    .line 277
    .line 278
    invoke-direct {v10, v9}, LN6/f;-><init>(LN6/f$a;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v7, v10}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 282
    .line 283
    .line 284
    move-result-object v7

    .line 285
    new-instance v9, Ljava/lang/Integer;

    .line 286
    .line 287
    invoke-direct {v9, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 288
    .line 289
    .line 290
    invoke-static {v9}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 291
    .line 292
    .line 293
    move-result-object v6

    .line 294
    invoke-virtual {v7, v6}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    new-instance v7, Ljava/lang/Integer;

    .line 299
    .line 300
    invoke-direct {v7, v8}, Ljava/lang/Integer;-><init>(I)V

    .line 301
    .line 302
    .line 303
    invoke-static {v7}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 304
    .line 305
    .line 306
    move-result-object v7

    .line 307
    invoke-virtual {v6, v7}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 308
    .line 309
    .line 310
    move-result-object v6

    .line 311
    invoke-virtual {v6, v8}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 312
    .line 313
    .line 314
    move-result-object v6

    .line 315
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 316
    .line 317
    .line 318
    move-result-object v6

    .line 319
    sget-object v7, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 320
    .line 321
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 322
    .line 323
    .line 324
    move-result-object v7

    .line 325
    invoke-interface {v7, v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;

    .line 326
    .line 327
    .line 328
    move-result-object v6

    .line 329
    new-instance v7, LD0/g;

    .line 330
    .line 331
    invoke-direct {v7, v4, v1}, LD0/g;-><init>(Ljava/lang/Object;I)V

    .line 332
    .line 333
    .line 334
    invoke-static {v6, v7}, Landroidx/lifecycle/Transformations;->a(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-static {v1}, Landroidx/lifecycle/n;->a(Landroidx/lifecycle/H;)LQj/g;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g$a;

    .line 343
    .line 344
    invoke-direct {v4, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g$a;-><init>(LQj/h;)V

    .line 345
    .line 346
    .line 347
    iput v5, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->c:I

    .line 348
    .line 349
    invoke-interface {v1, v4, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    if-ne v0, v2, :cond_c

    .line 354
    .line 355
    goto :goto_5

    .line 356
    :cond_b
    invoke-static {v4, v10, v8, v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->populateCoversData$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZILjava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 360
    .line 361
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;->c:I

    .line 362
    .line 363
    invoke-interface {v3, v4, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    if-ne v0, v2, :cond_c

    .line 368
    .line 369
    :goto_5
    return-object v2

    .line 370
    :cond_c
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 371
    .line 372
    return-object v0
.end method
