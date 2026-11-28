.class public LM6/K$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public final synthetic c:LM6/K;


# direct methods
.method public constructor <init>(LM6/K;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/K$a;->c:LM6/K;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, LM6/K$a;->b:I

    .line 8
    .line 9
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
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    int-to-long v0, v0

    .line 14
    iget v2, p0, LM6/K$a;->a:I

    .line 15
    .line 16
    int-to-long v2, v2

    .line 17
    mul-long v0, v0, v2

    .line 18
    .line 19
    iget-object v2, p0, LM6/K$a;->c:LM6/K;

    .line 20
    .line 21
    invoke-static {v2}, LM6/K;->H1(LM6/K;)Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->getMax()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    int-to-long v2, v2

    .line 30
    div-long/2addr v0, v2

    .line 31
    long-to-int v1, v0

    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->getProgress()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    :cond_0
    iget-object p1, p0, LM6/K$a;->c:LM6/K;

    .line 47
    .line 48
    invoke-static {p1}, LM6/K;->G1(LM6/K;)Lt5/l;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-interface {p1, v1}, Lt5/l;->onChangeSeekBarProgress(I)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, LM6/K$a;->c:LM6/K;

    .line 56
    .line 57
    invoke-static {p1}, LM6/K;->G1(LM6/K;)Lt5/l;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-interface {p1}, Lt5/l;->startTimingUpdate()V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public b(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/K$a;->c:LM6/K;

    .line 2
    .line 3
    invoke-static {p1}, LM6/K;->G1(LM6/K;)Lt5/l;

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    if-nez p3, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object p3, p0, LM6/K$a;->c:LM6/K;

    .line 23
    .line 24
    invoke-virtual {p3, p1, p2}, LM6/K;->N(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V

    .line 25
    .line 26
    .line 27
    iput p2, p0, LM6/K$a;->a:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget p1, p0, LM6/K$a;->b:I

    .line 31
    .line 32
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    iput p1, p0, LM6/K$a;->b:I

    .line 37
    .line 38
    iget-object p2, p0, LM6/K$a;->c:LM6/K;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeRoonTime(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p2, p1}, LM6/K;->R(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    return-void
.end method
