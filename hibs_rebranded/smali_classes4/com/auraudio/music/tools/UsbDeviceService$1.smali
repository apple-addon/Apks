.class Lcom/auraudio/music/tools/UsbDeviceService$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/UsbDeviceService;->initLocalUsbDeviceSettings()V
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


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$1;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public Error(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$1;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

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
    return-void
.end method

.method public arrayList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HibyUsbSettingInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$1;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$002(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/util/List;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    return-void
.end method
