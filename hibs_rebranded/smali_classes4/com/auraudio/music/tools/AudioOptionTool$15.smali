.class Lcom/auraudio/music/tools/AudioOptionTool$15;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool;->removeFromList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$indexes:Ljava/util/List;

.field final synthetic val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$15;->val$indexes:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$15;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$15;->val$indexes:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$15;->val$indexes:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/Integer;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$15;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-virtual {v2, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 40
    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 44
    .line 45
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_0

    .line 58
    .line 59
    invoke-static {}, La5/g;->f()La5/g;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v2, v1}, La5/g;->e(Ljava/lang/String;)Lcom/auraudio/music/database/entity/local/MetaFileModel;

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$15;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$15;->val$indexes:Ljava/util/List;

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1100()V

    .line 75
    .line 76
    .line 77
    :try_start_0
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 78
    .line 79
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 80
    .line 81
    .line 82
    const-class v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->count()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-nez v0, :cond_2

    .line 93
    .line 94
    invoke-static {}, La5/g;->f()La5/g;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0}, La5/g;->b()V

    .line 99
    .line 100
    .line 101
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    const/4 v1, 0x0

    .line 106
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setCurrentPlayingAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 107
    .line 108
    .line 109
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->stop()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :catchall_0
    move-exception v0

    .line 118
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    :cond_2
    :goto_1
    return-void
.end method
