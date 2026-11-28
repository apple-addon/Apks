.class Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker;->cookAlbumAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

.field final synthetic val$info:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

.field final synthetic val$key:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$key:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 3
    .line 4
    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v2, "resultCode"

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/16 v2, -0x77

    .line 14
    .line 15
    if-eq v1, v2, :cond_3

    .line 16
    .line 17
    const/16 v2, -0x8b

    .line 18
    .line 19
    if-ne v1, v2, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const/4 v2, -0x1

    .line 23
    if-eq v1, v2, :cond_2

    .line 24
    .line 25
    const/16 v2, -0xf

    .line 26
    .line 27
    if-ne v1, v2, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 33
    .line 34
    const/4 v3, -0x7

    .line 35
    invoke-interface {v1, v3, v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 40
    .line 41
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 42
    .line 43
    const/16 v3, -0xa

    .line 44
    .line 45
    invoke-interface {v1, v3, v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 50
    .line 51
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 52
    .line 53
    const/4 v3, -0x8

    .line 54
    invoke-interface {v1, v3, v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :catch_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 59
    .line 60
    const/4 v2, -0x3

    .line 61
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 62
    .line 63
    invoke-interface {v1, v2, v3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 64
    .line 65
    .line 66
    :goto_2
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    new-instance v1, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v2, ":"

    .line 87
    .line 88
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public onLoad()V
    .locals 0

    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 p3, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 11
    .line 12
    const/4 p2, -0x7

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 14
    .line 15
    invoke-interface {p1, p2, v0, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 20
    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    :try_start_0
    new-instance p2, Lorg/json/JSONObject;

    .line 24
    .line 25
    invoke-direct {p2, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string p1, "trackInfo"

    .line 29
    .line 30
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 37
    .line 38
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;

    .line 39
    .line 40
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker;

    .line 41
    .line 42
    invoke-direct {v1, v2, v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-interface {p2, v2, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$key:Ljava/lang/String;

    .line 58
    .line 59
    const/16 v1, 0x258

    .line 60
    .line 61
    invoke-virtual {p2, v0, p1, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;I)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catch_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 66
    .line 67
    const/4 p2, -0x1

    .line 68
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 69
    .line 70
    invoke-interface {p1, p2, v0, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    :goto_0
    return-void
.end method
