.class public LP6/l2$d;
.super LH4/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP6/l2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:LP6/l2;


# direct methods
.method public constructor <init>(LP6/l2;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/l2$d;->a:LP6/l2;

    .line 2
    .line 3
    invoke-direct {p0}, LH4/v;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/l2$d;->a:LP6/l2;

    .line 2
    .line 3
    invoke-static {p1}, LP6/l2;->b(LP6/l2;)Lcom/auraudio/music/ui/adapters3/s;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters3/s;->d()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LP6/l2$d;->a:LP6/l2;

    .line 11
    .line 12
    invoke-static {p1}, LP6/l2;->c(LP6/l2;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onError(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/l2$d;->a:LP6/l2;

    .line 2
    .line 3
    invoke-static {p1}, LP6/l2;->b(LP6/l2;)Lcom/auraudio/music/ui/adapters3/s;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters3/s;->d()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LP6/l2$d;->a:LP6/l2;

    .line 11
    .line 12
    invoke-static {p1}, LP6/l2;->c(LP6/l2;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onPause(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/l2$d;->a:LP6/l2;

    .line 2
    .line 3
    invoke-static {p1}, LP6/l2;->c(LP6/l2;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/l2$d;->a:LP6/l2;

    .line 2
    .line 3
    invoke-static {p1}, LP6/l2;->c(LP6/l2;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/l2$d;->a:LP6/l2;

    .line 2
    .line 3
    invoke-static {p1}, LP6/l2;->c(LP6/l2;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
