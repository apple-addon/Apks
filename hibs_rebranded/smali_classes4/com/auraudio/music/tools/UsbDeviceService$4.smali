.class Lcom/auraudio/music/tools/UsbDeviceService$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/UsbDeviceService;->uploadDevice(Lcom/auraudio/music/tools/HiByUsbDevice;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/tools/HiByUsbDevice;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/UsbDeviceService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$4;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$4;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1502(Lcom/auraudio/music/tools/UsbDeviceService;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/tools/HiByUsbDevice;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$4;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1300(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {p1}, Lcom/auraudio/music/tools/HiByUsbDevice;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$4;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {p1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1300(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1400(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/lang/String;)V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$4;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1502(Lcom/auraudio/music/tools/UsbDeviceService;Z)Z

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/tools/HiByUsbDevice;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService$4;->onSuccess(Lcom/auraudio/music/tools/HiByUsbDevice;)V

    return-void
.end method
