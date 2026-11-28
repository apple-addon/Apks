.class public final LF6/a;
.super LF6/n;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LF6/n<",
        "Lv6/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final k:Ljava/util/concurrent/ThreadPoolExecutor;


# instance fields
.field public f:Landroid/content/Context;

.field public g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public h:Ljava/util/ArrayList;

.field public i:Lcom/apple/android/medialibrary/library/MediaLibrary$c;

.field public j:Z


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 2
    .line 3
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 4
    .line 5
    new-instance v6, LG6/b;

    .line 6
    .line 7
    invoke-direct {v6}, Ljava/util/concurrent/LinkedBlockingDeque;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x7

    .line 11
    const-wide/16 v3, 0x0

    .line 12
    .line 13
    const/4 v1, 0x7

    .line 14
    invoke-direct/range {v0 .. v6}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LF6/a;->k:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final t(Lzh/o;)V
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lv6/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, v0, LF6/a;->f:Landroid/content/Context;

    .line 8
    .line 9
    check-cast v1, Lmb/b;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Lmb/b;->g(Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    iput-boolean v2, v0, LF6/a;->j:Z

    .line 19
    .line 20
    :cond_0
    new-instance v1, Lv6/a;

    .line 21
    .line 22
    invoke-direct {v1}, Lv6/a;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v3, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;

    .line 26
    .line 27
    invoke-direct {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;-><init>()V

    .line 28
    .line 29
    .line 30
    iget-object v4, v0, LF6/a;->h:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    if-eqz v6, :cond_1

    .line 41
    .line 42
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    check-cast v6, LM6/d;

    .line 47
    .line 48
    invoke-virtual {v6}, LM6/d;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    iget-object v6, v6, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 52
    .line 53
    invoke-virtual {v3, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;->pushBack(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    iget-object v5, v0, LF6/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 58
    .line 59
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    iget-object v6, v0, LF6/a;->i:Lcom/apple/android/medialibrary/library/MediaLibrary$c;

    .line 64
    .line 65
    invoke-virtual {v6}, Lcom/apple/android/medialibrary/library/MediaLibrary$c;->a()I

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    iget-boolean v7, v0, LF6/a;->j:Z

    .line 70
    .line 71
    invoke-virtual {v5, v3, v6, v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryArtworkTokens(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;IZ)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsPtr;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsInstance;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-virtual {v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsInstance;->numOfTokens()I

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    if-eqz v6, :cond_9

    .line 91
    .line 92
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    check-cast v6, LM6/d;

    .line 97
    .line 98
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsInstance;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    iget-object v8, v6, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 103
    .line 104
    invoke-virtual {v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    invoke-virtual {v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;->itemID()J

    .line 109
    .line 110
    .line 111
    move-result-wide v8

    .line 112
    invoke-virtual {v7, v8, v9}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsInstance;->getArtworkInfoForPersistentID(J)Lcom/apple/android/medialibrary/javanative/medialibrary/utils/SVArtworkInfoVector$SVArtworkInfoVectorPtr;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsInstance;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    invoke-virtual {v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsInstance;->getAlbumPids()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    new-instance v9, Ljava/util/Vector;

    .line 125
    .line 126
    invoke-direct {v9}, Ljava/util/Vector;-><init>()V

    .line 127
    .line 128
    .line 129
    new-instance v10, Ljava/util/LinkedList;

    .line 130
    .line 131
    invoke-direct {v10}, Ljava/util/LinkedList;-><init>()V

    .line 132
    .line 133
    .line 134
    if-eqz v8, :cond_3

    .line 135
    .line 136
    invoke-virtual {v8}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 137
    .line 138
    .line 139
    move-result-object v11

    .line 140
    if-eqz v11, :cond_3

    .line 141
    .line 142
    invoke-virtual {v8}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 143
    .line 144
    .line 145
    move-result-object v11

    .line 146
    invoke-virtual {v11}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->size()J

    .line 147
    .line 148
    .line 149
    move-result-wide v11

    .line 150
    move v13, v2

    .line 151
    :goto_2
    int-to-long v14, v13

    .line 152
    cmp-long v16, v14, v11

    .line 153
    .line 154
    if-gez v16, :cond_2

    .line 155
    .line 156
    invoke-virtual {v8}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {v2, v14, v15}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->get(J)J

    .line 161
    .line 162
    .line 163
    move-result-wide v14

    .line 164
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-virtual {v10, v2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    add-int/lit8 v13, v13, 0x1

    .line 172
    .line 173
    const/4 v2, 0x0

    .line 174
    goto :goto_2

    .line 175
    :cond_2
    invoke-virtual {v8}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 176
    .line 177
    .line 178
    :cond_3
    invoke-virtual {v10}, Ljava/util/LinkedList;->size()I

    .line 179
    .line 180
    .line 181
    if-eqz v7, :cond_7

    .line 182
    .line 183
    invoke-virtual {v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/utils/SVArtworkInfoVector$SVArtworkInfoVectorPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/utils/SVArtworkInfoVector$SVArtworkInfoVectorNative;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    if-eqz v2, :cond_7

    .line 188
    .line 189
    invoke-virtual {v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/utils/SVArtworkInfoVector$SVArtworkInfoVectorPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/utils/SVArtworkInfoVector$SVArtworkInfoVectorNative;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/utils/SVArtworkInfoVector$SVArtworkInfoVectorNative;->size()J

    .line 194
    .line 195
    .line 196
    move-result-wide v11

    .line 197
    const-wide/16 v13, 0x0

    .line 198
    .line 199
    cmp-long v2, v11, v13

    .line 200
    .line 201
    if-lez v2, :cond_4

    .line 202
    .line 203
    invoke-virtual {v10}, Ljava/util/LinkedList;->size()I

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    int-to-long v13, v2

    .line 208
    cmp-long v2, v13, v11

    .line 209
    .line 210
    if-nez v2, :cond_4

    .line 211
    .line 212
    const/4 v2, 0x1

    .line 213
    goto :goto_3

    .line 214
    :cond_4
    const/4 v2, 0x0

    .line 215
    :goto_3
    const/4 v8, 0x0

    .line 216
    :goto_4
    int-to-long v13, v8

    .line 217
    cmp-long v15, v13, v11

    .line 218
    .line 219
    if-gez v15, :cond_6

    .line 220
    .line 221
    invoke-virtual {v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/utils/SVArtworkInfoVector$SVArtworkInfoVectorPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/utils/SVArtworkInfoVector$SVArtworkInfoVectorNative;

    .line 222
    .line 223
    .line 224
    move-result-object v15

    .line 225
    invoke-virtual {v15, v13, v14}, Lcom/apple/android/medialibrary/javanative/medialibrary/utils/SVArtworkInfoVector$SVArtworkInfoVectorNative;->get(J)Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoPtr;

    .line 226
    .line 227
    .line 228
    move-result-object v13

    .line 229
    new-instance v17, Lv6/a$a;

    .line 230
    .line 231
    invoke-virtual {v13}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoNative;

    .line 232
    .line 233
    .line 234
    move-result-object v14

    .line 235
    invoke-virtual {v14}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoNative;->_artworkCloudToken()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v18

    .line 239
    invoke-virtual {v13}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoNative;

    .line 240
    .line 241
    .line 242
    move-result-object v14

    .line 243
    invoke-virtual {v14}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoNative;->_artworkURL()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v19

    .line 247
    invoke-virtual {v13}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoNative;

    .line 248
    .line 249
    .line 250
    move-result-object v14

    .line 251
    invoke-virtual {v14}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoNative;->_variantType()I

    .line 252
    .line 253
    .line 254
    move-result v14

    .line 255
    invoke-static {v14}, Lcom/apple/android/music/model/ArtworkVariantType;->fromValue(I)Lcom/apple/android/music/model/ArtworkVariantType;

    .line 256
    .line 257
    .line 258
    move-result-object v20

    .line 259
    invoke-virtual {v13}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoNative;

    .line 260
    .line 261
    .line 262
    move-result-object v13

    .line 263
    invoke-virtual {v13}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVArtworkInfo$SVArtworkInfoNative;->_artworkPid()J

    .line 264
    .line 265
    .line 266
    move-result-wide v21

    .line 267
    invoke-direct/range {v17 .. v22}, Lv6/a$a;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;J)V

    .line 268
    .line 269
    .line 270
    move-object/from16 v13, v17

    .line 271
    .line 272
    if-eqz v2, :cond_5

    .line 273
    .line 274
    invoke-virtual {v10, v8}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v14

    .line 278
    check-cast v14, Ljava/lang/Long;

    .line 279
    .line 280
    invoke-virtual {v14}, Ljava/lang/Long;->longValue()J

    .line 281
    .line 282
    .line 283
    move-result-wide v14

    .line 284
    iput-wide v14, v13, Lv6/a$a;->e:J

    .line 285
    .line 286
    :cond_5
    invoke-virtual {v9, v13}, Ljava/util/Vector;->add(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    add-int/lit8 v8, v8, 0x1

    .line 290
    .line 291
    goto :goto_4

    .line 292
    :cond_6
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 293
    .line 294
    .line 295
    :cond_7
    invoke-virtual {v6}, LM6/d;->toString()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    invoke-virtual {v9}, Ljava/util/Vector;->size()I

    .line 299
    .line 300
    .line 301
    iget-object v2, v1, Lv6/a;->a:Ljava/util/HashMap;

    .line 302
    .line 303
    invoke-virtual {v2, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v7

    .line 307
    if-nez v7, :cond_8

    .line 308
    .line 309
    invoke-virtual {v2, v6, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    :cond_8
    const/4 v2, 0x0

    .line 313
    goto/16 :goto_1

    .line 314
    .line 315
    :cond_9
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 319
    .line 320
    .line 321
    const/4 v2, 0x0

    .line 322
    move-object/from16 v3, p1

    .line 323
    .line 324
    invoke-virtual {v0, v3, v1, v2}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 325
    .line 326
    .line 327
    return-void
.end method
