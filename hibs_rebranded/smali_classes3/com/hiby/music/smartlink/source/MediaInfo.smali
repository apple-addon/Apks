.class public Lcom/hiby/music/smartlink/source/MediaInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final CoverSize_Large:I = 0x7800

.field public static final CoverSize_Small:I = 0x1400

.field public static final ErrorCode_Audio_Not_Exist:I = 0x2

.field public static final ErrorCode_Success:I = 0x0

.field public static final ErrorCode_Unsupport_Audio:I = 0x1

.field public static final PlayMode_All:I = 0x2

.field public static final PlayMode_One:I = 0x3

.field public static final PlayMode_Order:I = 0x1

.field public static final PlayMode_Random:I = 0x4

.field public static final PlayState_Error:I = 0x5

.field public static final PlayState_Paused:I = 0x2

.field public static final PlayState_Playing:I = 0x1

.field public static final PlayState_Preparing:I = 0x4

.field public static final PlayState_Stopped:I = 0x3


# instance fields
.field private album:Ljava/lang/String;

.field private artist:Ljava/lang/String;

.field private bitRate:J

.field private channels:I

.field private cover:[B

.field private coverHeight:I

.field private coverWidth:I

.field private curPlayUuid:Ljava/lang/String;

.field private curPlaylistName:Ljava/lang/String;

.field private duration:J

.field private format:Ljava/lang/String;

.field private lyric:[B

.field private lyricFileLength:J

.field private lyricPath:Ljava/lang/String;

.field private mediaName:Ljava/lang/String;

.field private metaInfo:Lcom/hiby/music/smartlink/source/BriefMetaInfo;

.field private playErrorCode:I

.field private playMode:I

.field private playState:I

.field private progress:J

.field private sampleBits:I

.field private sampleRate:J


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getAlbum()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->album:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtist()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBitRate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->bitRate:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getChannels()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->channels:I

    .line 2
    .line 3
    return v0
.end method

.method public getCover()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->cover:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurPlayUuid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->curPlayUuid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->curPlaylistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()Ljava/lang/Long;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->duration:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getFormat()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->format:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLyric()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->lyric:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getLyricFileLength()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->lyricFileLength:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getLyricPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->lyricPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMediaName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->mediaName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMetaInfo()Lcom/hiby/music/smartlink/source/BriefMetaInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->metaInfo:Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlayErrorCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->playErrorCode:I

    .line 2
    .line 3
    return v0
.end method

.method public getPlayMode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->playMode:I

    .line 2
    .line 3
    return v0
.end method

.method public getPlayState()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->playState:I

    .line 2
    .line 3
    return v0
.end method

.method public getProgress()Ljava/lang/Long;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->progress:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSampleBits()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->sampleBits:I

    .line 2
    .line 3
    return v0
.end method

.method public getSampleRate()Ljava/lang/Long;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->sampleRate:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public reset(Z)V
    .locals 5

    .line 1
    const-string v0, "Hiby Music Player"

    .line 2
    .line 3
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->mediaName:Ljava/lang/String;

    .line 4
    .line 5
    const-string v0, ""

    .line 6
    .line 7
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->album:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->artist:Ljava/lang/String;

    .line 10
    .line 11
    const-wide/16 v1, 0x64

    .line 12
    .line 13
    iput-wide v1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->duration:J

    .line 14
    .line 15
    const-wide/16 v1, 0x0

    .line 16
    .line 17
    iput-wide v1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->progress:J

    .line 18
    .line 19
    iput-wide v1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->sampleRate:J

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    iput v3, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->sampleBits:I

    .line 23
    .line 24
    iput v3, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->channels:I

    .line 25
    .line 26
    iput-wide v1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->bitRate:J

    .line 27
    .line 28
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->format:Ljava/lang/String;

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    iput-object v4, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->cover:[B

    .line 32
    .line 33
    iput-object v4, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->lyric:[B

    .line 34
    .line 35
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->lyricPath:Ljava/lang/String;

    .line 36
    .line 37
    iput-wide v1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->lyricFileLength:J

    .line 38
    .line 39
    iput v3, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->playErrorCode:I

    .line 40
    .line 41
    iget-object v1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->metaInfo:Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 42
    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->reset()V

    .line 46
    .line 47
    .line 48
    :cond_0
    if-eqz p1, :cond_1

    .line 49
    .line 50
    iput v3, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->coverWidth:I

    .line 51
    .line 52
    iput v3, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->coverHeight:I

    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    iput p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->playMode:I

    .line 56
    .line 57
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->curPlayUuid:Ljava/lang/String;

    .line 58
    .line 59
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->curPlaylistName:Ljava/lang/String;

    .line 60
    .line 61
    const/4 p1, 0x3

    .line 62
    iput p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->playState:I

    .line 63
    .line 64
    :cond_1
    return-void
.end method

.method public setAlbum(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->album:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setArtist(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBitRate(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->bitRate:J

    .line 2
    .line 3
    return-void
.end method

.method public setChannels(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->channels:I

    .line 2
    .line 3
    return-void
.end method

.method public setCover([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->cover:[B

    .line 2
    .line 3
    return-void
.end method

.method public setCoverSize(II)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->coverWidth:I

    .line 2
    .line 3
    iput p2, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->coverHeight:I

    .line 4
    .line 5
    return-void
.end method

.method public setCurPlayUuid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->curPlayUuid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCurPlaylistName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->curPlaylistName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->duration:J

    .line 2
    .line 3
    return-void
.end method

.method public setFormat(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->format:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLyric([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->lyric:[B

    .line 2
    .line 3
    return-void
.end method

.method public setLyricFileLength(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->lyricFileLength:J

    .line 2
    .line 3
    return-void
.end method

.method public setLyricPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->lyricPath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMediaName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->mediaName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMetaInfo(Lcom/hiby/music/smartlink/source/BriefMetaInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->metaInfo:Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayErrorCode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->playErrorCode:I

    .line 2
    .line 3
    return-void
.end method

.method public setPlayMode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->playMode:I

    .line 2
    .line 3
    return-void
.end method

.method public setPlayState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->playState:I

    .line 2
    .line 3
    return-void
.end method

.method public setProgress(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->progress:J

    .line 2
    .line 3
    return-void
.end method

.method public setSampleBits(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->sampleBits:I

    .line 2
    .line 3
    return-void
.end method

.method public setSampleRate(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/MediaInfo;->sampleRate:J

    .line 2
    .line 3
    return-void
.end method
