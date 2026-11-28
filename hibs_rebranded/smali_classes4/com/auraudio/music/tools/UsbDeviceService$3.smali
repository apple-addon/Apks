.class Lcom/auraudio/music/tools/UsbDeviceService$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/UsbDeviceService;->requestSettingsInfo(Ljava/util/List;Landroid/hardware/usb/UsbDevice;Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/tools/HibyUsbSettingInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/UsbDeviceService;

.field final synthetic val$listener:Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->val$listener:Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;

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
    .locals 0

    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/tools/HibyUsbSettingInfo;)V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$200(Lcom/auraudio/music/tools/UsbDeviceService;)Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    move-result-object v0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v0, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$202(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/HibyUsbSettingInfo;)Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-virtual {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacVolumeLockFormOnline()Z

    move-result v1

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$300(Lcom/auraudio/music/tools/UsbDeviceService;Z)V

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {p1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$400(Lcom/auraudio/music/tools/UsbDeviceService;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->val$listener:Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;

    invoke-interface {p1}, Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;->onSetting()V

    goto/16 :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$200(Lcom/auraudio/music/tools/UsbDeviceService;)Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getSetting()Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

    move-result-object v0

    invoke-static {v0}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getSetting()Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

    move-result-object v1

    invoke-static {v1}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    .line 9
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_2

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getVid()I

    move-result v2

    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getVid()I

    move-result v3

    if-ne v2, v3, :cond_1

    invoke-virtual {p1}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getPid()I

    move-result v2

    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getPid()I

    move-result v3

    if-ne v2, v3, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v1, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$202(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/HibyUsbSettingInfo;)Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v0, p1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 15
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-virtual {p1}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacVolumeLockFormOnline()Z

    move-result v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$300(Lcom/auraudio/music/tools/UsbDeviceService;Z)V

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {p1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$400(Lcom/auraudio/music/tools/UsbDeviceService;)V

    .line 17
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$3;->val$listener:Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;

    invoke-interface {p1}, Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;->onSetting()V

    goto :goto_1

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService$3;->onSuccess(Lcom/auraudio/music/tools/HibyUsbSettingInfo;)V

    return-void
.end method
