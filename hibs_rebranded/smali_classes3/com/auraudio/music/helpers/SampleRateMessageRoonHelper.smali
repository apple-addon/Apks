.class public Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;
    }
.end annotation


# instance fields
.field private mHiByAudioOutPutCallBack:Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;

.field private mList_Listener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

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
    iput-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mList_Listener:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;ZFLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->notifySampleRateUpdateImpl(ZFLjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->notifyIsMmqMusicImpl(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->notifyMmqUIUpdateForMetaImpl(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private notifyIsMmqMusicImpl(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mList_Listener:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mList_Listener:Ljava/util/List;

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

.method private notifyMmqUIUpdateForMetaImpl(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mList_Listener:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mList_Listener:Ljava/util/List;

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

.method private notifySampleRateUpdateImpl(ZFLjava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mList_Listener:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mList_Listener:Ljava/util/List;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mHiByAudioOutPutCallBack:Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mHiByAudioOutPutCallBack:Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/hiby/music/roon/RoonServer;->unregisterRoonHiByAudioCallback(Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onActivityPause()V
    .locals 0

    return-void
.end method

.method public onActivityResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mHiByAudioOutPutCallBack:Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;

    .line 6
    .line 7
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1}, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mHiByAudioOutPutCallBack:Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;

    .line 16
    .line 17
    :cond_0
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mHiByAudioOutPutCallBack:Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/hiby/music/roon/RoonServer;->registerRoonHiByAudioCallback(Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MmqStateTools;->getMmqInfomationFromJNI()V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public removeOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mList_Listener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mList_Listener:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public setOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mList_Listener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->mList_Listener:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public startUpdateMmqInfo()V
    .locals 0

    return-void
.end method

.method public updateMmqInfoOnceTime()V
    .locals 0

    return-void
.end method
