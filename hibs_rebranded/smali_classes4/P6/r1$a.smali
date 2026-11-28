.class public LP6/r1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/r1;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public final synthetic c:LP6/r1;


# direct methods
.method public constructor <init>(LP6/r1;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/r1$a;->c:LP6/r1;

    .line 2
    .line 3
    iput-object p2, p0, LP6/r1$a;->a:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 4
    .line 5
    iput-object p3, p0, LP6/r1$a;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onCompleted(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ")V"
        }
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    const-string p1, "playlist is null"

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LP6/r1$a;->c:LP6/r1;

    .line 17
    .line 18
    iget-object p2, p0, LP6/r1$a;->a:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 19
    .line 20
    iget-object v0, p0, LP6/r1$a;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 21
    .line 22
    invoke-static {p1, p3, p2, v0}, LP6/r1;->g(LP6/r1;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, LP6/r1$a;->c:LP6/r1;

    .line 30
    .line 31
    invoke-static {p1}, LP6/r1;->h(LP6/r1;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 48
    .line 49
    if-eqz p2, :cond_2

    .line 50
    .line 51
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 52
    .line 53
    new-instance p2, Ljava/io/File;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->uri()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-eqz p1, :cond_1

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    const-string p1, ""

    .line 74
    .line 75
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    sget-object p3, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 80
    .line 81
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    const/4 p3, 0x1

    .line 86
    new-array p3, p3, [Ljava/lang/Object;

    .line 87
    .line 88
    const/4 v0, 0x0

    .line 89
    aput-object p1, p3, v0

    .line 90
    .line 91
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->configure([Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->active(Z)Z

    .line 96
    .line 97
    .line 98
    :cond_2
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    return-void
.end method
