.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$3;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->onClickMoreButton()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x1

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    if-eqz v1, :cond_3

    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    :cond_0
    :goto_0
    const/4 v2, 0x0

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 52
    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->exist()Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_2

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const/4 v2, 0x0

    .line 67
    :goto_1
    move v3, v0

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    sget-object v5, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 74
    .line 75
    invoke-virtual {v1, v5}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_0

    .line 80
    .line 81
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlaylistName()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    if-eqz v1, :cond_0

    .line 86
    .line 87
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlaylistName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    const-string v5, ""

    .line 92
    .line 93
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_4

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_4
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    if-eqz v4, :cond_0

    .line 105
    .line 106
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-nez v0, :cond_0

    .line 115
    .line 116
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    :goto_2
    if-eqz v2, :cond_5

    .line 125
    .line 126
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 127
    .line 128
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 129
    .line 130
    invoke-static {v0, p1, v3, v4}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForAudioPlay(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    return-void
.end method
