.class public Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private bits:Ljava/lang/Integer;

.field private channels:Ljava/lang/Integer;

.field private duration:Ljava/lang/Integer;

.field private format:Ljava/lang/Integer;

.field private lastListenTime:Ljava/util/Date;

.field private name:Ljava/lang/String;

.field private pathOnClient:Ljava/lang/String;

.field private rate:Ljava/lang/Integer;

.field private style:Ljava/lang/String;

.field private totalCounts:Ljava/lang/Integer;

.field private userEmail:Ljava/lang/String;

.field private uuid:Ljava/lang/String;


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

.method public static calculateAudioUuid(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/MD5Util;->encode2hex(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static calculateAudioUuid(Ljava/lang/String;Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;)Ljava/lang/String;
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->pathOnClient:Ljava/lang/String;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/MD5Util;->encode2hex(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->duration:Ljava/lang/Integer;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static calculateAudioUuid(Ljava/lang/String;Ljava/lang/String;J)Ljava/lang/String;
    .locals 2

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/MD5Util;->encode2hex(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public getBits()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->bits:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getChannels()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->channels:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->duration:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFormat()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->format:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLastListenTime()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->lastListenTime:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPathOnClient()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->pathOnClient:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRate()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->rate:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStyle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->style:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotalCounts()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->totalCounts:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUserEmail()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->userEmail:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUuid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->uuid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBits(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->bits:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setChannels(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->channels:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->duration:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setFormat(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->format:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setLastListenTime(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->lastListenTime:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPathOnClient(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->pathOnClient:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRate(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->rate:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setStyle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->style:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTotalCounts(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->totalCounts:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setUserEmail(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->userEmail:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUuid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->uuid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
