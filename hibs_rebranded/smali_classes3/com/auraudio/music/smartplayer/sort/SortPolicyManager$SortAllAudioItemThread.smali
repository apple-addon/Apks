.class Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SortAllAudioItemThread"
.end annotation


# instance fields
.field count:I

.field volatile mQuit:Z

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 2
    .line 3
    const-string p1, "SortAllAudioItemThread"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->count:I

    .line 10
    .line 11
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->mQuit:Z

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public quit()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->mQuit:Z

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->access$000(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-boolean v1, v0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->isSorting:Z

    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->scanFileCallbackList:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;->onScanStart()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->beginTransaction()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->access$100(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)Lorg/apache/log4j/Logger;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v2, "SortAllAudioItemThread start"

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Style;->clearCache()V

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Artist;->clearCache()V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Album;->clearCache()V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->clearCache()V

    .line 57
    .line 58
    .line 59
    new-instance v0, Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 62
    .line 63
    .line 64
    new-instance v2, Lcom/activeandroid/query/Select;

    .line 65
    .line 66
    invoke-direct {v2}, Lcom/activeandroid/query/Select;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    const-class v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 74
    .line 75
    invoke-virtual {v2, v3}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v2}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    const/4 v3, 0x0

    .line 84
    :goto_1
    const/4 v4, 0x1

    .line 85
    :try_start_0
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-ge v3, v5, :cond_2

    .line 90
    .line 91
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 96
    .line 97
    if-eqz v5, :cond_1

    .line 98
    .line 99
    iget v6, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->count:I

    .line 100
    .line 101
    add-int/2addr v6, v4

    .line 102
    iput v6, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->count:I

    .line 103
    .line 104
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->checkValid()Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-eqz v6, :cond_1

    .line 109
    .line 110
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 111
    .line 112
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    invoke-interface {v6, v5}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getKeyForSort(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    iget-object v7, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 121
    .line 122
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    invoke-interface {v7, v6, v1}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 127
    .line 128
    .line 129
    move-result-wide v7

    .line 130
    iput-wide v7, v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 131
    .line 132
    iget-object v7, v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 133
    .line 134
    const-string v8, "/"

    .line 135
    .line 136
    invoke-static {v7, v8}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameNoExt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    iget-object v8, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 141
    .line 142
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    invoke-interface {v8, v7}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->StringToAscII3(Ljava/lang/String;)J

    .line 147
    .line 148
    .line 149
    move-result-wide v7

    .line 150
    iput-wide v7, v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciifilename:J

    .line 151
    .line 152
    invoke-static {v0, v6, v5}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->access$200(Ljava/util/Map;ILcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 153
    .line 154
    .line 155
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 156
    .line 157
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->access$300(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)Landroid/content/Context;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/meta/Style;->createStyleForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 162
    .line 163
    .line 164
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 165
    .line 166
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->access$300(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)Landroid/content/Context;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/meta/Artist;->createArtistForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 171
    .line 172
    .line 173
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 174
    .line 175
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->access$300(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)Landroid/content/Context;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/meta/Album;->createAlbumForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 180
    .line 181
    .line 182
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 183
    .line 184
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->access$300(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)Landroid/content/Context;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    invoke-static {v6, v5}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->createAlbumArtistForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 189
    .line 190
    .line 191
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 192
    .line 193
    goto :goto_1

    .line 194
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    .line 199
    .line 200
    .line 201
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 202
    .line 203
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->access$100(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)Lorg/apache/log4j/Logger;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    const-string v3, "SortAllAudioItemThread end 0"

    .line 208
    .line 209
    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Style;->saveAll()V

    .line 213
    .line 214
    .line 215
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Artist;->saveAll()V

    .line 216
    .line 217
    .line 218
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Album;->saveAll()V

    .line 219
    .line 220
    .line 221
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->saveAll()V

    .line 222
    .line 223
    .line 224
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 225
    .line 226
    iput-boolean v4, v2, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->isSorting:Z

    .line 227
    .line 228
    iget v3, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->count:I

    .line 229
    .line 230
    iput v3, v2, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->maxSortProgress:I

    .line 231
    .line 232
    iput v1, v2, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->curSortProgress:I

    .line 233
    .line 234
    invoke-static {v2, v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->access$400(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;Ljava/util/Map;)V

    .line 235
    .line 236
    .line 237
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 238
    .line 239
    .line 240
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 241
    .line 242
    iget v1, v0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->maxSortProgress:I

    .line 243
    .line 244
    iput v1, v0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->curSortProgress:I

    .line 245
    .line 246
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->setTransactionSuccessful()V

    .line 247
    .line 248
    .line 249
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 250
    .line 251
    .line 252
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->scanFileCallbackList:Ljava/util/List;

    .line 253
    .line 254
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-eqz v1, :cond_3

    .line 263
    .line 264
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    check-cast v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 269
    .line 270
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;->onScanEnd()V

    .line 271
    .line 272
    .line 273
    goto :goto_2

    .line 274
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 275
    .line 276
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->access$500(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)V

    .line 277
    .line 278
    .line 279
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 280
    .line 281
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->access$100(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)Lorg/apache/log4j/Logger;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    new-instance v1, Ljava/lang/StringBuilder;

    .line 286
    .line 287
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 288
    .line 289
    .line 290
    const-string v2, "SortAllAudioItemThread end. count = "

    .line 291
    .line 292
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    iget v2, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;->count:I

    .line 296
    .line 297
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    return-void
.end method
