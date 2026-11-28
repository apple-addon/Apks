.class Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;->onSuccess(Ljava/lang/String;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$2:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1$1;->this$2:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1$1;->this$2:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;->this$1:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;

    .line 6
    .line 7
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$info:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 10
    .line 11
    invoke-static {v1, p1, v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Ljava/lang/Throwable;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1$1;->this$2:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;->this$1:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1$1;->this$2:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;->this$1:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;

    .line 18
    .line 19
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$info:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 22
    .line 23
    new-instance v8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1$1;->this$2:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;

    .line 26
    .line 27
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;->val$musicInfo:Lcom/auraudio/music/online/df/MusicInfo;

    .line 28
    .line 29
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;->this$1:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;

    .line 30
    .line 31
    iget-object v5, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$info:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 32
    .line 33
    iget-object v6, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$extra:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v7, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;

    .line 36
    .line 37
    move-object v2, v8

    .line 38
    move-object v4, p1

    .line 39
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;-><init>(Lcom/auraudio/music/online/df/MusicInfo;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    invoke-interface {v1, p1, v0, v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method
