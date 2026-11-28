.class public final synthetic LC3/m0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LC3/m0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LC3/m0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LC3/m0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, LC3/m0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC3/m0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LJ6/q;

    .line 9
    .line 10
    invoke-virtual {v0}, LJ6/q;->c()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_5

    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, LC3/m0;->c:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const-wide/16 v4, 0x0

    .line 37
    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Lcom/apple/android/music/model/CollectionItemView;

    .line 45
    .line 46
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 47
    .line 48
    .line 49
    move-result-wide v6

    .line 50
    cmp-long v4, v6, v4

    .line 51
    .line 52
    if-nez v4, :cond_0

    .line 53
    .line 54
    invoke-static {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/a;->a(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-eqz v3, :cond_0

    .line 59
    .line 60
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_6

    .line 69
    .line 70
    new-instance v2, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;

    .line 71
    .line 72
    const/4 v3, 0x0

    .line 73
    new-array v6, v3, [Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 74
    .line 75
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, [Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 80
    .line 81
    array-length v6, v1

    .line 82
    invoke-static {v1, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, [Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 87
    .line 88
    invoke-direct {v2, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;-><init>([Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;)V

    .line 89
    .line 90
    .line 91
    iget-object v1, v0, LJ6/q;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 92
    .line 93
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->importItems(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;)Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapPtr;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapPtr;->get()Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;->size()J

    .line 106
    .line 107
    .line 108
    move-result-wide v6

    .line 109
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapPtr;->get()Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;->size()J

    .line 114
    .line 115
    .line 116
    cmp-long v2, v6, v4

    .line 117
    .line 118
    if-lez v2, :cond_4

    .line 119
    .line 120
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-eqz v2, :cond_4

    .line 129
    .line 130
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 135
    .line 136
    :try_start_0
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapPtr;->get()Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    invoke-virtual {v4, v5}, Lcom/apple/android/mediaservices/javanative/common/StringIntUnorderedMap$StringIntUnorderedMapNative;->at(Ljava/lang/String;)J

    .line 145
    .line 146
    .line 147
    move-result-wide v4

    .line 148
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    if-eqz v6, :cond_2

    .line 153
    .line 154
    iget-object v7, v0, LJ6/q;->m:LJ6/d;

    .line 155
    .line 156
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    iget-object v7, v7, LJ6/d;->a:LJ6/b;

    .line 160
    .line 161
    iget-object v7, v7, LJ6/b;->e:LJ6/r;

    .line 162
    .line 163
    invoke-virtual {v7, v3, v6, v4, v5}, LJ6/r;->b(ZLjava/lang/String;J)V

    .line 164
    .line 165
    .line 166
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :catch_0
    move-exception v4

    .line 170
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    new-instance v5, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    const-string v6, "Exception while trying to get the persistentId of the item imported "

    .line 177
    .line 178
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const-string v2, " "

    .line 185
    .line 186
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    if-eqz v2, :cond_3

    .line 197
    .line 198
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    if-eqz v4, :cond_3

    .line 203
    .line 204
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    invoke-virtual {v4, v2}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->log(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    :cond_3
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 215
    .line 216
    .line 217
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_5
    const-string p0, "importItems"

    .line 226
    .line 227
    invoke-static {p0}, LJ6/q;->d(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    :cond_6
    :goto_2
    return-void

    .line 231
    :pswitch_0
    iget-object v0, p0, LC3/m0;->b:Ljava/lang/Object;

    .line 232
    .line 233
    check-cast v0, LC3/n0$a;

    .line 234
    .line 235
    iget-object p0, p0, LC3/m0;->c:Ljava/lang/Object;

    .line 236
    .line 237
    check-cast p0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 238
    .line 239
    monitor-enter v0

    .line 240
    :try_start_1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 241
    .line 242
    .line 243
    move-result p0

    .line 244
    if-eqz p0, :cond_7

    .line 245
    .line 246
    iget-object p0, v0, LC3/n0$a;->b:Landroid/net/wifi/WifiManager$WifiLock;

    .line 247
    .line 248
    if-eqz p0, :cond_7

    .line 249
    .line 250
    invoke-virtual {p0}, Landroid/net/wifi/WifiManager$WifiLock;->release()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 251
    .line 252
    .line 253
    goto :goto_3

    .line 254
    :catchall_0
    move-exception p0

    .line 255
    goto :goto_4

    .line 256
    :cond_7
    :goto_3
    monitor-exit v0

    .line 257
    return-void

    .line 258
    :goto_4
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 259
    throw p0

    .line 260
    nop

    .line 261
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
