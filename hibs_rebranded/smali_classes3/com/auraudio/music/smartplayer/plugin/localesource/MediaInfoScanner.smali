.class public Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScannerRejectHandler;,
        Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;,
        Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;,
        Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$DirScannerRejectHandler;,
        Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanFileExecutor;,
        Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanDirExecutor;
    }
.end annotation


# static fields
.field public static final LOG_GROUP:Ljava/lang/String; = "Scanner"

.field private static final MAX_DIR_LEVEL:I = 0x14

.field public static final TAG:Ljava/lang/String; = "Scanner"

.field static cueFileTypeToExtension:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field static filterStartwords:[Ljava/lang/String;

.field static logger:Lorg/apache/log4j/Logger;

.field public static final preScanDirs:[Ljava/lang/String;

.field static final specialDircetory:[Ljava/lang/String;

.field static final supportStartwords:[Ljava/lang/String;


# instance fields
.field fileLimit:I

.field private filter_len:I

.field private isIncrementScan:Z

.field private is_filter_len:Z

.field private is_filter_size:Z

.field private mContext:Landroid/content/Context;

.field private mCurrentDirLevel:I

.field private mFileThreadPool:Ljava/util/concurrent/ThreadPoolExecutor;

.field private mLastScanRootFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

.field private mMediaCount:I

.field private mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

.field private mShutDown:Z

.field private onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v0, "."

    .line 10
    .line 11
    filled-new-array {v0}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->filterStartwords:[Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "Android"

    .line 18
    .line 19
    const-string v1, "data"

    .line 20
    .line 21
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->supportStartwords:[Ljava/lang/String;

    .line 26
    .line 27
    const-string v0, "fm.xiami.main"

    .line 28
    .line 29
    const-string v1, "com.auraudio.music"

    .line 30
    .line 31
    const-string v2, "com.netease.cloudmusic"

    .line 32
    .line 33
    const-string v3, "com.tencent.qqmusic"

    .line 34
    .line 35
    const-string v4, "cn.kuwo.player"

    .line 36
    .line 37
    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->specialDircetory:[Ljava/lang/String;

    .line 42
    .line 43
    new-instance v0, Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 49
    .line 50
    new-instance v0, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v1, "/Baidu_music/download"

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    new-instance v0, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v1, "/Baidu_music/offlinecache"

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    new-instance v0, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v1, "/ttpod/song"

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    new-instance v0, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string v1, "/qqmusic"

    .line 142
    .line 143
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    new-instance v0, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 153
    .line 154
    .line 155
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v1, "/kgmusic/download"

    .line 167
    .line 168
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    new-instance v0, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    const-string v1, "/kuwoMusic"

    .line 192
    .line 193
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v7

    .line 200
    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->preScanDirs:[Ljava/lang/String;

    .line 205
    .line 206
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 207
    .line 208
    const-string v1, "WAVE"

    .line 209
    .line 210
    const-string v2, "wav"

    .line 211
    .line 212
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 216
    .line 217
    const-string v1, "MP3"

    .line 218
    .line 219
    const-string v2, "mp3"

    .line 220
    .line 221
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 225
    .line 226
    const-string v1, "BINARY"

    .line 227
    .line 228
    const-string v2, "bin"

    .line 229
    .line 230
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;)V
    .locals 11

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->is_filter_size:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->is_filter_len:Z

    .line 8
    .line 9
    const v1, 0xea60

    .line 10
    .line 11
    .line 12
    iput v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->filter_len:I

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mMediaCount:I

    .line 15
    .line 16
    const/16 v1, 0x1f4

    .line 17
    .line 18
    iput v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->fileLimit:I

    .line 19
    .line 20
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mShutDown:Z

    .line 21
    .line 22
    iput v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mCurrentDirLevel:I

    .line 23
    .line 24
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->isIncrementScan:Z

    .line 25
    .line 26
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 27
    .line 28
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    new-instance v10, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 37
    .line 38
    const/4 v2, 0x2

    .line 39
    if-ge v0, v2, :cond_0

    .line 40
    .line 41
    const/4 v4, 0x2

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move v4, v0

    .line 44
    :goto_0
    sget-object v7, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 45
    .line 46
    new-instance v8, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 47
    .line 48
    invoke-direct {v8, v1}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>(I)V

    .line 49
    .line 50
    .line 51
    new-instance v9, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScannerRejectHandler;

    .line 52
    .line 53
    invoke-direct {v9, p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScannerRejectHandler;-><init>(Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;)V

    .line 54
    .line 55
    .line 56
    const/4 v3, 0x0

    .line 57
    const-wide/16 v5, 0x3c

    .line 58
    .line 59
    move-object v2, v10

    .line 60
    invoke-direct/range {v2 .. v9}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/RejectedExecutionHandler;)V

    .line 61
    .line 62
    .line 63
    iput-object v10, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mFileThreadPool:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 64
    .line 65
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/NameString;->Limit_size:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 74
    .line 75
    const/4 v2, 0x1

    .line 76
    invoke-virtual {p2, v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->is_filter_size:Z

    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/NameString;->Limit_length:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {p2, v0, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->is_filter_len:Z

    .line 93
    .line 94
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->lambda$saveFilePathToMetaed$0(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->scanFile(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private findFolderByPath(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_1
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 15
    .line 16
    if-nez p1, :cond_2

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_4

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 34
    .line 35
    invoke-direct {p0, v1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->findFolderByPath(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_4
    return-object v0
.end method

.method private fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 15
    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iput-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 23
    .line 24
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    iput-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 29
    .line 30
    :cond_2
    return-object p1
.end method

.method private getCueAudioFile(Lvd/j;Ljava/io/File;)Ljava/io/File;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_7

    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    goto/16 :goto_0

    .line 7
    .line 8
    :cond_0
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_7

    .line 13
    .line 14
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    :cond_1
    new-instance v2, Ljava/io/File;

    .line 41
    .line 42
    new-instance v3, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v4, "/"

    .line 55
    .line 56
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    const-wide/16 v3, 0x400

    .line 74
    .line 75
    if-eqz v1, :cond_3

    .line 76
    .line 77
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->is_filter_size:Z

    .line 78
    .line 79
    if-eqz p1, :cond_2

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/io/File;->length()J

    .line 82
    .line 83
    .line 84
    move-result-wide p1

    .line 85
    div-long/2addr p1, v3

    .line 86
    iget v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->fileLimit:I

    .line 87
    .line 88
    int-to-long v3, v1

    .line 89
    cmp-long v1, p1, v3

    .line 90
    .line 91
    if-gez v1, :cond_2

    .line 92
    .line 93
    return-object v0

    .line 94
    :cond_2
    return-object v2

    .line 95
    :cond_3
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-eqz v1, :cond_5

    .line 104
    .line 105
    new-instance v2, Ljava/io/File;

    .line 106
    .line 107
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    invoke-static {v5, v1}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_5

    .line 123
    .line 124
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->is_filter_size:Z

    .line 125
    .line 126
    if-eqz p1, :cond_4

    .line 127
    .line 128
    invoke-virtual {v2}, Ljava/io/File;->length()J

    .line 129
    .line 130
    .line 131
    move-result-wide p1

    .line 132
    div-long/2addr p1, v3

    .line 133
    iget v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->fileLimit:I

    .line 134
    .line 135
    int-to-long v3, v1

    .line 136
    cmp-long v1, p1, v3

    .line 137
    .line 138
    if-gez v1, :cond_4

    .line 139
    .line 140
    return-object v0

    .line 141
    :cond_4
    return-object v2

    .line 142
    :cond_5
    new-instance v1, Ljava/io/File;

    .line 143
    .line 144
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    sget-object v2, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 149
    .line 150
    invoke-virtual {p1}, Lvd/j;->c()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    check-cast p1, Ljava/lang/String;

    .line 159
    .line 160
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-eqz p1, :cond_7

    .line 172
    .line 173
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->is_filter_size:Z

    .line 174
    .line 175
    if-eqz p1, :cond_6

    .line 176
    .line 177
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 178
    .line 179
    .line 180
    move-result-wide p1

    .line 181
    div-long/2addr p1, v3

    .line 182
    iget v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->fileLimit:I

    .line 183
    .line 184
    int-to-long v2, v2

    .line 185
    cmp-long v4, p1, v2

    .line 186
    .line 187
    if-gez v4, :cond_6

    .line 188
    .line 189
    return-object v0

    .line 190
    :cond_6
    return-object v1

    .line 191
    :cond_7
    :goto_0
    return-object v0
.end method

.method public static getFileSize(Ljava/io/File;)J
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    const/4 v2, 0x0

    .line 11
    :goto_0
    array-length v3, p0

    .line 12
    if-ge v2, v3, :cond_2

    .line 13
    .line 14
    aget-object v3, p0, v2

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/io/File;->isDirectory()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    aget-object v3, p0, v2

    .line 23
    .line 24
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->getFileSize(Ljava/io/File;)J

    .line 25
    .line 26
    .line 27
    move-result-wide v3

    .line 28
    :goto_1
    add-long/2addr v0, v3

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    const-wide/16 v3, 0x1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    return-wide v0
.end method

.method private getStartLocationOfCueTrack(Lvd/p;)I
    .locals 1

    .line 1
    invoke-virtual {p1}, Lvd/p;->d()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 19
    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lvd/k;

    .line 25
    .line 26
    invoke-virtual {p1}, Lvd/k;->b()Lvd/o;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lvd/o;->b()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    mul-int/lit8 v0, v0, 0x3c

    .line 35
    .line 36
    invoke-virtual {p1}, Lvd/k;->b()Lvd/o;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lvd/o;->c()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    add-int/2addr v0, p1

    .line 45
    mul-int/lit16 v0, v0, 0x3e8

    .line 46
    .line 47
    return v0

    .line 48
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 49
    return p1
.end method

.method private handleFileDataForCue(Lvd/j;Ljava/io/File;Lvd/c;ILjava/util/List;Z)Ljava/util/ArrayList;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvd/j;",
            "Ljava/io/File;",
            "Lvd/c;",
            "I",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;Z)",
            "Ljava/util/ArrayList<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p6, :cond_0

    .line 7
    .line 8
    move-object p6, p2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->getCueAudioFile(Lvd/j;Ljava/io/File;)Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object p6

    .line 14
    :goto_0
    const/4 v1, 0x0

    .line 15
    if-nez p6, :cond_1

    .line 16
    .line 17
    sget-object p2, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 18
    .line 19
    new-instance p3, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string p4, "parse FileData failed, no audio file found. : "

    .line 25
    .line 26
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-object v1

    .line 44
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    .line 45
    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    invoke-interface {v2, p6}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;->onScanning(Ljava/io/File;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {p6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    if-nez v2, :cond_3

    .line 64
    .line 65
    sget-object p1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 66
    .line 67
    new-instance p3, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string p4, "parse cue file failed, getMetaInfo failed. : "

    .line 73
    .line 74
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    return-object v1

    .line 92
    :cond_3
    invoke-interface {p5, p6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-nez v3, :cond_4

    .line 97
    .line 98
    invoke-interface {p5, p6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    :cond_4
    const/4 p5, 0x1

    .line 102
    add-int/2addr p4, p5

    .line 103
    invoke-virtual {p1}, Lvd/j;->e()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    move-object v3, v1

    .line 112
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-eqz v4, :cond_18

    .line 117
    .line 118
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Lvd/p;

    .line 123
    .line 124
    new-instance v4, Lcom/hiby/music/sdk/MediaInfo;

    .line 125
    .line 126
    invoke-direct {v4}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1}, Lvd/p;->m()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {p3}, Lvd/c;->n()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 140
    .line 141
    if-nez v5, :cond_7

    .line 142
    .line 143
    iget-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 144
    .line 145
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    if-nez v5, :cond_6

    .line 150
    .line 151
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 152
    .line 153
    sget v6, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 154
    .line 155
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    iget-object v6, v2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 160
    .line 161
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    if-eqz v5, :cond_5

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_5
    iget-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 169
    .line 170
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_6
    :goto_2
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 174
    .line 175
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    sget v6, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 180
    .line 181
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_7
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 189
    .line 190
    .line 191
    move-result v5

    .line 192
    if-nez v5, :cond_9

    .line 193
    .line 194
    iget-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 195
    .line 196
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 197
    .line 198
    sget v7, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 199
    .line 200
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v5

    .line 208
    if-eqz v5, :cond_8

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_8
    new-instance v5, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 214
    .line 215
    .line 216
    iget-object v6, v4, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 217
    .line 218
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    sget-object v6, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {p2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v6

    .line 230
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v5

    .line 237
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_9
    :goto_3
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 241
    .line 242
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    sget v6, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 247
    .line 248
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v5

    .line 252
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 253
    .line 254
    :goto_4
    invoke-virtual {v1}, Lvd/p;->i()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    if-eqz v5, :cond_a

    .line 259
    .line 260
    invoke-virtual {v1}, Lvd/p;->i()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    goto :goto_5

    .line 265
    :cond_a
    invoke-virtual {p3}, Lvd/c;->l()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    :goto_5
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 270
    .line 271
    if-nez v5, :cond_d

    .line 272
    .line 273
    iget-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 274
    .line 275
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 276
    .line 277
    .line 278
    move-result v5

    .line 279
    if-nez v5, :cond_c

    .line 280
    .line 281
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 282
    .line 283
    sget v6, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 284
    .line 285
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v5

    .line 289
    iget-object v6, v2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 290
    .line 291
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    if-eqz v5, :cond_b

    .line 296
    .line 297
    goto :goto_6

    .line 298
    :cond_b
    iget-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 299
    .line 300
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 301
    .line 302
    goto :goto_7

    .line 303
    :cond_c
    :goto_6
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 304
    .line 305
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 306
    .line 307
    .line 308
    move-result-object v5

    .line 309
    sget v6, Lcom/auraudio/music/smartplayer/R$string;->db_artist_name:I

    .line 310
    .line 311
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v5

    .line 315
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 316
    .line 317
    goto :goto_7

    .line 318
    :cond_d
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 319
    .line 320
    .line 321
    move-result v5

    .line 322
    if-nez v5, :cond_e

    .line 323
    .line 324
    iget-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 325
    .line 326
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 327
    .line 328
    sget v7, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 329
    .line 330
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v6

    .line 334
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v5

    .line 338
    if-eqz v5, :cond_f

    .line 339
    .line 340
    :cond_e
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 341
    .line 342
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    sget v6, Lcom/auraudio/music/smartplayer/R$string;->db_artist_name:I

    .line 347
    .line 348
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v5

    .line 352
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 353
    .line 354
    :cond_f
    :goto_7
    iget-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 355
    .line 356
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 357
    .line 358
    if-nez v5, :cond_12

    .line 359
    .line 360
    iget-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 361
    .line 362
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 363
    .line 364
    .line 365
    move-result v5

    .line 366
    if-nez v5, :cond_11

    .line 367
    .line 368
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 369
    .line 370
    sget v6, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 371
    .line 372
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v5

    .line 376
    iget-object v6, v2, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 377
    .line 378
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v5

    .line 382
    if-eqz v5, :cond_10

    .line 383
    .line 384
    goto :goto_8

    .line 385
    :cond_10
    iget-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 386
    .line 387
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 388
    .line 389
    goto :goto_9

    .line 390
    :cond_11
    :goto_8
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 391
    .line 392
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 393
    .line 394
    .line 395
    move-result-object v5

    .line 396
    sget v6, Lcom/auraudio/music/smartplayer/R$string;->db_album_artist_name:I

    .line 397
    .line 398
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v5

    .line 402
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 403
    .line 404
    goto :goto_9

    .line 405
    :cond_12
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 406
    .line 407
    .line 408
    move-result v5

    .line 409
    if-nez v5, :cond_13

    .line 410
    .line 411
    iget-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 412
    .line 413
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 414
    .line 415
    sget v7, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 416
    .line 417
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v6

    .line 421
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v5

    .line 425
    if-eqz v5, :cond_14

    .line 426
    .line 427
    :cond_13
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 428
    .line 429
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 430
    .line 431
    .line 432
    move-result-object v5

    .line 433
    sget v6, Lcom/auraudio/music/smartplayer/R$string;->db_album_artist_name:I

    .line 434
    .line 435
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v5

    .line 439
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 440
    .line 441
    :cond_14
    :goto_9
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v5

    .line 445
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 446
    .line 447
    iget-wide v5, v2, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 448
    .line 449
    iput-wide v5, v4, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 450
    .line 451
    iget-wide v5, v2, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 452
    .line 453
    iput-wide v5, v4, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 454
    .line 455
    iget v5, v2, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 456
    .line 457
    iput v5, v4, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 458
    .line 459
    iget v5, v2, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 460
    .line 461
    iput v5, v4, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 462
    .line 463
    iget-wide v5, v2, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 464
    .line 465
    iput-wide v5, v4, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 466
    .line 467
    iget-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 468
    .line 469
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 470
    .line 471
    iget v5, v2, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 472
    .line 473
    iput v5, v4, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 474
    .line 475
    iget-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 476
    .line 477
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 478
    .line 479
    .line 480
    move-result v5

    .line 481
    if-nez v5, :cond_16

    .line 482
    .line 483
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 484
    .line 485
    sget v6, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 486
    .line 487
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v5

    .line 491
    iget-object v6, v2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 492
    .line 493
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 494
    .line 495
    .line 496
    move-result v5

    .line 497
    if-eqz v5, :cond_15

    .line 498
    .line 499
    goto :goto_a

    .line 500
    :cond_15
    iget-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 501
    .line 502
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 503
    .line 504
    goto :goto_b

    .line 505
    :cond_16
    :goto_a
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 506
    .line 507
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 508
    .line 509
    .line 510
    move-result-object v5

    .line 511
    sget v6, Lcom/auraudio/music/smartplayer/R$string;->db_style_name:I

    .line 512
    .line 513
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v5

    .line 517
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 518
    .line 519
    :goto_b
    iget-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 520
    .line 521
    iput-object v5, v4, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 522
    .line 523
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->getStartLocationOfCueTrack(Lvd/p;)I

    .line 524
    .line 525
    .line 526
    move-result v1

    .line 527
    iput v1, v4, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 528
    .line 529
    iput p5, v4, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 530
    .line 531
    iput p5, v4, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 532
    .line 533
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object v1

    .line 537
    iput-object v1, v4, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 538
    .line 539
    if-eqz v3, :cond_17

    .line 540
    .line 541
    iget v1, v4, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 542
    .line 543
    iget v5, v3, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 544
    .line 545
    sub-int/2addr v1, v5

    .line 546
    iput v1, v3, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 547
    .line 548
    :cond_17
    add-int/lit8 v1, p4, 0x1

    .line 549
    .line 550
    iput p4, v4, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 551
    .line 552
    iput p4, v4, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    .line 553
    .line 554
    iget p4, v2, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    .line 555
    .line 556
    iput p4, v4, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    .line 557
    .line 558
    invoke-virtual {p6}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object p4

    .line 562
    invoke-direct {p0, v4, p4}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 563
    .line 564
    .line 565
    move-result-object v3

    .line 566
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 567
    .line 568
    .line 569
    move p4, v1

    .line 570
    move-object v1, v3

    .line 571
    goto/16 :goto_1

    .line 572
    .line 573
    :cond_18
    if-eqz v1, :cond_19

    .line 574
    .line 575
    iget p1, v2, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 576
    .line 577
    iget p2, v1, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 578
    .line 579
    sub-int/2addr p1, p2

    .line 580
    iput p1, v1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 581
    .line 582
    :cond_19
    invoke-virtual {p6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object p1

    .line 586
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->saveFilePathToMetaed(Ljava/lang/String;)V

    .line 587
    .line 588
    .line 589
    return-object v0
.end method

.method private handleMutilFileDataCue(Ljava/io/File;Lvd/c;Ljava/util/List;Z)Ljava/util/ArrayList;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Lvd/c;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;Z)",
            "Ljava/util/ArrayList<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Lvd/c;->h()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_6

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    goto/16 :goto_3

    .line 19
    .line 20
    :cond_0
    const-string v2, "\u5df2\u5b58\u5728\u8be5\u6587\u4ef6, \u5ffd\u7565\u540e\u7eedmeta, path:"

    .line 21
    .line 22
    if-eqz p4, :cond_1

    .line 23
    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    :try_start_0
    iget-boolean v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->isIncrementScan:Z

    .line 27
    .line 28
    if-eqz v3, :cond_3

    .line 29
    .line 30
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v3, v4}, Lcom/hiby/music/sdk/DatabaseImpl;->isExistsMetaedFilePath(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    new-instance v3, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v2}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    .line 66
    return-object v0

    .line 67
    :catchall_0
    move-exception v2

    .line 68
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    :cond_2
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-eqz v4, :cond_3

    .line 81
    .line 82
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    check-cast v4, Lvd/j;

    .line 87
    .line 88
    invoke-direct {p0, v4, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->getCueAudioFile(Lvd/j;Ljava/io/File;)Ljava/io/File;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    if-eqz v4, :cond_2

    .line 93
    .line 94
    :try_start_1
    iget-boolean v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->isIncrementScan:Z

    .line 95
    .line 96
    if-eqz v5, :cond_2

    .line 97
    .line 98
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    invoke-virtual {v5, v6}, Lcom/hiby/music/sdk/DatabaseImpl;->isExistsMetaedFilePath(Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    if-eqz v5, :cond_2

    .line 111
    .line 112
    new-instance v5, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    invoke-static {v4}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 132
    .line 133
    .line 134
    return-object v0

    .line 135
    :catchall_1
    move-exception v4

    .line 136
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_3
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    const/4 v2, 0x0

    .line 145
    :cond_4
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-eqz v3, :cond_6

    .line 150
    .line 151
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    move-object v4, v3

    .line 156
    check-cast v4, Lvd/j;

    .line 157
    .line 158
    move-object v3, p0

    .line 159
    move-object v5, p1

    .line 160
    move-object v6, p2

    .line 161
    move v7, v2

    .line 162
    move-object v8, p3

    .line 163
    move v9, p4

    .line 164
    invoke-direct/range {v3 .. v9}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->handleFileDataForCue(Lvd/j;Ljava/io/File;Lvd/c;ILjava/util/List;Z)Ljava/util/ArrayList;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    if-eqz v3, :cond_4

    .line 169
    .line 170
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    if-eqz v4, :cond_5

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_5
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    add-int/2addr v2, v4

    .line 182
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 183
    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_6
    :goto_3
    return-object v0
.end method

.method private isCommonAudioFile(Ljava/lang/String;)Z
    .locals 5

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_AudioFile_Common:[Ljava/lang/String;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    :goto_0
    if-ge v3, v1, :cond_1

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    invoke-virtual {v4, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    :goto_1
    return v2
.end method

.method private isIgnore(Ljava/io/File;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lorg/apache/commons/io/FilenameUtils;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    const-string v2, "cue"

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v0, "."

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance v0, Ljava/io/File;

    .line 35
    .line 36
    new-instance v2, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v3, ".cue"

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_0

    .line 61
    .line 62
    new-instance v0, Ljava/io/File;

    .line 63
    .line 64
    new-instance v2, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string p1, ".CUE"

    .line 73
    .line 74
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_1

    .line 89
    .line 90
    :cond_0
    const/4 v1, 0x1

    .line 91
    :cond_1
    return v1
.end method

.method private isSonyLocalFile(Ljava/lang/String;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v0, ".hsc"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    :goto_0
    return p1
.end method

.method private static synthetic lambda$saveFilePathToMetaed$0(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/hiby/music/sdk/DatabaseImpl;->saveFilePathToMetaed(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private saveFilePathToMetaed(Ljava/lang/String;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Lc7/a;->b()Lc7/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lc7/a;->a()Ld7/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ld7/d;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/smartplayer/plugin/localesource/a;

    .line 14
    .line 15
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/a;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method private scanFile(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const-string p1, "Scanner"

    .line 7
    .line 8
    const-string p2, "mPolicy is null."

    .line 9
    .line 10
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    if-nez p1, :cond_1

    .line 15
    .line 16
    const-string p2, "file is null."

    .line 17
    .line 18
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onScanError(Ljava/io/File;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;->onScanning(Ljava/io/File;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 30
    .line 31
    .line 32
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->isIncrementScan:Z

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v0, v2}, Lcom/hiby/music/sdk/DatabaseImpl;->isExistsMetaedFilePath(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    new-instance v0, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v2, "\u5df2\u5b58\u5728\u8be5\u6587\u4ef6, \u5ffd\u7565\u540e\u7eedmeta, path:"

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    .line 73
    .line 74
    return v1

    .line 75
    :catchall_0
    move-exception v0

    .line 76
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    if-nez p2, :cond_4

    .line 88
    .line 89
    sget-object p2, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 90
    .line 91
    new-instance v0, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v2, "get file meta failed : "

    .line 97
    .line 98
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    return v1

    .line 116
    :cond_4
    iput v1, p2, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 117
    .line 118
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 119
    .line 120
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-nez v0, :cond_5

    .line 125
    .line 126
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 127
    .line 128
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 129
    .line 130
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    iget-object v2, p2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_6

    .line 141
    .line 142
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 143
    .line 144
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 149
    .line 150
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    iput-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 155
    .line 156
    :cond_6
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 157
    .line 158
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-nez v0, :cond_7

    .line 163
    .line 164
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 165
    .line 166
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 167
    .line 168
    sget v3, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 169
    .line 170
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_8

    .line 179
    .line 180
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 181
    .line 182
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->db_artist_name:I

    .line 187
    .line 188
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    iput-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 193
    .line 194
    :cond_8
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 195
    .line 196
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-nez v0, :cond_9

    .line 201
    .line 202
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 203
    .line 204
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 205
    .line 206
    sget v3, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 207
    .line 208
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_a

    .line 217
    .line 218
    :cond_9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 219
    .line 220
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->db_style_name:I

    .line 225
    .line 226
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    iput-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 231
    .line 232
    :cond_a
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->is_filter_len:Z

    .line 233
    .line 234
    if-eqz v0, :cond_b

    .line 235
    .line 236
    iget v0, p2, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 237
    .line 238
    iget v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->filter_len:I

    .line 239
    .line 240
    if-ge v0, v2, :cond_b

    .line 241
    .line 242
    sget-object p1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 243
    .line 244
    new-instance v0, Ljava/lang/StringBuilder;

    .line 245
    .line 246
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 247
    .line 248
    .line 249
    const-string v2, "tag-s ignore audio "

    .line 250
    .line 251
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    iget-object p2, p2, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 255
    .line 256
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    const-string p2, " because of duration filter."

    .line 260
    .line 261
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object p2

    .line 268
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    return v1

    .line 272
    :cond_b
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 273
    .line 274
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->useMediaFile()Z

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-eqz v0, :cond_c

    .line 279
    .line 280
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 281
    .line 282
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onScanMediaFile(Ljava/io/File;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 283
    .line 284
    .line 285
    goto :goto_0

    .line 286
    :cond_c
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    iget p2, p2, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 291
    .line 292
    iput p2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->audiotype:I

    .line 293
    .line 294
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 295
    .line 296
    invoke-interface {p2, p1, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onScanAudioFile(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 297
    .line 298
    .line 299
    :goto_0
    const/4 p1, 0x1

    .line 300
    return p1
.end method

.method private scanImpl(Ljava/lang/String;ZFZ)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p4

    .line 10
    .line 11
    iget-boolean v5, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->isIncrementScan:Z

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mLastScanRootFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 16
    .line 17
    if-nez v5, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getInstances()Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getFilterRootFolder()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    iput-object v5, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mLastScanRootFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 28
    .line 29
    :cond_0
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 30
    .line 31
    const/4 v6, 0x0

    .line 32
    if-nez v5, :cond_1

    .line 33
    .line 34
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 35
    .line 36
    const-string v2, "No Scan Policy, we will not do the scan."

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-object v6

    .line 42
    :cond_1
    iget v5, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mCurrentDirLevel:I

    .line 43
    .line 44
    add-int/lit8 v7, v5, 0x1

    .line 45
    .line 46
    iput v7, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mCurrentDirLevel:I

    .line 47
    .line 48
    const/16 v7, 0x14

    .line 49
    .line 50
    if-le v5, v7, :cond_2

    .line 51
    .line 52
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 53
    .line 54
    const-string v2, "path touch MAX_DIR_LEVEL"

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 60
    .line 61
    invoke-interface {v0, v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onProgress(F)V

    .line 62
    .line 63
    .line 64
    return-object v6

    .line 65
    :cond_2
    const-string v5, "/sys"

    .line 66
    .line 67
    invoke-virtual {v0, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-nez v5, :cond_3

    .line 72
    .line 73
    const-string v5, "/proc"

    .line 74
    .line 75
    invoke-virtual {v0, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-eqz v5, :cond_4

    .line 80
    .line 81
    :cond_3
    move v5, v3

    .line 82
    move-object v2, v6

    .line 83
    goto/16 :goto_1b

    .line 84
    .line 85
    :cond_4
    iget-boolean v5, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mShutDown:Z

    .line 86
    .line 87
    if-eqz v5, :cond_5

    .line 88
    .line 89
    return-object v6

    .line 90
    :cond_5
    new-instance v5, Ljava/io/File;

    .line 91
    .line 92
    invoke-direct {v5, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-eqz v7, :cond_6

    .line 100
    .line 101
    invoke-virtual {v5}, Ljava/io/File;->canRead()Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    if-eqz v7, :cond_6

    .line 106
    .line 107
    invoke-virtual {v5}, Ljava/io/File;->isDirectory()Z

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    if-nez v7, :cond_7

    .line 112
    .line 113
    :cond_6
    move v5, v3

    .line 114
    move-object v2, v6

    .line 115
    goto/16 :goto_1a

    .line 116
    .line 117
    :cond_7
    iget-object v7, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    .line 118
    .line 119
    if-eqz v7, :cond_8

    .line 120
    .line 121
    invoke-interface {v7, v5}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;->onScanning(Ljava/io/File;)V

    .line 122
    .line 123
    .line 124
    :cond_8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 125
    .line 126
    .line 127
    invoke-virtual {v5}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    if-eqz v5, :cond_9

    .line 132
    .line 133
    array-length v7, v5

    .line 134
    if-nez v7, :cond_a

    .line 135
    .line 136
    :cond_9
    move v5, v3

    .line 137
    move-object v2, v6

    .line 138
    goto/16 :goto_19

    .line 139
    .line 140
    :cond_a
    new-instance v7, Ljava/util/ArrayList;

    .line 141
    .line 142
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 143
    .line 144
    .line 145
    new-instance v8, Ljava/util/ArrayList;

    .line 146
    .line 147
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 148
    .line 149
    .line 150
    new-instance v9, Ljava/util/ArrayList;

    .line 151
    .line 152
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 153
    .line 154
    .line 155
    new-instance v10, Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 158
    .line 159
    .line 160
    new-instance v11, Ljava/util/ArrayList;

    .line 161
    .line 162
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 163
    .line 164
    .line 165
    new-instance v12, Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 168
    .line 169
    .line 170
    new-instance v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 171
    .line 172
    invoke-direct {v12}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;-><init>()V

    .line 173
    .line 174
    .line 175
    iput-object v0, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 176
    .line 177
    iget-boolean v13, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->isIncrementScan:Z

    .line 178
    .line 179
    const/4 v14, 0x0

    .line 180
    if-eqz v13, :cond_c

    .line 181
    .line 182
    iget-object v13, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mLastScanRootFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 183
    .line 184
    if-eqz v13, :cond_c

    .line 185
    .line 186
    invoke-direct {v1, v13, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->findFolderByPath(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 187
    .line 188
    .line 189
    move-result-object v13

    .line 190
    if-eqz v13, :cond_b

    .line 191
    .line 192
    iget v13, v13, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 193
    .line 194
    iput v13, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 195
    .line 196
    goto :goto_0

    .line 197
    :cond_b
    iput v14, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 198
    .line 199
    goto :goto_0

    .line 200
    :cond_c
    iput v14, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 201
    .line 202
    :goto_0
    iput v14, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 203
    .line 204
    new-instance v13, Ljava/util/ArrayList;

    .line 205
    .line 206
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 207
    .line 208
    .line 209
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 210
    .line 211
    .line 212
    array-length v15, v5

    .line 213
    const/4 v6, 0x0

    .line 214
    const/16 v16, 0x0

    .line 215
    .line 216
    :goto_1
    const-string v14, "cue"

    .line 217
    .line 218
    const/16 v17, 0x1

    .line 219
    .line 220
    if-ge v6, v15, :cond_2d

    .line 221
    .line 222
    move/from16 v18, v15

    .line 223
    .line 224
    aget-object v15, v5, v6

    .line 225
    .line 226
    move-object/from16 v19, v5

    .line 227
    .line 228
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    .line 229
    .line 230
    if-eqz v5, :cond_d

    .line 231
    .line 232
    invoke-interface {v5, v15}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;->onScanning(Ljava/io/File;)V

    .line 233
    .line 234
    .line 235
    :cond_d
    invoke-static {}, Lcom/hiby/music/sdk/util/ExceptionWriteHelper;->getInstance()Lcom/hiby/music/sdk/util/ExceptionWriteHelper;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    move-object/from16 v20, v13

    .line 240
    .line 241
    invoke-virtual {v15}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v13

    .line 245
    invoke-virtual {v5, v13}, Lcom/hiby/music/sdk/util/ExceptionWriteHelper;->setScaningPath(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    if-eqz v2, :cond_1a

    .line 249
    .line 250
    invoke-virtual {v15}, Ljava/io/File;->isDirectory()Z

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    if-eqz v5, :cond_1a

    .line 255
    .line 256
    invoke-virtual {v15}, Ljava/io/File;->isHidden()Z

    .line 257
    .line 258
    .line 259
    move-result v5

    .line 260
    if-nez v5, :cond_1a

    .line 261
    .line 262
    invoke-virtual {v15}, Ljava/io/File;->canRead()Z

    .line 263
    .line 264
    .line 265
    move-result v5

    .line 266
    if-eqz v5, :cond_1a

    .line 267
    .line 268
    if-eqz v4, :cond_19

    .line 269
    .line 270
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v5

    .line 274
    sget-object v13, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->filterStartwords:[Ljava/lang/String;

    .line 275
    .line 276
    array-length v14, v13

    .line 277
    const/4 v2, 0x0

    .line 278
    :goto_2
    if-ge v2, v14, :cond_f

    .line 279
    .line 280
    move/from16 v21, v14

    .line 281
    .line 282
    aget-object v14, v13, v2

    .line 283
    .line 284
    invoke-virtual {v5, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 285
    .line 286
    .line 287
    move-result v14

    .line 288
    if-eqz v14, :cond_e

    .line 289
    .line 290
    const/4 v2, 0x1

    .line 291
    goto :goto_3

    .line 292
    :cond_e
    add-int/lit8 v2, v2, 0x1

    .line 293
    .line 294
    move/from16 v14, v21

    .line 295
    .line 296
    goto :goto_2

    .line 297
    :cond_f
    const/4 v2, 0x0

    .line 298
    :goto_3
    iget-object v13, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 299
    .line 300
    invoke-static {v13}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/HiddenFoldersStorage;

    .line 301
    .line 302
    .line 303
    move-result-object v13

    .line 304
    invoke-virtual {v13}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getAllPaths()Ljava/util/List;

    .line 305
    .line 306
    .line 307
    move-result-object v13

    .line 308
    if-eqz v13, :cond_12

    .line 309
    .line 310
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 311
    .line 312
    .line 313
    move-result v14

    .line 314
    if-nez v14, :cond_12

    .line 315
    .line 316
    invoke-interface {v13}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 317
    .line 318
    .line 319
    move-result-object v13

    .line 320
    :goto_4
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 321
    .line 322
    .line 323
    move-result v14

    .line 324
    if-eqz v14, :cond_12

    .line 325
    .line 326
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v14

    .line 330
    check-cast v14, Ljava/lang/String;

    .line 331
    .line 332
    move-object/from16 v21, v13

    .line 333
    .line 334
    sget-object v13, Ljava/io/File;->separator:Ljava/lang/String;

    .line 335
    .line 336
    invoke-virtual {v14, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 337
    .line 338
    .line 339
    move-result v13

    .line 340
    xor-int/lit8 v13, v13, 0x1

    .line 341
    .line 342
    if-eqz v13, :cond_11

    .line 343
    .line 344
    invoke-virtual {v5, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result v13

    .line 348
    if-eqz v13, :cond_10

    .line 349
    .line 350
    :goto_5
    const/16 v16, 0x1

    .line 351
    .line 352
    goto :goto_6

    .line 353
    :cond_10
    move-object/from16 v13, v21

    .line 354
    .line 355
    const/16 v16, 0x0

    .line 356
    .line 357
    goto :goto_4

    .line 358
    :cond_11
    invoke-virtual {v15}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v13

    .line 362
    invoke-virtual {v13, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 363
    .line 364
    .line 365
    move-result v13

    .line 366
    if-eqz v13, :cond_10

    .line 367
    .line 368
    goto :goto_5

    .line 369
    :cond_12
    :goto_6
    if-eqz v16, :cond_13

    .line 370
    .line 371
    goto/16 :goto_c

    .line 372
    .line 373
    :cond_13
    if-eqz v2, :cond_14

    .line 374
    .line 375
    goto/16 :goto_c

    .line 376
    .line 377
    :cond_14
    const-string v2, "record"

    .line 378
    .line 379
    invoke-virtual {v5, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    if-eqz v2, :cond_15

    .line 384
    .line 385
    goto/16 :goto_c

    .line 386
    .line 387
    :cond_15
    const-string v2, "meizumap"

    .line 388
    .line 389
    invoke-virtual {v5, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 390
    .line 391
    .line 392
    move-result v2

    .line 393
    if-eqz v2, :cond_16

    .line 394
    .line 395
    goto/16 :goto_c

    .line 396
    .line 397
    :cond_16
    invoke-virtual {v15}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    if-eqz v2, :cond_19

    .line 402
    .line 403
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v5

    .line 407
    sget-object v13, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->supportStartwords:[Ljava/lang/String;

    .line 408
    .line 409
    const/4 v14, 0x0

    .line 410
    aget-object v3, v13, v14

    .line 411
    .line 412
    invoke-virtual {v5, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 413
    .line 414
    .line 415
    move-result v3

    .line 416
    if-eqz v3, :cond_17

    .line 417
    .line 418
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v3

    .line 422
    aget-object v5, v13, v17

    .line 423
    .line 424
    invoke-virtual {v3, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 425
    .line 426
    .line 427
    move-result v3

    .line 428
    if-nez v3, :cond_17

    .line 429
    .line 430
    goto/16 :goto_c

    .line 431
    .line 432
    :cond_17
    invoke-virtual {v2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 433
    .line 434
    .line 435
    move-result-object v3

    .line 436
    if-eqz v3, :cond_19

    .line 437
    .line 438
    invoke-virtual {v2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 439
    .line 440
    .line 441
    move-result-object v3

    .line 442
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v3

    .line 446
    const/4 v5, 0x0

    .line 447
    aget-object v14, v13, v5

    .line 448
    .line 449
    invoke-virtual {v3, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 450
    .line 451
    .line 452
    move-result v3

    .line 453
    if-eqz v3, :cond_19

    .line 454
    .line 455
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    aget-object v3, v13, v17

    .line 460
    .line 461
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 462
    .line 463
    .line 464
    move-result v2

    .line 465
    if-eqz v2, :cond_19

    .line 466
    .line 467
    sget-object v2, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->specialDircetory:[Ljava/lang/String;

    .line 468
    .line 469
    array-length v3, v2

    .line 470
    const/4 v14, 0x0

    .line 471
    :goto_7
    if-ge v14, v3, :cond_2c

    .line 472
    .line 473
    aget-object v13, v2, v14

    .line 474
    .line 475
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v5

    .line 479
    invoke-virtual {v5, v13}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 480
    .line 481
    .line 482
    move-result v5

    .line 483
    if-eqz v5, :cond_18

    .line 484
    .line 485
    goto :goto_8

    .line 486
    :cond_18
    add-int/lit8 v14, v14, 0x1

    .line 487
    .line 488
    const/4 v5, 0x0

    .line 489
    goto :goto_7

    .line 490
    :cond_19
    :goto_8
    invoke-interface {v7, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    goto/16 :goto_c

    .line 494
    .line 495
    :cond_1a
    invoke-virtual {v15}, Ljava/io/File;->isFile()Z

    .line 496
    .line 497
    .line 498
    move-result v2

    .line 499
    if-eqz v2, :cond_2c

    .line 500
    .line 501
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 502
    .line 503
    invoke-static {v2}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/HiddenFoldersStorage;

    .line 504
    .line 505
    .line 506
    move-result-object v2

    .line 507
    invoke-virtual {v2}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getAllPaths()Ljava/util/List;

    .line 508
    .line 509
    .line 510
    move-result-object v2

    .line 511
    if-eqz v2, :cond_1d

    .line 512
    .line 513
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 514
    .line 515
    .line 516
    move-result v3

    .line 517
    if-nez v3, :cond_1d

    .line 518
    .line 519
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 520
    .line 521
    .line 522
    move-result-object v2

    .line 523
    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 524
    .line 525
    .line 526
    move-result v3

    .line 527
    if-eqz v3, :cond_1d

    .line 528
    .line 529
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    move-result-object v3

    .line 533
    check-cast v3, Ljava/lang/String;

    .line 534
    .line 535
    sget-object v5, Ljava/io/File;->separator:Ljava/lang/String;

    .line 536
    .line 537
    invoke-virtual {v3, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 538
    .line 539
    .line 540
    move-result v5

    .line 541
    xor-int/lit8 v5, v5, 0x1

    .line 542
    .line 543
    if-eqz v5, :cond_1c

    .line 544
    .line 545
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 546
    .line 547
    .line 548
    move-result-object v5

    .line 549
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 550
    .line 551
    .line 552
    move-result v3

    .line 553
    if-eqz v3, :cond_1b

    .line 554
    .line 555
    :goto_a
    const/16 v16, 0x1

    .line 556
    .line 557
    goto :goto_b

    .line 558
    :cond_1b
    const/16 v16, 0x0

    .line 559
    .line 560
    goto :goto_9

    .line 561
    :cond_1c
    invoke-virtual {v15}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 562
    .line 563
    .line 564
    move-result-object v5

    .line 565
    invoke-virtual {v5, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 566
    .line 567
    .line 568
    move-result v3

    .line 569
    if-eqz v3, :cond_1b

    .line 570
    .line 571
    goto :goto_a

    .line 572
    :cond_1d
    :goto_b
    if-eqz v16, :cond_1e

    .line 573
    .line 574
    goto/16 :goto_c

    .line 575
    .line 576
    :cond_1e
    if-eqz v4, :cond_20

    .line 577
    .line 578
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v2

    .line 582
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v2

    .line 586
    const-string v3, ".nomedia"

    .line 587
    .line 588
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 589
    .line 590
    .line 591
    move-result v2

    .line 592
    if-eqz v2, :cond_20

    .line 593
    .line 594
    const-string v2, "/Android/data"

    .line 595
    .line 596
    invoke-virtual {v0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 597
    .line 598
    .line 599
    move-result v2

    .line 600
    if-eqz v2, :cond_1f

    .line 601
    .line 602
    goto/16 :goto_c

    .line 603
    .line 604
    :cond_1f
    const/4 v2, 0x0

    .line 605
    return-object v2

    .line 606
    :cond_20
    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v2

    .line 610
    invoke-static {v2}, Lorg/apache/commons/io/FilenameUtils;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v2

    .line 614
    const-wide/16 v21, 0x400

    .line 615
    .line 616
    if-eqz v2, :cond_22

    .line 617
    .line 618
    const-string v3, "iso"

    .line 619
    .line 620
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 621
    .line 622
    .line 623
    move-result v3

    .line 624
    if-eqz v3, :cond_22

    .line 625
    .line 626
    iget-boolean v2, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->is_filter_size:Z

    .line 627
    .line 628
    if-eqz v2, :cond_21

    .line 629
    .line 630
    invoke-virtual {v15}, Ljava/io/File;->length()J

    .line 631
    .line 632
    .line 633
    move-result-wide v2

    .line 634
    div-long v2, v2, v21

    .line 635
    .line 636
    iget v5, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->fileLimit:I

    .line 637
    .line 638
    int-to-long v13, v5

    .line 639
    cmp-long v5, v2, v13

    .line 640
    .line 641
    if-gez v5, :cond_21

    .line 642
    .line 643
    goto/16 :goto_c

    .line 644
    .line 645
    :cond_21
    invoke-interface {v9, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 646
    .line 647
    .line 648
    goto/16 :goto_c

    .line 649
    .line 650
    :cond_22
    if-eqz v2, :cond_24

    .line 651
    .line 652
    const-string v3, "m3u"

    .line 653
    .line 654
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 655
    .line 656
    .line 657
    move-result v3

    .line 658
    if-nez v3, :cond_23

    .line 659
    .line 660
    const-string v3, "m3u8"

    .line 661
    .line 662
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 663
    .line 664
    .line 665
    move-result v3

    .line 666
    if-eqz v3, :cond_24

    .line 667
    .line 668
    :cond_23
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/M3UHandler;->getInstance()Lcom/auraudio/music/smartplayer/utils/M3UHandler;

    .line 669
    .line 670
    .line 671
    move-result-object v2

    .line 672
    invoke-virtual {v2, v15}, Lcom/auraudio/music/smartplayer/utils/M3UHandler;->addM3UList(Ljava/io/File;)V

    .line 673
    .line 674
    .line 675
    goto/16 :goto_c

    .line 676
    .line 677
    :cond_24
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->isCommonAudioFile(Ljava/lang/String;)Z

    .line 678
    .line 679
    .line 680
    move-result v3

    .line 681
    if-eqz v3, :cond_25

    .line 682
    .line 683
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 684
    .line 685
    .line 686
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 687
    .line 688
    .line 689
    move-result-object v5

    .line 690
    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 691
    .line 692
    .line 693
    move-result-object v13

    .line 694
    invoke-virtual {v5, v13}, Lcom/hiby/music/sdk/SmartAv;->native_getEmbeddedCue(Ljava/lang/String;)Ljava/lang/String;

    .line 695
    .line 696
    .line 697
    move-result-object v5

    .line 698
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 699
    .line 700
    .line 701
    move-result v13

    .line 702
    if-nez v13, :cond_26

    .line 703
    .line 704
    iget-boolean v13, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->isIncrementScan:Z

    .line 705
    .line 706
    if-eqz v13, :cond_26

    .line 707
    .line 708
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 709
    .line 710
    .line 711
    move-result-object v13

    .line 712
    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v0

    .line 716
    invoke-virtual {v13, v0}, Lcom/hiby/music/sdk/DatabaseImpl;->isExistsMetaedFilePath(Ljava/lang/String;)Z

    .line 717
    .line 718
    .line 719
    move-result v0

    .line 720
    if-eqz v0, :cond_26

    .line 721
    .line 722
    goto :goto_c

    .line 723
    :cond_25
    const/4 v5, 0x0

    .line 724
    :cond_26
    if-eqz v2, :cond_27

    .line 725
    .line 726
    invoke-virtual {v2, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 727
    .line 728
    .line 729
    move-result v0

    .line 730
    if-nez v0, :cond_28

    .line 731
    .line 732
    :cond_27
    if-eqz v3, :cond_2a

    .line 733
    .line 734
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 735
    .line 736
    .line 737
    move-result v0

    .line 738
    if-nez v0, :cond_2a

    .line 739
    .line 740
    :cond_28
    invoke-direct {v1, v15}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->isIgnore(Ljava/io/File;)Z

    .line 741
    .line 742
    .line 743
    move-result v0

    .line 744
    if-eqz v0, :cond_29

    .line 745
    .line 746
    goto :goto_c

    .line 747
    :cond_29
    invoke-interface {v10, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 748
    .line 749
    .line 750
    goto :goto_c

    .line 751
    :cond_2a
    if-eqz v3, :cond_2c

    .line 752
    .line 753
    iget-boolean v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->is_filter_size:Z

    .line 754
    .line 755
    if-eqz v0, :cond_2b

    .line 756
    .line 757
    invoke-virtual {v15}, Ljava/io/File;->length()J

    .line 758
    .line 759
    .line 760
    move-result-wide v2

    .line 761
    div-long v2, v2, v21

    .line 762
    .line 763
    iget v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->fileLimit:I

    .line 764
    .line 765
    int-to-long v13, v0

    .line 766
    cmp-long v0, v2, v13

    .line 767
    .line 768
    if-gez v0, :cond_2b

    .line 769
    .line 770
    goto :goto_c

    .line 771
    :cond_2b
    invoke-interface {v8, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 772
    .line 773
    .line 774
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 775
    .line 776
    .line 777
    move-result v0

    .line 778
    if-nez v0, :cond_2c

    .line 779
    .line 780
    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 781
    .line 782
    .line 783
    move-result-object v0

    .line 784
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->saveFilePathToMetaed(Ljava/lang/String;)V

    .line 785
    .line 786
    .line 787
    :cond_2c
    :goto_c
    add-int/lit8 v6, v6, 0x1

    .line 788
    .line 789
    move-object/from16 v0, p1

    .line 790
    .line 791
    move/from16 v2, p2

    .line 792
    .line 793
    move/from16 v3, p3

    .line 794
    .line 795
    move/from16 v15, v18

    .line 796
    .line 797
    move-object/from16 v5, v19

    .line 798
    .line 799
    move-object/from16 v13, v20

    .line 800
    .line 801
    goto/16 :goto_1

    .line 802
    .line 803
    :cond_2d
    move-object/from16 v20, v13

    .line 804
    .line 805
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 806
    .line 807
    .line 808
    move-result v0

    .line 809
    if-gtz v0, :cond_2f

    .line 810
    .line 811
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 812
    .line 813
    .line 814
    move-result v0

    .line 815
    if-gtz v0, :cond_2f

    .line 816
    .line 817
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 818
    .line 819
    .line 820
    move-result v0

    .line 821
    if-lez v0, :cond_2e

    .line 822
    .line 823
    goto :goto_d

    .line 824
    :cond_2e
    const/4 v2, 0x0

    .line 825
    goto :goto_e

    .line 826
    :cond_2f
    :goto_d
    const/4 v2, 0x1

    .line 827
    :goto_e
    iget-boolean v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mShutDown:Z

    .line 828
    .line 829
    if-eqz v0, :cond_30

    .line 830
    .line 831
    invoke-interface {v7}, Ljava/util/List;->clear()V

    .line 832
    .line 833
    .line 834
    invoke-interface {v8}, Ljava/util/List;->clear()V

    .line 835
    .line 836
    .line 837
    invoke-interface {v10}, Ljava/util/List;->clear()V

    .line 838
    .line 839
    .line 840
    invoke-interface {v11}, Ljava/util/List;->clear()V

    .line 841
    .line 842
    .line 843
    invoke-interface {v9}, Ljava/util/List;->clear()V

    .line 844
    .line 845
    .line 846
    const/4 v2, 0x0

    .line 847
    return-object v2

    .line 848
    :cond_30
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 849
    .line 850
    .line 851
    move-result-object v3

    .line 852
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 853
    .line 854
    .line 855
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 856
    .line 857
    .line 858
    move-result-object v5

    .line 859
    :goto_f
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 860
    .line 861
    .line 862
    move-result v0

    .line 863
    if-eqz v0, :cond_35

    .line 864
    .line 865
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 866
    .line 867
    .line 868
    move-result-object v0

    .line 869
    move-object v6, v0

    .line 870
    check-cast v6, Ljava/io/File;

    .line 871
    .line 872
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    .line 873
    .line 874
    if-eqz v0, :cond_31

    .line 875
    .line 876
    invoke-interface {v0, v6}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;->onScanning(Ljava/io/File;)V

    .line 877
    .line 878
    .line 879
    :cond_31
    iget-boolean v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mShutDown:Z

    .line 880
    .line 881
    if-eqz v0, :cond_32

    .line 882
    .line 883
    const/4 v9, 0x0

    .line 884
    return-object v9

    .line 885
    :cond_32
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 886
    .line 887
    new-instance v9, Ljava/lang/StringBuilder;

    .line 888
    .line 889
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 890
    .line 891
    .line 892
    const-string v13, "begin processing iso file : "

    .line 893
    .line 894
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 895
    .line 896
    .line 897
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 898
    .line 899
    .line 900
    move-result-object v13

    .line 901
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 902
    .line 903
    .line 904
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 905
    .line 906
    .line 907
    move-result-object v9

    .line 908
    invoke-virtual {v0, v9}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 909
    .line 910
    .line 911
    :try_start_0
    iget-boolean v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->isIncrementScan:Z

    .line 912
    .line 913
    if-eqz v0, :cond_33

    .line 914
    .line 915
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 916
    .line 917
    .line 918
    move-result-object v0

    .line 919
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 920
    .line 921
    .line 922
    move-result-object v9

    .line 923
    invoke-virtual {v0, v9}, Lcom/hiby/music/sdk/DatabaseImpl;->isExistsMetaedFilePath(Ljava/lang/String;)Z

    .line 924
    .line 925
    .line 926
    move-result v0

    .line 927
    if-eqz v0, :cond_33

    .line 928
    .line 929
    new-instance v0, Ljava/lang/StringBuilder;

    .line 930
    .line 931
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 932
    .line 933
    .line 934
    const-string v9, "\u5df2\u5b58\u5728\u8be5\u6587\u4ef6, \u5ffd\u7565\u540e\u7eedmeta, path:"

    .line 935
    .line 936
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 937
    .line 938
    .line 939
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 940
    .line 941
    .line 942
    move-result-object v9

    .line 943
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 944
    .line 945
    .line 946
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 947
    .line 948
    .line 949
    move-result-object v0

    .line 950
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 951
    .line 952
    .line 953
    goto :goto_f

    .line 954
    :catchall_0
    move-exception v0

    .line 955
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 956
    .line 957
    .line 958
    :cond_33
    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 959
    .line 960
    .line 961
    move-result-object v0

    .line 962
    invoke-interface {v3, v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 963
    .line 964
    .line 965
    move-result-object v0

    .line 966
    check-cast v0, Ljava/util/ArrayList;

    .line 967
    .line 968
    if-eqz v0, :cond_34

    .line 969
    .line 970
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 971
    .line 972
    .line 973
    move-result v9

    .line 974
    if-lez v9, :cond_34

    .line 975
    .line 976
    iget v9, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 977
    .line 978
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 979
    .line 980
    .line 981
    move-result v13

    .line 982
    add-int/2addr v9, v13

    .line 983
    iput v9, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 984
    .line 985
    new-instance v9, Lcom/auraudio/music/smartplayer/meta/MediaPackage;

    .line 986
    .line 987
    invoke-virtual {v6}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 988
    .line 989
    .line 990
    move-result-object v13

    .line 991
    invoke-direct {v9, v13, v0}, Lcom/auraudio/music/smartplayer/meta/MediaPackage;-><init>(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 992
    .line 993
    .line 994
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 995
    .line 996
    invoke-interface {v0, v6, v9}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onScanMediaPackage(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MediaPackage;)V

    .line 997
    .line 998
    .line 999
    goto :goto_10

    .line 1000
    :cond_34
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 1001
    .line 1002
    new-instance v9, Ljava/lang/StringBuilder;

    .line 1003
    .line 1004
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 1005
    .line 1006
    .line 1007
    const-string v13, "Invalid ISO File : "

    .line 1008
    .line 1009
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1010
    .line 1011
    .line 1012
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v13

    .line 1016
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1017
    .line 1018
    .line 1019
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v9

    .line 1023
    invoke-virtual {v0, v9}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 1024
    .line 1025
    .line 1026
    :goto_10
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 1027
    .line 1028
    new-instance v9, Ljava/lang/StringBuilder;

    .line 1029
    .line 1030
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 1031
    .line 1032
    .line 1033
    const-string v13, "end processing iso file : "

    .line 1034
    .line 1035
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1036
    .line 1037
    .line 1038
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v6

    .line 1042
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1043
    .line 1044
    .line 1045
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v6

    .line 1049
    invoke-virtual {v0, v6}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 1050
    .line 1051
    .line 1052
    goto/16 :goto_f

    .line 1053
    .line 1054
    :cond_35
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1055
    .line 1056
    .line 1057
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v5

    .line 1061
    :cond_36
    :goto_11
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1062
    .line 1063
    .line 1064
    move-result v0

    .line 1065
    if-eqz v0, :cond_3b

    .line 1066
    .line 1067
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v0

    .line 1071
    move-object v6, v0

    .line 1072
    check-cast v6, Ljava/io/File;

    .line 1073
    .line 1074
    iget-boolean v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mShutDown:Z

    .line 1075
    .line 1076
    if-eqz v0, :cond_37

    .line 1077
    .line 1078
    const/4 v9, 0x0

    .line 1079
    return-object v9

    .line 1080
    :cond_37
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 1081
    .line 1082
    new-instance v9, Ljava/lang/StringBuilder;

    .line 1083
    .line 1084
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 1085
    .line 1086
    .line 1087
    const-string v13, "begin processing cue file : "

    .line 1088
    .line 1089
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1090
    .line 1091
    .line 1092
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v13

    .line 1096
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1097
    .line 1098
    .line 1099
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v9

    .line 1103
    invoke-virtual {v0, v9}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 1104
    .line 1105
    .line 1106
    :try_start_1
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v0

    .line 1110
    invoke-static {v0}, Lorg/apache/commons/io/FilenameUtils;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v0

    .line 1114
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1115
    .line 1116
    .line 1117
    move-result v9

    .line 1118
    if-nez v9, :cond_38

    .line 1119
    .line 1120
    invoke-virtual {v0, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1121
    .line 1122
    .line 1123
    move-result v0

    .line 1124
    if-eqz v0, :cond_38

    .line 1125
    .line 1126
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v0

    .line 1130
    invoke-virtual {v0, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getCueEncoding(Ljava/io/File;)Ljava/lang/String;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v0

    .line 1134
    invoke-static {v6, v0}, Lvd/b;->m(Ljava/io/File;Ljava/lang/String;)Lvd/c;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v0

    .line 1138
    const/4 v9, 0x0

    .line 1139
    goto :goto_12

    .line 1140
    :catch_0
    move-exception v0

    .line 1141
    goto/16 :goto_13

    .line 1142
    .line 1143
    :cond_38
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 1144
    .line 1145
    .line 1146
    move-result-object v0

    .line 1147
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1148
    .line 1149
    .line 1150
    move-result-object v9

    .line 1151
    invoke-virtual {v0, v9}, Lcom/hiby/music/sdk/SmartAv;->native_getEmbeddedCue(Ljava/lang/String;)Ljava/lang/String;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v0

    .line 1155
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v9

    .line 1159
    invoke-virtual {v9, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getCueEncoding(Ljava/io/File;)Ljava/lang/String;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v9

    .line 1163
    invoke-static {v0, v9}, Lvd/b;->q(Ljava/lang/String;Ljava/lang/String;)Lvd/c;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 1167
    const/4 v9, 0x1

    .line 1168
    :goto_12
    if-nez v0, :cond_39

    .line 1169
    .line 1170
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 1171
    .line 1172
    new-instance v9, Ljava/lang/StringBuilder;

    .line 1173
    .line 1174
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 1175
    .line 1176
    .line 1177
    const-string v13, "parse cue file failed, sheet is null. : "

    .line 1178
    .line 1179
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1180
    .line 1181
    .line 1182
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v6

    .line 1186
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1187
    .line 1188
    .line 1189
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1190
    .line 1191
    .line 1192
    move-result-object v6

    .line 1193
    invoke-virtual {v0, v6}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 1194
    .line 1195
    .line 1196
    goto/16 :goto_11

    .line 1197
    .line 1198
    :cond_39
    invoke-direct {v1, v6, v0, v11, v9}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->handleMutilFileDataCue(Ljava/io/File;Lvd/c;Ljava/util/List;Z)Ljava/util/ArrayList;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v9

    .line 1202
    if-eqz v9, :cond_36

    .line 1203
    .line 1204
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1205
    .line 1206
    .line 1207
    move-result v13

    .line 1208
    if-eqz v13, :cond_3a

    .line 1209
    .line 1210
    goto/16 :goto_11

    .line 1211
    .line 1212
    :cond_3a
    iget v13, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 1213
    .line 1214
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 1215
    .line 1216
    .line 1217
    move-result v15

    .line 1218
    add-int/2addr v13, v15

    .line 1219
    iput v13, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 1220
    .line 1221
    new-instance v13, Lcom/auraudio/music/smartplayer/meta/MediaPackage;

    .line 1222
    .line 1223
    invoke-virtual {v0}, Lvd/c;->n()Ljava/lang/String;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v0

    .line 1227
    invoke-direct {v13, v0, v9}, Lcom/auraudio/music/smartplayer/meta/MediaPackage;-><init>(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1228
    .line 1229
    .line 1230
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 1231
    .line 1232
    invoke-interface {v0, v6, v13}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onScanMediaPackage(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MediaPackage;)V

    .line 1233
    .line 1234
    .line 1235
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 1236
    .line 1237
    new-instance v9, Ljava/lang/StringBuilder;

    .line 1238
    .line 1239
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 1240
    .line 1241
    .line 1242
    const-string v13, "end parse cue file : "

    .line 1243
    .line 1244
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1245
    .line 1246
    .line 1247
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1248
    .line 1249
    .line 1250
    move-result-object v6

    .line 1251
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1252
    .line 1253
    .line 1254
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v6

    .line 1258
    invoke-virtual {v0, v6}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 1259
    .line 1260
    .line 1261
    goto/16 :goto_11

    .line 1262
    .line 1263
    :goto_13
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 1264
    .line 1265
    .line 1266
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1267
    .line 1268
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1269
    .line 1270
    .line 1271
    const-string v9, "error handling cue file : "

    .line 1272
    .line 1273
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1274
    .line 1275
    .line 1276
    invoke-virtual {v6}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1277
    .line 1278
    .line 1279
    move-result-object v9

    .line 1280
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1281
    .line 1282
    .line 1283
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v0

    .line 1287
    const-string v9, "Scanner"

    .line 1288
    .line 1289
    invoke-static {v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1290
    .line 1291
    .line 1292
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 1293
    .line 1294
    new-instance v9, Ljava/lang/StringBuilder;

    .line 1295
    .line 1296
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 1297
    .line 1298
    .line 1299
    const-string v13, "parse cue file failed : "

    .line 1300
    .line 1301
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1302
    .line 1303
    .line 1304
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1305
    .line 1306
    .line 1307
    move-result-object v6

    .line 1308
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1309
    .line 1310
    .line 1311
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1312
    .line 1313
    .line 1314
    move-result-object v6

    .line 1315
    invoke-virtual {v0, v6}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 1316
    .line 1317
    .line 1318
    goto/16 :goto_11

    .line 1319
    .line 1320
    :cond_3b
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1321
    .line 1322
    .line 1323
    move-result-object v0

    .line 1324
    :cond_3c
    :goto_14
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1325
    .line 1326
    .line 1327
    move-result v5

    .line 1328
    if-eqz v5, :cond_3e

    .line 1329
    .line 1330
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1331
    .line 1332
    .line 1333
    move-result-object v5

    .line 1334
    check-cast v5, Ljava/io/File;

    .line 1335
    .line 1336
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1337
    .line 1338
    .line 1339
    move-result-object v5

    .line 1340
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1341
    .line 1342
    .line 1343
    move-result-object v6

    .line 1344
    :cond_3d
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 1345
    .line 1346
    .line 1347
    move-result v9

    .line 1348
    if-eqz v9, :cond_3c

    .line 1349
    .line 1350
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v9

    .line 1354
    check-cast v9, Ljava/io/File;

    .line 1355
    .line 1356
    invoke-virtual {v9}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1357
    .line 1358
    .line 1359
    move-result-object v9

    .line 1360
    invoke-virtual {v5, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1361
    .line 1362
    .line 1363
    move-result v9

    .line 1364
    if-eqz v9, :cond_3d

    .line 1365
    .line 1366
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 1367
    .line 1368
    .line 1369
    goto :goto_14

    .line 1370
    :cond_3e
    invoke-interface {v10}, Ljava/util/List;->clear()V

    .line 1371
    .line 1372
    .line 1373
    invoke-interface {v11}, Ljava/util/List;->clear()V

    .line 1374
    .line 1375
    .line 1376
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1377
    .line 1378
    .line 1379
    move-result-object v0

    .line 1380
    :cond_3f
    :goto_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1381
    .line 1382
    .line 1383
    move-result v5

    .line 1384
    if-eqz v5, :cond_41

    .line 1385
    .line 1386
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1387
    .line 1388
    .line 1389
    move-result-object v5

    .line 1390
    check-cast v5, Ljava/io/File;

    .line 1391
    .line 1392
    iget-boolean v6, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mShutDown:Z

    .line 1393
    .line 1394
    if-eqz v6, :cond_40

    .line 1395
    .line 1396
    const/4 v6, 0x0

    .line 1397
    return-object v6

    .line 1398
    :cond_40
    invoke-direct {v1, v5, v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->scanFile(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;)Z

    .line 1399
    .line 1400
    .line 1401
    move-result v5

    .line 1402
    if-eqz v5, :cond_3f

    .line 1403
    .line 1404
    iget v5, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 1405
    .line 1406
    add-int/lit8 v5, v5, 0x1

    .line 1407
    .line 1408
    iput v5, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 1409
    .line 1410
    goto :goto_15

    .line 1411
    :cond_41
    invoke-interface {v8}, Ljava/util/List;->clear()V

    .line 1412
    .line 1413
    .line 1414
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 1415
    .line 1416
    .line 1417
    move-result v0

    .line 1418
    add-int/lit8 v0, v0, 0x1

    .line 1419
    .line 1420
    int-to-float v0, v0

    .line 1421
    const/high16 v3, 0x3f800000    # 1.0f

    .line 1422
    .line 1423
    div-float/2addr v3, v0

    .line 1424
    move/from16 v5, p3

    .line 1425
    .line 1426
    mul-float v3, v3, v5

    .line 1427
    .line 1428
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 1429
    .line 1430
    invoke-interface {v0, v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onProgress(F)V

    .line 1431
    .line 1432
    .line 1433
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1434
    .line 1435
    .line 1436
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v0

    .line 1440
    :goto_16
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1441
    .line 1442
    .line 1443
    move-result v5

    .line 1444
    if-eqz v5, :cond_44

    .line 1445
    .line 1446
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1447
    .line 1448
    .line 1449
    move-result-object v5

    .line 1450
    check-cast v5, Ljava/io/File;

    .line 1451
    .line 1452
    iget-boolean v6, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mShutDown:Z

    .line 1453
    .line 1454
    if-eqz v6, :cond_42

    .line 1455
    .line 1456
    const/4 v6, 0x0

    .line 1457
    return-object v6

    .line 1458
    :cond_42
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1459
    .line 1460
    .line 1461
    move-result-object v5

    .line 1462
    move/from16 v6, p2

    .line 1463
    .line 1464
    invoke-direct {v1, v5, v6, v3, v4}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->scanImpl(Ljava/lang/String;ZFZ)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 1465
    .line 1466
    .line 1467
    move-result-object v5

    .line 1468
    iget v8, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mCurrentDirLevel:I

    .line 1469
    .line 1470
    add-int/lit8 v8, v8, -0x1

    .line 1471
    .line 1472
    iput v8, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mCurrentDirLevel:I

    .line 1473
    .line 1474
    if-eqz v5, :cond_43

    .line 1475
    .line 1476
    iget v8, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 1477
    .line 1478
    iget v9, v5, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 1479
    .line 1480
    add-int/2addr v8, v9

    .line 1481
    iput v8, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 1482
    .line 1483
    move-object/from16 v8, v20

    .line 1484
    .line 1485
    invoke-interface {v8, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1486
    .line 1487
    .line 1488
    goto :goto_17

    .line 1489
    :cond_43
    move-object/from16 v8, v20

    .line 1490
    .line 1491
    :goto_17
    move-object/from16 v20, v8

    .line 1492
    .line 1493
    goto :goto_16

    .line 1494
    :cond_44
    move-object/from16 v8, v20

    .line 1495
    .line 1496
    iget v0, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 1497
    .line 1498
    iget v3, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 1499
    .line 1500
    add-int/2addr v0, v3

    .line 1501
    iput v0, v12, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 1502
    .line 1503
    invoke-interface {v7}, Ljava/util/List;->clear()V

    .line 1504
    .line 1505
    .line 1506
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 1507
    .line 1508
    .line 1509
    move-result v0

    .line 1510
    if-lez v0, :cond_45

    .line 1511
    .line 1512
    invoke-virtual {v12, v8}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->setFolder(Ljava/util/List;)V

    .line 1513
    .line 1514
    .line 1515
    goto :goto_18

    .line 1516
    :cond_45
    if-eqz v2, :cond_46

    .line 1517
    .line 1518
    :goto_18
    return-object v12

    .line 1519
    :cond_46
    const/4 v2, 0x0

    .line 1520
    return-object v2

    .line 1521
    :goto_19
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 1522
    .line 1523
    invoke-interface {v0, v5}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onProgress(F)V

    .line 1524
    .line 1525
    .line 1526
    return-object v2

    .line 1527
    :goto_1a
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 1528
    .line 1529
    invoke-interface {v0, v5}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onProgress(F)V

    .line 1530
    .line 1531
    .line 1532
    return-object v2

    .line 1533
    :goto_1b
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 1534
    .line 1535
    invoke-interface {v0, v5}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onProgress(F)V

    .line 1536
    .line 1537
    .line 1538
    return-object v2
.end method


# virtual methods
.method public getThreadCount()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mFileThreadPool:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/ThreadPoolExecutor;->getTaskCount()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public preScan(Ljava/lang/String;ZFZ)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->scanImpl(Ljava/lang/String;ZFZ)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public preScanDone()V
    .locals 0

    return-void
.end method

.method public scan(Ljava/lang/String;ZFZ)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mCurrentDirLevel:I

    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->scanImpl(Ljava/lang/String;ZFZ)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public scanDone()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;->onScanDone()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public scanStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;->onScanStart()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setIncrementScan(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->isIncrementScan:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOnFileScanningListener(Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    .line 2
    .line 3
    return-void
.end method

.method public shutdown()V
    .locals 4

    .line 1
    const-string v0, "Scanner"

    .line 2
    .line 3
    const-string v1, "FileThreadPool shutting down..."

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    const-string v0, "Scanner"

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, "MediaFileCount = "

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mMediaCount:I

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    monitor-enter p0

    .line 33
    :try_start_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mShutDown:Z

    .line 34
    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return-void

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    const/4 v0, 0x1

    .line 42
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mShutDown:Z

    .line 43
    .line 44
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mFileThreadPool:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    .line 48
    .line 49
    .line 50
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mFileThreadPool:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 51
    .line 52
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 53
    .line 54
    const-wide/16 v2, 0xa

    .line 55
    .line 56
    invoke-virtual {v0, v2, v3, v1}, Ljava/util/concurrent/ThreadPoolExecutor;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catch_0
    move-exception v0

    .line 61
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :goto_0
    const/4 v0, 0x0

    .line 65
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mFileThreadPool:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 66
    .line 67
    const-string v0, "Scanner"

    .line 68
    .line 69
    const-string v1, "FileThreadPool shut down OK."

    .line 70
    .line 71
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 76
    throw v0
.end method

.method public shutdownNow()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mShutDown:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mShutDown:Z

    .line 12
    .line 13
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mFileThreadPool:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdownNow()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mFileThreadPool:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 20
    .line 21
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 22
    .line 23
    const-wide/16 v2, 0xa

    .line 24
    .line 25
    invoke-virtual {v0, v2, v3, v1}, Ljava/util/concurrent/ThreadPoolExecutor;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception v0

    .line 30
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mFileThreadPool:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 35
    .line 36
    return-void

    .line 37
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 38
    throw v0
.end method

.method public writeData(Ljava/lang/String;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->mContext:Landroid/content/Context;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Ljava/io/File;

    .line 13
    .line 14
    const-string v3, "filestructure.txt"

    .line 15
    .line 16
    invoke-direct {v2, v1, v3}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Ljava/io/OutputStreamWriter;

    .line 20
    .line 21
    new-instance v3, Ljava/io/FileOutputStream;

    .line 22
    .line 23
    invoke-direct {v3, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v1, v3}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 27
    .line 28
    .line 29
    :try_start_1
    invoke-virtual {v1, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    .line 31
    .line 32
    :try_start_2
    invoke-virtual {v1}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :catch_0
    move-exception p1

    .line 37
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    move-object v0, v1

    .line 43
    goto :goto_2

    .line 44
    :catch_1
    move-exception p1

    .line 45
    move-object v0, v1

    .line 46
    goto :goto_0

    .line 47
    :catchall_1
    move-exception p1

    .line 48
    goto :goto_2

    .line 49
    :catch_2
    move-exception p1

    .line 50
    :goto_0
    :try_start_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 51
    .line 52
    .line 53
    if-eqz v0, :cond_0

    .line 54
    .line 55
    :try_start_4
    invoke-virtual {v0}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 56
    .line 57
    .line 58
    :cond_0
    :goto_1
    return-void

    .line 59
    :goto_2
    if-eqz v0, :cond_1

    .line 60
    .line 61
    :try_start_5
    invoke-virtual {v0}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 62
    .line 63
    .line 64
    goto :goto_3

    .line 65
    :catch_3
    move-exception v0

    .line 66
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    :goto_3
    throw p1
.end method
