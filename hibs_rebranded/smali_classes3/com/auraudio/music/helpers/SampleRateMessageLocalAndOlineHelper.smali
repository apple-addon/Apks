.class public Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$MyMmqEventListener;
    }
.end annotation


# static fields
.field public static final MMQ_CUSTOM:Ljava/lang/String; = "custom"

.field public static final MMQ_ISMMQ:Ljava/lang/String; = "mFinalismmq"

.field public static final MMQ_LIGHT:Ljava/lang/String; = "light"

.field public static final MMQ_ORFS:Ljava/lang/String; = "orfs"


# instance fields
.field private final STATE_IS_MMQ:I

.field private final STATE_MMQ:I

.field private final STATE_MMQ_PATH:I

.field private final STATE_MMQ_STUDIO:I

.field private final STATE_OFS:I

.field private final STATE_OTHER:I

.field private final UPDATE_SAMPLERATE:I

.field private mFinalismmq:Z

.field private mHandler:Landroid/os/Handler;

.field private mList_Listener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;",
            ">;"
        }
    .end annotation
.end field

.field mMmqEventListener:Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

.field private mPlayMusicChangeLisener:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->STATE_MMQ:I

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->STATE_MMQ_STUDIO:I

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->STATE_OTHER:I

    .line 19
    .line 20
    const/4 v0, 0x4

    .line 21
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->STATE_IS_MMQ:I

    .line 22
    .line 23
    const/4 v0, 0x6

    .line 24
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->UPDATE_SAMPLERATE:I

    .line 25
    .line 26
    const/4 v0, 0x7

    .line 27
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->STATE_MMQ_PATH:I

    .line 28
    .line 29
    const/16 v0, 0x8

    .line 30
    .line 31
    iput v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->STATE_OFS:I

    .line 32
    .line 33
    new-instance v0, Landroid/os/Handler;

    .line 34
    .line 35
    new-instance v1, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$3;

    .line 36
    .line 37
    invoke-direct {v1, p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$3;-><init>(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V

    .line 38
    .line 39
    .line 40
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mHandler:Landroid/os/Handler;

    .line 44
    .line 45
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->checkIsCurrentMmqFormat()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->notifyIsMmqMusic(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;ZFLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->notifySampleRateUpdateImpl(ZFLjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->notifyMmqUIUpdateForPathWhenCurrentMusicNotPlayImpl()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->notifyMmqUIUpdateForMeta(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mFinalismmq:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mFinalismmq:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)F
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->getCommonFormatSampleRate()F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;ZFLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->notifySampleRateUpdate(ZFLjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->notifyMmqUIUpdateForPathWhenCurrentMusicNotPlaying()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->checkCurrentMusicIsOnline()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->getAudioSampleRateFromOline()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->notifyMmqUIUpdateForMetaImpl(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->notifyIsMmqMusicImpl(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkCurrentMusicIsOnline()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method private checkIsCurrentMmqFormat()Z
    .locals 3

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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_3

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 24
    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/4 v1, 0x1

    .line 32
    if-ne v0, v1, :cond_1

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    :cond_1
    return v2

    .line 36
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Lcom/auraudio/music/tools/MmqStateTools;->getCurrentPlayMusicpath()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MmqStateTools;->isMmqForNativeMeta(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    return v0

    .line 53
    :cond_3
    :goto_0
    return v2
.end method

.method private getAudioSampleRateFromOline()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->updateOnlineAudioInfo()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$2;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$2;-><init>(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V

    .line 15
    .line 16
    .line 17
    const-string v2, "OlineSampleRateHelper"

    .line 18
    .line 19
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->setOnlineAudioMetaListener(Ljava/lang/String;Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private getCommonFormatSampleRate()F
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleRate()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    long-to-float v0, v0

    .line 18
    return v0
.end method

.method private initPlayEventListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mPlayMusicChangeLisener:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$4;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$4;-><init>(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mPlayMusicChangeLisener:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mPlayMusicChangeLisener:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setPlayMusicChangeLisener(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method private notifyIsMmqMusic(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mHandler:Landroid/os/Handler;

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
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mHandler:Landroid/os/Handler;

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
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 29
    .line 30
    invoke-interface {v1, p1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;->isMmqMusic(Z)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    :goto_1
    return-void
.end method

.method private notifyMmqUIUpdateForMeta(I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mHandler:Landroid/os/Handler;

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 7
    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mFinalismmq:Z

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x2

    .line 13
    if-ne p1, v1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mHandler:Landroid/os/Handler;

    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 18
    .line 19
    .line 20
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mFinalismmq:Z

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v1, 0x3

    .line 24
    if-ne p1, v1, :cond_2

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mHandler:Landroid/os/Handler;

    .line 27
    .line 28
    const/16 v1, 0x8

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 31
    .line 32
    .line 33
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mFinalismmq:Z

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 p1, 0x0

    .line 37
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mFinalismmq:Z

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mHandler:Landroid/os/Handler;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 42
    .line 43
    .line 44
    :goto_0
    return-void
.end method

.method private notifyMmqUIUpdateForMetaImpl(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 29
    .line 30
    invoke-interface {v1, p1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;->onMmqUIUpdateForMeta(I)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    :goto_1
    return-void
.end method

.method private notifyMmqUIUpdateForPathWhenCurrentMusicNotPlayImpl()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 29
    .line 30
    invoke-interface {v1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;->onMmqUIUpdateForPathWhenCurrentMusicNotPlaying()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    :goto_1
    return-void
.end method

.method private notifyMmqUIUpdateForPathWhenCurrentMusicNotPlaying()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private notifySampleRateUpdate(ZFLjava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mHandler:Landroid/os/Handler;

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
    const-string p3, "orfs"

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
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mHandler:Landroid/os/Handler;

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
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 29
    .line 30
    invoke-interface {v1, p1, p2, p3}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;->onSampleRateUpdate(ZFLjava/lang/String;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    :goto_1
    return-void
.end method


# virtual methods
.method public closeHelper()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onActivityPause()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mMmqEventListener:Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onActivityResume()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->startUpdateMmqInfo()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->initPlayEventListener()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mMmqEventListener:Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$MyMmqEventListener;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$MyMmqEventListener;-><init>(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mMmqEventListener:Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 23
    .line 24
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mMmqEventListener:Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public removeOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public setOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->mList_Listener:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public startUpdateMmqInfo()V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;-><init>(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public updateMmqInfoOnceTime()V
    .locals 0

    return-void
.end method
