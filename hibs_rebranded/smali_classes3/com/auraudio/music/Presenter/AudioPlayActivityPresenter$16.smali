.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$16;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/broadcast/LineCtrl$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->initButtonSeekListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public backwardAction(I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentAudioDuration()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 20
    .line 21
    sub-int/2addr p1, v1

    .line 22
    int-to-long v1, p1

    .line 23
    invoke-static {v1, v2}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    mul-int/lit16 p1, p1, 0x3e8

    .line 30
    .line 31
    div-int/2addr p1, v0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 37
    .line 38
    invoke-interface {v0, p1}, Lt5/l$a;->P(I)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 42
    .line 43
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 44
    .line 45
    invoke-interface {p1, v1}, Lt5/l$a;->R(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public forwardAction(I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentAudioDuration()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 20
    .line 21
    sub-int/2addr p1, v1

    .line 22
    int-to-long v1, p1

    .line 23
    invoke-static {v1, v2}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    mul-int/lit16 p1, p1, 0x3e8

    .line 30
    .line 31
    div-int/2addr p1, v0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 37
    .line 38
    invoke-interface {v0, p1}, Lt5/l$a;->P(I)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 42
    .line 43
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 44
    .line 45
    invoke-interface {p1, v1}, Lt5/l$a;->R(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public getTag()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$2100(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
