.class Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayerEventListener"
.end annotation


# instance fields
.field private context:Landroid/content/Context;

.field final synthetic this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;->context:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;->lambda$onStop$1()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;->lambda$onResume$2()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;->lambda$onPause$0()V

    return-void
.end method

.method private synthetic lambda$onPause$0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$1500(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private synthetic lambda$onResume$2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$1500(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private synthetic lambda$onStop$1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$1500(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onAudioStarted(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onAudioStarted(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isDingFanAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 19
    .line 20
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ALBUMID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/lang/Long;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$1102(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;J)J

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$1500(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onPause()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/dingfang/T;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/T;-><init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onResume()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/dingfang/Q;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/Q;-><init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onStop()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/dingfang/S;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/S;-><init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
