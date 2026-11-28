.class Lcom/auraudio/music/tools/UsbDeviceService$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/UsbDeviceService;->uploadUsbDevice(Lcom/auraudio/music/tools/HiByUsbDevice;Lcom/auraudio/music/smartplayer/user/Callback;)V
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

.field final synthetic val$hiByUsbDevice:Lcom/auraudio/music/tools/HiByUsbDevice;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/HiByUsbDevice;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$5;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService$5;->val$hiByUsbDevice:Lcom/auraudio/music/tools/HiByUsbDevice;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/UsbDeviceService$5;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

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
    .locals 0

    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 1

    .line 2
    invoke-virtual {p1}, Lc6/b;->b()I

    move-result p1

    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$5;->val$hiByUsbDevice:Lcom/auraudio/music/tools/HiByUsbDevice;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/HiByUsbDevice;->setUpload(Z)V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$5;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$5;->val$hiByUsbDevice:Lcom/auraudio/music/tools/HiByUsbDevice;

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService$5;->onSuccess(Lc6/b;)V

    return-void
.end method
