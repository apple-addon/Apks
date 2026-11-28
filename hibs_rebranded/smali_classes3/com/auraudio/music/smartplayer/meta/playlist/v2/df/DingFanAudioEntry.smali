.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;
.source "SourceFile"


# instance fields
.field private audioCategoryId:I

.field private bitDepth:I

.field private mp3Uri:Ljava/lang/String;

.field private needRequestRealUrl:Z

.field private needRequestToken:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->needRequestRealUrl:Z

    .line 3
    const-string v0, ""

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->mp3Uri:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;IIZ)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->needRequestRealUrl:Z

    .line 6
    const-string p1, ""

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->mp3Uri:Ljava/lang/String;

    .line 7
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->bitDepth:I

    .line 8
    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->audioCategoryId:I

    .line 9
    iput-boolean p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->needRequestToken:Z

    return-void
.end method


# virtual methods
.method public getAudioCategoryId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->audioCategoryId:I

    .line 2
    .line 3
    return v0
.end method

.method public getBitDepth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->bitDepth:I

    .line 2
    .line 3
    return v0
.end method

.method public getMp3Uri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->mp3Uri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public needRequestRealUrl()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->needRequestRealUrl:Z

    .line 2
    .line 3
    return v0
.end method

.method public needRequestToken()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->needRequestToken:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAudioCategoryId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->audioCategoryId:I

    .line 2
    .line 3
    return-void
.end method

.method public setBitDepth(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->bitDepth:I

    .line 2
    .line 3
    return-void
.end method

.method public setMp3Uri(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->mp3Uri:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setNeedRequestRealUrl(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->needRequestRealUrl:Z

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "uri="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;->getUri()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, ";needRequestToken="

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->needRequestToken:Z

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method
