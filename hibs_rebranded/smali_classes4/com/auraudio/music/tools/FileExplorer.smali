.class public Lcom/auraudio/music/tools/FileExplorer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/FileExplorer$SortThread;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "FileExplorer"

.field public static fileExplorer:Lcom/auraudio/music/tools/FileExplorer;

.field public static mCurrentDirectory:Ljava/io/File;


# instance fields
.field public LOADING_END:Z

.field private SDcardfileList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private final SORT_FINISH:I

.field filterStartwords:[Ljava/lang/String;

.field private isShowAndroid:Z

.field protected lrcList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private mCallback:Lcom/auraudio/music/tools/SortCallback;

.field protected mDirIndex:I

.field protected mDirList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field protected mEverythingList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field protected mFileList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field protected mFileNameFilter:Ljava/io/FilenameFilter;

.field private mFile_size_limit:J

.field mHandler:Landroid/os/Handler;

.field protected mShowHidden:Z

.field private pool2:Ljava/util/concurrent/ExecutorService;

.field specialDircetory:[Ljava/lang/String;

.field supportStartwords:[Ljava/lang/String;

.field private tempAudio:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput v1, v0, Lcom/auraudio/music/tools/FileExplorer;->SORT_FINISH:I

    .line 8
    .line 9
    new-instance v2, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v2, v0, Lcom/auraudio/music/tools/FileExplorer;->mEverythingList:Ljava/util/List;

    .line 15
    .line 16
    new-instance v2, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v2, v0, Lcom/auraudio/music/tools/FileExplorer;->mFileList:Ljava/util/List;

    .line 22
    .line 23
    new-instance v2, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v2, v0, Lcom/auraudio/music/tools/FileExplorer;->mDirList:Ljava/util/List;

    .line 29
    .line 30
    new-instance v2, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v2, v0, Lcom/auraudio/music/tools/FileExplorer;->lrcList:Ljava/util/List;

    .line 36
    .line 37
    const-string v17, "Record"

    .line 38
    .line 39
    const-string v18, "Call"

    .line 40
    .line 41
    const-string v3, "Pictures"

    .line 42
    .line 43
    const-string v4, "DCIM"

    .line 44
    .line 45
    const-string v5, "."

    .line 46
    .line 47
    const-string v6, "LOST.DIR"

    .line 48
    .line 49
    const-string v7, "system"

    .line 50
    .line 51
    const-string v8, "Sdk"

    .line 52
    .line 53
    const-string v9, "360"

    .line 54
    .line 55
    const-string v10, "youku"

    .line 56
    .line 57
    const-string v11, "360Log"

    .line 58
    .line 59
    const-string v12, "tudou"

    .line 60
    .line 61
    const-string v13, "QQLive"

    .line 62
    .line 63
    const-string v14, "91PandaReader"

    .line 64
    .line 65
    const-string v15, "Amap"

    .line 66
    .line 67
    const-string v16, "Movies"

    .line 68
    .line 69
    filled-new-array/range {v3 .. v18}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iput-object v2, v0, Lcom/auraudio/music/tools/FileExplorer;->filterStartwords:[Ljava/lang/String;

    .line 74
    .line 75
    const-string v2, "Android"

    .line 76
    .line 77
    const-string v3, "data"

    .line 78
    .line 79
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    iput-object v2, v0, Lcom/auraudio/music/tools/FileExplorer;->supportStartwords:[Ljava/lang/String;

    .line 84
    .line 85
    const-string v2, "com.netease.cloudmusic"

    .line 86
    .line 87
    filled-new-array {v2}, [Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    iput-object v2, v0, Lcom/auraudio/music/tools/FileExplorer;->specialDircetory:[Ljava/lang/String;

    .line 92
    .line 93
    iput v1, v0, Lcom/auraudio/music/tools/FileExplorer;->mDirIndex:I

    .line 94
    .line 95
    iput-boolean v1, v0, Lcom/auraudio/music/tools/FileExplorer;->mShowHidden:Z

    .line 96
    .line 97
    new-instance v2, Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-object v2, v0, Lcom/auraudio/music/tools/FileExplorer;->tempAudio:Ljava/util/List;

    .line 103
    .line 104
    new-instance v2, Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 107
    .line 108
    .line 109
    iput-object v2, v0, Lcom/auraudio/music/tools/FileExplorer;->SDcardfileList:Ljava/util/List;

    .line 110
    .line 111
    const/4 v2, 0x1

    .line 112
    iput-boolean v2, v0, Lcom/auraudio/music/tools/FileExplorer;->LOADING_END:Z

    .line 113
    .line 114
    const-wide/16 v2, -0x1

    .line 115
    .line 116
    iput-wide v2, v0, Lcom/auraudio/music/tools/FileExplorer;->mFile_size_limit:J

    .line 117
    .line 118
    new-instance v2, Lcom/auraudio/music/tools/FileExplorer$1;

    .line 119
    .line 120
    invoke-direct {v2, v0}, Lcom/auraudio/music/tools/FileExplorer$1;-><init>(Lcom/auraudio/music/tools/FileExplorer;)V

    .line 121
    .line 122
    .line 123
    iput-object v2, v0, Lcom/auraudio/music/tools/FileExplorer;->mHandler:Landroid/os/Handler;

    .line 124
    .line 125
    iput-boolean v1, v0, Lcom/auraudio/music/tools/FileExplorer;->isShowAndroid:Z

    .line 126
    .line 127
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/FileExplorer;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileExplorer;->tempAudio:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/SortCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileExplorer;->mCallback:Lcom/auraudio/music/tools/SortCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/FileExplorer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileExplorer;->update()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/FileExplorer;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/FileExplorer;->fileExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/FileExplorer;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/tools/FileExplorer;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/FileExplorer;->fileExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/FileExplorer;->fileExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 13
    .line 14
    return-object v0
.end method

.method private update()V
    .locals 10

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer;->mDirList:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer;->mFileList:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, Lcom/auraudio/music/tools/FileExplorer;->mDirIndex:I

    .line 18
    .line 19
    sget-object v1, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_f

    .line 26
    .line 27
    sget-object v1, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    array-length v2, v1

    .line 34
    const/4 v3, 0x0

    .line 35
    :goto_0
    if-ge v3, v2, :cond_a

    .line 36
    .line 37
    aget-object v4, v1, v3

    .line 38
    .line 39
    invoke-virtual {v4}, Ljava/io/File;->canRead()Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-nez v5, :cond_1

    .line 44
    .line 45
    goto/16 :goto_4

    .line 46
    .line 47
    :cond_1
    invoke-virtual {v4}, Ljava/io/File;->isDirectory()Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_9

    .line 52
    .line 53
    const/4 v5, 0x0

    .line 54
    :goto_1
    iget-object v6, p0, Lcom/auraudio/music/tools/FileExplorer;->filterStartwords:[Ljava/lang/String;

    .line 55
    .line 56
    array-length v6, v6

    .line 57
    if-ge v5, v6, :cond_3

    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    iget-object v7, p0, Lcom/auraudio/music/tools/FileExplorer;->filterStartwords:[Ljava/lang/String;

    .line 64
    .line 65
    aget-object v7, v7, v5

    .line 66
    .line 67
    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_2

    .line 72
    .line 73
    goto/16 :goto_4

    .line 74
    .line 75
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    invoke-virtual {v4}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    iget-object v7, p0, Lcom/auraudio/music/tools/FileExplorer;->supportStartwords:[Ljava/lang/String;

    .line 87
    .line 88
    const/4 v8, 0x1

    .line 89
    aget-object v7, v7, v8

    .line 90
    .line 91
    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-eqz v6, :cond_4

    .line 96
    .line 97
    if-eqz v5, :cond_4

    .line 98
    .line 99
    invoke-virtual {v5}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    iget-object v7, p0, Lcom/auraudio/music/tools/FileExplorer;->supportStartwords:[Ljava/lang/String;

    .line 104
    .line 105
    aget-object v7, v7, v0

    .line 106
    .line 107
    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 108
    .line 109
    .line 110
    move-result v6

    .line 111
    if-nez v6, :cond_4

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_4
    if-eqz v5, :cond_8

    .line 115
    .line 116
    invoke-virtual {v5}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    iget-object v7, p0, Lcom/auraudio/music/tools/FileExplorer;->supportStartwords:[Ljava/lang/String;

    .line 121
    .line 122
    aget-object v7, v7, v0

    .line 123
    .line 124
    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    if-eqz v6, :cond_5

    .line 129
    .line 130
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    iget-object v7, p0, Lcom/auraudio/music/tools/FileExplorer;->supportStartwords:[Ljava/lang/String;

    .line 135
    .line 136
    aget-object v7, v7, v8

    .line 137
    .line 138
    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-nez v6, :cond_5

    .line 143
    .line 144
    iget-boolean v6, p0, Lcom/auraudio/music/tools/FileExplorer;->isShowAndroid:Z

    .line 145
    .line 146
    if-nez v6, :cond_5

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_5
    invoke-virtual {v5}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    if-eqz v6, :cond_8

    .line 154
    .line 155
    invoke-virtual {v5}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    invoke-virtual {v6}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    iget-object v7, p0, Lcom/auraudio/music/tools/FileExplorer;->supportStartwords:[Ljava/lang/String;

    .line 164
    .line 165
    aget-object v7, v7, v0

    .line 166
    .line 167
    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 168
    .line 169
    .line 170
    move-result v6

    .line 171
    if-eqz v6, :cond_8

    .line 172
    .line 173
    invoke-virtual {v5}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    iget-object v6, p0, Lcom/auraudio/music/tools/FileExplorer;->supportStartwords:[Ljava/lang/String;

    .line 178
    .line 179
    aget-object v6, v6, v8

    .line 180
    .line 181
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 182
    .line 183
    .line 184
    move-result v5

    .line 185
    if-eqz v5, :cond_8

    .line 186
    .line 187
    iget-object v5, p0, Lcom/auraudio/music/tools/FileExplorer;->specialDircetory:[Ljava/lang/String;

    .line 188
    .line 189
    array-length v6, v5

    .line 190
    const/4 v7, 0x0

    .line 191
    :goto_2
    if-ge v7, v6, :cond_7

    .line 192
    .line 193
    aget-object v8, v5, v7

    .line 194
    .line 195
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v9

    .line 199
    invoke-virtual {v9, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 200
    .line 201
    .line 202
    move-result v8

    .line 203
    if-eqz v8, :cond_6

    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_6
    add-int/lit8 v7, v7, 0x1

    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_7
    iget-boolean v5, p0, Lcom/auraudio/music/tools/FileExplorer;->isShowAndroid:Z

    .line 210
    .line 211
    if-nez v5, :cond_8

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_8
    :goto_3
    iget-object v5, p0, Lcom/auraudio/music/tools/FileExplorer;->mDirList:Ljava/util/List;

    .line 215
    .line 216
    invoke-interface {v5, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    :cond_9
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 220
    .line 221
    goto/16 :goto_0

    .line 222
    .line 223
    :cond_a
    sget-object v1, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 224
    .line 225
    iget-object v2, p0, Lcom/auraudio/music/tools/FileExplorer;->mFileNameFilter:Ljava/io/FilenameFilter;

    .line 226
    .line 227
    invoke-virtual {v1, v2}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    array-length v2, v1

    .line 232
    :goto_5
    if-ge v0, v2, :cond_f

    .line 233
    .line 234
    aget-object v3, v1, v0

    .line 235
    .line 236
    invoke-virtual {v3}, Ljava/io/File;->canRead()Z

    .line 237
    .line 238
    .line 239
    move-result v4

    .line 240
    if-eqz v4, :cond_e

    .line 241
    .line 242
    invoke-virtual {v3}, Ljava/io/File;->isDirectory()Z

    .line 243
    .line 244
    .line 245
    move-result v4

    .line 246
    if-nez v4, :cond_e

    .line 247
    .line 248
    invoke-virtual {v3}, Ljava/io/File;->isHidden()Z

    .line 249
    .line 250
    .line 251
    move-result v4

    .line 252
    if-eqz v4, :cond_b

    .line 253
    .line 254
    iget-boolean v4, p0, Lcom/auraudio/music/tools/FileExplorer;->mShowHidden:Z

    .line 255
    .line 256
    if-nez v4, :cond_b

    .line 257
    .line 258
    goto :goto_6

    .line 259
    :cond_b
    iget-object v4, p0, Lcom/auraudio/music/tools/FileExplorer;->mFileList:Ljava/util/List;

    .line 260
    .line 261
    invoke-interface {v4, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    if-eqz v4, :cond_c

    .line 266
    .line 267
    goto :goto_6

    .line 268
    :cond_c
    iget-wide v4, p0, Lcom/auraudio/music/tools/FileExplorer;->mFile_size_limit:J

    .line 269
    .line 270
    const-wide/16 v6, -0x1

    .line 271
    .line 272
    cmp-long v8, v4, v6

    .line 273
    .line 274
    if-eqz v8, :cond_d

    .line 275
    .line 276
    invoke-virtual {v3}, Ljava/io/File;->length()J

    .line 277
    .line 278
    .line 279
    move-result-wide v4

    .line 280
    iget-wide v6, p0, Lcom/auraudio/music/tools/FileExplorer;->mFile_size_limit:J

    .line 281
    .line 282
    cmp-long v8, v4, v6

    .line 283
    .line 284
    if-lez v8, :cond_d

    .line 285
    .line 286
    goto :goto_6

    .line 287
    :cond_d
    iget-object v4, p0, Lcom/auraudio/music/tools/FileExplorer;->mFileList:Ljava/util/List;

    .line 288
    .line 289
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    :cond_e
    :goto_6
    add-int/lit8 v0, v0, 0x1

    .line 293
    .line 294
    goto :goto_5

    .line 295
    :cond_f
    return-void
.end method


# virtual methods
.method public back(Landroid/content/Context;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/FileExplorer;->SDcardfileList:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/tools/ExternalStorage;->getInstance()Lcom/auraudio/music/tools/ExternalStorage;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, p1}, Lcom/auraudio/music/tools/ExternalStorage;->getExternalPath(Landroid/content/Context;)Ljava/util/ArrayList;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-ge v1, v2, :cond_0

    .line 24
    .line 25
    iget-object v2, p0, Lcom/auraudio/music/tools/FileExplorer;->SDcardfileList:Ljava/util/List;

    .line 26
    .line 27
    new-instance v3, Ljava/io/File;

    .line 28
    .line 29
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    check-cast v4, Ljava/lang/String;

    .line 34
    .line 35
    invoke-direct {v3, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    add-int/lit8 v1, v1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/FileExplorer;->SDcardfileList:Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    const/4 v1, 0x1

    .line 51
    if-le p1, v1, :cond_1

    .line 52
    .line 53
    sget-object p1, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    sget-object v2, Lcom/auraudio/music/ui/fragment/R0;->T:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    return v0

    .line 76
    :cond_1
    sget-object p1, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    sget-object v2, Lcom/auraudio/music/ui/fragment/R0;->T:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_2

    .line 93
    .line 94
    return v0

    .line 95
    :cond_2
    sget-object p1, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-nez p1, :cond_3

    .line 102
    .line 103
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    sput-object p1, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_3
    sput-object p1, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 111
    .line 112
    :goto_1
    return v1

    .line 113
    :catch_0
    return v0
.end method

.method public getALlFileList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer;->mEverythingList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAllData(Lcom/auraudio/music/tools/SortCallback;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/tools/FileExplorer;->LOADING_END:Z

    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/FileExplorer;->mCallback:Lcom/auraudio/music/tools/SortCallback;

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/tools/FileExplorer;->pool2:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 p1, 0x1

    .line 14
    invoke-static {p1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/auraudio/music/tools/FileExplorer;->pool2:Ljava/util/concurrent/ExecutorService;

    .line 19
    .line 20
    new-instance v0, Lcom/auraudio/music/tools/FileExplorer$SortThread;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/FileExplorer$SortThread;-><init>(Lcom/auraudio/music/tools/FileExplorer;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public getCurrentDirName()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public getDirList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer;->mDirList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer;->mFileList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getlrcpath(Landroid/content/Context;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/FileExplorer;->lrcList:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public gotoDir(Ljava/io/File;)Z
    .locals 0

    .line 1
    sput-object p1, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    const/4 p1, 0x1

    return p1
.end method

.method public gotoDir(Ljava/lang/String;)Z
    .locals 1

    .line 2
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    const/4 p1, 0x1

    return p1
.end method

.method public nextDir()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileExplorer;->mDirList:Ljava/util/List;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/tools/FileExplorer;->mDirIndex:I

    .line 4
    .line 5
    add-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    iput v2, p0, Lcom/auraudio/music/tools/FileExplorer;->mDirIndex:I

    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/io/File;

    .line 14
    .line 15
    sput-object v0, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0
.end method

.method public previousDir()Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/FileExplorer;->mDirIndex:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/tools/FileExplorer;->mDirList:Ljava/util/List;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    sub-int/2addr v0, v2

    .line 11
    iput v0, p0, Lcom/auraudio/music/tools/FileExplorer;->mDirIndex:I

    .line 12
    .line 13
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/io/File;

    .line 18
    .line 19
    sput-object v0, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 20
    .line 21
    return v2
.end method

.method public serarchlrc(Ljava/io/File;Landroid/content/Context;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    array-length v0, p1

    .line 6
    if-lez v0, :cond_2

    .line 7
    .line 8
    array-length v0, p1

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_2

    .line 11
    .line 12
    aget-object v2, p1, v1

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/io/File;->canRead()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, v2, p2}, Lcom/auraudio/music/tools/FileExplorer;->serarchlrc(Ljava/io/File;Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const-string v4, ".lrc"

    .line 35
    .line 36
    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    iget-object v3, p0, Lcom/auraudio/music/tools/FileExplorer;->lrcList:Ljava/util/List;

    .line 43
    .line 44
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return-void
.end method

.method public setFileExplorer(Ljava/lang/String;Ljava/io/FilenameFilter;Z)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/tools/FileExplorer;->fileExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    iput-object p2, p0, Lcom/auraudio/music/tools/FileExplorer;->mFileNameFilter:Ljava/io/FilenameFilter;

    .line 3
    iput-boolean p3, p0, Lcom/auraudio/music/tools/FileExplorer;->mShowHidden:Z

    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/FileExplorer;->gotoDir(Ljava/lang/String;)Z

    return-void
.end method

.method public setFileExplorer(Ljava/lang/String;Ljava/io/FilenameFilter;ZJ)V
    .locals 1

    .line 5
    sput-object p0, Lcom/auraudio/music/tools/FileExplorer;->fileExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/FileExplorer;->mFileNameFilter:Ljava/io/FilenameFilter;

    .line 7
    iput-boolean p3, p0, Lcom/auraudio/music/tools/FileExplorer;->mShowHidden:Z

    .line 8
    sget-object p2, Lcom/auraudio/music/tools/FileExplorer;->TAG:Ljava/lang/String;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "setFileExplorer: mFile_size_limit\uff1a"

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p4, p5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-static {p2, p3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const-wide/16 p2, 0x0

    cmp-long v0, p4, p2

    if-gtz v0, :cond_0

    const-wide/32 p2, 0x80000

    .line 9
    iput-wide p2, p0, Lcom/auraudio/music/tools/FileExplorer;->mFile_size_limit:J

    goto :goto_0

    .line 10
    :cond_0
    iput-wide p4, p0, Lcom/auraudio/music/tools/FileExplorer;->mFile_size_limit:J

    .line 11
    :goto_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/FileExplorer;->gotoDir(Ljava/lang/String;)Z

    return-void
.end method

.method public setFileNameFilter(Ljava/io/FilenameFilter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileExplorer;->mFileNameFilter:Ljava/io/FilenameFilter;

    .line 2
    .line 3
    return-void
.end method

.method public setShowAndroidData(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/FileExplorer;->isShowAndroid:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShowHidden(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/FileExplorer;->mShowHidden:Z

    .line 2
    .line 3
    return-void
.end method
