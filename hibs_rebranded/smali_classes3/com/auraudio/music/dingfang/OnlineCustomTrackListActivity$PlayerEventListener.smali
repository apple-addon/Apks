.class Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayerEventListener"
.end annotation


# instance fields
.field private context:Landroid/content/Context;

.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;->context:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAudioStarted(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;->context:Landroid/content/Context;

    .line 2
    .line 3
    check-cast p1, Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$2;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$2;-><init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onError(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;->context:Landroid/content/Context;

    .line 2
    .line 3
    check-cast v0, Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$6;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$6;-><init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onError(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;->context:Landroid/content/Context;

    .line 2
    .line 3
    check-cast p1, Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$1;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$1;-><init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;->context:Landroid/content/Context;

    .line 2
    .line 3
    check-cast v0, Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$3;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$3;-><init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;->context:Landroid/content/Context;

    .line 2
    .line 3
    check-cast v0, Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$5;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$5;-><init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;->context:Landroid/content/Context;

    .line 2
    .line 3
    check-cast v0, Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$4;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$4;-><init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
