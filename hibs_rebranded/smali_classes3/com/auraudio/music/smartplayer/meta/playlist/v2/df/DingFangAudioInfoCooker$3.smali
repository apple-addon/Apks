.class Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->cookSearchAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

.field final synthetic val$extra:Ljava/lang/String;

.field final synthetic val$info:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$info:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$extra:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, -0x1

    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$info:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 10
    .line 11
    invoke-interface {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    instance-of p1, p2, Lorg/json/JSONObject;

    .line 16
    .line 17
    if-nez p1, :cond_3

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->val$info:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 24
    .line 25
    invoke-interface {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 26
    .line 27
    .line 28
    :cond_2
    return-void

    .line 29
    :cond_3
    new-instance p1, Lcom/auraudio/music/online/df/MusicInfo;

    .line 30
    .line 31
    check-cast p2, Lorg/json/JSONObject;

    .line 32
    .line 33
    invoke-direct {p1, p2}, Lcom/auraudio/music/online/df/MusicInfo;-><init>(Lorg/json/JSONObject;)V

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;

    .line 37
    .line 38
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;

    .line 39
    .line 40
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3$1;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;Lcom/auraudio/music/online/df/MusicInfo;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p2, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->access$100(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Lcom/auraudio/music/online/df/MusicInfo;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method
