.class Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "HiByAudioOutPutCallBack"
.end annotation


# instance fields
.field private mActive:Z

.field private mOrfs_va:Ljava/lang/String;

.field private mSample_rate:I

.field mWeak:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mWeak:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public outPutStreamFormat(II)V
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mWeak:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iput p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mSample_rate:I

    .line 13
    .line 14
    iget-object p2, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mWeak:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;

    .line 21
    .line 22
    iget-boolean v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mActive:Z

    .line 23
    .line 24
    int-to-float p1, p1

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mOrfs_va:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {p2, v0, p1, v1}, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->access$000(Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;ZFLjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    return-void
.end method

.method public updataLightValue(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mWeak:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mWeak:Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;

    .line 19
    .line 20
    invoke-static {v0, p1}, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->access$200(Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;I)V

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method public updataMmqInfomation()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mWeak:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;

    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mActive:Z

    .line 10
    .line 11
    iget v2, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mSample_rate:I

    .line 12
    .line 13
    int-to-float v2, v2

    .line 14
    iget-object v3, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mOrfs_va:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->access$000(Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;ZFLjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public updataMmqMesActive(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mWeak:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mActive:Z

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mWeak:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;

    .line 21
    .line 22
    invoke-static {v0, p1}, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;->access$100(Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper;Z)V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    return-void
.end method

.method public updataOrfsStringValue(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageRoonHelper$HiByAudioOutPutCallBack;->mOrfs_va:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
