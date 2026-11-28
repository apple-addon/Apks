.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$DefaultPlayer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "DefaultPlayer"
.end annotation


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
.method public play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    move-result p1

    return p1
.end method

.method public play(Lcom/auraudio/music/smartplayer/meta/AudioItem;I)Z
    .locals 1

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;I)Z

    move-result p1

    return p1
.end method

.method public play(Ljava/lang/String;IIILcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;)Z
    .locals 6

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move-object v5, p5

    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Ljava/lang/String;IIILcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;)Z

    move-result p1

    return p1
.end method

.method public stop()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
