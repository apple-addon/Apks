.class Lcom/auraudio/music/smartplayer/user/HibyUser$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/HibyUser;->updateMmqStatus(Lcom/auraudio/music/smartplayer/user/Callback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/smartplayer/user/BindQualityAuthDevice;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field final synthetic val$callBack:Lcom/auraudio/music/smartplayer/user/Callback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/HibyUser;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$1;->this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$1;->val$callBack:Lcom/auraudio/music/smartplayer/user/Callback;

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
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "resultCode"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/16 v1, -0x68

    .line 17
    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$1;->this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setMmq(I)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception v0

    .line 28
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$1;->val$callBack:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser$1;->onSuccess(Ljava/util/List;)V

    return-void
.end method

.method public onSuccess(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/user/BindQualityAuthDevice;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$1;->this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setBindQuaAuDevices(Ljava/util/List;)V

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$1;->val$callBack:Lcom/auraudio/music/smartplayer/user/Callback;

    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
