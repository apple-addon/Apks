.class Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->onResult(ILjava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;

.field final synthetic val$musicInfo:Lcom/auraudio/music/online/df/MusicInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;Lcom/auraudio/music/online/df/MusicInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;->this$1:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;->val$musicInfo:Lcom/auraudio/music/online/df/MusicInfo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;->this$1:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$info:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 8
    .line 9
    invoke-static {v1, p1, v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Ljava/lang/Throwable;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSuccess(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1$1;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1$1;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getHiFiPlayUrl(Ljava/lang/String;ZLcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
