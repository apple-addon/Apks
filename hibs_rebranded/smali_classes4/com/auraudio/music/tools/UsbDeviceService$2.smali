.class Lcom/auraudio/music/tools/UsbDeviceService$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/UsbDeviceService;->initUsbDeviceSetting(Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult<",
        "Lcom/auraudio/music/tools/HibyUsbSettingInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/UsbDeviceService;

.field final synthetic val$listener:Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;

.field final synthetic val$usbDevice:Landroid/hardware/usb/UsbDevice;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Landroid/hardware/usb/UsbDevice;Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$2;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService$2;->val$usbDevice:Landroid/hardware/usb/UsbDevice;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/UsbDeviceService$2;->val$listener:Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public Error(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$2;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$002(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/util/List;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$2;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService$2;->val$usbDevice:Landroid/hardware/usb/UsbDevice;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/tools/UsbDeviceService$2;->val$listener:Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;

    .line 20
    .line 21
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/tools/UsbDeviceService;->access$100(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/util/List;Landroid/hardware/usb/UsbDevice;Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public arrayList(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HibyUsbSettingInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$2;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$002(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/util/List;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$2;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService$2;->val$usbDevice:Landroid/hardware/usb/UsbDevice;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/auraudio/music/tools/UsbDeviceService$2;->val$listener:Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;

    .line 15
    .line 16
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/tools/UsbDeviceService;->access$100(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/util/List;Landroid/hardware/usb/UsbDevice;Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
