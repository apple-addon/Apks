.class Lcom/auraudio/music/tools/UsbDeviceService$11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/UsbDeviceService;->getSupportExplain(Lcom/auraudio/music/smartplayer/user/Callback;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/UsbDeviceService;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

.field final synthetic val$jsonlist:Lorg/json/JSONArray;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;Lorg/json/JSONArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$11;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService$11;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/UsbDeviceService$11;->val$jsonlist:Lorg/json/JSONArray;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$11;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 7

    .line 2
    invoke-virtual {p1}, Lc6/b;->b()I

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$11;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    new-instance v1, Ljava/lang/Throwable;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    goto/16 :goto_2

    .line 4
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p1, "result"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    .line 5
    const-string v0, "list"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/alibaba/fastjson/JSON;->parseArray(Ljava/lang/String;)Lcom/alibaba/fastjson/JSONArray;

    move-result-object p1

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$11;->val$jsonlist:Lorg/json/JSONArray;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/alibaba/fastjson/JSON;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :catch_0
    move-exception p1

    goto :goto_1

    .line 7
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$11;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->clear()V

    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-virtual {p1}, Lcom/alibaba/fastjson/JSONArray;->size()I

    move-result v1

    if-ge v0, v1, :cond_2

    .line 9
    new-instance v1, Lorg/json/JSONObject;

    invoke-virtual {p1, v0}, Lcom/alibaba/fastjson/JSONArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 10
    iget-object v2, p0, Lcom/auraudio/music/tools/UsbDeviceService$11;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v2}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    move-result-object v2

    new-instance v3, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;

    iget-object v4, p0, Lcom/auraudio/music/tools/UsbDeviceService$11;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    const-string v5, "language"

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "explain"

    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v4, v5, v1}, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 11
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$11;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService$11;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object v0

    const-string v1, "supportExplain"

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/io/Serializable;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 13
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$11;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    :goto_2
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService$11;->onSuccess(Lc6/b;)V

    return-void
.end method
