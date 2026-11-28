.class public Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/UsbDeviceService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "VersionInfo"
.end annotation


# instance fields
.field private describes:Ljava/lang/String;

.field private downUrl:Ljava/lang/String;

.field private fileName:Ljava/lang/String;

.field private isBetaVersion:Z

.field private languageCode:Ljava/lang/String;

.field private md5Code:Ljava/lang/String;

.field private packageSize:Ljava/lang/String;

.field private productName:Ljava/lang/String;

.field private showNumber:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/tools/UsbDeviceService;

.field private versionNumber:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "md5Code"

    .line 7
    .line 8
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->md5Code:Ljava/lang/String;

    .line 13
    .line 14
    const-string v0, "describes"

    .line 15
    .line 16
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->describes:Ljava/lang/String;

    .line 21
    .line 22
    const-string v0, "languageCode"

    .line 23
    .line 24
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->languageCode:Ljava/lang/String;

    .line 29
    .line 30
    const-string v0, "fileName"

    .line 31
    .line 32
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->fileName:Ljava/lang/String;

    .line 37
    .line 38
    const-string v0, "downUrl"

    .line 39
    .line 40
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->downUrl:Ljava/lang/String;

    .line 45
    .line 46
    const-string v0, "productName"

    .line 47
    .line 48
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->productName:Ljava/lang/String;

    .line 53
    .line 54
    const-string v0, "versionNumber"

    .line 55
    .line 56
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->versionNumber:Ljava/lang/String;

    .line 61
    .line 62
    const-string v0, "packageSize"

    .line 63
    .line 64
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->packageSize:Ljava/lang/String;

    .line 69
    .line 70
    const-string v0, "showNumber"

    .line 71
    .line 72
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->showNumber:Ljava/lang/String;

    .line 77
    .line 78
    const-string v0, "isTest"

    .line 79
    .line 80
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1200(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    iput-boolean p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->isBetaVersion:Z

    .line 85
    .line 86
    return-void
.end method


# virtual methods
.method public getDescribes()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->describes:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDownUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->downUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLanguageCode()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->languageCode:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMd5Code()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->md5Code:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPackageSize()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->packageSize:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getProductName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->productName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getShowNumber()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->showNumber:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersionNumber()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->versionNumber:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isBetaVersion()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->isBetaVersion:Z

    .line 2
    .line 3
    return v0
.end method
