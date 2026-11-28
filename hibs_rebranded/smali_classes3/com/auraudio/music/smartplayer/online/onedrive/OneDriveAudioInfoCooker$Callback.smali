.class Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Callback"
.end annotation


# instance fields
.field mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

.field mInfo:Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

.field mResultString:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->this$0:Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 9
    .line 10
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->mResultString:Ljava/lang/String;

    .line 11
    .line 12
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
    goto :goto_0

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 18
    .line 19
    iget p2, p2, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 20
    .line 21
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->setDuration(I)V

    .line 22
    .line 23
    .line 24
    new-instance p2, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveCookedAudioInfo;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->this$0:Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->mResultString:Ljava/lang/String;

    .line 31
    .line 32
    invoke-direct {p2, v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 40
    .line 41
    invoke-interface {v0, p1, v1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void

    .line 45
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 46
    .line 47
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    const/4 v1, -0x1

    .line 51
    invoke-interface {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public onErr(Ljava/lang/String;I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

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
