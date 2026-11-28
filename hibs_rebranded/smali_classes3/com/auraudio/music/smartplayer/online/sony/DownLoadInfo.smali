.class public Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private countLength:J

.field private readLength:J

.field private savePath:Ljava/lang/String;

.field private sonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;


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
.method public equals(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->getSonyAudioInfoBean()Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->getSonyAudioInfoBean()Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    :goto_0
    return p1
.end method

.method public getCountLength()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->countLength:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getReadLength()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->readLength:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSavePath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->savePath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSonyAudioInfoBean()Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->sonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->sonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public setCountLength(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->countLength:J

    .line 2
    .line 3
    return-void
.end method

.method public setReadLength(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->readLength:J

    .line 2
    .line 3
    return-void
.end method

.method public setSavePath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->savePath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSonyAudioInfoBean(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->sonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 2
    .line 3
    return-void
.end method
