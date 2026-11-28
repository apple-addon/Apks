.class Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayerEventListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener$2;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener$2;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public onError(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener$6;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener$6;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 34
    .line 35
    .line 36
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onError(I)V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener$1;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener$1;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener$3;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener$3;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener$5;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener$5;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener$4;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener$4;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method
