.class public final synthetic Lcom/auraudio/music/tools/s2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/UsbDeviceService;

.field public final synthetic b:Lcom/auraudio/music/tools/HiByUsbDevice;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/HiByUsbDevice;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/s2;->a:Lcom/auraudio/music/tools/UsbDeviceService;

    iput-object p2, p0, Lcom/auraudio/music/tools/s2;->b:Lcom/auraudio/music/tools/HiByUsbDevice;

    return-void
.end method


# virtual methods
.method public final onResult(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/s2;->a:Lcom/auraudio/music/tools/UsbDeviceService;

    iget-object v1, p0, Lcom/auraudio/music/tools/s2;->b:Lcom/auraudio/music/tools/HiByUsbDevice;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->a(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/HiByUsbDevice;Ljava/lang/String;)V

    return-void
.end method
