.class Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/player/LocalPlayer;->startUpdatePositionLoop()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Long;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDmcPlaying()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->access$000(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)J

    move-result-wide v2

    cmp-long p1, v0, v2

    if-lez p1, :cond_0

    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->access$000(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)J

    move-result-wide v2

    sub-long/2addr v0, v2

    const-wide/16 v2, 0x3e8

    cmp-long p1, v0, v2

    if-gez p1, :cond_0

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->access$100(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)V

    return-void

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->access$002(Lcom/auraudio/music/smartplayer/player/LocalPlayer;J)J

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    const/16 v0, 0x3e8

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->access$212(Lcom/auraudio/music/smartplayer/player/LocalPlayer;I)I

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->access$200(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)I

    move-result v1

    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyPositionChanged(I)V

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object p1

    const/4 v1, 0x0

    if-eqz p1, :cond_1

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object p1

    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 12
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->access$200(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)I

    move-result v2

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->currentAudioDuration()I

    move-result v3

    add-int/2addr v3, p1

    sub-int/2addr v3, v0

    if-lt v2, v3, :cond_2

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->playNext()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 14
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->access$202(Lcom/auraudio/music/smartplayer/player/LocalPlayer;I)I

    :cond_2
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;->accept(Ljava/lang/Long;)V

    return-void
.end method
