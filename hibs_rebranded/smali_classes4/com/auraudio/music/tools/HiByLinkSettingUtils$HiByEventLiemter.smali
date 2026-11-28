.class Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/HiByLinkSettingUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "HiByEventLiemter"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/HiByLinkSettingUtils;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/tools/HiByLinkSettingUtils;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;->this$0:Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/tools/HiByLinkSettingUtils;Lcom/auraudio/music/tools/HiByLinkSettingUtils$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;-><init>(Lcom/auraudio/music/tools/HiByLinkSettingUtils;)V

    return-void
.end method


# virtual methods
.method public onConnect()V
    .locals 0

    return-void
.end method

.method public onDeciveConfigsUpdate(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onDeciveConfigsUpdate: id ="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, ", configslength:: "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", configs: "

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "HiByLinkSettingUtils"

    .line 39
    .line 40
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;->this$0:Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 44
    .line 45
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->access$000(Lcom/auraudio/music/tools/HiByLinkSettingUtils;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;->this$0:Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 49
    .line 50
    invoke-static {v0, p1, p2, p3}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->access$200(Lcom/auraudio/music/tools/HiByLinkSettingUtils;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public onDeviceInfoDataUpdate(Lcom/hiby/music/smartlink/source/DeviceInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 0

    return-void
.end method

.method public onDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V
    .locals 0

    return-void
.end method

.method public onGetDescription(Z)V
    .locals 0

    return-void
.end method

.method public onMediaInfoDataUpdate(Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 0

    return-void
.end method

.method public onMediaListInfoUpdate(Lcom/hiby/music/smartlink/source/MediaListInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 0

    return-void
.end method

.method public onReconnect(Z)V
    .locals 0

    return-void
.end method

.method public onScanInfoUpdate(Lcom/hiby/music/smartlink/source/ScanInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 0

    return-void
.end method

.method public onSendFileDatas(I)V
    .locals 0

    return-void
.end method

.method public onSendFileInit(I)V
    .locals 0

    return-void
.end method
