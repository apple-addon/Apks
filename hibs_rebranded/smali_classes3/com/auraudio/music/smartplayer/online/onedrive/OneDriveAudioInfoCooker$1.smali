.class Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCompletedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;->cookAudioAfterLogin(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

.field final synthetic val$info:Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

.field final synthetic val$prepareCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$1;->this$0:Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$1;->val$prepareCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onPrepareCompleted()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$1;->this$0:Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker$1;->val$prepareCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;->access$000(Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onPrepareFailed(I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "Cook audio info error, OneDrive login failed."

    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;->access$100()Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;->access$100()Lorg/apache/log4j/Logger;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method
