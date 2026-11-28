.class Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayerEventListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioStarted(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener$2;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener$2;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener$1;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener$1;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener$3;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener$3;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener$5;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener$5;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener$4;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener$4;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
