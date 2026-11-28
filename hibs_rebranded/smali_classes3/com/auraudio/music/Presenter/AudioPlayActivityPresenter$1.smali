.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->onActivityStartImpl()V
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onLoad()V
    .locals 0

    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 5

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->cookSonyAudioInfo(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 8
    .line 9
    iget-object p2, p2, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 10
    .line 11
    const/4 p3, 0x0

    .line 12
    invoke-interface {p2, p3}, Lt5/l$a;->M(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 16
    .line 17
    iget-object p2, p2, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 18
    .line 19
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleRate:J

    .line 20
    .line 21
    long-to-int p3, v0

    .line 22
    iget v0, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleSize:I

    .line 23
    .line 24
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->size:Ljava/lang/Long;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    const-wide/16 v3, 0x8

    .line 31
    .line 32
    mul-long v1, v1, v3

    .line 33
    .line 34
    iget p1, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

    .line 35
    .line 36
    div-int/lit16 p1, p1, 0x3e8

    .line 37
    .line 38
    int-to-long v3, p1

    .line 39
    div-long/2addr v1, v3

    .line 40
    invoke-interface {p2, p3, v0, v1, v2}, Lt5/l$a;->L1(IIJ)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
