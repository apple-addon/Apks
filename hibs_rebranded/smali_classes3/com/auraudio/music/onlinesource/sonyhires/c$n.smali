.class public Lcom/auraudio/music/onlinesource/sonyhires/c$n;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "n"
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/c;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->a:Z

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Lcom/auraudio/music/onlinesource/sonyhires/c$b;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c$n;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;)V

    return-void
.end method


# virtual methods
.method public Dragchange()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->n(Lcom/auraudio/music/onlinesource/sonyhires/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 10
    .line 11
    const-string v1, "pause"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->p(Lcom/auraudio/music/onlinesource/sonyhires/c;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->q(Lcom/auraudio/music/onlinesource/sonyhires/c;J)J

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public onAudioComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->n(Lcom/auraudio/music/onlinesource/sonyhires/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 10
    .line 11
    const-string v1, "naturalEnding"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->p(Lcom/auraudio/music/onlinesource/sonyhires/c;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->o(Lcom/auraudio/music/onlinesource/sonyhires/c;Z)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onAudioStarted(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->n(Lcom/auraudio/music/onlinesource/sonyhires/c;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->a:Z

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 14
    .line 15
    const-string v0, "skip"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->p(Lcom/auraudio/music/onlinesource/sonyhires/c;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->o(Lcom/auraudio/music/onlinesource/sonyhires/c;Z)Z

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 39
    .line 40
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 41
    .line 42
    .line 43
    move-result-wide v2

    .line 44
    invoke-static {v0, v2, v3}, Lcom/auraudio/music/onlinesource/sonyhires/c;->q(Lcom/auraudio/music/onlinesource/sonyhires/c;J)J

    .line 45
    .line 46
    .line 47
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 50
    .line 51
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->r(Lcom/auraudio/music/onlinesource/sonyhires/c;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->a:Z

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->o(Lcom/auraudio/music/onlinesource/sonyhires/c;Z)Z

    .line 63
    .line 64
    .line 65
    :goto_0
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->n(Lcom/auraudio/music/onlinesource/sonyhires/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 10
    .line 11
    const-string v1, "pause"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->p(Lcom/auraudio/music/onlinesource/sonyhires/c;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->n(Lcom/auraudio/music/onlinesource/sonyhires/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->q(Lcom/auraudio/music/onlinesource/sonyhires/c;J)J

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onStop()V
    .locals 0

    return-void
.end method

.method public playMusicwillChange()V
    .locals 0

    return-void
.end method

.method public playStateChange(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;->a:Z

    .line 2
    .line 3
    return-void
.end method
