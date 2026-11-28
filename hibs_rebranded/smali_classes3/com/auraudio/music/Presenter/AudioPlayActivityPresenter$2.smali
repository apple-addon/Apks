.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->initMetaListener()V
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onlineAudioMetaPrepare(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 6

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 15
    .line 16
    iget-wide v1, p1, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 17
    .line 18
    const-wide/16 v3, 0x3e8

    .line 19
    .line 20
    div-long/2addr v1, v3

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->native_getRoonSampleBit()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const-wide/16 v1, 0x0

    .line 31
    .line 32
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 33
    .line 34
    iget-object v3, v3, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    if-ne v0, v4, :cond_2

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    const/4 v4, 0x0

    .line 41
    :goto_1
    invoke-interface {v3, v4}, Lt5/l$a;->M(Z)V

    .line 42
    .line 43
    .line 44
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 45
    .line 46
    iget-object v3, v3, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 47
    .line 48
    iget-wide v4, p1, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 49
    .line 50
    long-to-int p1, v4

    .line 51
    invoke-interface {v3, p1, v0, v1, v2}, Lt5/l$a;->L1(IIJ)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
