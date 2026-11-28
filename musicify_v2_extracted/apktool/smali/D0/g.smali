.class public final synthetic LD0/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LD0/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LD0/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LD0/g;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LD0/g;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Lm1/y0$a;

    .line 12
    .line 13
    check-cast v3, Lm1/y0;

    .line 14
    .line 15
    invoke-static {p1, v3, v2, v2}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_0
    check-cast p1, Lm1/y0$a;

    .line 22
    .line 23
    check-cast v3, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    move v0, v2

    .line 30
    :goto_0
    if-ge v0, p0, :cond_0

    .line 31
    .line 32
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    check-cast v4, Lm1/y0;

    .line 37
    .line 38
    invoke-static {p1, v4, v2, v2}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 39
    .line 40
    .line 41
    add-int/2addr v0, v1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_1
    check-cast p1, Lz0/S;

    .line 47
    .line 48
    const-string p0, "$this$DisposableEffect"

    .line 49
    .line 50
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    check-cast v3, Lla/d;

    .line 54
    .line 55
    iget-object p0, v3, Lla/d;->b:LI/Q;

    .line 56
    .line 57
    invoke-virtual {p0}, LI/Q;->invoke()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    new-instance p0, Lla/F;

    .line 61
    .line 62
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    return-object p0

    .line 66
    :pswitch_2
    check-cast p1, Ljava/util/List;

    .line 67
    .line 68
    check-cast v3, Ll0/b1;

    .line 69
    .line 70
    iget-object p0, v3, Ll0/b1;->T:Ll0/l1;

    .line 71
    .line 72
    invoke-virtual {p0}, Ll0/l1;->c()Lz1/Q;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_1

    .line 77
    .line 78
    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    :cond_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :pswitch_3
    check-cast p1, Ljava/lang/Throwable;

    .line 88
    .line 89
    check-cast v3, LNj/r0;

    .line 90
    .line 91
    invoke-interface {v3, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 92
    .line 93
    .line 94
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 95
    .line 96
    return-object p0

    .line 97
    :pswitch_4
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 98
    .line 99
    sget p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->m0:I

    .line 100
    .line 101
    if-eqz p1, :cond_2

    .line 102
    .line 103
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 104
    .line 105
    .line 106
    :cond_2
    if-eqz p1, :cond_3

    .line 107
    .line 108
    check-cast v3, Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 109
    .line 110
    iget-object p0, v3, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 111
    .line 112
    if-eqz p0, :cond_3

    .line 113
    .line 114
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->onPersistentIdUpdated(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0

    .line 120
    :pswitch_5
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 121
    .line 122
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 123
    .line 124
    .line 125
    move-result-object v12

    .line 126
    if-nez v12, :cond_5

    .line 127
    .line 128
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    :cond_4
    move v1, v2

    .line 132
    goto :goto_2

    .line 133
    :cond_5
    if-eqz p1, :cond_4

    .line 134
    .line 135
    move-object p0, v12

    .line 136
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 137
    .line 138
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    if-eqz p0, :cond_4

    .line 143
    .line 144
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 145
    .line 146
    invoke-virtual {v3, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setPageResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 147
    .line 148
    .line 149
    new-instance v4, LI9/d;

    .line 150
    .line 151
    sget-object v5, LJ9/a$b;->EXISTING:LJ9/a$b;

    .line 152
    .line 153
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 158
    .line 159
    sget-object p1, LUj/q;->a:LOj/e;

    .line 160
    .line 161
    invoke-virtual {p1}, LOj/e;->z0()LOj/e;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-static {p0, p1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-static {p0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPageResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPid()J

    .line 178
    .line 179
    .line 180
    move-result-wide v8

    .line 181
    const/4 v10, 0x0

    .line 182
    const/4 v11, 0x0

    .line 183
    const/16 v13, 0x30

    .line 184
    .line 185
    invoke-direct/range {v4 .. v13}, LI9/d;-><init>(LJ9/a$b;LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;JLcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/ArrayList;Lcom/apple/android/medialibrary/library/MediaLibrary;I)V

    .line 186
    .line 187
    .line 188
    invoke-static {v3, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$setPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LJ9/a;)V

    .line 189
    .line 190
    .line 191
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$get_startEditSessionLiveData$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LJ9/a;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$get_numOfItemsInSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LJ9/a;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    if-eqz p1, :cond_6

    .line 211
    .line 212
    invoke-interface {p1}, LJ9/a;->numOfItems()I

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    goto :goto_1

    .line 217
    :cond_6
    move p1, v2

    .line 218
    :goto_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    const/4 p0, 0x3

    .line 226
    invoke-static {v3, v2, v2, p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updateEditStateOnQueryProcessingEvent$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZZILjava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    invoke-static {v3, v2, v1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->populateCoversData$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZILjava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    :goto_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    return-object p0

    .line 237
    :pswitch_6
    check-cast p1, Ljava/lang/Long;

    .line 238
    .line 239
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 240
    .line 241
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 242
    .line 243
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->L1()V

    .line 244
    .line 245
    .line 246
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 247
    .line 248
    return-object p0

    .line 249
    :pswitch_7
    check-cast p1, Ljava/lang/Boolean;

    .line 250
    .line 251
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 252
    .line 253
    .line 254
    sget p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->f:I

    .line 255
    .line 256
    check-cast v3, Lz0/t0;

    .line 257
    .line 258
    invoke-interface {v3, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 262
    .line 263
    return-object p0

    .line 264
    :pswitch_8
    check-cast v3, Ljava/lang/String;

    .line 265
    .line 266
    check-cast p1, Lo5/a;

    .line 267
    .line 268
    const-string p0, "_connection"

    .line 269
    .line 270
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    const-string p0, "SELECT name FROM workname WHERE work_spec_id=?"

    .line 274
    .line 275
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    :try_start_0
    invoke-interface {p0, v1, v3}, Lo5/c;->J(ILjava/lang/String;)V

    .line 280
    .line 281
    .line 282
    new-instance p1, Ljava/util/ArrayList;

    .line 283
    .line 284
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 285
    .line 286
    .line 287
    :goto_3
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    if-eqz v0, :cond_7

    .line 292
    .line 293
    invoke-interface {p0, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 298
    .line 299
    .line 300
    goto :goto_3

    .line 301
    :catchall_0
    move-exception v0

    .line 302
    move-object p1, v0

    .line 303
    goto :goto_4

    .line 304
    :cond_7
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 305
    .line 306
    .line 307
    return-object p1

    .line 308
    :goto_4
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 309
    .line 310
    .line 311
    throw p1

    .line 312
    :pswitch_9
    check-cast v3, Ljava/util/Collection;

    .line 313
    .line 314
    invoke-interface {v3, p1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result p0

    .line 318
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 319
    .line 320
    .line 321
    move-result-object p0

    .line 322
    return-object p0

    .line 323
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
