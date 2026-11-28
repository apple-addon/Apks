.class public Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "extra"


# instance fields
.field private localAudioInfo:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 3
    new-instance p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    invoke-direct {p3, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;->localAudioInfo:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V
    .locals 0

    .line 5
    invoke-direct {p0, p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    return-void
.end method


# virtual methods
.method public audioEntry()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyLocalAudioEntry;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;->uri()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;->extra()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyLocalAudioEntry;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 2
    .line 3
    return-object v0
.end method

.method public extra()Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;->localAudioInfo:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getKeyValue(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/alibaba/fastjson/JSONObject;

    .line 12
    .line 13
    invoke-direct {v1}, Lcom/alibaba/fastjson/JSONObject;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/16 v3, 0x10

    .line 27
    .line 28
    if-lt v2, v3, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    sub-int/2addr v2, v3

    .line 35
    const/4 v4, 0x0

    .line 36
    invoke-virtual {v0, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    sub-int/2addr v4, v3

    .line 45
    invoke-virtual {v0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v3, "securityKey"

    .line 50
    .line 51
    invoke-virtual {v1, v3, v2}, Lcom/alibaba/fastjson/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    const-string v2, "initVector"

    .line 55
    .line 56
    invoke-virtual {v1, v2, v0}, Lcom/alibaba/fastjson/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    :cond_0
    invoke-virtual {v1}, Lcom/alibaba/fastjson/JSON;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    return-object v0
.end method

.method public getExpireTime()J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public isExpired()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-object v0
.end method

.method public uri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 4
    .line 5
    return-object v0
.end method
