.class Lcom/auraudio/music/tools/UsbDeviceService$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/UsbDeviceService;->getUsbSettingInfoForNetwork(Landroid/hardware/usb/UsbDevice;Lcom/auraudio/music/smartplayer/user/Callback;)V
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

.field final synthetic val$infoCallback:Lcom/auraudio/music/smartplayer/user/Callback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$6;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService$6;->val$infoCallback:Lcom/auraudio/music/smartplayer/user/Callback;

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
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$6;->val$infoCallback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$6;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$502(Lcom/auraudio/music/tools/UsbDeviceService;Z)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 2

    .line 2
    invoke-virtual {p1}, Lc6/b;->b()I

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$6;->val$infoCallback:Lcom/auraudio/music/smartplayer/user/Callback;

    new-instance v1, Ljava/lang/Throwable;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    goto :goto_0

    .line 4
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p1, "result"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 5
    const-class v0, Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    invoke-static {p1, v0}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$6;->val$infoCallback:Lcom/auraudio/music/smartplayer/user/Callback;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 7
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$6;->val$infoCallback:Lcom/auraudio/music/smartplayer/user/Callback;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 9
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$6;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$502(Lcom/auraudio/music/tools/UsbDeviceService;Z)Z

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService$6;->onSuccess(Lc6/b;)V

    return-void
.end method
