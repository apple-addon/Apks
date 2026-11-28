.class public Lcom/auraudio/music/Activity/AudioPlayActivity$k;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/AudioPlayActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AudioPlayActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$k;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPause()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$k;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->V3(Lcom/auraudio/music/Activity/AudioPlayActivity;)Lt5/l$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, v1}, Lt5/l$b;->Y1(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$k;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->V3(Lcom/auraudio/music/Activity/AudioPlayActivity;)Lt5/l$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-interface {v0, v1}, Lt5/l$b;->Y1(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$k;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->V3(Lcom/auraudio/music/Activity/AudioPlayActivity;)Lt5/l$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, v1}, Lt5/l$b;->Y1(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
