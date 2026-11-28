.class public Lcom/auraudio/music/tools/UsbDeviceService;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;,
        Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;,
        Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;,
        Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "UsbDeviceService"

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static mService:Lcom/auraudio/music/tools/UsbDeviceService;


# instance fields
.field private explains:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;",
            ">;"
        }
    .end annotation
.end field

.field private hibyUsbSettingInfos:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HibyUsbSettingInfo;",
            ">;"
        }
    .end annotation
.end field

.field private isGetSettings:Z

.field private mHiByUsbDevices:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HiByUsbDevice;",
            ">;"
        }
    .end annotation
.end field

.field private mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

.field private mSupportDevices:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;",
            ">;"
        }
    .end annotation
.end field

.field private mUsbDevice:Landroid/hardware/usb/UsbDevice;

.field private mUsbDeviceApiService:Lcom/auraudio/music/tools/UsbDeviceApiService;

.field private mWifiMac:Ljava/lang/String;

.field private settingInfos:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private uploading:Z

.field private uploads:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private versionInfo:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/tools/UsbDeviceService;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->uploading:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->isGetSettings:Z

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->initLocalUsbDeviceSettings()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/HiByUsbDevice;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/UsbDeviceService;->lambda$uploadDevice$0(Lcom/auraudio/music/tools/HiByUsbDevice;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->hibyUsbSettingInfos:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService;->hibyUsbSettingInfos:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/util/List;Landroid/hardware/usb/UsbDevice;Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/UsbDeviceService;->requestSettingsInfo(Ljava/util/List;Landroid/hardware/usb/UsbDevice;Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->explains:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/tools/UsbDeviceService;)Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->versionInfo:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1102(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService;->versionInfo:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/UsbDeviceService;->getJsonBooleanValue(Lorg/json/JSONObject;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->uploads:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->saveUploadDevices(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1502(Lcom/auraudio/music/tools/UsbDeviceService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/UsbDeviceService;->uploading:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/UsbDeviceService;)Lcom/auraudio/music/tools/HibyUsbSettingInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/HibyUsbSettingInfo;)Lcom/auraudio/music/tools/HibyUsbSettingInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/tools/UsbDeviceService;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->saveDefVolumeLock(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/tools/UsbDeviceService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->saveInfos()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$502(Lcom/auraudio/music/tools/UsbDeviceService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/UsbDeviceService;->isGetSettings:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/google/gson/JsonObject;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/UsbDeviceService;->onSuccessResponse(Lcom/google/gson/JsonObject;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/lang/Throwable;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/UsbDeviceService;->onErrorResponse(Ljava/lang/Throwable;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mSupportDevices:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/UsbDeviceService;->getJsonStringValue(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private addUsbDevice(Landroid/hardware/usb/UsbDevice;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/tools/HiByUsbDevice;

    .line 4
    .line 5
    invoke-direct {v0}, Lcom/auraudio/music/tools/HiByUsbDevice;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByUsbDevice;->setVid(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByUsbDevice;->setPid(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceName(Landroid/hardware/usb/UsbDevice;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/16 v2, 0x9

    .line 31
    .line 32
    invoke-virtual {p1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/HiByUsbDevice;->setDescribes(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByUsbDevice;->setName(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/HiByUsbDevice;->setUpload(Z)V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/HiByUsbDevice;->setVersionName(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_0

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    const-string p1, ""

    .line 69
    .line 70
    :goto_0
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/HiByUsbDevice;->setUserName(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-direct {p0, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->uploadDevice(Lcom/auraudio/music/tools/HiByUsbDevice;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    return-void
.end method

.method private checkException(Lcom/google/gson/JsonObject;)I
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    const/16 v1, 0x64

    .line 16
    .line 17
    :try_start_0
    const-string v2, "code"

    .line 18
    .line 19
    invoke-virtual {p1, v2}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->getAsInt()I

    .line 24
    .line 25
    .line 26
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    const/4 v2, 0x0

    .line 28
    goto :goto_0

    .line 29
    :catch_0
    const/4 p1, 0x1

    .line 30
    const/16 p1, 0x64

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    :goto_0
    if-ne p1, v1, :cond_1

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    return v0

    .line 38
    :cond_1
    return p1

    .line 39
    :cond_2
    :goto_1
    const/4 p1, -0x1

    .line 40
    return p1
.end method

.method private getEmail()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string v0, ""

    .line 17
    .line 18
    :goto_0
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/tools/UsbDeviceService;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/UsbDeviceService;->mService:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/UsbDeviceService;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/tools/UsbDeviceService;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/UsbDeviceService;->mService:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/UsbDeviceService;->mService:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 13
    .line 14
    return-object v0
.end method

.method private getJsonBooleanValue(Lorg/json/JSONObject;Ljava/lang/String;)Z
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    return p1
.end method

.method private getJsonStringValue(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    return-object p1
.end method

.method private getUsbDeviceApiService()Lcom/auraudio/music/tools/UsbDeviceApiService;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mUsbDeviceApiService:Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/RetrofitHelper;->usb()Lretrofit2/Retrofit;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mUsbDeviceApiService:Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mUsbDeviceApiService:Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 20
    .line 21
    return-object v0
.end method

.method private declared-synchronized getUsbSettingInfoForNetwork(Landroid/hardware/usb/UsbDevice;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/hardware/usb/UsbDevice;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/tools/HibyUsbSettingInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->isGetSettings:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    :try_start_1
    iput-boolean v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->isGetSettings:Z

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceName(Landroid/hardware/usb/UsbDevice;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceApiService()Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-interface {v1, v2, p1, v0}, Lcom/auraudio/music/tools/UsbDeviceApiService;->getUsbSettingInfo(IILjava/lang/String;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v0, Lcom/auraudio/music/tools/UsbDeviceService$6;

    .line 32
    .line 33
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/tools/UsbDeviceService$6;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 34
    .line 35
    .line 36
    const/4 p2, 0x0

    .line 37
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->standardSubscribe(Lja/B;ZLcom/auraudio/music/smartplayer/user/Callback;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    .line 39
    .line 40
    monitor-exit p0

    .line 41
    return-void

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    monitor-exit p0

    .line 44
    throw p1
.end method

.method private initLocalUsbDeviceSettings()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/auraudio/music/tools/UsbDeviceService$1;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/UsbDeviceService$1;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "usb_setting"

    .line 15
    .line 16
    const-class v3, Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 17
    .line 18
    invoke-static {v0, v2, v3, v1}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayListFromCache(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static isNetwork_Normal(Landroid/content/Context;)Z
    .locals 1

    .line 1
    const-string v0, "connectivity"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/net/ConnectivityManager;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/net/NetworkInfo;->getState()Landroid/net/NetworkInfo$State;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object v0, Landroid/net/NetworkInfo$State;->CONNECTED:Landroid/net/NetworkInfo$State;

    .line 26
    .line 27
    if-ne p0, v0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method private synthetic lambda$uploadDevice$0(Lcom/auraudio/music/tools/HiByUsbDevice;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-class v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/alibaba/fastjson/JSON;->parseArray(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iput-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService;->uploads:Ljava/util/List;

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    new-instance p2, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService;->uploads:Ljava/util/List;

    .line 17
    .line 18
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService;->uploads:Ljava/util/List;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HiByUsbDevice;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {p2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-nez p2, :cond_1

    .line 29
    .line 30
    iget-boolean p2, p0, Lcom/auraudio/music/tools/UsbDeviceService;->uploading:Z

    .line 31
    .line 32
    if-nez p2, :cond_1

    .line 33
    .line 34
    const/4 p2, 0x1

    .line 35
    iput-boolean p2, p0, Lcom/auraudio/music/tools/UsbDeviceService;->uploading:Z

    .line 36
    .line 37
    new-instance p2, Lcom/auraudio/music/tools/UsbDeviceService$4;

    .line 38
    .line 39
    invoke-direct {p2, p0}, Lcom/auraudio/music/tools/UsbDeviceService$4;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/UsbDeviceService;->uploadUsbDevice(Lcom/auraudio/music/tools/HiByUsbDevice;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method private onErrorResponse(Ljava/lang/Throwable;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Throwable;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lretrofit2/HttpException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    move-object v0, p1

    .line 6
    check-cast v0, Lretrofit2/HttpException;

    .line 7
    .line 8
    invoke-virtual {v0}, Lretrofit2/HttpException;->response()Lretrofit2/Response;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lretrofit2/Response;->errorBody()Lokhttp3/ResponseBody;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    move-object v1, p1

    .line 21
    check-cast v1, Lretrofit2/HttpException;

    .line 22
    .line 23
    invoke-virtual {v1}, Lretrofit2/HttpException;->response()Lretrofit2/Response;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lretrofit2/Response;->code()I

    .line 28
    .line 29
    .line 30
    move-result v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 31
    :try_start_1
    new-instance v2, Lorg/json/JSONObject;

    .line 32
    .line 33
    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v3, "subStatus"

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception v2

    .line 43
    :try_start_2
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    new-instance v2, Lc6/b;

    .line 47
    .line 48
    invoke-direct {v2, v1, v0}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p2, v2}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :catch_1
    :cond_0
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method private onSuccessResponse(Lcom/google/gson/JsonObject;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/gson/JsonObject;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->checkException(Lcom/google/gson/JsonObject;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lc6/b;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v0, v1, p1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, Lc6/b;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {v1, v0, p1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    move-object v0, v1

    .line 28
    :goto_0
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private requestSettingsInfo(Ljava/util/List;Landroid/hardware/usb/UsbDevice;Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HibyUsbSettingInfo;",
            ">;",
            "Landroid/hardware/usb/UsbDevice;",
            "Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/auraudio/music/tools/UsbDeviceService$3;

    .line 2
    .line 3
    invoke-direct {p1, p0, p3}, Lcom/auraudio/music/tools/UsbDeviceService$3;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbSettingInfoForNetwork(Landroid/hardware/usb/UsbDevice;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private saveDefVolumeLock(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "mediarendermanager"

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v2, "usbrender_enable_vol_ctrl"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbVidPid()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    xor-int/lit8 p1, p1, 0x1

    .line 46
    .line 47
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 48
    .line 49
    .line 50
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private saveInfos()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService;->hibyUsbSettingInfos:Ljava/util/List;

    .line 14
    .line 15
    invoke-static {v1}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "usb_setting"

    .line 20
    .line 21
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private saveUploadDevices(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "usb_uploaded"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private standardSubscribe(Lja/B;ZLcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    :goto_0
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-wide/16 v0, 0x1

    .line 25
    .line 26
    sget-object p2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 27
    .line 28
    invoke-virtual {p1, v0, v1, p2}, Lja/B;->throttleWithTimeout(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance p2, Lcom/auraudio/music/tools/UsbDeviceService$7;

    .line 33
    .line 34
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/tools/UsbDeviceService$7;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Lcom/auraudio/music/tools/UsbDeviceService$8;

    .line 38
    .line 39
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/tools/UsbDeviceService$8;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private trimString(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    const-string p1, ""

    .line 9
    .line 10
    return-object p1
.end method

.method private declared-synchronized uploadDevice(Lcom/auraudio/music/tools/HiByUsbDevice;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isNetworkNormal(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "usb_uploaded"

    .line 29
    .line 30
    new-instance v2, Lcom/auraudio/music/tools/s2;

    .line 31
    .line 32
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/tools/s2;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/HiByUsbDevice;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsStringAsyn(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :goto_0
    monitor-exit p0

    .line 42
    return-void

    .line 43
    :goto_1
    monitor-exit p0

    .line 44
    throw p1
.end method

.method private uploadUsbDevice(Lcom/auraudio/music/tools/HiByUsbDevice;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/tools/HiByUsbDevice;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/tools/HiByUsbDevice;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceApiService()Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HiByUsbDevice;->getPid()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HiByUsbDevice;->getVid()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HiByUsbDevice;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-static {v4}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-direct {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->getEmail()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HiByUsbDevice;->getDescribes()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    invoke-static {v8}, Lcom/hiby/music/sdk/Util;->getDeviceName(Landroid/content/Context;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    new-instance v9, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v10, "Android "

    .line 59
    .line 60
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    sget-object v10, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v9

    .line 72
    const-string v10, "app"

    .line 73
    .line 74
    invoke-interface/range {v0 .. v10}, Lcom/auraudio/music/tools/UsbDeviceApiService;->uploadUsbDevice(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v1, Lcom/auraudio/music/tools/UsbDeviceService$5;

    .line 79
    .line 80
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/tools/UsbDeviceService$5;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/tools/HiByUsbDevice;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 81
    .line 82
    .line 83
    const/4 p1, 0x0

    .line 84
    invoke-direct {p0, v0, p1, v1}, Lcom/auraudio/music/tools/UsbDeviceService;->standardSubscribe(Lja/B;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method


# virtual methods
.method public addDeviceInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceApiService()Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "Android "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    sget-object v2, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    move-object v1, p1

    .line 37
    move-object v2, p2

    .line 38
    move-object v5, p3

    .line 39
    invoke-interface/range {v0 .. v5}, Lcom/auraudio/music/tools/UsbDeviceApiService;->addDeviceInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance p2, Lcom/auraudio/music/tools/UsbDeviceService$15;

    .line 44
    .line 45
    invoke-direct {p2, p0, p4}, Lcom/auraudio/music/tools/UsbDeviceService$15;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 46
    .line 47
    .line 48
    const/4 p3, 0x0

    .line 49
    invoke-direct {p0, p1, p3, p2}, Lcom/auraudio/music/tools/UsbDeviceService;->standardSubscribe(Lja/B;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public addDeviceStartRecord(Lorg/json/JSONObject;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "application/json; charset=utf-8"

    .line 2
    .line 3
    invoke-static {v0}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, p1}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceApiService()Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, p1}, Lcom/auraudio/music/tools/UsbDeviceApiService;->addDeviceStartRecord(Lokhttp3/RequestBody;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance v0, Lcom/auraudio/music/tools/UsbDeviceService$16;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/tools/UsbDeviceService$16;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 26
    .line 27
    .line 28
    const/4 p2, 0x0

    .line 29
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->standardSubscribe(Lja/B;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public addOnlineVisitStatistics(Lorg/json/JSONObject;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "application/json; charset=utf-8"

    .line 2
    .line 3
    invoke-static {v0}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, p1}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceApiService()Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, p1}, Lcom/auraudio/music/tools/UsbDeviceApiService;->addOnlineVisitStatistics(Lokhttp3/RequestBody;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance v0, Lcom/auraudio/music/tools/UsbDeviceService$17;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/tools/UsbDeviceService$17;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 26
    .line 27
    .line 28
    const/4 p2, 0x0

    .line 29
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->standardSubscribe(Lja/B;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public checkAutoUpdateVersion(Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/tools/UsbDeviceService$13;

    .line 16
    .line 17
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/tools/UsbDeviceService$13;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 18
    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->getAppVersion(Ljava/lang/String;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public getAppVersion(Ljava/lang/String;ZLcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsHuaweiApp()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "HiBy Music Huawei"

    .line 8
    .line 9
    :goto_0
    move-object v2, v0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const-string v0, "HiBy Music"

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    const-string v0, "HiBy Music Pro"

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    const-string v0, "HiBy Music HarmonyCar"

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    const-string v0, "app"

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :goto_1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    const-string v0, "en-us"

    .line 48
    .line 49
    :goto_2
    move-object v7, v0

    .line 50
    goto :goto_3

    .line 51
    :cond_4
    const-string v0, "zh-cn"

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :goto_3
    invoke-direct {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceApiService()Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    sget-object v5, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    move-object v3, p1

    .line 73
    move v4, p2

    .line 74
    invoke-interface/range {v1 .. v7}, Lcom/auraudio/music/tools/UsbDeviceApiService;->getVersionInfo(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    new-instance p2, Lcom/auraudio/music/tools/UsbDeviceService$14;

    .line 79
    .line 80
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/tools/UsbDeviceService$14;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 81
    .line 82
    .line 83
    const/4 p3, 0x1

    .line 84
    invoke-direct {p0, p1, p3, p2}, Lcom/auraudio/music/tools/UsbDeviceService;->standardSubscribe(Lja/B;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public getDefUacDsdVolumeLock()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getSetting()Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->getVolumeLock()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v2, "dsd"

    .line 15
    .line 16
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isBulkRender()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v1, 0x0

    .line 34
    :goto_0
    return v1

    .line 35
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacVolumeLockFormOnline()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    xor-int/2addr v0, v1

    .line 40
    return v0
.end method

.method public getSupportDevice(ZLcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mSupportDevices:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mSupportDevices:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mSupportDevices:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_4

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "supportDevice"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    :try_start_0
    invoke-static {v0}, Lcom/alibaba/fastjson/JSON;->parseArray(Ljava/lang/String;)Lcom/alibaba/fastjson/JSONArray;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const/4 v2, 0x0

    .line 49
    :goto_0
    invoke-virtual {v1}, Lcom/alibaba/fastjson/JSONArray;->size()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-ge v2, v3, :cond_1

    .line 54
    .line 55
    new-instance v3, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;

    .line 56
    .line 57
    new-instance v4, Lorg/json/JSONObject;

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Lcom/alibaba/fastjson/JSONArray;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-direct {v4, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-direct {v3, p0, v4}, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lorg/json/JSONObject;)V

    .line 67
    .line 68
    .line 69
    iget-object v4, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mSupportDevices:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    add-int/lit8 v2, v2, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :catch_0
    move-exception v1

    .line 78
    goto :goto_1

    .line 79
    :cond_1
    if-eqz p2, :cond_2

    .line 80
    .line 81
    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mSupportDevices:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {p2, v1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    goto :goto_2

    .line 87
    :goto_1
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    :goto_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-static {v1}, Lcom/auraudio/music/tools/UsbDeviceService;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-nez v1, :cond_3

    .line 103
    .line 104
    new-instance p1, Ljava/lang/Throwable;

    .line 105
    .line 106
    const-string v0, "not network"

    .line 107
    .line 108
    invoke-direct {p1, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :cond_3
    invoke-direct {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceApiService()Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    sget-object v3, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 124
    .line 125
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    const-string v5, "AQM"

    .line 138
    .line 139
    invoke-interface {v1, v5, v2, v3, v4}, Lcom/auraudio/music/tools/UsbDeviceApiService;->getSupportDevice(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    new-instance v2, Lcom/auraudio/music/tools/UsbDeviceService$9;

    .line 144
    .line 145
    invoke-direct {v2, p0, p2, v0}, Lcom/auraudio/music/tools/UsbDeviceService$9;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-direct {p0, v1, p1, v2}, Lcom/auraudio/music/tools/UsbDeviceService;->standardSubscribe(Lja/B;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mSupportDevices:Ljava/util/List;

    .line 153
    .line 154
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :goto_3
    return-void
.end method

.method public getSupportExplain(Lcom/auraudio/music/smartplayer/user/Callback;Z)V
    .locals 8
    .param p1    # Lcom/auraudio/music/smartplayer/user/Callback;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;",
            ">;>;Z)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->explains:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->explains:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "supportExplain"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v1, 0x0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-ge v2, v3, :cond_0

    .line 39
    .line 40
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-direct {v3, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v4, p0, Lcom/auraudio/music/tools/UsbDeviceService;->explains:Ljava/util/List;

    .line 50
    .line 51
    new-instance v5, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;

    .line 52
    .line 53
    const-string v6, "language"

    .line 54
    .line 55
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    const-string v7, "explain"

    .line 60
    .line 61
    invoke-virtual {v3, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-direct {v5, p0, v6, v3}, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :catch_0
    move-exception v3

    .line 73
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    if-nez p2, :cond_1

    .line 80
    .line 81
    iget-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService;->explains:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceApiService()Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    sget-object v3, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    const-string v5, "AQM_EXPLAIN"

    .line 110
    .line 111
    invoke-interface {p2, v5, v2, v3, v4}, Lcom/auraudio/music/tools/UsbDeviceApiService;->getSupportDevice(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    new-instance v2, Lcom/auraudio/music/tools/UsbDeviceService$11;

    .line 116
    .line 117
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/tools/UsbDeviceService$11;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;Lorg/json/JSONArray;)V

    .line 118
    .line 119
    .line 120
    invoke-direct {p0, p2, v1, v2}, Lcom/auraudio/music/tools/UsbDeviceService;->standardSubscribe(Lja/B;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_2
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :goto_2
    return-void
.end method

.method public getUacBusSpeed()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getSetting()Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->getBusspeed()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public getUacDsdCompensate()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getSetting()Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->getDsdCompensate()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public getUacMaxDsdSampleRate()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getSetting()Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->getDsdSample()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public getUacResetAlt()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getSetting()Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->isResetAlt()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public getUacSampleBit()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getSetting()Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->getSampleBit()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public getUacVolumeLockFormOnline()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getSetting()Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->getVolumeLock()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "all"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->id()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    xor-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    invoke-virtual {v1, v2, v0}, Lcom/hiby/music/sdk/MediaPlayer;->getDeviceVolCtrl(Ljava/lang/String;Z)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    xor-int/lit8 v0, v0, 0x1

    .line 44
    .line 45
    return v0
.end method

.method public getUacWorkMode()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getSetting()Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->isWorkmode()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public getUsbDevice()Landroid/hardware/usb/UsbDevice;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "usb"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/hardware/usb/UsbManager;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/hardware/usb/UsbManager;->getDeviceList()Ljava/util/HashMap;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Landroid/hardware/usb/UsbDevice;

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_0
    const/4 v0, 0x0

    .line 49
    return-object v0
.end method

.method public getUsbDeviceName(Landroid/hardware/usb/UsbDevice;)Ljava/lang/String;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, ""

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->trimString(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public getVersionInfo()Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->versionInfo:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public initUsbDeviceSetting(Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDevice()Landroid/hardware/usb/UsbDevice;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService;->hibyUsbSettingInfos:Ljava/util/List;

    .line 9
    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceName(Landroid/hardware/usb/UsbDevice;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x0

    .line 23
    iput-object v2, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/tools/UsbDeviceService;->hibyUsbSettingInfos:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-ge v2, v3, :cond_2

    .line 33
    .line 34
    iget-object v3, p0, Lcom/auraudio/music/tools/UsbDeviceService;->hibyUsbSettingInfos:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-virtual {v3}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getVid()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-ne v4, v5, :cond_1

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    invoke-virtual {v3}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getPid()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-ne v4, v5, :cond_1

    .line 61
    .line 62
    invoke-virtual {v3}, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->getName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_1

    .line 71
    .line 72
    iput-object v3, p0, Lcom/auraudio/music/tools/UsbDeviceService;->mHibyUsbSettingInfo:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    :goto_1
    invoke-interface {p1}, Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;->onSetting()V

    .line 79
    .line 80
    .line 81
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-static {v1}, Lcom/auraudio/music/tools/UsbDeviceService;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_3

    .line 94
    .line 95
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    new-instance v2, Lcom/auraudio/music/tools/UsbDeviceService$2;

    .line 104
    .line 105
    invoke-direct {v2, p0, v0, p1}, Lcom/auraudio/music/tools/UsbDeviceService$2;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Landroid/hardware/usb/UsbDevice;Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V

    .line 106
    .line 107
    .line 108
    const-string p1, "usb_setting"

    .line 109
    .line 110
    const-class v3, Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 111
    .line 112
    invoke-static {v1, p1, v3, v2}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayListFromCache(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult;)V

    .line 113
    .line 114
    .line 115
    invoke-direct {p0, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->addUsbDevice(Landroid/hardware/usb/UsbDevice;)V

    .line 116
    .line 117
    .line 118
    :cond_3
    return-void
.end method

.method public updateMmqExplain(Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService;->explains:Ljava/util/List;

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService;->explains:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-ge v0, v1, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService;->explains:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;->getLanguage()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;->getExplain()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 v0, 0x0

    .line 50
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    new-instance v0, Lcom/auraudio/music/tools/UsbDeviceService$12;

    .line 54
    .line 55
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/tools/UsbDeviceService$12;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 56
    .line 57
    .line 58
    const/4 p1, 0x1

    .line 59
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/tools/UsbDeviceService;->getSupportExplain(Lcom/auraudio/music/smartplayer/user/Callback;Z)V

    .line 60
    .line 61
    .line 62
    :cond_3
    return-void
.end method

.method public updateSupportSony()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceApiService()Lcom/auraudio/music/tools/UsbDeviceApiService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const-string v4, "MUSIC_SWITCH"

    .line 24
    .line 25
    invoke-interface {v0, v4, v1, v2, v3}, Lcom/auraudio/music/tools/UsbDeviceApiService;->getSupportDevice(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lcom/auraudio/music/tools/UsbDeviceService$10;

    .line 30
    .line 31
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/UsbDeviceService$10;-><init>(Lcom/auraudio/music/tools/UsbDeviceService;)V

    .line 32
    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-direct {p0, v0, v2, v1}, Lcom/auraudio/music/tools/UsbDeviceService;->standardSubscribe(Lja/B;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
