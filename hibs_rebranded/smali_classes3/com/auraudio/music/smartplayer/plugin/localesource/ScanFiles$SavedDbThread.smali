.class Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SavedDbThread"
.end annotation


# instance fields
.field count:I

.field private mIsIncrementScan:Z

.field volatile mQuit:Z

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 2
    .line 3
    const-string p1, "SavedDbThread"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->count:I

    .line 10
    .line 11
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->mIsIncrementScan:Z

    .line 12
    .line 13
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->mQuit:Z

    .line 14
    .line 15
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->mIsIncrementScan:Z

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public quit()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->mQuit:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 5
    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Thread;->join()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catch_0
    move-exception v0

    .line 12
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    return-void
.end method

.method public run()V
    .locals 9

    .line 1
    const-string v0, "/"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$400(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    sput-boolean v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->isSorting:Z

    .line 10
    .line 11
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->beginTransaction()V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$100()Lorg/apache/log4j/Logger;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const-string v3, "SavedDbThread start"

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v3, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    :cond_0
    :goto_0
    const/4 v4, 0x1

    .line 34
    :try_start_0
    iget-boolean v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->mQuit:Z

    .line 35
    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 39
    .line 40
    iget-object v5, v5, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 41
    .line 42
    invoke-virtual {v5}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-nez v5, :cond_2

    .line 47
    .line 48
    :cond_1
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 49
    .line 50
    iget-object v5, v5, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 51
    .line 52
    invoke-virtual {v5}, Ljava/util/concurrent/LinkedBlockingQueue;->take()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 57
    .line 58
    if-eqz v5, :cond_0

    .line 59
    .line 60
    iget v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->count:I

    .line 61
    .line 62
    add-int/2addr v6, v4

    .line 63
    iput v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->count:I

    .line 64
    .line 65
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->checkValid()Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-eqz v6, :cond_0

    .line 70
    .line 71
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    invoke-interface {v6, v5}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getKeyForSort(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    invoke-interface {v7, v6, v1}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 84
    .line 85
    .line 86
    move-result-wide v7

    .line 87
    iput-wide v7, v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 88
    .line 89
    iget-object v7, v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 90
    .line 91
    invoke-static {v7, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameNoExt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-interface {v8, v7}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->StringToAscII3(Ljava/lang/String;)J

    .line 100
    .line 101
    .line 102
    move-result-wide v7

    .line 103
    iput-wide v7, v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciifilename:J

    .line 104
    .line 105
    invoke-static {v2, v6, v5}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$500(Ljava/util/Map;ILcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 106
    .line 107
    .line 108
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 109
    .line 110
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;)Landroid/content/Context;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/meta/Style;->createStyleForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 115
    .line 116
    .line 117
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 118
    .line 119
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;)Landroid/content/Context;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/meta/Artist;->createArtistForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 124
    .line 125
    .line 126
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 127
    .line 128
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;)Landroid/content/Context;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/meta/Album;->createAlbumForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 133
    .line 134
    .line 135
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 136
    .line 137
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;)Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->createAlbumArtistForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 142
    .line 143
    .line 144
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    invoke-virtual {v5}, Ljava/lang/Thread;->interrupt()V

    .line 153
    .line 154
    .line 155
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$100()Lorg/apache/log4j/Logger;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    const-string v6, "SavedDbThread end 0"

    .line 160
    .line 161
    invoke-virtual {v5, v6}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 165
    .line 166
    iget-object v5, v5, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 167
    .line 168
    invoke-virtual {v5}, Ljava/util/concurrent/LinkedBlockingQueue;->poll()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 173
    .line 174
    :goto_1
    if-eqz v5, :cond_4

    .line 175
    .line 176
    iget v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->count:I

    .line 177
    .line 178
    add-int/2addr v6, v4

    .line 179
    iput v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->count:I

    .line 180
    .line 181
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->checkValid()Z

    .line 182
    .line 183
    .line 184
    move-result v6

    .line 185
    if-eqz v6, :cond_3

    .line 186
    .line 187
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    invoke-interface {v6, v5}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getKeyForSort(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    .line 192
    .line 193
    .line 194
    move-result v6

    .line 195
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 196
    .line 197
    .line 198
    move-result-object v7

    .line 199
    invoke-interface {v7, v6, v1}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 200
    .line 201
    .line 202
    move-result-wide v7

    .line 203
    iput-wide v7, v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 204
    .line 205
    iget-object v7, v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 206
    .line 207
    invoke-static {v7, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameNoExt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v7

    .line 211
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 212
    .line 213
    .line 214
    move-result-object v8

    .line 215
    invoke-interface {v8, v7}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->StringToAscII3(Ljava/lang/String;)J

    .line 216
    .line 217
    .line 218
    move-result-wide v7

    .line 219
    iput-wide v7, v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciifilename:J

    .line 220
    .line 221
    invoke-static {v2, v6, v5}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$500(Ljava/util/Map;ILcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 222
    .line 223
    .line 224
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 225
    .line 226
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;)Landroid/content/Context;

    .line 227
    .line 228
    .line 229
    move-result-object v6

    .line 230
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/meta/Style;->createStyleForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 231
    .line 232
    .line 233
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 234
    .line 235
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;)Landroid/content/Context;

    .line 236
    .line 237
    .line 238
    move-result-object v6

    .line 239
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/meta/Artist;->createArtistForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 240
    .line 241
    .line 242
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 243
    .line 244
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;)Landroid/content/Context;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/meta/Album;->createAlbumForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 249
    .line 250
    .line 251
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 252
    .line 253
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;)Landroid/content/Context;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->createAlbumArtistForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 258
    .line 259
    .line 260
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    :cond_3
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 264
    .line 265
    iget-object v5, v5, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 266
    .line 267
    invoke-virtual {v5}, Ljava/util/concurrent/LinkedBlockingQueue;->poll()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v5

    .line 271
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 272
    .line 273
    goto :goto_1

    .line 274
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Style;->saveAll()V

    .line 275
    .line 276
    .line 277
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Artist;->saveAll()V

    .line 278
    .line 279
    .line 280
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Album;->saveAll()V

    .line 281
    .line 282
    .line 283
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->saveAll()V

    .line 284
    .line 285
    .line 286
    sput-boolean v4, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->isSorting:Z

    .line 287
    .line 288
    iget v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->count:I

    .line 289
    .line 290
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->maxSortProgress:I

    .line 291
    .line 292
    sput v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->curSortProgress:I

    .line 293
    .line 294
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$600(Ljava/util/Map;)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v2}, Ljava/util/Map;->clear()V

    .line 298
    .line 299
    .line 300
    sget v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->maxSortProgress:I

    .line 301
    .line 302
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->curSortProgress:I

    .line 303
    .line 304
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->setTransactionSuccessful()V

    .line 305
    .line 306
    .line 307
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 308
    .line 309
    .line 310
    invoke-static {}, LG6/e;->f()V

    .line 311
    .line 312
    .line 313
    :try_start_1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->mIsIncrementScan:Z

    .line 314
    .line 315
    if-eqz v0, :cond_5

    .line 316
    .line 317
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;->addNewRecentAddFile(Ljava/util/List;)V

    .line 318
    .line 319
    .line 320
    goto :goto_3

    .line 321
    :catch_1
    move-exception v0

    .line 322
    goto :goto_2

    .line 323
    :cond_5
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;->updateRecentAddFile(Ljava/util/List;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 324
    .line 325
    .line 326
    goto :goto_3

    .line 327
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 328
    .line 329
    .line 330
    :goto_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->access$100()Lorg/apache/log4j/Logger;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    new-instance v1, Ljava/lang/StringBuilder;

    .line 335
    .line 336
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 337
    .line 338
    .line 339
    const-string v2, "SavedDbThread end. count = "

    .line 340
    .line 341
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    iget v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$SavedDbThread;->count:I

    .line 345
    .line 346
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    return-void
.end method
