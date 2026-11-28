.class public Lcom/auraudio/music/onlinesource/sonyhires/d$n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/d;->m(Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$n;->a:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 4
    .param p1    # Lja/D;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "[common]"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$n;->a:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->auditionUrl:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    new-instance v0, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$n;->a:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 34
    .line 35
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->name:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, "[mp3\u8bd5\u542c]"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$n;->a:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 52
    .line 53
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->artist:Ljava/lang/String;

    .line 54
    .line 55
    iput-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 56
    .line 57
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->album:Ljava/lang/String;

    .line 58
    .line 59
    iput-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 60
    .line 61
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 62
    .line 63
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    sget-object v3, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 70
    .line 71
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    const-string v3, ""

    .line 76
    .line 77
    invoke-direct {v0, p1, v1, v3, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->init()V

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 88
    .line 89
    .line 90
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->insertAndPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 91
    .line 92
    .line 93
    :cond_0
    return-void
.end method
