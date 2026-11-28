.class Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ScanRequest"
.end annotation


# instance fields
.field private mIsIncrementScan:Z

.field private mQuit:Z

.field private mScanCancelListender:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScanCancelListender;

.field private mState:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

.field private final stopWatch:Lorg/apache/commons/lang3/time/StopWatch;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;->SCAN_WAITING:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mState:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mQuit:Z

    .line 12
    .line 13
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mIsIncrementScan:Z

    .line 14
    .line 15
    new-instance p1, Lorg/apache/commons/lang3/time/StopWatch;

    .line 16
    .line 17
    invoke-direct {p1}, Lorg/apache/commons/lang3/time/StopWatch;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->stopWatch:Lorg/apache/commons/lang3/time/StopWatch;

    .line 21
    .line 22
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mIsIncrementScan:Z

    .line 23
    .line 24
    return-void
.end method

.method private scanFileSystem(Z)I
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageUtils;->initSDcardPathList(Landroid/content/Context;)[Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 16
    .line 17
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const-string v3, "PATH"

    .line 22
    .line 23
    invoke-virtual {v1, v3, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getSringArraySharedPreference(Ljava/lang/String;Landroid/content/Context;)[Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, ""

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    array-length v3, v1

    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    :cond_0
    filled-new-array {v2}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    :cond_1
    :try_start_0
    new-instance v3, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 45
    .line 46
    .line 47
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 48
    .line 49
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageUtils;->getExtarlStorageModleList(Landroid/content/Context;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    :cond_2
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_3

    .line 70
    .line 71
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;

    .line 76
    .line 77
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->getPath()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    invoke-interface {v3, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-nez v6, :cond_2

    .line 86
    .line 87
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->getPath()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :catchall_0
    move-exception v3

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    invoke-interface {v3, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    check-cast v3, [Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    .line 103
    move-object v0, v3

    .line 104
    goto :goto_2

    .line 105
    :goto_1
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    :goto_2
    const/4 v3, 0x0

    .line 109
    aget-object v4, v1, v3

    .line 110
    .line 111
    const-string v5, "scanf_null"

    .line 112
    .line 113
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    const/4 v5, 0x1

    .line 118
    if-eqz v4, :cond_4

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_4
    aget-object v4, v1, v3

    .line 122
    .line 123
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_5

    .line 128
    .line 129
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 130
    .line 131
    iput-boolean v5, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isFilterFile:Z

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_5
    aget-object v2, v1, v3

    .line 135
    .line 136
    const-string v4, "~!@"

    .line 137
    .line 138
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    if-nez v2, :cond_6

    .line 143
    .line 144
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 145
    .line 146
    iput-boolean v3, v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isFilterFile:Z

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 150
    .line 151
    iput-boolean v5, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isFilterFile:Z

    .line 152
    .line 153
    :goto_3
    move-object v1, v0

    .line 154
    :goto_4
    invoke-static {}, Lcom/hiby/music/sdk/util/ExceptionWriteHelper;->getInstance()Lcom/hiby/music/sdk/util/ExceptionWriteHelper;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-virtual {v2}, Lcom/hiby/music/sdk/util/ExceptionWriteHelper;->setStateScaning()V

    .line 159
    .line 160
    .line 161
    new-instance v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 162
    .line 163
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;-><init>()V

    .line 164
    .line 165
    .line 166
    const-string v4, "/"

    .line 167
    .line 168
    iput-object v4, v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 169
    .line 170
    array-length v4, v1

    .line 171
    int-to-float v4, v4

    .line 172
    const/high16 v6, 0x3f800000    # 1.0f

    .line 173
    .line 174
    div-float/2addr v6, v4

    .line 175
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 176
    .line 177
    iget-object v4, v4, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanner:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    .line 178
    .line 179
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->scanStart()V

    .line 180
    .line 181
    .line 182
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 183
    .line 184
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)Landroid/content/Context;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    invoke-static {v4}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/HiddenFoldersStorage;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    invoke-virtual {v4}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getAllPaths()Ljava/util/List;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    new-instance v7, Ljava/util/ArrayList;

    .line 197
    .line 198
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 199
    .line 200
    .line 201
    array-length v8, v1

    .line 202
    const/4 v9, 0x0

    .line 203
    const/4 v10, 0x0

    .line 204
    :goto_5
    if-ge v9, v8, :cond_c

    .line 205
    .line 206
    aget-object v11, v1, v9

    .line 207
    .line 208
    if-eqz v4, :cond_8

    .line 209
    .line 210
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 211
    .line 212
    .line 213
    move-result v12

    .line 214
    if-nez v12, :cond_8

    .line 215
    .line 216
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 217
    .line 218
    .line 219
    move-result-object v12

    .line 220
    :goto_6
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 221
    .line 222
    .line 223
    move-result v13

    .line 224
    if-eqz v13, :cond_8

    .line 225
    .line 226
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v10

    .line 230
    check-cast v10, Ljava/lang/String;

    .line 231
    .line 232
    invoke-virtual {v11, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 233
    .line 234
    .line 235
    move-result v10

    .line 236
    if-eqz v10, :cond_7

    .line 237
    .line 238
    const/4 v10, 0x1

    .line 239
    goto :goto_7

    .line 240
    :cond_7
    const/4 v10, 0x0

    .line 241
    goto :goto_6

    .line 242
    :cond_8
    :goto_7
    if-eqz v10, :cond_9

    .line 243
    .line 244
    goto :goto_8

    .line 245
    :cond_9
    invoke-interface {v7, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    iget-object v12, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 249
    .line 250
    iget-object v13, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanner:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    .line 251
    .line 252
    iget-boolean v12, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isFilterFile:Z

    .line 253
    .line 254
    invoke-virtual {v13, v11, v5, v6, v12}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->scan(Ljava/lang/String;ZFZ)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 255
    .line 256
    .line 257
    move-result-object v11

    .line 258
    if-eqz v11, :cond_b

    .line 259
    .line 260
    iget-object v12, v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 261
    .line 262
    if-nez v12, :cond_a

    .line 263
    .line 264
    new-instance v12, Ljava/util/ArrayList;

    .line 265
    .line 266
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 267
    .line 268
    .line 269
    iput-object v12, v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 270
    .line 271
    :cond_a
    iget-object v12, v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 272
    .line 273
    invoke-interface {v12, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    :cond_b
    :goto_8
    add-int/lit8 v9, v9, 0x1

    .line 277
    .line 278
    goto :goto_5

    .line 279
    :cond_c
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 280
    .line 281
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanner:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    .line 282
    .line 283
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->scanDone()V

    .line 284
    .line 285
    .line 286
    invoke-static {}, Lcom/hiby/music/sdk/util/ExceptionWriteHelper;->getInstance()Lcom/hiby/music/sdk/util/ExceptionWriteHelper;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    invoke-virtual {v1}, Lcom/hiby/music/sdk/util/ExceptionWriteHelper;->setStateScanCompleted()V

    .line 291
    .line 292
    .line 293
    if-eqz p1, :cond_d

    .line 294
    .line 295
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getInstances()Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getFilterRootFolder()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    invoke-static {p1, v2, v7}, Lcom/auraudio/music/smartplayer/plugin/localesource/IncrementalFolderTreeMerger;->merge(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/util/List;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    goto :goto_9

    .line 308
    :cond_d
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 309
    .line 310
    invoke-static {p1, v2, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$200(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;[Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 311
    .line 312
    .line 313
    move-result-object p1

    .line 314
    :goto_9
    new-instance v0, Lcom/google/gson/Gson;

    .line 315
    .line 316
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 324
    .line 325
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 329
    .line 330
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanner:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    .line 331
    .line 332
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->writeData(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 336
    .line 337
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanner:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    .line 338
    .line 339
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->shutdown()V

    .line 340
    .line 341
    .line 342
    return v3
.end method


# virtual methods
.method public getState()Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mState:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 2
    .line 3
    return-object v0
.end method

.method public quitAndListener(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScanCancelListender;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mState:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mState:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 5
    .line 6
    sget-object v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;->SCAN_DONE:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mScanCancelListender:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScanCancelListender;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScanCancelListender;->onCancelComplete()V

    .line 16
    .line 17
    .line 18
    :goto_0
    monitor-exit v0

    .line 19
    return-void

    .line 20
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p1
.end method

.method public quitAndWait()V
    .locals 2

    .line 1
    :goto_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mQuit:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-wide/16 v0, 0xc8

    .line 6
    .line 7
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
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
    goto :goto_0

    .line 16
    :cond_0
    return-void
.end method

.method public run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mState:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;->SCANNING:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 5
    .line 6
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mState:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 7
    .line 8
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v1, v2}, LG6/g;->t(Z)V

    .line 14
    .line 15
    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    sput v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count_flac:I

    .line 18
    .line 19
    sput v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count_wav:I

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 24
    .line 25
    iget-boolean v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mIsIncrementScan:Z

    .line 26
    .line 27
    invoke-direct {v0, v1, v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;-><init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 34
    .line 35
    .line 36
    move-result-wide v3

    .line 37
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->scanFileCallbackList:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-eqz v5, :cond_0

    .line 48
    .line 49
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    check-cast v5, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 54
    .line 55
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;->onScanStart()V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mIsIncrementScan:Z

    .line 60
    .line 61
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->scanFileSystem(Z)I

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;->quit()V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Create_M3U_Playlist:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 74
    .line 75
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-virtual {v0, v1, v5, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_1

    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/M3UHandler;->getInstance()Lcom/auraudio/music/smartplayer/utils/M3UHandler;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/utils/M3UHandler;->createM3UPlayList()V

    .line 90
    .line 91
    .line 92
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/M3UHandler;->getInstance()Lcom/auraudio/music/smartplayer/utils/M3UHandler;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/utils/M3UHandler;->close()V

    .line 97
    .line 98
    .line 99
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->scanFileCallbackList:Ljava/util/List;

    .line 100
    .line 101
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-eqz v1, :cond_2

    .line 110
    .line 111
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    check-cast v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 116
    .line 117
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;->onScanEnd()V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getInstances()Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->reFreshFilterRootFolder()V

    .line 126
    .line 127
    .line 128
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 129
    .line 130
    .line 131
    move-result-wide v0

    .line 132
    sub-long/2addr v0, v3

    .line 133
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->access$100()Lorg/apache/log4j/Logger;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    new-instance v4, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 140
    .line 141
    .line 142
    const-string v5, "ScanFile Time Spend :"

    .line 143
    .line 144
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-wide/16 v5, 0x3e8

    .line 148
    .line 149
    div-long/2addr v0, v5

    .line 150
    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v5, "s,song_count_flac: "

    .line 154
    .line 155
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    sget v5, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count_flac:I

    .line 159
    .line 160
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string v5, ",song_count_wav: "

    .line 164
    .line 165
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    sget v5, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count_wav:I

    .line 169
    .line 170
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v5, " ,songsCount:"

    .line 174
    .line 175
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    sget v5, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count:I

    .line 179
    .line 180
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    const-string v3, "ScanFile"

    .line 191
    .line 192
    new-instance v4, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 195
    .line 196
    .line 197
    const-string v5, "Time Spend :"

    .line 198
    .line 199
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    const-string v0, "s,song_count_flac: "

    .line 206
    .line 207
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    sget v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count_flac:I

    .line 211
    .line 212
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    const-string v0, ",song_count_wav: "

    .line 216
    .line 217
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    sget v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count_wav:I

    .line 221
    .line 222
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 230
    .line 231
    .line 232
    const/4 v0, 0x1

    .line 233
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mQuit:Z

    .line 234
    .line 235
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mState:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 236
    .line 237
    monitor-enter v1

    .line 238
    :try_start_1
    sget-object v3, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;->SCAN_DONE:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 239
    .line 240
    iput-object v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mState:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 241
    .line 242
    sput-boolean v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isSorting:Z

    .line 243
    .line 244
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    invoke-virtual {v2, v0}, LG6/g;->t(Z)V

    .line 249
    .line 250
    .line 251
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->mScanCancelListender:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScanCancelListender;

    .line 252
    .line 253
    if-eqz v0, :cond_3

    .line 254
    .line 255
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScanCancelListender;->onCancelComplete()V

    .line 256
    .line 257
    .line 258
    goto :goto_2

    .line 259
    :catchall_0
    move-exception v0

    .line 260
    goto :goto_3

    .line 261
    :cond_3
    :goto_2
    monitor-exit v1

    .line 262
    return-void

    .line 263
    :goto_3
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 264
    throw v0

    .line 265
    :catchall_1
    move-exception v1

    .line 266
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 267
    throw v1
.end method
