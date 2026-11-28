.class public Lcom/auraudio/music/Activity/AudioPlayTVActivity$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/AudioPlayTVActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "k"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$k;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    int-to-long v0, p1

    .line 14
    iget p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$k;->a:I

    .line 15
    .line 16
    int-to-long v2, p1

    .line 17
    mul-long v0, v0, v2

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$k;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->F3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->getMax()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    int-to-long v2, p1

    .line 30
    div-long/2addr v0, v2

    .line 31
    long-to-int p1, v0

    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$k;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 33
    .line 34
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->B3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Lt5/l;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0, p1}, Lt5/l;->onChangeSeekBarProgress(I)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public b(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$k;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->B3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Lt5/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lt5/l;->closeTimingUpdate()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public c(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;IZ)V
    .locals 0

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p3, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$k;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 13
    .line 14
    invoke-virtual {p3, p1, p2}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->N(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V

    .line 15
    .line 16
    .line 17
    iput p2, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$k;->a:I

    .line 18
    .line 19
    return-void
.end method
