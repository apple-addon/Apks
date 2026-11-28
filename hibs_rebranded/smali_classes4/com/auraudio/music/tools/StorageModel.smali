.class public Lcom/auraudio/music/tools/StorageModel;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public isSD:Z

.field public isUSB:Z

.field public mCoverResourceId:I

.field public mFreeSize:J

.field mImgResources:[I

.field public mMediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .annotation runtime Lcom/alibaba/fastjson/annotation/JSONField;
        serialize = false
    .end annotation
.end field

.field public mPath:Ljava/lang/String;

.field public mProgress:I

.field public mSongCount:I

.field public mStorageName:Ljava/lang/String;

.field public mTotalSize:J

.field public sortValue:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZLjava/lang/String;[I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0802ee

    .line 5
    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/tools/StorageModel;->mCoverResourceId:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/auraudio/music/tools/StorageModel;->mSongCount:I

    .line 11
    .line 12
    iput v0, p0, Lcom/auraudio/music/tools/StorageModel;->sortValue:I

    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/tools/StorageModel;->mMediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 15
    .line 16
    iput-object p5, p0, Lcom/auraudio/music/tools/StorageModel;->mImgResources:[I

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    aget p2, p5, v0

    .line 21
    .line 22
    iput p2, p0, Lcom/auraudio/music/tools/StorageModel;->mCoverResourceId:I

    .line 23
    .line 24
    iput-object p4, p0, Lcom/auraudio/music/tools/StorageModel;->mStorageName:Ljava/lang/String;

    .line 25
    .line 26
    const/4 p2, 0x5

    .line 27
    iput p2, p0, Lcom/auraudio/music/tools/StorageModel;->sortValue:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p2, 0x1

    .line 31
    aget p2, p5, p2

    .line 32
    .line 33
    iput p2, p0, Lcom/auraudio/music/tools/StorageModel;->mCoverResourceId:I

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->name()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    iput-object p2, p0, Lcom/auraudio/music/tools/StorageModel;->mStorageName:Ljava/lang/String;

    .line 40
    .line 41
    :goto_0
    if-eqz p3, :cond_1

    .line 42
    .line 43
    const/4 p2, -0x1

    .line 44
    iput p2, p0, Lcom/auraudio/music/tools/StorageModel;->mSongCount:I

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getAudioCountForSdcard(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    iput p2, p0, Lcom/auraudio/music/tools/StorageModel;->mSongCount:I

    .line 56
    .line 57
    :goto_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->size()J

    .line 58
    .line 59
    .line 60
    move-result-wide p2

    .line 61
    iput-wide p2, p0, Lcom/auraudio/music/tools/StorageModel;->mTotalSize:J

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->freeSize()J

    .line 64
    .line 65
    .line 66
    move-result-wide p2

    .line 67
    iput-wide p2, p0, Lcom/auraudio/music/tools/StorageModel;->mFreeSize:J

    .line 68
    .line 69
    iget-wide p4, p0, Lcom/auraudio/music/tools/StorageModel;->mTotalSize:J

    .line 70
    .line 71
    invoke-direct {p0, p4, p5, p2, p3}, Lcom/auraudio/music/tools/StorageModel;->getProgress(JJ)I

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    iput p2, p0, Lcom/auraudio/music/tools/StorageModel;->mProgress:I

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, p0, Lcom/auraudio/music/tools/StorageModel;->mPath:Ljava/lang/String;

    .line 82
    .line 83
    return-void
.end method

.method private getProgress(JJ)I
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    const-wide/32 v0, 0x100000

    .line 10
    .line 11
    .line 12
    div-long/2addr p1, v0

    .line 13
    long-to-double p1, p1

    .line 14
    div-long/2addr p3, v0

    .line 15
    long-to-double p3, p3

    .line 16
    div-double/2addr p3, p1

    .line 17
    const-wide/high16 p1, 0x4059000000000000L    # 100.0

    .line 18
    .line 19
    mul-double p3, p3, p1

    .line 20
    .line 21
    double-to-int p1, p3

    .line 22
    rsub-int/lit8 p1, p1, 0x64

    .line 23
    .line 24
    return p1
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    if-eqz p1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    check-cast p1, Lcom/auraudio/music/tools/StorageModel;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/tools/StorageModel;->mPath:Ljava/lang/String;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/auraudio/music/tools/StorageModel;->mPath:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1

    .line 29
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 30
    return p1
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/StorageModel;->mPath:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v0, v1, v2

    .line 8
    .line 9
    invoke-static {v1}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public setSD(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/StorageModel;->isSD:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x4

    .line 6
    iput p1, p0, Lcom/auraudio/music/tools/StorageModel;->sortValue:I

    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/tools/StorageModel;->mImgResources:[I

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    aget p1, p1, v0

    .line 12
    .line 13
    iput p1, p0, Lcom/auraudio/music/tools/StorageModel;->mCoverResourceId:I

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public setUSB(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/StorageModel;->isUSB:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    iput p1, p0, Lcom/auraudio/music/tools/StorageModel;->sortValue:I

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/StorageModel;->mImgResources:[I

    .line 9
    .line 10
    aget p1, v0, p1

    .line 11
    .line 12
    iput p1, p0, Lcom/auraudio/music/tools/StorageModel;->mCoverResourceId:I

    .line 13
    .line 14
    :cond_0
    return-void
.end method
