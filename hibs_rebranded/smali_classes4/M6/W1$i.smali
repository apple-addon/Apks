.class public LM6/W1$i;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/W1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public final synthetic b:LM6/W1;


# direct methods
.method public constructor <init>(LM6/W1;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/W1$i;->b:LM6/W1;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LM6/W1$i;->a:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAudioStarted(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, LM6/W1$i;->b:LM6/W1;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, LM6/W1$i$b;

    .line 8
    .line 9
    invoke-direct {v0, p0}, LM6/W1$i$b;-><init>(LM6/W1$i;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onError(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/W1$i;->b:LM6/W1;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LM6/W1$i$f;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LM6/W1$i$f;-><init>(LM6/W1$i;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onError(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1

    .line 1
    iget-object p1, p0, LM6/W1$i;->b:LM6/W1;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, LM6/W1$i$a;

    .line 8
    .line 9
    invoke-direct {v0, p0}, LM6/W1$i$a;-><init>(LM6/W1$i;)V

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
    iget-object v0, p0, LM6/W1$i;->b:LM6/W1;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LM6/W1$i$c;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LM6/W1$i$c;-><init>(LM6/W1$i;)V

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
    iget-object v0, p0, LM6/W1$i;->b:LM6/W1;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LM6/W1$i$e;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LM6/W1$i$e;-><init>(LM6/W1$i;)V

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
    iget-object v0, p0, LM6/W1$i;->b:LM6/W1;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LM6/W1$i$d;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LM6/W1$i$d;-><init>(LM6/W1$i;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
