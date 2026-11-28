.class Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->updateOnlineAudioInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

.field final synthetic val$currentAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;->val$currentAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$000(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1, p3, p2}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;-><init>(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;ILcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getOnDataChangedListener()Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getAudioUnitItems()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-interface {p1, p2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;->onUpdated(Ljava/util/List;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method
