.class public final synthetic LU5/e;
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
    iput p2, p0, LU5/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/e;->b:Ljava/lang/Object;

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
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LU5/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LU5/e;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 11
    .line 12
    check-cast p1, Ljava/util/List;

    .line 13
    .line 14
    invoke-static {v2, p1}, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;->d(Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;Ljava/util/List;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 20
    .line 21
    sget p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 22
    .line 23
    const-string p0, "$this$DisposableEffect"

    .line 24
    .line 25
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast v2, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->showUpsell()V

    .line 31
    .line 32
    .line 33
    new-instance p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$c;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_1
    check-cast p1, LO1/l;

    .line 40
    .line 41
    iget-wide p0, p1, LO1/l;->a:J

    .line 42
    .line 43
    const/16 v0, 0x20

    .line 44
    .line 45
    shr-long/2addr p0, v0

    .line 46
    long-to-int p0, p0

    .line 47
    check-cast v2, Lz0/r0;

    .line 48
    .line 49
    invoke-interface {v2, p0}, Lz0/r0;->f(I)V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_2
    check-cast p1, Lm1/A;

    .line 56
    .line 57
    check-cast v2, Lz0/t0;

    .line 58
    .line 59
    invoke-interface {v2, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_3
    check-cast p1, Ljava/lang/Integer;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    check-cast v2, Ljava/util/List;

    .line 72
    .line 73
    invoke-interface {v2, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    check-cast p0, Lcom/apple/android/music/ui/modal/Z;

    .line 78
    .line 79
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/Z;->a:Ljava/lang/String;

    .line 80
    .line 81
    return-object p0

    .line 82
    :pswitch_4
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 83
    .line 84
    sget-object p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 85
    .line 86
    const-string p0, "storeConfig"

    .line 87
    .line 88
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    check-cast v2, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 92
    .line 93
    invoke-virtual {v2}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->t1()Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/search2/SearchLandingViewModel;->getLandingSearchItems()V

    .line 98
    .line 99
    .line 100
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_5
    check-cast p1, Ljava/lang/Throwable;

    .line 104
    .line 105
    check-cast v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 106
    .line 107
    iput-object v1, v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->Z:LNj/J0;

    .line 108
    .line 109
    if-nez p1, :cond_0

    .line 110
    .line 111
    new-instance p0, Landroid/os/Handler;

    .line 112
    .line 113
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 118
    .line 119
    .line 120
    new-instance p1, LF6/d;

    .line 121
    .line 122
    invoke-direct {p1, v2, v0}, LF6/d;-><init>(Ljava/lang/Object;I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0

    .line 135
    :pswitch_6
    check-cast p1, Ljava/lang/String;

    .line 136
    .line 137
    const-string p0, "js"

    .line 138
    .line 139
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    check-cast v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 143
    .line 144
    iget-object p0, v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 145
    .line 146
    if-eqz p0, :cond_1

    .line 147
    .line 148
    invoke-virtual {p0, p1, v1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 149
    .line 150
    .line 151
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 152
    .line 153
    return-object p0

    .line 154
    :pswitch_7
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 155
    .line 156
    check-cast p1, Lkotlin/Unit;

    .line 157
    .line 158
    invoke-static {v2, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->b(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;Lkotlin/Unit;)Landroidx/lifecycle/H;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :pswitch_8
    check-cast p1, Ljava/lang/Integer;

    .line 164
    .line 165
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;

    .line 166
    .line 167
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getManageCollabLiveData()Landroidx/lifecycle/H;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    check-cast p0, Lr9/c;

    .line 180
    .line 181
    if-eqz p0, :cond_2

    .line 182
    .line 183
    iget-object v1, p0, Lr9/c;->a:Ljava/util/ArrayList;

    .line 184
    .line 185
    :cond_2
    if-eqz v1, :cond_3

    .line 186
    .line 187
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 188
    .line 189
    .line 190
    :cond_3
    if-eqz v1, :cond_4

    .line 191
    .line 192
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 196
    .line 197
    .line 198
    move-result p0

    .line 199
    invoke-interface {v1, p0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 204
    .line 205
    :cond_4
    if-eqz v1, :cond_5

    .line 206
    .line 207
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 208
    .line 209
    .line 210
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->a:Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

    .line 211
    .line 212
    if-eqz p0, :cond_5

    .line 213
    .line 214
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getManageCollabLiveData()Landroidx/lifecycle/H;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    invoke-virtual {p0, v0, v1}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    :cond_5
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->a:Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

    .line 238
    .line 239
    if-eqz p0, :cond_6

    .line 240
    .line 241
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 245
    .line 246
    .line 247
    move-result p1

    .line 248
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->notifyModelChanged(I)V

    .line 249
    .line 250
    .line 251
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 252
    .line 253
    return-object p0

    .line 254
    :pswitch_9
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 255
    .line 256
    sget p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 257
    .line 258
    const-string p0, "it"

    .line 259
    .line 260
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    check-cast v2, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 264
    .line 265
    invoke-virtual {v2}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    invoke-virtual {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->refreshFamilyMemberDetails()V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v2}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 273
    .line 274
    .line 275
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 276
    .line 277
    return-object p0

    .line 278
    :pswitch_a
    check-cast v2, Ljava/lang/String;

    .line 279
    .line 280
    check-cast p1, Lo5/a;

    .line 281
    .line 282
    const-string p0, "_connection"

    .line 283
    .line 284
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    const-string p0, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)"

    .line 288
    .line 289
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    :try_start_0
    invoke-interface {p0, v0, v2}, Lo5/c;->J(ILjava/lang/String;)V

    .line 294
    .line 295
    .line 296
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 297
    .line 298
    .line 299
    move-result p1

    .line 300
    const/4 v1, 0x0

    .line 301
    if-eqz p1, :cond_8

    .line 302
    .line 303
    invoke-interface {p0, v1}, Lo5/c;->n0(I)J

    .line 304
    .line 305
    .line 306
    move-result-wide v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 307
    long-to-int p1, v2

    .line 308
    if-eqz p1, :cond_7

    .line 309
    .line 310
    goto :goto_1

    .line 311
    :cond_7
    move v0, v1

    .line 312
    :goto_1
    move v1, v0

    .line 313
    goto :goto_2

    .line 314
    :catchall_0
    move-exception p1

    .line 315
    goto :goto_3

    .line 316
    :cond_8
    :goto_2
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 317
    .line 318
    .line 319
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 320
    .line 321
    .line 322
    move-result-object p0

    .line 323
    return-object p0

    .line 324
    :goto_3
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 325
    .line 326
    .line 327
    throw p1

    .line 328
    nop

    .line 329
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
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
