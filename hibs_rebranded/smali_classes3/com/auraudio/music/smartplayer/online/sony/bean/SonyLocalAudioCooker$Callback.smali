.class Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Callback"
.end annotation


# instance fields
.field mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

.field mInfo:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->this$0:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onComplete(Ljava/lang/String;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_2

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/hiby/music/sdk/MediaInfo;

    .line 16
    .line 17
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->this$0:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;

    .line 26
    .line 27
    invoke-direct {v0, v1, p2, v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;->extra()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-eqz p2, :cond_1

    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 41
    .line 42
    const/16 p2, -0xd

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 45
    .line 46
    invoke-interface {p1, p2, v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 53
    .line 54
    invoke-interface {p2, p1, v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void

    .line 58
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 59
    .line 60
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    const/4 v1, -0x1

    .line 64
    invoke-interface {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public onErr(Ljava/lang/String;I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, -0x1

    .line 7
    invoke-interface {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
