.class public final synthetic LG8/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LC3/w$a;
.implements LJ4/i4$f;
.implements Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;
.implements Lpg/d;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LG8/s;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LG8/s;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 5

    .line 1
    sget v0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 2
    .line 3
    iget-object p0, p0, LG8/s;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 19
    .line 20
    iget-object v1, v1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v1, v2

    .line 24
    :goto_0
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    if-eq v1, v3, :cond_2

    .line 31
    .line 32
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 33
    .line 34
    if-ne v1, v3, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v1, v4

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    :goto_1
    const/4 v1, 0x1

    .line 40
    :goto_2
    if-eqz v0, :cond_3

    .line 41
    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->A1()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 49
    .line 50
    if-eqz p0, :cond_4

    .line 51
    .line 52
    iget-object p0, p0, Lq8/F4;->a0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 53
    .line 54
    invoke-virtual {p0, v4}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_4
    const-string p0, "binding"

    .line 59
    .line 60
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v2
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LG8/s;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LG8/x;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_4

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    instance-of v0, p1, Lcom/apple/android/medialibrary/results/d;

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    check-cast p1, Lcom/apple/android/medialibrary/results/d;

    .line 33
    .line 34
    iget-object v0, p1, Lcom/apple/android/medialibrary/results/d;->f:Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    instance-of v1, v0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 37
    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    iget-object v1, p1, Lcom/apple/android/medialibrary/results/d;->g:Lcom/apple/android/medialibrary/results/l;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    check-cast v0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    :goto_0
    if-ge v0, v2, :cond_1

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    if-eqz v3, :cond_0

    .line 62
    .line 63
    check-cast v3, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 64
    .line 65
    invoke-virtual {p0, v3}, LG8/x;->w(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/d;->release()V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    const-string v1, "removeDownloadablePlaylist ERROR invalid collection EntityType "

    .line 78
    .line 79
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p0, p1}, LG8/x;->k(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    const-string v1, "removeDownloadablePlaylist ERROR invalid collection results type "

    .line 96
    .line 97
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p0, p1}, LG8/x;->k(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_4
    const-string p1, "removeDownloadablePlaylist ERROR DB is not open"

    .line 112
    .line 113
    invoke-virtual {p0, p1}, LG8/x;->k(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    return-void
.end method

.method public c(Lpg/v;)Ljava/lang/Object;
    .locals 55

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    sget v4, Lcom/google/firebase/crashlytics/CrashlyticsRegistrar;->d:I

    .line 4
    .line 5
    move-object/from16 v4, p0

    .line 6
    .line 7
    iget-object v4, v4, LG8/s;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v4, Lcom/google/firebase/crashlytics/CrashlyticsRegistrar;

    .line 10
    .line 11
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    sget-object v5, Lwg/i;->d:Lwg/i$a;

    .line 15
    .line 16
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 20
    .line 21
    .line 22
    move-result-wide v5

    .line 23
    const-class v7, Lkg/f;

    .line 24
    .line 25
    invoke-virtual {v0, v7}, Lpg/v;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    move-object v9, v7

    .line 30
    check-cast v9, Lkg/f;

    .line 31
    .line 32
    const-class v7, LQg/g;

    .line 33
    .line 34
    invoke-virtual {v0, v7}, Lpg/v;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    check-cast v7, LQg/g;

    .line 39
    .line 40
    const-class v8, Lsg/a;

    .line 41
    .line 42
    invoke-virtual {v0, v8}, Lpg/v;->h(Ljava/lang/Class;)LPg/a;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    const-class v10, Lmg/a;

    .line 47
    .line 48
    invoke-virtual {v0, v10}, Lpg/v;->h(Ljava/lang/Class;)LPg/a;

    .line 49
    .line 50
    .line 51
    move-result-object v10

    .line 52
    const-class v11, LYg/a;

    .line 53
    .line 54
    invoke-virtual {v0, v11}, Lpg/v;->h(Ljava/lang/Class;)LPg/a;

    .line 55
    .line 56
    .line 57
    move-result-object v11

    .line 58
    iget-object v12, v4, Lcom/google/firebase/crashlytics/CrashlyticsRegistrar;->a:Lpg/u;

    .line 59
    .line 60
    invoke-virtual {v0, v12}, Lpg/v;->e(Lpg/u;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v12

    .line 64
    check-cast v12, Ljava/util/concurrent/ExecutorService;

    .line 65
    .line 66
    iget-object v13, v4, Lcom/google/firebase/crashlytics/CrashlyticsRegistrar;->b:Lpg/u;

    .line 67
    .line 68
    invoke-virtual {v0, v13}, Lpg/v;->e(Lpg/u;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v13

    .line 72
    check-cast v13, Ljava/util/concurrent/ExecutorService;

    .line 73
    .line 74
    iget-object v4, v4, Lcom/google/firebase/crashlytics/CrashlyticsRegistrar;->c:Lpg/u;

    .line 75
    .line 76
    invoke-virtual {v0, v4}, Lpg/v;->e(Lpg/u;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Ljava/util/concurrent/ExecutorService;

    .line 81
    .line 82
    invoke-virtual {v9}, Lkg/f;->a()V

    .line 83
    .line 84
    .line 85
    iget-object v4, v9, Lkg/f;->a:Landroid/content/Context;

    .line 86
    .line 87
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v14

    .line 91
    new-instance v15, Lwg/i;

    .line 92
    .line 93
    invoke-direct {v15, v12, v13}, Lwg/i;-><init>(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;)V

    .line 94
    .line 95
    .line 96
    move-object/from16 v18, v15

    .line 97
    .line 98
    new-instance v15, LBg/g;

    .line 99
    .line 100
    invoke-direct {v15, v4}, LBg/g;-><init>(Landroid/content/Context;)V

    .line 101
    .line 102
    .line 103
    new-instance v12, Lvg/E;

    .line 104
    .line 105
    invoke-direct {v12, v9}, Lvg/E;-><init>(Lkg/f;)V

    .line 106
    .line 107
    .line 108
    new-instance v13, Lvg/K;

    .line 109
    .line 110
    invoke-direct {v13, v4, v14, v7, v12}, Lvg/K;-><init>(Landroid/content/Context;Ljava/lang/String;LQg/g;Lvg/E;)V

    .line 111
    .line 112
    .line 113
    new-instance v7, Lsg/c;

    .line 114
    .line 115
    invoke-direct {v7, v8}, Lsg/c;-><init>(LPg/a;)V

    .line 116
    .line 117
    .line 118
    new-instance v8, Lrg/a;

    .line 119
    .line 120
    invoke-direct {v8, v10}, Lrg/a;-><init>(LPg/a;)V

    .line 121
    .line 122
    .line 123
    new-instance v10, Lvg/l;

    .line 124
    .line 125
    invoke-direct {v10, v12, v15}, Lvg/l;-><init>(Lvg/E;LBg/g;)V

    .line 126
    .line 127
    .line 128
    sget-object v14, Lah/a;->a:Lah/a;

    .line 129
    .line 130
    sget-object v14, Lah/c$a;->CRASHLYTICS:Lah/c$a;

    .line 131
    .line 132
    sget-object v16, Lah/a;->a:Lah/a;

    .line 133
    .line 134
    const/16 v29, 0x1

    .line 135
    .line 136
    invoke-static {v14}, Lah/a;->a(Lah/c$a;)Lah/a$a;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    iget-object v1, v3, Lah/a$a;->b:Lvg/l;

    .line 141
    .line 142
    const/4 v2, 0x0

    .line 143
    if-eqz v1, :cond_0

    .line 144
    .line 145
    invoke-static {v14}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_0
    iput-object v10, v3, Lah/a$a;->b:Lvg/l;

    .line 150
    .line 151
    invoke-static {v14}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    iget-object v1, v3, Lah/a$a;->a:LZj/c;

    .line 155
    .line 156
    invoke-virtual {v1, v2}, LZj/c;->b(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    :goto_0
    new-instance v1, Lsg/h;

    .line 160
    .line 161
    invoke-direct {v1, v11}, Lsg/h;-><init>(LPg/a;)V

    .line 162
    .line 163
    .line 164
    new-instance v3, Lvg/z;

    .line 165
    .line 166
    move-object/from16 v24, v13

    .line 167
    .line 168
    new-instance v13, LG8/p;

    .line 169
    .line 170
    const/16 v11, 0x9

    .line 171
    .line 172
    invoke-direct {v13, v8, v11}, LG8/p;-><init>(Ljava/lang/Object;I)V

    .line 173
    .line 174
    .line 175
    new-instance v14, LJ4/P0;

    .line 176
    .line 177
    const/4 v11, 0x5

    .line 178
    invoke-direct {v14, v8, v11}, LJ4/P0;-><init>(Ljava/lang/Object;I)V

    .line 179
    .line 180
    .line 181
    move-object/from16 v17, v1

    .line 182
    .line 183
    move-object v8, v3

    .line 184
    move-object v11, v7

    .line 185
    move-object/from16 v16, v10

    .line 186
    .line 187
    move-object/from16 v10, v24

    .line 188
    .line 189
    invoke-direct/range {v8 .. v18}, Lvg/z;-><init>(Lkg/f;Lvg/K;Lsg/c;Lvg/E;LG8/p;LJ4/P0;LBg/g;Lvg/l;Lsg/h;Lwg/i;)V

    .line 190
    .line 191
    .line 192
    move-object/from16 v24, v10

    .line 193
    .line 194
    move-object/from16 v1, v18

    .line 195
    .line 196
    iget-object v3, v8, Lvg/z;->p:Lwg/i;

    .line 197
    .line 198
    invoke-virtual {v9}, Lkg/f;->a()V

    .line 199
    .line 200
    .line 201
    iget-object v7, v9, Lkg/f;->c:Lkg/g;

    .line 202
    .line 203
    iget-object v7, v7, Lkg/g;->b:Ljava/lang/String;

    .line 204
    .line 205
    const-string v9, "com.google.firebase.crashlytics.mapping_file_id"

    .line 206
    .line 207
    const-string v10, "string"

    .line 208
    .line 209
    invoke-static {v4, v9, v10}, Lvg/h;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    .line 210
    .line 211
    .line 212
    move-result v9

    .line 213
    if-nez v9, :cond_1

    .line 214
    .line 215
    const-string v9, "com.crashlytics.android.build_id"

    .line 216
    .line 217
    invoke-static {v4, v9, v10}, Lvg/h;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    move-result v9

    .line 221
    :cond_1
    if-eqz v9, :cond_2

    .line 222
    .line 223
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 224
    .line 225
    .line 226
    move-result-object v10

    .line 227
    invoke-virtual {v10, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v9

    .line 231
    move-object/from16 v32, v9

    .line 232
    .line 233
    goto :goto_1

    .line 234
    :cond_2
    move-object/from16 v32, v2

    .line 235
    .line 236
    :goto_1
    new-instance v9, Ljava/util/ArrayList;

    .line 237
    .line 238
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 239
    .line 240
    .line 241
    const-string v10, "com.google.firebase.crashlytics.build_ids_lib"

    .line 242
    .line 243
    const-string v11, "array"

    .line 244
    .line 245
    invoke-static {v4, v10, v11}, Lvg/h;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    .line 246
    .line 247
    .line 248
    move-result v10

    .line 249
    const-string v13, "com.google.firebase.crashlytics.build_ids_arch"

    .line 250
    .line 251
    invoke-static {v4, v13, v11}, Lvg/h;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    .line 252
    .line 253
    .line 254
    move-result v13

    .line 255
    const-string v14, "com.google.firebase.crashlytics.build_ids_build_id"

    .line 256
    .line 257
    invoke-static {v4, v14, v11}, Lvg/h;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    .line 258
    .line 259
    .line 260
    move-result v11

    .line 261
    const-string v14, "FirebaseCrashlytics"

    .line 262
    .line 263
    move-object/from16 p0, v2

    .line 264
    .line 265
    if-eqz v10, :cond_3

    .line 266
    .line 267
    if-eqz v13, :cond_3

    .line 268
    .line 269
    if-nez v11, :cond_4

    .line 270
    .line 271
    :cond_3
    move-wide/from16 v39, v5

    .line 272
    .line 273
    move-object/from16 v31, v7

    .line 274
    .line 275
    goto :goto_5

    .line 276
    :cond_4
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    invoke-virtual {v2, v10}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 285
    .line 286
    .line 287
    move-result-object v10

    .line 288
    invoke-virtual {v10, v13}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v10

    .line 292
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 293
    .line 294
    .line 295
    move-result-object v13

    .line 296
    invoke-virtual {v13, v11}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v11

    .line 300
    array-length v13, v2

    .line 301
    move-wide/from16 v39, v5

    .line 302
    .line 303
    array-length v5, v11

    .line 304
    if-ne v13, v5, :cond_5

    .line 305
    .line 306
    array-length v5, v10

    .line 307
    array-length v6, v11

    .line 308
    if-eq v5, v6, :cond_6

    .line 309
    .line 310
    :cond_5
    move-object/from16 v31, v7

    .line 311
    .line 312
    goto :goto_4

    .line 313
    :cond_6
    const/4 v5, 0x0

    .line 314
    :goto_2
    array-length v6, v11

    .line 315
    if-ge v5, v6, :cond_7

    .line 316
    .line 317
    new-instance v6, Lvg/e;

    .line 318
    .line 319
    aget-object v13, v2, v5

    .line 320
    .line 321
    move/from16 v16, v5

    .line 322
    .line 323
    aget-object v5, v10, v16

    .line 324
    .line 325
    move-object/from16 v31, v7

    .line 326
    .line 327
    aget-object v7, v11, v16

    .line 328
    .line 329
    invoke-direct {v6, v13, v5, v7}, Lvg/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    add-int/lit8 v5, v16, 0x1

    .line 336
    .line 337
    move-object/from16 v7, v31

    .line 338
    .line 339
    goto :goto_2

    .line 340
    :cond_7
    move-object/from16 v31, v7

    .line 341
    .line 342
    :goto_3
    const/4 v2, 0x3

    .line 343
    goto :goto_6

    .line 344
    :goto_4
    array-length v2, v2

    .line 345
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    array-length v5, v10

    .line 350
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 351
    .line 352
    .line 353
    move-result-object v5

    .line 354
    array-length v6, v11

    .line 355
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 356
    .line 357
    .line 358
    move-result-object v6

    .line 359
    filled-new-array {v2, v5, v6}, [Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v2

    .line 363
    const-string v5, "Lengths did not match: %d %d %d"

    .line 364
    .line 365
    invoke-static {v5, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    const/4 v2, 0x3

    .line 369
    invoke-static {v14, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 370
    .line 371
    .line 372
    goto :goto_3

    .line 373
    :goto_5
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 374
    .line 375
    .line 376
    move-result-object v2

    .line 377
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 378
    .line 379
    .line 380
    move-result-object v5

    .line 381
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 382
    .line 383
    .line 384
    move-result-object v6

    .line 385
    filled-new-array {v2, v5, v6}, [Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    const-string v5, "Could not find resources: %d %d %d"

    .line 390
    .line 391
    invoke-static {v5, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    const/4 v2, 0x3

    .line 395
    invoke-static {v14, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 396
    .line 397
    .line 398
    :goto_6
    invoke-static {v14, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 399
    .line 400
    .line 401
    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 402
    .line 403
    .line 404
    move-result-object v5

    .line 405
    :goto_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 406
    .line 407
    .line 408
    move-result v6

    .line 409
    if-eqz v6, :cond_8

    .line 410
    .line 411
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object v6

    .line 415
    check-cast v6, Lvg/e;

    .line 416
    .line 417
    iget-object v6, v6, Lvg/e;->a:Ljava/lang/String;

    .line 418
    .line 419
    invoke-static {v14, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 420
    .line 421
    .line 422
    const/4 v2, 0x3

    .line 423
    goto :goto_7

    .line 424
    :cond_8
    new-instance v2, Lsg/d;

    .line 425
    .line 426
    invoke-direct {v2, v4}, Lsg/d;-><init>(Landroid/content/Context;)V

    .line 427
    .line 428
    .line 429
    :try_start_0
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v5

    .line 433
    invoke-virtual/range {v24 .. v24}, Lvg/K;->d()Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v34

    .line 437
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 438
    .line 439
    .line 440
    move-result-object v6

    .line 441
    const/4 v7, 0x0

    .line 442
    invoke-virtual {v6, v5, v7}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 443
    .line 444
    .line 445
    move-result-object v6

    .line 446
    invoke-virtual {v6}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 447
    .line 448
    .line 449
    move-result-wide v10

    .line 450
    invoke-static {v10, v11}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v36

    .line 454
    iget-object v6, v6, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 455
    .line 456
    if-nez v6, :cond_9

    .line 457
    .line 458
    const-string v6, "0.0"

    .line 459
    .line 460
    :cond_9
    move-object/from16 v37, v6

    .line 461
    .line 462
    new-instance v44, Lvg/a;

    .line 463
    .line 464
    move-object/from16 v38, v2

    .line 465
    .line 466
    move-object/from16 v35, v5

    .line 467
    .line 468
    move-object/from16 v33, v9

    .line 469
    .line 470
    move-object/from16 v30, v44

    .line 471
    .line 472
    invoke-direct/range {v30 .. v38}, Lvg/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsg/d;)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_4

    .line 473
    .line 474
    .line 475
    move-object/from16 v7, v30

    .line 476
    .line 477
    move-object/from16 v2, v31

    .line 478
    .line 479
    move-object/from16 v5, v36

    .line 480
    .line 481
    move-object/from16 v6, v37

    .line 482
    .line 483
    const/4 v9, 0x2

    .line 484
    invoke-static {v14, v9}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 485
    .line 486
    .line 487
    new-instance v10, LMf/e;

    .line 488
    .line 489
    move/from16 v11, v29

    .line 490
    .line 491
    invoke-direct {v10, v11}, LMf/e;-><init>(I)V

    .line 492
    .line 493
    .line 494
    invoke-virtual/range {v24 .. v24}, Lvg/K;->d()Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v11

    .line 498
    new-instance v13, Lg1/c;

    .line 499
    .line 500
    const/16 v9, 0xa

    .line 501
    .line 502
    invoke-direct {v13, v9}, Lg1/c;-><init>(I)V

    .line 503
    .line 504
    .line 505
    new-instance v9, LDg/i;

    .line 506
    .line 507
    invoke-direct {v9, v13}, LDg/i;-><init>(Ljava/lang/Object;)V

    .line 508
    .line 509
    .line 510
    move-object/from16 v18, v9

    .line 511
    .line 512
    new-instance v9, LDg/a;

    .line 513
    .line 514
    invoke-direct {v9, v15}, LDg/a;-><init>(LBg/g;)V

    .line 515
    .line 516
    .line 517
    sget-object v15, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 518
    .line 519
    const-string v15, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/"

    .line 520
    .line 521
    move-object/from16 v16, v9

    .line 522
    .line 523
    const-string v9, "/settings"

    .line 524
    .line 525
    invoke-static {v15, v2, v9}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v9

    .line 529
    new-instance v15, LDg/c;

    .line 530
    .line 531
    invoke-direct {v15, v9, v10}, LDg/c;-><init>(Ljava/lang/String;LMf/e;)V

    .line 532
    .line 533
    .line 534
    sget-object v9, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 535
    .line 536
    sget-object v10, Lvg/K;->h:Ljava/lang/String;

    .line 537
    .line 538
    move-object/from16 v17, v11

    .line 539
    .line 540
    const-string v11, ""

    .line 541
    .line 542
    invoke-virtual {v9, v10, v11}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v9

    .line 546
    sget-object v11, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 547
    .line 548
    move-object/from16 v31, v12

    .line 549
    .line 550
    const-string v12, ""

    .line 551
    .line 552
    invoke-virtual {v11, v10, v12}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v11

    .line 556
    const-string v12, "/"

    .line 557
    .line 558
    invoke-static {v9, v12, v11}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v21

    .line 562
    sget-object v9, Landroid/os/Build$VERSION;->INCREMENTAL:Ljava/lang/String;

    .line 563
    .line 564
    const-string v11, ""

    .line 565
    .line 566
    invoke-virtual {v9, v10, v11}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object v22

    .line 570
    sget-object v9, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 571
    .line 572
    const-string v11, ""

    .line 573
    .line 574
    invoke-virtual {v9, v10, v11}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 575
    .line 576
    .line 577
    move-result-object v23

    .line 578
    const-string v9, "com.google.firebase.crashlytics.mapping_file_id"

    .line 579
    .line 580
    const-string v10, "string"

    .line 581
    .line 582
    invoke-static {v4, v9, v10}, Lvg/h;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    .line 583
    .line 584
    .line 585
    move-result v9

    .line 586
    if-nez v9, :cond_a

    .line 587
    .line 588
    const-string v9, "com.crashlytics.android.build_id"

    .line 589
    .line 590
    invoke-static {v4, v9, v10}, Lvg/h;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    .line 591
    .line 592
    .line 593
    move-result v9

    .line 594
    :cond_a
    if-eqz v9, :cond_b

    .line 595
    .line 596
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 597
    .line 598
    .line 599
    move-result-object v10

    .line 600
    invoke-virtual {v10, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object v9

    .line 604
    goto :goto_8

    .line 605
    :cond_b
    move-object/from16 v9, p0

    .line 606
    .line 607
    :goto_8
    filled-new-array {v9, v2, v6, v5}, [Ljava/lang/String;

    .line 608
    .line 609
    .line 610
    move-result-object v9

    .line 611
    new-instance v10, Ljava/util/ArrayList;

    .line 612
    .line 613
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 614
    .line 615
    .line 616
    const/4 v11, 0x0

    .line 617
    :goto_9
    const-string v12, ""

    .line 618
    .line 619
    move-object/from16 v20, v2

    .line 620
    .line 621
    const/4 v2, 0x4

    .line 622
    if-ge v11, v2, :cond_d

    .line 623
    .line 624
    aget-object v2, v9, v11

    .line 625
    .line 626
    move-object/from16 v32, v4

    .line 627
    .line 628
    if-eqz v2, :cond_c

    .line 629
    .line 630
    const-string v4, "-"

    .line 631
    .line 632
    invoke-virtual {v2, v4, v12}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 633
    .line 634
    .line 635
    move-result-object v2

    .line 636
    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 637
    .line 638
    invoke-virtual {v2, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v2

    .line 642
    invoke-virtual {v10, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 643
    .line 644
    .line 645
    :cond_c
    const/16 v29, 0x1

    .line 646
    .line 647
    add-int/lit8 v11, v11, 0x1

    .line 648
    .line 649
    move-object/from16 v2, v20

    .line 650
    .line 651
    move-object/from16 v4, v32

    .line 652
    .line 653
    goto :goto_9

    .line 654
    :cond_d
    move-object/from16 v32, v4

    .line 655
    .line 656
    invoke-static {v10}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 657
    .line 658
    .line 659
    new-instance v2, Ljava/lang/StringBuilder;

    .line 660
    .line 661
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 662
    .line 663
    .line 664
    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 665
    .line 666
    .line 667
    move-result-object v4

    .line 668
    :goto_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 669
    .line 670
    .line 671
    move-result v9

    .line 672
    if-eqz v9, :cond_e

    .line 673
    .line 674
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 675
    .line 676
    .line 677
    move-result-object v9

    .line 678
    check-cast v9, Ljava/lang/String;

    .line 679
    .line 680
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 681
    .line 682
    .line 683
    goto :goto_a

    .line 684
    :cond_e
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 685
    .line 686
    .line 687
    move-result-object v2

    .line 688
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 689
    .line 690
    .line 691
    move-result v4

    .line 692
    if-lez v4, :cond_f

    .line 693
    .line 694
    invoke-static {v2}, Lvg/h;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 695
    .line 696
    .line 697
    move-result-object v2

    .line 698
    move-object/from16 v25, v2

    .line 699
    .line 700
    goto :goto_b

    .line 701
    :cond_f
    move-object/from16 v25, p0

    .line 702
    .line 703
    :goto_b
    if-eqz v17, :cond_10

    .line 704
    .line 705
    sget-object v2, Lvg/F;->APP_STORE:Lvg/F;

    .line 706
    .line 707
    goto :goto_c

    .line 708
    :cond_10
    sget-object v2, Lvg/F;->DEVELOPER:Lvg/F;

    .line 709
    .line 710
    :goto_c
    invoke-virtual {v2}, Lvg/F;->getId()I

    .line 711
    .line 712
    .line 713
    move-result v28

    .line 714
    new-instance v19, LDg/k;

    .line 715
    .line 716
    move-object/from16 v27, v5

    .line 717
    .line 718
    move-object/from16 v26, v6

    .line 719
    .line 720
    invoke-direct/range {v19 .. v28}, LDg/k;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvg/K;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 721
    .line 722
    .line 723
    new-instance v48, LDg/h;

    .line 724
    .line 725
    move-object/from16 v2, v19

    .line 726
    .line 727
    move-object/from16 v19, v16

    .line 728
    .line 729
    move-object/from16 v16, v2

    .line 730
    .line 731
    move-object/from16 v17, v13

    .line 732
    .line 733
    move-object v2, v14

    .line 734
    move-object/from16 v20, v15

    .line 735
    .line 736
    move-object/from16 v21, v31

    .line 737
    .line 738
    move-object/from16 v15, v32

    .line 739
    .line 740
    move-object/from16 v14, v48

    .line 741
    .line 742
    invoke-direct/range {v14 .. v21}, LDg/h;-><init>(Landroid/content/Context;LDg/k;Lg1/c;LDg/i;LDg/a;LDg/c;Lvg/E;)V

    .line 743
    .line 744
    .line 745
    sget-object v4, LDg/e;->USE_CACHE:LDg/e;

    .line 746
    .line 747
    iget-object v5, v14, LDg/h;->a:Landroid/content/Context;

    .line 748
    .line 749
    const-string v6, "com.google.firebase.crashlytics"

    .line 750
    .line 751
    const/4 v9, 0x0

    .line 752
    invoke-virtual {v5, v6, v9}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 753
    .line 754
    .line 755
    move-result-object v5

    .line 756
    const-string v6, "existing_instance_identifier"

    .line 757
    .line 758
    invoke-interface {v5, v6, v12}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    move-result-object v5

    .line 762
    iget-object v6, v14, LDg/h;->b:LDg/k;

    .line 763
    .line 764
    iget-object v6, v6, LDg/k;->f:Ljava/lang/String;

    .line 765
    .line 766
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 767
    .line 768
    .line 769
    move-result v5

    .line 770
    iget-object v6, v14, LDg/h;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 771
    .line 772
    iget-object v9, v14, LDg/h;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 773
    .line 774
    if-eqz v5, :cond_11

    .line 775
    .line 776
    invoke-virtual {v14, v4}, LDg/h;->a(LDg/e;)LDg/d;

    .line 777
    .line 778
    .line 779
    move-result-object v4

    .line 780
    if-eqz v4, :cond_11

    .line 781
    .line 782
    invoke-virtual {v9, v4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 783
    .line 784
    .line 785
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 786
    .line 787
    .line 788
    move-result-object v1

    .line 789
    check-cast v1, LVe/l;

    .line 790
    .line 791
    invoke-virtual {v1, v4}, LVe/l;->d(Ljava/lang/Object;)V

    .line 792
    .line 793
    .line 794
    invoke-static/range {p0 .. p0}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 795
    .line 796
    .line 797
    move-result-object v1

    .line 798
    goto :goto_d

    .line 799
    :cond_11
    sget-object v4, LDg/e;->IGNORE_CACHE_EXPIRATION:LDg/e;

    .line 800
    .line 801
    invoke-virtual {v14, v4}, LDg/h;->a(LDg/e;)LDg/d;

    .line 802
    .line 803
    .line 804
    move-result-object v4

    .line 805
    if-eqz v4, :cond_12

    .line 806
    .line 807
    invoke-virtual {v9, v4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 808
    .line 809
    .line 810
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 811
    .line 812
    .line 813
    move-result-object v5

    .line 814
    check-cast v5, LVe/l;

    .line 815
    .line 816
    invoke-virtual {v5, v4}, LVe/l;->d(Ljava/lang/Object;)V

    .line 817
    .line 818
    .line 819
    :cond_12
    iget-object v4, v14, LDg/h;->g:Lvg/E;

    .line 820
    .line 821
    iget-object v5, v4, Lvg/E;->g:LVe/l;

    .line 822
    .line 823
    iget-object v5, v5, LVe/l;->a:LVe/F;

    .line 824
    .line 825
    iget-object v6, v4, Lvg/E;->c:Ljava/lang/Object;

    .line 826
    .line 827
    monitor-enter v6

    .line 828
    :try_start_1
    iget-object v4, v4, Lvg/E;->d:LVe/l;

    .line 829
    .line 830
    iget-object v4, v4, LVe/l;->a:LVe/F;

    .line 831
    .line 832
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 833
    invoke-static {v5, v4}, Lwg/a;->a(LVe/k;LVe/k;)LVe/F;

    .line 834
    .line 835
    .line 836
    move-result-object v4

    .line 837
    new-instance v5, LDg/g;

    .line 838
    .line 839
    invoke-direct {v5, v14, v1}, LDg/g;-><init>(LDg/h;Lwg/i;)V

    .line 840
    .line 841
    .line 842
    iget-object v1, v1, Lwg/i;->a:Lwg/b;

    .line 843
    .line 844
    invoke-virtual {v4, v1, v5}, LVe/F;->q(Ljava/util/concurrent/Executor;LVe/j;)LVe/k;

    .line 845
    .line 846
    .line 847
    move-result-object v1

    .line 848
    :goto_d
    new-instance v4, LB3/b;

    .line 849
    .line 850
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 851
    .line 852
    .line 853
    invoke-virtual {v1, v0, v4}, LVe/k;->e(Ljava/util/concurrent/Executor;LVe/f;)LVe/F;

    .line 854
    .line 855
    .line 856
    iget-object v0, v8, Lvg/z;->j:LBg/g;

    .line 857
    .line 858
    iget-object v1, v8, Lvg/z;->a:Landroid/content/Context;

    .line 859
    .line 860
    if-eqz v1, :cond_14

    .line 861
    .line 862
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 863
    .line 864
    .line 865
    move-result-object v4

    .line 866
    if-eqz v4, :cond_14

    .line 867
    .line 868
    const-string v5, "bool"

    .line 869
    .line 870
    const-string v6, "com.crashlytics.RequireBuildId"

    .line 871
    .line 872
    invoke-static {v1, v6, v5}, Lvg/h;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    .line 873
    .line 874
    .line 875
    move-result v5

    .line 876
    if-lez v5, :cond_13

    .line 877
    .line 878
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 879
    .line 880
    .line 881
    move-result v4

    .line 882
    goto :goto_e

    .line 883
    :cond_13
    const-string v4, "string"

    .line 884
    .line 885
    invoke-static {v1, v6, v4}, Lvg/h;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    .line 886
    .line 887
    .line 888
    move-result v4

    .line 889
    if-lez v4, :cond_14

    .line 890
    .line 891
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 892
    .line 893
    .line 894
    move-result-object v4

    .line 895
    invoke-static {v4}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 896
    .line 897
    .line 898
    move-result v4

    .line 899
    goto :goto_e

    .line 900
    :cond_14
    const/4 v4, 0x1

    .line 901
    :goto_e
    if-nez v4, :cond_15

    .line 902
    .line 903
    const/4 v4, 0x2

    .line 904
    invoke-static {v2, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 905
    .line 906
    .line 907
    goto :goto_f

    .line 908
    :cond_15
    iget-object v4, v7, Lvg/a;->b:Ljava/lang/String;

    .line 909
    .line 910
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 911
    .line 912
    .line 913
    move-result v4

    .line 914
    if-nez v4, :cond_18

    .line 915
    .line 916
    :goto_f
    new-instance v4, Lvg/g;

    .line 917
    .line 918
    invoke-direct {v4}, Lvg/g;-><init>()V

    .line 919
    .line 920
    .line 921
    iget-object v4, v4, Lvg/g;->a:Ljava/lang/String;

    .line 922
    .line 923
    :try_start_2
    new-instance v5, Lvg/A;

    .line 924
    .line 925
    const-string v6, "crash_marker"

    .line 926
    .line 927
    invoke-direct {v5, v6, v0}, Lvg/A;-><init>(Ljava/lang/String;LBg/g;)V

    .line 928
    .line 929
    .line 930
    iput-object v5, v8, Lvg/z;->f:Lvg/A;

    .line 931
    .line 932
    new-instance v5, Lvg/A;

    .line 933
    .line 934
    const-string v6, "initialization_marker"

    .line 935
    .line 936
    invoke-direct {v5, v6, v0}, Lvg/A;-><init>(Ljava/lang/String;LBg/g;)V

    .line 937
    .line 938
    .line 939
    iput-object v5, v8, Lvg/z;->e:Lvg/A;

    .line 940
    .line 941
    new-instance v5, Lxg/o;

    .line 942
    .line 943
    invoke-direct {v5, v4, v0, v3}, Lxg/o;-><init>(Ljava/lang/String;LBg/g;Lwg/i;)V

    .line 944
    .line 945
    .line 946
    new-instance v6, Lxg/f;

    .line 947
    .line 948
    invoke-direct {v6, v0}, Lxg/f;-><init>(LBg/g;)V

    .line 949
    .line 950
    .line 951
    new-instance v0, LEg/a;

    .line 952
    .line 953
    new-instance v9, LEg/b;

    .line 954
    .line 955
    const/4 v10, 0x0

    .line 956
    invoke-direct {v9, v10}, LEg/b;-><init>(I)V

    .line 957
    .line 958
    .line 959
    const/4 v11, 0x1

    .line 960
    new-array v12, v11, [LEg/c;

    .line 961
    .line 962
    aput-object v9, v12, v10

    .line 963
    .line 964
    invoke-direct {v0, v12}, LEg/a;-><init>([LEg/c;)V

    .line 965
    .line 966
    .line 967
    iget-object v9, v8, Lvg/z;->o:Lsg/h;

    .line 968
    .line 969
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 970
    .line 971
    .line 972
    new-instance v10, LRe/M;

    .line 973
    .line 974
    const/16 v11, 0x8

    .line 975
    .line 976
    invoke-direct {v10, v11}, LRe/M;-><init>(I)V

    .line 977
    .line 978
    .line 979
    new-instance v10, LJ3/s;

    .line 980
    .line 981
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 982
    .line 983
    .line 984
    iget-object v9, v9, Lsg/h;->a:LPg/a;

    .line 985
    .line 986
    check-cast v9, Lpg/t;

    .line 987
    .line 988
    invoke-virtual {v9, v10}, Lpg/t;->a(LPg/a$a;)V

    .line 989
    .line 990
    .line 991
    iget-object v9, v8, Lvg/z;->a:Landroid/content/Context;

    .line 992
    .line 993
    iget-object v10, v8, Lvg/z;->i:Lvg/K;

    .line 994
    .line 995
    iget-object v11, v8, Lvg/z;->j:LBg/g;

    .line 996
    .line 997
    iget-object v12, v8, Lvg/z;->c:LRe/C3;

    .line 998
    .line 999
    iget-object v13, v8, Lvg/z;->m:Lvg/l;

    .line 1000
    .line 1001
    iget-object v15, v8, Lvg/z;->p:Lwg/i;

    .line 1002
    .line 1003
    move-object/from16 v47, v0

    .line 1004
    .line 1005
    move-object/from16 v46, v5

    .line 1006
    .line 1007
    move-object/from16 v45, v6

    .line 1008
    .line 1009
    move-object/from16 v44, v7

    .line 1010
    .line 1011
    move-object/from16 v41, v9

    .line 1012
    .line 1013
    move-object/from16 v42, v10

    .line 1014
    .line 1015
    move-object/from16 v43, v11

    .line 1016
    .line 1017
    move-object/from16 v49, v12

    .line 1018
    .line 1019
    move-object/from16 v50, v13

    .line 1020
    .line 1021
    move-object/from16 v48, v14

    .line 1022
    .line 1023
    move-object/from16 v51, v15

    .line 1024
    .line 1025
    invoke-static/range {v41 .. v51}, Lvg/S;->c(Landroid/content/Context;Lvg/K;LBg/g;Lvg/a;Lxg/f;Lxg/o;LEg/a;LDg/h;LRe/C3;Lvg/l;Lwg/i;)Lvg/S;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v50

    .line 1029
    move-object/from16 v14, v48

    .line 1030
    .line 1031
    new-instance v41, Lvg/u;

    .line 1032
    .line 1033
    iget-object v0, v8, Lvg/z;->a:Landroid/content/Context;

    .line 1034
    .line 1035
    iget-object v5, v8, Lvg/z;->i:Lvg/K;

    .line 1036
    .line 1037
    iget-object v6, v8, Lvg/z;->b:Lvg/E;

    .line 1038
    .line 1039
    iget-object v7, v8, Lvg/z;->j:LBg/g;

    .line 1040
    .line 1041
    iget-object v9, v8, Lvg/z;->f:Lvg/A;

    .line 1042
    .line 1043
    iget-object v10, v8, Lvg/z;->n:Lsg/c;

    .line 1044
    .line 1045
    iget-object v11, v8, Lvg/z;->l:LJ4/P0;

    .line 1046
    .line 1047
    iget-object v12, v8, Lvg/z;->m:Lvg/l;

    .line 1048
    .line 1049
    iget-object v13, v8, Lvg/z;->p:Lwg/i;

    .line 1050
    .line 1051
    move-object/from16 v42, v0

    .line 1052
    .line 1053
    move-object/from16 v43, v5

    .line 1054
    .line 1055
    move-object/from16 v51, v10

    .line 1056
    .line 1057
    move-object/from16 v52, v11

    .line 1058
    .line 1059
    move-object/from16 v53, v12

    .line 1060
    .line 1061
    move-object/from16 v54, v13

    .line 1062
    .line 1063
    move-object/from16 v47, v44

    .line 1064
    .line 1065
    move-object/from16 v49, v45

    .line 1066
    .line 1067
    move-object/from16 v48, v46

    .line 1068
    .line 1069
    move-object/from16 v44, v6

    .line 1070
    .line 1071
    move-object/from16 v45, v7

    .line 1072
    .line 1073
    move-object/from16 v46, v9

    .line 1074
    .line 1075
    invoke-direct/range {v41 .. v54}, Lvg/u;-><init>(Landroid/content/Context;Lvg/K;Lvg/E;LBg/g;Lvg/A;Lvg/a;Lxg/o;Lxg/f;Lvg/S;Lsg/c;LJ4/P0;Lvg/l;Lwg/i;)V

    .line 1076
    .line 1077
    .line 1078
    move-object/from16 v0, v41

    .line 1079
    .line 1080
    iput-object v0, v8, Lvg/z;->h:Lvg/u;

    .line 1081
    .line 1082
    iget-object v0, v8, Lvg/z;->e:Lvg/A;

    .line 1083
    .line 1084
    iget-object v5, v0, Lvg/A;->a:Ljava/lang/String;

    .line 1085
    .line 1086
    iget-object v0, v0, Lvg/A;->b:LBg/g;

    .line 1087
    .line 1088
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1089
    .line 1090
    .line 1091
    new-instance v6, Ljava/io/File;

    .line 1092
    .line 1093
    iget-object v0, v0, LBg/g;->c:Ljava/io/File;

    .line 1094
    .line 1095
    invoke-direct {v6, v0, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1096
    .line 1097
    .line 1098
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    .line 1099
    .line 1100
    .line 1101
    move-result v0

    .line 1102
    iget-object v5, v3, Lwg/i;->a:Lwg/b;

    .line 1103
    .line 1104
    iget-object v5, v5, Lwg/b;->a:Ljava/util/concurrent/ExecutorService;

    .line 1105
    .line 1106
    new-instance v6, LN8/i;

    .line 1107
    .line 1108
    const/4 v11, 0x1

    .line 1109
    invoke-direct {v6, v8, v11}, LN8/i;-><init>(Ljava/lang/Object;I)V

    .line 1110
    .line 1111
    .line 1112
    invoke-interface {v5, v6}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v5
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 1116
    const-wide/16 v6, 0x3

    .line 1117
    .line 1118
    :try_start_3
    sget-object v9, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 1119
    .line 1120
    invoke-interface {v5, v6, v7, v9}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v5

    .line 1124
    check-cast v5, Ljava/lang/Boolean;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 1125
    .line 1126
    :try_start_4
    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1127
    .line 1128
    invoke-virtual {v9, v5}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 1129
    .line 1130
    .line 1131
    move-result v5

    .line 1132
    iput-boolean v5, v8, Lvg/z;->g:Z

    .line 1133
    .line 1134
    goto :goto_10

    .line 1135
    :catch_0
    const/4 v9, 0x0

    .line 1136
    iput-boolean v9, v8, Lvg/z;->g:Z

    .line 1137
    .line 1138
    :goto_10
    iget-object v5, v8, Lvg/z;->h:Lvg/u;

    .line 1139
    .line 1140
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v9

    .line 1144
    iget-object v10, v5, Lvg/u;->e:Lwg/i;

    .line 1145
    .line 1146
    iget-object v10, v10, Lwg/i;->a:Lwg/b;

    .line 1147
    .line 1148
    new-instance v11, LJ4/P1;

    .line 1149
    .line 1150
    const/4 v12, 0x5

    .line 1151
    invoke-direct {v11, v5, v12, v4}, LJ4/P1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1152
    .line 1153
    .line 1154
    invoke-virtual {v10, v11}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    .line 1155
    .line 1156
    .line 1157
    new-instance v4, Lvg/n;

    .line 1158
    .line 1159
    invoke-direct {v4, v5}, Lvg/n;-><init>(Lvg/u;)V

    .line 1160
    .line 1161
    .line 1162
    new-instance v10, Lvg/D;

    .line 1163
    .line 1164
    iget-object v11, v5, Lvg/u;->j:Lsg/c;

    .line 1165
    .line 1166
    invoke-direct {v10, v4, v14, v9, v11}, Lvg/D;-><init>(Lvg/n;LDg/h;Ljava/lang/Thread$UncaughtExceptionHandler;Lsg/c;)V

    .line 1167
    .line 1168
    .line 1169
    iput-object v10, v5, Lvg/u;->n:Lvg/D;

    .line 1170
    .line 1171
    invoke-static {v10}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 1172
    .line 1173
    .line 1174
    iget-object v3, v3, Lwg/i;->a:Lwg/b;

    .line 1175
    .line 1176
    if-eqz v0, :cond_17

    .line 1177
    .line 1178
    :try_start_5
    const-string v0, "android.permission.ACCESS_NETWORK_STATE"

    .line 1179
    .line 1180
    invoke-virtual {v1, v0}, Landroid/content/Context;->checkCallingOrSelfPermission(Ljava/lang/String;)I

    .line 1181
    .line 1182
    .line 1183
    move-result v0

    .line 1184
    if-nez v0, :cond_16

    .line 1185
    .line 1186
    const-string v0, "connectivity"

    .line 1187
    .line 1188
    invoke-virtual {v1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v0

    .line 1192
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 1193
    .line 1194
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v0

    .line 1198
    if-eqz v0, :cond_17

    .line 1199
    .line 1200
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnectedOrConnecting()Z

    .line 1201
    .line 1202
    .line 1203
    move-result v0

    .line 1204
    if-eqz v0, :cond_17

    .line 1205
    .line 1206
    :cond_16
    const/4 v0, 0x3

    .line 1207
    goto :goto_11

    .line 1208
    :cond_17
    const/4 v0, 0x3

    .line 1209
    goto :goto_12

    .line 1210
    :goto_11
    invoke-static {v2, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1211
    .line 1212
    .line 1213
    iget-object v1, v3, Lwg/b;->a:Ljava/util/concurrent/ExecutorService;

    .line 1214
    .line 1215
    new-instance v3, LCg/d;

    .line 1216
    .line 1217
    const/4 v11, 0x5

    .line 1218
    invoke-direct {v3, v8, v11, v14}, LCg/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1219
    .line 1220
    .line 1221
    invoke-interface {v1, v3}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v1

    .line 1225
    invoke-static {v2, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    .line 1226
    .line 1227
    .line 1228
    :try_start_6
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 1229
    .line 1230
    invoke-interface {v1, v6, v7, v0}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    :try_end_6
    .catch Ljava/lang/InterruptedException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    .line 1231
    .line 1232
    .line 1233
    goto :goto_14

    .line 1234
    :catch_1
    :try_start_7
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v0

    .line 1238
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2

    .line 1239
    .line 1240
    .line 1241
    goto :goto_14

    .line 1242
    :catch_2
    move-object/from16 v0, p0

    .line 1243
    .line 1244
    goto :goto_13

    .line 1245
    :goto_12
    invoke-static {v2, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1246
    .line 1247
    .line 1248
    new-instance v0, Lcom/apple/android/music/radio2/s;

    .line 1249
    .line 1250
    const/4 v11, 0x1

    .line 1251
    invoke-direct {v0, v8, v11, v14}, Lcom/apple/android/music/radio2/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1252
    .line 1253
    .line 1254
    invoke-virtual {v3, v0}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    .line 1255
    .line 1256
    .line 1257
    goto :goto_14

    .line 1258
    :goto_13
    iput-object v0, v8, Lvg/z;->h:Lvg/u;

    .line 1259
    .line 1260
    :catch_3
    :goto_14
    new-instance v0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 1261
    .line 1262
    invoke-direct {v0, v8}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;-><init>(Lvg/z;)V

    .line 1263
    .line 1264
    .line 1265
    goto :goto_15

    .line 1266
    :cond_18
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1267
    .line 1268
    const-string v1, "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app\'s build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin"

    .line 1269
    .line 1270
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1271
    .line 1272
    .line 1273
    throw v0

    .line 1274
    :catchall_0
    move-exception v0

    .line 1275
    :try_start_8
    monitor-exit v6
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 1276
    throw v0

    .line 1277
    :catch_4
    move-object/from16 v0, p0

    .line 1278
    .line 1279
    move-object v2, v14

    .line 1280
    :goto_15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1281
    .line 1282
    .line 1283
    move-result-wide v3

    .line 1284
    sub-long v3, v3, v39

    .line 1285
    .line 1286
    const-wide/16 v5, 0x10

    .line 1287
    .line 1288
    cmp-long v1, v3, v5

    .line 1289
    .line 1290
    if-lez v1, :cond_19

    .line 1291
    .line 1292
    const/4 v1, 0x3

    .line 1293
    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1294
    .line 1295
    .line 1296
    :cond_19
    return-object v0
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LG8/s;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LUf/l0;

    .line 4
    .line 5
    invoke-virtual {p1, p2, p0}, LJ4/G2;->r(LJ4/q2$e;LUf/l0;)LZf/q;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LG8/s;->a:I

    .line 2
    .line 3
    check-cast p1, Lz3/F$c;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LG8/s;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/m4;

    .line 11
    .line 12
    iget-boolean p0, p0, LJ4/m4;->y:Z

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lz3/F$c;->onIsLoadingChanged(Z)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object p0, p0, LG8/s;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, LI3/s0;

    .line 21
    .line 22
    iget-boolean v0, p0, LI3/s0;->l:Z

    .line 23
    .line 24
    iget p0, p0, LI3/s0;->e:I

    .line 25
    .line 26
    invoke-interface {p1, v0, p0}, Lz3/F$c;->onPlayerStateChanged(ZI)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
