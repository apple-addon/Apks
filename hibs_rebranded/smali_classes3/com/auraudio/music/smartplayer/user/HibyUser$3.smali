.class Lcom/auraudio/music/smartplayer/user/HibyUser$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/HibyUser;->updateHifiVipData(Lcom/auraudio/music/smartplayer/user/Callback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lorg/json/JSONObject;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/user/Callback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/HibyUser;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$3;->this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$3;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$3;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser$3;->onSuccess(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onSuccess(Lorg/json/JSONObject;)V
    .locals 3

    .line 2
    :try_start_0
    const-string v0, "vipInfo"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$3;->this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

    const-class v2, Lcom/auraudio/music/online/df/HiFiVipData;

    invoke-static {v0, v2}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/online/df/HiFiVipData;

    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->access$002(Lcom/auraudio/music/smartplayer/user/HibyUser;Lcom/auraudio/music/online/df/HiFiVipData;)Lcom/auraudio/music/online/df/HiFiVipData;

    .line 4
    const-string v0, "downloadInfo"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$3;->this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

    const-class v1, Lcom/auraudio/music/online/df/HiFiDownloadData;

    invoke-static {p1, v1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/online/df/HiFiDownloadData;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->access$102(Lcom/auraudio/music/smartplayer/user/HibyUser;Lcom/auraudio/music/online/df/HiFiDownloadData;)Lcom/auraudio/music/online/df/HiFiDownloadData;

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->updateHifiVip()V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$3;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    if-eqz p1, :cond_0

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$3;->this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$3;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    return-void
.end method
