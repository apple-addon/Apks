.class public final LJ6/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LJ6/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJ6/c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJ6/c;->a:LJ6/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Lcom/apple/android/medialibrary/results/l;IZ)LJ6/b;
    .locals 23

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    const-string v1, "svQueryResults"

    .line 5
    .line 6
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance v5, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v3, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v4, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v6, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v7, LJ6/r;

    .line 30
    .line 31
    invoke-direct {v7}, LJ6/r;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_a

    .line 39
    .line 40
    iget-object v1, v0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 41
    .line 42
    invoke-static {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsSRef;->create(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsSRef;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const/4 v2, 0x0

    .line 47
    if-eqz v1, :cond_0

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsNative;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-eqz v1, :cond_0

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsNative;->getPlaylistItemPersistentIDs()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto/16 :goto_7

    .line 62
    .line 63
    :cond_0
    move-object v1, v2

    .line 64
    :goto_0
    iget-object v8, v0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 65
    .line 66
    invoke-virtual {v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    invoke-virtual {v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->getItemsPersistentIDs()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    const-string v9, "getItemsPersistentIDs(...)"

    .line 75
    .line 76
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v9, v0, Lcom/apple/android/medialibrary/results/l;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 80
    .line 81
    invoke-virtual {v9}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    invoke-virtual {v9}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->getItemsSubscriptionStoreIDs()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;

    .line 86
    .line 87
    .line 88
    move-result-object v9

    .line 89
    const-string v10, "getItemsSubscriptionStoreIDs(...)"

    .line 90
    .line 91
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    instance-of v10, v0, Lcom/apple/android/medialibrary/results/d;

    .line 95
    .line 96
    if-eqz v10, :cond_1

    .line 97
    .line 98
    move-object v10, v0

    .line 99
    check-cast v10, Lcom/apple/android/medialibrary/results/d;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_1
    move-object v10, v2

    .line 103
    :goto_1
    if-eqz v10, :cond_2

    .line 104
    .line 105
    iget-object v10, v10, Lcom/apple/android/medialibrary/results/d;->f:Lcom/apple/android/music/model/CollectionItemView;

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_2
    move-object v10, v2

    .line 109
    :goto_2
    instance-of v11, v10, Lcom/apple/android/music/model/Playlist;

    .line 110
    .line 111
    if-eqz v11, :cond_3

    .line 112
    .line 113
    check-cast v10, Lcom/apple/android/music/model/Playlist;

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_3
    move-object v10, v2

    .line 117
    :goto_3
    if-eqz v10, :cond_4

    .line 118
    .line 119
    invoke-virtual {v10}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmart()Z

    .line 120
    .line 121
    .line 122
    move-result v10

    .line 123
    goto :goto_4

    .line 124
    :cond_4
    const/4 v10, 0x0

    .line 125
    :goto_4
    if-eqz v1, :cond_5

    .line 126
    .line 127
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    :cond_5
    if-eqz v2, :cond_9

    .line 132
    .line 133
    invoke-virtual {v8}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    if-eqz v2, :cond_9

    .line 138
    .line 139
    invoke-virtual {v9}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    if-eqz v2, :cond_9

    .line 144
    .line 145
    invoke-virtual {v9}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->size()J

    .line 150
    .line 151
    .line 152
    move-result-wide v12

    .line 153
    invoke-virtual {v8}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->size()J

    .line 158
    .line 159
    .line 160
    move-result-wide v14

    .line 161
    cmp-long v2, v12, v14

    .line 162
    .line 163
    if-nez v2, :cond_9

    .line 164
    .line 165
    invoke-virtual {v8}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->size()J

    .line 170
    .line 171
    .line 172
    move-result-wide v12

    .line 173
    long-to-int v2, v12

    .line 174
    const/4 v12, 0x0

    .line 175
    :goto_5
    if-ge v12, v2, :cond_8

    .line 176
    .line 177
    invoke-virtual {v9}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 178
    .line 179
    .line 180
    move-result-object v13

    .line 181
    int-to-long v14, v12

    .line 182
    invoke-virtual {v13, v14, v15}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->get(J)J

    .line 183
    .line 184
    .line 185
    move-result-wide v16

    .line 186
    invoke-static/range {v16 .. v17}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v13

    .line 190
    invoke-virtual {v8}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 191
    .line 192
    .line 193
    move-result-object v11

    .line 194
    move-object/from16 v17, v1

    .line 195
    .line 196
    move/from16 v18, v2

    .line 197
    .line 198
    invoke-virtual {v11, v14, v15}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->get(J)J

    .line 199
    .line 200
    .line 201
    move-result-wide v1

    .line 202
    invoke-static {v13}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 203
    .line 204
    .line 205
    move-result-wide v19

    .line 206
    const-wide/16 v21, 0x0

    .line 207
    .line 208
    cmp-long v11, v19, v21

    .line 209
    .line 210
    if-nez v11, :cond_6

    .line 211
    .line 212
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v13

    .line 216
    :cond_6
    const/4 v11, 0x1

    .line 217
    invoke-virtual {v7, v11, v13, v1, v2}, LJ6/r;->b(ZLjava/lang/String;J)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    if-nez p3, :cond_7

    .line 231
    .line 232
    if-nez v10, :cond_7

    .line 233
    .line 234
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-virtual {v1, v14, v15}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->get(J)J

    .line 239
    .line 240
    .line 241
    move-result-wide v1

    .line 242
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    :cond_7
    add-int/lit8 v12, v12, 0x1

    .line 250
    .line 251
    move-object/from16 v1, v17

    .line 252
    .line 253
    move/from16 v2, v18

    .line 254
    .line 255
    goto :goto_5

    .line 256
    :cond_8
    move-object/from16 v17, v1

    .line 257
    .line 258
    invoke-virtual/range {v17 .. v17}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v8}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v9}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    move/from16 v2, p2

    .line 272
    .line 273
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    const/4 v11, 0x0

    .line 278
    :goto_6
    if-ge v11, v1, :cond_a

    .line 279
    .line 280
    invoke-virtual {v0, v11}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    add-int/lit8 v11, v11, 0x1

    .line 288
    .line 289
    goto :goto_6

    .line 290
    :cond_9
    new-instance v0, Ljava/lang/RuntimeException;

    .line 291
    .line 292
    const-string v1, "pids != storeIds size"

    .line 293
    .line 294
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    throw v0

    .line 298
    :cond_a
    new-instance v2, LJ6/b;

    .line 299
    .line 300
    invoke-direct/range {v2 .. v7}, LJ6/b;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ6/r;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 301
    .line 302
    .line 303
    monitor-exit p0

    .line 304
    return-object v2

    .line 305
    :goto_7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 306
    throw v0
.end method
