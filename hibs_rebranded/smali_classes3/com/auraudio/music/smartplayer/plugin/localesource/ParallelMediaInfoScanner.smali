.class public Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;,
        Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$FileBatchTask;
    }
.end annotation


# static fields
.field private static final FILE_PARALLEL_THRESHOLD:I = 0x32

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

.field private forkJoinPool:Ljava/util/concurrent/ForkJoinPool;

.field private isIncrementScan:Z

.field private is_filter_len:Z

.field private is_filter_size:Z

.field private mContext:Landroid/content/Context;

.field private mLastScanRootFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

.field private mMediaCount:I

.field private mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

.field private mShutDown:Z

.field private onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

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
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->filterStartwords:[Ljava/lang/String;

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
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->supportStartwords:[Ljava/lang/String;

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
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->specialDircetory:[Ljava/lang/String;

    .line 42
    .line 43
    new-instance v0, Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->cueFileTypeToExtension:Ljava/util/HashMap;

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
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->preScanDirs:[Ljava/lang/String;

    .line 205
    .line 206
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->cueFileTypeToExtension:Ljava/util/HashMap;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->cueFileTypeToExtension:Ljava/util/HashMap;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->cueFileTypeToExtension:Ljava/util/HashMap;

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
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->is_filter_size:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->is_filter_len:Z

    .line 8
    .line 9
    const v1, 0xea60

    .line 10
    .line 11
    .line 12
    iput v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->filter_len:I

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mMediaCount:I

    .line 15
    .line 16
    const/16 v1, 0x1f4

    .line 17
    .line 18
    iput v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->fileLimit:I

    .line 19
    .line 20
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mShutDown:Z

    .line 21
    .line 22
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->isIncrementScan:Z

    .line 23
    .line 24
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

    .line 25
    .line 26
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    new-instance v1, Ljava/util/concurrent/ForkJoinPool;

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-direct {v1, v0}, Ljava/util/concurrent/ForkJoinPool;-><init>(I)V

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->forkJoinPool:Ljava/util/concurrent/ForkJoinPool;

    .line 45
    .line 46
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/NameString;->Limit_size:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

    .line 55
    .line 56
    const/4 v2, 0x1

    .line 57
    invoke-virtual {p2, v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->is_filter_size:Z

    .line 62
    .line 63
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/NameString;->Limit_length:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p2, v0, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->is_filter_len:Z

    .line 74
    .line 75
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mShutDown:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->scanFile(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->isIgnore(Ljava/io/File;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->saveFilePathToMetaed(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/io/File;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->processISO(Ljava/io/File;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/io/File;Ljava/util/List;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->processCue(Ljava/io/File;Ljava/util/List;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->isIncrementScan:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mLastScanRootFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mLastScanRootFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->findFolderByPath(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->is_filter_size:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->isCommonAudioFile(Ljava/lang/String;)Z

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
    invoke-direct {p0, v1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->findFolderByPath(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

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
    .locals 7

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
    const-wide/16 v5, 0x400

    .line 74
    .line 75
    if-eqz v1, :cond_3

    .line 76
    .line 77
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->is_filter_size:Z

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
    div-long/2addr p1, v5

    .line 86
    iget v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->fileLimit:I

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
    move-result-object v3

    .line 111
    invoke-static {v3, v1}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-eqz v3, :cond_5

    .line 123
    .line 124
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->is_filter_size:Z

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
    div-long/2addr p1, v5

    .line 133
    iget v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->fileLimit:I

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
    if-eqz v1, :cond_7

    .line 143
    .line 144
    sget-object v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    check-cast v1, Ljava/lang/String;

    .line 155
    .line 156
    if-eqz v1, :cond_7

    .line 157
    .line 158
    new-instance v2, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-static {p1}, Lorg/apache/commons/io/FilenameUtils;->removeExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const-string p1, "."

    .line 185
    .line 186
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    new-instance p2, Ljava/io/File;

    .line 197
    .line 198
    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 202
    .line 203
    .line 204
    move-result p1

    .line 205
    if-eqz p1, :cond_7

    .line 206
    .line 207
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->is_filter_size:Z

    .line 208
    .line 209
    if-eqz p1, :cond_6

    .line 210
    .line 211
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 212
    .line 213
    .line 214
    move-result-wide v1

    .line 215
    div-long/2addr v1, v5

    .line 216
    iget p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->fileLimit:I

    .line 217
    .line 218
    int-to-long v3, p1

    .line 219
    cmp-long p1, v1, v3

    .line 220
    .line 221
    if-gez p1, :cond_6

    .line 222
    .line 223
    return-object v0

    .line 224
    :cond_6
    return-object p2

    .line 225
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
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->getFileSize(Ljava/io/File;)J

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
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->getCueAudioFile(Lvd/j;Ljava/io/File;)Ljava/io/File;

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
    sget-object p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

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
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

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
    sget-object p1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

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
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->getStartLocationOfCueTrack(Lvd/p;)I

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
    invoke-direct {p0, v4, p4}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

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
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->saveFilePathToMetaed(Ljava/lang/String;)V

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
    iget-boolean v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->isIncrementScan:Z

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
    invoke-direct {p0, v4, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->getCueAudioFile(Lvd/j;Ljava/io/File;)Ljava/io/File;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    if-eqz v4, :cond_2

    .line 93
    .line 94
    :try_start_1
    iget-boolean v5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->isIncrementScan:Z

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
    invoke-direct/range {v3 .. v9}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->handleFileDataForCue(Lvd/j;Ljava/io/File;Lvd/c;ILjava/util/List;Z)Ljava/util/ArrayList;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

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

.method private processCue(Ljava/io/File;Ljava/util/List;)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)I"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mShutDown:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v3, "begin processing cue file : "

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :try_start_0
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Lorg/apache/commons/io/FilenameUtils;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_1

    .line 46
    .line 47
    const-string v2, "cue"

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getCueEncoding(Ljava/io/File;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {p1, v0}, Lvd/b;->m(Ljava/io/File;Ljava/lang/String;)Lvd/c;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const/4 v2, 0x0

    .line 68
    goto :goto_0

    .line 69
    :catch_0
    move-exception p2

    .line 70
    goto :goto_2

    .line 71
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v0, v2}, Lcom/hiby/music/sdk/SmartAv;->native_getEmbeddedCue(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getCueEncoding(Ljava/io/File;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-static {v0, v2}, Lvd/b;->q(Ljava/lang/String;Ljava/lang/String;)Lvd/c;

    .line 92
    .line 93
    .line 94
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 95
    const/4 v2, 0x1

    .line 96
    :goto_0
    if-nez v0, :cond_2

    .line 97
    .line 98
    sget-object p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 99
    .line 100
    new-instance v0, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string v2, "parse cue file failed, sheet is null. : "

    .line 106
    .line 107
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    return v1

    .line 125
    :cond_2
    invoke-direct {p0, p1, v0, p2, v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->handleMutilFileDataCue(Ljava/io/File;Lvd/c;Ljava/util/List;Z)Ljava/util/ArrayList;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    if-eqz p2, :cond_4

    .line 130
    .line 131
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_3

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_3
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/MediaPackage;

    .line 143
    .line 144
    invoke-virtual {v0}, Lvd/c;->n()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-direct {v2, v0, p2}, Lcom/auraudio/music/smartplayer/meta/MediaPackage;-><init>(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 149
    .line 150
    .line 151
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 152
    .line 153
    invoke-interface {p2, p1, v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onScanMediaPackage(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MediaPackage;)V

    .line 154
    .line 155
    .line 156
    sget-object p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 157
    .line 158
    new-instance v0, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    const-string v2, "end parse cue file : "

    .line 164
    .line 165
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    :cond_4
    :goto_1
    return v1

    .line 183
    :goto_2
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 184
    .line 185
    .line 186
    new-instance p2, Ljava/lang/StringBuilder;

    .line 187
    .line 188
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 189
    .line 190
    .line 191
    const-string v0, "error handling cue file : "

    .line 192
    .line 193
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    const-string v0, "Scanner"

    .line 208
    .line 209
    invoke-static {v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 210
    .line 211
    .line 212
    sget-object p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 213
    .line 214
    new-instance v0, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 217
    .line 218
    .line 219
    const-string v2, "parse cue file failed : "

    .line 220
    .line 221
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    return v1
.end method

.method private processISO(Ljava/io/File;)I
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mShutDown:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v3, "begin processing iso file : "

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :try_start_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->isIncrementScan:Z

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v0, v2}, Lcom/hiby/music/sdk/DatabaseImpl;->isExistsMetaedFilePath(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    new-instance v0, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    const-string v2, "\u5df2\u5b58\u5728\u8be5\u6587\u4ef6, \u5ffd\u7565\u540e\u7eedmeta, path:"

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    .line 75
    return v1

    .line 76
    :catchall_0
    move-exception v0

    .line 77
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Ljava/util/ArrayList;

    .line 93
    .line 94
    if-eqz v0, :cond_2

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-lez v2, :cond_2

    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/MediaPackage;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-direct {v2, v3, v0}, Lcom/auraudio/music/smartplayer/meta/MediaPackage;-><init>(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    .line 116
    .line 117
    invoke-interface {v0, p1, v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onScanMediaPackage(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MediaPackage;)V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 122
    .line 123
    new-instance v2, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    const-string v3, "Invalid ISO File : "

    .line 129
    .line 130
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :goto_0
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    .line 148
    .line 149
    new-instance v2, Ljava/lang/StringBuilder;

    .line 150
    .line 151
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 152
    .line 153
    .line 154
    const-string v3, "end processing iso file : "

    .line 155
    .line 156
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    return v1
.end method

.method private saveFilePathToMetaed(Ljava/lang/String;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/DatabaseImpl;->saveFilePathToMetaed(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method private scanFile(Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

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
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->isIncrementScan:Z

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
    sget-object p2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->is_filter_len:Z

    .line 233
    .line 234
    if-eqz v0, :cond_b

    .line 235
    .line 236
    iget v0, p2, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 237
    .line 238
    iget v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->filter_len:I

    .line 239
    .line 240
    if-ge v0, v2, :cond_b

    .line 241
    .line 242
    sget-object p1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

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
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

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
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->forkJoinPool:Ljava/util/concurrent/ForkJoinPool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/ForkJoinPool;->isShutdown()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    :cond_0
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    new-instance v1, Ljava/util/concurrent/ForkJoinPool;

    .line 20
    .line 21
    const/4 v2, 0x4

    .line 22
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-direct {v1, v0}, Ljava/util/concurrent/ForkJoinPool;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->forkJoinPool:Ljava/util/concurrent/ForkJoinPool;

    .line 30
    .line 31
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->forkJoinPool:Ljava/util/concurrent/ForkJoinPool;

    .line 32
    .line 33
    new-instance v8, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    move-object v1, v8

    .line 37
    move-object v2, p0

    .line 38
    move-object v3, p1

    .line 39
    move v4, p2

    .line 40
    move v5, p3

    .line 41
    move v6, p4

    .line 42
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;-><init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/lang/String;ZFZI)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v8}, Ljava/util/concurrent/ForkJoinPool;->invoke(Ljava/util/concurrent/ForkJoinTask;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 50
    .line 51
    return-object p1
.end method


# virtual methods
.method public getThreadCount()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->forkJoinPool:Ljava/util/concurrent/ForkJoinPool;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/ForkJoinPool;->getPoolSize()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    int-to-long v0, v0

    .line 8
    return-wide v0
.end method

.method public preScan(Ljava/lang/String;ZFZ)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->scanImpl(Ljava/lang/String;ZFZ)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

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
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->scanImpl(Ljava/lang/String;ZFZ)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public scanDone()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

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
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->isIncrementScan:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOnFileScanningListener(Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->onFileScanningListener:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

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
    iget v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mMediaCount:I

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
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mShutDown:Z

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
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mShutDown:Z

    .line 43
    .line 44
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->forkJoinPool:Ljava/util/concurrent/ForkJoinPool;

    .line 46
    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/util/concurrent/ForkJoinPool;->shutdown()V

    .line 50
    .line 51
    .line 52
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->forkJoinPool:Ljava/util/concurrent/ForkJoinPool;

    .line 53
    .line 54
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 55
    .line 56
    const-wide/16 v2, 0xa

    .line 57
    .line 58
    invoke-virtual {v0, v2, v3, v1}, Ljava/util/concurrent/ForkJoinPool;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catch_0
    move-exception v0

    .line 63
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    :goto_0
    const/4 v0, 0x0

    .line 67
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->forkJoinPool:Ljava/util/concurrent/ForkJoinPool;

    .line 68
    .line 69
    :cond_1
    const-string v0, "Scanner"

    .line 70
    .line 71
    const-string v1, "FileThreadPool shut down OK."

    .line 72
    .line 73
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 78
    throw v0
.end method

.method public shutdownNow()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mShutDown:Z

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
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mShutDown:Z

    .line 12
    .line 13
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->forkJoinPool:Ljava/util/concurrent/ForkJoinPool;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/concurrent/ForkJoinPool;->shutdownNow()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->forkJoinPool:Ljava/util/concurrent/ForkJoinPool;

    .line 22
    .line 23
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 24
    .line 25
    const-wide/16 v2, 0xa

    .line 26
    .line 27
    invoke-virtual {v0, v2, v3, v1}, Ljava/util/concurrent/ForkJoinPool;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception v0

    .line 32
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->forkJoinPool:Ljava/util/concurrent/ForkJoinPool;

    .line 37
    .line 38
    :cond_1
    return-void

    .line 39
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 40
    throw v0
.end method

.method public writeData(Ljava/lang/String;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->mContext:Landroid/content/Context;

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
