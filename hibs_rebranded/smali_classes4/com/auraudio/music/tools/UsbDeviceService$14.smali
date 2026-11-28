.class Lcom/auraudio/music/tools/UsbDeviceService$14;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/UsbDeviceService;->getAppVersion(Ljava/lang/String;ZLcom/auraudio/music/smartplayer/user/Callback;)V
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


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$14;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService$14;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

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
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "newVersion"

    .line 14
    .line 15
    const-string v3, ""

    .line 16
    .line 17
    invoke-virtual {v0, v2, v3, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$14;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 21
    .line 22
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 3

    .line 2
    invoke-virtual {p1}, Lc6/b;->b()I

    move-result v0

    const-string v1, "newVersion"

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$14;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    new-instance v2, Ljava/lang/Throwable;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, p1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p1

    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    move-result-object v0

    const-string v2, ""

    invoke-virtual {p1, v1, v2, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    goto :goto_2

    .line 5
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p1, "result"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$14;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    new-instance v2, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    invoke-direct {v2, v0, p1}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;)V

    invoke-static {v0, v2}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1102(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$14;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    if-eqz p1, :cond_1

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$14;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1100(Lcom/auraudio/music/tools/UsbDeviceService;)Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 9
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$14;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1100(Lcom/auraudio/music/tools/UsbDeviceService;)Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->getVersionNumber()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v2

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {p1, v1, v0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 10
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$14;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    :goto_2
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService$14;->onSuccess(Lc6/b;)V

    return-void
.end method
