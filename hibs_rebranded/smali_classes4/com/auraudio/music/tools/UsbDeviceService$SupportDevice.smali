.class public Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/UsbDeviceService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SupportDevice"
.end annotation


# instance fields
.field private intl_url:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private showName:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/tools/UsbDeviceService;

.field private url:Ljava/lang/String;

.field private vidpid:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "vidpid"

    .line 7
    .line 8
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->vidpid:Ljava/lang/String;

    .line 13
    .line 14
    const-string v0, "name"

    .line 15
    .line 16
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->name:Ljava/lang/String;

    .line 21
    .line 22
    const-string v0, "showName"

    .line 23
    .line 24
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->showName:Ljava/lang/String;

    .line 29
    .line 30
    const-string v0, "buy_url"

    .line 31
    .line 32
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->url:Ljava/lang/String;

    .line 37
    .line 38
    const-string v0, "inter_buy_url"

    .line 39
    .line 40
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->intl_url:Ljava/lang/String;

    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public getInt_url()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->intl_url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getShowName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->showName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVidpid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->vidpid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
