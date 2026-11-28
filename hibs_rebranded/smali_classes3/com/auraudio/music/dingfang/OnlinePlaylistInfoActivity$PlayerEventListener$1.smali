.class Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;->onAudioStarted(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener$1;->this$1:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener$1;->this$1:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->access$900(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener$1;->this$1:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;

    .line 23
    .line 24
    iget-object v0, v0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->access$1100(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener$1;->this$1:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;

    .line 30
    .line 31
    iget-object v0, v0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->access$1200(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method
