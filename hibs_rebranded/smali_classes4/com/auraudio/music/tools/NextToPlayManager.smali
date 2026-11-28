.class public Lcom/auraudio/music/tools/NextToPlayManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/NextToPlayManager$InstanceHolder;
    }
.end annotation


# instance fields
.field private addFromNextToPlayAudioInfos:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private final onPlaylistChangedListener:Lcom/auraudio/music/smartplayer/player/JiShiHouBo$OnPlaylistChangedListener;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/tools/NextToPlayManager;->addFromNextToPlayAudioInfos:Ljava/util/List;

    .line 4
    new-instance v0, Lcom/auraudio/music/tools/R0;

    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/R0;-><init>(Lcom/auraudio/music/tools/NextToPlayManager;)V

    iput-object v0, p0, Lcom/auraudio/music/tools/NextToPlayManager;->onPlaylistChangedListener:Lcom/auraudio/music/smartplayer/player/JiShiHouBo$OnPlaylistChangedListener;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/tools/NextToPlayManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/NextToPlayManager;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/NextToPlayManager;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/NextToPlayManager;->lambda$new$0(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/tools/NextToPlayManager;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;I)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/NextToPlayManager;->lambda$init$1(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;I)I

    move-result p0

    return p0
.end method

.method public static getInstance()Lcom/auraudio/music/tools/NextToPlayManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/NextToPlayManager$InstanceHolder;->access$100()Lcom/auraudio/music/tools/NextToPlayManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private synthetic lambda$init$1(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/NextToPlayManager;->addFromNextToPlayAudioInfos:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    add-int/lit8 p2, p2, 0x1

    .line 10
    .line 11
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/tools/NextToPlayManager;->addFromNextToPlayAudioInfos:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_0

    .line 48
    .line 49
    return p2

    .line 50
    :cond_1
    const/4 p1, -0x1

    .line 51
    return p1
.end method

.method private synthetic lambda$new$0(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/NextToPlayManager;->clear()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public add(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/NextToPlayManager;->addFromNextToPlayAudioInfos:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/NextToPlayManager;->addFromNextToPlayAudioInfos:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getNextAudioInfos()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/NextToPlayManager;->addFromNextToPlayAudioInfos:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public init()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/NextToPlayManager;->onPlaylistChangedListener:Lcom/auraudio/music/smartplayer/player/JiShiHouBo$OnPlaylistChangedListener;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->setOnPlaylistChangedListener(Lcom/auraudio/music/smartplayer/player/JiShiHouBo$OnPlaylistChangedListener;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/auraudio/music/tools/Q0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/Q0;-><init>(Lcom/auraudio/music/tools/NextToPlayManager;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->setRandomModeNextPosGetter(Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$IRandomModeNextPosGetter;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
