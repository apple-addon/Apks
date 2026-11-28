.class public final synthetic LJ6/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LJ6/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ6/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LJ6/m;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LJ6/m;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, LJ6/m;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ6/m;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroid/media/AudioTrack;

    .line 9
    .line 10
    iget-object v1, p0, LJ6/m;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Landroid/os/Handler;

    .line 13
    .line 14
    iget-object p0, p0, LJ6/m;->d:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, LC3/w;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    :try_start_0
    invoke-virtual {v0}, Landroid/media/AudioTrack;->flush()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/media/AudioTrack;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    new-instance v0, LK3/w;

    .line 40
    .line 41
    invoke-direct {v0, p0}, LK3/w;-><init>(LC3/w;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 45
    .line 46
    .line 47
    :cond_0
    sget-object v0, LK3/x;->q:Ljava/lang/Object;

    .line 48
    .line 49
    monitor-enter v0

    .line 50
    :try_start_1
    sget p0, LK3/x;->s:I

    .line 51
    .line 52
    add-int/lit8 p0, p0, -0x1

    .line 53
    .line 54
    sput p0, LK3/x;->s:I

    .line 55
    .line 56
    if-nez p0, :cond_1

    .line 57
    .line 58
    sget-object p0, LK3/x;->r:Ljava/util/concurrent/ScheduledExecutorService;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    invoke-interface {p0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 64
    .line 65
    .line 66
    sput-object v2, LK3/x;->r:Ljava/util/concurrent/ScheduledExecutorService;

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catchall_0
    move-exception p0

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    :goto_0
    monitor-exit v0

    .line 72
    return-void

    .line 73
    :goto_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    throw p0

    .line 75
    :catchall_1
    move-exception v0

    .line 76
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v3}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v3}, Ljava/lang/Thread;->isAlive()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_2

    .line 89
    .line 90
    new-instance v3, LK3/w;

    .line 91
    .line 92
    invoke-direct {v3, p0}, LK3/w;-><init>(LC3/w;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 96
    .line 97
    .line 98
    :cond_2
    sget-object v1, LK3/x;->q:Ljava/lang/Object;

    .line 99
    .line 100
    monitor-enter v1

    .line 101
    :try_start_2
    sget p0, LK3/x;->s:I

    .line 102
    .line 103
    add-int/lit8 p0, p0, -0x1

    .line 104
    .line 105
    sput p0, LK3/x;->s:I

    .line 106
    .line 107
    if-nez p0, :cond_3

    .line 108
    .line 109
    sget-object p0, LK3/x;->r:Ljava/util/concurrent/ScheduledExecutorService;

    .line 110
    .line 111
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    invoke-interface {p0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 115
    .line 116
    .line 117
    sput-object v2, LK3/x;->r:Ljava/util/concurrent/ScheduledExecutorService;

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :catchall_2
    move-exception p0

    .line 121
    goto :goto_3

    .line 122
    :cond_3
    :goto_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 123
    throw v0

    .line 124
    :goto_3
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 125
    throw p0

    .line 126
    :pswitch_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, LJ6/m;->b:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v0, LJ6/q;

    .line 132
    .line 133
    iget-object v1, v0, LJ6/q;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 134
    .line 135
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    if-nez v1, :cond_4

    .line 140
    .line 141
    const-string v1, "addEntity 1"

    .line 142
    .line 143
    invoke-static {v1}, LJ6/q;->d(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    :cond_4
    iget-object v1, v0, LJ6/q;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 147
    .line 148
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    iget-object v3, p0, LJ6/m;->c:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v3, LM6/d;

    .line 155
    .line 156
    iget-object v3, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 157
    .line 158
    iget-object p0, p0, LJ6/m;->d:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast p0, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 161
    .line 162
    invoke-virtual {v2, v3, p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->addEntity(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 163
    .line 164
    .line 165
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 166
    .line 167
    .line 168
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 169
    .line 170
    .line 171
    sget-boolean p0, LJ6/q;->o:Z

    .line 172
    .line 173
    if-eqz p0, :cond_5

    .line 174
    .line 175
    goto/16 :goto_a

    .line 176
    .line 177
    :cond_5
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->getItemsPersistentIDs()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    const/4 v2, 0x0

    .line 186
    if-eqz p0, :cond_6

    .line 187
    .line 188
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    goto :goto_4

    .line 193
    :cond_6
    move-object v3, v2

    .line 194
    :goto_4
    if-eqz v3, :cond_e

    .line 195
    .line 196
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->size()J

    .line 201
    .line 202
    .line 203
    move-result-wide v3

    .line 204
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    if-nez v5, :cond_7

    .line 209
    .line 210
    const-string v5, "addEntity 2"

    .line 211
    .line 212
    invoke-static {v5}, LJ6/q;->d(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    :cond_7
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 216
    .line 217
    .line 218
    move-result-object v5

    .line 219
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    const/4 v6, 0x0

    .line 224
    invoke-virtual {v5, p0, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->setIdsToAdd(Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;Z)V

    .line 225
    .line 226
    .line 227
    const-wide/16 v5, 0x0

    .line 228
    .line 229
    cmp-long p0, v5, v3

    .line 230
    .line 231
    if-gtz p0, :cond_d

    .line 232
    .line 233
    move-wide v7, v5

    .line 234
    :goto_5
    sget-boolean p0, LJ6/q;->o:Z

    .line 235
    .line 236
    if-eqz p0, :cond_8

    .line 237
    .line 238
    const/16 p0, 0xa

    .line 239
    .line 240
    int-to-long v9, p0

    .line 241
    rem-long v9, v7, v9

    .line 242
    .line 243
    cmp-long p0, v9, v5

    .line 244
    .line 245
    if-nez p0, :cond_8

    .line 246
    .line 247
    goto :goto_a

    .line 248
    :cond_8
    long-to-int p0, v7

    .line 249
    invoke-virtual {v0}, LJ6/q;->c()Z

    .line 250
    .line 251
    .line 252
    move-result v9

    .line 253
    if-eqz v9, :cond_b

    .line 254
    .line 255
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 256
    .line 257
    .line 258
    move-result-object v9

    .line 259
    invoke-virtual {v9, p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->getItemAtIdx(I)Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    if-eqz p0, :cond_9

    .line 264
    .line 265
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 266
    .line 267
    .line 268
    move-result-object v9

    .line 269
    goto :goto_6

    .line 270
    :cond_9
    move-object v9, v2

    .line 271
    :goto_6
    if-eqz v9, :cond_a

    .line 272
    .line 273
    :try_start_4
    invoke-static {p0}, LC6/a;->g(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/BasePlaybackItem;

    .line 274
    .line 275
    .line 276
    move-result-object v9
    :try_end_4
    .catch LA6/b; {:try_start_4 .. :try_end_4} :catch_0

    .line 277
    goto :goto_7

    .line 278
    :catch_0
    move-exception v9

    .line 279
    invoke-virtual {v9}, Ljava/lang/Throwable;->printStackTrace()V

    .line 280
    .line 281
    .line 282
    move-object v9, v2

    .line 283
    :goto_7
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 284
    .line 285
    .line 286
    goto :goto_9

    .line 287
    :cond_a
    :goto_8
    move-object v9, v2

    .line 288
    goto :goto_9

    .line 289
    :cond_b
    const-string p0, "getEntityAtIdx"

    .line 290
    .line 291
    invoke-static {p0}, LJ6/q;->d(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    goto :goto_8

    .line 295
    :goto_9
    if-eqz v9, :cond_c

    .line 296
    .line 297
    new-instance p0, LJ6/a;

    .line 298
    .line 299
    invoke-direct {p0, v9, v2}, LJ6/a;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0, p0}, LJ6/q;->b(LJ6/a;)V

    .line 303
    .line 304
    .line 305
    :cond_c
    cmp-long p0, v7, v3

    .line 306
    .line 307
    if-eqz p0, :cond_d

    .line 308
    .line 309
    const-wide/16 v9, 0x1

    .line 310
    .line 311
    add-long/2addr v7, v9

    .line 312
    goto :goto_5

    .line 313
    :cond_d
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 314
    .line 315
    .line 316
    :cond_e
    invoke-virtual {v0}, LJ6/q;->saveActiveSession()V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v0}, LJ6/q;->e()V

    .line 320
    .line 321
    .line 322
    :goto_a
    return-void

    .line 323
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
