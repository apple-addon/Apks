.class public Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/queue/Cooker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CookTask"
.end annotation


# instance fields
.field private callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

.field private genenicPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

.field private index:I

.field private isPlayNext:Z

.field private prepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->genenicPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->index:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->isPlayNext:Z

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->prepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->genenicPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->index:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->isPlayNext:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->prepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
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
    const-string v1, "CookTask{index="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->index:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", callback="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", isPlayNext="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->isPlayNext:Z

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", prepareAudioPlayCallback="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/queue/Cooker$CookTask;->prepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const/16 v1, 0x7d

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method
