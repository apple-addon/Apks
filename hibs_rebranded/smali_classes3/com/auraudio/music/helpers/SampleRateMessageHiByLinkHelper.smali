.class public Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;
    }
.end annotation


# instance fields
.field private final GET_HIBYLINK_META_INFO:I

.field private final STATE_IS_MMQ:I

.field private final STATE_MMQ:I

.field private final STATE_MMQ_STUDIO:I

.field private final STATE_OTHER:I

.field private final TIME_DELAY:I

.field private final UPDATE_SAMPLERATE:I

.field private mAudioPlayActivityIsShow:Z

.field private mFinalismmq:Z

.field mHandler:Landroid/os/Handler;

.field private mList_Listener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;",
            ">;"
        }
    .end annotation
.end field

.field private mPlayerEventListener:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mAudioPlayActivityIsShow:Z

    .line 6
    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mList_Listener:Ljava/util/List;

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->STATE_MMQ:I

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->STATE_MMQ_STUDIO:I

    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->STATE_OTHER:I

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->STATE_IS_MMQ:I

    .line 24
    .line 25
    const/4 v0, 0x5

    .line 26
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->GET_HIBYLINK_META_INFO:I

    .line 27
    .line 28
    const/4 v0, 0x6

    .line 29
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->UPDATE_SAMPLERATE:I

    .line 30
    .line 31
    const/16 v0, 0x3e8

    .line 32
    .line 33
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->TIME_DELAY:I

    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$1;

    .line 36
    .line 37
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$1;-><init>(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 41
    .line 42
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->startCyclicUpdateHLMetaInfo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->stopCyclicUpdateHLMetaInfo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->notifyMmqUIUpdateForMetaImpl(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->notifyIsMmqMusicImpl(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;ZFLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->notifySampleRateUpdateImpl(ZFLjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private addPlayEventListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mPlayerEventListener:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;-><init>(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mPlayerEventListener:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mPlayerEventListener:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private checkCurrentAudioisMmq()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->getAudioDetail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    move-result-object v0

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->checkCurrentAudioisMmq(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)Z

    move-result v0

    return v0
.end method

.method private checkCurrentAudioisMmq(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)Z
    .locals 2

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    .line 3
    :cond_0
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    const v1, 0xfac0

    if-eq p1, v1, :cond_1

    const v1, 0xfac1

    if-ne p1, v1, :cond_2

    :cond_1
    const/4 v0, 0x1

    :cond_2
    return v0
.end method

.method private getAudioDetail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    return-object v1

    .line 22
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    instance-of v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 37
    .line 38
    if-nez v2, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    return-object v0

    .line 48
    :cond_3
    :goto_0
    return-object v1
.end method

.method private initPlayEventListener()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->addPlayEventListener()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private notifyIsMmqMusic(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 11
    .line 12
    const/4 v0, 0x3

    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method private notifyIsMmqMusicImpl(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mList_Listener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 18
    .line 19
    :try_start_0
    invoke-interface {v1, p1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;->isMmqMusic(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v1

    .line 24
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method private notifyMmqUIUpdateForMeta(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method private notifyMmqUIUpdateForMetaImpl(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mList_Listener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;->onMmqUIUpdateForMeta(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyMmqUIUpdateForPath()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mList_Listener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;->onMmqUIUpdateForPathWhenCurrentMusicNotPlaying()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifySampleRateUpdate(ZFLjava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/os/Handler;->obtainMessage()Landroid/os/Message;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x6

    .line 8
    iput v1, v0, Landroid/os/Message;->what:I

    .line 9
    .line 10
    new-instance v1, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, "custom"

    .line 16
    .line 17
    invoke-virtual {v1, v2, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string p3, "sampleRate"

    .line 21
    .line 22
    invoke-virtual {v1, p3, p2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 23
    .line 24
    .line 25
    const-string p2, "mFinalismmq"

    .line 26
    .line 27
    invoke-virtual {v1, p2, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private notifySampleRateUpdateImpl(ZFLjava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mList_Listener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 18
    .line 19
    invoke-interface {v1, p1, p2, p3}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;->onSampleRateUpdate(ZFLjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private removePlayEventListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mPlayerEventListener:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mPlayerEventListener:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mPlayerEventListener:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;

    .line 17
    .line 18
    return-void
.end method

.method private startCyclicUpdateHLMetaInfo()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 16
    .line 17
    const-wide/16 v2, 0x3e8

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private stopCyclicUpdateHLMetaInfo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method


# virtual methods
.method public closeHelper()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->removePlayEventListener()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mList_Listener:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onActivityPause()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mAudioPlayActivityIsShow:Z

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->removePlayEventListener()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onActivityResume()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mAudioPlayActivityIsShow:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->startUpdateMmqInfo()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->initPlayEventListener()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public removeOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mList_Listener:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mList_Listener:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public startUpdateMmqInfo()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->getAudioDetail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->checkCurrentAudioisMmq(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iput-boolean v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mFinalismmq:Z

    .line 13
    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 17
    .line 18
    const v2, 0xfac0

    .line 19
    .line 20
    .line 21
    if-ne v1, v2, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-direct {p0, v1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->notifyMmqUIUpdateForMeta(I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v1, 0x2

    .line 29
    invoke-direct {p0, v1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->notifyMmqUIUpdateForMeta(I)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 v1, 0x0

    .line 34
    invoke-direct {p0, v1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->notifyIsMmqMusic(Z)V

    .line 35
    .line 36
    .line 37
    :goto_0
    iget-boolean v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mFinalismmq:Z

    .line 38
    .line 39
    iget-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 40
    .line 41
    long-to-float v0, v2

    .line 42
    const-string v2, ""

    .line 43
    .line 44
    invoke-direct {p0, v1, v0, v2}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->notifySampleRateUpdate(ZFLjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->startCyclicUpdateHLMetaInfo()V

    .line 58
    .line 59
    .line 60
    :cond_3
    return-void
.end method

.method public updateMmqInfoOnceTime()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->getAudioDetail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->checkCurrentAudioisMmq(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iput-boolean v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mFinalismmq:Z

    .line 13
    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 17
    .line 18
    const v2, 0xfac0

    .line 19
    .line 20
    .line 21
    if-ne v1, v2, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-direct {p0, v1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->notifyMmqUIUpdateForMeta(I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v1, 0x2

    .line 29
    invoke-direct {p0, v1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->notifyMmqUIUpdateForMeta(I)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 v1, 0x0

    .line 34
    invoke-direct {p0, v1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->notifyIsMmqMusic(Z)V

    .line 35
    .line 36
    .line 37
    :goto_0
    iget-boolean v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mFinalismmq:Z

    .line 38
    .line 39
    iget-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 40
    .line 41
    long-to-float v0, v2

    .line 42
    const-string v2, ""

    .line 43
    .line 44
    invoke-direct {p0, v1, v0, v2}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->notifySampleRateUpdate(ZFLjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method
