.class public Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;,
        Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;,
        Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;,
        Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$SavedDbThread;
    }
.end annotation


# static fields
.field public static final ACTION_ID:Ljava/lang/String; = "action_id"

.field public static final PATH_NULL:Ljava/lang/String; = "scanf_null"

.field public static final SAVE_PATH:Ljava/lang/String; = "PATH"

.field private static final TAG:Ljava/lang/String; = "ParallelScanFiles"

.field public static curSortProgress:I

.field public static isSorting:Z

.field private static final logger:Lorg/apache/log4j/Logger;

.field public static maxSortProgress:I

.field public static scan_progress:F

.field public static scanfile_name:Ljava/lang/String;

.field public static song_count:I

.field public static song_count_flac:I

.field public static song_count_wav:I

.field public static totalDbSongsCount:I


# instance fields
.field bloomFilterForScannedItems:Lcom/google/common/hash/BloomFilter;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/hash/BloomFilter<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final bloomLock:Ljava/lang/Object;

.field private context:Landroid/content/Context;

.field private dateFormat:Ljava/text/SimpleDateFormat;

.field private excludedPaths:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public isFilterFile:Z

.field mScanPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;

.field mScanRequest:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;

.field mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/LinkedBlockingQueue<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation
.end field

.field mScanner:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

.field mThreadPool:Ljava/util/concurrent/ExecutorService;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v0, ""

    .line 10
    .line 11
    sput-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->scanfile_name:Ljava/lang/String;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count:I

    .line 15
    .line 16
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count_wav:I

    .line 17
    .line 18
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count_flac:I

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    sput v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->scan_progress:F

    .line 22
    .line 23
    sput-boolean v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isSorting:Z

    .line 24
    .line 25
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->curSortProgress:I

    .line 26
    .line 27
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->maxSortProgress:I

    .line 28
    .line 29
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->totalDbSongsCount:I

    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;-><init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashSet;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->excludedPaths:Ljava/util/Set;

    .line 17
    .line 18
    new-instance v0, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScannedItems:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 24
    .line 25
    new-instance v0, Ljava/lang/Object;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->bloomLock:Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isFilterFile:Z

    .line 34
    .line 35
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->context:Landroid/content/Context;

    .line 36
    .line 37
    const/4 p1, 0x2

    .line 38
    invoke-static {p1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 43
    .line 44
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->createBloomFilterForScannedItems()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;[Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->createFolderTree(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;[Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->putIfAbsentToBloom(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->saveFilePathToMetaed(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->loadExcludedPaths()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->reorderDatabase()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static addAudioToMap(Ljava/util/Map;ILcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;>;I",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/List;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private static addDownloadAudioToDB(ILjava/util/List;Ljava/util/List;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v2, :cond_7

    .line 11
    .line 12
    const-string v6, "Name=? AND Path=?"

    .line 13
    .line 14
    const-class v7, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 15
    .line 16
    if-eqz v1, :cond_5

    .line 17
    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v9, 0x0

    .line 20
    const/4 v10, 0x1

    .line 21
    :goto_0
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v11

    .line 25
    if-ge v8, v11, :cond_3

    .line 26
    .line 27
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v11

    .line 31
    if-ge v9, v11, :cond_3

    .line 32
    .line 33
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v11

    .line 37
    check-cast v11, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 38
    .line 39
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v12

    .line 43
    check-cast v12, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 44
    .line 45
    new-instance v13, Lcom/activeandroid/query/Select;

    .line 46
    .line 47
    invoke-direct {v13}, Lcom/activeandroid/query/Select;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v13, v7}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 51
    .line 52
    .line 53
    move-result-object v13

    .line 54
    iget-object v14, v11, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v15, v11, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 57
    .line 58
    move-object/from16 v16, v11

    .line 59
    .line 60
    new-array v11, v3, [Ljava/lang/Object;

    .line 61
    .line 62
    aput-object v14, v11, v4

    .line 63
    .line 64
    aput-object v15, v11, v5

    .line 65
    .line 66
    invoke-virtual {v13, v6, v11}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 67
    .line 68
    .line 69
    move-result-object v11

    .line 70
    invoke-virtual {v11}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    check-cast v11, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 75
    .line 76
    if-eqz v11, :cond_0

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_0
    move-object/from16 v11, v16

    .line 80
    .line 81
    :goto_1
    new-instance v13, Lcom/activeandroid/query/Select;

    .line 82
    .line 83
    invoke-direct {v13}, Lcom/activeandroid/query/Select;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v13, v7}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 87
    .line 88
    .line 89
    move-result-object v13

    .line 90
    iget-object v14, v12, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 91
    .line 92
    iget-object v15, v12, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 93
    .line 94
    move-object/from16 v16, v12

    .line 95
    .line 96
    new-array v12, v3, [Ljava/lang/Object;

    .line 97
    .line 98
    aput-object v14, v12, v4

    .line 99
    .line 100
    aput-object v15, v12, v5

    .line 101
    .line 102
    invoke-virtual {v13, v6, v12}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 103
    .line 104
    .line 105
    move-result-object v12

    .line 106
    invoke-virtual {v12}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 107
    .line 108
    .line 109
    move-result-object v12

    .line 110
    check-cast v12, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 111
    .line 112
    if-eqz v12, :cond_1

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_1
    move-object/from16 v12, v16

    .line 116
    .line 117
    :goto_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 118
    .line 119
    .line 120
    move-result-object v13

    .line 121
    invoke-interface {v13, v11, v12}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->compare(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    .line 122
    .line 123
    .line 124
    move-result v13

    .line 125
    if-ltz v13, :cond_2

    .line 126
    .line 127
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 128
    .line 129
    .line 130
    move-result-object v13

    .line 131
    add-int/lit8 v14, v10, 0x1

    .line 132
    .line 133
    invoke-interface {v13, v0, v10}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 134
    .line 135
    .line 136
    move-result-wide v3

    .line 137
    iput-wide v3, v12, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 138
    .line 139
    invoke-virtual {v12}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->save()Ljava/lang/Long;

    .line 140
    .line 141
    .line 142
    add-int/2addr v9, v5

    .line 143
    move v10, v14

    .line 144
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    add-int/lit8 v4, v10, 0x1

    .line 149
    .line 150
    invoke-interface {v3, v0, v10}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 151
    .line 152
    .line 153
    move-result-wide v12

    .line 154
    iput-wide v12, v11, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 155
    .line 156
    invoke-virtual {v11}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->save()Ljava/lang/Long;

    .line 157
    .line 158
    .line 159
    add-int/2addr v8, v5

    .line 160
    move v10, v4

    .line 161
    const/4 v3, 0x2

    .line 162
    const/4 v4, 0x0

    .line 163
    goto/16 :goto_0

    .line 164
    .line 165
    :cond_3
    :goto_3
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    if-ge v8, v3, :cond_4

    .line 170
    .line 171
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 176
    .line 177
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    add-int/lit8 v6, v10, 0x1

    .line 182
    .line 183
    invoke-interface {v4, v0, v10}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 184
    .line 185
    .line 186
    move-result-wide v10

    .line 187
    iput-wide v10, v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 188
    .line 189
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->save()Ljava/lang/Long;

    .line 190
    .line 191
    .line 192
    add-int/2addr v8, v5

    .line 193
    move v10, v6

    .line 194
    goto :goto_3

    .line 195
    :cond_4
    :goto_4
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-ge v9, v1, :cond_7

    .line 200
    .line 201
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 206
    .line 207
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    add-int/lit8 v4, v10, 0x1

    .line 212
    .line 213
    invoke-interface {v3, v0, v10}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 214
    .line 215
    .line 216
    move-result-wide v6

    .line 217
    iput-wide v6, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 218
    .line 219
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->save()Ljava/lang/Long;

    .line 220
    .line 221
    .line 222
    add-int/2addr v9, v5

    .line 223
    move v10, v4

    .line 224
    goto :goto_4

    .line 225
    :cond_5
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    const/4 v2, 0x1

    .line 230
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 231
    .line 232
    .line 233
    move-result v3

    .line 234
    if-eqz v3, :cond_7

    .line 235
    .line 236
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 241
    .line 242
    new-instance v4, Lcom/activeandroid/query/Select;

    .line 243
    .line 244
    invoke-direct {v4}, Lcom/activeandroid/query/Select;-><init>()V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v4, v7}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    iget-object v8, v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 252
    .line 253
    iget-object v9, v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 254
    .line 255
    const/4 v10, 0x2

    .line 256
    new-array v11, v10, [Ljava/lang/Object;

    .line 257
    .line 258
    const/4 v12, 0x0

    .line 259
    aput-object v8, v11, v12

    .line 260
    .line 261
    aput-object v9, v11, v5

    .line 262
    .line 263
    invoke-virtual {v4, v6, v11}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 264
    .line 265
    .line 266
    move-result-object v4

    .line 267
    invoke-virtual {v4}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 272
    .line 273
    if-eqz v4, :cond_6

    .line 274
    .line 275
    move-object v3, v4

    .line 276
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    add-int/lit8 v8, v2, 0x1

    .line 281
    .line 282
    invoke-interface {v4, v0, v2}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 283
    .line 284
    .line 285
    move-result-wide v13

    .line 286
    iput-wide v13, v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 287
    .line 288
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->save()Ljava/lang/Long;

    .line 289
    .line 290
    .line 291
    move v2, v8

    .line 292
    goto :goto_5

    .line 293
    :cond_7
    return-void
.end method

.method private createBloomFilterForScannedItems()V
    .locals 4

    .line 1
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/common/hash/Funnels;->stringFunnel(Ljava/nio/charset/Charset;)Lcom/google/common/hash/Funnel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x13880

    .line 8
    .line 9
    .line 10
    const-wide v2, 0x3ee4f8b588e368f1L    # 1.0E-5

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1, v2, v3}, Lcom/google/common/hash/BloomFilter;->create(Lcom/google/common/hash/Funnel;ID)Lcom/google/common/hash/BloomFilter;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->bloomFilterForScannedItems:Lcom/google/common/hash/BloomFilter;

    .line 20
    .line 21
    return-void
.end method

.method private createFolderTree(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;[Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 8

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 9
    .line 10
    if-eqz p1, :cond_3

    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_3

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 27
    .line 28
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 29
    .line 30
    array-length v3, p2

    .line 31
    const/4 v4, 0x0

    .line 32
    :goto_1
    const-string v5, ""

    .line 33
    .line 34
    if-ge v4, v3, :cond_1

    .line 35
    .line 36
    aget-object v6, p2, v4

    .line 37
    .line 38
    invoke-virtual {v2, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-eqz v7, :cond_0

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-object v6, v5

    .line 49
    :goto_2
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0, v0, v1, v6}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->createLinkTree(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->addChild(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    return-object v0
.end method

.method private execFileCreateTime(Ljava/lang/String;)J
    .locals 5

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x4

    .line 11
    new-array v2, v2, [Ljava/lang/String;

    .line 12
    .line 13
    const-string v3, "ls"

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    aput-object v3, v2, v4

    .line 17
    .line 18
    const-string v3, "-lc"

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    aput-object v3, v2, v4

    .line 22
    .line 23
    const-string v3, "-full"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    aput-object v3, v2, v4

    .line 27
    .line 28
    const/4 v3, 0x3

    .line 29
    aput-object p1, v2, v3

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/Runtime;->exec([Ljava/lang/String;)Ljava/lang/Process;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Ljava/io/BufferedReader;

    .line 36
    .line 37
    new-instance v3, Ljava/io/InputStreamReader;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-direct {v3, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {v2, v3}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 47
    .line 48
    .line 49
    const-string v1, ""

    .line 50
    .line 51
    :goto_0
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    if-eqz v3, :cond_0

    .line 56
    .line 57
    new-instance v4, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    const-string v2, ".000000000"

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 80
    .line 81
    .line 82
    move-result-wide v3

    .line 83
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v1, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    add-int/2addr v4, v3

    .line 96
    invoke-virtual {v1, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    sget-object v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 105
    .line 106
    new-instance v3, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string p1, "--"

    .line 115
    .line 116
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {v2, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->dateFormat:Ljava/text/SimpleDateFormat;

    .line 130
    .line 131
    if-nez p1, :cond_1

    .line 132
    .line 133
    new-instance p1, Ljava/text/SimpleDateFormat;

    .line 134
    .line 135
    const-string v2, "yyyy-MM-dd HH:mm:ss"

    .line 136
    .line 137
    invoke-direct {p1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->dateFormat:Ljava/text/SimpleDateFormat;

    .line 141
    .line 142
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->dateFormat:Ljava/text/SimpleDateFormat;

    .line 143
    .line 144
    invoke-virtual {p1, v1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {v1, p1}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 156
    .line 157
    .line 158
    move-result-wide v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/StringIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 159
    return-wide v0

    .line 160
    :catch_0
    invoke-virtual {v0}, Ljava/io/File;->lastModified()J

    .line 161
    .line 162
    .line 163
    move-result-wide v0

    .line 164
    return-wide v0
.end method

.method public static getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private loadExcludedPaths()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/HiddenFoldersStorage;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getAllPaths()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->excludedPaths:Ljava/util/Set;

    .line 12
    .line 13
    invoke-interface {v1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private putIfAbsentToBloom(Ljava/lang/String;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->bloomLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->bloomFilterForScannedItems:Lcom/google/common/hash/BloomFilter;

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return v2

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v1, p1}, Lcom/google/common/hash/BloomFilter;->mightContain(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    monitor-exit v0

    .line 20
    const/4 p1, 0x0

    .line 21
    return p1

    .line 22
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->bloomFilterForScannedItems:Lcom/google/common/hash/BloomFilter;

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Lcom/google/common/hash/BloomFilter;->put(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    monitor-exit v0

    .line 28
    return v2

    .line 29
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p1
.end method

.method private reorderDatabase()V
    .locals 15

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    sget-object v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    const-string v3, "reorderDatabase start"

    .line 6
    .line 7
    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    :try_start_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    const-string v5, "SELECT DISTINCT Ascii_Name FROM AudioItem ORDER BY Ascii_Name ASC"

    .line 21
    .line 22
    invoke-virtual {v4, v5, v3}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    :cond_0
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 35
    .line 36
    .line 37
    move-result-wide v4

    .line 38
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 46
    .line 47
    .line 48
    move-result v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    if-nez v4, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    goto/16 :goto_b

    .line 54
    .line 55
    :catch_0
    move-exception v4

    .line 56
    goto :goto_2

    .line 57
    :cond_1
    :goto_0
    if-eqz v3, :cond_2

    .line 58
    .line 59
    :goto_1
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 60
    .line 61
    .line 62
    goto :goto_3

    .line 63
    :goto_2
    :try_start_1
    sget-object v5, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 64
    .line 65
    const-string v6, "Error getting distinct keys"

    .line 66
    .line 67
    invoke-virtual {v5, v6, v4}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    .line 69
    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    :goto_3
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_3

    .line 78
    .line 79
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 80
    .line 81
    const-string v1, "No items to reorder."

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_3
    new-instance v3, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$1;

    .line 88
    .line 89
    invoke-direct {v3, p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$1;-><init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;)V

    .line 90
    .line 91
    .line 92
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->curSortProgress:I

    .line 93
    .line 94
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    :cond_4
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-eqz v4, :cond_9

    .line 103
    .line 104
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    check-cast v4, Ljava/lang/Long;

    .line 109
    .line 110
    new-instance v5, Lcom/activeandroid/query/Select;

    .line 111
    .line 112
    invoke-direct {v5}, Lcom/activeandroid/query/Select;-><init>()V

    .line 113
    .line 114
    .line 115
    const-class v6, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 116
    .line 117
    invoke-virtual {v5, v6}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    const-string v7, "Ascii_Name = ?"

    .line 122
    .line 123
    new-array v8, v1, [Ljava/lang/Object;

    .line 124
    .line 125
    aput-object v4, v8, v0

    .line 126
    .line 127
    invoke-virtual {v5, v7, v8}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    invoke-virtual {v5}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    if-eqz v5, :cond_4

    .line 136
    .line 137
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    if-eqz v7, :cond_5

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_5
    :try_start_2
    invoke-static {v5, v3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 145
    .line 146
    .line 147
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 152
    .line 153
    .line 154
    move-result-wide v8

    .line 155
    invoke-interface {v7, v8, v9}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->convertToOrgKey(J)I

    .line 156
    .line 157
    .line 158
    move-result v7

    .line 159
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->beginTransaction()V

    .line 160
    .line 161
    .line 162
    :try_start_3
    invoke-static {v7}, LG6/e;->s(I)I

    .line 163
    .line 164
    .line 165
    move-result v8

    .line 166
    add-int/2addr v8, v1

    .line 167
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v9

    .line 171
    :goto_5
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 172
    .line 173
    .line 174
    move-result v10

    .line 175
    if-eqz v10, :cond_8

    .line 176
    .line 177
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v10

    .line 181
    check-cast v10, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 182
    .line 183
    new-instance v11, Lcom/activeandroid/query/Select;

    .line 184
    .line 185
    invoke-direct {v11}, Lcom/activeandroid/query/Select;-><init>()V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v11, v6}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 189
    .line 190
    .line 191
    move-result-object v11

    .line 192
    const-string v12, "Name=? AND Path=?"

    .line 193
    .line 194
    const/4 v13, 0x2

    .line 195
    new-array v13, v13, [Ljava/lang/Object;

    .line 196
    .line 197
    iget-object v14, v10, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 198
    .line 199
    aput-object v14, v13, v0

    .line 200
    .line 201
    iget-object v14, v10, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 202
    .line 203
    aput-object v14, v13, v1

    .line 204
    .line 205
    invoke-virtual {v11, v12, v13}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 206
    .line 207
    .line 208
    move-result-object v11

    .line 209
    invoke-virtual {v11}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 210
    .line 211
    .line 212
    move-result-object v11

    .line 213
    check-cast v11, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 214
    .line 215
    if-eqz v11, :cond_6

    .line 216
    .line 217
    move-object v10, v11

    .line 218
    :cond_6
    iget-object v11, v10, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 219
    .line 220
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 221
    .line 222
    .line 223
    move-result v11

    .line 224
    if-eqz v11, :cond_7

    .line 225
    .line 226
    const-wide v11, 0x7fffffffffffffffL

    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    iput-wide v11, v10, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 232
    .line 233
    goto :goto_6

    .line 234
    :catchall_1
    move-exception v0

    .line 235
    goto :goto_a

    .line 236
    :catch_1
    move-exception v6

    .line 237
    goto :goto_8

    .line 238
    :cond_7
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 239
    .line 240
    .line 241
    move-result-object v11

    .line 242
    add-int/lit8 v12, v8, 0x1

    .line 243
    .line 244
    invoke-interface {v11, v7, v8}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 245
    .line 246
    .line 247
    move-result-wide v13

    .line 248
    iput-wide v13, v10, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 249
    .line 250
    move v8, v12

    .line 251
    :goto_6
    invoke-virtual {v10}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->save()Ljava/lang/Long;

    .line 252
    .line 253
    .line 254
    goto :goto_5

    .line 255
    :cond_8
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->setTransactionSuccessful()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 256
    .line 257
    .line 258
    :goto_7
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 259
    .line 260
    .line 261
    goto :goto_9

    .line 262
    :goto_8
    :try_start_4
    sget-object v7, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 263
    .line 264
    new-instance v8, Ljava/lang/StringBuilder;

    .line 265
    .line 266
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 267
    .line 268
    .line 269
    const-string v9, "Save failed for group "

    .line 270
    .line 271
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    invoke-virtual {v7, v4, v6}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 282
    .line 283
    .line 284
    goto :goto_7

    .line 285
    :goto_9
    sget v4, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->curSortProgress:I

    .line 286
    .line 287
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 288
    .line 289
    .line 290
    move-result v5

    .line 291
    add-int/2addr v4, v5

    .line 292
    sput v4, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->curSortProgress:I

    .line 293
    .line 294
    goto/16 :goto_4

    .line 295
    .line 296
    :goto_a
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 297
    .line 298
    .line 299
    throw v0

    .line 300
    :catch_2
    move-exception v5

    .line 301
    sget-object v6, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 302
    .line 303
    new-instance v7, Ljava/lang/StringBuilder;

    .line 304
    .line 305
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 306
    .line 307
    .line 308
    const-string v8, "Sort failed for group "

    .line 309
    .line 310
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    invoke-virtual {v6, v4, v5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 321
    .line 322
    .line 323
    goto/16 :goto_4

    .line 324
    .line 325
    :cond_9
    invoke-static {}, LG6/e;->f()V

    .line 326
    .line 327
    .line 328
    sget-object v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 329
    .line 330
    const-string v1, "reorderDatabase end"

    .line 331
    .line 332
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    return-void

    .line 336
    :goto_b
    if-eqz v3, :cond_a

    .line 337
    .line 338
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 339
    .line 340
    .line 341
    :cond_a
    throw v0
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

.method private shouldExclude(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->excludedPaths:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method private static sortAudiosByLetter(Ljava/util/Map;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p0, :cond_6

    .line 3
    .line 4
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_4

    .line 11
    .line 12
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$2;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$2;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_6

    .line 30
    .line 31
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/util/List;

    .line 46
    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_2

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    :try_start_0
    invoke-static {v3, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :catch_0
    move-exception v5

    .line 61
    invoke-static {v5}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :goto_1
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    const/4 v6, 0x1

    .line 69
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-eqz v7, :cond_5

    .line 74
    .line 75
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    check-cast v7, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 80
    .line 81
    new-instance v8, Lcom/activeandroid/query/Select;

    .line 82
    .line 83
    invoke-direct {v8}, Lcom/activeandroid/query/Select;-><init>()V

    .line 84
    .line 85
    .line 86
    const-class v9, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 87
    .line 88
    invoke-virtual {v8, v9}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    iget-object v9, v7, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 93
    .line 94
    iget-object v10, v7, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 95
    .line 96
    const/4 v11, 0x2

    .line 97
    new-array v11, v11, [Ljava/lang/Object;

    .line 98
    .line 99
    const/4 v12, 0x0

    .line 100
    aput-object v9, v11, v12

    .line 101
    .line 102
    aput-object v10, v11, v0

    .line 103
    .line 104
    const-string v9, "Name=? AND Path=?"

    .line 105
    .line 106
    invoke-virtual {v8, v9, v11}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    invoke-virtual {v8}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    check-cast v8, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 115
    .line 116
    if-eqz v8, :cond_3

    .line 117
    .line 118
    move-object v7, v8

    .line 119
    :cond_3
    iget-object v8, v7, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    if-eqz v8, :cond_4

    .line 126
    .line 127
    const-wide v8, 0x7fffffffffffffffL

    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    iput-wide v8, v7, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    add-int/lit8 v9, v6, 0x1

    .line 140
    .line 141
    invoke-interface {v8, v4, v6}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 142
    .line 143
    .line 144
    move-result-wide v10

    .line 145
    iput-wide v10, v7, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 146
    .line 147
    move v6, v9

    .line 148
    :goto_3
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->save()Ljava/lang/Long;

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_5
    sget v4, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->curSortProgress:I

    .line 153
    .line 154
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    add-int/2addr v4, v3

    .line 159
    sput v4, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->curSortProgress:I

    .line 160
    .line 161
    goto/16 :goto_0

    .line 162
    .line 163
    :cond_6
    :goto_4
    return-void
.end method

.method public static declared-synchronized sortAudiosFromDownload(Landroid/content/Context;Ljava/util/List;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    if-eqz p1, :cond_b

    .line 5
    .line 6
    :try_start_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    goto/16 :goto_9

    .line 13
    .line 14
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$3;

    .line 15
    .line 16
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$3;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    :try_start_1
    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    goto/16 :goto_8

    .line 25
    .line 26
    :catch_0
    move-exception v1

    .line 27
    :try_start_2
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->beginTransaction()V

    .line 31
    .line 32
    .line 33
    sget-object v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 34
    .line 35
    const-string v2, "sortAudiosFromDownload start"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance v1, Ljava/util/HashMap;

    .line 41
    .line 42
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    :cond_1
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    const/4 v3, 0x0

    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 61
    .line 62
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->checkValid()Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-eqz v4, :cond_1

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-interface {v4, v2}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getKeyForSort(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-interface {v5, v4, v3}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 81
    .line 82
    .line 83
    move-result-wide v5

    .line 84
    iput-wide v5, v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 85
    .line 86
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 87
    .line 88
    :try_start_3
    const-string v5, "/"

    .line 89
    .line 90
    invoke-static {v3, v5}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameNoExt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 94
    goto :goto_2

    .line 95
    :catchall_1
    move-exception v5

    .line 96
    :try_start_4
    invoke-static {v5}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 97
    .line 98
    .line 99
    :goto_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    invoke-interface {v5, v3}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->StringToAscII3(Ljava/lang/String;)J

    .line 104
    .line 105
    .line 106
    move-result-wide v5

    .line 107
    iput-wide v5, v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciifilename:J

    .line 108
    .line 109
    invoke-static {v1, v4, v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->addAudioToMap(Ljava/util/Map;ILcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 110
    .line 111
    .line 112
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/meta/Style;->createStyleForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 113
    .line 114
    .line 115
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/meta/Artist;->createArtistForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 116
    .line 117
    .line 118
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/meta/Album;->createAlbumForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 119
    .line 120
    .line 121
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->createAlbumArtistForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Style;->saveAll()V

    .line 126
    .line 127
    .line 128
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Artist;->saveAll()V

    .line 129
    .line 130
    .line 131
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Album;->saveAll()V

    .line 132
    .line 133
    .line 134
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->saveAll()V

    .line 135
    .line 136
    .line 137
    new-instance p0, Lcom/activeandroid/query/Select;

    .line 138
    .line 139
    invoke-direct {p0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    const-class p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 147
    .line 148
    invoke-virtual {p0, p1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    const-string p1, "Ascii_Name ASC"

    .line 153
    .line 154
    invoke-virtual {p0, p1}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    if-eqz p0, :cond_6

    .line 167
    .line 168
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-nez v2, :cond_3

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_3
    new-instance v2, Ljava/util/HashMap;

    .line 176
    .line 177
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 178
    .line 179
    .line 180
    :goto_3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    if-ge v3, v4, :cond_5

    .line 185
    .line 186
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 191
    .line 192
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    iget-wide v6, v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 197
    .line 198
    invoke-interface {v5, v6, v7}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->convertToOrgKey(J)I

    .line 199
    .line 200
    .line 201
    move-result v5

    .line 202
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object v6

    .line 206
    invoke-interface {p1, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v6

    .line 210
    if-eqz v6, :cond_4

    .line 211
    .line 212
    invoke-static {v2, v5, v4}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->addAudioToMap(Ljava/util/Map;ILcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 213
    .line 214
    .line 215
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_5
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    if-eqz p1, :cond_a

    .line 227
    .line 228
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    check-cast p1, Ljava/lang/Integer;

    .line 233
    .line 234
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 235
    .line 236
    .line 237
    move-result v3

    .line 238
    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v4

    .line 242
    check-cast v4, Ljava/util/List;

    .line 243
    .line 244
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    check-cast p1, Ljava/util/List;

    .line 249
    .line 250
    invoke-static {v3, v4, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->addDownloadAudioToDB(ILjava/util/List;Ljava/util/List;)V

    .line 251
    .line 252
    .line 253
    goto :goto_4

    .line 254
    :cond_6
    :goto_5
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    :cond_7
    :goto_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 259
    .line 260
    .line 261
    move-result p1

    .line 262
    if-eqz p1, :cond_a

    .line 263
    .line 264
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    check-cast p1, Ljava/lang/Integer;

    .line 269
    .line 270
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    check-cast p1, Ljava/util/List;

    .line 279
    .line 280
    if-eqz p1, :cond_7

    .line 281
    .line 282
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 283
    .line 284
    .line 285
    move-result v4

    .line 286
    if-eqz v4, :cond_8

    .line 287
    .line 288
    goto :goto_6

    .line 289
    :cond_8
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    const/4 v4, 0x1

    .line 294
    const/4 v5, 0x1

    .line 295
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 296
    .line 297
    .line 298
    move-result v6

    .line 299
    if-eqz v6, :cond_7

    .line 300
    .line 301
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    check-cast v6, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 306
    .line 307
    new-instance v7, Lcom/activeandroid/query/Select;

    .line 308
    .line 309
    invoke-direct {v7}, Lcom/activeandroid/query/Select;-><init>()V

    .line 310
    .line 311
    .line 312
    const-class v8, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 313
    .line 314
    invoke-virtual {v7, v8}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 315
    .line 316
    .line 317
    move-result-object v7

    .line 318
    const-string v8, "Name=? AND Path=?"

    .line 319
    .line 320
    const/4 v9, 0x2

    .line 321
    new-array v9, v9, [Ljava/lang/Object;

    .line 322
    .line 323
    iget-object v10, v6, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 324
    .line 325
    aput-object v10, v9, v3

    .line 326
    .line 327
    iget-object v10, v6, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 328
    .line 329
    aput-object v10, v9, v4

    .line 330
    .line 331
    invoke-virtual {v7, v8, v9}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 332
    .line 333
    .line 334
    move-result-object v7

    .line 335
    invoke-virtual {v7}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 336
    .line 337
    .line 338
    move-result-object v7

    .line 339
    check-cast v7, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 340
    .line 341
    if-eqz v7, :cond_9

    .line 342
    .line 343
    move-object v6, v7

    .line 344
    :cond_9
    invoke-static {}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 345
    .line 346
    .line 347
    move-result-object v7

    .line 348
    add-int/lit8 v8, v5, 0x1

    .line 349
    .line 350
    invoke-interface {v7, v2, v5}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 351
    .line 352
    .line 353
    move-result-wide v9

    .line 354
    iput-wide v9, v6, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 355
    .line 356
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->save()Ljava/lang/Long;

    .line 357
    .line 358
    .line 359
    move v5, v8

    .line 360
    goto :goto_7

    .line 361
    :cond_a
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->setTransactionSuccessful()V

    .line 362
    .line 363
    .line 364
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 365
    .line 366
    .line 367
    sget-object p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 368
    .line 369
    const-string p1, "sortAudiosFromDownload start"

    .line 370
    .line 371
    invoke-virtual {p0, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 372
    .line 373
    .line 374
    monitor-exit v0

    .line 375
    return-void

    .line 376
    :goto_8
    monitor-exit v0

    .line 377
    throw p0

    .line 378
    :cond_b
    :goto_9
    monitor-exit v0

    .line 379
    return-void
.end method


# virtual methods
.method public isScan()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanRequest:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->getState()Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;->SCAN_DONE:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public scan(Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanRequest:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->getState()Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;->SCAN_DONE:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanState;

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    sget-object p1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 14
    .line 15
    const-string p2, "already in scanning."

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->scan_progress:F

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count:I

    .line 26
    .line 27
    const-string v1, ""

    .line 28
    .line 29
    sput-object v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->scanfile_name:Ljava/lang/String;

    .line 30
    .line 31
    sput-boolean v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isSorting:Z

    .line 32
    .line 33
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->curSortProgress:I

    .line 34
    .line 35
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->maxSortProgress:I

    .line 36
    .line 37
    sput v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->totalDbSongsCount:I

    .line 38
    .line 39
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->createBloomFilterForScannedItems()V

    .line 40
    .line 41
    .line 42
    new-instance v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->context:Landroid/content/Context;

    .line 45
    .line 46
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanPolicy:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScannerPolicy;

    .line 47
    .line 48
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;)V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanner:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    .line 52
    .line 53
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->setIncrementScan(Z)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanner:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->setOnFileScanningListener(Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;)V

    .line 59
    .line 60
    .line 61
    new-instance p1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;

    .line 62
    .line 63
    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;-><init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;Z)V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanRequest:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;

    .line 67
    .line 68
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 69
    .line 70
    invoke-interface {p2, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 71
    .line 72
    .line 73
    const-string p1, "LocalScanFile"

    .line 74
    .line 75
    const-string p2, "#Check Scan sate# scan thread execute completed!"

    .line 76
    .line 77
    invoke-static {p1, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public scan_cancel(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScanCancelListender;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanner:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanRequest:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->shutdown()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->mScanRequest:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles$ScanRequest;->quitAndListener(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScanCancelListender;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object p1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->logger:Lorg/apache/log4j/Logger;

    .line 19
    .line 20
    const-string v0, "no scanner or no scan_request found."

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method
