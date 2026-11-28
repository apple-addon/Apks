.class Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->addTrackToSongSheet(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

.field final synthetic val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$7;->this$0:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$7;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$7;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;->onFail(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$7;->onSuccess(Ljava/lang/String;)V

    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$7;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    if-eqz v0, :cond_0

    .line 3
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    const-string p1, "resultmsg"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$7;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;->onSuccess(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$7;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;->onFail(Ljava/lang/Throwable;)V

    .line 7
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    return-void
.end method
