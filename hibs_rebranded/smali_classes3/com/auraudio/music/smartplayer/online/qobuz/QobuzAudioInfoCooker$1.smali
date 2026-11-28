.class Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;->cookAlbumAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

.field final synthetic val$info:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, -0x1

    .line 9
    invoke-interface {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v2, ":"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 4

    .line 2
    invoke-virtual {p1}, Lc6/b;->b()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, -0x1

    if-eqz v0, :cond_0

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    invoke-interface {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    return-void

    .line 4
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 5
    const-string v3, "url"

    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->onError(Ljava/lang/Throwable;)V

    const-string v0, ""

    .line 7
    :goto_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    if-eqz v0, :cond_1

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    invoke-interface {v0, v2, p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    return-void

    .line 9
    :cond_1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzCookedAudioInfo;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    .line 10
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, v1, v2, p1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    if-eqz p1, :cond_2

    const/4 v1, 0x0

    .line 12
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    invoke-interface {p1, v1, v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    :cond_2
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;->onSuccess(Lc6/b;)V

    return-void
.end method
